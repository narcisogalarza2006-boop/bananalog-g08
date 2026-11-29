package ec.edu.uagraria.bananalog.servicio;

public class DemoTaller7 {
    public static void main(String[] args) {
        Inventario inv = new Inventario();

        // Tipos G08 BananaLog: LoteBanano · Contenedor · InsumoEmpaque
        // Cola de despacho: Contenedores por embarcar
        inv.registrar(new ItemInventario("BAN-0001", "LoteBanano",    "Cavendish exportacion lote A", 1200.0));
        inv.registrar(new ItemInventario("CON-0001", "Contenedor",    "Contenedor refrigerado 40 HC",   18.0));
        inv.registrar(new ItemInventario("INS-0001", "InsumoEmpaque", "Cajas de carton corrugado",     500.0));
        inv.registrar(new ItemInventario("BAN-0002", "LoteBanano",    "Cavendish exportacion lote B",  980.0));
        inv.registrar(new ItemInventario("BAN-0001", "LoteBanano",    "Cavendish lote A (reingreso)",  220.0));

        System.out.println("Registros (List): " + inv.registros().size());
        System.out.println("Codigos unicos (Set): " + inv.codigosUnicos());
        System.out.println("Total por tipo (Map): " + inv.totalPorTipo());
        System.out.println("Ordenados por cantidad (Comparator):");
        inv.ordenadosPorCantidad().forEach(i ->
            System.out.printf("  %-9s %-26s %7.1f%n", i.codigo(), i.tipo(), i.cantidad()));

        inv.ordenadosPorCantidad().forEach(inv::encolarDespacho);
        System.out.println("Despacho (Deque): " + inv.despacharSiguiente().orElseThrow().codigo()
                           + " | pendientes: " + inv.pendientesDespacho());
    }
}
