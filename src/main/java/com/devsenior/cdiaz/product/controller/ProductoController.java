package com.devsenior.cdiaz.product.controller;

import com.devsenior.cdiaz.product.entity.Producto;
import com.devsenior.cdiaz.product.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin("http://localhost:4200")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping // GET http://localhost:8081/api/productos
    public List<Producto> getAllProductos() {
        return productoService.findAll();
    }

    @GetMapping("/{id}") // GET http://localhost:8081/api/productos/{id}
    public ResponseEntity<Producto> getProductoById(@PathVariable Long id) {
        return productoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping // POST http://localhost:8081/api/productos
    public ResponseEntity<Producto> createProducto(@RequestBody Producto producto) {
        try {
            Producto savedProducto = productoService.save(producto);
            return new ResponseEntity<>(savedProducto, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}") // PUT http://localhost:8081/api/productos/{id}
    public ResponseEntity<Producto> updateProducto(@PathVariable Long id, @RequestBody Producto producto) {
        try {
            if(productoService.findById(id).isPresent()) {
                Producto updatedProducto = productoService.save(producto);
                return ResponseEntity.ok(updatedProducto);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}") // PUT http://localhost:8081/api/productos/{id}
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        if (productoService.findById(id).isPresent()) {
            productoService.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
