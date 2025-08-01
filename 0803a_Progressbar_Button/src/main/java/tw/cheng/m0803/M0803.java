package tw.cheng.m0803;

import android.os.Handler;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class M0803 extends AppCompatActivity implements View.OnClickListener {

    private ProgressBar proBar;
    private ProgressBar p02, p03, p04;
    private Handler mHandler = new Handler();
    private Button b001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m0803);
        setupViewComponent();
    }

    private void setupViewComponent() {
        // 從資源類別R中取得介面元件
        proBar = (ProgressBar) findViewById(R.id.m0803_p001);
        p02 = (ProgressBar) findViewById(R.id.m0803_p002);
        p03 = (ProgressBar) findViewById(R.id.m0803_p003);
        p04 = (ProgressBar) findViewById(R.id.m0803_p004);
        b001 = (Button) findViewById(R.id.m0803_b001);
        proBar.setProgress(0);
        proBar.setSecondaryProgress(0);
        p02.setVisibility(View.INVISIBLE);
        p03.setVisibility(View.INVISIBLE);
        p04.setVisibility(View.INVISIBLE);
        b001.setOnClickListener(this);
    }
    @Override
    public void onClick(View v) {
        proBar.setProgress(0);
        proBar.setSecondaryProgress(0);
        p02.setVisibility(View.VISIBLE);
        p03.setVisibility(View.VISIBLE);
        p04.setVisibility(View.VISIBLE);
        DoLengthyWork work = new DoLengthyWork();
        work.setHandler(mHandler);
        work.setProgressBar(proBar,p02,p03,p04);
        work.start();
        work.checkAccess();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        this.finish();
    }


}
