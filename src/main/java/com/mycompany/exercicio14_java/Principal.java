package com.mycompany.exercicio14_java;

import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {
        int nasc, ano, idade;
        nasc = Integer.parseInt(JOptionPane.showInputDialog("Qual seu ano de nascimento?: "));
        ano = Integer.parseInt(JOptionPane.showInputDialog ("Qual o ano atual?: "));
        idade = ano - nasc;
        
        if (nasc<ano){
            JOptionPane.showMessageDialog(null,"Sua idade é: " + idade);
        }    
        
    }
}
