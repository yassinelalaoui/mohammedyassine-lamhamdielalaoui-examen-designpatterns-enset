package ma.enset.logistique.observer; import ma.enset.logistique.model.*; public interface ExpeditionObserver { void onEtatChanged(Expedition e,EtatExpedition ancien,EtatExpedition nouveau); }
