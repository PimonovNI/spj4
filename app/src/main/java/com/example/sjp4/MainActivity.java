package com.example.sjp4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onGrpBtnClick(View view) {
        var spinner = (Spinner) findViewById(R.id.spinner);
        var num = (String) spinner.getSelectedItem();

        var intent = new Intent(this, StudentGroupActivity.class);
        intent.putExtra(StudentGroupActivity.GROUP_NUMBER, num);

        startActivity(intent);
    }

    public void onBtnClick(View view) {
        var field = (TextView) findViewById(R.id.students_text);
        var text = String.join("\n", StudentsGroup.names());
        field.setText(text);
    }
}
