package org.christiangarcia.system;

import org.christiangarcia.view.CalculadoraView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    
    public static void main(String[] args) {
        System.out.println("Hola mundo");
        launch(args);
    }

    @Override
    public void start(Stage escenarioPrincipal) throws Exception {
        //Vista
        CalculadoraView calculadora = new CalculadoraView();
        
        //nodos
        Pane raiz = new Pane(calculadora.getView());
        
        Scene escena = new Scene(raiz, 266, 390);
        
        escenarioPrincipal.setTitle("Calculadora de Christian");
        escenarioPrincipal.setScene(escena);
        escenarioPrincipal.show();
    }
    
}
