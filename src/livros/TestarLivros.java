package livros;

public class TestarLivros {

	public static void main(String[] args) {
		Livro livroFavorito = new Livro("Desbravando Orientação a Objetos", 212, 140);
		livroFavorito.setTitulo("O pequeno principe");
		
		livroFavorito.setQtdPaginas(98);
		System.out.println("O livro " + livroFavorito.getTitulo() + " possui " + livroFavorito.getQtdPaginas() + " páginas.");
		
		livroFavorito.setPaginasLidas(20);
		livroFavorito.verificarProgresso();
		
		livroFavorito.setPaginasLidas(50);
		livroFavorito.verificarProgresso();
		
		Livro[] outrosLivros = {
				new Livro("Dom Casmurro", 300, 120),
				new Livro("Memórias Póstumas de Brás Cubas", 220, 80),
				new Livro("O Alquimista", 180, 90),
				new Livro("1984", 350, 200),
				new Livro("A Revolução dos Bichos", 100, 40),
				new Livro("Harry Potter e a Pedra Filosofal", 250, 200),
				new Livro("O Hobbit", 310, 100),
				new Livro("It: A Coisa", 1100, 400),
				new Livro("Orgulho e Preconceito", 400, 250),
				new Livro("O Código Da Vinci", 450, 150)
		};
		
		for (Livro livro : outrosLivros) {
            System.out.println("\nO livro " + livro.getTitulo() + " possui " + livro.getQtdPaginas() + " páginas.");
            livro.verificarProgresso();
        }
	}

}
