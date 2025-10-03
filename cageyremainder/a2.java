package com.example.cageyremainder;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;
public class a2 extends Activity {
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.a2);
		Toast.makeText(a2.this, "WELCOME", 3000).show();
	}
}