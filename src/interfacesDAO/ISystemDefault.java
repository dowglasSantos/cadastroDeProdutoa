package interfacesDAO;

import entity.Produto;
import exceptions.ProdutoException;

import java.util.Collection;

public interface ISystemDefault {
    void salvarProduto(Produto produto) throws ProdutoException;
    void deletarProduto(String codigo) throws ProdutoException;
    void listarProdutos();
}
