package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.util.IOUtils;
import com.google.common.net.HttpHeaders;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzeee implements zzfkw {
    protected final Context zza;
    protected final String zzb;
    protected final zzbyd zzc;

    public zzeee(Context context, String str, zzbyd zzbydVar, int i) {
        this.zza = context;
        this.zzb = str;
        this.zzc = zzbydVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfkw
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzeed zza(zzeec zzeecVar) throws zzdzd {
        int i;
        HttpURLConnection httpURLConnection;
        zzeed zzeedVar;
        zzeee zzeeeVar = this;
        String str = zzeecVar.zza;
        int i2 = zzeecVar.zzb;
        Map map = zzeecVar.zzc;
        byte[] bArr = zzeecVar.zzd;
        String str2 = zzeecVar.zze;
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        try {
            zzeed zzeedVar2 = new zzeed();
            com.google.android.gms.ads.internal.util.client.zzm.zzi("SDK version: " + zzeeeVar.zzb);
            com.google.android.gms.ads.internal.util.client.zzm.zze("AdRequestServiceImpl: Sending request: " + str);
            URL url = new URL(str);
            HashMap map2 = new HashMap();
            int i3 = 0;
            while (true) {
                httpURLConnection = (HttpURLConnection) url.openConnection();
                try {
                    com.google.android.gms.ads.internal.util.zzt zztVarZzp = com.google.android.gms.ads.internal.zzu.zzp();
                    Context context = zzeeeVar.zza;
                    String str3 = zzeeeVar.zzb;
                    zzeed zzeedVar3 = zzeedVar2;
                    i = 1;
                    try {
                        try {
                            zztVarZzp.zzf(context, str3, false, httpURLConnection, false, i2);
                            for (Map.Entry entry : map.entrySet()) {
                                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, str2);
                            }
                            int length = bArr.length;
                            Closeable closeable = null;
                            if (length > 0) {
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setFixedLengthStreamingMode(length);
                                try {
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                    try {
                                        bufferedOutputStream.write(bArr);
                                        IOUtils.closeQuietly(bufferedOutputStream);
                                    } catch (Throwable th) {
                                        th = th;
                                        closeable = bufferedOutputStream;
                                        IOUtils.closeQuietly(closeable);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                            zzlVar.zzc(httpURLConnection, bArr);
                            int responseCode = httpURLConnection.getResponseCode();
                            for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                                String key = entry2.getKey();
                                List<String> value = entry2.getValue();
                                if (map2.containsKey(key)) {
                                    ((List) map2.get(key)).addAll(value);
                                } else {
                                    map2.put(key, new ArrayList(value));
                                }
                            }
                            zzlVar.zze(httpURLConnection, responseCode);
                            zzeedVar = zzeedVar3;
                            try {
                                zzeedVar.zza = responseCode;
                                zzeedVar.zzb = map2;
                                zzeedVar.zzc = "";
                                if (responseCode >= 200 && responseCode < 300) {
                                    try {
                                        InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                                        try {
                                            com.google.android.gms.ads.internal.zzu.zzp();
                                            String strZzN = com.google.android.gms.ads.internal.util.zzt.zzN(inputStreamReader);
                                            IOUtils.closeQuietly(inputStreamReader);
                                            zzlVar.zzg(strZzN);
                                            zzeedVar.zzc = strZzN;
                                            if (TextUtils.isEmpty(strZzN)) {
                                                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfB)).booleanValue()) {
                                                    throw new zzdzd(3);
                                                }
                                            }
                                            zzeedVar.zzd = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - jElapsedRealtime;
                                            break;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            closeable = inputStreamReader;
                                            IOUtils.closeQuietly(closeable);
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } else {
                                    if (responseCode < 300 || responseCode >= 400) {
                                        com.google.android.gms.ads.internal.util.client.zzm.zzj("Received error HTTP response code: " + responseCode);
                                        throw new zzdzd(1, "Received error HTTP response code: " + responseCode);
                                    }
                                    String headerField = httpURLConnection.getHeaderField(HttpHeaders.LOCATION);
                                    if (TextUtils.isEmpty(headerField)) {
                                        com.google.android.gms.ads.internal.util.client.zzm.zzj("No location header to follow redirect.");
                                        throw new zzdzd(1, "No location header to follow redirect");
                                    }
                                    URL url2 = new URL(headerField);
                                    i3++;
                                    if (i3 > ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeY)).intValue()) {
                                        com.google.android.gms.ads.internal.util.client.zzm.zzj("Too many redirects.");
                                        throw new zzdzd(1, "Too many redirects");
                                    }
                                    try {
                                        httpURLConnection.disconnect();
                                        zzeeeVar = this;
                                        url = url2;
                                        zzeedVar2 = zzeedVar;
                                    } catch (IOException e) {
                                        e = e;
                                        String strConcat = "Error while connecting to ad server: ".concat(String.valueOf(e.getMessage()));
                                        com.google.android.gms.ads.internal.util.client.zzm.zzj(strConcat);
                                        throw new zzdzd(i, strConcat, e);
                                    }
                                }
                            } catch (zzdzd e2) {
                                e = e2;
                                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzis)).booleanValue()) {
                                    throw e;
                                }
                                zzeedVar.zzd = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - jElapsedRealtime;
                            }
                        } catch (zzdzd e3) {
                            e = e3;
                            zzeedVar = zzeedVar3;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        httpURLConnection.disconnect();
                        throw th;
                    }
                } catch (zzdzd e4) {
                    e = e4;
                    zzeedVar = zzeedVar2;
                } catch (Throwable th6) {
                    th = th6;
                }
            }
            httpURLConnection.disconnect();
            return zzeedVar;
        } catch (IOException e5) {
            e = e5;
            i = 1;
        }
    }
}
