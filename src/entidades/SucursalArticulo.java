package entidades;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class SucursalArticulo {
    private Long id;
    private int stockActual;
    private Sucursal sucursal;
    private Articulo articulo;
}
