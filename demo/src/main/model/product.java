package com.demo.model

@Data
@Entity
@Table(name="products")
public class{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Dpuble price;

    private String description;


}