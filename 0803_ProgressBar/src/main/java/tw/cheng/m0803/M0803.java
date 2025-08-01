package tw.cheng.m0803;

import android.os.Handler;
import android.os.Bundle;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

public class M0803 extends AppCompatActivity {

    private ProgressBar proBar;
    private Handler mHandler = new Handler();
    String TAG="oldpa=>";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m0803);
        setupViewComponent();
    }
    private void setupViewComponent() {

        // 從資源類別R中取得介面元件
         proBar = (ProgressBar) findViewById(R.id.m0803_p001);

        DoLengthyWork work = new DoLengthyWork();

        work.setHandler(mHandler);
        work.setProgressBar(proBar);
        work.start();
        work.checkAccess();
    }
    @Override
    protected void onStop() {
        super.onStop();
        mHandler.removeCallbacks(null);
        this.finish();
    }
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        mHandler.removeCallbacks(null);
        this.finish();
    }
}
