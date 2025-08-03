import entity.Produto;
import exceptions.ProdutoException;
import system.SystemDefault;

public class Main {
    public static void main(String[] args) throws ProdutoException {
        System.out.println("sistema da cadastro de produtos");

        SystemDefault system = new SystemDefault();
        Produto produto = new Produto("TV-55", "559877554");

        system.salvarProduto(produto);
        system.listarProdutos();
    }
}