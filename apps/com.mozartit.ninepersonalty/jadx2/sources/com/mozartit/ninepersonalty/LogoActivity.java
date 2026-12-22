package com.mozartit.ninepersonalty;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.facebook.appevents.AppEventsConstants;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class LogoActivity extends Activity implements View.OnClickListener {
    Button btn_logo_choose_lang;
    Button btn_logo_save;
    private Context cc;
    private Locale current;
    private AppDataSource datasource;
    private ImageView iv_logo_title;
    LinearLayout ll_logo_settings;
    RadioGroup logo_rg1;
    private Player oldplayer;
    RadioButton rb_logo_lang_01;
    RadioButton rb_logo_lang_02;
    RadioButton rb_logo_lang_03;
    private String sDefSystemLanguage;
    private TextView tv_logo_loading;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_logo);
        InitObject();
        initSQLiteDB();
        setLanguage();
        init_language_item();
        addListenerRadioButton();
    }

    public void init_language_item() {
        Button button = (Button) findViewById(R.id.btn_logo_choose_lang);
        this.btn_logo_choose_lang = button;
        button.setVisibility(0);
        this.btn_logo_choose_lang.setOnClickListener(this);
        Button button2 = (Button) findViewById(R.id.btn_logo_save);
        this.btn_logo_save = button2;
        button2.setOnClickListener(this);
        this.btn_logo_save.setClickable(false);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_logo_settings);
        this.ll_logo_settings = linearLayout;
        linearLayout.setVisibility(4);
        this.logo_rg1 = (RadioGroup) findViewById(R.id.logo_rg1);
        this.rb_logo_lang_03 = (RadioButton) findViewById(R.id.rb_logo_lang_03);
        this.rb_logo_lang_02 = (RadioButton) findViewById(R.id.rb_logo_lang_02);
        this.rb_logo_lang_01 = (RadioButton) findViewById(R.id.rb_logo_lang_01);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_logo_choose_lang /* 2131296391 */:
                this.btn_logo_choose_lang.setVisibility(4);
                this.btn_logo_choose_lang.setClickable(false);
                this.ll_logo_settings.setVisibility(0);
                this.btn_logo_save.setClickable(true);
                break;
            case R.id.btn_logo_save /* 2131296392 */:
                this.ll_logo_settings.setVisibility(4);
                this.btn_logo_save.setClickable(false);
                ShowLoading(5000);
                break;
        }
    }

    private void addListenerRadioButton() {
        this.logo_rg1.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mozartit.ninepersonalty.LogoActivity.1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_logo_lang_01 /* 2131296676 */:
                        AllConstants.detected_lang = 0;
                        LogoActivity.this.oldplayer.set_user_level(AppEventsConstants.EVENT_PARAM_VALUE_YES);
                        break;
                    case R.id.rb_logo_lang_02 /* 2131296677 */:
                        AllConstants.detected_lang = 1;
                        LogoActivity.this.oldplayer.set_user_level("2");
                        break;
                    case R.id.rb_logo_lang_03 /* 2131296678 */:
                        AllConstants.detected_lang = 2;
                        LogoActivity.this.oldplayer.set_user_level("3");
                        break;
                }
                LogoActivity.this.iv_logo_title.setImageResource(LogoActivity.this.cc.getResources().getIdentifier(AllConstants.lang_drawable_name[Integer.parseInt(LogoActivity.this.oldplayer.get_user_level()) - 1], "drawable", LogoActivity.this.cc.getPackageName()));
                LogoActivity.this.datasource.updatePlayerLevel(1L, LogoActivity.this.oldplayer.get_user_level());
            }
        });
    }

    public void ShowLoading(int i) {
        new Handler().postDelayed(new Runnable() { // from class: com.mozartit.ninepersonalty.LogoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                LogoActivity.this.StartMainActivity();
            }
        }, i);
    }

    public void StartMainActivity() {
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
        this.datasource.close();
        finish();
    }

    public void InitObject() {
        this.cc = getApplicationContext();
        this.iv_logo_title = (ImageView) findViewById(R.id.iv_logo_title);
        this.tv_logo_loading = (TextView) findViewById(R.id.tv_logo_loading);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_logo_settings);
        this.ll_logo_settings = linearLayout;
        linearLayout.setVisibility(0);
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

    public void setLanguage() {
        DetectLocale();
        this.tv_logo_loading.setText(AllConstants.lang_loading_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1]);
        this.iv_logo_title.setImageResource(this.cc.getResources().getIdentifier(AllConstants.lang_drawable_name[Integer.parseInt(this.oldplayer.get_user_level()) - 1], "drawable", this.cc.getPackageName()));
    }

    public void initWindow() {
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
    }

    private class MyLoadTask extends AsyncTask<Object, Void, String> {
        ProgressDialog pDialog;

        private MyLoadTask() {
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            ProgressDialog progressDialog = new ProgressDialog(LogoActivity.this);
            this.pDialog = progressDialog;
            progressDialog.setMessage("Loading. Please wait...");
            this.pDialog.setIndeterminate(false);
            this.pDialog.setCancelable(false);
            this.pDialog.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public String doInBackground(Object... objArr) {
            try {
                Thread.sleep(5000L);
                return null;
            } catch (InterruptedException e) {
                e.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(String str) {
            if (this.pDialog.isShowing()) {
                this.pDialog.dismiss();
                LogoActivity.this.StartMainActivity();
            }
        }
    }

    public String get_phone_android_id() {
        return Settings.Secure.getString(getContentResolver(), "android_id");
    }
}
