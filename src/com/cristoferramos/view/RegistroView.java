/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.view;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

/**
 *
 * @author Cristofer Ramos
 */
public class RegistroView{

    private static RegistroView instanciaRegistroView;

    private Pane instanciaPanel;
    private VBox cajaVertical;
    private GridPane formulario;

    private Label lblTipoEmpleado;
    private ComboBox<String> cmbTipoEmpleado;

    private Label lblIdEmpleado;
    private Label lblNombreEmpleado;
    private Label lblApellidoEmpleado;

    private TextField txtIdEmpleado;
    private TextField txtNombreEmpleado;
    private TextField txtApellidoEmpleado;

    private Label lblSueldoMensual;
    private TextField txtSueldoMensual;

    private Label lblCostoHora;
    private Label lblHorasTrabajadas;

    private TextField txtCostoHora;
    private TextField txtHorasTrabajadas;

    private Label lblVentasTotales;
    private Label lblPorcentajeComision;

    private TextField txtVentasTotales;
    private TextField txtPorcentajeComision;

    private Button btnGuardar;
    private Button btnLimpiar;

    private RegistroView(){
        construirVista();
    }

    private void construirVista(){

        instanciaPanel = new Pane();
        instanciaPanel.setPrefSize(900,650);

        cajaVertical = new VBox(20);
        cajaVertical.setLayoutX(70);
        cajaVertical.setLayoutY(25);
        cajaVertical.setAlignment(Pos.TOP_CENTER);

        lblTipoEmpleado = new Label("Tipo de Empleado:");

        cmbTipoEmpleado = new ComboBox<>();
        cmbTipoEmpleado.setPrefWidth(350);

        formulario = new GridPane();
        formulario.setHgap(25); //25
        formulario.setVgap(13); //18
        formulario.setPadding(new Insets(20));

        lblIdEmpleado = new Label("ID:");
        txtIdEmpleado = new TextField();
        txtIdEmpleado.setPrefWidth(350);

        lblNombreEmpleado = new Label("Nombre:");
        txtNombreEmpleado = new TextField();
        txtNombreEmpleado.setPrefWidth(350);

        lblApellidoEmpleado = new Label("Apellido:");
        txtApellidoEmpleado = new TextField();
        txtApellidoEmpleado.setPrefWidth(350);

        lblSueldoMensual = new Label("Sueldo Mensual:");
        txtSueldoMensual = new TextField();
        txtSueldoMensual.setPrefWidth(350);

        lblCostoHora = new Label("Costo por Hora:");
        txtCostoHora = new TextField();
        txtCostoHora.setPrefWidth(350);

        lblHorasTrabajadas = new Label("Horas Trabajadas:");
        txtHorasTrabajadas = new TextField();
        txtHorasTrabajadas.setPrefWidth(350);

        lblVentasTotales = new Label("Ventas Totales:");
        txtVentasTotales = new TextField();
        txtVentasTotales.setPrefWidth(350);

        lblPorcentajeComision = new Label("Porcentaje Comisión:");
        txtPorcentajeComision = new TextField();
        txtPorcentajeComision.setPrefWidth(350);

        btnGuardar = new Button("Guardar");
        btnGuardar.setPrefSize(150,40);

        btnLimpiar = new Button("Limpiar");
        btnLimpiar.setPrefSize(150,40);

        formulario.add(lblIdEmpleado,0,0);
        formulario.add(txtIdEmpleado,1,0);

        formulario.add(lblNombreEmpleado,0,1);
        formulario.add(txtNombreEmpleado,1,1);

        formulario.add(lblApellidoEmpleado,0,2);
        formulario.add(txtApellidoEmpleado,1,2);

        formulario.add(lblSueldoMensual,0,3);
        formulario.add(txtSueldoMensual,1,3);

        formulario.add(lblCostoHora,0,4);
        formulario.add(txtCostoHora,1,4);

        formulario.add(lblHorasTrabajadas,0,5);
        formulario.add(txtHorasTrabajadas,1,5);

        formulario.add(lblVentasTotales,0,6);
        formulario.add(txtVentasTotales,1,6);

        formulario.add(lblPorcentajeComision,0,7);
        formulario.add(txtPorcentajeComision,1,7);

        formulario.add(btnGuardar,0,8);
        formulario.add(btnLimpiar,1,8);

        cajaVertical.getChildren().addAll(
                lblTipoEmpleado,
                cmbTipoEmpleado,
                formulario
        );

        instanciaPanel.getChildren().add(cajaVertical);
    }

