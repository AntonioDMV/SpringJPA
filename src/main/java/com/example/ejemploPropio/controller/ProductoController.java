/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.ejemploPropio.controller;

import com.example.ejemploPropio.model.Producto;
import com.example.ejemploPropio.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
/**
 *
 * @author Asus
 */
@Controller
public class ProductoController {
    @Autowired
    private ProductoRepository repo;

    // Muestra la página principal con la lista
    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("lista", repo.findAll());
        model.addAttribute("producto", new Producto()); // Objeto vacío para el formulario
        return "index"; 
    }
    
    // Procesa el formulario para guardar un nuevo producto
    @PostMapping("/guardar")
    public String guardar(Producto producto) {
        repo.save(producto);
        return "redirect:/"; // Recarga la página para ver el cambio
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) { // Asegúrate de poner ("id")
        try {
            repo.deleteById(id);
        } catch (Exception e) {
            System.out.println("Error al borrar: " + e.getMessage());
        }
        return "redirect:/";
    }
    
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Producto p = repo.findById(id).get();
        model.addAttribute("producto", p); // Cargamos el producto en el formulario
        model.addAttribute("lista", repo.findAll());
        return "index";
    }
}
