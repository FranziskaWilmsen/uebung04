package h2;

public class H2_main {

	public static void main (String[]args) {
		
		boolean x= false;
		boolean y= false;
		boolean a= false;
		boolean b= false;
		boolean c= false;
		
		int input= 10;
		
		
		if (input== 10 || input==11) {
			x=true;
		} else {
			x=false;
		}
		
		if (input==11 || input==1) {
			y=true;
		}else {
			y=false;
		}
		
		boolean E1= x==true;
		boolean E2= y==true;
		boolean E3= x!=y;
		
		if (E1 && E2) {
			a=true;
		}else {
			a=false;
		}
		
		if (E1 || E3) {
			b=true;
		}else {
			b=false;
		}
		
		if (x && !y || !x && !y) {
			c=true;
		} else {
			c=false;
		}
		
		System.out.println ("Der Wert von x ist: "+x);
		System.out.println ("Der Wert von y ist: "+y);
		System.out.println ("Der Wert von a ist: "+a);
		System.out.println ("Der Wert von b ist: "+b);
		System.out.println ("Der Wert von c ist: "+c);
	}
}
