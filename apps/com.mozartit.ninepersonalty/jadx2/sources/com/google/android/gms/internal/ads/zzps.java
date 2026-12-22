package com.google.android.gms.internal.ads;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzps extends AudioDeviceCallback {
    final /* synthetic */ zzpw zza;

    /* synthetic */ zzps(zzpw zzpwVar, zzpr zzprVar) {
        this.zza = zzpwVar;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        zzpw zzpwVar = this.zza;
        this.zza.zzj(zzpp.zzc(zzpwVar.zza, zzpwVar.zzh, zzpwVar.zzg));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        zzpx zzpxVar = this.zza.zzg;
        int i = zzgd.zza;
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (zzgd.zzG(audioDeviceInfo, zzpxVar)) {
                this.zza.zzg = null;
                break;
            }
        }
        zzpw zzpwVar = this.zza;
        zzpwVar.zzj(zzpp.zzc(zzpwVar.zza, zzpwVar.zzh, zzpwVar.zzg));
    }
}
