package masterMind;

import java.util.Random;

public class Code extends Driver {
	/**
	 * maakt een lijst aan met van 4 Strings (kleuren) die willekeurig genoeg worden gekozen uit 6 verschillende kleuren.
	 * met de return word de waardes van de lijst toegevoegd aan de Driver waarmee je het spel kan spelen.
	 */
	
	String[] kleuren = { "rood", "blauw", "paars", "groen", "geel", "bruin" };

	public String[] maakWillekeurigeCode() {
		Random rand = new Random();

		String[] randomKleuren = new String[4];
		for (int randomTelling = 0; randomTelling < randomKleuren.length; randomTelling++) {
			randomKleuren[randomTelling] = kleuren[rand.nextInt(6)];

		}
		return randomKleuren;
	}
}

