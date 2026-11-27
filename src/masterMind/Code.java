package masterMind;

import java.util.Random;

public class Code extends Driver {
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
