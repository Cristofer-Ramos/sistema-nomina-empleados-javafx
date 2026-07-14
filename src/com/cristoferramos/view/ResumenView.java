/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.view;
import com.cristoferramos.modelo.Empleado;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 *
 * @author Cristofer Ramos
 */
public class ResumenView{
    private static ResumenView instanciaResumenView;
    private Pane instanciaPanel;
    private VBox cajaVertical;
    private TableView<Empleado> tablaEmpleados;
    private TableColumn<Empleado, Integer> columnaId;
    private TableColumn<Empleado, String> columnaNombre;
    private TableColumn<Empleado, String> columnaApellido;
    private TableColumn<Empleado, String> columnaTipo;
    private TableColumn<Empleado, Double> columnaSueldo;
    private Button btnCalcularNomina;
    private Label lblTotalNomina;

    private ResumenView(){
        construirVista();
    }

    private void construirVista(){

        instanciaPanel = new Pane();
        instanciaPanel.setPrefSize(900,650);

        cajaVertical = new VBox(20);

        cajaVertical.setLayoutX(25);
        cajaVertical.setLayoutY(20);

        tablaEmpleados = new TableView<>();
        
        tablaEmpleados.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        tablaEmpleados.setPrefSize(840,460);

        columnaId = new TableColumn<>("ID");
        columnaNombre = new TableColumn<>("Nombre");
        columnaApellido = new TableColumn<>("Apellido");
        columnaTipo = new TableColumn<>("Tipo");
        columnaSueldo = new TableColumn<>("Sueldo");

        columnaId.setPrefWidth(70);
        columnaNombre.setPrefWidth(180);
        columnaApellido.setPrefWidth(180);
        columnaTipo.setPrefWidth(170);
        columnaSueldo.setPrefWidth(120);

        tablaEmpleados.getColumns().addAll(
                columnaId,
                columnaNombre,
                columnaApellido,
                columnaTipo,
                columnaSueldo
        );

        btnCalcularNomina = new Button("Calcular Nómina");
        btnCalcularNomina.setPrefSize(180,40);

        lblTotalNomina = new Label("Total Nómina: Q0.00");

        cajaVertical.getChildren().addAll(
                tablaEmpleados,
                btnCalcularNomina,
                lblTotalNomina
        );

        instanciaPanel.getChildren().add(cajaVertical);
    }

    public static ResumenView getInstanciaResumenView(){
        if (instanciaResumenView == null) {
            instanciaResumenView = new ResumenView();
        }
        return instanciaResumenView;
    }

    public Pane getInstanciaPanel(){
        return instanciaPanel;
    }

    public void setInstanciaPanel(Pane instanciaPanel){
        this.instanciaPanel = instanciaPanel;
    }

    public VBox getCajaVertical(){
        return cajaVertical;
    }

    public void setCajaVertical(VBox cajaVertical){
        this.cajaVertical = cajaVertical;
    }

    public TableView<Empleado> getTablaEmpleados(){
        return tablaEmpleados;
    }

    public void setTablaEmpleados(TableView<Empleado> tablaEmpleados){
        this.tablaEmpleados = tablaEmpleados;
    }

    public TableColumn<Empleado, Integer> getColumnaId(){
        return columnaId;
    }

    public void setColumnaId(TableColumn<Empleado, Integer> columnaId){
        this.columnaId = columnaId;
    }

    public TableColumn<Empleado, String> getColumnaNombre(){
        return columnaNombre;
    }

    public void setColumnaNombre(TableColumn<Empleado, String> columnaNombre){
        this.columnaNombre = columnaNombre;
    }
    
    public TableColumn<Empleado, String> getColumnaApellido() {
    return columnaApellido;
    }
    
    public void setColumnaApellido(TableColumn<Empleado, String> columnaApellido) {
    this.columnaApellido = columnaApellido;
    }

    public TableColumn<Empleado, String> getColumnaTipo(){
        return columnaTipo;
    }

    public void setColumnaTipo(TableColumn<Empleado, String> columnaTipo){
        this.columnaTipo = columnaTipo;
    }

    public TableColumn<Empleado, Double> getColumnaSueldo(){
        return columnaSueldo;
    }

    public void setColumnaSueldo(TableColumn<Empleado, Double> columnaSueldo){
        this.columnaSueldo = columnaSueldo;
    }

    public Button getBtnCalcularNomina(){
        return btnCalcularNomina;
    }
    
    public void setBtnCalcularNomina(Button btnCalcularNomina){
        this.btnCalcularNomina = btnCalcularNomina;
    }
    
    public Label getLblTotalNomina(){
        return lblTotalNomina;
    }
    
    public void setLblTotalNomina(Label lblTotalNomina){
        this.lblTotalNomina = lblTotalNomina;
    }
}
