package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzsh extends zzea {
    private int zze;
    private boolean zzf;
    private int zzg;
    private long zzh;
    private int zzi = 0;
    private int zzk = 0;
    private int zzl = 0;
    private zzdx zzd = zzdx.zza;
    private byte[] zzj = zzgd.zzf;
    private byte[] zzm = zzgd.zzf;

    private final int zzq(int i) {
        int iZzr = ((zzr(2000000L) - this.zzi) * this.zze) - (this.zzj.length >> 1);
        zzeq.zzf(iZzr >= 0);
        int iMin = (int) Math.min((i * 0.2f) + 0.5f, iZzr);
        int i2 = this.zze;
        return (iMin / i2) * i2;
    }

    private final int zzr(long j) {
        return (int) ((j * ((long) this.zzd.zzb)) / 1000000);
    }

    private static int zzs(byte b, byte b2) {
        return (b << 8) | (b2 & 255);
    }

    private final void zzt(boolean z) {
        int i;
        int length;
        int i2 = this.zzl;
        int length2 = this.zzj.length;
        if (i2 != length2) {
            if (!z) {
                return;
            } else {
                z = true;
            }
        }
        if (this.zzi == 0) {
            if (z) {
                zzu(i2, 3);
                length = i2;
            } else {
                zzeq.zzf(i2 >= (length2 >> 1));
                length = this.zzj.length >> 1;
                zzu(length, 0);
            }
            i = length;
        } else {
            int i3 = length2 >> 1;
            int i4 = i2 - i3;
            if (z) {
                int iZzq = zzq(i4) + (this.zzj.length >> 1);
                zzu(iZzq, 2);
                int i5 = i3 + i4;
                i = iZzq;
                length = i5;
            } else {
                int iZzq2 = zzq(i4);
                zzu(iZzq2, 1);
                i = iZzq2;
                length = i4;
            }
        }
        zzeq.zzg(length % this.zze == 0, "bytesConsumed is not aligned to frame size: %s" + length);
        zzeq.zzf(i2 >= i);
        this.zzl -= length;
        int i6 = this.zzk + length;
        this.zzk = i6;
        this.zzk = i6 % this.zzj.length;
        int i7 = this.zzi;
        int i8 = this.zze;
        this.zzi = i7 + (i / i8);
        this.zzh += (long) ((length - i) / i8);
    }

    private final void zzu(int i, int i2) {
        int i3;
        if (i == 0) {
            return;
        }
        zzeq.zzd(this.zzl >= i);
        if (i2 == 2) {
            int i4 = this.zzk;
            int i5 = this.zzl;
            int i6 = i4 + i5;
            byte[] bArr = this.zzj;
            int length = bArr.length;
            if (i6 <= length) {
                System.arraycopy(bArr, i6 - i, this.zzm, 0, i);
            } else {
                int i7 = i5 - (length - i4);
                if (i7 >= i) {
                    System.arraycopy(bArr, i7 - i, this.zzm, 0, i);
                } else {
                    int i8 = i - i7;
                    System.arraycopy(bArr, length - i8, this.zzm, 0, i8);
                    System.arraycopy(this.zzj, 0, this.zzm, i8, i7);
                }
            }
        } else {
            int i9 = this.zzk;
            int i10 = i9 + i;
            byte[] bArr2 = this.zzj;
            int length2 = bArr2.length;
            if (i10 <= length2) {
                System.arraycopy(bArr2, i9, this.zzm, 0, i);
            } else {
                int i11 = length2 - i9;
                System.arraycopy(bArr2, i9, this.zzm, 0, i11);
                System.arraycopy(this.zzj, 0, this.zzm, i11, i - i11);
            }
        }
        zzeq.zze(i % this.zze == 0, "sizeToOutput is not aligned to frame size: " + i);
        zzeq.zzf(this.zzk < this.zzj.length);
        byte[] bArr3 = this.zzm;
        zzeq.zze(i % this.zze == 0, "byteOutput size is not aligned to frame size " + i);
        if (i2 != 3) {
            for (int i12 = 0; i12 < i; i12 += 2) {
                int i13 = i12 + 1;
                int iZzs = zzs(bArr3[i13], bArr3[i12]);
                if (i2 == 0) {
                    i3 = ((((i12 * 1000) / (i - 1)) * (-90)) / 1000) + 100;
                } else {
                    i3 = 10;
                    if (i2 == 2) {
                        i3 = 10 + (((90000 * i12) / (i - 1)) / 1000);
                    }
                }
                int i14 = (iZzs * i3) / 100;
                if (i14 >= 32767) {
                    bArr3[i12] = -1;
                    bArr3[i13] = 127;
                } else if (i14 <= -32768) {
                    bArr3[i12] = 0;
                    bArr3[i13] = -128;
                } else {
                    bArr3[i12] = (byte) (i14 & 255);
                    bArr3[i13] = (byte) (i14 >> 8);
                }
            }
        }
        zzj(i).put(bArr3, 0, i).flip();
    }

    private static final boolean zzv(byte b, byte b2) {
        return Math.abs(zzs(b, b2)) > 1024;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zze(ByteBuffer byteBuffer) {
        int iLimit;
        int i;
        int iPosition;
        while (byteBuffer.hasRemaining() && !zzn()) {
            if (this.zzg != 0) {
                zzeq.zzf(this.zzk < this.zzj.length);
                int iLimit2 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    } else {
                        if (zzv(byteBuffer.get(iPosition2), byteBuffer.get(iPosition2 - 1))) {
                            int i2 = this.zze;
                            iLimit = i2 * (iPosition2 / i2);
                            break;
                        }
                        iPosition2 += 2;
                    }
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int i3 = this.zzk;
                int i4 = this.zzl;
                int i5 = i3 + i4;
                int length = this.zzj.length;
                if (i5 < length) {
                    i = length - i5;
                } else {
                    i5 = i4 - (length - i3);
                    i = i3 - i5;
                }
                int iMin = Math.min(iPosition3, i);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.zzj, i5, iMin);
                int i6 = this.zzl + iMin;
                this.zzl = i6;
                zzeq.zzf(i6 <= this.zzj.length);
                boolean z = iLimit < iLimit2 && iPosition3 < i;
                zzt(z);
                if (z) {
                    this.zzg = 0;
                    this.zzi = 0;
                }
                byteBuffer.limit(iLimit2);
            } else {
                int iLimit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit3, byteBuffer.position() + this.zzj.length));
                int iLimit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit4 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else {
                        if (zzv(byteBuffer.get(iLimit4), byteBuffer.get(iLimit4 - 1))) {
                            int i7 = this.zze;
                            iPosition = ((iLimit4 / i7) * i7) + i7;
                            break;
                        }
                        iLimit4 -= 2;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.zzg = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    zzj(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzea, com.google.android.gms.internal.ads.zzdz
    public final boolean zzg() {
        return this.zzd.zzb != -1 && this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzea
    protected final zzdx zzi(zzdx zzdxVar) throws zzdy {
        if (zzdxVar.zzd != 2) {
            throw new zzdy("Unhandled input format:", zzdxVar);
        }
        this.zzd = zzdxVar;
        int i = zzdxVar.zzc;
        this.zze = i + i;
        return zzdxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzea
    public final void zzk() {
        if (zzg()) {
            int iZzr = zzr(100000L) / 2;
            int i = this.zze;
            int i2 = (iZzr / i) * i;
            int i3 = i2 + i2;
            if (this.zzj.length != i3) {
                this.zzj = new byte[i3];
                this.zzm = new byte[i3];
            }
        }
        this.zzg = 0;
        this.zzh = 0L;
        this.zzi = 0;
        this.zzk = 0;
        this.zzl = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzea
    public final void zzl() {
        if (this.zzl > 0) {
            zzt(true);
            this.zzi = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzea
    public final void zzm() {
        this.zzf = false;
        this.zzd = zzdx.zza;
        this.zzj = zzgd.zzf;
        this.zzm = zzgd.zzf;
    }

    public final long zzo() {
        return this.zzh;
    }

    public final void zzp(boolean z) {
        this.zzf = z;
    }
}
