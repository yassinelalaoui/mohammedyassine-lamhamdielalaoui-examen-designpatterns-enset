package ma.enset.logistique.security;
public final class ContexteSecurite {
  private static final ThreadLocal<Role> ROLE = new ThreadLocal<>();
  private ContexteSecurite() {}
  public static void definir(Role role) { if (role == null) ROLE.remove(); else ROLE.set(role); }
  public static Role courant() { return ROLE.get(); }
  public static void effacer() { ROLE.remove(); }
}
