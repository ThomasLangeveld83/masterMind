package masterMind;

import java.util.Scanner;
import java.util.Random;

public class Driver {
	public static void main(String[] args) {
		
		Code codes = new Code();
		userInput inputs = new userInput();
		
		// opzet van het spel
		
		String[] code = codes.maakWillekeurigeCode();
		
		String[] kleurenCheck = { "wit", "niks", "zwart" };

		String[] checks = new String[4];

		boolean heeftGewonnen = false;

		// Begin het spel

		for (int ronde = 0; ronde < 10; ronde++) {
//			System.out.println(" ");
			System.out.println("vul 4 kleuren in, je hebt de keuze uit rood, blauw, geel, bruin, paars en groen!");
			
			String[] pogingen = inputs.vraagUserInput();

			for (int numering = 0; numering < 4; numering++) {
				checks[numering] = kleurenCheck[1];

				if (pogingen[numering].equals(code[numering])) {
					checks[numering] = kleurenCheck[2];
				} else {
					for (int witCheck = 0; witCheck < 4; witCheck++) {
						if (pogingen[numering].equals(code[witCheck])) {
							checks[numering] = kleurenCheck[0];
						}
					}
				}

				heeftGewonnen = true;
				for (int winCheck = 0; winCheck < 4; winCheck++) {
					if (checks[winCheck] != kleurenCheck[2]) {
						heeftGewonnen = false;
					}
				}

				if (heeftGewonnen == true) {
					ronde = 10;
				}
			}
			System.out.println(" ");
			System.out.println("hier heb je de tussendoorse check: ");
			System.out.print(" ");

			for (int tussenChecks = 0; tussenChecks < 4; tussenChecks++) {
				System.out.print(checks[tussenChecks] + " ");
			}
			System.out.println(" ");

			if (heeftGewonnen == true) {
				System.out.println(" ");
				System.out.println("Je hebt de code gekraakt! Gefeliciteerd! Het was inderdaad: ");
				for (int winCode = 0; winCode < 4; winCode++) {
					System.out.print(code[winCode] + " ");
				}

			} else if (ronde == 9) {
				System.out.println(" ");
				System.out.println(
						"je hebt verloren! Wat jammer :(, je mag het opnieuw proberen of je mag de pot op, domme sukkel");
			}
		}
	}
}
