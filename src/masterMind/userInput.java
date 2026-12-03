//package masterMind;
//
//import java.util.Scanner;
//
//public class userInput extends Driver {
//	/**
//	 * user input is nodig om het spel te spelen en de kleurencode te kraken.
//	 * @try zet om een code die waarschijnlijk een exception kan veroorzaken.
//	 * @catch zorgt ervoor dat de exception niet triggered en een oplossing word gemaakt.
//	 * @return geeft waarde van user input (pogingen terug aan de Driver om gecheckt te worden.
//	 */
//
//	public String[] vraagUserInput() {
//		String[] kleuren = { "rood", "blauw", "paars", "groen", "geel", "bruin" };
//
//		Scanner sc = new Scanner(System.in);
//
//		String[] pogingen = new String[4];
//		
//		for (int inputMismatch = 0; inputMismatch < pogingen.length; inputMismatch++) {
//			pogingen[inputMismatch] = sc.next();	
//			for (int j = 0; j < pogingen.length; j++) {
//				if (pogingen.equals(kleuren[j])) {
//					inputMismatch = 1;
//					inputMismatch--;
//					System.out.println("sorry, maar input is niet herkend vul opnieuw een kleur in alsjeblieft");
//				}
//			}
//		}
//		
//		return pogingen;
//
//	}
//
//}
