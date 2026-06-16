package Proyecto;

/**
 *
 * @author kira
 */
public class VentasModelo {
    // Volvemos a usar tu clase genérica para almacenar las ventas
    private Lista<Venta> listaVentas;
    private int contadorId; // Controla los IDs automáticos de cada venta

    public VentasModelo() {
        this.listaVentas = new Lista<>();
        this.contadorId = 1;
    }

    public Lista<Venta> getListaVentas() {
        return listaVentas;
    }

    public void registrarVenta(Venta nuevaVenta) {
        nuevaVenta.setId(contadorId); // Asignamos ID único consecutivo
        contadorId++;
        
        // Calculamos el total de la venta recorriendo sus pedidos por punteros
        float totalCalculado = calcularTotalVenta(nuevaVenta);
        nuevaVenta.setTotal(totalCalculado);
        
        // Guardamos la venta en tu estructura genérica original
        listaVentas.agregarNodo(nuevaVenta);
    }
    
    /**
     * Busca una venta específica en el historial recorriendo tu lista genérica
     */
    public Venta buscarVenta(int idABuscar) {
        Nodo<Venta> actual = listaVentas.getLista(); // Obtenemos el primer nodo de tu lista
        
        while (actual != null) {
            if (actual.getValor().getId() == idABuscar) {
                return actual.getValor(); // Retorna la venta encontrada
            }
            actual = actual.getSig(); // Avanza al siguiente nodo de la lista genérica
        }
        
        return null; // Si no la encuentra
    }

    
    public float calcularTotalVenta(Venta venta) {
        float suma = 0.0f;
        // Apuntamos al primer pedido de la venta (puntero manual)
        Pedido actualPedido = venta.getPrimerPedido(); 
        
        while (actualPedido != null) {
            suma += (actualPedido.getPrecio() * actualPedido.getCantidad());
            actualPedido = actualPedido.getSig(); 
        }
        
        return suma;
    }

    public boolean editarMetodoPagoVenta(int id, String nuevoMetodoPago) {
        Venta encontrada = buscarVenta(id);
        
        if (encontrada != null) {
            encontrada.setMetodoPago(nuevoMetodoPago);
            return true;
        }
        return false;
    }

    /**
     * Elimina o cancela una venta del historial utilizando tu método original borrarnodo
     */
    public void eliminarVenta(int id) {
        Venta aEliminar = buscarVenta(id);
        
        if (aEliminar != null) {
            listaVentas.borrarnodo(aEliminar);
        }
    }

  
}