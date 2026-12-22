package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import com.mozartit.ninepersonalty.AllConstants;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zztq {
    /* JADX WARN: Code duplicated, block: B:13:0x0028 A[EDGE_INSN: B:13:0x0028->B:32:0x008f BREAK  A[LOOP:0: B:17:0x0043->B:30:0x008b]] */
    public static int zza(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints2 = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints2 == null || supportedPerformancePoints2.isEmpty()) {
            return 0;
        }
        int iZzb = zzb(supportedPerformancePoints2, new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d));
        boolean z = true;
        if (iZzb == 1 && zztr.zza == null) {
            if (zzgd.zza >= 35) {
                z = false;
                break;
            }
            try {
                zzal zzalVar = new zzal();
                zzalVar.zzX("video/avc");
                zzan zzanVarZzad = zzalVar.zzad();
                if (zzanVarZzad.zzn != null) {
                    List listZzf = zzuj.zzf(zztx.zza, zzanVarZzad, false, false);
                    for (int i3 = 0; i3 < listZzf.size(); i3++) {
                        if (((zztp) listZzf.get(i3)).zzd != null && ((zztp) listZzf.get(i3)).zzd.getVideoCapabilities() != null && (supportedPerformancePoints = ((zztp) listZzf.get(i3)).zzd.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            if (zzb(supportedPerformancePoints, new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, AllConstants.ScreenWidth, 60)) == 1) {
                                break;
                            }
                            z = false;
                            break;
                        }
                    }
                }
            } catch (zzud unused) {
            }
            zztr.zza = Boolean.valueOf(z);
            if (zztr.zza.booleanValue()) {
                return 0;
            }
        }
        return iZzb;
    }

    private static int zzb(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
        for (int i = 0; i < list.size(); i++) {
            if (((MediaCodecInfo.VideoCapabilities.PerformancePoint) list.get(i)).covers(performancePoint)) {
                return 2;
            }
        }
        return 1;
    }
}
