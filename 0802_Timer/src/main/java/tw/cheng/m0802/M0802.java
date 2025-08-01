package tw.cheng.m0802;


import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class M0802 extends AppCompatActivity {

    private TextView time;
    private long startTime;
    private long spentTime;
    private long minius,seconds;
    private Handler handler =new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m0802);
        setupViewComponent();
    }

    private void setupViewComponent() {
        time = (TextView) findViewById(R.id.m0802_timer);
        // 取得目前時間
        startTime = System.currentTimeMillis();
        // 設定Delay的時間
        handler.postDelayed(updateTimer, 100);
    }

    private Runnable updateTimer = new Runnable() {
        @Override
        public void run() {
            spentTime = System.currentTimeMillis() - startTime;
            // 計算目前已過分鐘數
            minius = (spentTime / 1000) / 60;
            // 計算目前已過秒數
            seconds = (spentTime / 1000) % 60;

            time.setText( String.format("%02d", minius) + "："+ String.format("%02d", seconds));

            handler.postDelayed(this, 1000); //真正延遲的時間 若要5秒更新一次, 則改成 5000

        }
    };

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(updateTimer);
        this.finish();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        handler.removeCallbacks(updateTimer);
        this.finish();
    }
}
