package tw.cheng.m0802;

import android.media.MediaPlayer;
import android.os.Handler;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class M0802 extends AppCompatActivity implements View.OnClickListener {

    private TextView time,ans01,text001;
    private Handler handler = new Handler();
    private DatePicker date01;
    private TimePicker time01;
    private Button b001;
    private MediaPlayer startmusic;
    private Integer years01, months01,dates01,hours01,minius01;
    private long startTime,endTime,hours,minius,seconds;
    private long spentTime;
    private Calendar cg;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m0802);
        setupViewComponent();
    }

    private void setupViewComponent() {
        time = (TextView) findViewById(R.id.m0802_timer);
        date01 = (DatePicker) findViewById(R.id.m0802_date01);
        time01 = (TimePicker) findViewById(R.id.m0802_time01);
        b001 = (Button) findViewById(R.id.m0802_b001);
        ans01 = (TextView) findViewById(R.id.m0802_ans01);
        text001 = (TextView) findViewById(R.id.m0802_t001);
        startmusic = MediaPlayer.create(M0802.this, R.raw.s01);// 抓取歌曲

        b001.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        String s = getString(R.string.txtResult);
        years01 = date01.getYear();//取得畫面的"年"
        months01 = date01.getMonth();//取得畫面的"月"
        dates01 = date01.getDayOfMonth();//取得畫面的"日"
        hours01 = time01.getHour();// 取得畫面的"小時"
        minius01 = time01.getMinute();// 取得畫面的"分鐘"

        // 顯示選擇的日期和時間
        ans01.setText(s +
                years01 + getString(R.string.n_yy) +
                (months01 + 1) + getString(R.string.n_mm)     +
                dates01 + getString(R.string.m_dd) +
                hours01 + getString(R.string.d_hh) +
                minius01      + getString(R.string.d_mm));
        //--------------------------------------
        cg = Calendar.getInstance();//設定日曆新物件
        cg.set(years01, months01, dates01, hours01, minius01);//將日期及時間設定進去物件
        endTime = cg.getTimeInMillis();//取得時間毫秒資料
        // 設定開始Delay的時間
        handler.postDelayed(updateTimer, 1000);// 停多久開始做這個動作
    }
    private Runnable updateTimer = new Runnable() {
        @Override
        public void run() {
            spentTime = endTime - System.currentTimeMillis();
            hours = (spentTime / 1000) / 60 / 60;// 計算目前已過小時數
            minius = (spentTime / 1000) / 60 % 60;// 計算目前已過分鐘數
            seconds = (spentTime / 1000) % 60;// 計算目前已過秒數(取餘數)

            if (spentTime < 0 || hours > 999) {
                Toast.makeText(getApplicationContext(), getString(R.string.msg),
                        Toast.LENGTH_LONG).show();
                time.setText(getString(R.string.timer));
                text001.setText(getString(R.string.txtResult));
                handler.removeCallbacks(updateTimer);
            } else {
                text001.setText(getString(R.string.m0802_alerm));
                music_set();//音樂重設
                // format("%02d", minius)將時間格式化為兩位數
                time.setText(String.format("%02d", hours) + "：" + String.format("%02d", minius) + "："
                        + String.format("%02d", seconds));
                handler.postDelayed(this, 1000);// 真正延遲的時間，若要5秒更新一次，則改成5000

                if (hours == 0 && minius == 0 && seconds == 0) {
                    startmusic.start();
                    text001.setText(getString(R.string.m0802_play));
                    handler.removeCallbacks(updateTimer);// 結束緒
                }
            }
        }
    };

    //音樂恢復初始設定值
    public void music_set() {
        //--中斷播放中音樂--
        if (startmusic != null && startmusic.isPlaying())   startmusic.stop();
    }



    @Override
    protected void onStop() {
        super.onStop();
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
