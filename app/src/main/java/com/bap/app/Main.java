package com.bap.app;
import android.app.*;import android.os.*;import android.webkit.*;import android.content.*;import android.net.Uri;
public class Main extends Activity{
// Put your website address here to load the live site. Empty = use the file inside the app.
static final String SITE="https://bap-bismillah-enterprise.mahadihasan12989.workers.dev/";
WebView w;String data;ValueCallback<Uri[]> pick;
protected void onCreate(Bundle b){super.onCreate(b);w=new WebView(this);setContentView(w);w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);
w.addJavascriptInterface(this,"Android");w.setWebChromeClient(new WebChromeClient(){public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> c,FileChooserParams p){if(pick!=null)pick.onReceiveValue(null);pick=c;Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("*/*");startActivityForResult(i,2);return true;}});
w.setWebViewClient(new WebViewClient());w.loadUrl(SITE.isEmpty()?"file:///android_asset/index.html":SITE);}
@JavascriptInterface public void save(String d){data=d;Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("application/json");i.putExtra(Intent.EXTRA_TITLE,"BAP-backup.json");startActivityForResult(i,1);}
protected void onActivityResult(int q,int r,Intent i){Uri u=r==RESULT_OK&&i!=null?i.getData():null;
if(q==2&&pick!=null){pick.onReceiveValue(u==null?null:new Uri[]{u});pick=null;}
if(q==1&&u!=null){try{java.io.OutputStream o=getContentResolver().openOutputStream(u,"wt");o.write(data.getBytes("UTF-8"));o.close();android.widget.Toast.makeText(this,"ব্যাকআপ সেভ হয়েছে",0).show();}catch(Exception e){android.widget.Toast.makeText(this,"ব্যাকআপ হয়নি",0).show();}}}}
