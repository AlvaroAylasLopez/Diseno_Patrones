/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad1;

/**
 *
 * @author alvar
 */
public class Actividad1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Configuramos las dependencias concretas que vamos a usar
        IPaymentProcessor payment = new CreditCardPayment();
        IOrderRepository repository = new SqlOrderRepository();
        INotifier notifier = new EmailNotifier();

        // Inyectamos las dependencias en el procesador
        OrderProcessor processor = new OrderProcessor(payment, repository, notifier);

        Order order = new Order("ORD-2026-001", 150.75);
        processor.checkout(order);
    }
    
}
