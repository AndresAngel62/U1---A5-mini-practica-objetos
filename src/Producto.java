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
            System.out.println("disponibilidad");
        }else{
            System.out.println("no disponibilidad");
        }
    }

    public void int aplicarDescuento(int ){

    }


}
