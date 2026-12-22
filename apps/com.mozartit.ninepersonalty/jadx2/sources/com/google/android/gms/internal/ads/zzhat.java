package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzhat extends zzgzq {
    private static final Logger zza = Logger.getLogger(zzhat.class.getName());
    private static final boolean zzb = zzhfa.zzA();
    public static final /* synthetic */ int zzf = 0;
    zzhau zze;

    private zzhat() {
        throw null;
    }

    /* synthetic */ zzhat(zzhas zzhasVar) {
    }

    static int zzA(zzhde zzhdeVar, zzhdz zzhdzVar) {
        int iZzaM = ((zzgzi) zzhdeVar).zzaM(zzhdzVar);
        return zzD(iZzaM) + iZzaM;
    }

    static int zzB(int i) {
        if (i > 4096) {
            return 4096;
        }
        return i;
    }

    public static int zzC(String str) {
        int length;
        try {
            length = zzhff.zze(str);
        } catch (zzhfe unused) {
            length = str.getBytes(zzhcb.zzb).length;
        }
        return zzD(length) + length;
    }

    public static int zzD(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int zzE(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static zzhat zzF(byte[] bArr, int i, int i2) {
        return new zzhap(bArr, 0, i2);
    }

    @Deprecated
    static int zzy(int i, zzhde zzhdeVar, zzhdz zzhdzVar) {
        int iZzD = zzD(i << 3);
        return iZzD + iZzD + ((zzgzi) zzhdeVar).zzaM(zzhdzVar);
    }

    public static int zzz(zzhde zzhdeVar) {
        int iZzaY = zzhdeVar.zzaY();
        return zzD(iZzaY) + iZzaY;
    }

    public final void zzG() {
        if (zzb() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void zzH(String str, zzhfe zzhfeVar) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzhfeVar);
        byte[] bytes = str.getBytes(zzhcb.zzb);
        try {
            int length = bytes.length;
            zzu(length);
            zza(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzhaq(e);
        }
    }

    public abstract void zzL() throws IOException;

    public abstract void zzM(byte b) throws IOException;

    public abstract void zzN(int i, boolean z) throws IOException;

    public abstract void zzO(int i, zzhac zzhacVar) throws IOException;

    @Override // com.google.android.gms.internal.ads.zzgzq
    public abstract void zza(byte[] bArr, int i, int i2) throws IOException;

    public abstract int zzb();

    public abstract void zzh(int i, int i2) throws IOException;

    public abstract void zzi(int i) throws IOException;

    public abstract void zzj(int i, long j) throws IOException;

    public abstract void zzk(long j) throws IOException;

    public abstract void zzl(int i, int i2) throws IOException;

    public abstract void zzm(int i) throws IOException;

    abstract void zzn(int i, zzhde zzhdeVar, zzhdz zzhdzVar) throws IOException;

    public abstract void zzo(int i, zzhde zzhdeVar) throws IOException;

    public abstract void zzp(int i, zzhac zzhacVar) throws IOException;

    public abstract void zzq(int i, String str) throws IOException;

    public abstract void zzs(int i, int i2) throws IOException;

    public abstract void zzt(int i, int i2) throws IOException;

    public abstract void zzu(int i) throws IOException;

    public abstract void zzv(int i, long j) throws IOException;

    public abstract void zzw(long j) throws IOException;
}
