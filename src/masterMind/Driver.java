package masterMind;

public class Driver {
	public static void main(String[] args) {

		Code codes = new Code();

		String[] code = codes.maakWillekeurigeCode();
		// maak de willekeurige genoege code aan
		
//		for (String debug : code) {
//			System.out.println(debug);
//		}

		// Begin het spel

		for (int ronde = 0; ronde < 10 && !codes.heeftGewonnen; ronde++) {

			String[] pogingen = codes.vraagUserInput();
			//user input word aangevraagd en word gekeken of het wel een van de kleuren is die gebruikt mag worden.

			String[] codeChecks = codes.controleerKleurInCode();
			//controleert de user input van hierboven met de willekeurige code om te zien of je poging wel in de code zit.

			boolean checkOfGewonnen = codes.controleerOfUserHeeftGewonnen(codeChecks, ronde);
			//checkt of je wel of niet hebt gewonnen en om dan het spel af te maken of niet.

		}
	}
}
