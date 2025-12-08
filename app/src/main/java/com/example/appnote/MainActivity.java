package com.example.appnote;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {
    SQLiteDatabase banco;
    EditText txttexto;
    Button btn;
    ListView lista;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

            txttexto = findViewById(R.id.txttexto);
            btn=findViewById(R.id.button);
            lista = findViewById(R.id.listview);

            banco = openOrCreateDatabase("banco",MODE_PRIVATE, null);
            banco.execSQL("CREATE TABLE if not exists notas (id  INTEGER PRIMARY KEY autoincrement,texto varchar)");

            btn.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    String texto = txttexto.getText().toString();

                    ContentValues cv = new ContentValues();
                    cv.put("texto",texto);

                    long status =banco.insert("notas",null,cv);

                    if(status>0){
                        Toast.makeText(MainActivity.this, "INFORMAÇÕES INSERIDAS NO BANCO COM SUCESSO", Toast.LENGTH_SHORT).show();
                    } else{
                        Toast.makeText(MainActivity.this, "ERROR FALHA EM INSERIR INFORMAÇÕES", Toast.LENGTH_SHORT).show();
                    }
                    carregarlista();
                }
            });

            lista.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                }
            });
            carregarlista();
        }

        public void carregarlista(){
            Cursor cursor =banco.rawQuery("SELECT * FROM notas",null);
            cursor.moveToFirst();
            ArrayList<String> textos = new ArrayList<>();
            while(!cursor.isAfterLast())
            {
                textos.add(cursor.getString(1));
                cursor.moveToNext();
            }
            ArrayAdapter<String> adap = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, android.R.id.text1,textos);
            lista.setAdapter(adap);
        }

    }