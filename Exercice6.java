package Tp3;
 class Voiture {
    String marque;
    double vitesse;

    public void accelerer(double vitesse_augmente) {
       if(this.vitesse+vitesse_augmente<240) 
    	   this.vitesse=this.vitesse+vitesse_augmente;
       else
    	   this.vitesse=240;
    }

    public void freiner(double vitesse_diminu) {
    	if(this.vitesse-vitesse_diminu>=0) 
     	   this.vitesse=this.vitesse-vitesse_diminu;
        else
     	   this.vitesse=0;
    }
    
}


public class Exercice6 {

	public static void main(String[] args) {
		Voiture v1=new Voiture();
		v1.marque="toyota";
		v1.vitesse=40;
		System.out.println("la vitesse avant l\'acceleration est "+v1.vitesse+" Km/h");
		v1.accelerer(100.0);
		System.out.println("la vitesse apres l\'acceleration est "+v1.vitesse+" Km/h");
		v1.freiner(50.0);
		System.out.println("la vitesse apres le freine est "+v1.vitesse+" Km/h");



	}

}
