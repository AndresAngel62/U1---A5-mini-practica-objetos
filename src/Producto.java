public class Producto {

    String nombre;
    int precio;
    int stock;

    public  Producto(String nombre, int precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }



    void mostrarInformacion(){
        System.out.println("Nombre: "+nombre);
        System.out.println("Precio: "+precio);
        System.out.println("Stock: "+stock);
    }

    void calcularValorInventario(){
        System.out.println("valoración"+(stock*precio));
    }
    void hayDisponibilidad(){
        if(stock>0){
            System.out.println("si hay disponibilidad");
        }else{
            System.out.println("no disponibilidad");
        }
    }

    public  int aplicarDescuento(int descuento){
        precio = precio - (precio * descuento / 100);
        return precio;

    }


}
