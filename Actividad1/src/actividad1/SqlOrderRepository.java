/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad1;

/**
 *
 * @author alvar
 */
public class SqlOrderRepository implements IOrderRepository {
    @Override
    public void save(Order order) {
        System.out.println("Guardando la orden " + order.getOrderId() + " en la base de datos SQL.");
    }
}
