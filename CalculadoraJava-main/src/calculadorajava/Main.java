/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadorajava;

import view.CalculadoraView;

/**
 *
 * @author Flávio
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Substitua "MeuJFrame" pelo nome exato da sua classe
                CalculadoraView frame = new CalculadoraView();
                frame.setVisible(true);
            }
        });
    }
    
}