    public static RegistroView getInstanciaRegistroView(){
        if (instanciaRegistroView == null) {
            instanciaRegistroView = new RegistroView();
        }
        return instanciaRegistroView;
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

    public GridPane getFormulario(){
        return formulario;
    }

    public void setFormulario(GridPane formulario){
        this.formulario = formulario;
    }

    public Label getLblTipoEmpleado(){
        return lblTipoEmpleado;
    }

    public void setLblTipoEmpleado(Label lblTipoEmpleado){
        this.lblTipoEmpleado = lblTipoEmpleado;
    }

    public ComboBox<String> getCmbTipoEmpleado(){
        return cmbTipoEmpleado;
    }

    public void setCmbTipoEmpleado(ComboBox<String> cmbTipoEmpleado){
        this.cmbTipoEmpleado = cmbTipoEmpleado;
    }

    public Label getLblIdEmpleado(){
        return lblIdEmpleado;
    }

    public void setLblIdEmpleado(Label lblIdEmpleado){
        this.lblIdEmpleado = lblIdEmpleado;
    }

    public Label getLblNombreEmpleado(){
        return lblNombreEmpleado;
    }

    public void setLblNombreEmpleado(Label lblNombreEmpleado){
        this.lblNombreEmpleado = lblNombreEmpleado;
    }

   public Label getLblApellidoEmpleado(){
    return lblApellidoEmpleado;
    }

    public void setLblApellidoEmpleado(Label lblApellidoEmpleado){
        this.lblApellidoEmpleado = lblApellidoEmpleado;
    }

    public TextField getTxtApellidoEmpleado(){
        return txtApellidoEmpleado;
    }

    public void setTxtApellidoEmpleado(TextField txtApellidoEmpleado){
        this.txtApellidoEmpleado = txtApellidoEmpleado;
    }

    public TextField getTxtIdEmpleado(){
        return txtIdEmpleado;
    }

    public void setTxtIdEmpleado(TextField txtIdEmpleado){
        this.txtIdEmpleado = txtIdEmpleado;
    }

    public TextField getTxtNombreEmpleado(){
        return txtNombreEmpleado;
    }

    public void setTxtNombreEmpleado(TextField txtNombreEmpleado){
        this.txtNombreEmpleado = txtNombreEmpleado;
    }

    public Label getLblSueldoMensual(){
        return lblSueldoMensual;
    }

    public void setLblSueldoMensual(Label lblSueldoMensual){
        this.lblSueldoMensual = lblSueldoMensual;
    }

    public TextField getTxtSueldoMensual(){
        return txtSueldoMensual;
    }

    public void setTxtSueldoMensual(TextField txtSueldoMensual){
        this.txtSueldoMensual = txtSueldoMensual;
    }

    public Label getLblCostoHora(){
        return lblCostoHora;
    }

    public void setLblCostoHora(Label lblCostoHora){
        this.lblCostoHora = lblCostoHora;
    }

    public Label getLblHorasTrabajadas(){
        return lblHorasTrabajadas;
    }

    public void setLblHorasTrabajadas(Label lblHorasTrabajadas){
        this.lblHorasTrabajadas = lblHorasTrabajadas;
    }

    public TextField getTxtCostoHora(){
        return txtCostoHora;
    }

    public void setTxtCostoHora(TextField txtCostoHora){
        this.txtCostoHora = txtCostoHora;
    }

    public TextField getTxtHorasTrabajadas(){
        return txtHorasTrabajadas;
    }

    public void setTxtHorasTrabajadas(TextField txtHorasTrabajadas){
        this.txtHorasTrabajadas = txtHorasTrabajadas;
    }

    public Label getLblVentasTotales(){
        return lblVentasTotales;
    }

    public void setLblVentasTotales(Label lblVentasTotales){
        this.lblVentasTotales = lblVentasTotales;
    }

    public Label getLblPorcentajeComision() {
        return lblPorcentajeComision;
    }

    public void setLblPorcentajeComision(Label lblPorcentajeComision){
        this.lblPorcentajeComision = lblPorcentajeComision;
    }

    public TextField getTxtVentasTotales(){
        return txtVentasTotales;
    }

    public void setTxtVentasTotales(TextField txtVentasTotales){
        this.txtVentasTotales = txtVentasTotales;
    }

    public TextField getTxtPorcentajeComision(){
        return txtPorcentajeComision;
    }

    public void setTxtPorcentajeComision(TextField txtPorcentajeComision){
        this.txtPorcentajeComision = txtPorcentajeComision;
    }

    public Button getBtnGuardar(){
        return btnGuardar;
    }

    public void setBtnGuardar(Button btnGuardar){
        this.btnGuardar = btnGuardar;
    }

    public Button getBtnLimpiar(){
        return btnLimpiar;
    }

    public void setBtnLimpiar(Button btnLimpiar){
        this.btnLimpiar = btnLimpiar;
    }
}