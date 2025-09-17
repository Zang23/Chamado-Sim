package view;

import controller.FilaController;


import javax.swing.JOptionPane;

import br.edu.fateczl.FilaGenerica.Fila;

import model.Cliente;


public class Main {

	public static void main(String[] args) {
		FilaController fc = new FilaController();
		
		
		Fila<Cliente> fila = new Fila<>();
		Fila<Cliente> filaPrioridade = new Fila<>();
		
		
		
		
		int opc = 0;
		StringBuffer buffer = new StringBuffer();
		
		buffer.append("1- Inserir nova senha para fila\n");
		buffer.append("2- Inserir nova senha para fila prioritario\n");
		buffer.append("3- Chamar nova pessoa.\n");
		buffer.append("9- Sair");
		
		while(opc != 9) {
			
			opc = Integer.parseInt(JOptionPane.showInputDialog(buffer));
			
			switch(opc) {
				case 1:
					fc.inserirFila(fila);
					break;
				case 2:
					fc.inserirFila(filaPrioridade);
					break;
				case 3:
					try {
						fc.chamadoFila(fila, filaPrioridade);
					} catch (Exception e) {
						System.err.println("Não há mais pessoas na fila");
					}
					break;
				case 9:
					break;
				default:
					System.err.println("Opcao invalida");
			}
			
		}
		
		
	}
	
}
