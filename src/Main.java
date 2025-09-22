import entidades.*;
import repositorios.InMemoryRepository;

public class Main {
    public static void main(String[] args) {
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloInsumo> articuloInsumoRepository = new InMemoryRepository<>();
        InMemoryRepository<SucursalArticulo> stockRepository = new InMemoryRepository<>();

        Empresa empresa1 = Empresa.builder()
                .nombre("Empresa 1")
                .razonSocial("SA")
                .cuil(12345678L)
                .build();

        Sucursal sucursal1 = Sucursal.builder()
                .nombre("Sucursal 1")
                .esCasaMatriz(true)
                .build();

        empresa1.getSucursales().add(sucursal1);
        empresaRepository.save(empresa1);

        // Crear unidades de medida
        UnidadMedida kg = UnidadMedida.builder().denominacion("Kg").build();
        Categoria insumos = Categoria.builder().denominacion("Insumos").esInsumo(true).build();

        ArticuloInsumo harina = ArticuloInsumo.builder()
                .denominacion("Harina")
                .precioCompra(0.5)
                .stockActual(50)
                .esParaElaborar(true)
                .unidadMedida(kg)
                .categoria(insumos)
                .build();
        articuloInsumoRepository.save(harina);

        SucursalArticulo stockHarinaSuc1 = SucursalArticulo.builder()
                .articulo(harina)
                .sucursal(sucursal1)
                .stockActual(25)
                .build();
        stockRepository.save(stockHarinaSuc1);

        sucursal1.getStocksArticulos().add(stockHarinaSuc1);
        harina.getStocksSucursales().add(stockHarinaSuc1);

        // consulta de stock
        System.out.println("Consultando stock de '" + harina.getDenominacion() + "' en '" + sucursal1.getNombre() + "':");

        for (SucursalArticulo stock : sucursal1.getStocksArticulos()) {
            if (stock.getArticulo().equals(harina)) {
                System.out.println("Stock disponible: " + stock.getStockActual() + " " + stock.getArticulo().getUnidadMedida().getDenominacion());
            }


        }
    }
}