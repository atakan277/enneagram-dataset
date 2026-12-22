package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zztf implements zztn {
    private static final ArrayDeque zza = new ArrayDeque();
    private static final Object zzb = new Object();
    private final MediaCodec zzc;
    private final HandlerThread zzd;
    private Handler zze;
    private final AtomicReference zzf;
    private final zzeu zzg;
    private boolean zzh;

    public zztf(MediaCodec mediaCodec, HandlerThread handlerThread) {
        zzeu zzeuVar = new zzeu(zzer.zza);
        this.zzc = mediaCodec;
        this.zzd = handlerThread;
        this.zzg = zzeuVar;
        this.zzf = new AtomicReference();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static /* bridge */ /* synthetic */ void zza(zztf zztfVar, Message message) {
        zzte zzteVar;
        ArrayDeque arrayDeque;
        int i = message.what;
        zzte zzteVar2 = null;
        if (i != 0) {
            if (i == 1) {
                zzteVar = (zzte) message.obj;
                int i2 = zzteVar.zza;
                int i3 = zzteVar.zzb;
                MediaCodec.CryptoInfo cryptoInfo = zzteVar.zzd;
                long j = zzteVar.zze;
                int i4 = zzteVar.zzf;
                try {
                    synchronized (zzb) {
                        zztfVar.zzc.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i4);
                    }
                } catch (RuntimeException e) {
                    zztc.zza(zztfVar.zzf, null, e);
                }
            } else if (i == 2) {
                zztfVar.zzg.zze();
            } else if (i != 3) {
                zztc.zza(zztfVar.zzf, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                try {
                    zztfVar.zzc.setParameters((Bundle) message.obj);
                } catch (RuntimeException e2) {
                    zztc.zza(zztfVar.zzf, null, e2);
                }
            }
            if (zzteVar2 != null) {
                arrayDeque = zza;
                synchronized (arrayDeque) {
                    arrayDeque.add(zzteVar2);
                }
            }
        }
        zzteVar = (zzte) message.obj;
        int i5 = zzteVar.zza;
        int i6 = zzteVar.zzb;
        try {
            zztfVar.zzc.queueInputBuffer(i5, 0, zzteVar.zzc, zzteVar.zze, zzteVar.zzf);
        } catch (RuntimeException e3) {
            zztc.zza(zztfVar.zzf, null, e3);
        }
        zzteVar2 = zzteVar;
        if (zzteVar2 != null) {
            arrayDeque = zza;
            synchronized (arrayDeque) {
                arrayDeque.add(zzteVar2);
            }
        }
    }

    private static zzte zzi() {
        ArrayDeque arrayDeque = zza;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new zzte();
            }
            return (zzte) arrayDeque.removeFirst();
        }
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzb() {
        if (this.zzh) {
            try {
                Handler handler = this.zze;
                handler.getClass();
                handler.removeCallbacksAndMessages(null);
                this.zzg.zzc();
                Handler handler2 = this.zze;
                handler2.getClass();
                handler2.obtainMessage(2).sendToTarget();
                this.zzg.zza();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzc() {
        RuntimeException runtimeException = (RuntimeException) this.zzf.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzd(int i, int i2, int i3, long j, int i4) {
        zzc();
        zzte zzteVarZzi = zzi();
        zzteVarZzi.zza(i, 0, i3, j, i4);
        Handler handler = this.zze;
        int i5 = zzgd.zza;
        handler.obtainMessage(0, zzteVarZzi).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zze(int i, int i2, zzik zzikVar, long j, int i3) {
        zzc();
        zzte zzteVarZzi = zzi();
        zzteVarZzi.zza(i, 0, 0, j, 0);
        MediaCodec.CryptoInfo cryptoInfo = zzteVarZzi.zzd;
        cryptoInfo.numSubSamples = zzikVar.zzf;
        cryptoInfo.numBytesOfClearData = zzk(zzikVar.zzd, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = zzk(zzikVar.zze, cryptoInfo.numBytesOfEncryptedData);
        byte[] bArrZzj = zzj(zzikVar.zzb, cryptoInfo.key);
        bArrZzj.getClass();
        cryptoInfo.key = bArrZzj;
        byte[] bArrZzj2 = zzj(zzikVar.zza, cryptoInfo.iv);
        bArrZzj2.getClass();
        cryptoInfo.iv = bArrZzj2;
        cryptoInfo.mode = zzikVar.zzc;
        if (zzgd.zza >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(zzikVar.zzg, zzikVar.zzh));
        }
        this.zze.obtainMessage(1, zzteVarZzi).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzf(Bundle bundle) {
        zzc();
        Handler handler = this.zze;
        int i = zzgd.zza;
        handler.obtainMessage(3, bundle).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzg() {
        if (this.zzh) {
            zzb();
            this.zzd.quit();
        }
        this.zzh = false;
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzh() {
        if (this.zzh) {
            return;
        }
        this.zzd.start();
        this.zze = new zztd(this, this.zzd.getLooper());
        this.zzh = true;
    }

    private static byte[] zzj(byte[] bArr, byte[] bArr2) {
        int length;
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < (length = bArr.length)) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private static int[] zzk(int[] iArr, int[] iArr2) {
        int length;
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < (length = iArr.length)) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, length);
        return iArr2;
    }
}
