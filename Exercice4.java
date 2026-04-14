package Tp3;
   class NombreComplexe{
	   public float reel,img;
	   public NombreComplexe(float x,float y)
	   {
		   this.reel=x;
		   this.img=y;
	   }
	   public NombreComplexe Addition(NombreComplexe b)
	   {
		   NombreComplexe x=new NombreComplexe(0,0);
		   x.img=this.img+b.img;
		   x.reel=this.reel+b.reel;
		   return x;
		   
	   }
	   public NombreComplexe Multiplication(NombreComplexe a)
	   {
		   NombreComplexe x=new NombreComplexe(0,0);
		   x.img=this.reel*a.img+this.img*a.reel;
		   x.reel=this.reel*a.reel-this.img*a.img;
		   return x;
	   }
	   public  void Afficher() {
		   System.out.println(this.reel+" + "+this.img+" i");
	   }
   }
public class Exercice4 {

	public static void main(String[] args) {
		NombreComplexe a=new NombreComplexe(5,-7);
		System.out.println("Le premier point :");
		a.Afficher();
		NombreComplexe b=new NombreComplexe(8,2);
		System.out.println("Le deuxieme point :");
		b.Afficher();
		NombreComplexe c;
		c=a.Addition(b);
		System.out.println("L\'addition de deux point :");
		c.Afficher();
		NombreComplexe d;
		d=a.Multiplication(b);
		System.out.println("La multiplication de deux point :");
		d.Afficher();

	}

	
}
