package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.common.util.Hex;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzfte {
    private static final Object zza = new Object();
    private final Context zzb;
    private final SharedPreferences zzc;
    private final String zzd;
    private final zzfsl zze;
    private boolean zzf;

    public zzfte(Context context, zzazw zzazwVar, zzfsl zzfslVar, boolean z) {
        this.zzf = false;
        this.zzb = context;
        this.zzd = Integer.toString(zzazwVar.zza());
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        this.zze = zzfslVar;
        this.zzf = z;
    }

    private final File zze(String str) {
        return new File(new File(this.zzb.getDir("pccache", 0), this.zzd), str);
    }

    private static String zzf(zzazz zzazzVar) {
        zzbab zzbabVarZze = zzbac.zze();
        zzbabVarZze.zze(zzazzVar.zzd().zzk());
        zzbabVarZze.zza(zzazzVar.zzd().zzj());
        zzbabVarZze.zzb(zzazzVar.zzd().zza());
        zzbabVarZze.zzd(zzazzVar.zzd().zzd());
        zzbabVarZze.zzc(zzazzVar.zzd().zzc());
        return Hex.bytesToStringLowercase(((zzbac) zzbabVarZze.zzbr()).zzaV());
    }

    private final String zzg() {
        return "FBAMTD".concat(String.valueOf(this.zzd));
    }

    private final String zzh() {
        return "LATMTD".concat(String.valueOf(this.zzd));
    }

    private final void zzi(int i, long j) {
        this.zze.zza(i, j);
    }

    private final void zzj(int i, long j, String str) {
        this.zze.zzb(i, j, str);
    }

    private final zzbac zzk(int i) {
        String string = i == 1 ? this.zzc.getString(zzh(), null) : this.zzc.getString(zzg(), null);
        if (string == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            byte[] bArrStringToBytes = Hex.stringToBytes(string);
            zzhac zzhacVar = zzhac.zzb;
            return zzbac.zzi(zzhac.zzv(bArrStringToBytes, 0, bArrStringToBytes.length), this.zzf ? zzhay.zza() : zzhay.zzb());
        } catch (zzhcd unused) {
            return null;
        } catch (NullPointerException unused2) {
            zzi(2029, jCurrentTimeMillis);
            return null;
        } catch (RuntimeException unused3) {
            zzi(2032, jCurrentTimeMillis);
            return null;
        }
    }

    public final boolean zza(zzazz zzazzVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            if (!zzfsy.zze(new File(zze(zzazzVar.zzd().zzk()), "pcbc"), zzazzVar.zze().zzB())) {
                zzi(4020, jCurrentTimeMillis);
                return false;
            }
            String strZzf = zzf(zzazzVar);
            SharedPreferences.Editor editorEdit = this.zzc.edit();
            editorEdit.putString(zzh(), strZzf);
            boolean zCommit = editorEdit.commit();
            if (zCommit) {
                zzi(5015, jCurrentTimeMillis);
            } else {
                zzi(4021, jCurrentTimeMillis);
            }
            return zCommit;
        }
    }

    public final boolean zzb(zzazz zzazzVar, zzftd zzftdVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            zzbac zzbacVarZzk = zzk(1);
            String strZzk = zzazzVar.zzd().zzk();
            if (zzbacVarZzk != null && zzbacVarZzk.zzk().equals(strZzk)) {
                zzi(4014, jCurrentTimeMillis);
                return false;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            File fileZze = zze(strZzk);
            if (fileZze.exists()) {
                boolean zIsDirectory = fileZze.isDirectory();
                String str = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                if (true != zIsDirectory) {
                    str = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                }
                boolean zIsFile = fileZze.isFile();
                String str2 = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                if (true != zIsFile) {
                    str2 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                }
                zzj(4023, jCurrentTimeMillis2, "d:" + str + ",f:" + str2);
                zzi(4015, jCurrentTimeMillis2);
            } else if (!fileZze.mkdirs()) {
                boolean zCanWrite = fileZze.canWrite();
                String str3 = AppEventsConstants.EVENT_PARAM_VALUE_YES;
                if (true != zCanWrite) {
                    str3 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                }
                zzj(4024, jCurrentTimeMillis2, "cw:".concat(str3));
                zzi(4015, jCurrentTimeMillis2);
                return false;
            }
            File fileZze2 = zze(strZzk);
            File file = new File(fileZze2, "pcam.jar");
            File file2 = new File(fileZze2, "pcbc");
            if (!zzfsy.zze(file, zzazzVar.zzf().zzB())) {
                zzi(4016, jCurrentTimeMillis);
                return false;
            }
            if (!zzfsy.zze(file2, zzazzVar.zze().zzB())) {
                zzi(4017, jCurrentTimeMillis);
                return false;
            }
            if (zzftdVar != null && !zzftdVar.zza(file)) {
                zzi(4018, jCurrentTimeMillis);
                zzfsy.zzd(fileZze2);
                return false;
            }
            String strZzf = zzf(zzazzVar);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            String string = this.zzc.getString(zzh(), null);
            SharedPreferences.Editor editorEdit = this.zzc.edit();
            editorEdit.putString(zzh(), strZzf);
            if (string != null) {
                editorEdit.putString(zzg(), string);
            }
            if (!editorEdit.commit()) {
                zzi(4019, jCurrentTimeMillis3);
                return false;
            }
            HashSet hashSet = new HashSet();
            zzbac zzbacVarZzk2 = zzk(1);
            if (zzbacVarZzk2 != null) {
                hashSet.add(zzbacVarZzk2.zzk());
            }
            zzbac zzbacVarZzk3 = zzk(2);
            if (zzbacVarZzk3 != null) {
                hashSet.add(zzbacVarZzk3.zzk());
            }
            for (File file3 : new File(this.zzb.getDir("pccache", 0), this.zzd).listFiles()) {
                if (!hashSet.contains(file3.getName())) {
                    zzfsy.zzd(file3);
                }
            }
            zzi(5014, jCurrentTimeMillis);
            return true;
        }
    }

    public final zzfsw zzc(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            zzbac zzbacVarZzk = zzk(1);
            if (zzbacVarZzk == null) {
                zzi(4022, jCurrentTimeMillis);
                return null;
            }
            File fileZze = zze(zzbacVarZzk.zzk());
            File file = new File(fileZze, "pcam.jar");
            if (!file.exists()) {
                file = new File(fileZze, "pcam");
            }
            File file2 = new File(fileZze, "pcbc");
            File file3 = new File(fileZze, "pcopt");
            zzi(5016, jCurrentTimeMillis);
            return new zzfsw(zzbacVarZzk, file, file2, file3);
        }
    }

    public final boolean zzd(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            zzbac zzbacVarZzk = zzk(1);
            if (zzbacVarZzk == null) {
                zzi(4025, jCurrentTimeMillis);
                return false;
            }
            File fileZze = zze(zzbacVarZzk.zzk());
            if (!new File(fileZze, "pcam.jar").exists()) {
                zzi(4026, jCurrentTimeMillis);
                return false;
            }
            if (new File(fileZze, "pcbc").exists()) {
                zzi(5019, jCurrentTimeMillis);
                return true;
            }
            zzi(4027, jCurrentTimeMillis);
            return false;
        }
    }
}
