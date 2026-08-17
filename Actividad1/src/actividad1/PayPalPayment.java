/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad1;

/**
 *
 * @author alvar
 */
public class PayPalPayment implements IPaymentProcessor{
    @Override
    public void processPayment(double amount) {
        System.out.println("Procesando pago de $" + amount + " a través de PayPal.");
    }
}
