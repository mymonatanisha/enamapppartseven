package com.enamnotes.enamapppartseven;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;


import androidx.appcompat.app.AppCompatActivity;


public class ParticipantActivity extends AppCompatActivity {




    private Button goToAddParticipant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_participant);


        goToAddParticipant=findViewById(R.id.idBtnAddNewParticipant);



        goToAddParticipant.setOnClickListener(View ->{
            startActivity(new Intent(this,MainActivity.class));

        });

    }

}
