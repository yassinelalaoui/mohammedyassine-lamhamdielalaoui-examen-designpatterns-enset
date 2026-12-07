package ma.enset.logistique.aspect;
import ma.enset.logistique.security.*;
import org.aspectj.lang.annotation.*;
@Aspect
public class SecurityAspect {
  @Before("execution(public void ma.enset.logistique.model.Expedition.expedier()) || execution(public void ma.enset.logistique.model.Expedition.confirmerLivraison())")
  public void verifier() { if (ContexteSecurite.courant() != Role.AGENT) throw new SecuriteException("Rôle AGENT requis"); }
}
