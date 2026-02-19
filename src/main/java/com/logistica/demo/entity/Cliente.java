package com.logistica.demo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "clientes")
public class Cliente {

    @Id
    private String id;

    private String nombre;
    private String apellidos;
    private String email;

    private List<Pedido> pedidos = new ArrayList<>();

    public Cliente() {}

    public Cliente(String nombre, String apellidos, String email, List<Pedido> pedidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        if (pedidos != null) this.pedidos = pedidos;
    }

    public static class Pedido {
        private String producto;
        private double precio;

        public Pedido() {}

        public Pedido(String producto, double precio) {
            this.producto = producto;
            this.precio = precio;
        }

        public String getProducto() { return producto; }
        public void setProducto(String producto) { this.producto = producto; }

        public double getPrecio() { return precio; }
        public void setPrecio(double precio) { this.precio = precio; }

        @Override
        public String toString() {
            return "Pedido{producto='" + producto + "', precio=" + precio + "}";
        }
    }

    public String getId() { return id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<Pedido> getPedidos() { return pedidos; }
    public void setPedidos(List<Pedido> pedidos) { this.pedidos = pedidos; }

    @Override
    public String toString() {
        return "Cliente{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", email='" + email + '\'' +
                ", pedidos=" + pedidos +
                '}';
    }
}
