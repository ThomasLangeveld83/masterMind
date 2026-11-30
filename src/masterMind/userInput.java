package masterMind;

import java.util.Scanner;

public class userInput extends Driver {
	/**
	 * user input is nodig om het spel te spelen en de kleurencode te kraken
	 * @try zet om een code die waarschijnlijk een exception kan veroorzaken.
	 * @catch zorgt ervoor dat de exception niet triggered en een oplossing word gemaakt.
	 * @return geeft waarde van user input (pogingen terug aan de Driver om gecheckt te worden.
	 */

	public String[] vraagUserInput() {
		String[] kleuren = { "rood", "blauw", "paars", "groen", "geel", "bruin" };

		Scanner sc = new Scanner(System.in);

		String[] pogingen = new String[4];
		for (int pogingenTelling = 0; pogingenTelling < pogingen.length; pogingenTelling++) {
			try 
			{
				pogingen[pogingenTelling] = sc.next();
			} 
			catch (Exception ex) 
			{
				System.out.println("je hebt een verkeerde kleur gekozen of de kleur verkeerd gespeld probeer nog een keer alsjeblieft");
				pogingenTelling--;
			}
		}
		return pogingen;

	}

}
