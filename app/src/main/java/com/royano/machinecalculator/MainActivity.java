package com.royano.aiincome;

import android.app.*;
import android.os.Bundle;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
  int bg=Color.rgb(12,20,34), card=Color.rgb(25,38,57), accent=Color.rgb(42,190,151), white=Color.WHITE, muted=Color.rgb(177,193,210);
  LinearLayout root, body;
  SharedPreferences prefs;
  String[][] modules={
    {"شروع از صفر","آشنایی با مسیر درآمدزایی","انتخاب مهارت مناسب","ساخت برنامه ۳۰ روزه"},
    {"کار با ChatGPT","ساخت حساب و شروع کار","نوشتن پرامپت حرفه‌ای","تولید متن تبلیغاتی","ساخت تقویم محتوا"},
    {"تولید تصویر با هوش مصنوعی","ساخت تصویر محصول","طراحی پوستر تبلیغاتی","ساخت لوگو و هویت بصری"},
    {"تولید ویدئو و ریلز","سناریونویسی ویدئو","ساخت ویدئوی کوتاه","زیرنویس و تدوین با موبایل"},
    {"خدمات قابل فروش","پکیج تولید محتوا","طراحی پست و استوری","ساخت کاتالوگ و منو"},
    {"نمونه‌کار و جذب مشتری","ساخت نمونه‌کار اول","نوشتن پیشنهاد همکاری","پیدا کردن مشتری اول"},
    {"قیمت‌گذاری و فروش","محاسبه قیمت خدمات","مذاکره و دریافت سفارش","تحویل حرفه‌ای و گرفتن نظر"},
    {"پروژه نهایی","ساخت بسته تبلیغاتی کامل","ارائه پروژه و چک‌لیست شروع"}
  };
  String[] descriptions={
    "قرار نیست از قبل مهارتی داشته باشی. در این مسیر با تمرین‌های کوچک، یک خدمت مشخص را انتخاب می‌کنی و قدم‌به‌قدم نمونه‌کار می‌سازی.",
    "ChatGPT را مثل یک دستیار کاری به کار بگیر: دقیق سؤال بپرس، خروجی را اصلاح کن و متن قابل استفاده برای مشتری بساز.",
    "با ابزارهای تولید تصویر، برای یک محصول فرضی عکس تبلیغاتی، پوستر و هویت بصری ساده بساز. خروجی هوش مصنوعی را حتماً بازبینی کن.",
    "از ایده تا سناریو و ویدئوی کوتاه پیش برو. قبل از تحویل، نوشته‌ها، صدا، حق استفاده از素材 و کیفیت نهایی را بررسی کن.",
    "خدمات کوچک و روشن تعریف کن؛ مشتری باید بداند دقیقاً چه چیزی، در چه زمانی و با چه تعداد اصلاح دریافت می‌کند.",
    "نمونه‌کار تمرینی بساز و صادقانه مشخص کن که پروژه فرضی است. بعد با پیام شخصی‌سازی‌شده به کسب‌وکارهای مرتبط پیشنهاد بده.",
    "هزینه زمان، ابزار و اصلاحات را در نظر بگیر. محدوده کار و زمان تحویل را پیش از شروع مکتوب کن.",
    "یک بسته کامل برای کسب‌وکار فرضی بساز: متن، تصویر، پست و ویدئوی کوتاه؛ سپس با چک‌لیست کیفیت آن را ارزیابی کن."
  };
  @Override public void onCreate(Bundle b){super.onCreate(b); prefs=getSharedPreferences("course",0); getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg); home();}
  int dp(int n){return (int)(n*getResources().getDisplayMetrics().density+.5f);}
  TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.RIGHT);if(bold)t.setTypeface(null,Typeface.BOLD);t.setPadding(dp(2),dp(3),dp(2),dp(3));return t;}
  LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
  LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
  void base(String title,String subtitle){
    root=column();root.setBackgroundColor(bg);root.setPadding(dp(18),dp(14),dp(18),dp(12));
    TextView brand=text("ROYANO  •  مسیر یادگیری",12,accent,true);brand.setGravity(Gravity.RIGHT);root.addView(brand);
    TextView h=text(title,25,white,true);h.setPadding(0,dp(12),0,dp(4));root.addView(h);
    TextView sub=text(subtitle,13,muted,false);root.addView(sub);
    ScrollView sc=new ScrollView(this);body=column();body.setPadding(0,dp(12),0,dp(20));sc.addView(body);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));setContentView(root);
  }
  void panel(LinearLayout parent,String title,String desc){
    LinearLayout box=column();box.setBackgroundColor(card);box.setPadding(dp(15),dp(12),dp(15),dp(12));
    TextView a=text(title,16,white,true);box.addView(a);TextView b=text(desc,13,muted,false);box.addView(b);
    LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,dp(6),0,dp(6));parent.addView(box,p);
  }
  Button button(String label){Button b=new Button(this);b.setText(label);b.setTextColor(white);b.setAllCaps(false);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(accent));return b;}
  void home(){
    base("از صفر تا اولین درآمد","یاد بگیر با ابزارهای هوش مصنوعی، خدمات دیجیتال بسازی.");
    int done=prefs.getInt("done",0);
    panel(body,"مسیر تو از اینجا شروع می‌شود","بدون نیاز به تجربه قبلی • آموزش فارسی • تمرین‌محور");
    TextView progress=text("پیشرفت دوره: "+done+" از ۲۶ درس",14,accent,true);body.addView(progress);
    ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.setMax(26);bar.setProgress(done);body.addView(bar,new LinearLayout.LayoutParams(-1,dp(8)));
    TextView warning=text("هدف دوره تضمین درآمد نیست؛ هدف، یادگیری مهارت و آماده‌سازی برای ارائه خدمات واقعی است.",12,muted,false);warning.setPadding(0,dp(10),0,dp(10));body.addView(warning);
    for(int i=0;i<modules.length;i++){
      final int ix=i; boolean locked=i>0&&!prefs.getBoolean("unlocked",false);
      String status=locked?"🔒 دوره ویژه": "درس‌ها: "+modules[i].length;
      panel(body,(i+1)+". "+modules[i][0],status+"  •  "+(i==0?"رایگان":"دسترسی کامل"));
      Button b=button(locked?"مشاهده شرایط دسترسی":"ورود به این بخش");body.addView(b,new LinearLayout.LayoutParams(-1,dp(46)));
      b.setOnClickListener(v->{if(locked)paywall();else module(ix);});
    }
    Button buy=button("بازکردن تمام دوره با خرید یک‌باره");body.addView(buy,new LinearLayout.LayoutParams(-1,dp(52)));buy.setOnClickListener(v->paywall());
  }
  void module(int ix){
    base(modules[ix][0],"بخش "+(ix+1)+" از "+modules.length);
    panel(body,"در این بخش چه یاد می‌گیری؟",descriptions[ix]);
    for(int j=1;j<modules[ix].length;j++){
      final int x=ix,y=j;String key="lesson_"+x+"_"+y;boolean done=prefs.getBoolean(key,false);
      Button b=button((done?"✓  ":"")+(j)+". "+modules[ix][j]);body.addView(b,new LinearLayout.LayoutParams(-1,dp(50)));
      b.setOnClickListener(v->lesson(x,y));
    }
    Button back=button("بازگشت به صفحه اصلی");body.addView(back);back.setOnClickListener(v->home());
  }
  void lesson(int x,int y){
    String title=modules[x][y];
    base(title,"درس عملی • بخش "+(x+1));
    panel(body,"هدف درس","در پایان این درس باید بتوانی یک خروجی قابل نمایش بسازی، نه اینکه فقط با مفهوم آن آشنا شده باشی.");
    String[] steps={
      "۱) یک کسب‌وکار فرضی انتخاب کن؛ مثلاً کافه، فروشگاه پوشاک یا گل‌فروشی.",
      "۲) درخواستت را واضح بنویس: مخاطب، هدف، سبک، محدودیت‌ها و قالب خروجی را مشخص کن.",
      "۳) خروجی هوش مصنوعی را بررسی و اصلاح کن؛ اطلاعات ساختگی، غلط املایی و ادعاهای غیرواقعی را حذف کن.",
      "۴) نتیجه را ذخیره کن و در پوشه نمونه‌کارهایت قرار بده. اگر فرضی است، آن را نمونه‌کار تمرینی معرفی کن."
    };
    for(String s:steps)panel(body,s,"");
    panel(body,"تمرین این درس","یک خروجی کوچک برای یک کسب‌وکار فرضی بساز. کیفیت را با سه معیار وضوح پیام، تناسب با مخاطب و درست‌بودن اطلاعات بررسی کن.");
    Button done=button("این درس را کامل کردم");body.addView(done,new LinearLayout.LayoutParams(-1,dp(50)));
    done.setOnClickListener(v->{String k="lesson_"+x+"_"+y;if(!prefs.getBoolean(k,false))prefs.edit().putBoolean(k,true).putInt("done",prefs.getInt("done",0)+1).apply();new AlertDialog.Builder(this).setMessage("پیشرفتت ذخیره شد. آفرین!").setPositiveButton("ادامه", (d,w)->module(x)).show();});
    Button back=button("بازگشت به فهرست درس‌ها");body.addView(back);back.setOnClickListener(v->module(x));
  }
  void paywall(){
    new AlertDialog.Builder(this).setTitle("دسترسی کامل به دوره").setMessage("نسخه کامل شامل تمام ۸ بخش، تمرین‌ها و پروژه نهایی است. در این نسخه نمایشی، پرداخت واقعی هنوز به درگاه خرید درون‌برنامه‌ای بازار یا مایکت متصل نشده است؛ قبل از انتشار تجاری باید شناسه محصول و پرداخت واقعی اضافه و آزمایش شود.").setPositiveButton("متوجه شدم",null).show();
  }
}
