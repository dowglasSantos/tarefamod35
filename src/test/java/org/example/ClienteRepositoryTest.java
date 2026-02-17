package org.example;

import org.example.config.MongoConfig;
import org.example.domain.Cliente;
import org.example.repository.IClienteRepository;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;
import java.util.Optional;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = MongoConfig.class)
public class ClienteRepositoryTest {
    @Autowired
    private IClienteRepository clienteRepository;

    @Before
    public void cleanDatabase() {
        clienteRepository.deleteAll();
    }

    @Test
    public void save(){
        Cliente cliente = new Cliente();
        cliente.setNome("John Joseph");
        cliente.setCpf("000.000.000-01");

        clienteRepository.save(cliente);

        Assert.assertNotNull(cliente.getId());
    }

    @Test
    public void delete(){
        Cliente cliente = new Cliente();
        cliente.setNome("Cliente :: Delete");
        cliente.setCpf("000.000.000-45");

        clienteRepository.save(cliente);

        String id = cliente.getId();

        Assert.assertTrue(clienteRepository.findById(id).isPresent());

        clienteRepository.deleteById(id);

        Assert.assertFalse(clienteRepository.findById(id).isPresent());
    }

    @Test
    public void alter(){
        // Create

        Cliente cliente = new Cliente();
        cliente.setNome("Cliente :: alter");
        cliente.setCpf("000.000.000-45");

        clienteRepository.save(cliente);

        String id = cliente.getId();

        Optional<Cliente> clienteOptional = clienteRepository.findById(id);
        System.out.println(clienteOptional);

        Assert.assertTrue(clienteOptional.isPresent());

        // Alter

        Cliente alterCliente = clienteRepository.findById(id).get();
        alterCliente.setNome("Cliente Alterado :: alter");
        alterCliente.setCpf("000.000.000-46");

        clienteRepository.save(alterCliente);

        Optional<Cliente> alterClienteOptional = clienteRepository.findById(id);
        System.out.println(alterClienteOptional);

        Assert.assertNotNull(alterClienteOptional);

        // Delete

        clienteRepository.deleteById(id);
        Assert.assertFalse(clienteRepository.findById(id).isPresent());
    }

    @Test
    public void search(){
        // Create

        Cliente cliente = new Cliente();
        cliente.setNome("Cliente :: search");
        cliente.setCpf("000.000.000-45");

        clienteRepository.save(cliente);

        String id = cliente.getId();

        Optional<Cliente> clienteOptional = clienteRepository.findById(id);
        System.out.println(clienteOptional);

        Assert.assertTrue(clienteOptional.isPresent());

        // Search

        Optional<Cliente> searchClienteOptional = clienteRepository.findById(id);
        System.out.println(searchClienteOptional);

        Assert.assertTrue(searchClienteOptional.isPresent());

        // Delete

        clienteRepository.deleteById(id);
        Assert.assertFalse(clienteRepository.findById(id).isPresent());
    }

    @Test
    public void searchAll(){
        List<Cliente> clientes = clienteRepository.findAll();

        clientes.forEach(System.out::println);
    }
}