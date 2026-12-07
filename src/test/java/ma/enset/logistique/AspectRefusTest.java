package ma.enset.logistique;

import ma.enset.logistique.model.*;
import ma.enset.logistique.observer.TableauDeBordObserver;
import ma.enset.logistique.security.*;
import ma.enset.logistique.strategy.TarifStandard;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.util.logging.*;
import static org.junit.jupiter.api.Assertions.*;

class AspectRefusTest {
  @Test void refusJournaliseSansTransitionNiNotification() {
    Logger logger = Logger.getLogger(ma.enset.logistique.aspect.LoggingAspect.class.getName());
    List<String> lignes = new ArrayList<>();
    Handler capteur = new Handler() {
      @Override public void publish(LogRecord record) { lignes.add(record.getMessage()); }
      @Override public void flush() {}
      @Override public void close() {}
    };
    logger.addHandler(capteur);
    try {
      Site a = new Site("A", "Dépôt", TypeSite.DEPOT), b = new Site("B", "Tri", TypeSite.CENTRE_TRI);
      Expedition expedition = new Expedition("E", new Colis("C", 2));
      expedition.ajouterTroncon(new Troncon(a, b, 350, new TarifStandard()));
      TableauDeBordObserver tableau = new TableauDeBordObserver();
      expedition.abonner(tableau);
      ContexteSecurite.definir(Role.CLIENT);
      assertThrows(SecuriteException.class, expedition::expedier);
      assertEquals("Préparation", expedition.etat().nom());
      assertEquals(0, tableau.notifications());
      assertTrue(lignes.stream().anyMatch(s -> s.contains("Expedition.expedier - EXCEPTION")));
    } finally { ContexteSecurite.effacer(); logger.removeHandler(capteur); }
  }
}
