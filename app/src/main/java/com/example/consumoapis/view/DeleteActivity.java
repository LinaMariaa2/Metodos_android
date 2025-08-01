package com.example.consumoapis.view;

import static android.widget.Toast.LENGTH_LONG;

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
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.consumoapis.R;

public class DeleteActivity extends AppCompatActivity {
    private EditText editTextPostId;
    private Button buttonDelete;

    private TextView textViewApiResult;
    private RequestQueue requestQueue;

    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete);

        editTextPostId = findViewById(R.id.editTextPostId);
        buttonDelete = findViewById(R.id.buttonDelete);
        textViewApiResult= findViewById(R.id.textViewApiResult);

        requestQueue = Volley.newRequestQueue(this);


        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String postId = editTextPostId.getText().toString().trim();

                if (postId.isEmpty()) {
                    Toast.makeText(DeleteActivity.this, "Por favor ingrese el id del post a eliminar", Toast.LENGTH_SHORT).show();
                }else{
                    deletePost(postId);
                }
            }
        });
    }

    private void deletePost(String postId){
        //contruimos la url completa para el post especifico
        String apiUrl = API_URL + postId;

        //la solicitud no necesita un cuerpo
        StringRequest stringRequest = new StringRequest(
                Request.Method.DELETE, //metodo delete
                apiUrl,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        String result = "Post con ID" + postId + "eliminado exitosamente.\n" + "Respuesta de la api" + (response.isEmpty() ? "objecto vacio" : response);
                        textViewApiResult.setText(result);
                        Toast.makeText(DeleteActivity.this, "post" + postId + " eliminado", Toast.LENGTH_SHORT).show();
                        editTextPostId.setText(""); // limpiar campo
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(DeleteActivity.this, "Error al eliminar post: " + error.getMessage(), Toast.LENGTH_LONG).show();
                        textViewApiResult.setText("Error al conectar con la API: " + error.getMessage());
                        error.printStackTrace();
                    }
                }
        );
        requestQueue.add(stringRequest);

    }
}