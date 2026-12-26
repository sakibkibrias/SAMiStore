package com.sami.store;
import android.app.Activity; import android.content.*; import android.graphics.*;
import android.graphics.drawable.*; import android.hardware.biometrics.*;
import android.net.Uri; import android.os.*; import android.provider.Settings;
import android.view.*; import android.widget.*; import java.io.*; import java.net.*;
import java.util.concurrent.*;

public class MainActivity extends Activity {
 static final int BLUE=0xFF007AFF, INK=0xFF111111, GRAY=0xFF6E6E73, BG=0xFFF5F5F7;
 static class App{String name,pkg,ver,size,shortD,longD,url,file;int color;String[] feats;
  App(String n,String p,String v,String s,String sd,String ld,String u,String f,int c,String[]ft){name=n;pkg=p;ver=v;size=s;shortD=sd;longD=ld;url=u;file=f;color=c;feats=ft;}}
 static final App[] APPS={
  new App("SAMiTrain","com.sami.train","3.1.1","622 KB","Bangladesh train live tracking and seat alerts",
   "Track Bangladesh Railway trains live, check seat availability with your own Railway account, and get instant seat alerts when refund seats open. All premium features are free.",
   "https://github.com/sakibkibrias/SAMiTrain/releases/download/v3.1.1/SAMiTrain-3.1.1.apk","SAMiTrain-3.1.1.apk",0xFF007AFF,
   new String[]{"Live train position with auto-refresh","Seat availability and fare check","Free Seat Alert with notifications","Journey alarm and station board","Bangla and English, Light and Dark"}),
  new App("Samiboard","com.sami.keyboard","2.1.7","2.2 MB","Apple-style keyboard with 100 themes",
   "A premium Apple-style keyboard for Android with liquid glass design, Avro Bangla typing, 42 languages and real mechanical keyboard sounds.",
   "https://github.com/sakibkibrias/Samiboard/releases/download/v2.1.7/Samiboard-2.1.7.apk","Samiboard-2.1.7.apk",0xFF5856D6,
   new String[]{"100 classified premium themes","42 languages, Avro Bangla typing","20 mechanical keyboard sounds","Auto-learning word suggestions","Light, Dark and System appearance"}),
  new App("Routine Tracker","com.sami.routinetracker","3.7","2.0 MB","30 Days Challenge routine tracker",
   "Change yourself in 30 days. Tick daily tasks, track prayers with notifications, and watch your progress with charts in a liquid glass interface.",
   "https://github.com/sakibkibrias/RoutineTracker/releases/download/v3.7/RoutineTracker-3.7.apk","RoutineTracker-3.7.apk",0xFF34C759,
   new String[]{"Today, Progress, Calendar, Profile","Prayer times and notifications","Streak, pie and bar charts","48 languages with search","Avatar picker and beauty camera"}),
  new App("Liquid Glass Music","com.sami.liquidglassmusic","1.1","166 KB","3D liquid glass music player",
   "A beautiful 3D liquid glass music player with full song playback and synced lyrics, in Auto, Light and Dark modes.",
   "https://github.com/sakibkibrias/LiquidGlassMusic/releases/download/v1.1/LiquidGlassMusic-1.1.apk","LiquidGlassMusic-1.1.apk",0xFFFF2D55,
   new String[]{"Full songs, not previews","Synced lyrics","3D liquid glass design","Auto, Light and Dark mode","Search and favorites"})};
 int dp(int v){return (int)(v*getResources().getDisplayMetrics().density);}
 TextView tv(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT_BOLD);return t;}
 GradientDrawable round(int color,int r){GradientDrawable g=new GradientDrawable();g.setColor(color);g.setCornerRadius(dp(r));return g;}
 boolean installed(App a){try{getPackageManager().getPackageInfo(a.pkg,0);return true;}catch(Exception e){return false;}}
 View icon(App a,int s){TextView t=tv(a.name.substring(0,1),s/2,Color.WHITE,true);t.setGravity(Gravity.CENTER);
  t.setBackground(round(a.color,18));t.setLayoutParams(new LinearLayout.LayoutParams(dp(s),dp(s)));return t;}
 Button installBtn(App a){boolean ins=installed(a);Button b=new Button(this);b.setText(ins?"Open":"Install");
  b.setTextColor(Color.WHITE);b.setBackground(round(BLUE,20));b.setAllCaps(false);
  b.setPadding(dp(22),dp(6),dp(22),dp(6));
  b.setOnClickListener(v->{if(installed(a)){Intent i=getPackageManager().getLaunchIntentForPackage(a.pkg);if(i!=null)startActivity(i);}else verifyThenDownload(a);});
  return b;}
 protected void onCreate(Bundle b){super.onCreate(b);home();}
 protected void onResume(){super.onResume();}
 public void onBackPressed(){if(detailOpen){home();}else super.onBackPressed();}
 boolean detailOpen=false;
 void home(){detailOpen=false;ScrollView sv=new ScrollView(this);sv.setBackgroundColor(Color.WHITE);
  LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(20),dp(24),dp(20),dp(24));
  root.addView(tv("SAMi Store",30,INK,true));root.addView(tv("Apps by SAMi  •  Verified downloads",14,GRAY,false));
  LinearLayout feat=new LinearLayout(this);feat.setOrientation(LinearLayout.VERTICAL);feat.setBackground(round(BLUE,20));
  feat.setPadding(dp(20),dp(20),dp(20),dp(20));LinearLayout.LayoutParams fp=new LinearLayout.LayoutParams(-1,-2);fp.topMargin=dp(18);feat.setLayoutParams(fp);
  feat.addView(tv("Featured",13,0xFFD6EBFF,true));feat.addView(tv("SAMiTrain 3.1.1",24,Color.WHITE,true));
  feat.addView(tv("Live train tracking, seat alerts — all premium features free.",15,Color.WHITE,false));
  feat.setOnClickListener(v->detail(APPS[0]));root.addView(feat);
  TextView h=tv("All apps",20,INK,true);h.setPadding(0,dp(22),0,dp(8));root.addView(h);
  for(App a:APPS){LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);
   row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(0,dp(12),0,dp(12));row.addView(icon(a,64));
   LinearLayout mid=new LinearLayout(this);mid.setOrientation(LinearLayout.VERTICAL);mid.setPadding(dp(14),0,dp(10),0);
   mid.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));
   mid.addView(tv(a.name,17,INK,true));mid.addView(tv(a.shortD,13,GRAY,false));
   mid.addView(tv("v"+a.ver+"  •  "+a.size,12,GRAY,false));row.addView(mid);row.addView(installBtn(a));
   row.setOnClickListener(v->detail(a));root.addView(row);
   View div=new View(this);div.setBackgroundColor(0xFFE5E5EA);div.setLayoutParams(new LinearLayout.LayoutParams(-1,1));root.addView(div);}
  TextView note=tv("Every download is verified with your fingerprint, face or phone lock before it starts.",13,GRAY,false);
  note.setPadding(0,dp(18),0,0);root.addView(note);sv.addView(root);setContentView(sv);}
 View preview(App a){return new View(this){protected void onDraw(Canvas c){super.onDraw(c);
   Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);int w=getWidth(),h=getHeight();
   p.setColor(BG);c.drawRoundRect(0,0,w,h,dp(20),dp(20),p);
   int pw=dp(150),ph=dp(300),x=(w-pw)/2,y=dp(18);
   p.setColor(INK);c.drawRoundRect(x,y,x+pw,y+ph,dp(24),dp(24),p);
   p.setColor(Color.WHITE);c.drawRoundRect(x+dp(6),y+dp(6),x+pw-dp(6),y+ph-dp(6),dp(20),dp(20),p);
   p.setColor(a.color);c.drawRoundRect(x+dp(16),y+dp(28),x+pw-dp(16),y+dp(86),dp(14),dp(14),p);
   p.setColor(Color.WHITE);p.setTextSize(dp(15));p.setTypeface(Typeface.DEFAULT_BOLD);
   c.drawText(a.name,x+dp(26),y+dp(54),p);p.setTextSize(dp(10));p.setTypeface(Typeface.DEFAULT);
   c.drawText("v"+a.ver,x+dp(26),y+dp(72),p);
   for(int i=0;i<4;i++){p.setColor(0xFFF0F0F3);int top=y+dp(100+i*42);
    c.drawRoundRect(x+dp(16),top,x+pw-dp(16),top+dp(32),dp(10),dp(10),p);
    p.setColor(a.color);c.drawCircle(x+dp(32),top+dp(16),dp(8),p);
    p.setColor(0xFFD8D8DE);c.drawRoundRect(x+dp(48),top+dp(10),x+pw-dp(30),top+dp(16),dp(3),dp(3),p);
    c.drawRoundRect(x+dp(48),top+dp(20),x+pw-dp(56),top+dp(25),dp(3),dp(3),p);}
   p.setColor(BLUE);c.drawRoundRect(x+dp(16),y+ph-dp(48),x+pw-dp(16),y+ph-dp(16),dp(16),dp(16),p);
   p.setColor(Color.WHITE);p.setTextSize(dp(13));p.setTypeface(Typeface.DEFAULT_BOLD);
   String s=installed(a)?"Open":"Install";c.drawText(s,x+(pw-p.measureText(s))/2,y+ph-dp(27),p);}};}
 void detail(App a){detailOpen=true;ScrollView sv=new ScrollView(this);sv.setBackgroundColor(Color.WHITE);
  LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(20),dp(20),dp(20),dp(24));
  TextView back=tv("‹  SAMi Store",16,BLUE,true);back.setOnClickListener(v->home());root.addView(back);
  LinearLayout head=new LinearLayout(this);head.setOrientation(LinearLayout.HORIZONTAL);head.setGravity(Gravity.CENTER_VERTICAL);
  head.setPadding(0,dp(16),0,dp(6));head.addView(icon(a,84));
  LinearLayout hm=new LinearLayout(this);hm.setOrientation(LinearLayout.VERTICAL);hm.setPadding(dp(16),0,0,0);
  hm.addView(tv(a.name,26,INK,true));hm.addView(tv("SAMi",14,BLUE,false));
  hm.addView(tv("Version "+a.ver+"  •  "+a.size,13,GRAY,false));head.addView(hm);root.addView(head);
  Button ib=installBtn(a);LinearLayout.LayoutParams ip=new LinearLayout.LayoutParams(-1,dp(52));ip.topMargin=dp(12);ib.setLayoutParams(ip);root.addView(ib);
  TextView pv=tv("Preview",18,INK,true);pv.setPadding(0,dp(22),0,dp(8));root.addView(pv);
  View prev=preview(a);prev.setLayoutParams(new LinearLayout.LayoutParams(-1,dp(340)));root.addView(prev);
  TextView ab=tv("About this app",18,INK,true);ab.setPadding(0,dp(22),0,dp(6));root.addView(ab);
  root.addView(tv(a.longD,15,INK,false));
  TextView ft=tv("Features",18,INK,true);ft.setPadding(0,dp(18),0,dp(6));root.addView(ft);
  for(String f:a.feats)root.addView(tv("✓  "+f,15,INK,false));
  TextView inf=tv("App info",18,INK,true);inf.setPadding(0,dp(18),0,dp(6));root.addView(inf);
  root.addView(tv("Developer: SAMi\nVersion: "+a.ver+"\nSize: "+a.size+"\nDownloads: verified with biometric or phone lock",14,GRAY,false));
  sv.addView(root);setContentView(sv);}
 void toast(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}
 void verifyThenDownload(App a){
  BiometricPrompt.Builder bb=new BiometricPrompt.Builder(this)
   .setTitle("Verify to download").setSubtitle(a.name+" v"+a.ver)
   .setDescription("Use fingerprint, face, or your phone lock to continue.");
  if(Build.VERSION.SDK_INT>=30)bb.setAllowedAuthenticators(BiometricManager.Authenticators.BIOMETRIC_STRONG|BiometricManager.Authenticators.DEVICE_CREDENTIAL);
  else bb.setDeviceCredentialAllowed(true);
  bb.build().authenticate(new CancellationSignal(),Executors.newSingleThreadExecutor(),
   new BiometricPrompt.AuthenticationCallback(){
    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult r){runOnUiThread(()->download(a));}
    public void onAuthenticationError(int code,String msg){runOnUiThread(()->toast(
      (code==BiometricPrompt.BIOMETRIC_ERROR_NO_DEVICE_CREDENTIAL||code==BiometricPrompt.BIOMETRIC_ERROR_NO_BIOMETRICS)
      ?"Set a phone lock (PIN, pattern or password) first, then try again."
      :"Verification cancelled. Download not started."));}
    public void onAuthenticationFailed(){runOnUiThread(()->toast("Not recognized. Try again."));}});}
 void download(App a){
  if(!getPackageManager().canRequestPackageInstalls()){
   toast("Allow SAMi Store to install apps, then tap Install again.");
   startActivity(new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,Uri.parse("package:"+getPackageName())));return;}
  ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);
  bar.setMax(100);TextView status=tv("Downloading "+a.name+"… 0%",15,INK,false);
  LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);
  box.setPadding(dp(24),dp(24),dp(24),dp(24));box.addView(status);box.addView(bar);
  android.app.AlertDialog dlg=new android.app.AlertDialog.Builder(this).setView(box).setCancelable(false).show();
  new Thread(()->{try{
   HttpURLConnection con=(HttpURLConnection)new URL(a.url).openConnection();
   con.setInstanceFollowRedirects(true);con.connect();
   int total=con.getContentLength();File out=new File(getExternalFilesDir(null),a.file);
   try(InputStream in=con.getInputStream();FileOutputStream fos=new FileOutputStream(out)){
    byte[]buf=new byte[16384];int n;long done=0;
    while((n=in.read(buf))>0){fos.write(buf,0,n);done+=n;int pct=total>0?(int)(done*100/total):0;
     runOnUiThread(()->{bar.setProgress(pct);status.setText("Downloading "+a.name+"… "+pct+"%");});}}
   runOnUiThread(()->{dlg.dismiss();install(a,out);});
  }catch(Exception e){runOnUiThread(()->{dlg.dismiss();toast("Download failed. Check internet and try again.");});}}).start();}
 void install(App a,File f){
  Uri uri=Uri.parse("content://com.sami.store.apkprovider/"+f.getName());
  Intent i=new Intent(Intent.ACTION_VIEW);i.setDataAndType(uri,"application/vnd.android.package-archive");
  i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_ACTIVITY_NEW_TASK);
  grantUriPermission("com.android.packageinstaller",uri,Intent.FLAG_GRANT_READ_URI_PERMISSION);
  try{startActivity(i);}catch(Exception e){toast("Could not open installer.");}}
}
