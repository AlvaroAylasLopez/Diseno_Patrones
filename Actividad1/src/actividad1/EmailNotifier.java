/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad1;

/**
 *
 * @author alvar
 */
public class EmailNotifier implements INotifier {
    @Override
    public void send(String message) {
        System.out.println("Enviando notificación por Email: " + message);
    }
}
