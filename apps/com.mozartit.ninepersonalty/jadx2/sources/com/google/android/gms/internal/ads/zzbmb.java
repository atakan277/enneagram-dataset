package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.webkit.ProxyConfig;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzbmb implements zzblp {
    private final com.google.android.gms.ads.internal.zzb zza;
    private final zzdvc zzb;
    private final zzbud zzd;
    private final zzefz zze;
    private final zzcqd zzf;
    private com.google.android.gms.ads.internal.overlay.zzy zzg = null;
    private final zzgge zzh = zzcci.zzf;
    private final com.google.android.gms.ads.internal.util.client.zzr zzc = new com.google.android.gms.ads.internal.util.client.zzr(null);

    public zzbmb(com.google.android.gms.ads.internal.zzb zzbVar, zzbud zzbudVar, zzefz zzefzVar, zzdvc zzdvcVar, zzcqd zzcqdVar) {
        this.zza = zzbVar;
        this.zzd = zzbudVar;
        this.zze = zzefzVar;
        this.zzb = zzdvcVar;
        this.zzf = zzcqdVar;
    }

    public static int zzb(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return "c".equalsIgnoreCase(str) ? 14 : -1;
    }

    static Uri zzc(Context context, zzaxd zzaxdVar, Uri uri, View view, Activity activity, zzfhs zzfhsVar) {
        if (zzaxdVar == null) {
            return uri;
        }
        try {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlW)).booleanValue() || zzfhsVar == null) {
                if (zzaxdVar.zze(uri)) {
                    uri = zzaxdVar.zza(uri, context, view, activity);
                }
            } else if (zzaxdVar.zze(uri)) {
                uri = zzfhsVar.zza(uri, context, view, activity);
            }
        } catch (zzaxe unused) {
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "OpenGmsgHandler.maybeAddClickSignalsToUri");
        }
        return uri;
    }

    static Uri zzd(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException e) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Error adding click uptime parameter to url: ".concat(String.valueOf(uri.toString())), e);
        }
        return uri;
    }

    public static boolean zzf(Map map) {
        return AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(map.get("custom_close"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:116:0x02e1  */
    public final void zzh(String str, com.google.android.gms.ads.internal.client.zza zzaVar, Map map, String str2) {
        String str3;
        boolean z;
        HashMap map2;
        Object obj;
        boolean z2;
        String string;
        zzchd zzchdVar = (zzchd) zzaVar;
        zzfgt zzfgtVarZzD = zzchdVar.zzD();
        zzfgw zzfgwVarZzR = zzchdVar.zzR();
        boolean z3 = false;
        if (zzfgtVarZzD == null || zzfgwVarZzR == null) {
            str3 = "";
            z = false;
        } else {
            String str4 = zzfgwVarZzR.zzb;
            z = zzfgtVarZzD.zzaj;
            str3 = str4;
        }
        boolean z4 = (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkK)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals(AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? false : true;
        boolean z5 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzmH)).booleanValue() && map.containsKey("ig_cl") && ((String) map.get("ig_cl")).equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        if ("expand".equalsIgnoreCase(str2)) {
            if (zzchdVar.zzaF()) {
                com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot expand WebView that is already expanded.");
                return;
            } else {
                zzk(false);
                ((zzcin) zzaVar).zzaL(zzf(map), zzb(map), z4);
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str2)) {
            zzk(false);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlR)).booleanValue() && Objects.equals(map.get("is_allowed_for_lock_screen"), AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                z3 = true;
            }
            if (str != null) {
                ((zzcin) zzaVar).zzaN(zzf(map), zzb(map), str, z4, z3);
                return;
            } else {
                ((zzcin) zzaVar).zzaM(zzf(map), zzb(map), (String) map.get("html"), (String) map.get("baseurl"), z4);
                return;
            }
        }
        if ("chrome_custom_tab".equalsIgnoreCase(str2)) {
            zzchdVar.getContext();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeB)).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeF)).booleanValue()) {
                    com.google.android.gms.ads.internal.util.zze.zza("User opt out chrome custom tab.");
                } else {
                    z3 = true;
                }
            }
            boolean zZzg = zzbfm.zzg(zzchdVar.getContext());
            if (z3) {
                if (zZzg) {
                    zzk(true);
                    if (TextUtils.isEmpty(str)) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot open browser with null or empty url");
                        zzm(7);
                        return;
                    }
                    Uri uriZzd = zzd(zzc(zzchdVar.getContext(), zzchdVar.zzI(), Uri.parse(str), zzchdVar.zzF(), zzchdVar.zzi(), zzchdVar.zzS()));
                    if (z && this.zze != null && zzl(zzaVar, zzchdVar.getContext(), uriZzd.toString(), str3)) {
                        return;
                    }
                    this.zzg = new zzbly(this);
                    ((zzcin) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(null, uriZzd.toString(), null, null, null, null, null, null, ObjectWrapper.wrap(this.zzg).asBinder(), true), z4, z5);
                    return;
                }
                zzm(4);
            }
            map.put("use_first_package", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
            map.put("use_running_process", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
            zzj(zzaVar, map, z, str3, z4, z5);
            return;
        }
        if ("app".equalsIgnoreCase(str2) && ServerProtocol.DIALOG_RETURN_SCOPES_TRUE.equalsIgnoreCase((String) map.get("system_browser"))) {
            zzj(zzaVar, map, z, str3, z4, z5);
            return;
        }
        if ("open_app".equalsIgnoreCase(str2)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzio)).booleanValue()) {
                zzk(true);
                String str5 = (String) map.get("p");
                if (str5 == null) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzj("Package name missing from open app action.");
                    return;
                }
                if (z && this.zze != null && zzl(zzaVar, zzchdVar.getContext(), str5, str3)) {
                    return;
                }
                PackageManager packageManager = zzchdVar.getContext().getPackageManager();
                if (packageManager == null) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot get package manager from open app action.");
                    return;
                }
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str5);
                if (launchIntentForPackage != null) {
                    ((zzcin) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(launchIntentForPackage, this.zzg), z4, z5);
                    return;
                }
                return;
            }
            return;
        }
        zzk(true);
        String str6 = (String) map.get("intent_url");
        Intent uri = null;
        if (!TextUtils.isEmpty(str6)) {
            try {
                uri = Intent.parseUri(str6, 0);
            } catch (URISyntaxException e) {
                com.google.android.gms.ads.internal.util.client.zzm.zzh("Error parsing the url: ".concat(String.valueOf(str6)), e);
            }
        }
        Intent intent = uri;
        if (intent != null && intent.getData() != null) {
            Uri data = intent.getData();
            if (!Uri.EMPTY.equals(data)) {
                Uri uriZzd2 = zzd(zzc(zzchdVar.getContext(), zzchdVar.zzI(), data, zzchdVar.zzF(), zzchdVar.zzi(), zzchdVar.zzS()));
                if (TextUtils.isEmpty(intent.getType())) {
                    intent.setData(uriZzd2);
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzip)).booleanValue()) {
                        intent.setDataAndType(uriZzd2, intent.getType());
                    } else {
                        intent.setData(uriZzd2);
                    }
                }
            }
        }
        boolean z6 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziG)).booleanValue() && "intent_async".equalsIgnoreCase(str2) && map.containsKey("event_id");
        HashMap map3 = new HashMap();
        if (z6) {
            map2 = map3;
            obj = "event_id";
            this.zzg = new zzblz(this, z4, zzaVar, map2, map);
            z2 = false;
        } else {
            map2 = map3;
            obj = "event_id";
            z2 = z4;
        }
        if (intent != null) {
            if (!z || this.zze == null || !zzl(zzaVar, zzchdVar.getContext(), intent.getData().toString(), str3)) {
                ((zzcin) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(intent, this.zzg), z2, z5);
                return;
            } else {
                if (z6) {
                    HashMap map4 = map2;
                    map4.put((String) map.get(obj), true);
                    ((zzbok) zzaVar).zzd("openIntentAsync", map4);
                    return;
                }
                return;
            }
        }
        HashMap map5 = map2;
        if (TextUtils.isEmpty(str)) {
            string = str;
        } else {
            string = zzd(zzc(zzchdVar.getContext(), zzchdVar.zzI(), Uri.parse(str), zzchdVar.zzF(), zzchdVar.zzi(), zzchdVar.zzS())).toString();
        }
        if (!z || this.zze == null || !zzl(zzaVar, zzchdVar.getContext(), string, str3)) {
            ((zzcin) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc((String) map.get("i"), string, (String) map.get("m"), (String) map.get("p"), (String) map.get("c"), (String) map.get("f"), (String) map.get("e"), this.zzg), z2, z5);
        } else if (z6) {
            map5.put((String) map.get(obj), true);
            ((zzbok) zzaVar).zzd("openIntentAsync", map5);
        }
    }

    private final void zzi(Context context, String str, String str2) {
        this.zze.zzc(str);
        zzdvc zzdvcVar = this.zzb;
        if (zzdvcVar != null) {
            zzegk.zzc(context, zzdvcVar, this.zze, str, "dialog_not_shown", zzgbf.zze("dialog_not_shown_reason", str2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0107  */
    /* JADX WARN: Code duplicated, block: B:32:0x010f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0156 A[PHI: r21
      0x0156: PHI (r21v2 java.util.ArrayList) = (r21v1 java.util.ArrayList), (r21v1 java.util.ArrayList), (r21v1 java.util.ArrayList), (r21v3 java.util.ArrayList) binds: [B:32:0x010f, B:33:0x0111, B:35:0x0117, B:65:0x0156] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x015a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    private final void zzj(com.google.android.gms.ads.internal.client.zza zzaVar, Map map, boolean z, String str, boolean z2, boolean z3) {
        ?? r2;
        ArrayList arrayList;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoZzc;
        Intent intentZzb;
        com.google.android.gms.ads.internal.client.zza zzaVar2;
        boolean z4 = true;
        zzk(true);
        zzchd zzchdVar = (zzchd) zzaVar;
        Context context = zzchdVar.getContext();
        zzaxd zzaxdVarZzI = zzchdVar.zzI();
        View viewZzF = zzchdVar.zzF();
        zzfhs zzfhsVarZzS = zzchdVar.zzS();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = (String) map.get("u");
        Object objBuild = null;
        if (TextUtils.isEmpty(str2)) {
            r2 = objBuild;
        } else {
            Uri uriZzd = zzd(zzc(context, zzaxdVarZzI, Uri.parse(str2), viewZzF, null, zzfhsVarZzS));
            boolean z5 = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean z6 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (!Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzez)).booleanValue()) {
                    z4 = false;
                }
            }
            if (ProxyConfig.MATCH_HTTP.equalsIgnoreCase(uriZzd.getScheme())) {
                objBuild = uriZzd.buildUpon().scheme(ProxyConfig.MATCH_HTTPS).build();
            } else if (ProxyConfig.MATCH_HTTPS.equalsIgnoreCase(uriZzd.getScheme())) {
                objBuild = uriZzd.buildUpon().scheme(ProxyConfig.MATCH_HTTP).build();
            }
            ?? r3 = objBuild;
            ArrayList arrayList2 = new ArrayList();
            Intent intentZza = zzbma.zza(uriZzd, context, zzaxdVarZzI, viewZzF, zzfhsVarZzS);
            Intent intentZza2 = zzbma.zza(r3, context, zzaxdVarZzI, viewZzF, zzfhsVarZzS);
            if (z4) {
                com.google.android.gms.ads.internal.zzu.zzp();
                com.google.android.gms.ads.internal.util.zzt.zzo(context, intentZza);
                com.google.android.gms.ads.internal.zzu.zzp();
                com.google.android.gms.ads.internal.util.zzt.zzo(context, intentZza2);
            }
            ArrayList arrayList3 = arrayList2;
            ResolveInfo resolveInfoZzd = zzbma.zzd(intentZza, arrayList2, context, zzaxdVarZzI, viewZzF, zzfhsVarZzS);
            if (resolveInfoZzd != null) {
                objBuild = zzbma.zzb(intentZza, resolveInfoZzd, context, zzaxdVarZzI, viewZzF, zzfhsVarZzS);
            } else if (intentZza2 == null || (resolveInfoZzc = zzbma.zzc(intentZza2, context, zzaxdVarZzI, viewZzF, zzfhsVarZzS)) == null) {
                r2 = intentZzb;
                if (!arrayList3.isEmpty()) {
                    if (z6 || activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                        arrayList = arrayList3;
                        if (z5) {
                            objBuild = zzbma.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzaxdVarZzI, viewZzF, zzfhsVarZzS);
                        }
                    } else {
                        int size = arrayList3.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                ArrayList arrayList4 = arrayList3;
                                ResolveInfo resolveInfo = (ResolveInfo) arrayList4.get(i);
                                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                                while (true) {
                                    int i2 = i + 1;
                                    if (!it.hasNext()) {
                                        arrayList3 = arrayList4;
                                        i = i2;
                                    } else if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                        objBuild = zzbma.zzb(intentZza, resolveInfo, context, zzaxdVarZzI, viewZzF, zzfhsVarZzS);
                                    }
                                }
                            } else {
                                arrayList = arrayList3;
                                if (z5) {
                                    objBuild = zzbma.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzaxdVarZzI, viewZzF, zzfhsVarZzS);
                                }
                            }
                        }
                    }
                }
                r2 = intentZza;
            } else {
                intentZzb = zzbma.zzb(intentZza, resolveInfoZzc, context, zzaxdVarZzI, viewZzF, zzfhsVarZzS);
                if (zzbma.zzc(intentZzb, context, zzaxdVarZzI, viewZzF, zzfhsVarZzS) == null) {
                    r2 = intentZzb;
                    if (!arrayList3.isEmpty()) {
                        if (z6) {
                            arrayList = arrayList3;
                            if (z5) {
                                objBuild = zzbma.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzaxdVarZzI, viewZzF, zzfhsVarZzS);
                            }
                        } else {
                            arrayList = arrayList3;
                            if (z5) {
                                objBuild = zzbma.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzaxdVarZzI, viewZzF, zzfhsVarZzS);
                            }
                        }
                    }
                    r2 = intentZza;
                }
            }
            r2 = objBuild;
        }
        if (!z || this.zze == null || r2 == 0) {
            zzaVar2 = zzaVar;
        } else {
            zzaVar2 = zzaVar;
            if (zzl(zzaVar2, zzchdVar.getContext(), r2.getData().toString(), str)) {
                return;
            }
        }
        try {
            ((zzcin) zzaVar2).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(r2, this.zzg), z2, z3);
        } catch (ActivityNotFoundException e) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj(e.getMessage());
        }
    }

    private final void zzk(boolean z) {
        zzbud zzbudVar = this.zzd;
        if (zzbudVar != null) {
            zzbudVar.zza(z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008f, code lost:
    
        if (r2 != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean zzl(com.google.android.gms.ads.internal.client.zza r9, android.content.Context r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbmb.zzl(com.google.android.gms.ads.internal.client.zza, android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzm(int i) {
        String str;
        zzdvc zzdvcVar = this.zzb;
        if (zzdvcVar == null) {
            return;
        }
        zzdvb zzdvbVarZza = zzdvcVar.zza();
        zzdvbVarZza.zzb(NativeProtocol.WEB_DIALOG_ACTION, "cct_action");
        switch (i) {
            case 2:
                str = "CONTEXT_NOT_AN_ACTIVITY";
                break;
            case 3:
                str = "CONTEXT_NULL";
                break;
            case 4:
                str = "CCT_NOT_SUPPORTED";
                break;
            case 5:
                str = "CCT_READY_TO_OPEN";
                break;
            case 6:
                str = "ACTIVITY_NOT_FOUND";
                break;
            case 7:
                str = "EMPTY_URL";
                break;
            case 8:
                str = "UNKNOWN";
                break;
            default:
                str = "WRONG_EXP_SETUP";
                break;
        }
        zzdvbVarZza.zzb("cct_open_status", str);
        zzdvbVarZza.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        com.google.android.gms.ads.internal.client.zza zzaVar = (com.google.android.gms.ads.internal.client.zza) obj;
        String str = (String) map.get("u");
        Map map2 = new HashMap();
        zzchd zzchdVar = (zzchd) zzaVar;
        if (zzchdVar.zzD() != null) {
            map2 = zzchdVar.zzD().zzax;
        }
        String strZzc = zzcaw.zzc(str, zzchdVar.getContext(), true, map2);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Action missing from an open GMSG.");
            return;
        }
        com.google.android.gms.ads.internal.zzb zzbVar = this.zza;
        if (zzbVar == null || zzbVar.zzc()) {
            zzgft.zzr((((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzka)).booleanValue() && this.zzf != null && zzcqd.zzj(strZzc)) ? this.zzf.zzb(strZzc, com.google.android.gms.ads.internal.client.zzay.zze()) : zzgft.zzh(strZzc), new zzblx(this, map, zzaVar, str2), this.zzh);
        } else {
            this.zza.zzb(strZzc);
        }
    }
}
