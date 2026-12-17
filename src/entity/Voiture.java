package entity;

import java.io.Serializable;

public class Voiture implements Serializable{
	private String carburant ;
	private String matricule ;
	private int puissance ;
	public Voiture() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Voiture(String carburant, String matricule, int puissance) {
		super();
		this.carburant = carburant;
		this.matricule = matricule;
		this.puissance = puissance;
	}
	public String getCarburant() {
		return carburant;
	}
	public void setCarburant(String carburant) {
		this.carburant = carburant;
	}
	public String getMatricule() {
		return matricule;
	}
	@Override
	public String toString() {
		return "Car [carburant=" + carburant + ", matricule=" + matricule + ", puissance=" + puissance + "]";
	}
	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}
	public int getPuissance() {
		return puissance;
	}
	public void setPuissance(int puissance) {
		this.puissance = puissance;
	}
	

}
