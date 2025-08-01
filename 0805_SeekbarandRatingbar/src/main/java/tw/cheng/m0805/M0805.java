package tw.cheng.m0805;


import android.os.Bundle;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class M0805 extends AppCompatActivity {

    private RatingBar mRatBar;
    private SeekBar mSeekBar;
    private TextView mTxtSeekBar,mTxt1RatBar,mTxt2RatBar;
    private Button b001,b002;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m0805);
        setupViewComponent();
    }

    private void setupViewComponent() {
        // 從資源類別R中取得介面元件
        mRatBar = (RatingBar) findViewById(R.id.m0805_ratBar);
        mSeekBar = (SeekBar) findViewById(R.id.m0805_seekBar);
        mTxtSeekBar = (TextView) findViewById(R.id.m0805_t001);
        mTxt1RatBar = (TextView) findViewById(R.id.m0805_Rat01);
        mTxt2RatBar = (TextView) findViewById(R.id.m0805_Rat02);
        b001 = (Button) findViewById(R.id.m0805_b001);
        b002 = (Button) findViewById(R.id.m0805_b002);
//        mRatBar.setNumStars(6);
//        mRatBar.setRating(6);
//        mRatBar.setStepSize(1.5);
        mSeekBar.setOnSeekBarChangeListener(seekBarOnChangeLis);
        mRatBar.setOnRatingBarChangeListener(ratBarOnChangeLis);
    }


    SeekBar.OnSeekBarChangeListener seekBarOnChangeLis = new SeekBar.OnSeekBarChangeListener(){
        @Override
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            String s = getString(R.string.m0805_SeekBar);
            mTxtSeekBar.setText(s + Integer.toString(progress));
            b001.getBackground().setAlpha((progress ) * 255 /100); //    100:layout max值
//            Settings.System.putInt(getContentResolver(),
//                    Settings.System.SCREEN_BRIGHTNESS_MODE,
//                    (progress ) * 255 /100); //改變亮度
        }
        @Override
        public void onStartTrackingTouch(SeekBar seekBar) { }

        @Override
        public void onStopTrackingTouch(SeekBar seekBar) { }
    };

    RatingBar.OnRatingBarChangeListener ratBarOnChangeLis = new RatingBar.OnRatingBarChangeListener(){

        @Override
        public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
            DecimalFormat sFormat = new DecimalFormat("0.00");
            String s = getString(R.string.m0805_RatBar1);
            mTxt1RatBar.setText(s + Float.toString(rating));
            s = getString(R.string.m0805_RatBar2);
            mTxt2RatBar.setText(s + sFormat.format(mRatBar.getProgress() *5 *2));
            b002.getBackground().setAlpha(mRatBar.getProgress() * 255 /(5*2) ); //12 6顆   10  5顆
        }
    };


}
