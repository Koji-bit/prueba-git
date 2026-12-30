package inicio;

import java.util.Random;
import java.util.Scanner;

public class EjercicioNave_StarWars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Random rn = new Random();
		
		int opcionMenu = 0;
		int controlMenu = 0;
		
		// 0-50 dispara Halcón
		//51-100 dispara Imperio
		int azarDisparo = 0;
		//esto es el daño de 2 a 10
		int ataqueHalcon = 0;
		int ataqueImperio = 0;
		
		//esta variable es para ver si hay racha o no
		int azarRacha = 0;
		//probabilidad de racha
		int habilidadRachaHalcon = 0;
		int habilidadRachaImperio = 0;
		
		//numero de disparos en la racha
		int numeroDisparosRachaHalcon = 0;
		int numeroDisparosRachaImperio = 0;

		//batallas ganadas
		int batallasWinHalcon = 0;
		double batallasPorcentajeHalcon = 0;
		int batallasWinImperio = 0;
		double batallasPorcentajeImperio = 0;
		double batallasTotales = 0;
		
		//contador de disparos
		int contadorDisparosHalcon = 0;
		int contadorDisparosImperio = 0;
		double porcentajeDisparosHalcon = 0;
		double porcentajeDisparosImperios = 0;
		double disparosTotales = 0;

		//contador de iteracion o rondas por asi decirlo
		int contadorIteraciones = 0;
		
		//Variable de
		int vidaHalcon = 0;
		int vidaImperio = 0;
		
		//
		int habilitaTurnoHalcon = 0;
		int habilitaTurnoImperio = 0;

		
		while(controlMenu == 0) {
		System.out.println("-".repeat(50));
		
		System.out.println("opción 1 calcular habilidad de disparo");
		System.out.println("opción 2 calcular habilidad de racha de disparos");
		System.out.println("opción 3 calcular número de disparos en la racha");
		System.out.println("opción 4 empieza la batalla estelar");
		System.out.println("opción 5 mostrar número batallas ganadas y % victorias por el halcón milenario");
		System.out.println("opción 6 mostrar número carreras ganadas y % victorias por la nave imperial");
		System.out.println("opción 7 mostrar número de disparos y % de El halcón milenario");
		System.out.println("opción 8 mostrar número de disparos y % de La nave imperial");
		System.out.println("Opción 0: Salir del programa");
		System.out.println("-".repeat(50));
		
		System.out.println("Introduce la opción");
		opcionMenu = Integer.parseInt(sc.nextLine());
		//bloque switch
		switch (opcionMenu) {
			 case 1:
				 System.out.println("ejecutando opción 1: calcular habilidad de disparo ");
				 //A
				 ataqueHalcon = rn.nextInt(2,11);
				 System.out.println("Daño disparo de halcón: "+ ataqueHalcon+" puntos");
				 //B
				 ataqueImperio = rn.nextInt(2,11);
				 System.out.println("Daño disparo de la nave Imperial: "+ ataqueImperio+" puntos");

				 System.out.println("-".repeat(50));
				 break;
				 
			 case 2:
				 System.out.println("ejecutando opción 2: habilidad de racha de disparos ");
				 
				 //A
				 habilidadRachaHalcon = rn.nextInt(50,81);
				 System.out.println("Probabilidad de racha de halcón: "+ habilidadRachaHalcon+" puntos");
				 //B
				 habilidadRachaImperio = rn.nextInt(50,81);
				 System.out.println("Probabilidad de racha de la nave Imperial: "+ habilidadRachaImperio+" puntos");
				 
				 
				 System.out.println("-".repeat(50));
				 break;
			 case 3:
				 System.out.println("ejecutando opción 3 número de disparos en la racha ");
				 
				 //A
				 numeroDisparosRachaHalcon = 5+rn.nextInt(2,6);
				 System.out.println("Número de disparos Halcón: "+ numeroDisparosRachaHalcon+" puntos");
				 //B
				 numeroDisparosRachaImperio = rn.nextInt(2,6);
				 System.out.println("Número de disparos racha Imperio: "+ numeroDisparosRachaImperio+" puntos");
				 
				 System.out.println("-".repeat(50));

				 break;
			 case 4:
				 System.out.println("ejecutando opción 4 empieza la batalla estelar");
				 //reset
				 vidaHalcon = 100;
				 vidaImperio = 100;
				 contadorIteraciones = 0;
				 
				 //empieza la batalla
				 while (vidaHalcon > 0 && vidaImperio > 0) {
					//reset turnos
					 habilitaTurnoHalcon = 0;
					 habilitaTurnoImperio = 0;
					 //ver quien dispara
					azarDisparo = rn.nextInt(100);
					if(azarDisparo<50) {
						habilitaTurnoHalcon = 10;
						
					}else if(azarDisparo>=50) {
						habilitaTurnoImperio = 10;
						
					}
					
					
					//disparos
					if(habilitaTurnoHalcon==10) {
						System.out.println("Disparando el Halcón");
						azarRacha = rn.nextInt(100);
						if(habilidadRachaHalcon<azarRacha) {
							System.out.println("Racha Halcón Activa");
							System.out.println("Daño: "+ataqueHalcon);
							System.out.println("Disparos en la racha: "+numeroDisparosRachaHalcon);
							for (int i = 0; i < numeroDisparosRachaHalcon; i++) {
								
								System.out.println("Disparo Halcón");
								vidaImperio-=ataqueHalcon;
								contadorDisparosHalcon++;
								if(vidaImperio<=0) {
									System.out.println("Vida de Imperio: 0");
									//fin de la racha
									//para que no siga restando
								}else {
									System.out.println("Vida del Imperio: "+vidaImperio);
								break;
								}
								
								
							}
							
						}else {
							System.out.println("Racha Halcón NO");
							System.out.println("Daño: "+ataqueHalcon);
							vidaImperio-=ataqueHalcon;
							contadorDisparosHalcon++;
							System.out.println("Vida del Imperio: "+vidaImperio);
							
						}
						
						
						
					}
					//disparos
					if(habilitaTurnoImperio==10) {
						System.out.println("Disparando el Imperio");
						azarRacha = rn.nextInt(100);
						if(habilidadRachaImperio<azarRacha) {
							System.out.println("Racha Imperio Activa");
							System.out.println("Daño: "+ataqueImperio);
							System.out.println("Disparos en la racha: "+numeroDisparosRachaImperio);
							for (int i = 0; i < numeroDisparosRachaImperio; i++) {
								
								System.out.println("Disparo Imperio nº"+i);
								vidaHalcon-=ataqueImperio;
								contadorDisparosImperio++;
								if(vidaHalcon<=0) {
									System.out.println("Vida de Halcón: 0");
									//fin de la racha
									//para que no siga restando
								}else {
									System.out.println("Vida del Imperio: "+vidaHalcon);
								break;
								}
								
								
								
							}
							
						}else {
							System.out.println("Racha Imperio NO");
							System.out.println("Daño: "+ataqueImperio);
							vidaHalcon-=ataqueImperio;
							contadorDisparosImperio++;
							System.out.println("Vida del Imperio: "+vidaHalcon);
							
						}
						System.out.println("/".repeat(50));
					}
					
				}
				if(vidaHalcon>0) {
					batallasWinHalcon++;
					System.out.println("Gana el Halcón");
						
				}else if(vidaImperio>0) {
					batallasWinImperio++;
					System.out.println("Gana el Imperio");
				}else {
					System.out.println("Empate entre naves");
				}
				 
				 break;
			 case 5:
				 System.out.println("ejecutando opción 5 mostrar número batallas ganadas y % victorias por el halcón milenario ");
				 System.out.println("Número de batallas ganadas Halcón: "+batallasWinHalcon);
				 batallasTotales = batallasWinHalcon+batallasPorcentajeImperio;
				 batallasPorcentajeHalcon = 100*batallasWinHalcon/batallasTotales;
				 System.out.println("Porcentaje de batallas ganadas Halcón: "+batallasPorcentajeHalcon);

				 
				 break;
			 case 6:
				 System.out.println("ejecutando opción 6 mostrar número carreras ganadas y % victorias por la nave imperial");
				 System.out.println("Número de batallas ganadas Imperio: "+batallasWinImperio);
				 //necesitamos las batallas totales
				 batallasTotales = batallasWinImperio+batallasPorcentajeHalcon;
				 //ahora ya sacamos el %
				 batallasPorcentajeImperio = 100*batallasWinImperio/batallasTotales;
				 System.out.println("Porcentaje de batallas ganadas Halcón: "+batallasPorcentajeHalcon);

				 break;
			 case 7:
				 System.out.println("ejecutando opción 7 mostrar número de disparos y % de El halcón milenario");
				 System.out.println("Número de disparos del Halcón: "+contadorDisparosHalcon);
				//necesitamos las batallas totales
				 disparosTotales = contadorDisparosHalcon+contadorDisparosImperio;
				 //ahora ya sacamos el %
				 porcentajeDisparosHalcon = 100*contadorDisparosHalcon/batallasTotales;
				 System.out.println("Porcentaje de disparos del Halcón: "+porcentajeDisparosHalcon);
				 
				 break;
			 case 8:
				 System.out.println("ejecutando opción 8 mostrar número de disparos y % de La nave imperial");
				 System.out.println("Número de disparos del Imperio: "+contadorDisparosHalcon);
				 //necesitamos las batallas totales
				 disparosTotales = contadorDisparosImperio+contadorDisparosHalcon;
				 //ahora ya sacamos el %
				 porcentajeDisparosImperios = 100*contadorDisparosImperio/batallasTotales;
				 System.out.println("Porcentaje de disparos del Imperio: "+porcentajeDisparosImperios);
					 
				 break;
			 case 0:
				 System.out.println("ejecutando opción 0 ");
				 controlMenu = 10;
				 break;
				 
				 
			 default:
				 System.out.println("Opción no encontrada");
				 break;
			}
	}
	System.out.println("Fin del programa");

	}

}
