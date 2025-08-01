package tw.cheng.m0801;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;

import androidx.appcompat.app.AppCompatActivity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class M0801 extends AppCompatActivity implements View.OnClickListener{

    private DatePicker mDatePik;
    private TextView mTxtResult;
    private Button mBtnOK;
    private TimePicker mTimePik;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m0801);
        setupViewComponent();
    }

    private void setupViewComponent() {
        // 從資源類別R中取得介面元件
        mDatePik = (DatePicker)findViewById(R.id.m0801_date01);
        mTimePik = (TimePicker) findViewById(R.id.m0801_time01);
        mTxtResult = (TextView)findViewById(R.id.m0801_t001);
        mBtnOK = (Button)findViewById(R.id.m0801_b001);
        mBtnOK.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        String s = getString(R.string.result);
        String ss = Convert24to12(mTimePik.getHour() + ":" + mTimePik.getMinute()+":00");
        mTxtResult.setText(s +
                        mDatePik.getYear() + getString(R.string.n_yy) +
                        (mDatePik.getMonth()+1) + getString(R.string.n_mm) +
                        mDatePik.getDayOfMonth() +getString(R.string.m_dd) +
//
                        mTimePik.getHour() + getString(R.string.d_hh) +
                        mTimePik.getMinute() + getString(R.string.d_mm)
                +"\n"+"("+ss+")"
        );
    }
    public static String Convert24to12(String time)
    {
        String convertedTime ="";
        try {
            SimpleDateFormat displayFormat = new SimpleDateFormat("hh:mm a");
            SimpleDateFormat parseFormat = new SimpleDateFormat("HH:mm:ss");
            Date date = parseFormat.parse(time);
            convertedTime=displayFormat.format(date);
        } catch (final ParseException e) {
            e.printStackTrace();
        }
        return convertedTime;
        //Output will be 10:23 PM
    }
}
