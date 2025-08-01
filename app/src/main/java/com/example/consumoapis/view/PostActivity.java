package com.example.consumoapis.view;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.consumoapis.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostActivity extends AppCompatActivity {

    private EditText editTextTitle, editTextBody;
    private Button buttonSubmit;
    private TextView textViewResult;
    private RequestQueue requestQueue;

    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts";

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post);

        editTextTitle = findViewById(R.id.editTexxtTitle);
        editTextBody = findViewById(R.id.editTextBody);
        buttonSubmit = findViewById(R.id.buttonSubmit);
        textViewResult = findViewById(R.id.textViewApiResult);


        // Inicializar la cola de solicitudes de volley

        requestQueue = Volley.newRequestQueue(this);
        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //obtener datos del usuario
                String title = editTextTitle.getText().toString().trim();
                String body = editTextBody.getText().toString().trim();

                if (title.isEmpty() || body.isEmpty()){
                    Toast.makeText(PostActivity.this, "Por favor completre todos los cambios", Toast.LENGTH_SHORT).show();

                }else {
                    // Llamar al metodo para crear el post

                    createPost(title, body);

                }

            }
        });
    }
    private void createPost(String title, String body){
        // construir el objeto Json que se enviara en el cuerpo de la solicitud
        JSONObject postData = new JSONObject();
        try{
            postData.put("title", title);
            postData.put("body", body);
            postData.put("userId", 1);


        }catch (JSONException e){
            e.printStackTrace();
        }

        //Crear la solicitud POST

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                API_URL,
                postData, //Json que se enviara
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        // La solicitud fue exitosa, procesar la respuesta
                        try {
                            String id = response.getString("id");
                            String responseTitle = response.getString("title");
                            String responseBody = response.getString("body");

                            String result = "Post creado exitosamente:\n" + "ID: " + id + "\n" + "Titulo" + responseTitle + "\n" + "Cuerpo: " + responseBody;
                            textViewResult.setText(result);

                            Toast.makeText(PostActivity.this, "Post creado con ID: " + id, Toast.LENGTH_LONG).show();
                            editTextTitle.setText("");
                            editTextBody.setText("");


                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(PostActivity.this, "Error al parsear la respuesta JSON: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Manejar errores de la solicitud
                        Toast.makeText(PostActivity.this,"Error al crear post: "+error.getMessage(), Toast.LENGTH_SHORT).show();
                        textViewResult.setText("error al conectar con la API"+ error.getMessage());
                        error.printStackTrace();
                    }
                }
        ){
            @Override
            public Map<String, String> getHeaders(){
                Map<String,String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json"); //Indicamos que el cuerpo es Json
                return headers;
            }

        };
        requestQueue.add(jsonObjectRequest);
    }

}