package org.example;

import org.example.config.MongoConfig;
import org.example.domain.Cliente;
import org.example.domain.Produto;
import org.example.domain.Venda;
import org.example.domain.snapshot.DadosCliente;
import org.example.domain.snapshot.ItemComprado;
import org.example.repository.IClienteRepository;
import org.example.repository.IProdutoRepository;
import org.example.repository.IVendaRepository;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.math.BigDecimal;
import java.util.Optional;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = MongoConfig.class)
public class VendaRepositoryTest {

    @Autowired
    private IVendaRepository vendaRepository;

    @Autowired
    private IClienteRepository clienteRepository;

    @Autowired
    private IProdutoRepository produtoRepository;

    @Before
    public void cleanDatabase() {
        vendaRepository.deleteAll();
        clienteRepository.deleteAll();
        produtoRepository.deleteAll();
    }

    @Test
    public void save() {

        Cliente c1 = new Cliente();
        c1.setNome("cliente :: save");
        c1.setCpf("000.000.000.02");
        clienteRepository.save(c1);

        DadosCliente dadosCliente = new DadosCliente();
        dadosCliente.setIdCliente(c1.getId());
        dadosCliente.setNameCliente(c1.getNome());
        dadosCliente.setCpfCliente(c1.getCpf());

        Produto p1 = new Produto();
        p1.setName("produto 1");
        p1.setEan("045986");
        p1.setValue(new BigDecimal("100.00"));
        produtoRepository.save(p1);

        Produto p2 = new Produto();
        p2.setName("produto 2");
        p2.setEan("156087");
        p2.setValue(new BigDecimal("50.00"));
        produtoRepository.save(p2);

        ItemComprado item1 = new ItemComprado();
        item1.setIdItem(p1.getId());
        item1.setNameItem(p1.getName());
        item1.setEanItem(p1.getEan());
        item1.setValor(p1.getValue());

        ItemComprado item2 = new ItemComprado();
        item2.setIdItem(p2.getId());
        item2.setNameItem(p2.getName());
        item2.setEanItem(p2.getEan());
        item2.setValor(p2.getValue());

        Venda venda = new Venda();
        venda.setCliente(dadosCliente);
        venda.setItemsComprados(item1);
        venda.setItemsComprados(item2);
        venda.setValue(item1.getValor().add(item2.getValor()));

        vendaRepository.save(venda);

        Assert.assertNotNull(venda.getId());
    }

    @Test
    public void delete() {

        Cliente c1 = new Cliente();
        c1.setNome("cliente :: delete");
        c1.setCpf("000.000.000.03");
        clienteRepository.save(c1);

        DadosCliente dadosCliente = new DadosCliente();
        dadosCliente.setIdCliente(c1.getId());
        dadosCliente.setNameCliente(c1.getNome());
        dadosCliente.setCpfCliente(c1.getCpf());

        Produto p1 = new Produto();
        p1.setName("produto delete");
        p1.setEan("99999");
        p1.setValue(new BigDecimal("200"));
        produtoRepository.save(p1);

        ItemComprado item = new ItemComprado();
        item.setIdItem(p1.getId());
        item.setNameItem(p1.getName());
        item.setEanItem(p1.getEan());
        item.setValor(p1.getValue());

        Venda venda = new Venda();
        venda.setCliente(dadosCliente);
        venda.setItemsComprados(item);
        venda.setValue(item.getValor());

        vendaRepository.save(venda);

        String id = venda.getId();

        Assert.assertTrue(vendaRepository.findById(id).isPresent());

        vendaRepository.deleteById(id);

        Assert.assertFalse(vendaRepository.findById(id).isPresent());
    }

    @Test
    public void alter() {

        Cliente c1 = new Cliente();
        c1.setNome("cliente :: alter");
        c1.setCpf("000.000.000.04");
        clienteRepository.save(c1);

        DadosCliente dadosCliente = new DadosCliente();
        dadosCliente.setIdCliente(c1.getId());
        dadosCliente.setNameCliente(c1.getNome());
        dadosCliente.setCpfCliente(c1.getCpf());

        Produto p1 = new Produto();
        p1.setName("produto alter");
        p1.setEan("77777");
        p1.setValue(new BigDecimal("300"));
        produtoRepository.save(p1);

        ItemComprado item = new ItemComprado();
        item.setIdItem(p1.getId());
        item.setNameItem(p1.getName());
        item.setEanItem(p1.getEan());
        item.setValor(p1.getValue());

        Venda venda = new Venda();
        venda.setCliente(dadosCliente);
        venda.setItemsComprados(item);
        venda.setValue(item.getValor());

        vendaRepository.save(venda);

        String id = venda.getId();

        Optional<Venda> vendaOptional = vendaRepository.findById(id);
        Assert.assertTrue(vendaOptional.isPresent());

        Venda alterVenda = vendaOptional.get();
        alterVenda.setValue(new BigDecimal("999"));

        vendaRepository.save(alterVenda);

        Optional<Venda> alterOptional = vendaRepository.findById(id);
        Assert.assertTrue(alterOptional.isPresent());

        vendaRepository.deleteById(id);
        Assert.assertFalse(vendaRepository.findById(id).isPresent());
    }

    @Test
    public void search() {

        Cliente c1 = new Cliente();
        c1.setNome("cliente :: search");
        c1.setCpf("000.000.000.05");
        clienteRepository.save(c1);

        DadosCliente dadosCliente = new DadosCliente();
        dadosCliente.setIdCliente(c1.getId());
        dadosCliente.setNameCliente(c1.getNome());
        dadosCliente.setCpfCliente(c1.getCpf());

        Produto p1 = new Produto();
        p1.setName("produto search");
        p1.setEan("55555");
        p1.setValue(new BigDecimal("400"));
        produtoRepository.save(p1);

        ItemComprado item = new ItemComprado();
        item.setIdItem(p1.getId());
        item.setNameItem(p1.getName());
        item.setEanItem(p1.getEan());
        item.setValor(p1.getValue());

        Venda venda = new Venda();
        venda.setCliente(dadosCliente);
        venda.setItemsComprados(item);
        venda.setValue(item.getValor());

        vendaRepository.save(venda);

        String id = venda.getId();

        Optional<Venda> vendaOptional = vendaRepository.findById(id);
        Assert.assertTrue(vendaOptional.isPresent());

        vendaRepository.deleteById(id);
        Assert.assertFalse(vendaRepository.findById(id).isPresent());
    }
}
