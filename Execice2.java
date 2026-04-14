package Tp3;

class Rectangle
{
	public float largeur,hauteur;
	public Rectangle(float l,float h)
		{
			this.largeur=l;
			this.hauteur=h;
		}
		public float surface()
		{
			float s=this.hauteur*this.largeur;
			return s;
		}
		public float Perimetre()
		{
			float p=2*(this.largeur+this.hauteur);
			return p;
		}
		

}

public class Execice2 {

	public static void main(String[] args) {
		Rectangle r1=new Rectangle(2,4);
		System.out.println("La surface de rectangle est "+r1.surface());
		System.out.println("Le perimetre de rectangle est "+r1.Perimetre());

	}

}
