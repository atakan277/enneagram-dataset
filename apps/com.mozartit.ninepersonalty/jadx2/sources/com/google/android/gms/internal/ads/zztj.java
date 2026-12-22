package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.Trace;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zztj implements zztl {
    private final Context zzb;

    @Deprecated
    public zztj() {
        this.zzb = null;
    }

    public zztj(Context context) {
        this.zzb = context;
    }

    @Override // com.google.android.gms.internal.ads.zztl
    public final zztm zzd(zztk zztkVar) throws Throwable {
        Context context;
        int i = zzgd.zza;
        if (i >= 23 && (i >= 31 || ((context = this.zzb) != null && zzgd.zza >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))) {
            int iZzb = zzcg.zzb(zztkVar.zzc.zzn);
            zzfk.zze("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(zzgd.zzC(iZzb)));
            zzsz zzszVar = new zzsz(iZzb);
            zzszVar.zze(true);
            return zzszVar.zzc(zztkVar);
        }
        MediaCodec mediaCodec = null;
        try {
            String str = zztkVar.zza.zza;
            Trace.beginSection("createCodec:".concat(str));
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            Trace.endSection();
            try {
                Trace.beginSection("configureCodec");
                mediaCodecCreateByCodecName.configure(zztkVar.zzb, zztkVar.zzd, (MediaCrypto) null, 0);
                Trace.endSection();
                Trace.beginSection("startCodec");
                mediaCodecCreateByCodecName.start();
                Trace.endSection();
                return new zzul(mediaCodecCreateByCodecName, null);
            } catch (IOException | RuntimeException e) {
                e = e;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        } catch (IOException e2) {
            e = e2;
        } catch (RuntimeException e3) {
            e = e3;
        }
    }
}
