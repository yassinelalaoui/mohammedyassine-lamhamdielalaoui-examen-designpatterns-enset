package ma.enset.logistique;
import ma.enset.logistique.model.*; import ma.enset.logistique.strategy.*; import ma.enset.logistique.adapter.*; import ma.enset.logistique.decorator.*; import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class TarificationTest {
  @Test void standardEtExpress(){assertEquals(36, new TarifStandard().calculerCout(2,350),0.001);assertEquals(56,new TarifExpress().calculerCout(2,350),0.001);}
  @Test void optionsCumulables(){PolitiqueTarifaire p=new ManutentionSpecialeDecorator(new SuiviRenforceDecorator(new TarifStandard()));assertEquals(46,p.calculerCout(2,350),0.001);}
  @Test void adapterConvertit(){assertEquals(36,new PolitiqueTarifaireAdapter(new AncienCalculateurDemo()).calculerCout(2,350),0.001);}
}
