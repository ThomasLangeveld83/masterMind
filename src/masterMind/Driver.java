package masterMind;

public class Driver {
	public static void main(String[] args) {

		Code codes = new Code();
//		userInput inputs = new userInput();

		// opzet van het spel

		String[] code = codes.maakWillekeurigeCode();

		String[] kleurenCheck = { "wit", "niks", "zwart" };

		
		for (String debug : code) {
			System.out.println(debug);
		}

		// Begin het spel

		for (int ronde = 0; ronde < 10 && !codes.heeftGewonnen; ronde++) {

			String[] pogingen = codes.vraagUserInput();

			String[] codeChecks = codes.controleerKleurInCode();

			boolean checkOfGewonnen = codes.controleerOfUserHeeftGewonnen(codeChecks);

			if (checkOfGewonnen != true) {
				System.out.println(" ");
				System.out.println("hier heb je de tussendoorse check: ");
				System.out.print(" ");
			}

			for (String check : codeChecks) {
				System.out.print(check + " ");
			}
			System.out.println(" ");

			if (checkOfGewonnen == true) {
				ronde = 10;

				if (checkOfGewonnen == true) {
					System.out.println(" ");
					System.out.println("Je hebt de code gekraakt! Gefeliciteerd! Het was inderdaad: ");
					for (String winCode : code) {
						System.out.print(winCode + " ");
					}
				}
			}

			else if (ronde == 9) {
				System.out.println(" ");
				System.out.println("je hebt verloren! Wat jammer :(, "
						+ "je mag het opnieuw proberen of je mag de pot op, domme sukkel");
				System.out.println("de code was: ");
				for (String verliesCode : code) {
					System.out.print(verliesCode + " ");

				}
			}
		}
	}
}
