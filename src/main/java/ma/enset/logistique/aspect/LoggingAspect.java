package ma.enset.logistique.aspect;
import java.util.logging.*;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
@Aspect
@DeclarePrecedence("ma.enset.logistique.aspect.LoggingAspect, ma.enset.logistique.aspect.SecurityAspect")
public class LoggingAspect {
  private static final Logger LOG = Logger.getLogger(LoggingAspect.class.getName());
  @Around("execution(public * ma.enset.logistique.model..*(..)) || execution(public * ma.enset.logistique.strategy..*(..)) || execution(public * ma.enset.logistique.adapter..*(..)) || execution(public * ma.enset.logistique.decorator..*(..)) || execution(public * ma.enset.logistique.observer..*(..))")
  public Object journaliser(ProceedingJoinPoint appel) throws Throwable {
    String nom = appel.getSignature().getDeclaringType().getSimpleName()+"."+appel.getSignature().getName();
    try { Object resultat=appel.proceed(); LOG.info(nom+" - SUCCESS"); return resultat; }
    catch (Throwable e) { LOG.log(Level.SEVERE,nom+" - EXCEPTION",e); throw e; }
  }
}
