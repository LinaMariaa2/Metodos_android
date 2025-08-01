package com.example.consumoapis.view;

import static android.app.ProgressDialog.show;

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

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.consumoapis.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class PutActivity extends AppCompatActivity {
    private EditText editTextPostId, editTextNewTitle, editTextNewBody;

    private Button buttonUpdate;
    private TextView textViewApiResult;
    private RequestQueue requestQueue;

    private static final String BASE_API_URL = "https://jsonplaceholder.typicode.com/posts/";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_put);
        editTextPostId = findViewById(R.id.editTextPostId);
        editTextNewTitle = findViewById(R.id.editTextNewTitle);
        editTextNewBody = findViewById(R.id.editTextNewBody);
        buttonUpdate = findViewById(R.id.buttonUpdate);
        textViewApiResult = findViewById(R.id.textViewApiResult);

        // Inicializar la cola de solicitudes de Volley

        requestQueue = Volley.newRequestQueue(this);

        buttonUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String postId = editTextPostId.getText().toString().trim();
                String newTitle = editTextNewTitle.getText().toString().trim();
                String newBody = editTextNewBody.getText().toString().trim();
                if (postId.isEmpty() || newTitle.isEmpty() || newBody.isEmpty()){
                    Toast.makeText(PutActivity.this,"Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
                }else {
                    // Llamar al metodo actualizar
                    updatePost(postId, newTitle, newBody);
                }
            }
        });


    }
    private void updatePost(String postId, String newTitle, String newBody){
        // Construir la URL completa para el post específico
        String apiUrl = BASE_API_URL + postId;
        // Construir el objeto JSON que se enviará en el cuerpo de la solicitud
        JSONObject postData = new JSONObject();
        try{
            postData.put("id", Integer.parseInt(postId));
            postData.put("title", newTitle);
            postData.put("body",newBody);
            postData.put("userId", 1);
        }catch (JSONException e){
            e.printStackTrace();
        }
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.PUT, apiUrl, postData, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                // La solicitud fue exitosa, procesar la respuesta
                try {
                    String id = response.getString("id");
                    String responseTitle = response.getString("title");
                    String responseBody = response.getString("body");
                    int userId = response.getInt("userId");

                    String result = "Post actualizando exitosamente:\n" + "ID:" + id + "\n" + "Titulo:" + responseTitle + "\n" + "Cuerpo:" + responseBody + "\n" + "UserID:" + userId;
                    textViewApiResult.setText(result);
                    Toast.makeText(PutActivity.this, "Post" + id + "actualizado", Toast.LENGTH_LONG).show();
                    // Opcional: limpiar los campos después de un envío exitoso
                    editTextPostId.setText("");
                    editTextNewTitle.setText("");
                    editTextNewBody.setText("");

                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(PutActivity.this, "Error al parsear la respuesta JSON: " + e.getMessage(), Toast.LENGTH_LONG).show();

                }

            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Manejar errores de la solicitud
                        Toast.makeText(PutActivity.this, "Error al actualizar post:"+error.getMessage(), Toast.LENGTH_LONG).show();
                        textViewApiResult.setText("Error al conectar con la API: " + error.getMessage());
                        error.printStackTrace();

                    }
                }
        ){
            @Override
            public Map<String, String> getHeaders(){
                Map<String, String>headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }
        };
        // Añadir la solicitud a la cola de Volley
        requestQueue.add(jsonObjectRequest);

    }
}