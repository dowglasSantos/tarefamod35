package org.example;

import org.example.config.MongoConfig;
import org.example.domain.Produto;
import org.example.repository.IProdutoRepository;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = MongoConfig.class)
public class ProdutoRepositoryTest {

    @Autowired
    private IProdutoRepository produtoRepository;

    @Before
    public void cleanDatabase() {
        produtoRepository.deleteAll();
    }

    @Test
    public void save() {
        Produto produto = new Produto();
        produto.setName("Smart-TV Sansung 4K 47-Polegadas");
        produto.setEan("043567");
        produto.setValue(new BigDecimal("7597.90"));

        produtoRepository.save(produto);

        Assert.assertNotNull(produto.getId());
    }

    @Test
    public void delete() {
        Produto produto = new Produto();
        produto.setName("Produto :: Delete");
        produto.setEan("999999");
        produto.setValue(new BigDecimal("1000"));

        produtoRepository.save(produto);

        String id = produto.getId();

        Assert.assertTrue(produtoRepository.findById(id).isPresent());

        produtoRepository.deleteById(id);

        Assert.assertFalse(produtoRepository.findById(id).isPresent());
    }

    @Test
    public void alter() {
        // Create
        Produto produto = new Produto();
        produto.setName("Produto :: Alter");
        produto.setEan("888888");
        produto.setValue(new BigDecimal("2000"));

        produtoRepository.save(produto);

        String id = produto.getId();

        Optional<Produto> produtoOptional = produtoRepository.findById(id);
        Assert.assertTrue(produtoOptional.isPresent());

        // Alter
        Produto alterProduto = produtoRepository.findById(id).get();
        alterProduto.setName("Produto Alterado");
        alterProduto.setEan("777777");
        alterProduto.setValue(new BigDecimal("3000"));

        produtoRepository.save(alterProduto);

        Optional<Produto> alterProdutoOptional = produtoRepository.findById(id);
        Assert.assertTrue(alterProdutoOptional.isPresent());

        // Delete
        produtoRepository.deleteById(id);
        Assert.assertFalse(produtoRepository.findById(id).isPresent());
    }

    @Test
    public void search() {
        // Create
        Produto produto = new Produto();
        produto.setName("Produto :: Search");
        produto.setEan("123456");
        produto.setValue(new BigDecimal("500"));

        produtoRepository.save(produto);

        String id = produto.getId();

        Optional<Produto> produtoOptional = produtoRepository.findById(id);
        Assert.assertTrue(produtoOptional.isPresent());

        // Search
        Optional<Produto> searchProdutoOptional = produtoRepository.findById(id);
        Assert.assertTrue(searchProdutoOptional.isPresent());

        // Delete
        produtoRepository.deleteById(id);
        Assert.assertFalse(produtoRepository.findById(id).isPresent());
    }

    @Test
    public void searchAll() {
        List<Produto> produtos = produtoRepository.findAll();
        produtos.forEach(System.out::println);
    }
}
