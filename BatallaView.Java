import java.util.Scanner;

public class BatallaView {
    private Scanner scanner;
    
    public BatallaView() {
        this.scanner = new Scanner(System.in);
    }
    
    public String leerNombreJugador() {
        return scanner.nextLine();
    }
    
    public int leerOpcionRol() {
        return scanner.nextInt();
    }
    
    public int leerOpcionMenu() {
        return scanner.nextInt();
    }
    
    public int leerSeleccionEnemigo(int maxEnemigos) {
        return scanner.nextInt();
    }
    
    public int leerSeleccionItem(int maxItems) {
        return scanner.nextInt();
    }
    
    public String leerRespuestaContinuar() {
        return scanner.nextLine();
    }
    
    public void limpiarBuffer() {
        scanner.nextLine();
    }
    
    public void esperarEnter() {
        scanner.nextLine();
    }
}