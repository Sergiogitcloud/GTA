package MetodosAgiles;

import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {
        String Preguntas,Respuesta,volver,pregunta1;
        Scanner myScanner=new Scanner(System.in);
        System.out.println("Que tematica quieres las preguntas :HISTORIA , MATEMATICAS , LITERATURA , MUSICA , DEPORTES");
        Preguntas = myScanner.nextLine().toUpperCase();
        switch (Preguntas) {
            case "HISTORIA":
                System.out.println("Quien fue el primer emperador Romano : A.Julio Cesar B. Augusto C . Nerón D.Trajano");
                Respuesta=myScanner.nextLine().toUpperCase();
                if(Respuesta.equals('B')){
                    System.out.println("Respuesta Correcta!!!!");
                }else{
                    System.out.println("Respuesta Incorrecta");
                }
                break;
            case "MATEMATICAS":
                System.out.println("¿Cuál es la raiz Cuadrada de 144? A.10 B. 11 C. 12 D. 14");
                Respuesta=myScanner.nextLine().toUpperCase();
                if(Respuesta.equals("C")){
                    System.out.println("Respuesta Correcta!!!!");
                }else{
                    System.out.println("Respuesta Incorrecta");
                }
                
                break;
            case "LITERATURA":
                System.out.println("¿Quien escribio Cien Años de Soledad?: A.Julio Cortáza B.Gabriel Garcia Marquez C .Mario Vargas LLosa D. Isabel Allem");
                Respuesta=myScanner.nextLine().toUpperCase();
                if(Respuesta.equals("B")){
                    System.out.println("Respuesta Correcta!!!!");
                }else{
                    System.out.println("Respuesta Incorrecta");
                }
                break;
            case "MUSICA":
                System.out.println("¿Que banda briánica popularizó Hey Jude?: A.The Rolling Stones B.The beatels C .Queen D. Pink Floyd");
                Respuesta=myScanner.nextLine().toUpperCase();
                if(Respuesta.equals("B")){
                    System.out.println("Respuesta Correcta!!!!");
                }else{
                    System.out.println("Respuesta Incorrecta");
                }
                break;
            case "DEPORTES":
                System.out.println("¿Cual es la duración de un partido oficial de baloncesto de la NBA?: A. 40 B.48 C .60 D. 50");
                Respuesta=myScanner.nextLine().toUpperCase();
                if(Respuesta.equals("B")){
                    System.out.println("Respuesta Correcta!!!!");
                }else{
                    System.out.println("Respuesta Incorrecta");
                }
                
                break;
            default:
                System.out.println("ERROR!! no has introducido una de las tematicas dichas");
        }
        System.out.println("Quieres seguir jugando SI/No");
        volver=myScanner.nextLine().toUpperCase();
        pregunta1=Preguntas;
        
        while (volver.equals("SI")) { 
            System.out.println("Que tematica quieres las preguntas (no puedes volver a elegir la misma tematica):HISTORIA , MATEMATICAS , LITERATURA , MUSICA , DEPORTES");
            Preguntas = myScanner.nextLine().toUpperCase();
            if(Preguntas.equals(pregunta1)){
                System.out.println("ERROR!! no puedes elegir la misma opcion");
                
            }
            
            switch (Preguntas) {
            case "HISTORIA":
                System.out.println("Quien fue el primer emperador Romano : A.Julio Cesar B. Augusto C . Nerón D.Trajano");
                Respuesta=myScanner.nextLine().toUpperCase();
                if(Respuesta.equals('B')){
                    System.out.println("Respuesta Correcta!!!!");
                }else{
                    System.out.println("Respuesta Incorrecta");
                }
                break;
            case "MATEMATICAS":
                System.out.println("¿Cuál es la raiz Cuadrada de 144? A.10 B. 11 C. 12 D. 14");
                Respuesta=myScanner.nextLine().toUpperCase();
                if(Respuesta.equals("C")){
                    System.out.println("Respuesta Correcta!!!!");
                }else{
                    System.out.println("Respuesta Incorrecta");
                }
                
                break;
            case "LITERATURA":
                System.out.println("¿Quien escribio Cien Años de Soledad?: A.Julio Cortáza B.Gabriel Garcia Marquez C .Mario Vargas LLosa D. Isabel Allem");
                Respuesta=myScanner.nextLine().toUpperCase();
                if(Respuesta.equals("B")){
                    System.out.println("Respuesta Correcta!!!!");
                }else{
                    System.out.println("Respuesta Incorrecta");
                }
                break;
            case "MUSICA":
                System.out.println("¿Que banda briánica popularizó Hey Jude?: A.The Rolling Stones B.The beatels C .Queen D. Pink Floyd");
                Respuesta=myScanner.nextLine().toUpperCase();
                if(Respuesta.equals("B")){
                    System.out.println("Respuesta Correcta!!!!");
                }else{
                    System.out.println("Respuesta Incorrecta");
                }
                break;
            case "DEPORTES":
                System.out.println("¿Cual es la duración de un partido oficial de baloncesto de la NBA?: A. 40 B.48 C .60 D. 50");
                Respuesta=myScanner.nextLine().toUpperCase();
                if(Respuesta.equals("B")){
                    System.out.println("Respuesta Correcta!!!!");
                }else{
                    System.out.println("Respuesta Incorrecta");
                }
                
                break;
            default:
                System.out.println("ERROR!! no has introducido una de las tematicas dichas");
        }
        System.out.println("Quieres seguir jugando SI/No");
        volver=myScanner.nextLine().toUpperCase();
        

        }
         myScanner.close();
}
}