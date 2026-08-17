/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad1;

/**
 *
 * @author alvar
 */
public class OrderProcessor {
    private final IPaymentProcessor paymentProcessor;
    private final IOrderRepository repository;
    private final INotifier notifier;

    // Las dependencias se inyectan mediante el constructor
    public OrderProcessor(IPaymentProcessor paymentProcessor, IOrderRepository repository, INotifier notifier) {
        this.paymentProcessor = paymentProcessor;
        this.repository = repository;
        this.notifier = notifier;
    }

    public void checkout(Order order) {
        paymentProcessor.processPayment(order.getAmount());
        repository.save(order);
        notifier.send("Orden " + order.getOrderId() + " completada con éxito.");
    }
}
