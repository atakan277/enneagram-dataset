package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzdux;
import com.google.android.gms.internal.ads.zzdvh;
import com.google.android.gms.internal.ads.zzfho;
import com.google.android.gms.internal.ads.zzfnc;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzp {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    public static zzfnc zza(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle2 != null) {
            bundle = bundle2;
        }
        String string = bundle.getString("query_info_type");
        if (TextUtils.isEmpty(string)) {
            return zzfnc.SCAR_REQUEST_TYPE_UNSPECIFIED;
        }
        switch (string) {
            case "requester_type_0":
                return zzfnc.SCAR_REQUEST_TYPE_ADMOB;
            case "requester_type_1":
                return zzfnc.SCAR_REQUEST_TYPE_INBOUND_MEDIATION;
            case "requester_type_2":
                return zzfnc.SCAR_REQUEST_TYPE_GBID;
            case "requester_type_3":
                return zzfnc.SCAR_REQUEST_TYPE_GOLDENEYE;
            case "requester_type_4":
                return zzfnc.SCAR_REQUEST_TYPE_YAVIN;
            case "requester_type_5":
                return zzfnc.SCAR_REQUEST_TYPE_UNITY;
            case "requester_type_6":
                return zzfnc.SCAR_REQUEST_TYPE_PAW;
            case "requester_type_7":
                return zzfnc.SCAR_REQUEST_TYPE_GUILDER;
            case "requester_type_8":
                return zzfnc.SCAR_REQUEST_TYPE_GAM_S2S;
            default:
                return zzfnc.SCAR_REQUEST_TYPE_UNSPECIFIED;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    public static String zzb(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unspecified";
        }
        switch (str) {
            case "requester_type_0":
                return AppEventsConstants.EVENT_PARAM_VALUE_NO;
            case "requester_type_1":
                return AppEventsConstants.EVENT_PARAM_VALUE_YES;
            case "requester_type_2":
                return "2";
            case "requester_type_3":
                return "3";
            case "requester_type_4":
                return "4";
            case "requester_type_5":
                return "5";
            case "requester_type_6":
                return "6";
            case "requester_type_7":
                return "7";
            case "requester_type_8":
                return "8";
            default:
                return str;
        }
    }

    public static String zzc(com.google.android.gms.ads.internal.client.zzl zzlVar) {
        Bundle bundle;
        return (zzlVar == null || (bundle = zzlVar.zzc) == null) ? "unspecified" : bundle.getString("query_info_type");
    }

    public static void zzd(final zzdvh zzdvhVar, zzdux zzduxVar, final String str, final Pair... pairArr) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhj)).booleanValue()) {
            final zzdux zzduxVar2 = null;
            zzcci.zza.execute(new Runnable(zzduxVar2, str, pairArr) { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzo
                public final /* synthetic */ String zzb;
                public final /* synthetic */ Pair[] zzc;

                {
                    this.zzb = str;
                    this.zzc = pairArr;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzp.zze(this.zza, null, this.zzb, this.zzc);
                }
            });
        }
    }

    static void zze(zzdvh zzdvhVar, zzdux zzduxVar, String str, Pair... pairArr) {
        ConcurrentHashMap concurrentHashMapZzc = zzdvhVar.zzc();
        zzg(concurrentHashMapZzc, NativeProtocol.WEB_DIALOG_ACTION, str);
        for (Pair pair : pairArr) {
            zzg(concurrentHashMapZzc, (String) pair.first, (String) pair.second);
        }
        zzdvhVar.zzf(concurrentHashMapZzc);
    }

    public static int zzf(zzfho zzfhoVar) {
        if (zzfhoVar.zzr) {
            return 2;
        }
        com.google.android.gms.ads.internal.client.zzl zzlVar = zzfhoVar.zzd;
        com.google.android.gms.ads.internal.client.zzc zzcVar = zzlVar.zzs;
        if (zzcVar == null && zzlVar.zzx == null) {
            return 1;
        }
        if (zzcVar == null || zzlVar.zzx == null) {
            return zzcVar != null ? 3 : 4;
        }
        return 5;
    }

    private static void zzg(Map map, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }
}
