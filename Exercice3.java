package Tp3;
class Etudiant{
	public String cne;
	public double note;
	public Etudiant(String cne, double note) {
        this.cne = cne;
        this.note = note;
    }
	public boolean estAdmis()
	{
		if (this.note>=10)
			return true;
		else 
			return false;
	}
	public String toString() {
	    return "Étudiant avec CNE " + this.cne + " a obtenu la note " + this.note;
	}

}

public class Exercice3 {

	public static void main(String[] args) {
	      Etudiant e1 = new Etudiant("CNE123", 12.5);
	      Etudiant e2 = new Etudiant("CNE456", 8.0);
	      if (e1.estAdmis()==true) {
	            System.out.println(e1.toString() + " est admis");
	        } else {
	            System.out.println(e1.toString() + " non admis");
	        }

	        if (e2.estAdmis()) {
	            System.out.println(e2.toString() + " est Admis");
	        } else {
	            System.out.println(e2.toString() + " non admis");
	        }
	    }

	}

