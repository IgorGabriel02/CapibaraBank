package com.example.bancodigital;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;


import java.io.FileReader;


public class HubController {
    @FXML
    protected Label hubText;

    public void initialize() {
            // LER SALDO DO USUÁRIO

           try( FileReader reader = new FileReader("C:\\Users\\igore\\IdeaProjects\\Banco DIgital\\src\\main\\java\\com\\example\\bancodigital\\capiBas\\session.json")){
               JSONParser parser = new JSONParser();
               JSONObject user = (JSONObject) parser.parse(reader);
               hubText.setText("Olá " + user.get("name") + " bem-vindo!");
           }

           catch (Exception e) {
               e.printStackTrace();
           }


        }
}
