package masterMind;

public class Driver {
	public static void main(String[] args) {

		Code codes = new Code();
//		userInput inputs = new userInput();

		// opzet van het spel

		String[] code = codes.maakWillekeurigeCode();

		String[] kleurenCheck = { "wit", "niks", "zwart" };

		for(String debug : code) {
			System.out.print(debug);
		}
			

		boolean heeftGewonnen = false;

		// Begin het spel

		for (int ronde = 0; ronde < 10; ronde++) {
			

			String[] pogingen = codes.vraagUserInput();
			
			String[] codeChecks = codes.controleerKleurInCode();

			heeftGewonnen = true;
			for (int winCheck = 0; winCheck < 4; winCheck++) {
				if (codeChecks[winCheck] != kleurenCheck[2]) {
					heeftGewonnen = false;
				}
			}

			if (heeftGewonnen == true) {
				ronde = 10;
			}

			System.out.println(" ");
			System.out.println("hier heb je de tussendoorse check: ");
			System.out.print(" ");

			for (String check : codeChecks) {
				System.out.print(check + " ");
			}
			System.out.println(" ");

			if (heeftGewonnen == true) {
				System.out.println(" ");
				System.out.println("Je hebt de code gekraakt! Gefeliciteerd! Het was inderdaad: ");
				for (String winCode : code) {
					System.out.print(winCode + " ");
				}

			} else if (ronde == 9) {
				System.out.println(" ");
				System.out.println(
						"je hebt verloren! Wat jammer :(, je mag het opnieuw proberen of je mag de pot op, domme sukkel");
				System.out.println("de code was: ");
				for (String verliesCode : code) {
					System.out.print(verliesCode + " ");

				}
			}
		}
	}
}
