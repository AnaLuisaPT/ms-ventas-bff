package cl.duoc.ms_ventas_bff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/ventas")
@CrossOrigin(origins = "*")
public class BffController {

    @Autowired
    private RestTemplate restTemplate;

    private final String URL_BS = "http://localhost:8002/bs/ventas";

    @GetMapping
    public Object[] obtenerTodas() {

        return restTemplate.getForObject(URL_BS, Object[].class);
    }

    @GetMapping("/listar")
    public Object[] listarParaNavegador() {
        return restTemplate.getForObject("http://localhost:8002/bs/ventas", Object[].class);
    }

    @GetMapping("/productos-existentes")
    public List<Map<String, Object>> obtenerProductosFerremas() {
        return List.of(
                Map.of("id", 101, "nombre", "Taladro Percutor", "precio", 45000),
                Map.of("id", 102, "nombre", "Set de Destornilladores", "precio", 12000),
                Map.of("id", 103, "nombre", "Sierra Circular", "precio", 85000)
        );
    }

    @PostMapping
    public Map<String, Object> crearVenta(@RequestBody Map<String, Object> venta) {

        return restTemplate.postForObject(URL_BS + "/generar", venta, Map.class);
    }
}