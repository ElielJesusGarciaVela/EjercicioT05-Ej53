public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        int altura = 0;
        while (!correcto){
            try{
                altura = Integer.parseInt(System.console().readLine("Introduzca la altura de la figura: "));
                correcto = (altura > 0)?true:false;
                if (!correcto)
                    System.out.println("Introduzca un número entero mayor que 0.");
            } catch (NumberFormatException ex){
                System.out.println("Introduzca un número valido.");
            } catch (Exception e){
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        int contador = 0;
        int aux = altura;
        while (contador != altura){
            for (int i = 0; i < aux; i++){
                System.out.print("*");
            }
            System.out.println("");
            contador++;
            aux--;
        }
    }
}
