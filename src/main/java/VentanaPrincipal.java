import javax.sql.RowSetListener;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextArea areaProducto;

    private ArchivoService archivoService = new ArchivoService();

    //constructor
    public VentanaPrincipal(){
        setTitle("Tienda Duoc");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelInput = new JPanel(new GridLayout(3,2));

        panelInput.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelInput.add(txtNombre);

        panelInput.add(new JLabel("Precio:"));
        txtPrecio = new JTextField();
        panelInput.add(txtPrecio);

        JButton btnGuardar = new JButton("Guardar");
        panelInput.add(btnGuardar);

        JButton btnListar = new JButton("Listar");
        panelInput.add(btnListar);

        add(panelInput, BorderLayout.NORTH);

        areaProducto = new JTextArea();
        add(new JScrollPane(areaProducto), BorderLayout.CENTER);

        btnGuardar.addActionListener(e -> {
            try {
                guardarProducto();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        btnListar.addActionListener(e-> {
            try {
                listarProductos();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
    }

    private void guardarProducto() throws IOException {
        String nombre = txtNombre.getText();
        double precio = Double.parseDouble(txtPrecio.getText());

        Producto p = new Producto(nombre,precio);
        archivoService.guardarProducto(p);
    }

    private void listarProductos() throws IOException {
        List<Producto> lista = archivoService.obtenerProductos();

        areaProducto.setText("");

        for(Producto p: lista){
            areaProducto.append(p.toString() + "\n");
        }
    }


}
