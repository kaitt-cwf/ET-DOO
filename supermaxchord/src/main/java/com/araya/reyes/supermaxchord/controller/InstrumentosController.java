package com.araya.reyes.supermaxchord.controller;

import com.araya.reyes.supermaxchord.dao.InstrumentosDaoException;
import com.araya.reyes.supermaxchord.database.ConexionDB;
import com.araya.reyes.supermaxchord.model.Bajo;
import com.araya.reyes.supermaxchord.model.Guitarra;
import com.araya.reyes.supermaxchord.model.Instrumento;
import com.araya.reyes.supermaxchord.model.Teclado;
import com.araya.reyes.supermaxchord.repository.InstrumentosRepository;
import com.araya.reyes.supermaxchord.repository.InstrumentosRepositoryImpl;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.Year;
import java.util.Optional;

public class InstrumentosController {

    private static final String ESTILO_ERROR = "-fx-border-color: #e74c3c; -fx-border-width: 1.5px; -fx-border-radius: 3px;";

    @FXML private Circle luzRoja;
    @FXML private Circle luzAmarilla;
    @FXML private Circle luzVerde;
    @FXML private Label lblEstadoOracle;

    @FXML private ComboBox<String> cbCategoria;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtAnio;
    @FXML private TextField txtPrecio;
    @FXML private CheckBox chkUsado;

    @FXML private Label lblTipoGuitarra;
    @FXML private ComboBox<String> cbTipoGuitarra;
    @FXML private CheckBox chkCuerdasDobles;

    @FXML private Label lblTipoBajo;
    @FXML private ComboBox<String> cbTipoBajo;
    @FXML private CheckBox chkEsActivo;

    @FXML private Label lblTipoTeclado;
    @FXML private ComboBox<String> cbTipoTeclado;
    @FXML private CheckBox chkSensibilidad;
    @FXML private Label lblCantidadTeclas;
    @FXML private TextField txtCantidadTeclas;
    @FXML private Label lblPesoKg;
    @FXML private TextField txtPesoKg;

    @FXML private Label lblErrorValidacion;
    @FXML private Label lblModo;
    @FXML private Button btnGuardar;
    @FXML private Button btnDetalleId;
    @FXML private Button btnEliminar;

    @FXML private TextField txtBuscarId;
    @FXML private TextField txtFiltroTabla;
    @FXML private Label lblContador;

    @FXML private TableView<Instrumento> tableInstrumentos;
    @FXML private TableColumn<Instrumento, Long> colId;
    @FXML private TableColumn<Instrumento, String> colCategoria;
    @FXML private TableColumn<Instrumento, String> colDescripcion;
    @FXML private TableColumn<Instrumento, Integer> colAnio;
    @FXML private TableColumn<Instrumento, Double> colPrecio;
    @FXML private TableColumn<Instrumento, String> colDetalle;
    @FXML private TableColumn<Instrumento, String> colReliquia;

    private final InstrumentosRepository repository = new InstrumentosRepositoryImpl();
    private final ObservableList<Instrumento> listaInstrumentos = FXCollections.observableArrayList();
    private FilteredList<Instrumento> listaFiltrada;
    private Instrumento instrumentoSeleccionado = null;

