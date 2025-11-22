package com.example.imaginedragonsfanapp;



import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputLayout;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TrueFan extends AppCompatActivity implements View.OnClickListener{

    private Button btnArrowRegister, btnRegister, btnLogin, btnSubmit, btnTry;
    private TextInputLayout userName, password, email;
    private TextView tvForgotPassword;
    private DataBaseSqlite db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_true_fan);

        init();
        db = new DataBaseSqlite(this);

        //CLEARS THE DATABASE
        //db.DeleteAllRecords();

    }
    public void init()
    {
        btnArrowRegister = findViewById(R.id.btnArrowRegister);
        btnRegister = findViewById(R.id.btnRegister);
        btnLogin = findViewById(R.id.btnLogin);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnTry = findViewById(R.id.btnTry);
        userName = findViewById(R.id.userName);
        password = findViewById(R.id.password);
        email = findViewById(R.id.email);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);


        //listener
        btnArrowRegister.setOnClickListener(this);
        btnRegister.setOnClickListener(this);
        btnLogin.setOnClickListener(this);
        btnSubmit.setOnClickListener(this);
        btnTry.setOnClickListener(this);
        tvForgotPassword.setOnClickListener(this);

        //no sound
        btnArrowRegister.setSoundEffectsEnabled(false);//no default sound when clicked
        btnRegister.setSoundEffectsEnabled(false);
        btnLogin.setSoundEffectsEnabled(false);
        btnSubmit.setSoundEffectsEnabled(false);
        btnTry.setSoundEffectsEnabled(false);
    }

    @SuppressLint("SuspiciousIndentation")
    @Override
    public void onClick(View view) {
        Intent intent = null;
        switch(view.getTag().toString())
        {
            case "tvForgotPassword":
                btnLogin.setVisibility(View.INVISIBLE);
                btnTry.setVisibility(View.INVISIBLE);
                email.setVisibility(View.VISIBLE);
                btnRegister.setVisibility(View.INVISIBLE);
                btnSubmit.setBackgroundColor(Color.GREEN);
                btnSubmit.setTextColor(Color.BLACK);
                password.setHint("Enter Your New Password:");
                break;
            case "btnArrowRegister":
                intent = new Intent(TrueFan.this,MainActivity.class);
                startActivity(intent);
                break;
            case "btnTry":
                btnLogin.setVisibility(View.VISIBLE);
                btnRegister.setVisibility(View.VISIBLE);
                break;
            case "btnLogin":
                password.setVisibility(View.VISIBLE);
                userName.setVisibility(View.VISIBLE);
                email.setVisibility(View.GONE);
                btnSubmit.setVisibility(View.VISIBLE);
                tvForgotPassword.setVisibility(View.VISIBLE);
                btnSubmit.setBackgroundColor(Color.RED);
                btnSubmit.setTextColor(Color.WHITE);
                break;
            case "btnRegister":
                password.setVisibility(View.VISIBLE);
                userName.setVisibility(View.VISIBLE);
                email.setVisibility(View.VISIBLE);
                btnSubmit.setVisibility(View.VISIBLE);
                tvForgotPassword.setVisibility(View.VISIBLE);
                btnSubmit.setBackgroundColor(Color.BLUE);
                btnSubmit.setTextColor(Color.YELLOW);
                break;
            case "btnSubmit":
                ColorStateList mList = btnSubmit.getTextColors();//get color
                int color = mList.getDefaultColor();//get the color in int
                String strUsername = userName.getEditText().getText().toString();
                String strPassword = password.getEditText().getText().toString();
                String strEmail = email.getEditText().getText().toString();
                switch(color) {
                    case Color.WHITE://login
                        if (infoValid(0)) {
                            //check if in data base, if not, send a toast
                            if (db.CheckUsernamePassword(strUsername, password.getEditText().getText().toString()))//user already exists
                            {
                                intent = new Intent(TrueFan.this, FanTrivia.class);
                                intent.putExtra("userName", strUsername);
                                startActivity(intent);
                            } else
                                Toast.makeText(this, "USER DOESN'T EXIST", Toast.LENGTH_SHORT).show();
                        } else
                        {
                            Toast.makeText(this, "PUT VALID INFORMATION IN ALL THE PLACES", Toast.LENGTH_SHORT).show();
                            Toast.makeText(this, "PASSWORD LENGTH MUST BE AT LEAST 9", Toast.LENGTH_LONG).show();
                        }
                        break;
                    case Color.YELLOW://register
                        if (infoValid(1)) {
                            //add to database, send a toast
                            if (db.CheckUsername(strUsername))//username is already taken
                            {
                                Toast.makeText(this, "USERNAME IS TAKEN", Toast.LENGTH_SHORT).show();
                            } else {//username doesn't exist
                                db.CreateRecord(strUsername, strPassword, strEmail);
                                Toast.makeText(this, "USER CREATED SUCCESSFULLY", Toast.LENGTH_SHORT).show();
                                intent = new Intent(TrueFan.this, FanTrivia.class);
                                intent.putExtra("userName", strUsername);
                                startActivity(intent);
                            }
                        } else
                        {
                            Toast.makeText(this, "PUT VALID INFORMATION IN ALL THE PLACES", Toast.LENGTH_SHORT).show();
                            Toast.makeText(this, "PASSWORD LENGTH MUST BE AT LEAST 9", Toast.LENGTH_LONG).show();
                            Toast.makeText(this, "Email must be a valid mail", Toast.LENGTH_LONG).show();
                        }
                        break;
                    case Color.BLACK://forgot password
                        //go to the userName in firebase, change the password, send toast
                        if(!db.CheckUsername(strUsername))
                        {
                            Toast.makeText(this, "USERNAME DOESN'T EXIST", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        //CheckEmail checks with coralation to the username
                        if (db.CheckEmail(strEmail,strUsername) && strPassword.length() > 8)//email doesn't coralte or password not good
                        {
                            if(db.ChangePassword(strUsername,strPassword))//it worked
                        {
                        Toast.makeText(this, "PASSWORD CHANGE SUCCESSFULLY", Toast.LENGTH_SHORT).show();
                        btnLogin.setVisibility(View.VISIBLE);
                        btnTry.setVisibility(View.VISIBLE);
                        btnRegister.setVisibility(View.VISIBLE);
                        password.setHint("Enter Your Password:");
                        btnSubmit.setBackgroundColor(Color.MAGENTA);
                        btnSubmit.setTextColor(Color.WHITE);
                        }
                        else
                            Toast.makeText(this, "PASSWORD WASN'T CHANGED SUCCESSFULLY", Toast.LENGTH_SHORT).show();
                        }
                        else
                            Toast.makeText(this, "EMAIL OR PASSWORD NOT CORRECT OR VALID", Toast.LENGTH_SHORT).show();
                        break;
                }

        }
    }
    public boolean infoValid(int condition)
    {//0 --> login  1 --> register
        if(userName.getEditText().getText().toString().length() > 0)
            if(password.getEditText().getText().toString().length() > 8)//make a password code
                if(condition ==1) {
                    if (emailValidator(email.getEditText().getText().toString()))
                        return true;
                }
                else//condition 0
                    return true;
        return false;
    }
    public boolean emailValidator(String email)
    {//בודק אם מה שנקלט הוא כתובת מייל אפשרית ומחזיר אמת אם כן
        Pattern pattern;
        Matcher matcher;
        final String EMAIL_PATTERN = "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
        pattern = Pattern.compile(EMAIL_PATTERN);
        matcher = pattern.matcher(email);
        return matcher.matches();
    }
}