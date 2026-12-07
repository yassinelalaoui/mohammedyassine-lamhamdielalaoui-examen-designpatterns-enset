package ma.enset.logistique;
import ma.enset.logistique.model.*; import ma.enset.logistique.strategy.*; import ma.enset.logistique.security.*; import org.junit.jupiter.api.*; import static org.junit.jupiter.api.Assertions.*;
class EtatExpeditionTest { @BeforeEach void role(){ContexteSecurite.definir(Role.AGENT);} @AfterEach void nettoyer(){ContexteSecurite.effacer();} Site a=new Site("A","Dépôt",TypeSite.DEPOT),b=new Site("B","Tri",TypeSite.CENTRE_TRI); Expedition e(){var e=new Expedition("E1",new Colis("C1",2));e.ajouterTroncon(new Troncon(a,b,260,new TarifStandard()));return e;}
 @Test void transitions(){var e=e();assertEquals("Préparation",e.etat().nom());e.expedier();assertEquals("En transit",e.etat().nom());e.confirmerLivraison();assertEquals("Livrée",e.etat().nom());}
 @Test void itineraireInvalideRefuse(){var e=new Expedition("E",new Colis("C",1));assertThrows(ExpeditionException.class,e::expedier);assertEquals("Préparation",e.etat().nom());}
 @Test void modificationApresExpeditionRefusee(){var e=e();e.expedier();assertThrows(ExpeditionException.class,()->e.ajouterTroncon(new Troncon(a,b,2,new TarifStandard())));}
 @Test void politiqueVerrouilleeApresExpedition(){var e=e();e.changerPolitique(0,new ma.enset.logistique.strategy.TarifExpress());assertEquals(45.2,e.estimerCout(),0.001);e.expedier();assertThrows(ExpeditionException.class,()->e.changerPolitique(0,new TarifStandard()));assertEquals(45.2,e.estimerCout(),0.001);}
}
