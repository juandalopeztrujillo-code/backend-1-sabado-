package aplication;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello world");

        String nombre = "Juan David";
        int edad = 17;
        boolean masculino = true;

        System.out.println("Hi, my name is " + nombre);
        System.out.println("I am " + edad);
        System.out.println("Am I male? Of course its " + masculino);

        int año_actual = 2026;
        final int AÑO_NACIMIENTO = 2009;
        int calculo_edad = año_actual - AÑO_NACIMIENTO;

        System.out.println("By maths I can calculate I am: " + calculo_edad);

        for(int i = 1; i < 11; i++){
            System.out.println(i);
        }





    }
}