    @FXML
    public void initialize() {
        cbCategoria.setItems(FXCollections.observableArrayList("Guitarra", "Bajo", "Teclado"));
        cbCategoria.setValue("Guitarra");
        cbTipoGuitarra.setItems(FXCollections.observableArrayList(Guitarra.OPCIONES_TIPO));
        cbTipoBajo.setItems(FXCollections.observableArrayList(Bajo.OPCIONES_TIPO));
        cbTipoTeclado.setItems(FXCollections.observableArrayList(Teclado.OPCIONES_TIPO));

        onCambiarCategoria();
        btnEliminar.setDisable(true);
        btnDetalleId.setDisable(true);
        configurarColumnas();
        configurarFiltroTabla();
        verificarConexionOracle();
        cargarTabla();

        tableInstrumentos.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                cargarEnFormulario(newSel);
            }
        });
    }

    private void configurarFiltroTabla() {
        listaFiltrada = new FilteredList<>(listaInstrumentos, p -> true);
        txtFiltroTabla.textProperty().addListener((obs, oldVal, newVal) -> {
            String filtro = (newVal == null) ? "" : newVal.trim().toLowerCase();
            listaFiltrada.setPredicate(inst -> {
                if (filtro.isEmpty()) return true;
                return inst.getDescripcion().toLowerCase().contains(filtro)
                        || inst.getTipoInstrumento().toLowerCase().contains(filtro)
                        || String.valueOf(inst.getAnioFabricacion()).contains(filtro);
            });
            actualizarContador();
        });

        SortedList<Instrumento> listaOrdenada = new SortedList<>(listaFiltrada);
        listaOrdenada.comparatorProperty().bind(tableInstrumentos.comparatorProperty());
        tableInstrumentos.setItems(listaOrdenada);
    }

    private void actualizarContador() {
        int visibles = (listaFiltrada != null) ? listaFiltrada.size() : listaInstrumentos.size();
        lblContador.setText("Mostrando " + visibles + " de " + listaInstrumentos.size() + " registros");
    }

    private void verificarConexionOracle() {
        luzRoja.setFill(Color.web("#555555"));
        luzAmarilla.setFill(Color.web("#f1c40f"));
        luzVerde.setFill(Color.web("#555555"));
        lblEstadoOracle.setText("Conectando...");

        try (Connection conn = ConexionDB.getConnection()) {
            if (conn != null && !conn.isClosed()) {
                ConexionDB.crearTablaInstrumentos(conn);
                luzAmarilla.setFill(Color.web("#555555"));
                luzVerde.setFill(Color.web("#2ecc71"));
                lblEstadoOracle.setText("Oracle Conectado");
            }
        } catch (SQLException e) {
            luzAmarilla.setFill(Color.web("#555555"));
            luzRoja.setFill(Color.web("#e74c3c"));
            lblEstadoOracle.setText("Sin Conexión");
        }
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("tipoInstrumento"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colAnio.setCellValueFactory(new PropertyValueFactory<>("anioFabricacion"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colReliquia.setCellValueFactory(new PropertyValueFactory<>("reliquia"));

        colDetalle.setCellValueFactory(cellData -> {
            Instrumento inst = cellData.getValue();
            if (inst instanceof Guitarra g) {
                String dobles = g.isCuerdasDobles() ? "Cuerdas dobles" : "Simples";
                return new SimpleStringProperty(g.getTipoGuitarra() + " (" + dobles + ")");
            } else if (inst instanceof Bajo b) {
                String activo = b.isEsActivo() ? "Activo" : "Pasivo";
                return new SimpleStringProperty(b.getTipoBajo() + " (" + activo + ")");
            } else if (inst instanceof Teclado t) {
                String sens = t.isTieneSensibilidad() ? "Sensible" : "Estándar";
                return new SimpleStringProperty(t.getTipoTeclado() + " | " + t.getCantidadTeclas() + " teclas | " + t.getPesoKg() + "kg (" + sens + ")");
            }
            return new SimpleStringProperty("");
        });
    }

    @FXML
    private void onCambiarCategoria() {
        limpiarEstilosError();
        String cat = cbCategoria.getValue();
        boolean esGuitarra = "Guitarra".equals(cat);
        boolean esBajo = "Bajo".equals(cat);
        boolean esTeclado = "Teclado".equals(cat);

        lblTipoGuitarra.setVisible(esGuitarra);
        lblTipoGuitarra.setManaged(esGuitarra);
        cbTipoGuitarra.setVisible(esGuitarra);
        cbTipoGuitarra.setManaged(esGuitarra);
        chkCuerdasDobles.setVisible(esGuitarra);
        chkCuerdasDobles.setManaged(esGuitarra);

        lblTipoBajo.setVisible(esBajo);
        lblTipoBajo.setManaged(esBajo);
        cbTipoBajo.setVisible(esBajo);
        cbTipoBajo.setManaged(esBajo);
        chkEsActivo.setVisible(esBajo);
        chkEsActivo.setManaged(esBajo);

        lblTipoTeclado.setVisible(esTeclado);
        lblTipoTeclado.setManaged(esTeclado);
        cbTipoTeclado.setVisible(esTeclado);
        cbTipoTeclado.setManaged(esTeclado);
        chkSensibilidad.setVisible(esTeclado);
        chkSensibilidad.setManaged(esTeclado);
        lblCantidadTeclas.setVisible(esTeclado);
        lblCantidadTeclas.setManaged(esTeclado);
        txtCantidadTeclas.setVisible(esTeclado);
        txtCantidadTeclas.setManaged(esTeclado);
        lblPesoKg.setVisible(esTeclado);
        lblPesoKg.setManaged(esTeclado);
        txtPesoKg.setVisible(esTeclado);
        txtPesoKg.setManaged(esTeclado);
    }

    @FXML
    private void guardarInstrumento() {
        limpiarEstilosError();
        try {
            if (instrumentoSeleccionado == null) {
                Instrumento nuevo = construirDesdeFormulario(null);
                repository.guardar(nuevo);
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Instrumento guardado en Oracle.");
            } else {
                Long id = instrumentoSeleccionado.getId();
                Instrumento actualizado = construirDesdeFormulario(id);
                if (confirmar("Confirmar actualización", "¿Desea actualizar el instrumento ID " + id + "?")) {
                    repository.actualizar(id, actualizado);
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Instrumento actualizado correctamente.");
                } else {
                    return;
                }
            }
            limpiarFormulario();
            cargarTabla();
        } catch (IllegalArgumentException e) {
            mostrarErrorVisual(e.getMessage());
        } catch (InstrumentosDaoException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", e.getMessage());
        }
    }

    @FXML
    private void consultarDetalleSeleccionado() {
        if (instrumentoSeleccionado == null || instrumentoSeleccionado.getId() == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Seleccione un instrumento en la tabla primero.");
            return;
        }
        try {
            Long id = instrumentoSeleccionado.getId();
            Optional<Instrumento> desdeBd = repository.obtenerPorId(id);
            if (desdeBd.isPresent()) {
                Instrumento inst = desdeBd.get();
                StringBuilder detalle = new StringBuilder();
                detalle.append("ID en Oracle DB: ").append(inst.getId()).append("\n");
                detalle.append("Categoría: ").append(inst.getTipoInstrumento()).append("\n");
                detalle.append("Descripción: ").append(inst.getDescripcion()).append("\n");
                detalle.append("Año de fabricación: ").append(inst.getAnioFabricacion()).append("\n");
                detalle.append("Precio: $").append(String.format("%.2f", inst.getPrecio())).append("\n");
                detalle.append("Estado: ").append(inst.isUsado() ? "Usado" : "Nuevo")
                        .append(" (").append(inst.getReliquia()).append(")\n");

                if (inst instanceof Guitarra g) {
                    detalle.append("Tipo de guitarra: ").append(g.getTipoGuitarra()).append("\n");
                    detalle.append("Cuerdas dobles: ").append(g.isCuerdasDobles() ? "Sí" : "No");
                } else if (inst instanceof Bajo b) {
                    detalle.append("Tipo de bajo: ").append(b.getTipoBajo()).append("\n");
                    detalle.append("Circuito activo: ").append(b.isEsActivo() ? "Sí" : "No");
                } else if (inst instanceof Teclado t) {
                    detalle.append("Tipo de teclado: ").append(t.getTipoTeclado()).append("\n");
                    detalle.append("Sensibilidad al tacto: ").append(t.isTieneSensibilidad() ? "Sí" : "No").append("\n");
                    detalle.append("Cantidad de teclas: ").append(t.getCantidadTeclas()).append("\n");
                    detalle.append("Peso: ").append(t.getPesoKg()).append(" kg");
                }

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Consulta por ID desde Oracle DB");
                alert.setHeaderText("Ficha completa del Instrumento #" + inst.getId());
                alert.setContentText(detalle.toString());
                alert.showAndWait();
            } else {
                mostrarAlerta(Alert.AlertType.WARNING, "No encontrado", "El registro ya no existe en la base de datos.");
            }
        } catch (InstrumentosDaoException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de consulta", e.getMessage());
        }
    }

    @FXML
    private void eliminarInstrumento() {
        if (instrumentoSeleccionado == null) return;

        if (confirmar("Confirmar eliminación", "¿Seguro que desea eliminar el ID " + instrumentoSeleccionado.getId() + "?")) {
            try {
                repository.eliminar(instrumentoSeleccionado.getId());
                mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminado", "Instrumento eliminado correctamente.");
                limpiarFormulario();
                cargarTabla();
            } catch (InstrumentosDaoException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    @FXML
    private void buscarPorId() {
        String textoId = txtBuscarId.getText();
        if (textoId == null || textoId.trim().isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campo vacío", "Ingrese un ID para buscar.");
            return;
        }
        try {
            long id = Long.parseLong(textoId.trim());
            Optional<Instrumento> encontrado = repository.obtenerPorId(id);
            if (encontrado.isPresent()) {
                listaInstrumentos.setAll(encontrado.get());
                actualizarContador();
                cargarEnFormulario(encontrado.get());
            } else {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Sin resultados", "No existe instrumento con ID " + id);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "ID inválido", "El ID debe ser un número entero.");
        } catch (InstrumentosDaoException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void cargarTabla() {
        try {
            listaInstrumentos.setAll(repository.obtenerTodos());
            txtBuscarId.clear();
            txtFiltroTabla.clear();
            actualizarContador();
        } catch (InstrumentosDaoException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al cargar datos", e.getMessage());
        }
    }

    @FXML
    private void limpiarFormulario() {
        limpiarEstilosError();
        instrumentoSeleccionado = null;
        lblModo.setText("Modo: Nuevo Instrumento");
        btnGuardar.setText("Guardar Instrumento");
        btnEliminar.setDisable(true);
        btnDetalleId.setDisable(true);

        cbCategoria.setValue("Guitarra");
        onCambiarCategoria();
        txtDescripcion.clear();
        txtAnio.clear();
        txtPrecio.clear();
        chkUsado.setSelected(false);
        cbTipoGuitarra.setValue(null);
        chkCuerdasDobles.setSelected(false);
        cbTipoBajo.setValue(null);
        chkEsActivo.setSelected(false);
        cbTipoTeclado.setValue(null);
        chkSensibilidad.setSelected(false);
        txtCantidadTeclas.clear();
        txtPesoKg.clear();
        tableInstrumentos.getSelectionModel().clearSelection();
    }

    private void cargarEnFormulario(Instrumento inst) {
        limpiarEstilosError();
        instrumentoSeleccionado = inst;
        lblModo.setText("Modo: Editando ID #" + inst.getId());
        btnGuardar.setText("Actualizar Instrumento");
        btnEliminar.setDisable(false);
        btnDetalleId.setDisable(false);

        txtDescripcion.setText(inst.getDescripcion());
        txtAnio.setText(String.valueOf(inst.getAnioFabricacion()));
        txtPrecio.setText(String.valueOf(inst.getPrecio()));
        chkUsado.setSelected(inst.isUsado());

        if (inst instanceof Guitarra g) {
            cbCategoria.setValue("Guitarra");
            onCambiarCategoria();
            cbTipoGuitarra.setValue(g.getTipoGuitarra());
            chkCuerdasDobles.setSelected(g.isCuerdasDobles());
        } else if (inst instanceof Bajo b) {
            cbCategoria.setValue("Bajo");
            onCambiarCategoria();
            cbTipoBajo.setValue(b.getTipoBajo());
            chkEsActivo.setSelected(b.isEsActivo());
        } else if (inst instanceof Teclado t) {
            cbCategoria.setValue("Teclado");
            onCambiarCategoria();
            cbTipoTeclado.setValue(t.getTipoTeclado());
            chkSensibilidad.setSelected(t.isTieneSensibilidad());
            txtCantidadTeclas.setText(String.valueOf(t.getCantidadTeclas()));
            txtPesoKg.setText(String.valueOf(t.getPesoKg()));
        }
    }

    private Instrumento construirDesdeFormulario(Long id) {
        if (cbCategoria.getValue() == null) {
            cbCategoria.setStyle(ESTILO_ERROR);
            throw new IllegalArgumentException("Debe seleccionar una categoría.");
        }
        if (txtDescripcion.getText() == null || txtDescripcion.getText().trim().isEmpty()) {
            txtDescripcion.setStyle(ESTILO_ERROR);
            throw new IllegalArgumentException("La descripción es obligatoria.");
        }
        if (txtAnio.getText() == null || txtAnio.getText().trim().isEmpty()) {
            txtAnio.setStyle(ESTILO_ERROR);
            throw new IllegalArgumentException("El año de fabricación es obligatorio.");
        }
        int anio;
        try {
            anio = Integer.parseInt(txtAnio.getText().trim());
            int anioActual = Year.now().getValue();
            if (anio < 1800 || anio > anioActual) {
                txtAnio.setStyle(ESTILO_ERROR);
                throw new IllegalArgumentException("El año de fabricación debe estar entre 1800 y " + anioActual + ".");
            }
        } catch (NumberFormatException e) {
            txtAnio.setStyle(ESTILO_ERROR);
            throw new IllegalArgumentException("El año de fabricación debe ser un número entero válido.");
        }

        if (txtPrecio.getText() == null || txtPrecio.getText().trim().isEmpty()) {
            txtPrecio.setStyle(ESTILO_ERROR);
            throw new IllegalArgumentException("El precio es obligatorio.");
        }
        double precio;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());
            if (precio <= 0) {
                txtPrecio.setStyle(ESTILO_ERROR);
                throw new IllegalArgumentException("El precio debe ser mayor a 0.");
            }
        } catch (NumberFormatException e) {
            txtPrecio.setStyle(ESTILO_ERROR);
            throw new IllegalArgumentException("El precio debe ser un número válido (use punto para decimales).");
        }

        String descripcion = txtDescripcion.getText().trim();
        boolean usado = chkUsado.isSelected();
        String categoria = cbCategoria.getValue();

        if ("Guitarra".equals(categoria)) {
            if (cbTipoGuitarra.getValue() == null) {
                cbTipoGuitarra.setStyle(ESTILO_ERROR);
            }
            return new Guitarra(id, usado, descripcion, anio, precio,
                    chkCuerdasDobles.isSelected(), cbTipoGuitarra.getValue());
        } else if ("Bajo".equals(categoria)) {
            if (cbTipoBajo.getValue() == null) {
                cbTipoBajo.setStyle(ESTILO_ERROR);
            }
            return new Bajo(id, usado, descripcion, anio, precio,
                    chkEsActivo.isSelected(), cbTipoBajo.getValue());
        } else {
            if (cbTipoTeclado.getValue() == null) {
                cbTipoTeclado.setStyle(ESTILO_ERROR);
                throw new IllegalArgumentException("Debe seleccionar un tipo de teclado válido.");
            }
            int teclas;
            try {
                teclas = Integer.parseInt(txtCantidadTeclas.getText().trim());
                if (teclas < 25 || teclas > 88) {
                    txtCantidadTeclas.setStyle(ESTILO_ERROR);
                    throw new IllegalArgumentException("La cantidad de teclas debe estar entre 25 y 88.");
                }
            } catch (NumberFormatException e) {
                txtCantidadTeclas.setStyle(ESTILO_ERROR);
                throw new IllegalArgumentException("La cantidad de teclas debe ser un número entero (ej: 61 u 88).");
            }

            double peso;
            try {
                peso = Double.parseDouble(txtPesoKg.getText().trim());
                if (peso <= 0 || peso > 150) {
                    txtPesoKg.setStyle(ESTILO_ERROR);
                    throw new IllegalArgumentException("El peso debe ser mayor a 0 y menor o igual a 150 kg.");
                }
            } catch (NumberFormatException e) {
                txtPesoKg.setStyle(ESTILO_ERROR);
                throw new IllegalArgumentException("El peso debe ser un número decimal válido (ej: 12.5).");
            }

            return new Teclado(id, usado, descripcion, anio, precio,
                    cbTipoTeclado.getValue(), chkSensibilidad.isSelected(), teclas, peso);
        }
    }

    private void mostrarErrorVisual(String mensaje) {
        lblErrorValidacion.setText("Error de validación: " + mensaje);
        lblErrorValidacion.setVisible(true);
        lblErrorValidacion.setManaged(true);
    }

    private void limpiarEstilosError() {
        lblErrorValidacion.setVisible(false);
        lblErrorValidacion.setManaged(false);
        lblErrorValidacion.setText("");

        cbCategoria.setStyle(null);
        txtDescripcion.setStyle(null);
        txtAnio.setStyle(null);
        txtPrecio.setStyle(null);
        cbTipoGuitarra.setStyle(null);
        cbTipoBajo.setStyle(null);
        cbTipoTeclado.setStyle(null);
        txtCantidadTeclas.setStyle(null);
        txtPesoKg.setStyle(null);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private boolean confirmar(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        Optional<ButtonType> res = alert.showAndWait();
        return res.isPresent() && res.get() == ButtonType.OK;
    }
}