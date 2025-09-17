package controller;


import javax.swing.JOptionPane;

import br.edu.fateczl.FilaGenerica.Fila;
import model.Cliente;

public class FilaController {

	
	private static int countFila;
	private static int filaPrioridade;
	
	
	public FilaController() {
		super();
	}
	
	public void inserirFila(Fila<Cliente> f) {

		Cliente c = new Cliente();
		
		String nome = JOptionPane.showInputDialog("Insira o nome do cliente: ");
		c.setNome(nome);
		countFila++;
		c.setNumero(countFila);
		f.insert(c);
		
	}
	
	public void removeFila(Fila f)throws Exception {
		if(f.isEmpty()) {
			throw new Exception("A fila está vazia");
		}else {
			f.remove();
		}
		
	}
	
	public void chamadoFila(Fila<Cliente> fNormal, Fila<Cliente> fPrioridade )throws Exception {
		
		
		if(filaPrioridade  < 3 && !fPrioridade.isEmpty()) {
			removeFila(fPrioridade);
			filaPrioridade++;
			System.out.println("Chamado - prioridade.");
		}else {
			filaPrioridade = 0;			
			removeFila(fNormal);
			System.out.println("Chamado - normal.");
		}
		
		
		
	}
	
	
	
}
