package tw.cheng.m0803;

import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;

import java.util.Calendar;

class DoLengthyWork extends Thread {
    private Handler mHandler;
    private ProgressBar mProBar, Bar02, Bar03, Bar04;
    private final String TAG = "oldpa=>";
    private int lastSec = 0;
    private int Flag = 0;
    private Button btnRe;

    public void run() {

        Calendar begin = Calendar.getInstance();
        do {
            Calendar now = Calendar.getInstance();
            final int iDiffSec = 60 * (now.get(Calendar.MINUTE) - begin.get(Calendar.MINUTE))
                    + now.get(Calendar.SECOND) - begin.get(Calendar.SECOND);     //這個迴圈經過時間有幾秒
            if (lastSec != iDiffSec)        //因為每秒會設定bar很多次，會讓手機當掉，所以如果跟前一次一樣就不執行了
            {
                lastSec = iDiffSec;
                if (iDiffSec * 15 > 100) {
                    mHandler.post(new Runnable() {
                        public void run() {
                            mProBar.setProgress(100);
                            //btnRe.setEnabled(true);
                            Bar02.setVisibility(View.INVISIBLE);
                            Bar03.setVisibility(View.INVISIBLE);
                            Bar04.setVisibility(View.INVISIBLE);
                        }
                    });
                    //System.exit(0);       //整個class結束(這邊是主進度條，跑完就可以結束副程式了
                    break;    //這行其實用不到，只是以防萬一
                }
                mHandler.post(new Runnable() {
                    public void run() {
                        mProBar.setProgress(iDiffSec * 15);     //5是每秒跑的量，可以改
                    }
                });
                if (iDiffSec * 30 < 100)
                    mHandler.post(new Runnable() {
                        public void run() {
                            mProBar.setSecondaryProgress(iDiffSec * 30);

                        }
                    });
                else
                    mHandler.post(new Runnable() {
                        public void run() {
                            mProBar.setSecondaryProgress(100);
                        }
                    });
            }
        }
        while (Flag != 1);
        Log.d(TAG, "end");
    }


    public void setProgressBar(ProgressBar bar01, ProgressBar bar02, ProgressBar bar03, ProgressBar bar04) {
        mProBar = bar01;
        Bar02 = bar02;
        Bar03 = bar03;
        Bar04 = bar04;
    }


    public void setHandler(Handler h) {
        mHandler = h;
    }


    public void setFlag(int i) {
        Flag = i;
    }


}