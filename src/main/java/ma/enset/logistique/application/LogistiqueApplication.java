package ma.enset.logistique.application;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.WritableImage;
import javax.imageio.ImageIO;
import java.nio.file.Path;
import ma.enset.logistique.adapter.*;
import ma.enset.logistique.decorator.*;
import ma.enset.logistique.model.*;
import ma.enset.logistique.security.*;
import ma.enset.logistique.strategy.*;
import java.util.*;

/** Interface de démonstration locale ; les validations restent dans le modèle. */
public final class LogistiqueApplication extends Application {
  private final List<Expedition> expeditions = new ArrayList<>();
  private final List<Site> sites = List.of(
      new Site("CAS", "Casablanca - dépôt", TypeSite.DEPOT),
      new Site("RAB", "Rabat - tri", TypeSite.CENTRE_TRI),
      new Site("KEN", "Kénitra - relais", TypeSite.POINT_RELAIS));
  private final ListView<Expedition> liste = new ListView<>();
  private final ListView<String> trajet = new ListView<>();
  private final TextArea journal = new TextArea();
  private final Label statistiques = new Label();
  private final Label etat = new Label("Aucune expédition sélectionnée");
  private final Label cout = new Label("Coût : —");
  private final Label message = new Label();

  @Override public void start(Stage stage) {
    TextField reference = new TextField(); reference.setPromptText("Référence colis");
    TextField poids = new TextField(); poids.setPromptText("Poids en kg");
    Button creer = new Button("Créer une expédition");
    creer.setOnAction(e -> action(() -> {
      Expedition x = new Expedition("EXP-" + (expeditions.size()+1), new Colis(reference.getText(), Double.parseDouble(poids.getText())));
      x.abonner((exp, ancien, nouveau) -> journal.appendText(exp.reference()+" : "+ancien.nom()+" → "+nouveau.nom()+"\n"));
      expeditions.add(x); liste.getItems().add(x); liste.getSelectionModel().select(x);
      journal.appendText("Colis "+x.colis().reference()+" créé\n");
    }));
    ComboBox<Site> depart = siteChoice(); ComboBox<Site> arrivee = siteChoice();
    TextField distance = new TextField(); distance.setPromptText("Distance en km");
    ComboBox<String> tarif = new ComboBox<>(FXCollections.observableArrayList("Standard", "Express", "Ancien calculateur (démo)")); tarif.getSelectionModel().selectFirst();
    CheckBox suivi = new CheckBox("Suivi renforcé +3 DH");
    CheckBox manutention = new CheckBox("Manutention spéciale +7 DH");
    Button ajouter = new Button("Ajouter le tronçon");
    ajouter.setOnAction(e -> action(() -> {
      PolitiqueTarifaire politique = switch (tarif.getValue()) {
        case "Express" -> new TarifExpress();
        case "Ancien calculateur (démo)" -> new PolitiqueTarifaireAdapter(new AncienCalculateurDemo());
        default -> new TarifStandard();
      };
      if (suivi.isSelected()) politique = new SuiviRenforceDecorator(politique);
      if (manutention.isSelected()) politique = new ManutentionSpecialeDecorator(politique);
      selection().ajouterTroncon(new Troncon(depart.getValue(), arrivee.getValue(), Double.parseDouble(distance.getText()), politique));
    }));
    Button supprimer = new Button("Supprimer le dernier tronçon");
    supprimer.setOnAction(e -> action(() -> selection().supprimerTroncon(selection().itineraire().size()-1)));
    ComboBox<Role> role = new ComboBox<>(FXCollections.observableArrayList(Role.values())); role.setPromptText("Rôle de démonstration");
    role.setOnAction(e -> ContexteSecurite.definir(role.getValue()));
    Button estimer = new Button("Estimer le coût"); estimer.setOnAction(e -> action(() -> cout.setText(String.format(Locale.FRANCE,"Coût : %.2f DH",selection().estimerCout()))));
    Button expedier = new Button("Expédier"); expedier.setOnAction(e -> action(() -> selection().expedier()));
    Button livrer = new Button("Confirmer la livraison"); livrer.setOnAction(e -> action(() -> selection().confirmerLivraison()));
    liste.setCellFactory(v -> new ListCell<>() { @Override protected void updateItem(Expedition x, boolean vide) { super.updateItem(x,vide); setText(vide || x==null ? "" : x.reference()+" · "+x.colis().reference()+" · "+x.etat().nom()); }});
    liste.getSelectionModel().selectedItemProperty().addListener((obs, ancien, nouveau) -> rafraichir());
    journal.setEditable(false); journal.setPrefRowCount(5); trajet.setPrefHeight(130);
    VBox gauche = new VBox(12, new Label("EXPÉDITIONS"), statistiques, liste, new Label("NOUVEAU COLIS"), reference, poids, creer);
    gauche.getStyleClass().add("sidebar"); gauche.setPrefWidth(290);
    VBox centre = new VBox(12, new Label("Itinéraire et tarification"), etat,
        new HBox(8, depart, arrivee, distance), new HBox(8, tarif, suivi, manutention),
        new HBox(8, ajouter, supprimer), trajet, new HBox(8, estimer, expedier, livrer), cout,
        new HBox(8, new Label("Rôle :"), role), message, new Label("Notifications et événements"), journal);
    centre.getStyleClass().add("content"); HBox.setHgrow(centre, Priority.ALWAYS);
    Label titre = new Label("Gestion des expéditions"); titre.getStyleClass().add("title");
    BorderPane root = new BorderPane(); root.setTop(titre); root.setCenter(new HBox(gauche, centre));
    Scene scene = new Scene(root, 1050, 760);
    scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/css/application.css")).toExternalForm());
    stage.setTitle("ENSET - Design Patterns"); stage.setScene(scene); stage.show(); rafraichir();
    if ("1".equals(System.getenv("LOGISTIQUE_EVIDENCE"))) {
      Platform.runLater(() -> {
        try {
          reference.setText("COLIS-2026"); poids.setText("2"); creer.fire();
          captureScene(scene, "22-javafx-creation-colis.png");
          depart.setValue(sites.get(0)); arrivee.setValue(sites.get(1)); distance.setText("350"); ajouter.fire();
          captureScene(scene, "23-javafx-itineraire.png");
          estimer.fire();
          if (Math.abs(selection().estimerCout()-36)>0.001) throw new IllegalStateException("Estimation standard incorrecte");
          captureScene(scene, "09-estimation-standard-36dh.png");
          supprimer.fire(); suivi.setSelected(true); manutention.setSelected(true); ajouter.fire(); estimer.fire();
          if (Math.abs(selection().estimerCout()-46)>0.001) throw new IllegalStateException("Estimation avec options incorrecte");
          captureScene(scene, "24-javafx-options-46dh.png");
          role.setValue(Role.CLIENT); expedier.fire();
          if (!(selection().etat() instanceof EtatPreparation)) throw new IllegalStateException("Refus CLIENT non appliqué");
          captureScene(scene, "27-javafx-acces-refuse.png");
          role.setValue(Role.AGENT); expedier.fire();
          if (!(selection().etat() instanceof EtatEnTransit)) throw new IllegalStateException("Transit absent");
          captureScene(scene, "25-javafx-expedition-transit.png");
          livrer.fire();
          if (!(selection().etat() instanceof EtatLivree)) throw new IllegalStateException("Livraison absente");
          captureScene(scene, "26-javafx-expedition-livree.png");
        } catch (Exception ex) { ex.printStackTrace(); }
        finally { Platform.exit(); }
      });
      return;
    }
    String capture = System.getenv("LOGISTIQUE_CAPTURE");
    if (capture != null && !capture.isBlank()) Platform.runLater(() -> {
      try {
        Path path = Path.of(capture).toAbsolutePath();
        java.nio.file.Files.createDirectories(path.getParent());
        WritableImage image = scene.snapshot(null);
        ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", path.toFile());
      } catch (Exception ex) { ex.printStackTrace(); }
      finally { Platform.exit(); }
    });
  }
  private void captureScene(Scene scene, String nom) throws Exception {
    Path path = Path.of("docs", "screenshots", nom).toAbsolutePath();
    java.nio.file.Files.createDirectories(path.getParent());
    ImageIO.write(SwingFXUtils.fromFXImage(scene.snapshot(null), null), "png", path.toFile());
    System.out.println("EVIDENCE " + path);
  }
  private ComboBox<Site> siteChoice() {
    ComboBox<Site> c = new ComboBox<>(FXCollections.observableArrayList(sites)); c.setPromptText("Site");
    c.setCellFactory(v -> new ListCell<>() { @Override protected void updateItem(Site s, boolean vide) { super.updateItem(s,vide); setText(vide||s==null?"":s.nom()); }});
    c.setButtonCell(new ListCell<>() { @Override protected void updateItem(Site s, boolean vide) { super.updateItem(s,vide); setText(vide||s==null?"Site":s.nom()); }});
    return c;
  }
  private Expedition selection() { Expedition x=liste.getSelectionModel().getSelectedItem(); if(x==null) throw new ExpeditionException("Sélectionnez une expédition"); return x; }
  private void action(Runnable operation) { try { operation.run(); message.setText("Opération réussie"); message.setStyle("-fx-text-fill: #12805c"); } catch(RuntimeException ex) { message.setText("Erreur : "+ex.getMessage()); message.setStyle("-fx-text-fill: #b42318"); journal.appendText("Refus : "+ex.getMessage()+"\n"); } rafraichir(); }
  private void rafraichir() {
    long transit=expeditions.stream().filter(x->x.etat() instanceof EtatEnTransit).count(), livrees=expeditions.stream().filter(x->x.etat() instanceof EtatLivree).count();
    statistiques.setText("Total "+expeditions.size()+"  ·  Préparation "+(expeditions.size()-transit-livrees)+"  ·  Transit "+transit+"  ·  Livrées "+livrees);
    Expedition x=liste.getSelectionModel().getSelectedItem(); trajet.getItems().clear();
    if(x!=null) { etat.setText(x.reference()+" : "+x.etat().nom()); for(Troncon t:x.itineraire()) trajet.getItems().add(t.siteDepart().nom()+" → "+t.siteArrivee().nom()+" · "+t.distance()+" km · "+String.format(Locale.FRANCE,"%.2f DH",t.cout(x.colis().poids()))); }
    else etat.setText("Aucune expédition sélectionnée");
    liste.refresh();
  }
  public static void main(String[] args) { launch(args); }
}
