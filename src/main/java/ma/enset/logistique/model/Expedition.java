package ma.enset.logistique.model;
import ma.enset.logistique.observer.*; import java.util.*;
public final class Expedition {
  private final String reference; private final Colis colis; private final List<Troncon> itineraire=new ArrayList<>(); private final List<ExpeditionObserver> observateurs=new ArrayList<>(); private EtatExpedition etat=new EtatPreparation();
  public Expedition(String reference, Colis colis){if(reference==null||reference.isBlank()||colis==null)throw new IllegalArgumentException("Expédition invalide");this.reference=reference;this.colis=colis;}
  public String reference(){return reference;} public Colis colis(){return colis;} public EtatExpedition etat(){return etat;} public List<Troncon> itineraire(){return List.copyOf(itineraire);}
  public void ajouterTroncon(Troncon t){etat.modifierItineraire(this,t);} void ajouterInterne(Troncon t){if(t==null)throw new IllegalArgumentException("Tronçon obligatoire"); if(!itineraire.isEmpty()&&!itineraire.get(itineraire.size()-1).siteArrivee().equals(t.siteDepart()))throw new ExpeditionException("Itinéraire discontinu");itineraire.add(t);}
  public void supprimerTroncon(int i){if(!(etat instanceof EtatPreparation))throw new ExpeditionException("Itinéraire verrouillé");itineraire.remove(i);} public boolean itineraireValide(){return !itineraire.isEmpty();}
  public void changerPolitique(int index, PolitiqueTarifaire politique){if(!(etat instanceof EtatPreparation))throw new ExpeditionException("Itinéraire verrouillé");itineraire.get(index).changerPolitique(politique);}
  public double estimerCout(){if(!itineraireValide())throw new ExpeditionException("Itinéraire vide");return itineraire.stream().mapToDouble(t->t.cout(colis.poids())).sum();}
  public void expedier(){etat.expedier(this);} public void confirmerLivraison(){etat.confirmerLivraison(this);} void changerEtat(EtatExpedition nouveau){EtatExpedition ancien=etat;etat=nouveau;for(var o:List.copyOf(observateurs))o.onEtatChanged(this,ancien,nouveau);}
  public void abonner(ExpeditionObserver o){if(o!=null&&!observateurs.contains(o))observateurs.add(o);} public void desabonner(ExpeditionObserver o){observateurs.remove(o);}
}
