package com.techcare24.enneagram.utils;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.techcare24.enneagram.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class HelperMethods {
    private static final String DATE_FORMAT = "dd/MM/yyyy  hh:mm a";
    public static boolean isAdmin = false;

    public enum ItemType {
        MBTI_TYPES,
        NORMAL
    }

    public static int getResourceId(Context context, String pVariableName, String pResourcename, String pPackageName) {
        try {
            return context.getResources().getIdentifier(pVariableName, pResourcename, pPackageName);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static void shareApp(Context context) {
        Intent intent = new Intent("android.intent.action.SEND");
        String str = "https://play.google.com/store/apps/details?id=" + context.getPackageName();
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.SUBJECT", context.getResources().getString(R.string.app_name));
        intent.putExtra("android.intent.extra.TEXT", str);
        context.startActivity(Intent.createChooser(intent, context.getResources().getString(R.string.share)));
    }

    public static void sendEmail(Context context) {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", "techcare24.chat@gmail.com", null));
        intent.setFlags(268435456);
        intent.putExtra("android.intent.extra.SUBJECT", context.getResources().getString(R.string.app_name));
        context.startActivity(Intent.createChooser(intent, context.getResources().getString(R.string.contact_with_us)));
    }

    public static void rateUs(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + context.getPackageName()));
        intent.addFlags(1208483840);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + context.getPackageName())));
        }
    }

    public static String convertDateToStringWithFormat(Date date, String format) {
        return new SimpleDateFormat(format, Locale.ENGLISH).format(date);
    }

    public static String convertDateToStringWithDefaultFormat(Date date) {
        return convertDateToStringWithFormat(date, "MM/dd/yyyy hh:mm a");
    }

    public static String fixingDateFormat(String date) {
        try {
            return new SimpleDateFormat(DATE_FORMAT, Locale.ENGLISH).format(new SimpleDateFormat(DATE_FORMAT).parse(date));
        } catch (ParseException e) {
            e.printStackTrace();
            return date;
        }
    }

    public static String getDriveURL(String url) {
        try {
            return "https://drive.google.com/uc?id=" + url.split("/")[5];
        } catch (Exception e) {
            e.printStackTrace();
            return url;
        }
    }

    public static boolean isAdminUser() {
        return isAdmin;
    }
}
