package com.google.android.gms.internal.ads;

import com.google.common.net.HttpHeaders;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public class zzasj extends zzare {
    private final Object zza;
    private final zzarj zzb;

    public zzasj(int i, String str, zzarj zzarjVar, zzari zzariVar) {
        super(i, str, zzariVar);
        this.zza = new Object();
        this.zzb = zzarjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzare
    protected final zzark zzh(zzara zzaraVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzaraVar.zzb;
            Map map = zzaraVar.zzc;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get(HttpHeaders.CONTENT_TYPE)) != null) {
                String[] strArrSplit = str2.split(";", 0);
                for (int i = 1; i < strArrSplit.length; i++) {
                    String[] strArrSplit2 = strArrSplit[i].trim().split("=", 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzaraVar.zzb);
        }
        return zzark.zzb(str, zzasb.zzb(zzaraVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzare
    /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public void zzo(String str) {
        zzarj zzarjVar;
        synchronized (this.zza) {
            zzarjVar = this.zzb;
        }
        zzarjVar.zza(str);
    }
}
