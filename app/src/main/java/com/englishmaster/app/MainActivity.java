package com.englishmaster.app;
import android.app.Activity; import android.os.Bundle; import android.webkit.*; import android.speech.tts.*; import java.util.*;
public class MainActivity extends Activity {
 private WebView web; private TextToSpeech tts; private boolean ready=false;
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xff111d31);getWindow().setNavigationBarColor(0xff0b1220);web=new WebView(this);setContentView(web);WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);web.setWebViewClient(new WebViewClient());web.addJavascriptInterface(new Bridge(),"AndroidTTS");tts=new TextToSpeech(this,status->{if(status==TextToSpeech.SUCCESS){int r=tts.setLanguage(Locale.US);ready=r!=TextToSpeech.LANG_MISSING_DATA&&r!=TextToSpeech.LANG_NOT_SUPPORTED;selectVoice();}});web.loadUrl("file:///android_asset/index.html");}
 private void selectVoice(){try{Set<Voice> vs=tts.getVoices();if(vs!=null)for(Voice v:vs){if(!v.getLocale().getLanguage().equals("en"))continue;String n=v.getName().toLowerCase(Locale.ROOT);if(n.contains("female")||n.contains("woman")||n.contains("zira")||n.contains("samantha")){tts.setVoice(v);break;}}}catch(Exception ignored){}}
 private class Bridge{@JavascriptInterface public void speak(String text){runOnUiThread(()->{if(tts!=null&&ready)tts.speak(text,TextToSpeech.QUEUE_FLUSH,null,"english_master");});}}
 @Override public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
 @Override protected void onDestroy(){if(tts!=null){tts.stop();tts.shutdown();}if(web!=null)web.destroy();super.onDestroy();}
}
