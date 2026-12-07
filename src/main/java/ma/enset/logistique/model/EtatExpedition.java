package ma.enset.logistique.model;
public interface EtatExpedition { void expedier(Expedition e); void confirmerLivraison(Expedition e); void modifierItineraire(Expedition e, Troncon t); String nom(); }
