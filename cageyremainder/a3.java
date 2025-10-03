package com.example.cageyremainder;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.net.Uri;
import android.view.View;
import android.widget.Toast;
@SuppressLint("ShowToast")
public class a3 extends Activity {
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.a3);
		Toast.makeText(a3.this, "WELCOME", 3000).show();
	}
	public void goToSo (View view) {
        goToUrl ( "https://docs.google.com/spreadsheets/d/1bpOpnjhvIkk_hsdXIQLMHlFm4wV8-KW08r8K6dW2Scw/edit?usp=sharing");
    }
	private void goToUrl (String url) {
        Uri uriUrl = Uri.parse(url);
        Intent launchBrowser = new Intent(Intent.ACTION_VIEW, uriUrl);
        startActivity(launchBrowser);
    }
}