public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduzca el número de escalones: ");
        int numEscalones=Integer.parseInt(System.console().readLine());
        System.out.print("Introduzca la altura de cada escalón: ");
        int alturaEscalones=Integer.parseInt(System.console().readLine());
        for (int i =0; i<=alturaEscalones*numEscalones;i++){
            for (int j=0;j<alturaEscalones*numEscalones;j++){
                if (j%alturaEscalones==0 && j<i)
                System.out.print("****");
            }
            System.out.println();
        }
    }
}
