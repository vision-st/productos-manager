import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoService {

    private static final String ARCHIVO = "productos.txt";

    public void guardarProducto(Producto p) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO, true))){
            bw.write(p.toFileFormat());
        }
    }

    public List<Producto> obtenerProductos() throws IOException {
        List<Producto> lista = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))){
            String linea;
            while((linea = br.readLine()) != null){
                lista.add(Producto.fromFile(linea));
            }
        }
        return lista;
    }

}
