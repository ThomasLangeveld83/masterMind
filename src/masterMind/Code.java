package masterMind;

import java.util.Random;
import java.util.Scanner;

public class Code extends Driver {

	Scanner sc = new Scanner(System.in);
	
	String[] kleuren = { "rood", "blauw", "paars", "groen", "geel", "bruin" };
	String[] kleurenCheck = { "wit", "niks", "zwart" };
	String[] randomKleuren = new String[4];
	String[] pogingen = new String[4];
	String[] checks = new String[4];
	boolean heeftGewonnen = false;
	
	/**
	 * maakt een lijst aan met van 4 Strings (kleuren) die willekeurig genoeg worden
	 * gekozen uit 6 verschillende kleuren. met de return word de waardes van de
	 * lijst toegevoegd aan de Driver waarmee je het spel kan spelen.
	 */

	public String[] maakWillekeurigeCode() {
		Random rand = new Random();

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
	
	/**
	 * controleert de pogingen van user input hierboven doormiddel van .equals en de randomKleuren variabel vand de eerste method.
	 * @return checks, om de user te laten zien welke pogingen wel en niet goed zijn doormiddel van niks, zwart of wit.
	 */

	public String[] controleerKleurInCode() {

		for (int numering = 0; numering < pogingen.length; numering++) {
			checks[numering] = kleurenCheck[1];

			if (pogingen[numering].equals(randomKleuren[numering])) {
				checks[numering] = kleurenCheck[2];
			} else {
				for (String witCheck : randomKleuren) {
					if (pogingen[numering].equals(witCheck)) {
						checks[numering] = kleurenCheck[0];
					}
				}
			}
		}

		return checks;
	}

	/**
	 * deze method zorgt ervoor dat er word gekeken dat alle checks van vorige method wel de value 'zwart' hebben gekregen en daarmee de value van heeftgewonnen terug te geven.
	 * @param codeChecks zorgt ervoor dat de checks kunnen worden nagekegen voor de aangebonden value 'zwart'.
	 * @return boolean heeftGewonnen om te zien of het spel is afgelopen of niet.
	 */
	
	public boolean controleerOfUserHeeftGewonnen(String[] codeChecks, int ronde) {

		heeftGewonnen = true;
		for (int winCheck = 0; winCheck < 4; winCheck++) {
			if (codeChecks[winCheck] != kleurenCheck[2]) {
				heeftGewonnen = false;
			}
		}
		
		if (heeftGewonnen != true) {
			System.out.println(" ");
			System.out.println("hier heb je de tussendoorse check: ");
			System.out.print(" ");
		}

		for (String check : codeChecks) {
			System.out.print(check + " ");
		}
		
		System.out.println(" ");

		if (heeftGewonnen == true) {
			ronde = 10;

			if (heeftGewonnen == true) {
				System.out.println(" ");
				System.out.println("Je hebt de code gekraakt! Gefeliciteerd! Het was inderdaad: ");
				for (String winCode : randomKleuren) {
					System.out.print(winCode + " ");
				}
			}
		}

		else if (ronde == 9) {
			System.out.println(" ");
			System.out.println("je hebt verloren! Wat jammer :(, "
					+ "je mag het opnieuw proberen of je mag de pot op, domme sukkel");
			System.out.println("de code was: ");
			for (String verliesCode : randomKleuren) {
				System.out.print(verliesCode + " ");
			}
		}

		return heeftGewonnen;
	}
}