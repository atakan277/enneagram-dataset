package com.mozartit.ninepersonalty;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.Settings;
import android.text.Html;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.work.WorkRequest;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.facebook.CallbackManager;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.widget.ShareDialog;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class TestActivity extends Activity implements View.OnClickListener {
    private static String[] PERMISSIONS_STORAGE = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    private static final String TAG_DAILY_DAY_DIFF = "daily_day_diff";
    private static final String TAG_HACKPAYMENT = "PaymentHacked";
    private static final String TAG_LEVEL_UNLOCKED = "level_unlocked";
    private static final String TAG_MESSAGE = "message";
    private static final String TAG_REMARK01 = "remark01";
    private static final String TAG_REMARK02 = "remark02";
    private static final String TAG_REMARK09 = "remark09";
    private static final String TAG_SUCCESS = "success";
    private static final String TAG_USER_COH = "user_coh";
    private static final String TAG_USER_ID_SERVER = "user_id_server";
    private static final String TAG_USER_LAST_LOGIN = "user_last_login";
    private static final String TAG_USER_LEVEL = "user_level";
    private static final String TAG_WEEKLY_DAY_DIFF = "weekly_day_diff";
    private static String url_all_products = "http://www.mobilab2.com/apps/enneagram/get_all_ranking.php";
    private int Detail_type;
    private int ScreenHeight;
    private double ScreenRatio;
    private int ScreenWidth;
    private int ShowResultOnly;
    private int WhichLangSelected;
    private Button btn_main_test_analyze;
    private Button btn_main_test_begin;
    private Button btn_main_test_dob;
    private Button btn_main_test_list_next;
    private Button btn_main_test_list_prev;
    private Button btn_main_test_list_submit;
    private Button btn_main_test_show_bar;
    private Button btn_main_test_thank_rate;
    private Button btn_main_test_thank_share;
    private CallbackManager callbackManager;
    private Context cc;
    private AppDataSource datasource;
    private ProgressDialog dialog;
    private ImageButton ib_main_test_detail1;
    private ImageButton ib_main_test_detail2;
    private ImageButton ib_main_test_detail3;
    private ImageButton ib_main_test_detail4;
    private ImageButton ib_main_test_detail_revert;
    private ImageButton ib_main_test_detail_share;
    private ImageButton ib_main_test_list_close;
    private ImageButton ib_main_test_note_close;
    private ImageButton ib_main_test_result_share;
    private File imagePath;
    private ImageView iv_main_test_list_bg;
    private ImageView iv_main_test_list_icon;
    private ImageView iv_main_test_note_bg;
    private ImageView iv_main_test_save;
    private int last_ib_main_test_detail_id;
    ListView lv;
    private ListView lv_main_test_result;
    private InterstitialAd mInterstitialAd;
    private Player oldplayer;
    private ProgressDialog pDialog;
    private ProgressBar pb_main_test_list;
    ArrayList<HashMap<String, String>> productsList;
    private RadioButton rb_main_test_f;
    private RadioButton rb_main_test_m;
    private RadioGroup rg_main_test_dob;
    private RelativeLayout rl_loading;
    private RelativeLayout rl_main_test;
    private RelativeLayout rl_main_test_detail_explain;
    private RelativeLayout rl_main_test_dob_gender;
    private RelativeLayout rl_main_test_list;
    private RelativeLayout rl_main_test_note;
    private RelativeLayout rl_main_test_result;
    private RelativeLayout rl_main_test_save;
    private RelativeLayout rl_main_test_save_loading;
    private Spinner sp_main_test_dob;
    private ScrollView sv_main_test_detail_explain;
    private ScrollView sv_main_test_list;
    private ScrollView sv_main_test_note;
    private TextView tv_main_test_analyze_loading;
    private TextView tv_main_test_detail_explain;
    private TextView tv_main_test_detail_explain_title;
    private TextView tv_main_test_dob;
    private TextView tv_main_test_gender;
    private TextView tv_main_test_list_progress;
    private TextView tv_main_test_list_title;
    private TextView tv_main_test_note;
    private TextView tv_main_test_save;
    private int IsShow_interstitial_ad = 1;
    private int WhichScreen = 0;
    private int[] tv_test_q_id = {R.id.tv_test_q_01, R.id.tv_test_q_02, R.id.tv_test_q_03, R.id.tv_test_q_04, R.id.tv_test_q_05, R.id.tv_test_q_06, R.id.tv_test_q_07, R.id.tv_test_q_08, R.id.tv_test_q_09, R.id.tv_test_q_10};
    private TextView[] tv_test_q = new TextView[10];
    private int[] tv_test_id = {R.id.tv_test_01, R.id.tv_test_02, R.id.tv_test_03, R.id.tv_test_04, R.id.tv_test_05, R.id.tv_test_06, R.id.tv_test_07, R.id.tv_test_08, R.id.tv_test_09, R.id.tv_test_10};
    private TextView[] tv_test = new TextView[10];
    private int[] rb_test_yes_id = {R.id.rb_test_01_yes, R.id.rb_test_02_yes, R.id.rb_test_03_yes, R.id.rb_test_04_yes, R.id.rb_test_05_yes, R.id.rb_test_06_yes, R.id.rb_test_07_yes, R.id.rb_test_08_yes, R.id.rb_test_09_yes, R.id.rb_test_10_yes};
    private RadioButton[] rb_test_yes = new RadioButton[10];
    private int[] rb_test_no_id = {R.id.rb_test_01_no, R.id.rb_test_02_no, R.id.rb_test_03_no, R.id.rb_test_04_no, R.id.rb_test_05_no, R.id.rb_test_06_no, R.id.rb_test_07_no, R.id.rb_test_08_no, R.id.rb_test_09_no, R.id.rb_test_10_no};
    private RadioButton[] rb_test_no = new RadioButton[10];
    private int[] rg_test_id = {R.id.rg_test_01, R.id.rg_test_02, R.id.rg_test_03, R.id.rg_test_04, R.id.rg_test_05, R.id.rg_test_06, R.id.rg_test_07, R.id.rg_test_08, R.id.rg_test_09, R.id.rg_test_10};
    private RadioGroup[] rg_test = new RadioGroup[10];
    private int PageNo = 0;
    private String[] Q180_answers = new String[180];
    private String[] Page_Q_completed = new String[18];
    private int[] player_type = {0, 0, 0, 0, 0, 0, 0, 0, 0};
    private int[] sorted_type = {0, 0, 0, 0, 0, 0, 0, 0, 0};
    private int[] type_order = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    private int[] player_dob_gender = new int[2];
    JSONParser jParser = new JSONParser();
    String SortOrder = "user_coh";
    ArrayList<ItemDetails> results = new ArrayList<>();
    String daily_bonus_message = "";
    String daily_bonus_message_value = "";
    String coh_bonus_message = "";
    String coh_bonus_message_value = "";
    String level_bonus_message = "";
    String level_bonus_message_value = "";
    String round_bonus_message = "";
    String round_bonus_message_value = "";
    String chip_bet_bonus_message = "";
    String chip_bet_bonus_message_value = "";
    String chip_win_bonus_message = "";
    String chip_win_bonus_message_value = "";
    String next_bonus_msg = "";
    String AddUpdatePlayerErrorMsg = "";
    String LoadAllRankingMsg = "";
    int All_bonus = 0;
    int DailyBonusDayDiff = 0;
    int AddUpdatePlayerSuccess = 0;
    int LoadAllRankingSuccess = 0;
    String LoadAllRankingSuccessS = "";
    String All_message = "";
    String All_message_value = "";
    int WhatTask = 0;
    String PaymentHacked = "";
    String remark09 = "";
    String new_player_server_id = "";
    String new_player_last_login = "";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_test);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.ShowResultOnly = extras.getInt("ShowResultOnly");
        }
        check_display();
        initSQLiteDB();
        InitObject();
        init_AdView();
        FacebookSdk.sdkInitialize(getApplicationContext());
        AppEventsLogger.activateApp(this);
        loadInterstitial();
        CheckIfShowResultOnly();
        this.WhichLangSelected = Integer.parseInt(this.oldplayer.get_user_level());
    }

    public void CheckIfShowResultOnly() {
        if (this.ShowResultOnly == 1) {
            String[] strArrSplit = this.oldplayer.get_deck_color().split(",");
            String str = "";
            for (int i = 0; i < strArrSplit.length; i++) {
                str = str + "separated[" + String.valueOf(i) + "]=" + strArrSplit[i] + "\n";
                if (i >= 2) {
                    this.player_type[i - 2] = Integer.parseInt(strArrSplit[i]);
                }
            }
            this.rl_main_test_note.setVisibility(4);
            this.btn_main_test_begin.setClickable(false);
            this.ib_main_test_note_close.setClickable(false);
            this.rl_main_test_save_loading.setVisibility(0);
            ShowTypeBarLoading(5000);
            this.WhichScreen = 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0110  */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        switch (id) {
            case R.id.btn_main_test_analyze /* 2131296403 */:
                ShowInterstitialAgain();
                this.rl_loading.setVisibility(0);
                loadInterstitial();
                new Handler().postDelayed(new Runnable() { // from class: com.mozartit.ninepersonalty.TestActivity.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TestActivity.this.rl_loading.setVisibility(4);
                        TestActivity.this.showInterstitial();
                        TestActivity.this.ShowAnalysisLoading(5000);
                    }
                }, WorkRequest.MIN_BACKOFF_MILLIS);
                break;
            case R.id.btn_main_test_begin /* 2131296404 */:
                this.rl_main_test_note.setVisibility(4);
                this.btn_main_test_begin.setClickable(false);
                this.ib_main_test_note_close.setClickable(false);
                this.rl_main_test_dob_gender.setVisibility(0);
                this.btn_main_test_dob.setClickable(true);
                this.WhichScreen = 1;
                break;
            case R.id.btn_main_test_dob /* 2131296405 */:
                this.rl_main_test_dob_gender.setVisibility(4);
                this.btn_main_test_dob.setClickable(false);
                this.rl_main_test_list.setVisibility(0);
                this.btn_main_test_list_submit.setClickable(true);
                this.btn_main_test_list_submit.setText(AllConstants.submit_btn_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1]);
                this.ib_main_test_list_close.setClickable(true);
                this.btn_main_test_list_next.setVisibility(0);
                this.btn_main_test_list_next.setClickable(true);
                LoadQuestions(false, true);
                break;
            case R.id.btn_main_test_list_next /* 2131296406 */:
                Log.d("Louis@btn_next", "PageNo=" + String.valueOf(this.PageNo));
                if (CheckQNotAnswer()) {
                    int i = this.PageNo;
                    if (i < 17) {
                        this.PageNo = i + 1;
                        Log.d("Louis@btn_next", "PageNo:" + String.valueOf(this.PageNo) + " Page_Q_completed[PageNo]: " + this.Page_Q_completed[this.PageNo] + " Is '1'?" + String.valueOf(this.Page_Q_completed[this.PageNo].equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)));
                        if (this.Page_Q_completed[this.PageNo].equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                            LoadQuestions(true, false);
                        } else if (this.Page_Q_completed[this.PageNo].equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
                            LoadQuestions(false, true);
                        }
                        this.btn_main_test_list_prev.setVisibility(0);
                        this.btn_main_test_list_prev.setClickable(true);
                    }
                    if (this.PageNo >= 17) {
                        this.btn_main_test_list_submit.setVisibility(0);
                        this.btn_main_test_list_submit.setClickable(true);
                        this.btn_main_test_list_prev.setVisibility(0);
                        this.btn_main_test_list_prev.setClickable(true);
                        this.btn_main_test_list_next.setVisibility(4);
                        this.btn_main_test_list_next.setClickable(false);
                    }
                }
                this.sv_main_test_list.smoothScrollTo(0, 0);
                break;
            case R.id.btn_main_test_list_prev /* 2131296407 */:
                int i2 = this.PageNo;
                if (i2 >= 1) {
                    this.PageNo = i2 - 1;
                    LoadQuestions(true, false);
                    this.btn_main_test_list_next.setVisibility(0);
                    this.btn_main_test_list_next.setClickable(true);
                }
                if (this.PageNo < 1) {
                    this.btn_main_test_list_prev.setVisibility(4);
                    this.btn_main_test_list_prev.setClickable(false);
                    this.btn_main_test_list_next.setVisibility(0);
                    this.btn_main_test_list_next.setClickable(true);
                }
                this.sv_main_test_list.smoothScrollTo(0, 0);
                break;
            case R.id.btn_main_test_list_submit /* 2131296408 */:
                ShowInterstitialAgain();
                if (CheckQNotAnswer()) {
                    this.rl_main_test_list.setVisibility(4);
                    this.btn_main_test_list_submit.setClickable(false);
                    this.ib_main_test_list_close.setClickable(false);
                    this.tv_main_test_list_title.setText(Html.fromHtml(AllConstants.dialog_test_not_answer[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]));
                    this.iv_main_test_list_icon.setImageResource(getResources().getIdentifier("s1_zoom_icon", "drawable", getPackageName()));
                    this.rl_main_test_save.setVisibility(0);
                    this.btn_main_test_analyze.setClickable(true);
                    SaveResultToServer();
                }
                break;
            case R.id.btn_main_test_show_bar /* 2131296409 */:
                ShowInterstitialAgain();
                this.WhichScreen = 3;
                String str = this.oldplayer.get_user_level();
                str.hashCode();
                switch (str) {
                    case "1":
                        this.rl_main_test_save_loading.setVisibility(0);
                        ShowTypeBarLoading(5000);
                        break;
                    case "2":
                    case "3":
                        this.rl_main_test_save_loading.setVisibility(0);
                        ShowTypeBarLoading(5000);
                        break;
                }
                break;
            case R.id.btn_main_test_thank_rate /* 2131296410 */:
                this.btn_main_test_thank_rate.setClickable(false);
                this.btn_main_test_thank_rate.setVisibility(4);
                this.rl_main_test_save_loading.setVisibility(0);
                show_ad_alert();
                break;
            case R.id.btn_main_test_thank_share /* 2131296411 */:
                this.btn_main_test_thank_share.setClickable(false);
                this.btn_main_test_thank_share.setVisibility(4);
                this.rl_main_test_save_loading.setVisibility(0);
                ShowTypeBarLoading(5000);
                break;
            default:
                switch (id) {
                    case R.id.ib_main_test_detail1 /* 2131296519 */:
                        UpdateTestResultDetails(R.id.ib_main_test_detail1, this.ib_main_test_detail1);
                        break;
                    case R.id.ib_main_test_detail2 /* 2131296520 */:
                        UpdateTestResultDetails(R.id.ib_main_test_detail2, this.ib_main_test_detail2);
                        break;
                    case R.id.ib_main_test_detail3 /* 2131296521 */:
                        UpdateTestResultDetails(R.id.ib_main_test_detail3, this.ib_main_test_detail3);
                        break;
                    case R.id.ib_main_test_detail4 /* 2131296522 */:
                        UpdateTestResultDetails(R.id.ib_main_test_detail4, this.ib_main_test_detail4);
                        break;
                    case R.id.ib_main_test_detail_revert /* 2131296523 */:
                        this.WhichScreen = 3;
                        this.rl_main_test_detail_explain.setVisibility(4);
                        this.ib_main_test_detail1.setClickable(false);
                        this.ib_main_test_detail2.setClickable(false);
                        this.ib_main_test_detail3.setClickable(false);
                        this.ib_main_test_detail4.setClickable(false);
                        this.ib_main_test_detail_revert.setClickable(false);
                        this.ib_main_test_detail_share.setClickable(false);
                        break;
                    case R.id.ib_main_test_detail_share /* 2131296524 */:
                        String str2 = AllConstants.dialog_test_not_answer[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0];
                        String string = this.tv_main_test_detail_explain.getText().toString();
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/html");
                        intent.putExtra("android.intent.extra.TEXT", Html.fromHtml("<p>" + str2 + "<br><br>" + string + "</p>"));
                        startActivity(Intent.createChooser(intent, "Share using"));
                        break;
                    case R.id.ib_main_test_list_close /* 2131296525 */:
                        ShowAlertExitTest();
                        break;
                    case R.id.ib_main_test_note_close /* 2131296526 */:
                        finish();
                        break;
                    case R.id.ib_main_test_result_share /* 2131296527 */:
                        ShowInterstitialAgain();
                        verifyStoragePermissions(this);
                        saveBitmap(takeScreenshot());
                        break;
                }
                break;
        }
    }

    public void UpdateTestResultDetails(int i, ImageButton imageButton) {
        ((ImageButton) findViewById(this.last_ib_main_test_detail_id)).setPadding(0, 0, 0, 0);
        this.last_ib_main_test_detail_id = i;
        imageButton.setPadding(5, 5, 5, 5);
        switch (i) {
            case R.id.ib_main_test_detail1 /* 2131296519 */:
                if (this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail1_sc[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail1_sc[this.Detail_type][1]));
                } else if (this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail1_tc[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail1_tc[this.Detail_type][1]));
                } else if (this.oldplayer.get_user_level().equalsIgnoreCase("3")) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail1_en[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail1_en[this.Detail_type][1]));
                }
                break;
            case R.id.ib_main_test_detail2 /* 2131296520 */:
                if (this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail2_sc[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail2_sc[this.Detail_type][1]));
                } else if (this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail2_tc[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail2_tc[this.Detail_type][1]));
                } else if (this.oldplayer.get_user_level().equalsIgnoreCase("3")) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail2_en[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail2_en[this.Detail_type][1]));
                }
                break;
            case R.id.ib_main_test_detail3 /* 2131296521 */:
                if (this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail4_sc[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail4_sc[this.Detail_type][1]));
                } else if (this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail4_tc[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail4_tc[this.Detail_type][1]));
                } else if (this.oldplayer.get_user_level().equalsIgnoreCase("3")) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail4_en[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail4_en[this.Detail_type][1]));
                }
                break;
            case R.id.ib_main_test_detail4 /* 2131296522 */:
                if (this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail5_sc[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail5_sc[this.Detail_type][1]));
                } else if (this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail5_tc[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail5_tc[this.Detail_type][1]));
                } else if (this.oldplayer.get_user_level().equalsIgnoreCase("3")) {
                    this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail5_en[this.Detail_type][0]));
                    this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail5_en[this.Detail_type][1]));
                }
                break;
        }
        this.sv_main_test_detail_explain.smoothScrollTo(0, 0);
    }

    public void ShowAnalysisLoading(int i) {
        new Handler().postDelayed(new Runnable() { // from class: com.mozartit.ninepersonalty.TestActivity.2
            @Override // java.lang.Runnable
            public void run() {
                TestActivity.this.ShowTestTextResults();
                TestActivity.this.btn_main_test_show_bar.setClickable(true);
                TestActivity.this.btn_main_test_show_bar.setVisibility(0);
                TestActivity.this.rl_main_test_save_loading.setVisibility(4);
            }
        }, i);
    }

    public void ShowTypeBarLoading(int i) {
        new Handler().postDelayed(new Runnable() { // from class: com.mozartit.ninepersonalty.TestActivity.3
            @Override // java.lang.Runnable
            public void run() {
                TestActivity.this.ShowTestBarResults();
                TestActivity.this.rl_main_test_save_loading.setVisibility(4);
            }
        }, i);
    }

    public void ShowTestTextResults() {
        int i = 0;
        while (true) {
            int[] iArr = this.player_type;
            if (i >= iArr.length) {
                break;
            }
            this.sorted_type[i] = iArr[i];
            i++;
        }
        boolean z = true;
        while (z) {
            z = false;
            int i2 = 0;
            while (true) {
                int[] iArr2 = this.sorted_type;
                if (i2 < iArr2.length - 1) {
                    int i3 = iArr2[i2];
                    int i4 = i2 + 1;
                    int i5 = iArr2[i4];
                    if (i3 < i5) {
                        iArr2[i2] = i5;
                        iArr2[i4] = i3;
                        int[] iArr3 = this.type_order;
                        int i6 = iArr3[i2];
                        iArr3[i2] = iArr3[i4];
                        iArr3[i4] = i6;
                        z = true;
                    }
                    i2 = i4;
                }
            }
        }
        String str = "[" + String.valueOf(this.type_order[0]);
        String str2 = "[" + String.valueOf(this.player_type[0]);
        int i7 = 1;
        while (i7 < this.sorted_type.length) {
            String str3 = str + "," + this.type_order[i7];
            str2 = str2 + "," + this.player_type[i7];
            i7++;
            str = str3;
        }
        Log.d("Louis type_order: ", str + "]");
        Log.d("Louis player_type: ", str2 + "]");
        this.iv_main_test_save.setImageResource(getResources().getIdentifier("type0" + String.valueOf(this.type_order[0] - 1), "drawable", getPackageName()));
        ListNineType[] listNineTypeArr = AllConstants.itemsEN;
        if (this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
            listNineTypeArr = AllConstants.itemsSC;
        } else if (this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
            listNineTypeArr = AllConstants.itemsTC;
        }
        this.tv_main_test_list_title.setText(AllConstants.lang_test_result[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]);
        this.tv_main_test_save.setText(AllConstants.lang_test_result[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1] + " [" + listNineTypeArr[this.type_order[0] - 1].title + "]. " + AllConstants.lang_test_result[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2] + "[" + listNineTypeArr[this.type_order[1] - 1].title + "]" + AllConstants.lang_test_result[Integer.parseInt(this.oldplayer.get_user_level()) - 1][3] + " [" + listNineTypeArr[this.type_order[2] - 1].title + "]. ");
        this.tv_main_test_save.setTextColor(getResources().getColor(R.color.yellow));
        this.WhichScreen = 3;
    }

    public void ShowTestBarResults() {
        this.WhichScreen = 3;
        this.rl_main_test_save.setVisibility(4);
        this.rl_main_test_result.setVisibility(0);
        this.ib_main_test_result_share.setClickable(false);
        this.ib_main_test_result_share.setVisibility(8);
        this.tv_main_test_list_title.setText(AllConstants.lang_detail_bar_result[Integer.parseInt(this.oldplayer.get_user_level()) - 1]);
        this.tv_main_test_list_title.setTextColor(getResources().getColor(R.color.ListViewTextColor));
        this.iv_main_test_list_icon.setImageResource(getResources().getIdentifier("s1_tea_time_icon", "drawable", getPackageName()));
        ListNineType[] listNineTypeArr = AllConstants.itemsEN;
        if (this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
            listNineTypeArr = AllConstants.itemsSC;
        } else if (this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
            listNineTypeArr = AllConstants.itemsTC;
        }
        ListNineBarAdapter listNineBarAdapter = new ListNineBarAdapter(this, R.layout.list_nine_bar_row, new ListNineBars[]{new ListNineBars(listNineTypeArr[0].title, AppEventsConstants.EVENT_PARAM_VALUE_YES, Integer.parseInt(String.valueOf((this.player_type[0] * 100) / 20)), "type01"), new ListNineBars(listNineTypeArr[1].title, "2", Integer.parseInt(String.valueOf((this.player_type[1] * 100) / 20)), "type02"), new ListNineBars(listNineTypeArr[2].title, "3", Integer.parseInt(String.valueOf((this.player_type[2] * 100) / 20)), "type03"), new ListNineBars(listNineTypeArr[3].title, "4", Integer.parseInt(String.valueOf((this.player_type[3] * 100) / 20)), "type04"), new ListNineBars(listNineTypeArr[4].title, "5", Integer.parseInt(String.valueOf((this.player_type[4] * 100) / 20)), "type05"), new ListNineBars(listNineTypeArr[5].title, "6", Integer.parseInt(String.valueOf((this.player_type[5] * 100) / 20)), "type06"), new ListNineBars(listNineTypeArr[6].title, "7", Integer.parseInt(String.valueOf((this.player_type[6] * 100) / 20)), "type07"), new ListNineBars(listNineTypeArr[7].title, "8", Integer.parseInt(String.valueOf((this.player_type[7] * 100) / 20)), "type08"), new ListNineBars(listNineTypeArr[8].title, "9", Integer.parseInt(String.valueOf((this.player_type[8] * 100) / 20)), "type09")}, Integer.parseInt(this.oldplayer.get_user_level()) - 1);
        this.lv_main_test_result.setAdapter((ListAdapter) null);
        this.lv_main_test_result.setAdapter((ListAdapter) listNineBarAdapter);
        this.lv_main_test_result.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mozartit.ninepersonalty.TestActivity.4
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                TestActivity.this.last_ib_main_test_detail_id = R.id.ib_main_test_detail1;
                TestActivity.this.ib_main_test_detail1.setPadding(5, 5, 5, 5);
                TestActivity.this.ib_main_test_detail2.setPadding(0, 0, 0, 0);
                TestActivity.this.ib_main_test_detail3.setPadding(0, 0, 0, 0);
                TestActivity.this.ib_main_test_detail4.setPadding(0, 0, 0, 0);
                TestActivity.this.WhichScreen = 2;
                TestActivity.this.Detail_type = i;
                TestActivity.this.ShowDetailPane();
                TestActivity.this.ShowInterstitialAgain();
            }
        });
    }

    public void ShowInterstitialAgain() {
        if (isNetworkAvailable().booleanValue()) {
            showInterstitial();
            loadInterstitial();
        }
    }

    public void ShowDetailPane() {
        this.rl_main_test_detail_explain.setVisibility(0);
        this.ib_main_test_detail1.setClickable(true);
        this.ib_main_test_detail2.setClickable(true);
        this.ib_main_test_detail3.setClickable(true);
        this.ib_main_test_detail4.setClickable(true);
        this.ib_main_test_detail_revert.setClickable(true);
        this.ib_main_test_detail_share.setClickable(true);
        if (this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
            this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail1_sc[this.Detail_type][0]));
            this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail1_sc[this.Detail_type][1]));
        } else if (this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
            this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail1_tc[this.Detail_type][0]));
            this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail1_tc[this.Detail_type][1]));
        } else if (this.oldplayer.get_user_level().equalsIgnoreCase("3")) {
            this.tv_main_test_detail_explain_title.setText(Html.fromHtml(AllConstants.Detail1_en[this.Detail_type][0]));
            this.tv_main_test_detail_explain.setText(Html.fromHtml(AllConstants.Detail1_en[this.Detail_type][1]));
        }
    }

    public void check_display() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.ScreenHeight = displayMetrics.heightPixels;
        int i = displayMetrics.widthPixels;
        this.ScreenWidth = i;
        this.ScreenRatio = i / AllConstants.ScreenWidth;
    }

    public void initSQLiteDB() {
        AppDataSource appDataSource = new AppDataSource(this);
        this.datasource = appDataSource;
        appDataSource.open();
        if (this.datasource.CheckPlayer(1L)) {
            this.oldplayer = this.datasource.GetPlayer(1L);
        } else {
            this.oldplayer = this.datasource.createPlayer(get_phone_android_id(), String.valueOf(0), String.valueOf(AllConstants.default_current_player_level_progress), String.valueOf(AllConstants.default_current_player_coh), AllConstants.default_user_id_server, String.valueOf(0), String.valueOf(5), AppEventsConstants.EVENT_PARAM_VALUE_YES, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_YES, "player", AppEventsConstants.EVENT_PARAM_VALUE_YES, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO, AppEventsConstants.EVENT_PARAM_VALUE_NO);
        }
    }

    public void init_AdView() {
        MobileAds.initialize(this, new OnInitializationCompleteListener() { // from class: com.mozartit.ninepersonalty.TestActivity.5
            @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });
        ((AdView) findViewById(R.id.adView)).loadAd(new AdRequest.Builder().build());
    }

    public String get_phone_android_id() {
        return Settings.Secure.getString(getContentResolver(), "android_id");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            int i2 = this.WhichScreen;
            if (i2 == 0) {
                finish();
            } else if (i2 == 1) {
                ShowAlertExitTest();
            } else if (i2 == 2) {
                this.rl_main_test_detail_explain.setVisibility(4);
                this.ib_main_test_detail1.setClickable(false);
                this.ib_main_test_detail2.setClickable(false);
                this.ib_main_test_detail3.setClickable(false);
                this.ib_main_test_detail4.setClickable(false);
                this.ib_main_test_detail_revert.setClickable(false);
                this.ib_main_test_detail_share.setClickable(false);
                this.WhichScreen = 3;
            } else if (i2 == 3) {
                ShowAlertExitTestResult();
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void ShowFacebookAlert() {
        new AlertDialog.Builder(this).setIcon(android.R.drawable.ic_dialog_info).setTitle(AllConstants.dialog_test_bar_result[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]).setMessage(AllConstants.dialog_test_bar_result[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]).setPositiveButton(AllConstants.dialog_test_bar_result[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.TestActivity.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                try {
                    TestActivity.this.oldplayer.set_face_icon("2");
                    TestActivity.this.datasource.updatePlayerFace(1L, TestActivity.this.oldplayer.get_face_icon());
                    new Handler().postDelayed(new Runnable() { // from class: com.mozartit.ninepersonalty.TestActivity.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TestActivity.this.tv_main_test_save.setText(AllConstants.lang_btn_thank_share[Integer.parseInt(TestActivity.this.oldplayer.get_user_level()) - 1]);
                            TestActivity.this.btn_main_test_thank_share.setText(AllConstants.lang_continue[Integer.parseInt(TestActivity.this.oldplayer.get_user_level()) - 1]);
                        }
                    }, 3000L);
                    TestActivity.this.share_android_app();
                } catch (Exception e) {
                    Toast.makeText(TestActivity.this.getApplicationContext(), "Error: " + e.toString(), 0).show();
                }
            }
        }).setNegativeButton(AllConstants.dialog_test_analyze[Integer.parseInt(this.oldplayer.get_user_level()) - 1][3], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.TestActivity.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                TestActivity.this.oldplayer.set_face_icon(AppEventsConstants.EVENT_PARAM_VALUE_YES);
                TestActivity.this.datasource.updatePlayerFace(1L, TestActivity.this.oldplayer.get_face_icon());
                TestActivity.this.rl_main_test_save_loading.setVisibility(0);
                TestActivity.this.ShowTypeBarLoading(5000);
            }
        }).show();
    }

    public void ShowAlertRate() {
        new AlertDialog.Builder(this).setIcon(android.R.drawable.ic_dialog_info).setTitle(AllConstants.dialog_test_analyze[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]).setMessage(AllConstants.dialog_test_analyze[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]).setPositiveButton(AllConstants.dialog_test_analyze[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.TestActivity.9
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                try {
                    TestActivity.this.oldplayer.set_user_rate(AppEventsConstants.EVENT_PARAM_VALUE_YES);
                    TestActivity.this.datasource.updatePlayerRateStatus(1L, TestActivity.this.oldplayer.get_user_rate());
                    new Handler().postDelayed(new Runnable() { // from class: com.mozartit.ninepersonalty.TestActivity.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TestActivity.this.btn_main_test_analyze.setClickable(false);
                            TestActivity.this.btn_main_test_analyze.setVisibility(4);
                            TestActivity.this.btn_main_test_thank_rate.setClickable(true);
                            TestActivity.this.btn_main_test_thank_rate.setVisibility(0);
                            TestActivity.this.ShowThankForRating();
                        }
                    }, 3000L);
                    TestActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.mozartit.ninepersonalty")));
                } catch (ActivityNotFoundException unused) {
                    TestActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=com.mozartit.ninepersonalty")));
                }
            }
        }).setNegativeButton(AllConstants.dialog_test_analyze[Integer.parseInt(this.oldplayer.get_user_level()) - 1][3], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.TestActivity.8
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                TestActivity.this.oldplayer.set_user_rate(AppEventsConstants.EVENT_PARAM_VALUE_NO);
                TestActivity.this.datasource.updatePlayerRateStatus(1L, TestActivity.this.oldplayer.get_user_rate());
                TestActivity.this.btn_main_test_analyze.setClickable(false);
                TestActivity.this.btn_main_test_analyze.setVisibility(4);
                TestActivity.this.rl_main_test_save_loading.setVisibility(0);
                TestActivity.this.show_ad_alert();
            }
        }).show();
    }

    public void ShowThankForRating() {
        this.btn_main_test_thank_rate.setClickable(true);
        this.btn_main_test_thank_rate.setVisibility(0);
        this.btn_main_test_thank_rate.setText(AllConstants.thank_for_rating[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]);
        this.tv_main_test_save.setText(AllConstants.thank_for_rating[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]);
    }

    public void ShowAlertExitTest() {
        new AlertDialog.Builder(this).setIcon(android.R.drawable.ic_dialog_alert).setTitle(AllConstants.dialog_test_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]).setMessage(AllConstants.dialog_test_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]).setPositiveButton(AllConstants.dialog_test_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.TestActivity.10
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                TestActivity.this.finish();
            }
        }).setNegativeButton(AllConstants.dialog_test_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][3], (DialogInterface.OnClickListener) null).show();
    }

    public void ShowAlertExitTestResult() {
        new AlertDialog.Builder(this).setIcon(android.R.drawable.ic_dialog_alert).setTitle(AllConstants.dialog_test_result_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]).setMessage(AllConstants.dialog_test_result_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]).setPositiveButton(AllConstants.dialog_test_result_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.TestActivity.11
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                TestActivity.this.finish();
            }
        }).setNegativeButton(AllConstants.dialog_test_result_exit[Integer.parseInt(this.oldplayer.get_user_level()) - 1][3], (DialogInterface.OnClickListener) null).show();
    }

    public boolean CheckQNotAnswer() {
        Boolean bool = true;
        String str = "";
        for (int i = this.PageNo * 10; i < (this.PageNo * 10) + 10; i++) {
            Log.d("Louis", "CheckQNotAnswer: i=" + String.valueOf(i) + " Q180_answers[i]=" + this.Q180_answers[i]);
            if (Integer.parseInt(this.Q180_answers[i]) == 99) {
                if (!str.equalsIgnoreCase("")) {
                    str = str + ", ";
                }
                str = str + "Q" + String.valueOf(i + 1);
                bool = false;
            }
        }
        if (!bool.booleanValue()) {
            ShowAlertQNotAnswer(str);
        } else {
            this.Page_Q_completed[this.PageNo] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
        }
        Log.d("Louis@CheckQNotAnswer", "PageNo:" + String.valueOf(this.PageNo) + " Page_Q_completed[PageNo]: " + this.Page_Q_completed[this.PageNo]);
        return bool.booleanValue();
    }

    public void ShowAlertQNotAnswer(String str) {
        new AlertDialog.Builder(this).setIcon(android.R.drawable.ic_dialog_alert).setTitle(AllConstants.dialog_test_not_answer[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]).setMessage(AllConstants.dialog_test_not_answer[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1] + "\n" + str).setPositiveButton(AllConstants.dialog_test_not_answer[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2], new DialogInterface.OnClickListener() { // from class: com.mozartit.ninepersonalty.TestActivity.12
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }).show();
    }

    public void LoadQuestions(Boolean bool, Boolean bool2) {
        ListQuestions[] listQuestionsArr = AllConstants.Question_List_EN;
        String strValueOf = String.valueOf((this.PageNo * 10) + 1);
        String strValueOf2 = String.valueOf((this.PageNo * 10) + 10);
        String str = "Question\n" + strValueOf + " to " + strValueOf2;
        if (this.oldplayer.get_user_level().equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
            listQuestionsArr = AllConstants.Question_List_SC;
            str = "第" + strValueOf + " 至 " + strValueOf2 + " 题";
        } else if (this.oldplayer.get_user_level().equalsIgnoreCase("2")) {
            listQuestionsArr = AllConstants.Question_List_TC;
            str = "第" + strValueOf + " 至 " + strValueOf2 + " 題";
        }
        this.tv_main_test_list_title.setText(str);
        for (int i = 0; i < this.tv_test.length; i++) {
            if (bool2.booleanValue()) {
                this.rg_test[i].clearCheck();
                this.Q180_answers[(this.PageNo * 10) + i] = "99";
            }
            if (bool.booleanValue()) {
                Log.d("Louis@load_answer", "i=" + String.valueOf(i) + " PageNo*10+i=" + String.valueOf((this.PageNo * 10) + i) + " Q180_answers[PageNo*10+i]=" + this.Q180_answers[(this.PageNo * 10) + i]);
                if (this.Q180_answers[(this.PageNo * 10) + i].equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                    this.rb_test_yes[i].setChecked(true);
                } else {
                    this.rb_test_no[i].setChecked(true);
                }
            }
            this.tv_test_q[i].setText(String.valueOf((this.PageNo * 10) + i + 1) + ". ");
            this.tv_test[i].setText(listQuestionsArr[(this.PageNo * 10) + i].title);
        }
        this.sv_main_test_list.smoothScrollTo(0, 0);
        Double dValueOf = Double.valueOf(Double.parseDouble(String.valueOf(((double) ((this.PageNo * 100) / 18)) + 0.5d)));
        this.pb_main_test_list.setProgress(dValueOf.intValue());
        this.tv_main_test_list_progress.setText(AllConstants.lang_progress[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0] + ": " + String.valueOf(dValueOf.intValue()) + "%\n" + AllConstants.lang_progress[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]);
    }

    private void addRadioGroupListener() {
        this.rg_main_test_dob.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.13
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_main_test_f /* 2131296679 */:
                        TestActivity.this.player_dob_gender[1] = 0;
                        break;
                    case R.id.rb_main_test_m /* 2131296680 */:
                        TestActivity.this.player_dob_gender[1] = 1;
                        break;
                }
            }
        });
        this.rg_test[0].setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.14
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_test_01_no /* 2131296682 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 0] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        break;
                    case R.id.rb_test_01_yes /* 2131296683 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 0] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                        break;
                }
            }
        });
        this.rg_test[1].setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.15
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_test_02_no /* 2131296684 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 1] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        break;
                    case R.id.rb_test_02_yes /* 2131296685 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 1] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                        break;
                }
            }
        });
        this.rg_test[2].setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.16
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_test_03_no /* 2131296686 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 2] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        break;
                    case R.id.rb_test_03_yes /* 2131296687 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 2] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                        break;
                }
            }
        });
        this.rg_test[3].setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.17
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_test_04_no /* 2131296688 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 3] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        break;
                    case R.id.rb_test_04_yes /* 2131296689 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 3] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                        break;
                }
            }
        });
        this.rg_test[4].setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.18
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_test_05_no /* 2131296690 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 4] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        break;
                    case R.id.rb_test_05_yes /* 2131296691 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 4] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                        break;
                }
            }
        });
        this.rg_test[5].setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.19
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_test_06_no /* 2131296692 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 5] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        break;
                    case R.id.rb_test_06_yes /* 2131296693 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 5] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                        break;
                }
            }
        });
        this.rg_test[6].setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.20
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_test_07_no /* 2131296694 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 6] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        break;
                    case R.id.rb_test_07_yes /* 2131296695 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 6] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                        break;
                }
            }
        });
        this.rg_test[7].setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.21
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_test_08_no /* 2131296696 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 7] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        break;
                    case R.id.rb_test_08_yes /* 2131296697 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 7] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                        break;
                }
            }
        });
        this.rg_test[8].setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.22
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_test_09_no /* 2131296698 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 8] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        break;
                    case R.id.rb_test_09_yes /* 2131296699 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 8] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                        break;
                }
            }
        });
        this.rg_test[9].setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.TestActivity.23
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_test_10_no /* 2131296700 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 9] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        break;
                    case R.id.rb_test_10_yes /* 2131296701 */:
                        TestActivity.this.Q180_answers[(TestActivity.this.PageNo * 10) + 9] = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                        break;
                }
            }
        });
    }

    public void InitObject() {
        this.cc = this;
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rl_loading);
        this.rl_loading = relativeLayout;
        relativeLayout.setVisibility(4);
        ProgressDialog progressDialog = new ProgressDialog(this.cc, R.style.MyTheme);
        this.dialog = progressDialog;
        progressDialog.setCancelable(false);
        this.dialog.setProgressStyle(android.R.style.Widget.ProgressBar.Small);
        ScrollView scrollView = (ScrollView) findViewById(R.id.sv_main_test_note);
        this.sv_main_test_note = scrollView;
        scrollView.smoothScrollTo(0, 0);
        ScrollView scrollView2 = (ScrollView) findViewById(R.id.sv_main_test_list);
        this.sv_main_test_list = scrollView2;
        scrollView2.smoothScrollTo(0, 0);
        TextView textView = (TextView) findViewById(R.id.tv_main_test_list_title);
        this.tv_main_test_list_title = textView;
        textView.setText(AllConstants.lang_main_btn_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2]);
        TextView textView2 = (TextView) findViewById(R.id.tv_main_test_note);
        this.tv_main_test_note = textView2;
        textView2.setText(Html.fromHtml(AllConstants.test_reminder[Integer.parseInt(this.oldplayer.get_user_level()) - 1]));
        Button button = (Button) findViewById(R.id.btn_main_test_begin);
        this.btn_main_test_begin = button;
        button.setOnClickListener(this);
        this.btn_main_test_begin.setClickable(true);
        this.btn_main_test_begin.setText(AllConstants.begin_btn_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1]);
        Button button2 = (Button) findViewById(R.id.btn_main_test_list_submit);
        this.btn_main_test_list_submit = button2;
        button2.setOnClickListener(this);
        this.btn_main_test_list_submit.setClickable(false);
        this.btn_main_test_list_submit.setVisibility(4);
        Button button3 = (Button) findViewById(R.id.btn_main_test_list_next);
        this.btn_main_test_list_next = button3;
        button3.setOnClickListener(this);
        this.btn_main_test_list_next.setClickable(false);
        this.btn_main_test_list_next.setVisibility(4);
        this.btn_main_test_list_next.setText(AllConstants.prev_next_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]);
        Button button4 = (Button) findViewById(R.id.btn_main_test_list_prev);
        this.btn_main_test_list_prev = button4;
        button4.setOnClickListener(this);
        this.btn_main_test_list_prev.setClickable(false);
        this.btn_main_test_list_prev.setVisibility(4);
        this.btn_main_test_list_prev.setText(AllConstants.prev_next_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]);
        ImageButton imageButton = (ImageButton) findViewById(R.id.ib_main_test_list_close);
        this.ib_main_test_list_close = imageButton;
        imageButton.setOnClickListener(this);
        this.ib_main_test_list_close.setClickable(false);
        ImageButton imageButton2 = (ImageButton) findViewById(R.id.ib_main_test_note_close);
        this.ib_main_test_note_close = imageButton2;
        imageButton2.setOnClickListener(this);
        this.ib_main_test_note_close.setClickable(true);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R.id.rl_main_test_note);
        this.rl_main_test_note = relativeLayout2;
        relativeLayout2.setVisibility(0);
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(R.id.rl_main_test_list);
        this.rl_main_test_list = relativeLayout3;
        relativeLayout3.setVisibility(4);
        RelativeLayout relativeLayout4 = (RelativeLayout) findViewById(R.id.rl_main_test);
        this.rl_main_test = relativeLayout4;
        relativeLayout4.setVisibility(0);
        this.iv_main_test_note_bg = (ImageView) findViewById(R.id.iv_main_test_note_bg);
        this.iv_main_test_list_bg = (ImageView) findViewById(R.id.iv_main_test_list_bg);
        for (int i = 0; i < this.tv_test.length; i++) {
            this.tv_test_q[i] = (TextView) findViewById(this.tv_test_q_id[i]);
            this.tv_test[i] = (TextView) findViewById(this.tv_test_id[i]);
            this.rb_test_yes[i] = (RadioButton) findViewById(this.rb_test_yes_id[i]);
            this.rb_test_yes[i].setText(AllConstants.lang_radio_button[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]);
            this.rb_test_no[i] = (RadioButton) findViewById(this.rb_test_no_id[i]);
            this.rb_test_no[i].setText(AllConstants.lang_radio_button[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]);
            this.rg_test[i] = (RadioGroup) findViewById(this.rg_test_id[i]);
        }
        this.pb_main_test_list = (ProgressBar) findViewById(R.id.pb_main_test_list);
        TextView textView3 = (TextView) findViewById(R.id.tv_main_test_list_progress);
        this.tv_main_test_list_progress = textView3;
        textView3.setText(AllConstants.lang_progress[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]);
        int i2 = 0;
        while (true) {
            String[] strArr = this.Q180_answers;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = "99";
            i2++;
        }
        int i3 = 0;
        while (true) {
            String[] strArr2 = this.Page_Q_completed;
            if (i3 >= strArr2.length) {
                break;
            }
            strArr2[i3] = AppEventsConstants.EVENT_PARAM_VALUE_NO;
            i3++;
        }
        RelativeLayout relativeLayout5 = (RelativeLayout) findViewById(R.id.rl_main_test_save);
        this.rl_main_test_save = relativeLayout5;
        relativeLayout5.setVisibility(4);
        TextView textView4 = (TextView) findViewById(R.id.tv_main_test_save);
        this.tv_main_test_save = textView4;
        textView4.setText(Html.fromHtml(AllConstants.lang_save[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]));
        Button button5 = (Button) findViewById(R.id.btn_main_test_analyze);
        this.btn_main_test_analyze = button5;
        button5.setOnClickListener(this);
        this.btn_main_test_analyze.setClickable(false);
        Button button6 = (Button) findViewById(R.id.btn_main_test_thank_rate);
        this.btn_main_test_thank_rate = button6;
        button6.setOnClickListener(this);
        this.btn_main_test_thank_rate.setClickable(false);
        this.btn_main_test_thank_rate.setVisibility(4);
        Button button7 = (Button) findViewById(R.id.btn_main_test_thank_share);
        this.btn_main_test_thank_share = button7;
        button7.setOnClickListener(this);
        this.btn_main_test_thank_share.setClickable(false);
        this.btn_main_test_thank_share.setVisibility(4);
        this.btn_main_test_analyze.setText(Html.fromHtml(AllConstants.lang_save[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]));
        this.iv_main_test_list_icon = (ImageView) findViewById(R.id.iv_main_test_list_icon);
        RelativeLayout relativeLayout6 = (RelativeLayout) findViewById(R.id.rl_main_test_dob_gender);
        this.rl_main_test_dob_gender = relativeLayout6;
        relativeLayout6.setVisibility(4);
        Button button8 = (Button) findViewById(R.id.btn_main_test_dob);
        this.btn_main_test_dob = button8;
        button8.setOnClickListener(this);
        this.btn_main_test_dob.setClickable(false);
        this.btn_main_test_dob.setText(AllConstants.lang_continue[Integer.parseInt(this.oldplayer.get_user_level()) - 1]);
        this.tv_main_test_dob = (TextView) findViewById(R.id.tv_main_test_dob);
        this.tv_main_test_gender = (TextView) findViewById(R.id.tv_main_test_gender);
        this.sp_main_test_dob = (Spinner) findViewById(R.id.sp_main_test_dob);
        ArrayList arrayList = new ArrayList();
        for (int i4 = Calendar.getInstance().get(1) - 5; i4 > 1930; i4--) {
            arrayList.add(String.valueOf(i4));
        }
        addListenerOnSpinnerItemSelection();
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.sp_main_test_dob.setAdapter((SpinnerAdapter) arrayAdapter);
        this.sp_main_test_dob.setOnItemSelectedListener(new CustomOnItemSelectedListener());
        this.rg_main_test_dob = (RadioGroup) findViewById(R.id.rg_main_test_dob);
        RadioButton radioButton = (RadioButton) findViewById(R.id.rb_main_test_m);
        this.rb_main_test_m = radioButton;
        radioButton.setText(AllConstants.lang_gender[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]);
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.rb_main_test_f);
        this.rb_main_test_f = radioButton2;
        radioButton2.setText(AllConstants.lang_gender[Integer.parseInt(this.oldplayer.get_user_level()) - 1][1]);
        addRadioGroupListener();
        RelativeLayout relativeLayout7 = (RelativeLayout) findViewById(R.id.rl_main_test_result);
        this.rl_main_test_result = relativeLayout7;
        relativeLayout7.setVisibility(4);
        this.lv_main_test_result = (ListView) findViewById(R.id.lv_main_test_result);
        this.iv_main_test_save = (ImageView) findViewById(R.id.iv_main_test_save);
        Button button9 = (Button) findViewById(R.id.btn_main_test_show_bar);
        this.btn_main_test_show_bar = button9;
        button9.setOnClickListener(this);
        this.btn_main_test_show_bar.setVisibility(4);
        this.btn_main_test_show_bar.setClickable(false);
        this.btn_main_test_show_bar.setText(AllConstants.thank_for_rating[Integer.parseInt(this.oldplayer.get_user_level()) - 1][2]);
        this.btn_main_test_show_bar.setTextColor(getResources().getColor(R.color.darkblue));
        RelativeLayout relativeLayout8 = (RelativeLayout) findViewById(R.id.rl_main_test_save_loading);
        this.rl_main_test_save_loading = relativeLayout8;
        relativeLayout8.setVisibility(4);
        TextView textView5 = (TextView) findViewById(R.id.tv_main_test_analyze_loading);
        this.tv_main_test_analyze_loading = textView5;
        textView5.setText(AllConstants.lang_loading_analysis[Integer.parseInt(this.oldplayer.get_user_level()) - 1]);
        ImageButton imageButton3 = (ImageButton) findViewById(R.id.ib_main_test_result_share);
        this.ib_main_test_result_share = imageButton3;
        imageButton3.setOnClickListener(this);
        this.ib_main_test_result_share.setClickable(false);
        RelativeLayout relativeLayout9 = (RelativeLayout) findViewById(R.id.rl_main_test_detail_explain);
        this.rl_main_test_detail_explain = relativeLayout9;
        relativeLayout9.setVisibility(4);
        ImageButton imageButton4 = (ImageButton) findViewById(R.id.ib_main_test_detail_revert);
        this.ib_main_test_detail_revert = imageButton4;
        imageButton4.setClickable(false);
        this.ib_main_test_detail_revert.setOnClickListener(this);
        ImageButton imageButton5 = (ImageButton) findViewById(R.id.ib_main_test_detail1);
        this.ib_main_test_detail1 = imageButton5;
        imageButton5.setClickable(false);
        this.ib_main_test_detail1.setOnClickListener(this);
        ImageButton imageButton6 = (ImageButton) findViewById(R.id.ib_main_test_detail2);
        this.ib_main_test_detail2 = imageButton6;
        imageButton6.setClickable(false);
        this.ib_main_test_detail2.setOnClickListener(this);
        ImageButton imageButton7 = (ImageButton) findViewById(R.id.ib_main_test_detail3);
        this.ib_main_test_detail3 = imageButton7;
        imageButton7.setClickable(false);
        this.ib_main_test_detail3.setOnClickListener(this);
        ImageButton imageButton8 = (ImageButton) findViewById(R.id.ib_main_test_detail4);
        this.ib_main_test_detail4 = imageButton8;
        imageButton8.setClickable(false);
        this.ib_main_test_detail4.setOnClickListener(this);
        ImageButton imageButton9 = (ImageButton) findViewById(R.id.ib_main_test_detail_share);
        this.ib_main_test_detail_share = imageButton9;
        imageButton9.setClickable(false);
        this.ib_main_test_detail_share.setOnClickListener(this);
        this.sv_main_test_detail_explain = (ScrollView) findViewById(R.id.sv_main_test_detail_explain);
        this.tv_main_test_detail_explain = (TextView) findViewById(R.id.tv_main_test_detail_explain);
        this.tv_main_test_detail_explain_title = (TextView) findViewById(R.id.tv_main_test_detail_explain_title);
    }

    public void addListenerOnSpinnerItemSelection() {
        this.sp_main_test_dob.setOnItemSelectedListener(new CustomOnItemSelectedListener());
    }

    public class CustomOnItemSelectedListener implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        public CustomOnItemSelectedListener() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            TestActivity.this.player_dob_gender[0] = Integer.parseInt(adapterView.getItemAtPosition(i).toString());
        }
    }

    public Boolean isNetworkAvailable() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        return Boolean.valueOf(activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting());
    }

    public void alert(String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(str);
        builder.setNeutralButton("OK", (DialogInterface.OnClickListener) null);
        builder.create().show();
    }

    public void SaveResultToServer() {
        String str = "";
        for (int i = 0; i < this.Q180_answers.length; i++) {
            str = str + this.Q180_answers[i];
        }
        this.oldplayer.set_sound_state(str);
        this.datasource.updatePlayerSound(1L, this.oldplayer.get_sound_state());
        String str2 = "";
        for (int i2 = 0; i2 < 9; i2++) {
            for (int i3 = 0; i3 < 20; i3++) {
                if (this.Q180_answers[AllConstants.Question_Type[i2][i3] - 1].equalsIgnoreCase(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                    int[] iArr = this.player_type;
                    iArr[i2] = iArr[i2] + 1;
                }
            }
            if (!str2.equalsIgnoreCase("")) {
                str2 = str2 + ",";
            }
            str2 = str2 + String.valueOf(this.player_type[i2]);
        }
        String str3 = String.valueOf(this.player_dob_gender[0]) + "," + String.valueOf(this.player_dob_gender[1]) + "," + str2;
        Log.d("Louis SaveResult:", str3);
        this.oldplayer.set_deck_color(str3);
        this.oldplayer.set_nick_name(AppEventsConstants.EVENT_PARAM_VALUE_YES);
        this.datasource.updatePlayerDeckColor(1L, this.oldplayer.get_deck_color());
        this.datasource.updatePlayerNickName(1L, this.oldplayer.get_nick_name());
        if (isNetworkAvailable().booleanValue()) {
            if (this.oldplayer.get_user_id_server().equalsIgnoreCase(AllConstants.default_user_id_server)) {
                this.WhatTask = 1;
            } else {
                this.WhatTask = 2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void share_android_app() {
        FacebookSdk.sdkInitialize(getApplicationContext());
        this.callbackManager = CallbackManager.Factory.create();
        if (ShareDialog.canShow((Class<? extends ShareContent>) ShareLinkContent.class)) {
            new ShareDialog(this).show(new ShareLinkContent.Builder().setContentTitle(AllConstants.dialog_test_not_answer[Integer.parseInt(this.oldplayer.get_user_level()) - 1][0]).setContentDescription("").setContentUrl(Uri.parse("https://play.google.com/store/apps/details?id=com.mozartit.ninepersonalty")).setImageUrl(Uri.parse("http://www.mobilab2.com/apps/enneagram/fb_enneagram_banner_tc.png")).build());
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.callbackManager.onActivityResult(i, i2, intent);
    }

    public Bitmap takeScreenshot() {
        Log.d("Louis: ", "at takeScreenshot");
        View viewFindViewById = findViewById(R.id.lv_main_test_result);
        viewFindViewById.setDrawingCacheEnabled(false);
        viewFindViewById.setDrawingCacheEnabled(true);
        Log.d("Louis: ", "end takeScreenshot");
        return viewFindViewById.getDrawingCache();
    }

    public void saveBitmap(Bitmap bitmap) {
        Log.d("Louis: ", "at saveBitmap");
        this.imagePath = new File(new ContextWrapper(getApplicationContext()).getDir("imageDir", 0), "screenshot.jpg");
        File file = new File(Environment.getExternalStorageDirectory() + "/enneagram" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".jpg");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            Log.d("Louis: ", "at saveBitmap try");
            Toast.makeText(this, AllConstants.lang_save_path[Integer.parseInt(this.oldplayer.get_user_level()) - 1] + "\n" + file.toString(), 0).show();
        } catch (FileNotFoundException e) {
            Toast.makeText(this, AllConstants.lang_save_error[Integer.parseInt(this.oldplayer.get_user_level()) - 1], 1).show();
            Log.d("Louis: ", "at saveBitmap File Exception");
            Log.e("GREC", e.getMessage(), e);
        } catch (IOException e2) {
            Log.d("Louis: ", "at saveBitmap IO Exception");
            Log.e("GREC", e2.getMessage(), e2);
        }
    }

    private Bitmap loadImageFromStorage() {
        try {
            return BitmapFactory.decodeStream(new FileInputStream(this.imagePath));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void verifyStoragePermissions(Activity activity) {
        int iCheckSelfPermission = ActivityCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE");
        int iCheckSelfPermission2 = ActivityCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE");
        if (iCheckSelfPermission == 0 && iCheckSelfPermission2 == 0) {
            return;
        }
        ActivityCompat.requestPermissions(activity, PERMISSIONS_STORAGE, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInterstitial() {
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null) {
            interstitialAd.show(this);
        } else {
            loadInterstitial();
            Log.d("TAG", "The interstitial ad wasn't ready yet.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadInterstitial() {
        InterstitialAd.load(this, getResources().getString(R.string.admob_app_interstitial_id), new AdRequest.Builder().build(), new InterstitialAdLoadCallback() { // from class: com.mozartit.ninepersonalty.TestActivity.24
            @Override // com.google.android.gms.ads.AdLoadCallback
            public void onAdLoaded(InterstitialAd interstitialAd) {
                TestActivity.this.mInterstitialAd = interstitialAd;
                Log.i("Louis", "onAdLoaded");
            }

            @Override // com.google.android.gms.ads.AdLoadCallback
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                Log.i("Louis:", loadAdError.getMessage());
                TestActivity.this.mInterstitialAd = null;
            }
        });
    }

    private int calc_mod(int i, int i2) {
        int i3 = i % i2;
        return i3 < 0 ? i3 + i2 : i3;
    }

    public void show_ad_alert() {
        this.WhichLangSelected = Integer.parseInt(this.oldplayer.get_user_level()) - 1;
        new MaterialDialog.Builder(this).title(AllConstants.dialog_box_show_ad[this.WhichLangSelected][0]).content(AllConstants.dialog_box_show_ad[this.WhichLangSelected][1]).positiveText(AllConstants.dialog_box_show_ad[this.WhichLangSelected][2]).iconRes(R.drawable.icon_114x114).titleColorRes(R.color.red).contentColor(-12303292).dividerColorRes(R.color.purple).backgroundColorRes(R.color.white).positiveColorRes(R.color.darkgreen).neutralColorRes(R.color.darkred).negativeColorRes(R.color.darkred).widgetColorRes(R.color.red).buttonRippleColorRes(R.color.red).onPositive(new MaterialDialog.SingleButtonCallback() { // from class: com.mozartit.ninepersonalty.TestActivity.25
            @Override // com.afollestad.materialdialogs.MaterialDialog.SingleButtonCallback
            public void onClick(MaterialDialog materialDialog, DialogAction dialogAction) {
                TestActivity.this.rl_loading.setVisibility(0);
                TestActivity.this.loadInterstitial();
                new Handler().postDelayed(new Runnable() { // from class: com.mozartit.ninepersonalty.TestActivity.25.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TestActivity.this.rl_loading.setVisibility(4);
                        TestActivity.this.showInterstitial();
                        TestActivity.this.ShowAnalysisLoading(5000);
                    }
                }, WorkRequest.MIN_BACKOFF_MILLIS);
            }
        }).show();
    }
}
