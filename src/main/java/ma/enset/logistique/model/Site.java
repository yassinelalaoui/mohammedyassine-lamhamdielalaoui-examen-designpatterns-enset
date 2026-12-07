package ma.enset.logistique.model;
import java.util.Objects;
public record Site(String code, String nom, TypeSite type) {
  public Site { if (code == null || code.isBlank() || nom == null || nom.isBlank() || type == null) throw new IllegalArgumentException("Site invalide"); }
  @Override public boolean equals(Object o) { return o instanceof Site s && code.equals(s.code); }
  @Override public int hashCode() { return Objects.hash(code); }
}
