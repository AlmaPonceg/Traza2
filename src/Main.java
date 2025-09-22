import traza1.*;
import traza2.*;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.HashSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // ===================== TRAZA 1 =====================
        System.out.println("========== TRAZA 1 ==========");

        Pais argentina = new Pais("Argentina", new HashSet<>());

        Provincia bsas = new Provincia("Buenos Aires", argentina, new HashSet<>());
        Provincia cordoba = new Provincia("Córdoba", argentina, new HashSet<>());

        Localidad caba = new Localidad("CABA", bsas, new HashSet<>());
        Localidad laPlata = new Localidad("La Plata", bsas, new HashSet<>());
        Localidad cordobaCapital = new Localidad("Córdoba Capital", cordoba, new HashSet<>());
        Localidad carlosPaz = new Localidad("Villa Carlos Paz", cordoba, new HashSet<>());

        Domicilio domCaba = new Domicilio("Av. Corrientes ",1000, 3422, caba);
        Domicilio domLaPlata = new Domicilio("Sarmiento",1222, 3322, laPlata);
        Domicilio domCbaCap = new Domicilio("San Martín ",200, 2332, cordobaCapital);
        Domicilio domCarlosPaz = new Domicilio("Av. Libertad", 150, 3221, carlosPaz);

        Sucursal sucursal1 = new Sucursal("Sucursal Caba", LocalTime.of(8, 0), LocalTime.of(18, 0), true, domCaba);
        Sucursal sucursal2 = new Sucursal("Sucursal La Plata",LocalTime.of(8, 0) , LocalTime.of(19, 0), true, domLaPlata);

        Sucursal sucursal3 = new Sucursal("Sucursal Córdoba Capital",LocalTime.of(9, 0) , LocalTime.of(20, 0), true,domCbaCap);

        Sucursal sucursal4 = new Sucursal("Sucursal Villa Carlos Paz",LocalTime.of(8, 0) , LocalTime.of(18, 0), true, domCarlosPaz);


        Empresa empresa1 = new Empresa(
                1,
                "FasterFoodie",
                "FasterFoodie S.A",
                1001,
                "logo1.png",
                new HashSet<>(Arrays.asList(sucursal1, sucursal2))
        );

        empresa1.getSucursales().add(sucursal1);
        empresa1.getSucursales().add(sucursal2);


        Empresa empresa2 = new Empresa(
                2,
                "FastFoodie",
                "FastFoodie S.A",
                1121,
                "logo2.png",
                new HashSet<>(Arrays.asList(sucursal3, sucursal4))
        );
        empresa2.getSucursales().add(sucursal3);
        empresa2.getSucursales().add(sucursal4);

        System.out.println("Empresas:");
        System.out.println(empresa1);
        System.out.println(empresa2);

        // ===================== TRAZA 2 =====================
        System.out.println("\n========== TRAZA 2 ==========");

        // Categorías
        Categoria catPizzas = new Categoria("Pizzas");
        Categoria catSandwich = new Categoria("Sandwich");
        Categoria catLomos = new Categoria("Lomos");
        Categoria catInsumos = new Categoria("Insumos");

        // Unidades de medida
        UnidadMedida kg = new UnidadMedida("Kilogramos");
        UnidadMedida lt = new UnidadMedida("Litros");
        UnidadMedida gr = new UnidadMedida("Gramos");

        // Artículos insumos
        ArticuloInsumo sal = new ArticuloInsumo("Sal", catInsumos, true);
        ArticuloInsumo aceite = new ArticuloInsumo("Aceite", catInsumos, true);
        ArticuloInsumo carne = new ArticuloInsumo("Carne", catInsumos, true);
        ArticuloInsumo harina = new ArticuloInsumo("Harina", catInsumos, true);

        // Imágenes
        Imagen img1 = new Imagen("imagen1.png");
        Imagen img2 = new Imagen("imagen2.png");
        Imagen img3 = new Imagen("imagen3.png");
        Imagen img4 = new Imagen("imagen4.png");
        Imagen img5 = new Imagen("imagen5.png");
        Imagen img6 = new Imagen("imagen6.png");

        // Detalles
        DetalleArticuloManufacturado detPizza1 = new DetalleArticuloManufacturado(1, sal);
        DetalleArticuloManufacturado detPizza2 = new DetalleArticuloManufacturado(2, harina);
        DetalleArticuloManufacturado detPizza3 = new DetalleArticuloManufacturado(1, aceite);

        DetalleArticuloManufacturado detLomo1 = new DetalleArticuloManufacturado(1, sal);
        DetalleArticuloManufacturado detLomo2 = new DetalleArticuloManufacturado(1, aceite);
        DetalleArticuloManufacturado detLomo3 = new DetalleArticuloManufacturado(1, carne);

        // Artículos manufacturados
        ArticuloManufacturado pizzaHawaina = new ArticuloManufacturado(1, "Pizza Hawaina", catPizzas);
        pizzaHawaina.getImagenes().add(img1);
        pizzaHawaina.getImagenes().add(img2);
        pizzaHawaina.getImagenes().add(img3);
        pizzaHawaina.getDetalles().add(detPizza1);
        pizzaHawaina.getDetalles().add(detPizza2);
        pizzaHawaina.getDetalles().add(detPizza3);

        ArticuloManufacturado lomoCompleto = new ArticuloManufacturado(2, "Lomo Completo", catLomos);
        lomoCompleto.getImagenes().add(img4);
        lomoCompleto.getImagenes().add(img5);
        lomoCompleto.getImagenes().add(img6);
        lomoCompleto.getDetalles().add(detLomo1);
        lomoCompleto.getDetalles().add(detLomo2);
        lomoCompleto.getDetalles().add(detLomo3);

        // ================== Operaciones ==================
        HashSet<Categoria> categorias = new HashSet<>();
        categorias.add(catPizzas);
        categorias.add(catSandwich);
        categorias.add(catLomos);
        categorias.add(catInsumos);

        HashSet<ArticuloInsumo> insumos = new HashSet<>();
        insumos.add(sal);
        insumos.add(aceite);
        insumos.add(carne);
        insumos.add(harina);

        HashSet<ArticuloManufacturado> manufacturados = new HashSet<>();
        manufacturados.add(pizzaHawaina);
        manufacturados.add(lomoCompleto);

        // a) Mostrar todas las categorías
        System.out.println("\nCategorías:");
        categorias.forEach(System.out::println);

        // b) Mostrar todos los insumos
        System.out.println("\nArtículos Insumos:");
        insumos.forEach(System.out::println);

        // c) Mostrar todos los manufacturados
        System.out.println("\nArtículos Manufacturados:");
        manufacturados.forEach(System.out::println);

        // d) Buscar un manufacturado por ID
        int idBuscado = 1;
        System.out.println("\nBuscando manufacturado con ID " + idBuscado + ":");
        manufacturados.stream()
                .filter(m -> m.getId() == idBuscado)
                .forEach(System.out::println);

        // e) Actualizar manufacturado por ID (ej: cambiar nombre)
        manufacturados.stream()
                .filter(m -> m.getId() == 2)
                .forEach(m -> m.setNombre("Lomo Completo Actualizado"));

        // f) Eliminar manufacturado por ID
        manufacturados.removeIf(m -> m.getId() == 1);

        System.out.println("\nLista de manufacturados después de actualizar y eliminar:");
        manufacturados.forEach(System.out::println);
    }
}