package ma.enset.logistique.model;
public record Colis(String reference, double poids) {
  public Colis { if (reference == null || reference.isBlank()) throw new IllegalArgumentException("Référence obligatoire"); if (!Double.isFinite(poids) || poids <= 0) throw new IllegalArgumentException("Poids strictement positif et fini"); }
}
