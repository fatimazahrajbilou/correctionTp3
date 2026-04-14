package Tp3;
import java.util.Scanner ;
 class Point{
	public double x,y;
	public Point()
	{
		this.x=0.0;
		this.y=0.0;
	}
	public Point(double a,double b) {
		this.x=a;
		this.y=b;
	}
	public void Afficher()
	{
		System.out.println("les coordonnes du point sont X= "+this.x+" et Y= "+this.y);
	}
	public void Deplacer(double dx,double dy)
	{
		this.x=this.x+dx;
		this.y=this.y+dy;
	}
	public double Distance()
	{
		double d=Math.sqrt(Math.pow(this.x, 2)+Math.pow(this.y, 2));
		return d;
	}
}

public class Exercice1 {

	public static void main(String[] args) {
		Point p1=new Point(5.4,2.2);
		p1.Afficher();
		Scanner input=new Scanner(System.in);
		System.out.println("Entrer les valeurs de dx et dy :");
		double dx=input.nextDouble();
		double dy=input.nextDouble();
		p1.Deplacer(dx,dy);
		System.out.println("Apres deplacement :");
		p1.Afficher();
		System.out.println("la distance a l\'origine est "+p1.Distance());
		input.close();
	}

}
