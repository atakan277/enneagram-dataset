package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzahz extends zzahr {
    public static final Parcelable.Creator<zzahz> CREATOR = new zzahy();
    public final String zza;

    @Deprecated
    public final String zzb;
    public final zzgbc zzc;

    /* JADX WARN: Multi-variable type inference failed */
    public zzahz(String str, String str2, List list) {
        super(str);
        zzeq.zzd(!list.isEmpty());
        this.zza = str2;
        zzgbc zzgbcVarZzk = zzgbc.zzk(list);
        this.zzc = zzgbcVarZzk;
        this.zzb = (String) zzgbcVarZzk.get(0);
    }

    private static List zzb(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzahz zzahzVar = (zzahz) obj;
            if (zzgd.zzG(this.zzf, zzahzVar.zzf) && zzgd.zzG(this.zza, zzahzVar.zza) && this.zzc.equals(zzahzVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzf.hashCode() + 527;
        String str = this.zza;
        return (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31) + this.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final String toString() {
        return this.zzf + ": description=" + this.zza + ": values=" + String.valueOf(this.zzc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.zzf);
        parcel.writeString(this.zza);
        parcel.writeStringArray((String[]) this.zzc.toArray(new String[0]));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:71:0x0107  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzahr, com.google.android.gms.internal.ads.zzcc
    public final void zza(zzby zzbyVar) {
        byte b;
        String str = this.zzf;
        switch (str.hashCode()) {
            case 82815:
                if (!str.equals("TAL")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 82878:
                if (!str.equals("TCM")) {
                    b = -1;
                } else {
                    b = Ascii.DLE;
                }
                break;
            case 82897:
                if (!str.equals("TDA")) {
                    b = -1;
                } else {
                    b = Ascii.FF;
                }
                break;
            case 83253:
                if (!str.equals("TP1")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 83254:
                if (!str.equals("TP2")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 83255:
                if (!str.equals("TP3")) {
                    b = -1;
                } else {
                    b = Ascii.DC2;
                }
                break;
            case 83341:
                if (!str.equals("TRK")) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case 83378:
                if (!str.equals("TT2")) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 83536:
                if (!str.equals("TXT")) {
                    b = -1;
                } else {
                    b = Ascii.DC4;
                }
                break;
            case 83552:
                if (!str.equals("TYE")) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case 2567331:
                if (!str.equals("TALB")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 2569357:
                if (!str.equals("TCOM")) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case 2569891:
                if (!str.equals("TDAT")) {
                    b = -1;
                } else {
                    b = Ascii.CR;
                }
                break;
            case 2570401:
                if (!str.equals("TDRC")) {
                    b = -1;
                } else {
                    b = Ascii.SO;
                }
                break;
            case 2570410:
                if (!str.equals("TDRL")) {
                    b = -1;
                } else {
                    b = Ascii.SI;
                }
                break;
            case 2571565:
                if (!str.equals("TEXT")) {
                    b = -1;
                } else {
                    b = Ascii.NAK;
                }
                break;
            case 2575251:
                if (!str.equals("TIT2")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 2581512:
                if (!str.equals("TPE1")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 2581513:
                if (!str.equals("TPE2")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 2581514:
                if (!str.equals("TPE3")) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case 2583398:
                if (!str.equals("TRCK")) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case 2590194:
                if (!str.equals("TYER")) {
                    b = -1;
                } else {
                    b = Ascii.VT;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
                zzbyVar.zzq((CharSequence) this.zzc.get(0));
                break;
            case 2:
            case 3:
                zzbyVar.zze((CharSequence) this.zzc.get(0));
                break;
            case 4:
            case 5:
                zzbyVar.zzc((CharSequence) this.zzc.get(0));
                break;
            case 6:
            case 7:
                zzbyVar.zzd((CharSequence) this.zzc.get(0));
                break;
            case 8:
            case 9:
                String str2 = (String) this.zzc.get(0);
                int i = zzgd.zza;
                String[] strArrSplit = str2.split("/", -1);
                try {
                    int i2 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    zzbyVar.zzs(Integer.valueOf(i2));
                    zzbyVar.zzr(numValueOf);
                } catch (NumberFormatException unused) {
                    return;
                }
                break;
            case 10:
            case 11:
                try {
                    zzbyVar.zzl(Integer.valueOf(Integer.parseInt((String) this.zzc.get(0))));
                } catch (NumberFormatException unused2) {
                    return;
                }
                break;
            case 12:
            case 13:
                try {
                    String str3 = (String) this.zzc.get(0);
                    int i3 = Integer.parseInt(str3.substring(2, 4));
                    int i4 = Integer.parseInt(str3.substring(0, 2));
                    zzbyVar.zzk(Integer.valueOf(i3));
                    zzbyVar.zzj(Integer.valueOf(i4));
                } catch (NumberFormatException | StringIndexOutOfBoundsException unused3) {
                    return;
                }
                break;
            case 14:
                List listZzb = zzb((String) this.zzc.get(0));
                int size = listZzb.size();
                if (size != 1) {
                    if (size != 2) {
                        if (size == 3) {
                            zzbyVar.zzj((Integer) listZzb.get(2));
                        }
                    }
                    zzbyVar.zzk((Integer) listZzb.get(1));
                }
                zzbyVar.zzl((Integer) listZzb.get(0));
                break;
            case 15:
                List listZzb2 = zzb((String) this.zzc.get(0));
                int size2 = listZzb2.size();
                if (size2 != 1) {
                    if (size2 != 2) {
                        if (size2 == 3) {
                            zzbyVar.zzm((Integer) listZzb2.get(2));
                        }
                    }
                    zzbyVar.zzn((Integer) listZzb2.get(1));
                }
                zzbyVar.zzo((Integer) listZzb2.get(0));
                break;
            case 16:
            case 17:
                zzbyVar.zzf((CharSequence) this.zzc.get(0));
                break;
            case 18:
            case 19:
                zzbyVar.zzg((CharSequence) this.zzc.get(0));
                break;
            case 20:
            case 21:
                zzbyVar.zzt((CharSequence) this.zzc.get(0));
                break;
        }
    }
}
