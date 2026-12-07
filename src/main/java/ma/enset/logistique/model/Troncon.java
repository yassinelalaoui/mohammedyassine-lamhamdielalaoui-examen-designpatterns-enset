package ma.enset.logistique.model;
public final class Troncon {
  private final Site siteDepart; private final Site siteArrivee; private final double distance; private PolitiqueTarifaire politiqueTarifaire;
  public Troncon(Site depart, Site arrivee, double distance, PolitiqueTarifaire politique) { if(depart==null||arrivee==null||depart.equals(arrivee)) throw new IllegalArgumentException("Sites invalides"); if(!Double.isFinite(distance)||distance<=0) throw new IllegalArgumentException("Distance invalide"); if(politique==null) throw new IllegalArgumentException("Politique obligatoire"); this.siteDepart=depart; this.siteArrivee=arrivee; this.distance=distance; this.politiqueTarifaire=politique; }
  public Site siteDepart(){return siteDepart;} public Site siteArrivee(){return siteArrivee;} public double distance(){return distance;} public PolitiqueTarifaire politiqueTarifaire(){return politiqueTarifaire;}
  public void changerPolitique(PolitiqueTarifaire p){ if(p==null) throw new IllegalArgumentException("Politique obligatoire"); politiqueTarifaire=p; }
  public double cout(double poids){return politiqueTarifaire.calculerCout(poids,distance);}
}
