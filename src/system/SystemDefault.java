package system;

import database.DataBase;
import entity.Produto;
import exceptions.ProdutoException;
import interfacesDAO.ISystemDefault;

import java.util.Collection;

public class SystemDefault implements ISystemDefault {
    @Override
    public void salvarProduto(Produto produto) throws ProdutoException {
        DataBase db = DataBase.getInstance();

        if(db.getDataBase().containsKey(produto.getCodigoDoProduto())) {
           throw  new ProdutoException("O produto do código" + produto.getCodigoDoProduto() + "já esta cadastrado no db");
        }

        db.getDataBase().put(produto.getCodigoDoProduto(), produto);
        System.out.println("Produto cadastrado com sucesso!");
    }

    @Override
    public void deletarProduto(String codigo) throws ProdutoException {
        DataBase dataBase = DataBase.getInstance();

        if(!dataBase.getDataBase().containsKey(codigo)) {
            throw new ProdutoException("Produto não encontrado, verifique o código e tente novamente.");
        }

        dataBase.getDataBase().remove(codigo);
        System.out.println("Produto deletado com sucesso!");
    }

    @Override
    public void listarProdutos() {
        DataBase dataBase = DataBase.getInstance();

        for(Produto produto : dataBase.getDataBase().values()) {
            System.out.println(produto);
        }

    }
}
