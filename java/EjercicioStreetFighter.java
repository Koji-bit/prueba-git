package inicio;

import java.util.Random;
import java.util.Scanner;

public class EjercicioStreetFighter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Random rn = new Random();
		
		int opcionMenu = 0;
		int controlMenu = 0;
		int vidaRyu = 0;
		int vidaKen = 0;
		int ataqueRyu = 0;
		int ataqueKen = 0;
		int contadorVictoriasRyu = 0;
		int contadorVictoriasKen = 0;
		int contadorIteraciones = 0;



		
		while(controlMenu == 0) {
		System.out.println("-".repeat(50));
		
		System.out.println("Opción 1: Combato entre Ryu y ken ");
		System.out.println("Opción 2: Visualizar victorias Ryu");
		System.out.println("Opción 3: Visualizar victorias Ken");
		System.out.println("Opción 4: Reserva");
		System.out.println("Opción 5: Reserva");
		System.out.println("Opción 6: Reserva");
		System.out.println("Opción 7: Reserva");
		System.out.println("Opción 0: Salir del programa");
		System.out.println("-".repeat(50));
		
		System.out.println("Introduce la opción");
		opcionMenu = Integer.parseInt(sc.nextLine());
		//bloque switch
		switch (opcionMenu) {
			 case 1:
				 System.out.println("ejecutando opción 1: Combato entre Ryu y ken ");
				 vidaKen = 100;
				 vidaRyu = 100;
				 contadorIteraciones = 0;
				 while(vidaRyu >0 && vidaKen >0) {
					 contadorIteraciones++;
					 System.out.println("Ronda Nº "+ contadorIteraciones);
					 //damos random a los ataques
					 ataqueRyu = rn.nextInt(31);
					 ataqueKen = rn.nextInt(31);
					
					 //Ataca Ryu y Printeamos los daños
					 System.out.println("Ryu ataca con: "+ataqueRyu);
					
					 //restamos daño
					 vidaKen -= ataqueRyu;
					
					 //enseñamos la vida restante de ken
					 System.out.println("Ken tiene vida: "+vidaKen);
					
					 //Turno de Ken y Printeamos los daños
					 if(vidaKen >0) {
						 System.out.println("Ken ataca con: "+ataqueKen);
						 vidaRyu -= ataqueKen;
						 System.out.println("Ryu tiene vida: "+vidaRyu);

					 }
					 //separador
					 System.out.println("-".repeat(50));
					 
				 }
				 //Quien gana?
				 if( vidaRyu > 0 ) {
					 System.out.println("Victorias para Ryu ");
					 contadorVictoriasRyu++;
				 }
				 else if( vidaKen > 0 ) {
					 System.out.println("Victorias para Ken ");
					 contadorVictoriasKen++;
				 }
				 else {
					 System.out.println("Empate");
				 }
				 
				 System.out.println("Fin del Combate ");
				 break;
				 
			 case 2:
				 System.out.println("ejecutando opción 2: Visualizar victorias Ryu ");
				 System.out.println("Contador de victorias Ryu: "+contadorVictoriasRyu);
				 
				 break;
			 case 3:
				 System.out.println("ejecutando opción 3 ");
				 System.out.println("Contador de victorias Ken: "+contadorVictoriasKen);


				 break;
			 case 4:
				 System.out.println("ejecutando opción 4 ");
				 break;
			 case 5:
				 System.out.println("ejecutando opción 5 ");
				 break;
			 case 6:
				 System.out.println("ejecutando opción 6 ");
				 break;
			 case 7:
				 System.out.println("ejecutando opción 7 ");
				 break;
			 case 0:
				 System.out.println("ejecutando opción 0 ");
				 controlMenu = 10;
				 break;
				 
				 
			 default:
				 System.out.println("Opción no encontrada");
				 break;
			}
		System.out.println("Fin de la opcion");
	}
	System.out.println("Fin del programa");

	}

}
