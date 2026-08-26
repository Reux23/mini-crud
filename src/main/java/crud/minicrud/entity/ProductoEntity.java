package crud.minicrud.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="producto")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class ProductoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="sku")
    private Long sku;

    @Column(name="name")
    private String  name;

    @Column(name="price")
    private double price;

    @Column(name="quantity")
    private int quantity;

    
}
/**
 *@Entity + @Table(name="producto"): mapea la clase a la tabla producto en Oracle.
@Data (de Lombok): genera automáticamente todos los getters, setters, toString(),
equals() y hashCode() en tiempo de compilación, sin que tengas que escribirlos a mano.
Es el reemplazo directo de todo lo que escribiste manualmente en tu clase Producto original.

@NoArgsConstructor: genera el constructor vacío que JPA necesita obligatoriamente para poder instanciar la entity
por reflexión.

@AllArgsConstructor: genera un constructor con todos los campos — útil si en algún momento quieres crear una instancia
pasando todos los valores de una vez (sku, name, price, quantity).

@Id + @GeneratedValue(strategy = GenerationType.IDENTITY): marca sku como clave primaria, generada automáticamente por Oracle
al insertar (no la seteas tú manualmente, como vimos antes con AtomicLong).

Cada @Column(name="..."): mapea explícitamente el atributo Java a su columna en la tabla. Es opcional si el nombre coincide, pero es buena práctica dejarlo explícito para que no dependa de convenciones automáticas de Hibernate.
 */