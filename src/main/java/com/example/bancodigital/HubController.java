package com.example.bancodigital;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.FileReader;


public class HubController {
    @FXML
    protected Label hubText;
    @FXML
    protected Label hubText2;
    @FXML
    protected ImageView icon;
    @FXML
    protected ImageView icon2;
    @FXML
    protected ImageView icon3;
    public void initialize() {
            // LER SALDO DO USUÁRIO

           try( FileReader reader = new FileReader("C:\\Users\\igore\\IdeaProjects\\Banco DIgital\\src\\main\\java\\com\\example\\bancodigital\\capiBas\\session.json")){
               JSONParser parser = new JSONParser();
               JSONObject user = (JSONObject) parser.parse(reader);
               hubText2.setText("Seu saldo atual é: \nR$" +  user.get("saldo"));
               hubText.setText("Olá " + user.get("name") + " bem-vindo!");
                System.out.println(user.get("saldo"));

           }

           catch (Exception e) {
               e.printStackTrace();
           }

            // CARREGAR ICONES
            Image img  = new Image(getClass().getResourceAsStream("/imagens/icone_deposito.png"));
            icon.setImage(img);
            Image img2  = new Image(getClass().getResourceAsStream("/imagens/icone_saque.png"));
            icon2.setImage(img2);
            Image img3  = new Image(getClass().getResourceAsStream("/imagens/icone_bloqueado.png"));
            icon3.setImage(img3);



        }
}
