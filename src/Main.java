import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Producto pro1 =new Producto("roca",100,100);
        pro1.mostrarInformacion();
        pro1.calcularValorInventario();
        pro1.hayDisponibilidad();
        System.out.print("inglese el descuento");
        int descuento = sc.nextInt();
        pro1.aplicarDescuento(descuento);
        pro1.mostrarInformacion();

        Producto pro2 = new Producto("papel",25,50);
        pro2.mostrarInformacion();
        pro2.calcularValorInventario();
        pro2.hayDisponibilidad();
        System.out.print("Ingrese el descuento: ");
        descuento = sc.nextInt();
        pro2.aplicarDescuento(descuento);
        pro2.mostrarInformacion();

        Producto pro3 = new Producto("tijeras",80,30);
        pro3.mostrarInformacion();
        pro3.calcularValorInventario();
        pro3.hayDisponibilidad();
        System.out.print("Ingrese el descuento: ");
        descuento = sc.nextInt();
        pro3.aplicarDescuento(descuento);
        pro3.mostrarInformacion();



    }





}



