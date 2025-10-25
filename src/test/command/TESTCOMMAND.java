/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test.command;

import Interfaces.Command;

/**
 *
 * @author FATEC ZONA LESTE
 */
public class TESTCOMMAND {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Luz luz = new Luz();
        Command ligar = new LigarLuzCommand(luz);
        Command desligar = new DesligarLuzCommand(luz);
        
        ControleRemoto controle = new ControleRemoto();
        
        controle.setCommand(ligar);
        controle.apertarBotao();
        
        controle.setCommand(desligar);
        controle.apertarBotao();
    }
}
