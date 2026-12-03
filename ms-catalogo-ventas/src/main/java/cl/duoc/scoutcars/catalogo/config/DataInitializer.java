package cl.duoc.scoutcars.catalogo.config;

import cl.duoc.scoutcars.catalogo.model.Categoria;
import cl.duoc.scoutcars.catalogo.model.Producto;
import cl.duoc.scoutcars.catalogo.repository.CategoriaRepository;
import cl.duoc.scoutcars.catalogo.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    @Override
    public void run(String... args) {
        if (categoriaRepository.count() > 0) return;

        Categoria deportivos = categoriaRepository.save(Categoria.builder()
                .nombre("Deportivos")
                .descripcion("Autos deportivos a escala 1:18 y 1:24 de alto rendimiento")
                .build());

        Categoria hiperdeportivos = categoriaRepository.save(Categoria.builder()
                .nombre("Hiperdeportivos y F1")
                .descripcion("Ediciones exclusivas de competición, Fórmula 1 e hiperautos")
                .build());

        Categoria suvPickups = categoriaRepository.save(Categoria.builder()
                .nombre("SUV y Camionetas")
                .descripcion("Camionetas 4x4 y SUVs de lujo a escala")
                .build());

        Categoria muscleClasicos = categoriaRepository.save(Categoria.builder()
                .nombre("Muscle Cars")
                .descripcion("Iconos americanos de potencia y colección")
                .build());

        List<Producto> catalogoInicial = List.of(
            Producto.builder().codigo("SC001").nombre("BMW M3").descripcion("Réplica detallada BMW M3 escala 1:24 con apertura de puertas").precio(25000.0).stock(12).stockCritico(3).img("src/assets/img/bmw_m3.jpg").categoria(deportivos).build(),
            Producto.builder().codigo("SC002").nombre("Formula 1").descripcion("Monoplaza Fórmula 1 de colección escala 1:18").precio(25000.0).stock(8).stockCritico(3).img("src/assets/img/formula 1.jpg").categoria(hiperdeportivos).build(),
            Producto.builder().codigo("SC003").nombre("Lamborghini").descripcion("Superdeportivo italiano V12 acabado metálico").precio(25000.0).stock(10).stockCritico(3).img("src/assets/img/Lamborghini.jpeg").categoria(hiperdeportivos).build(),
            Producto.builder().codigo("SC004").nombre("Ferrari F70").descripcion("Edición especial Ferrari F70 coleccionable").precio(35000.0).stock(5).stockCritico(2).img("src/assets/img/Ferrari1.jpg").categoria(hiperdeportivos).build(),
            Producto.builder().codigo("SC005").nombre("BMW M2").descripcion("Coupé compacto deportivo BMW M2 escala 1:24").precio(20000.0).stock(15).stockCritico(4).img("src/assets/img/bmwm2.jpg").categoria(deportivos).build(),
            Producto.builder().codigo("SC006").nombre("Cadilla Escalade").descripcion("SUV de lujo Cadillac Escalade negro brillante").precio(28000.0).stock(7).stockCritico(2).img("src/assets/img/escalade.jpg").categoria(suvPickups).build(),
            Producto.builder().codigo("SC007").nombre("FORD F150").descripcion("Camioneta Ford F-150 Raptor a escala con suspensión").precio(27000.0).stock(9).stockCritico(3).img("src/assets/img/F150.jpg").categoria(suvPickups).build(),
            Producto.builder().codigo("SC008").nombre("MERCEDES-BENZ CLE 53").descripcion("Mercedes-Benz AMG CLE 53 interior detallado").precio(23000.0).stock(11).stockCritico(3).img("src/assets/img/mercedesbenz.jpg").categoria(deportivos).build(),
            Producto.builder().codigo("SC009").nombre("BRABUS").descripcion("Preparación exclusiva Brabus edición limitada").precio(21000.0).stock(2).stockCritico(3).img("src/assets/img/brabus.jpg").categoria(deportivos).build(),
            Producto.builder().codigo("SC010").nombre("PORSHE 911").descripcion("Clásico deportivo Porsche 911 Carrera escala 1:24").precio(26500.0).stock(14).stockCritico(3).img("src/assets/img/991.JPG").categoria(deportivos).build(),
            Producto.builder().codigo("SC011").nombre("bugatticentodieci").descripcion("Bugatti Centodieci edición aniversario").precio(40000.0).stock(4).stockCritico(2).img("src/assets/img/bugatticentodieci.jpg").categoria(hiperdeportivos).build(),
            Producto.builder().codigo("SC012").nombre("CHEVROLET CAMARO").descripcion("Muscle Car Chevrolet Camaro SS clásico").precio(15000.0).stock(18).stockCritico(4).img("src/assets/img/camaro.jpg").categoria(muscleClasicos).build()
        );

        productoRepository.saveAll(catalogoInicial);
    }
}