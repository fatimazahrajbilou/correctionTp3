package Tp3;
class CompteBancaire
{
	int numero;
	double solde;
	public CompteBancaire(int numero,double solde)
	{
		this.numero=numero;
		this.solde=solde;
	}
	public void Deposer(double solde1)
	{
		this.solde=this.solde+solde1;
		System.out.println("Votre depot est bien effectuee "+solde1+" DH");
	}
	public void Retirer(double solde1)
	{
		if (solde1<=this.solde)
			this.solde=this.solde-solde1;
		else
			System.out.println("Solde insuffisant");
		
	}
	public void Transferer(CompteBancaire c,double montant)
	{
		if (montant<=this.solde) {
			this.solde=this.solde-montant;
			c.solde=c.solde+montant;
		}
		else 
			System.out.println("Impossible de faire l\'enversement . Le solde est insuffisant");
	}
	public void AfficherSolde()
	{
		System.out.println("Votre solde est "+this.solde);
	}
	
	
	
	
	
}
public class Exercice5 {

	public static void main(String[] args) {
		CompteBancaire compte1=new CompteBancaire(120245090,5000.0);
		System.out.println("Depot ");
		compte1.Deposer(1000.0);
		compte1.AfficherSolde();
		System.out.println("Retrait");
		compte1.Retirer(1200.0);
		compte1.AfficherSolde();
		CompteBancaire compte2=new CompteBancaire(20488799,1000.0);
		System.out.println("Versement");
		compte1.Transferer(compte2,500.0);
		compte2.AfficherSolde();
	}

}
