package interfacesDAO;

import entity.Produto;
import exceptions.ProdutoException;

import java.util.Collection;

public interface ISystemDefault {
    void salvarProduto(Produto produto) throws ProdutoException, NoSuchFieldException, IllegalAccessException;
    void deletarProduto(String codigo) throws ProdutoException;
    void listarProdutos();
}
