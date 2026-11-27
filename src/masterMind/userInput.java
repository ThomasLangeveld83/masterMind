package masterMind;

import java.util.Scanner;

public class userInput extends Driver {
	
	public String[] vraagUserInput() {
		Scanner console = new Scanner(System.in);
		
		String[] pogingen = new String[4];
		for (int pogingenTelling = 0; pogingenTelling < pogingen.length; pogingenTelling++) {
			try {
			pogingen[pogingenTelling] = console.next();;
			}
			catch(Exception ex){
				
				System.out.println("je hebt een verkeerde kleur gekozen probeer nog een keer alsjeblieft");
			}
		}
		return pogingen;
		
		
	}

}
