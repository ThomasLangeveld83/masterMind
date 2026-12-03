package masterMind;

import java.util.Random;
import java.util.Scanner;

public class Code extends Driver {
	/**
	 * maakt een lijst aan met van 4 Strings (kleuren) die willekeurig genoeg worden
	 * gekozen uit 6 verschillende kleuren. met de return word de waardes van de
	 * lijst toegevoegd aan de Driver waarmee je het spel kan spelen.
	 */

	Scanner sc = new Scanner(System.in);
	String[] pogingen = new String[4];
	String[] kleuren = { "rood", "blauw", "paars", "groen", "geel", "bruin" };
	String[] kleurenCheck = { "wit", "niks", "zwart" };

	String[] checks = new String[4];
	
	

	public String[] maakWillekeurigeCode() {
		Random rand = new Random();

		String[] randomKleuren = new String[4];
		for (int randomTelling = 0; randomTelling < randomKleuren.length; randomTelling++) {
			randomKleuren[randomTelling] = kleuren[rand.nextInt(6)];

		}
		return randomKleuren;
	}

	/**
	 * user input is nodig om het spel te spelen en de kleurencode te kraken.
	 * @return geeft waarde van user input (pogingen terug aan de Driver om gecheckt
	 *         te worden.
	 */

	public String[] vraagUserInput() {
		String[] kleuren = { "rood", "blauw", "paars", "groen", "geel", "bruin" };



		System.out.println("vul 4 kleuren in, je hebt de keuze uit rood, blauw, geel, bruin, paars en groen!");
		for (int inputMismatch = 0; inputMismatch < pogingen.length; inputMismatch++) {

			boolean geldig = false;

			while (geldig == false) {

				String invoer = sc.next();

				for (String kleur : kleuren) {
					if (invoer.equalsIgnoreCase(kleur)) {

						geldig = true;
						pogingen[inputMismatch] = invoer;
					}
				}

				if (geldig == false) {
					System.out.println("sorry, maar input is niet herkend vul opnieuw een kleur in alsjeblieft");

				}
			}
		}
		return pogingen;
	}

	public String[] controleerKleurInCode() {
		
		Code codes = new Code();

		String[] kleurenCheck = { "wit", "niks", "zwart" };

		String[] checks = new String[4];
		
for (int numering = 0; numering < pogingen.length; numering++) {
	checks[numering] = kleurenCheck[1];
	boolean checkKlopt = false;
	
	if(pogingen[numering].equals(code)  {
		checks[numering] = kleurenCheck[2];
	}else {
		for(String witCheck : checks) {
			if(pogingen[witCheck].equals(code))
			checks[numering] = kleurenCheck[0];
		}
	}

		
		
//		for (int numering = 0; numering < 4; numering++) {
//			checks[numering] = kleurenCheck[1];
//
//			if (pogingen[numering].equals(code[numering])) {
//				checks[numering] = kleurenCheck[2];
//			} else {
//				for (int witCheck = 0; witCheck < 4; witCheck++) {
//					if (pogingen[numering].equals(code[witCheck])) {
//						checks[numering] = kleurenCheck[0];

					
				}
				return checks;
			}
		}