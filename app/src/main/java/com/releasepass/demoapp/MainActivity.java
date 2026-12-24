package com.releasepass.demoapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

/** One screen with no libraries: change the text, push, and watch a new release arrive. */
public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView text = new TextView(this);
        text.setGravity(Gravity.CENTER);
        text.setTextSize(26);
        text.setText("Demo App đã được cập nhật qua ReleasePass\nPhiên bản " + BuildConfig.VERSION_NAME);
        setContentView(text);
    }
}
