package PokeApi;

import org.json.JSONArray;
import org.json.JSONObject;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class PokeApiGUI {
    private JPanel mainPanel;
    private JTextField textField1;
    private JLabel imagen1;

    public PokeApiGUI() {
        textField1.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    {
                        String pokemon = textField1.getText();
                        conectar(pokemon);
                    }

                }
            }
        });
    }
    public void conectar(String pokemon)
    {
        try
        {
            HttpClient httpClient = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://pokeapi.co/api/v2/pokemon/" +pokemon)).build();


            HttpResponse<String> response = httpClient.send(request,HttpResponse.BodyHandlers.ofString());

            if(response.statusCode()== 200)
            {
                JSONObject json = new JSONObject(response.body());

                System.out.println(json.getInt("id"));
                System.out.println(json.getString("name"));
                System.out.println(json.getInt("height"));
                System.out.println(json.getInt("weight"));

                System.out.println("habilidades");
                json.getJSONArray("abilities").forEach(ability ->
                {
                    JSONObject abilityJson = (JSONObject) ability;
                    JSONObject abilityname = abilityJson.getJSONObject("ability");
                    System.out.println(abilityname.getString("name"));
                });
                System.out.println("Estadisticas");
                JSONArray stats = json.getJSONArray("stats");
                for ( int i = 0; i < stats.length(); i++ )
                {
                    JSONObject statsJSONObject = (JSONObject) stats.getJSONObject(i);
                    int base = statsJSONObject.getInt("base_stat");
                    String name= statsJSONObject.getJSONObject("stat").getString("name");
                    System.out.println(name+":"+base);
                }
                JSONObject imagen = json.getJSONObject("sprites");
                String urlImagen = imagen.getString("front_default");
                System.out.println(urlImagen);

                java.net.URL url = new java.net.URL(urlImagen);
                ImageIcon ImageIcon =  new ImageIcon(url);
                Image image = ImageIcon.getImage().getScaledInstance(250,250,Image.SCALE_SMOOTH);
                imagen1.setIcon(new ImageIcon(image));
                imagen1.setText("");

            }
        }
        catch (IOException | InterruptedException e)
        {
            e.printStackTrace();

        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("PokeApi");
        frame.setContentPane(new PokeApiGUI().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setSize(800,600);
    }
}