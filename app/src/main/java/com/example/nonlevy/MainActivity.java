package com.example.nonlevy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    int s=0,ts=0,tp1=0,tp2=0,as=0,result=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        EditText samiya=findViewById(R.id.editTextNumber);
        EditText tsope=findViewById(R.id.editTextNumber2);
        EditText tpowder1=findViewById(R.id.editTextNumber3);
        EditText tpowder2=findViewById(R.id.editTextNumber4);
        EditText asope=findViewById(R.id.editTextNumber5);
        Button calculate=findViewById(R.id.button);
        TextView amount=findViewById(R.id.textView6);

        calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                s=Integer.parseInt(samiya.getText().toString());
                ts=Integer.parseInt(tsope.getText().toString());
                tp1=Integer.parseInt(tpowder1.getText().toString());
                tp2=Integer.parseInt(tpowder2.getText().toString());
                as=Integer.parseInt(asope.getText().toString());
                result=((s*17)+(ts*23)+(tp1*25)+(tp2*30)+(as*30));
                amount.setText(String.valueOf(result));
            }
        });

    }
}