package h1;

public class H1_main {
	public static void main (String[] args) {
		
		int zone = 3;
		double price = 0.0;
		
		switch (zone) {
		case 1:
			price = 2.00;
			break;
			
		case 2:
			price = 2.00 + 0.35;
			break;
			
		case 3:
		case 4:
			price = 2.00 + 0.50;
			
		case 5:
			price = 2.00 + 0.70;
			break;
			
			default:
				price = 4.00;
				break;
				
				
		}
		
		System.out.println("Zonen: " + zone);
		System.out.println("Preis: " + price + " €");
		
	}

}
