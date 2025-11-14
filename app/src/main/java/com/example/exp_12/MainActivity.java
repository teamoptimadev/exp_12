package com.example.exp_12;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText bpET=findViewById(R.id.bp);
        EditText tET=findViewById(R.id.temp);
        Button btn=findViewById(R.id.button);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int bp=Integer.parseInt(bpET.getText().toString());
                int t=Integer.parseInt(tET.getText().toString());
                String msg;

                if((bp>=60 && bp<=100) && (t==98))
                    msg="Yor are Healthy";
                else
                    msg="Consult a Doctor";

                NotificationManager manager=(NotificationManager) getSystemService(NOTIFICATION_SERVICE);

                String ch_id="nh";
                String ch_name="Health_Notification";

                int importance=NotificationManager.IMPORTANCE_HIGH;

                NotificationChannel channel=new NotificationChannel(ch_id,ch_name,importance);

                manager.createNotificationChannel(channel);

                Intent i=new Intent(MainActivity.this, MainActivity2.class);
                i.putExtra("Message",msg);

                PendingIntent pendingIntent=PendingIntent.getActivity(MainActivity.this,0,i,PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
                NotificationCompat.Builder builder=new NotificationCompat.Builder(MainActivity.this,ch_id);

                builder.setSmallIcon(R.drawable.ic_launcher_background);
                builder.setContentTitle("Health Notification");
                builder.setContentText("BP:"+bp+"Temp:"+t+" message:"+msg);
                builder.setContentIntent(pendingIntent);

                Notification notification=builder.build();
                manager.notify(100,notification);

            }
        });
    }
}