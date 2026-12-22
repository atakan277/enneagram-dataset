package com.mozartit.ninepersonalty;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Html;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.AppEventsLogger;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class MainActivity extends Activity implements View.OnClickListener {
    private ListQuestionsAdapter LNQ_adapter;
    private int ScreenHeight;
    private double ScreenRatio;
    private int ScreenWidth;
    private int WhichLangSelected;
    private int WhichScreen;
    private Button[] btn_main_famous;
    private int[] btn_main_famous_index;
    private Button btn_main_save;
    private Context cc;
    private Locale current;
    private String current_interstitialad_id;
    private AppDataSource datasource;
    private ImageButton ib_bj;
    private ImageButton ib_chekung;
    private ImageButton ib_guanyin;
    private ImageButton[] ib_main;
    private ImageButton ib_main_close_about_enneagram;
    private ImageButton ib_main_close_listview;
    private ImageButton ib_main_close_lv_details;
    private ImageButton ib_main_famous_close;
    private int[] ib_main_index;
    private ImageButton ib_zg;
    private ImageView iv_logo_title;
    private ImageView iv_main_about_enneagram_resized;
    private ImageView iv_main_about_enneagram_resized1;
    private ImageView[] iv_main_famous_p;
    private int[] iv_main_famous_p_index;
    private ImageView iv_main_lv_details_icon;
    private LinearLayout ll_main_04;
    private LinearLayout ll_main_settings;
    private ListView lv_main;
    private InterstitialAd mInterstitialAd;
    private Player oldplayer;
    private RadioButton[] rb_main;
    private int[] rb_main_index;
    private RadioGroup rg1;
    private RelativeLayout rl_main_about_enneagram;
    private RelativeLayout rl_main_famous;
    private RelativeLayout rl_main_listview;
    private RelativeLayout rl_main_lv_details;
    private RelativeLayout rl_main_more_apps;
    private String sDefSystemLanguage;
    private ScrollView sv_main_about_enneagram;
    private ScrollView sv_main_lv_detail;
    private ScrollView sv_main_test_note;
    private TextView tv_logo_loading;
    private TextView tv_ma_bj;
    private TextView tv_ma_ck;
    private TextView tv_ma_gy;
    private TextView tv_ma_zg;
    private TextView[] tv_main;
    private TextView tv_main_about_enneagram;
    private TextView tv_main_about_enneagram2;
    private TextView tv_main_about_enneagram3;
    private TextView tv_main_about_enneagram_title;
    private TextView tv_main_famous;
    private TextView[] tv_main_famous_p;
    private int[] tv_main_famous_p_index;
    private TextView tv_main_famous_title;
    private int[] tv_main_index = {R.id.tv_main_01, R.id.tv_main_02, R.id.tv_main_03, R.id.tv_main_04, R.id.tv_main_05, R.id.tv_main_06, R.id.tv_main_07};
    private TextView tv_main_lv_details;
    private TextView tv_main_lv_details_title;
    private TextView tv_support;
    private WebView wv;

    public MainActivity() {
        int[] iArr = {R.id.ib_main_01, R.id.ib_main_02, R.id.ib_main_03, R.id.ib_main_04, R.id.ib_main_05, R.id.ib_main_06, R.id.ib_main_07};
        this.ib_main_index = iArr;
        int[] iArr2 = {R.id.rb_lang_01, R.id.rb_lang_02, R.id.rb_lang_03};
        this.rb_main_index = iArr2;
        int[] iArr3 = {R.id.iv_main_famous_p1, R.id.iv_main_famous_p2, R.id.iv_main_famous_p3, R.id.iv_main_famous_p4};
        this.iv_main_famous_p_index = iArr3;
        this.tv_main_famous_p_index = new int[]{R.id.tv_main_famous_p1, R.id.tv_main_famous_p2, R.id.tv_main_famous_p3, R.id.tv_main_famous_p4};
        int[] iArr4 = {R.id.btn_main_famous_1, R.id.btn_main_famous_2, R.id.btn_main_famous_3, R.id.btn_main_famous_4, R.id.btn_main_famous_5, R.id.btn_main_famous_6, R.id.btn_main_famous_7, R.id.btn_main_famous_8, R.id.btn_main_famous_9};
        this.btn_main_famous_index = iArr4;
        this.iv_main_famous_p = new ImageView[iArr3.length];
        this.tv_main_famous_p = new TextView[iArr4.length];
        this.btn_main_famous = new Button[iArr4.length];
        this.ib_main = new ImageButton[iArr.length];
        this.tv_main = new TextView[iArr.length];
        this.rb_main = new RadioButton[iArr2.length];
        this.WhichScreen = 0;
        this.WhichLangSelected = 0;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        check_display();
        Log.d("Louis check:", "pass check_display");
        initSQLiteDB();
        Log.d("Louis check:", "pass initSQLiteDB");
        InitObject();
        Log.d("Louis check:", "pass InitObject");
        init_AdView();
        FacebookSdk.sdkInitialize(getApplicationContext());
        AppEventsLogger.activateApp(this);
        loadInterstitial();
        this.WhichLangSelected = Integer.parseInt(this.oldplayer.get_user_level());
        init_webview();
        addListenerRadioButton();
    }

    private void addListenerRadioButton() {
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.rg1);
        this.rg1 = radioGroup;
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.MainActivity.1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup2, int i) {
                switch (i) {
                    case R.id.rb_lang_01 /* 2131296673 */:
                        MainActivity.this.WhichLangSelected = 1;
                        MainActivity.this.oldplayer.set_user_level(AppEventsConstants.EVENT_PARAM_VALUE_YES);
                        break;
                    case R.id.rb_lang_02 /* 2131296674 */:
                        MainActivity.this.WhichLangSelected = 2;
                        MainActivity.this.oldplayer.set_user_level("2");
                        break;
                    case R.id.rb_lang_03 /* 2131296675 */:
                        MainActivity.this.WhichLangSelected = 3;
                        MainActivity.this.oldplayer.set_user_level("3");
                        break;
                }
                MainActivity.this.datasource.updatePlayerLevel(1L, MainActivity.this.oldplayer.get_user_level());
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.ib_zg) {
            String str = "";
            int i = 0;
            switch (id) {
                case R.id.btn_main_famous_1 /* 2131296393 */:
                    ShowFamousPerson(1);
                    break;
                case R.id.btn_main_famous_2 /* 2131296394 */:
                    ShowFamousPerson(2);
                    break;
                case R.id.btn_main_famous_3 /* 2131296395 */:
                    ShowFamousPerson(3);
                    break;
                case R.id.btn_main_famous_4 /* 2131296396 */:
                    ShowFamousPerson(4);
                    break;
                case R.id.btn_main_famous_5 /* 2131296397 */:
                    ShowFamousPerson(5);
                    break;
                case R.id.btn_main_famous_6 /* 2131296398 */:
                    ShowFamousPerson(6);
                    break;
                case R.id.btn_main_famous_7 /* 2131296399 */:
                    ShowFamousPerson(7);
                    break;
                case R.id.btn_main_famous_8 /* 2131296400 */:
                    ShowFamousPerson(8);
                    break;
                case R.id.btn_main_famous_9 /* 2131296401 */:
                    ShowFamousPerson(9);
                    break;
                case R.id.btn_main_save /* 2131296402 */:
                    this.WhichScreen = 0;
                    EnableDisableMainBtns(true);
                    EnableDisableMoreAppsBtns(true);
                    this.oldplayer.set_user_level(String.valueOf(this.WhichLangSelected));
                    this.datasource.updatePlayerLevel(1L, this.oldplayer.get_user_level());
                    this.ll_main_settings.setVisibility(4);
                    this.btn_main_save.setClickable(false);
                    for (int i2 = 0; i2 < this.rb_main_index.length; i2++) {
                        this.rb_main[i2].setClickable(false);
                    }
                    while (i < this.tv_main_index.length) {
                        str = str + AllConstants.lang_main_btn_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1][i] + "\n";
                        this.tv_main[i].setText(AllConstants.lang_main_btn_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1][i]);
                        i++;
                    }
                    update_more_apps_title_lang();
                    init_webview();
                    break;
                default:
                    switch (id) {
                        case R.id.ib_bj /* 2131296504 */:
                            GoToGooglePlay(AllConstants.appName_wongtaisin);
                            break;
                        case R.id.ib_chekung /* 2131296505 */:
                            GoToGooglePlay(AllConstants.appName_chekung);
                            break;
                        case R.id.ib_guanyin /* 2131296506 */:
                            GoToGooglePlay(AllConstants.appName_guanyin2014_100);
                            break;
                        case R.id.ib_main_01 /* 2131296507 */:
                            this.WhichScreen = 1;
                            EnableDisableMoreAppsBtns(false);
                            EnableDisableMainBtns(false);
                            this.rl_main_about_enneagram.setVisibility(0);
                            this.ib_main_close_about_enneagram.setClickable(true);
                            this.sv_main_about_enneagram.smoothScrollTo(0, 0);
                            this.tv_main_about_enneagram_title.setText(AllConstants.lang_main_detail_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]);
                            this.tv_main_about_enneagram3.setText(AllConstants.about_enneagram[Integer.parseInt(this.oldplayer.get_user_level()) - 1][4]);
                            this.tv_main_about_enneagram2.setText(AllConstants.about_enneagram[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2]);
                            this.tv_main_about_enneagram.setText(AllConstants.about_enneagram[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]);
                            this.iv_main_about_enneagram_resized.setImageResource(getResources().getIdentifier(AllConstants.about_enneagram[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1], "drawable", getPackageName()));
                            this.iv_main_about_enneagram_resized1.setImageResource(getResources().getIdentifier(AllConstants.about_enneagram[Integer.parseInt(this.oldplayer.get_user_level()) - 1][3], "drawable", getPackageName()));
                            break;
                        case R.id.ib_main_02 /* 2131296508 */:
                            this.WhichScreen = 2;
                            EnableDisableMoreAppsBtns(false);
                            EnableDisableMainBtns(false);
                            this.rl_main_listview.setVisibility(0);
                            this.ib_main_close_listview.setClickable(true);
                            ListNineType[] listNineTypeArr = AllConstants.itemsEN;
                            if (this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                                listNineTypeArr = AllConstants.itemsSC;
                            } else if (this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
                                listNineTypeArr = AllConstants.itemsTC;
                            }
                            this.lv_main.setAdapter((ListAdapter) new ListNineTypeAdapter(this, R.layout.list_nine_type_row, listNineTypeArr, 1));
                            this.lv_main.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mozartit.ninepersonalty.MainActivity.2
                                @Override // android.widget.AdapterView.OnItemClickListener
                                public void onItemClick(AdapterView<?> adapterView, View view2, int i3, long j) {
                                    MainActivity mainActivity = MainActivity.this;
                                    StringBuilder sb = new StringBuilder("2");
                                    int i4 = i3 + 1;
                                    sb.append(String.valueOf(i4));
                                    mainActivity.WhichScreen = Integer.parseInt(sb.toString());
                                    MainActivity.this.EnableDisableMoreAppsBtns(false);
                                    MainActivity.this.EnableDisableMainBtns(false);
                                    MainActivity.this.rl_main_lv_details.setVisibility(0);
                                    MainActivity.this.ib_main_close_lv_details.setClickable(true);
                                    MainActivity.this.iv_main_lv_details_icon.setImageResource(MainActivity.this.getResources().getIdentifier("type0" + String.valueOf(i4), "drawable", MainActivity.this.getPackageName()));
                                    Log.d("louis pos:", String.valueOf(i3));
                                    MainActivity.this.tv_main_lv_details.setText("");
                                    if (MainActivity.this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                                        MainActivity.this.tv_main_lv_details.setText(Html.fromHtml(AllConstants.BriefAboutTypeSC[i3][1]));
                                        MainActivity.this.tv_main_lv_details_title.setText(Html.fromHtml(AllConstants.BriefAboutTypeSC[i3][0]));
                                    } else if (MainActivity.this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
                                        MainActivity.this.tv_main_lv_details.setText(Html.fromHtml(AllConstants.BriefAboutTypeTC[i3][1]));
                                        MainActivity.this.tv_main_lv_details_title.setText(Html.fromHtml(AllConstants.BriefAboutTypeTC[i3][0]));
                                    } else {
                                        MainActivity.this.tv_main_lv_details.setText(Html.fromHtml(AllConstants.BriefAboutTypeEN[i3][1]));
                                        MainActivity.this.tv_main_lv_details_title.setText(Html.fromHtml(AllConstants.BriefAboutTypeEN[i3][0]));
                                    }
                                    MainActivity.this.sv_main_lv_detail.smoothScrollTo(0, 0);
                                }
                            });
                            break;
                        case R.id.ib_main_03 /* 2131296509 */:
                            showInterstitial();
                            this.WhichScreen = 0;
                            EnableDisableMoreAppsBtns(true);
                            EnableDisableMainBtns(true);
                            Intent intent = new Intent(this, (Class<?>) TestActivity.class);
                            intent.putExtra("ShowResultOnly", 0);
                            startActivity(intent);
                            break;
                        case R.id.ib_main_04 /* 2131296510 */:
                            this.WhichScreen = 4;
                            EnableDisableMoreAppsBtns(false);
                            EnableDisableMainBtns(false);
                            this.ll_main_settings.setVisibility(0);
                            this.btn_main_save.setClickable(true);
                            this.btn_main_save.setText(AllConstants.lang_btn_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1]);
                            while (i < this.rb_main_index.length) {
                                this.rb_main[i].setClickable(true);
                                i++;
                            }
                            break;
                        case R.id.ib_main_05 /* 2131296511 */:
                            this.WhichScreen = 5;
                            EnableDisableMoreAppsBtns(false);
                            EnableDisableMainBtns(false);
                            this.rl_main_famous.setVisibility(0);
                            this.ib_main_famous_close.setClickable(true);
                            while (i < this.btn_main_famous_index.length) {
                                this.btn_main_famous[i].setClickable(true);
                                i++;
                            }
                            ShowFamousPerson(1);
                            break;
                        case R.id.ib_main_06 /* 2131296512 */:
                            new AlertDialog.Builder(this).setIcon(android.R.drawable.ic_dialog_info).setTitle(AllConstants.dialog_main_rate[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]).setMessage(AllConstants.dialog_main_rate[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]).setPositiveButton(AllConstants.dialog_main_rate[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.MainActivity.4
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i3) {
                                    try {
                                        MainActivity.this.oldplayer.set_deck_color(AppEventsConstants.EVENT_PARAM_VALUE_YES);
                                        MainActivity.this.datasource.updatePlayerDeckColor(1L, MainActivity.this.oldplayer.get_deck_color());
                                        MainActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.mozartit.ninepersonalty")));
                                    } catch (ActivityNotFoundException unused) {
                                        MainActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=com.mozartit.ninepersonalty")));
                                    }
                                }
                            }).setNegativeButton(AllConstants.dialog_main_rate[Integer.parseInt(this.oldplayer.get_user_level()) - 1][3], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.MainActivity.3
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i3) {
                                    MainActivity.this.oldplayer.set_deck_color(AppEventsConstants.EVENT_PARAM_VALUE_NO);
                                    MainActivity.this.datasource.updatePlayerDeckColor(1L, MainActivity.this.oldplayer.get_deck_color());
                                }
                            }).show();
                            break;
                        case R.id.ib_main_07 /* 2131296513 */:
                            Player playerGetPlayer = this.datasource.GetPlayer(1L);
                            this.oldplayer = playerGetPlayer;
                            if (playerGetPlayer.get_nick_name().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                                Intent intent2 = new Intent(this, (Class<?>) TestActivity.class);
                                intent2.putExtra("ShowResultOnly", 1);
                                startActivity(intent2);
                            } else {
                                new AlertDialog.Builder(this).setIcon(android.R.drawable.ic_dialog_info).setTitle(AllConstants.dialog_not_take_the_test[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]).setMessage(AllConstants.dialog_not_take_the_test[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]).setPositiveButton(AllConstants.dialog_not_take_the_test[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.MainActivity.5
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public void onClick(DialogInterface dialogInterface, int i3) {
                                        try {
                                            Log.d("Louis check", "ArrayIndex No BoundsException");
                                        } catch (ArrayIndexOutOfBoundsException e) {
                                            Log.d("Louis check", "ArrayIndexOutOfBoundsException:" + e.toString());
                                        }
                                    }
                                }).show();
                            }
                            break;
                        default:
                            switch (id) {
                                case R.id.ib_main_close_about_enneagram /* 2131296515 */:
                                    this.WhichScreen = 0;
                                    EnableDisableMoreAppsBtns(true);
                                    EnableDisableMainBtns(true);
                                    this.rl_main_about_enneagram.setVisibility(4);
                                    this.ib_main_close_about_enneagram.setClickable(false);
                                    this.tv_main_about_enneagram.setText("");
                                    break;
                                case R.id.ib_main_close_listview /* 2131296516 */:
                                    this.WhichScreen = 0;
                                    EnableDisableMoreAppsBtns(true);
                                    EnableDisableMainBtns(true);
                                    this.rl_main_listview.setVisibility(4);
                                    this.ib_main_close_listview.setClickable(false);
                                    break;
                                case R.id.ib_main_close_lv_details /* 2131296517 */:
                                    this.WhichScreen = 2;
                                    EnableDisableMoreAppsBtns(false);
                                    EnableDisableMainBtns(true);
                                    this.rl_main_lv_details.setVisibility(4);
                                    this.ib_main_close_lv_details.setClickable(false);
                                    break;
                                case R.id.ib_main_famous_close /* 2131296518 */:
                                    this.WhichScreen = 0;
                                    EnableDisableMoreAppsBtns(true);
                                    EnableDisableMainBtns(true);
                                    this.rl_main_famous.setVisibility(4);
                                    this.ib_main_famous_close.setClickable(false);
                                    for (int i3 = 0; i3 < this.btn_main_famous_index.length; i3++) {
                                        this.btn_main_famous[i3].setClickable(false);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        GoToGooglePlay(AllConstants.appName_zhuge);
    }

    public void GoToGooglePlay(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str)));
        } catch (ActivityNotFoundException unused) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + str)));
        }
    }

    public void ShowFamousPerson(int i) {
        this.tv_main_famous.setText(AllConstants.lang_main_detail_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1][4]);
        if (this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
            this.tv_main_famous_title.setText(AllConstants.itemsSC[i - 1].title);
        } else if (this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
            this.tv_main_famous_title.setText(AllConstants.itemsTC[i - 1].title);
        } else if (this.oldplayer.get_user_level().equalsIgnoreCase("3")) {
            this.tv_main_famous_title.setText(AllConstants.itemsEN[i - 1].title);
        }
        int i2 = (i - 1) * 4;
        int i3 = 0;
        for (int i4 = i2; i4 < i2 + 4; i4++) {
            this.iv_main_famous_p[i3].setImageResource(getResources().getIdentifier(AllConstants.famous_people[i4][3], "drawable", getPackageName()));
            this.tv_main_famous_p[i3].setText(AllConstants.famous_people[i4][Integer.parseInt(this.oldplayer.get_user_level()) - 1]);
            i3++;
        }
    }

    public void InitObject() {
        this.iv_logo_title = (ImageView) findViewById(R.id.iv_logo_title);
        this.tv_logo_loading = (TextView) findViewById(R.id.tv_logo_loading);
        this.cc = this;
        this.rg1 = (RadioGroup) findViewById(R.id.rg1);
        int i = 0;
        while (true) {
            int[] iArr = this.tv_main_index;
            if (i >= iArr.length) {
                break;
            }
            this.tv_main[i] = (TextView) findViewById(iArr[i]);
            this.tv_main[i].setText(AllConstants.lang_main_btn_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1][i]);
            this.ib_main[i] = (ImageButton) findViewById(this.ib_main_index[i]);
            this.ib_main[i].setOnClickListener(this);
            i++;
        }
        this.ib_main[5].setVisibility(4);
        this.tv_main[5].setVisibility(4);
        this.ib_main[5].setClickable(false);
        this.oldplayer.get_user_level().equalsIgnoreCase("3");
        int i2 = 0;
        while (true) {
            int[] iArr2 = this.rb_main_index;
            if (i2 >= iArr2.length) {
                break;
            }
            this.rb_main[i2] = (RadioButton) findViewById(iArr2[i2]);
            this.rb_main[i2].setText(AllConstants.lang_type_name[i2]);
            this.rb_main[i2].setClickable(false);
            i2++;
        }
        this.rb_main[Integer.parseInt(this.oldplayer.get_user_level()) - 1].setChecked(true);
        Button button = (Button) findViewById(R.id.btn_main_save);
        this.btn_main_save = button;
        button.setOnClickListener(this);
        this.btn_main_save.setClickable(false);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_main_settings);
        this.ll_main_settings = linearLayout;
        linearLayout.setVisibility(4);
        ImageButton imageButton = (ImageButton) findViewById(R.id.ib_main_close_about_enneagram);
        this.ib_main_close_about_enneagram = imageButton;
        imageButton.setOnClickListener(this);
        this.ib_main_close_about_enneagram.setClickable(false);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rl_main_about_enneagram);
        this.rl_main_about_enneagram = relativeLayout;
        relativeLayout.setVisibility(4);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R.id.rl_main_lv_details);
        this.rl_main_lv_details = relativeLayout2;
        relativeLayout2.setVisibility(4);
        ImageButton imageButton2 = (ImageButton) findViewById(R.id.ib_main_close_listview);
        this.ib_main_close_listview = imageButton2;
        imageButton2.setOnClickListener(this);
        this.ib_main_close_listview.setClickable(false);
        ImageButton imageButton3 = (ImageButton) findViewById(R.id.ib_main_close_lv_details);
        this.ib_main_close_lv_details = imageButton3;
        imageButton3.setOnClickListener(this);
        this.ib_main_close_lv_details.setClickable(false);
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(R.id.rl_main_listview);
        this.rl_main_listview = relativeLayout3;
        relativeLayout3.setVisibility(4);
        this.tv_main_about_enneagram = (TextView) findViewById(R.id.tv_main_about_enneagram);
        this.tv_main_about_enneagram2 = (TextView) findViewById(R.id.tv_main_about_enneagram2);
        this.tv_main_about_enneagram3 = (TextView) findViewById(R.id.tv_main_about_enneagram3);
        this.iv_main_about_enneagram_resized = (ImageView) findViewById(R.id.iv_main_about_enneagram_resized);
        this.iv_main_about_enneagram_resized1 = (ImageView) findViewById(R.id.iv_main_about_enneagram_resized1);
        this.iv_main_lv_details_icon = (ImageView) findViewById(R.id.iv_main_lv_details_icon);
        this.lv_main = (ListView) findViewById(R.id.lv_main);
        this.tv_main_lv_details = (TextView) findViewById(R.id.tv_main_lv_details);
        this.tv_main_lv_details_title = (TextView) findViewById(R.id.tv_main_lv_details_title);
        this.tv_main_about_enneagram_title = (TextView) findViewById(R.id.tv_main_about_enneagram_title);
        this.sv_main_about_enneagram = (ScrollView) findViewById(R.id.sv_main_about_enneagram);
        this.sv_main_lv_detail = (ScrollView) findViewById(R.id.sv_main_lv_detail);
        this.tv_main_famous_title = (TextView) findViewById(R.id.tv_main_famous_title);
        this.tv_main_famous = (TextView) findViewById(R.id.tv_main_famous);
        int i3 = 0;
        while (true) {
            int[] iArr3 = this.iv_main_famous_p_index;
            if (i3 >= iArr3.length) {
                break;
            }
            this.iv_main_famous_p[i3] = (ImageView) findViewById(iArr3[i3]);
            this.tv_main_famous_p[i3] = (TextView) findViewById(this.tv_main_famous_p_index[i3]);
            i3++;
        }
        RelativeLayout relativeLayout4 = (RelativeLayout) findViewById(R.id.rl_main_famous);
        this.rl_main_famous = relativeLayout4;
        relativeLayout4.setVisibility(4);
        ImageButton imageButton4 = (ImageButton) findViewById(R.id.ib_main_famous_close);
        this.ib_main_famous_close = imageButton4;
        imageButton4.setClickable(false);
        this.ib_main_famous_close.setOnClickListener(this);
        int i4 = 0;
        while (true) {
            int[] iArr4 = this.btn_main_famous_index;
            if (i4 < iArr4.length) {
                this.btn_main_famous[i4] = (Button) findViewById(iArr4[i4]);
                this.btn_main_famous[i4].setClickable(false);
                this.btn_main_famous[i4].setOnClickListener(this);
                Button button2 = this.btn_main_famous[i4];
                i4++;
                button2.setText(String.valueOf(i4));
            } else {
                ImageButton imageButton5 = (ImageButton) findViewById(R.id.ib_zg);
                this.ib_zg = imageButton5;
                imageButton5.setOnClickListener(this);
                ImageButton imageButton6 = (ImageButton) findViewById(R.id.ib_guanyin);
                this.ib_guanyin = imageButton6;
                imageButton6.setOnClickListener(this);
                ImageButton imageButton7 = (ImageButton) findViewById(R.id.ib_chekung);
                this.ib_chekung = imageButton7;
                imageButton7.setOnClickListener(this);
                ImageButton imageButton8 = (ImageButton) findViewById(R.id.ib_bj);
                this.ib_bj = imageButton8;
                imageButton8.setOnClickListener(this);
                EnableDisableMoreAppsBtns(true);
                EnableDisableMainBtns(true);
                this.tv_ma_zg = (TextView) findViewById(R.id.tv_ma_zg);
                this.tv_ma_gy = (TextView) findViewById(R.id.tv_ma_gy);
                this.tv_ma_ck = (TextView) findViewById(R.id.tv_ma_ck);
                this.tv_ma_bj = (TextView) findViewById(R.id.tv_ma_bj);
                this.tv_support = (TextView) findViewById(R.id.tv_support);
                this.rl_main_more_apps = (RelativeLayout) findViewById(R.id.rl_main_more_apps);
                this.ll_main_04 = (LinearLayout) findViewById(R.id.ll_main_04);
                update_more_apps_title_lang();
                return;
            }
        }
    }

    public void EnableDisableMoreAppsBtns(Boolean bool) {
        this.ib_zg.setClickable(bool.booleanValue());
        this.ib_guanyin.setClickable(bool.booleanValue());
        this.ib_chekung.setClickable(bool.booleanValue());
        this.ib_bj.setClickable(bool.booleanValue());
    }

    public void EnableDisableMainBtns(Boolean bool) {
        this.oldplayer.get_user_level().equalsIgnoreCase("3");
        for (int i = 0; i < this.tv_main_index.length; i++) {
            this.ib_main[i].setClickable(bool.booleanValue());
        }
    }

    public void update_more_apps_title_lang() {
        this.tv_ma_zg.setText(AllConstants.more_apps[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]);
        this.tv_ma_gy.setText(AllConstants.more_apps[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]);
        this.tv_ma_ck.setText(AllConstants.more_apps[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2]);
        this.tv_ma_bj.setText(AllConstants.more_apps[Integer.parseInt(this.oldplayer.get_user_level()) - 1][3]);
        this.tv_support.setText(AllConstants.more_apps[Integer.parseInt(this.oldplayer.get_user_level()) - 1][4]);
    }

    public void initSQLiteDB() {
        AppDataSource appDataSource = new AppDataSource(this);
        this.datasource = appDataSource;
        appDataSource.open();
        if (this.datasource.CheckPlayer(1L)) {
            this.oldplayer = this.datasource.GetPlayer(1L);
        } else {
            this.oldplayer = this.datasource.createPlayer(get_phone_android_id(), String.valueOf(0), String.valueOf(AllConstants.default_current_player_level_progress), String.valueOf(AllConstants.default_current_player_coh), AllConstants.default_user_id_server, String.valueOf(0), String.valueOf(5), AppEventsConstants.EVENT_PARAM_VALUE_YES, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_YES, AppEventsConstants.EVENT_PARAM_VALUE_YES, "player", AppEventsConstants.EVENT_PARAM_VALUE_YES, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO);
        }
    }

    public void init_AdView() {
        MobileAds.initialize(this, new OnInitializationCompleteListener() { // from class: com.mozartit.ninepersonalty.MainActivity.6
            @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });
        ((AdView) findViewById(R.id.adView)).loadAd(new AdRequest.Builder().build());
    }

    public String get_phone_android_id() {
        return Settings.Secure.getString(getContentResolver(), "android_id");
    }

    public void check_display() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.ScreenHeight = displayMetrics.heightPixels;
        int i = displayMetrics.widthPixels;
        this.ScreenWidth = i;
        this.ScreenRatio = i / AllConstants.ScreenWidth;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            int i2 = this.WhichScreen;
            if (i2 == 0) {
                new AlertDialog.Builder(this).setIcon(android.R.drawable.ic_dialog_alert).setTitle(AllConstants.dialog_main_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]).setMessage(AllConstants.dialog_main_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]).setPositiveButton(AllConstants.dialog_main_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.MainActivity.7
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        MainActivity.this.finish();
                    }
                }).setNegativeButton(AllConstants.dialog_main_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][3], (DialogInterface.OnClickListener) null).show();
            } else if (i2 == 1) {
                this.WhichScreen = 0;
                EnableDisableMoreAppsBtns(true);
                EnableDisableMainBtns(true);
                this.rl_main_about_enneagram.setVisibility(4);
                this.ib_main_close_about_enneagram.setClickable(false);
                this.tv_main_about_enneagram.setText("");
            } else if (i2 == 2) {
                this.WhichScreen = 0;
                EnableDisableMoreAppsBtns(true);
                EnableDisableMainBtns(true);
                this.rl_main_listview.setVisibility(4);
            } else if (i2 == 4) {
                this.WhichScreen = 0;
                EnableDisableMoreAppsBtns(true);
                EnableDisableMainBtns(true);
                this.ll_main_settings.setVisibility(4);
                this.btn_main_save.setClickable(false);
                for (int i3 = 0; i3 < this.rb_main_index.length; i3++) {
                    this.rb_main[i3].setClickable(false);
                }
            } else if (i2 == 5) {
                this.WhichScreen = 0;
                EnableDisableMoreAppsBtns(true);
                EnableDisableMainBtns(true);
                this.rl_main_famous.setVisibility(4);
                this.ib_main_famous_close.setClickable(false);
                for (int i4 = 0; i4 < this.btn_main_famous_index.length; i4++) {
                    this.btn_main_famous[i4].setClickable(false);
                }
            } else {
                switch (i2) {
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                        this.WhichScreen = 2;
                        EnableDisableMoreAppsBtns(false);
                        EnableDisableMainBtns(false);
                        this.rl_main_lv_details.setVisibility(4);
                    default:
                        return true;
                }
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void DetectLocale() {
        String str;
        this.sDefSystemLanguage = String.valueOf(Locale.getDefault().getLanguage());
        this.current = Resources.getSystem().getConfiguration().locale;
        Log.d("Louis check:", this.sDefSystemLanguage);
        if (this.sDefSystemLanguage.equalsIgnoreCase("zh")) {
            str = String.valueOf(this.current).equalsIgnoreCase("zh_cn") ? AppEventsConstants.EVENT_PARAM_VALUE_YES : "2";
        } else {
            str = "3";
        }
        this.oldplayer.set_user_level(str);
        this.datasource.updatePlayerLevel(1L, this.oldplayer.get_user_level());
        this.iv_logo_title.setImageResource(this.cc.getResources().getIdentifier(AllConstants.lang_drawable_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1], "drawable", this.cc.getPackageName()));
    }

    private void showInterstitial() {
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null) {
            interstitialAd.show(this);
        } else {
            loadInterstitial();
            Log.d("TAG", "The interstitial ad wasn't ready yet.");
        }
    }

    private void loadInterstitial() {
        InterstitialAd.load(this, getResources().getString(R.string.admob_app_interstitial_id), new AdRequest.Builder().build(), new InterstitialAdLoadCallback() { // from class: com.mozartit.ninepersonalty.MainActivity.8
            @Override // com.google.android.gms.ads.AdLoadCallback
            public void onAdLoaded(InterstitialAd interstitialAd) {
                MainActivity.this.mInterstitialAd = interstitialAd;
                Log.i("Louis", "onAdLoaded");
            }

            @Override // com.google.android.gms.ads.AdLoadCallback
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                Log.i("Louis:", loadAdError.getMessage());
                MainActivity.this.mInterstitialAd = null;
            }
        });
    }

    private Boolean isNetworkAvailable() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        return Boolean.valueOf(activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting());
    }

    public void init_webview() {
        if (isNetworkAvailable().booleanValue()) {
            CookieSyncManager.createInstance(this);
            CookieManager.getInstance().removeAllCookie();
            WebView webView = (WebView) findViewById(R.id.wv);
            this.wv = webView;
            webView.setVisibility(8);
            this.wv.clearHistory();
            this.wv.clearCache(true);
            WebSettings settings = this.wv.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            this.wv.setWebChromeClient(new WebChromeClient());
            this.wv.loadUrl(AllConstants.detected_lang == 2 ? "https://www.mobilab2.com/apps/html/promote_enneagram_e.html" : "https://www.mobilab2.com/apps/html/promote_enneagram_c.html");
            this.wv.setWebViewClient(new WebViewClient() { // from class: com.mozartit.ninepersonalty.MainActivity.9
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView2, String str) {
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    MainActivity.this.startActivity(intent);
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                    sslErrorHandler.cancel();
                }
            });
        }
    }
}
