package com.lotosman.tizchin;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;

public class MainActivity extends Activity {
 private WebView webView;

 private boolean openExternalLink(String url) {
  if (url == null) return false;
  if (url.startsWith("mailto:")) {
   try {
    Intent email = new Intent(Intent.ACTION_SENDTO, Uri.parse(url));
    startActivity(Intent.createChooser(email, "ارسال ایمیل با"));
   } catch (Exception e) {
    Toast.makeText(this, "برنامه‌ای برای ارسال ایمیل نصب یا فعال نیست.", Toast.LENGTH_LONG).show();
   }
   return true;
  }
  if (url.startsWith("https://t.me/") || url.startsWith("http://t.me/")) {
   try {
    Intent telegram = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
    startActivity(telegram);
   } catch (Exception e) {
    Toast.makeText(this, "مرورگر یا تلگرام برای باز کردن این پیوند در دسترس نیست.", Toast.LENGTH_LONG).show();
   }
   return true;
  }
  return false;
 }

 @Override public void onCreate(Bundle savedInstanceState) {
  super.onCreate(savedInstanceState);
  requestWindowFeature(Window.FEATURE_NO_TITLE);
  getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
  webView=new WebView(this);
  WebSettings s=webView.getSettings();
  s.setJavaScriptEnabled(true);
  s.setDomStorageEnabled(true);
  webView.setWebViewClient(new WebViewClient() {
   @Override public boolean shouldOverrideUrlLoading(WebView view, String url) {
    return openExternalLink(url);
   }
   @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
    return openExternalLink(request.getUrl().toString());
   }
  });
  webView.setWebChromeClient(new WebChromeClient());
  setContentView(webView);
  webView.loadUrl("file:///android_asset/index.html");
 }

 @Override public void onBackPressed() {
  if(webView!=null&&webView.canGoBack()) webView.goBack();
  else super.onBackPressed();
 }
}