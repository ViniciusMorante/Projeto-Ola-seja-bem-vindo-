package app;

public class AppOla {

	static public void main(String[] args) {
		String message = "Use: Java AppOla <seu nome>";
		if(args.length == 0){
			System.out.println(message);
			System.exit(1);
		}
		
		String msgFormat = "Olá %s, seja bem vindo!";
		System.out.printf(msgFormat, args[0]);
	}
}
