package com.google.android.gms.internal.play_billing;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.soloader.Elf64;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.android.billingclient:billing@@9.1.0 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhu<T> implements zzib<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzix.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzhr zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zziq zzl;
    private final zzgd zzm;

    private zzhu(int[] iArr, Object[] objArr, int i, int i2, zzhr zzhrVar, boolean z, int[] iArr2, int i3, int i4, zzhw zzhwVar, zzhe zzheVar, zziq zziqVar, zzgd zzgdVar, zzhn zzhnVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzgdVar != null && (zzhrVar instanceof zzgm)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zziqVar;
        this.zzm = zzgdVar;
        this.zzg = zzhrVar;
    }

    private final void zzA(Object obj, Object obj2, int i) {
        if (zzH(obj2, i)) {
            int iZzq = zzq(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzq;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzib zzibVarZzt = zzt(i);
            if (!zzH(obj, i)) {
                if (zzK(object)) {
                    Object objZze = zzibVarZzt.zze();
                    zzibVarZzt.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzC(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzK(object2)) {
                Object objZze2 = zzibVarZzt.zze();
                zzibVarZzt.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzibVarZzt.zzg(object2, object);
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzM(obj2, i2, i)) {
            int iZzq = zzq(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzq;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            zzib zzibVarZzt = zzt(i);
            if (!zzM(obj, i2, i)) {
                if (zzK(object)) {
                    Object objZze = zzibVarZzt.zze();
                    zzibVarZzt.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzD(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzK(object2)) {
                Object objZze2 = zzibVarZzt.zze();
                zzibVarZzt.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzibVarZzt.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, int i) {
        int iZzn = zzn(i);
        long j = 1048575 & iZzn;
        if (j == 1048575) {
            return;
        }
        zzix.zzn(obj, j, (1 << (iZzn >>> 20)) | zzix.zzc(obj, j));
    }

    private final void zzD(Object obj, int i, int i2) {
        zzix.zzn(obj, zzn(i2) & 1048575, i);
    }

    private final void zzE(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzq(i) & 1048575, obj2);
        zzC(obj, i);
    }

    private final void zzF(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzq(i2) & 1048575, obj2);
        zzD(obj, i, i2);
    }

    private final boolean zzG(Object obj, Object obj2, int i) {
        return zzH(obj, i) == zzH(obj2, i);
    }

    private final boolean zzH(Object obj, int i) {
        int iZzn = zzn(i);
        long j = iZzn & 1048575;
        if (j != 1048575) {
            return (zzix.zzc(obj, j) & (1 << (iZzn >>> 20))) != 0;
        }
        int iZzq = zzq(i);
        long j2 = iZzq & 1048575;
        switch (zzp(iZzq)) {
            case 0:
                return Double.doubleToRawLongBits(zzix.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzix.zzb(obj, j2)) != 0;
            case 2:
                return zzix.zzd(obj, j2) != 0;
            case 3:
                return zzix.zzd(obj, j2) != 0;
            case 4:
                return zzix.zzc(obj, j2) != 0;
            case 5:
                return zzix.zzd(obj, j2) != 0;
            case 6:
                return zzix.zzc(obj, j2) != 0;
            case 7:
                return zzix.zzt(obj, j2);
            case 8:
                Object objZzf = zzix.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzfp) {
                    return !zzfp.zza.equals(objZzf);
                }
                return zzN();
            case 9:
                return zzix.zzf(obj, j2) != null;
            case 10:
                return !zzfp.zza.equals(zzix.zzf(obj, j2));
            case 11:
                return zzix.zzc(obj, j2) != 0;
            case 12:
                return zzix.zzc(obj, j2) != 0;
            case 13:
                return zzix.zzc(obj, j2) != 0;
            case 14:
                return zzix.zzd(obj, j2) != 0;
            case 15:
                return zzix.zzc(obj, j2) != 0;
            case 16:
                return zzix.zzd(obj, j2) != 0;
            case 17:
                return zzix.zzf(obj, j2) != null;
            default:
                return zzN();
        }
    }

    private final boolean zzI(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzH(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzJ(Object obj, int i, zzib zzibVar) {
        return zzibVar.zzk(zzix.zzf(obj, i & 1048575));
    }

    private static boolean zzK(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgp) {
            return ((zzgp) obj).zzF();
        }
        return true;
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        long jZzn = zzn(i) & 1048575;
        return zzix.zzc(obj, jZzn) == zzix.zzc(obj2, jZzn);
    }

    private final boolean zzM(Object obj, int i, int i2) {
        return zzix.zzc(obj, (long) (zzn(i2) & 1048575)) == i;
    }

    private boolean zzN() {
        throw new IllegalArgumentException();
    }

    private static final int zzO(byte[] bArr, int i, int i2, zzjg zzjgVar, Class cls, zzfd zzfdVar) throws IOException {
        int i3;
        zzjg zzjgVar2 = zzjg.DOUBLE;
        switch (zzjgVar) {
            case DOUBLE:
                i3 = i + 8;
                zzfdVar.zzc = Double.valueOf(Double.longBitsToDouble(zzfe.zzp(bArr, i)));
                break;
            case FLOAT:
                i3 = i + 4;
                zzfdVar.zzc = Float.valueOf(Float.intBitsToFloat(zzfe.zzb(bArr, i)));
                break;
            case INT64:
            case UINT64:
                int iZzl = zzfe.zzl(bArr, i, zzfdVar);
                zzfdVar.zzc = Long.valueOf(zzfdVar.zzb);
                return iZzl;
            case INT32:
            case UINT32:
            case ENUM:
                int iZzi = zzfe.zzi(bArr, i, zzfdVar);
                zzfdVar.zzc = Integer.valueOf(zzfdVar.zza);
                return iZzi;
            case FIXED64:
            case SFIXED64:
                i3 = i + 8;
                zzfdVar.zzc = Long.valueOf(zzfe.zzp(bArr, i));
                break;
            case FIXED32:
            case SFIXED32:
                i3 = i + 4;
                zzfdVar.zzc = Integer.valueOf(zzfe.zzb(bArr, i));
                break;
            case BOOL:
                int iZzl2 = zzfe.zzl(bArr, i, zzfdVar);
                zzfdVar.zzc = Boolean.valueOf(zzfdVar.zzb != 0);
                return iZzl2;
            case STRING:
                return zzfe.zzg(bArr, i, zzfdVar);
            case GROUP:
            default:
                throw new RuntimeException("unsupported field type.");
            case MESSAGE:
                return zzfe.zzd(zzhy.zza().zzb(cls), bArr, i, i2, zzfdVar);
            case BYTES:
                return zzfe.zza(bArr, i, zzfdVar);
            case SINT32:
                int iZzi2 = zzfe.zzi(bArr, i, zzfdVar);
                zzfdVar.zzc = Integer.valueOf(zzft.zzb(zzfdVar.zza));
                return iZzi2;
            case SINT64:
                int iZzl3 = zzfe.zzl(bArr, i, zzfdVar);
                zzfdVar.zzc = Long.valueOf(zzft.zzc(zzfdVar.zzb));
                return iZzl3;
        }
        return i3;
    }

    private static final void zzP(int i, Object obj, zzji zzjiVar) throws IOException {
        if (obj instanceof String) {
            zzjiVar.zzH(i, (String) obj);
        } else {
            zzjiVar.zzd(i, (zzfp) obj);
        }
    }

    static zzir zzd(Object obj) {
        zzgp zzgpVar = (zzgp) obj;
        zzir zzirVar = zzgpVar.zzc;
        if (zzirVar != zzir.zzc()) {
            return zzirVar;
        }
        zzir zzirVarZzf = zzir.zzf();
        zzgpVar.zzc = zzirVarZzf;
        return zzirVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0258  */
    /* JADX WARN: Code duplicated, block: B:127:0x025b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0278  */
    /* JADX WARN: Code duplicated, block: B:131:0x027b  */
    /* JADX WARN: Code duplicated, block: B:171:0x033f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0392  */
    static zzhu zzl(Class cls, zzhp zzhpVar, zzhw zzhwVar, zzhe zzheVar, zziq zziqVar, zzgd zzgdVar, zzhn zzhnVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        Field fieldZzy;
        int i20;
        char cCharAt8;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldZzy2;
        int i26;
        Object obj2;
        Field fieldZzy3;
        int i27;
        char cCharAt9;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        Unsafe unsafe = zzb;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(zzhpVar instanceof zzia)) {
            throw null;
        }
        zzia zziaVar = (zzia) zzhpVar;
        String strZzd = zziaVar.zzd();
        int length = strZzd.length();
        int i31 = 0;
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (strZzd.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i34 = iCharAt3 & 8191;
            int i35 = 13;
            while (true) {
                i30 = i33 + 1;
                cCharAt12 = strZzd.charAt(i33);
                if (cCharAt12 < 55296) {
                    break;
                }
                i34 |= (cCharAt12 & 8191) << i35;
                i35 += 13;
                i33 = i30;
            }
            iCharAt3 = i34 | (cCharAt12 << i35);
            i33 = i30;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i5 = 0;
            i2 = 0;
            i4 = 0;
            iArr = zza;
            i3 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt4 = strZzd.charAt(i33);
            if (iCharAt4 >= 55296) {
                int i37 = iCharAt4 & 8191;
                int i38 = 13;
                while (true) {
                    i13 = i36 + 1;
                    cCharAt7 = strZzd.charAt(i36);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt7 & 8191) << i38;
                    i38 += 13;
                    i36 = i13;
                }
                iCharAt4 = i37 | (cCharAt7 << i38);
                i36 = i13;
            }
            int i39 = i36 + 1;
            int iCharAt5 = strZzd.charAt(i36);
            if (iCharAt5 >= 55296) {
                int i40 = iCharAt5 & 8191;
                int i41 = 13;
                while (true) {
                    i12 = i39 + 1;
                    cCharAt6 = strZzd.charAt(i39);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt6 & 8191) << i41;
                    i41 += 13;
                    i39 = i12;
                }
                iCharAt5 = i40 | (cCharAt6 << i41);
                i39 = i12;
            }
            int i42 = i39 + 1;
            int iCharAt6 = strZzd.charAt(i39);
            if (iCharAt6 >= 55296) {
                int i43 = iCharAt6 & 8191;
                int i44 = 13;
                while (true) {
                    i11 = i42 + 1;
                    cCharAt5 = strZzd.charAt(i42);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt5 & 8191) << i44;
                    i44 += 13;
                    i42 = i11;
                }
                iCharAt6 = i43 | (cCharAt5 << i44);
                i42 = i11;
            }
            int i45 = i42 + 1;
            int iCharAt7 = strZzd.charAt(i42);
            if (iCharAt7 >= 55296) {
                int i46 = iCharAt7 & 8191;
                int i47 = 13;
                while (true) {
                    i10 = i45 + 1;
                    cCharAt4 = strZzd.charAt(i45);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt4 & 8191) << i47;
                    i47 += 13;
                    i45 = i10;
                }
                iCharAt7 = i46 | (cCharAt4 << i47);
                i45 = i10;
            }
            int i48 = i45 + 1;
            iCharAt = strZzd.charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i9 = i48 + 1;
                    cCharAt3 = strZzd.charAt(i48);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt3 & 8191) << i50;
                    i50 += 13;
                    i48 = i9;
                }
                iCharAt = i49 | (cCharAt3 << i50);
                i48 = i9;
            }
            int i51 = i48 + 1;
            iCharAt2 = strZzd.charAt(i48);
            if (iCharAt2 >= 55296) {
                int i52 = iCharAt2 & 8191;
                int i53 = 13;
                while (true) {
                    i8 = i51 + 1;
                    cCharAt2 = strZzd.charAt(i51);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt2 & 8191) << i53;
                    i53 += 13;
                    i51 = i8;
                }
                iCharAt2 = i52 | (cCharAt2 << i53);
                i51 = i8;
            }
            int i54 = i51 + 1;
            if (strZzd.charAt(i51) >= 55296) {
                while (true) {
                    i7 = i54 + 1;
                    if (strZzd.charAt(i54) < 55296) {
                        break;
                    }
                    i54 = i7;
                }
                i54 = i7;
            }
            int i55 = i54 + 1;
            int iCharAt8 = strZzd.charAt(i54);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i6 = i55 + 1;
                    cCharAt = strZzd.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i55 = i6;
                }
                iCharAt8 = i56 | (cCharAt << i57);
                i55 = i6;
            }
            i2 = iCharAt4 + iCharAt4 + iCharAt5;
            i31 = iCharAt4;
            iArr = new int[iCharAt8 + iCharAt2 + iCharAt4];
            i3 = iCharAt6;
            i33 = i55;
            i4 = iCharAt8;
            i5 = iCharAt7;
        }
        Object[] objArrZze = zziaVar.zze();
        Class<?> cls2 = zziaVar.zza().getClass();
        int i58 = i4 + iCharAt2;
        int i59 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i59];
        int i60 = i4;
        int i61 = i58;
        int i62 = 0;
        int i63 = 0;
        while (i33 < length) {
            int i64 = i33 + 1;
            int iCharAt9 = strZzd.charAt(i33);
            if (iCharAt9 >= c) {
                int i65 = iCharAt9 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i29 = i66 + 1;
                    cCharAt11 = strZzd.charAt(i66);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i65 |= (cCharAt11 & 8191) << i67;
                    i67 += 13;
                    i66 = i29;
                }
                iCharAt9 = i65 | (cCharAt11 << i67);
                i14 = i29;
            } else {
                i14 = i64;
            }
            int i68 = i14 + 1;
            int iCharAt10 = strZzd.charAt(i14);
            if (iCharAt10 >= c) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i28 = i70 + 1;
                    cCharAt10 = strZzd.charAt(i70);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i69 |= (cCharAt10 & 8191) << i71;
                    i71 += 13;
                    i70 = i28;
                }
                iCharAt10 = i69 | (cCharAt10 << i71);
                i15 = i28;
            } else {
                i15 = i68;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr[i62] = i63;
                i62++;
            }
            int i72 = iCharAt10 & 255;
            int i73 = length;
            int i74 = iCharAt10 & 2048;
            int i75 = i62;
            if (i72 >= 51) {
                int i76 = i15 + 1;
                int iCharAt11 = strZzd.charAt(i15);
                if (iCharAt11 >= 55296) {
                    int i77 = iCharAt11 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i27 = i78 + 1;
                        cCharAt9 = strZzd.charAt(i78);
                        i16 = i5;
                        if (cCharAt9 < 55296) {
                            break;
                        }
                        i77 |= (cCharAt9 & 8191) << i79;
                        i79 += 13;
                        i78 = i27;
                        i5 = i16;
                    }
                    iCharAt11 = i77 | (cCharAt9 << i79);
                    i23 = i27;
                } else {
                    i16 = i5;
                    i23 = i76;
                }
                int i80 = i72 - 51;
                int i81 = i23;
                if (i80 == 9 || i80 == 17) {
                    i24 = i2 + 1;
                    int i82 = i63 / 3;
                    objArr[i82 + i82 + 1] = objArrZze[i2];
                } else {
                    if (i80 == 12) {
                        if (zziaVar.zzc() == 1 || i74 != 0) {
                            i24 = i2 + 1;
                            int i83 = i63 / 3;
                            objArr[i83 + i83 + 1] = objArrZze[i2];
                        } else {
                            i74 = 0;
                        }
                    }
                    i25 = iCharAt11 + iCharAt11;
                    obj = objArrZze[i25];
                    if (obj instanceof Field) {
                        fieldZzy2 = (Field) obj;
                    } else {
                        fieldZzy2 = zzy(cls2, (String) obj);
                        objArrZze[i25] = fieldZzy2;
                        iArr[i61] = i63;
                        i61++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzy2);
                    i26 = i25 + 1;
                    obj2 = objArrZze[i26];
                    int i84 = i74;
                    if (obj2 instanceof Field) {
                        fieldZzy3 = (Field) obj2;
                    } else {
                        fieldZzy3 = zzy(cls2, (String) obj2);
                        objArrZze[i26] = fieldZzy3;
                    }
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i74 = i84;
                    zziaVar = zziaVar;
                    i19 = 0;
                    int i85 = i2;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzy3);
                    i15 = i81;
                    i17 = i3;
                    i18 = i85;
                }
                i2 = i24;
                i25 = iCharAt11 + iCharAt11;
                obj = objArrZze[i25];
                if (obj instanceof Field) {
                    fieldZzy2 = (Field) obj;
                } else {
                    fieldZzy2 = zzy(cls2, (String) obj);
                    objArrZze[i25] = fieldZzy2;
                    iArr[i61] = i63;
                    i61++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzy2);
                i26 = i25 + 1;
                obj2 = objArrZze[i26];
                int i86 = i74;
                if (obj2 instanceof Field) {
                    fieldZzy3 = (Field) obj2;
                } else {
                    fieldZzy3 = zzy(cls2, (String) obj2);
                    objArrZze[i26] = fieldZzy3;
                }
                iObjectFieldOffset = iObjectFieldOffset4;
                i74 = i86;
                zziaVar = zziaVar;
                i19 = 0;
                int i87 = i2;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzy3);
                i15 = i81;
                i17 = i3;
                i18 = i87;
            } else {
                i16 = i5;
                int i88 = i2 + 1;
                Field fieldZzy4 = zzy(cls2, (String) objArrZze[i2]);
                i17 = i3;
                if (i72 == 9 || i72 == 17) {
                    int i89 = i63 / 3;
                    objArr[i89 + i89 + 1] = fieldZzy4.getType();
                } else {
                    if (i72 != 27) {
                        if (i72 == 49) {
                            i22 = i2 + 2;
                            i21 = 1;
                        } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                            zziaVar = zziaVar;
                            if (zziaVar.zzc() == 1 || i74 != 0) {
                                i22 = i2 + 2;
                                int i90 = i63 / 3;
                                objArr[i90 + i90 + 1] = objArrZze[i88];
                                i18 = i22;
                            } else {
                                i18 = i88;
                                i74 = 0;
                            }
                        } else if (i72 == 50) {
                            i18 = i2 + 2;
                            i60++;
                            iArr[i60] = i63;
                            int i91 = i63 / 3;
                            int i92 = i91 + i91;
                            objArr[i92] = objArrZze[i88];
                            if (i74 != 0) {
                                objArr[i92 + 1] = objArrZze[i18];
                                i18 = i2 + 3;
                            } else {
                                i74 = 0;
                            }
                            zziaVar = zziaVar;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt10 & 4096) != 0 || i72 > 17) {
                            i19 = 0;
                        } else {
                            int i93 = i15 + 1;
                            int iCharAt12 = strZzd.charAt(i15);
                            if (iCharAt12 >= 55296) {
                                int i94 = iCharAt12 & 8191;
                                int i95 = 13;
                                while (true) {
                                    i20 = i93 + 1;
                                    cCharAt8 = strZzd.charAt(i93);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i94 |= (cCharAt8 & 8191) << i95;
                                    i95 += 13;
                                    i93 = i20;
                                }
                                iCharAt12 = i94 | (cCharAt8 << i95);
                                i93 = i20;
                            }
                            int i96 = i31 + i31 + (iCharAt12 / 32);
                            Object obj3 = objArrZze[i96];
                            if (obj3 instanceof Field) {
                                fieldZzy = (Field) obj3;
                            } else {
                                fieldZzy = zzy(cls2, (String) obj3);
                                objArrZze[i96] = fieldZzy;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzy);
                            i19 = iCharAt12 % 32;
                            i15 = i93;
                            i74 = i74;
                        }
                    } else {
                        i21 = 1;
                        i22 = i2 + 2;
                    }
                    int i97 = i63 / 3;
                    objArr[i97 + i97 + i21] = objArrZze[i88];
                    i18 = i22;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt10 & 4096) != 0) {
                        i19 = 0;
                    } else {
                        i19 = 0;
                    }
                }
                i18 = i88;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & 4096) != 0) {
                    i19 = 0;
                } else {
                    i19 = 0;
                }
            }
            int i98 = i63 + 1;
            iArr2[i63] = iCharAt9;
            int i99 = i63 + 2;
            iArr2[i98] = (i74 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | ((iCharAt10 & 512) != 0 ? 536870912 : 0) | (i72 << 20) | iObjectFieldOffset;
            i63 += 3;
            iArr2[i99] = (i19 << 20) | iObjectFieldOffset2;
            i33 = i15;
            i2 = i18;
            length = i73;
            i62 = i75;
            i3 = i17;
            zziaVar = zziaVar;
            strZzd = strZzd;
            i5 = i16;
            c = 55296;
        }
        return new zzhu(iArr2, objArr, i3, i5, zziaVar.zza(), false, iArr, i4, i58, zzhwVar, zzheVar, zziqVar, zzgdVar, zzhnVar);
    }

    private static int zzm(Object obj, long j) {
        return ((Integer) zzix.zzf(obj, j)).intValue();
    }

    private final int zzn(int i) {
        return this.zzc[i + 2];
    }

    private final int zzo(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzp(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzq(int i) {
        return this.zzc[i + 1];
    }

    private static long zzr(Object obj, long j) {
        return ((Long) zzix.zzf(obj, j)).longValue();
    }

    private final zzgs zzs(int i) {
        int i2 = i / 3;
        return (zzgs) this.zzd[i2 + i2 + 1];
    }

    private final zzib zzt(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzib zzibVar = (zzib) objArr[i3];
        if (zzibVar != null) {
            return zzibVar;
        }
        zzib zzibVarZzb = zzhy.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzibVarZzb;
        return zzibVarZzb;
    }

    private final Object zzu(Object obj, int i, Object obj2, zziq zziqVar, Object obj3) {
        zzgs zzgsVarZzs;
        int i2 = this.zzc[i];
        Object objZzf = zzix.zzf(obj, zzq(i) & 1048575);
        if (objZzf == null || (zzgsVarZzs = zzs(i)) == null) {
            return obj2;
        }
        zzhk zzhkVarZzc = ((zzhl) zzv(i)).zzc();
        Iterator it = ((zzhm) objZzf).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzgsVarZzs.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = zzis.zza(obj3);
                }
                int iZzb = zzhl.zzb(zzhkVarZzc, entry.getKey(), entry.getValue());
                zzfp zzfpVar = zzfp.zza;
                byte[] bArr = new byte[iZzb];
                zzfu zzfuVar = new zzfu(bArr, 0, iZzb);
                try {
                    zzhl.zze(zzfuVar, zzhkVarZzc, entry.getKey(), entry.getValue());
                    ((zzir) obj2).zzj((i2 << 3) | 2, zzfl.zza(zzfuVar, bArr));
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    private final Object zzv(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzw(Object obj, int i) {
        zzib zzibVarZzt = zzt(i);
        int iZzq = zzq(i) & 1048575;
        if (!zzH(obj, i)) {
            return zzibVarZzt.zze();
        }
        Object object = zzb.getObject(obj, iZzq);
        if (zzK(object)) {
            return object;
        }
        Object objZze = zzibVarZzt.zze();
        if (object != null) {
            zzibVarZzt.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzx(Object obj, int i, int i2) {
        zzib zzibVarZzt = zzt(i2);
        if (!zzM(obj, i, i2)) {
            return zzibVarZzt.zze();
        }
        Object object = zzb.getObject(obj, zzq(i2) & 1048575);
        if (zzK(object)) {
            return object;
        }
        Object objZze = zzibVarZzt.zze();
        if (object != null) {
            zzibVarZzt.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzy(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e);
        }
    }

    private static void zzz(Object obj) {
        if (!zzK(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:203:0x0565  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v253, types: [int] */
    /* JADX WARN: Type inference failed for: r0v261 */
    /* JADX WARN: Type inference failed for: r0v263 */
    /* JADX WARN: Type inference failed for: r0v264 */
    /* JADX WARN: Type inference failed for: r0v265 */
    /* JADX WARN: Type inference failed for: r0v266 */
    /* JADX WARN: Type inference failed for: r0v267 */
    /* JADX WARN: Type inference failed for: r0v268 */
    /* JADX WARN: Type inference failed for: r0v269 */
    /* JADX WARN: Type inference failed for: r0v270 */
    /* JADX WARN: Type inference failed for: r0v271 */
    /* JADX WARN: Type inference failed for: r0v272 */
    /* JADX WARN: Type inference failed for: r0v273 */
    /* JADX WARN: Type inference failed for: r0v274 */
    /* JADX WARN: Type inference failed for: r0v275 */
    /* JADX WARN: Type inference failed for: r0v276 */
    /* JADX WARN: Type inference failed for: r0v277 */
    /* JADX WARN: Type inference failed for: r0v278 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v120, types: [int] */
    /* JADX WARN: Type inference failed for: r1v123, types: [int] */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v168 */
    /* JADX WARN: Type inference failed for: r1v169 */
    /* JADX WARN: Type inference failed for: r1v170 */
    /* JADX WARN: Type inference failed for: r1v80, types: [int] */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v35, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43, types: [int] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52, types: [int] */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81, types: [int] */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84, types: [int] */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v38, types: [int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v45, types: [int] */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v41, types: [int] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.play_billing.zzib
    public final int zza(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iZzy;
        int iZzy2;
        int iZzy3;
        int iZzz;
        int iZzy4;
        int iZzy5;
        int iZzb;
        int iZzy6;
        ?? Zzh;
        int size;
        int iZzy7;
        int iZzb2;
        int iZzy8;
        int iZzb3;
        int iZzy9;
        ?? Zzy;
        ?? Zzy2;
        ?? Zza;
        int iZzf;
        int iZzy10;
        int iZzy11;
        ?? r4;
        ?? r3;
        ?? r1;
        Unsafe unsafe = zzb;
        boolean z = false;
        int i2 = 1048575;
        ?? r2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iZza = i4 + ((zzgp) obj).zzc.zza();
                if (!this.zzh) {
                    return iZza;
                }
                zzii zziiVar = ((zzgm) obj).zzb.zza;
                int iZzc = zziiVar.zzc();
                int iZzc2 = 0;
                for (int i6 = 0; i6 < iZzc; i6++) {
                    Map.Entry entryZzg = zziiVar.zzg(i6);
                    iZzc2 += zzgh.zzc(((zzie) entryZzg).zza(), entryZzg.getValue());
                }
                for (Map.Entry entry : zziiVar.zzd()) {
                    iZzc2 += zzgh.zzc((zzgg) entry.getKey(), entry.getValue());
                }
                return iZza + iZzc2;
            }
            int iZzq = zzq(i3);
            int iZzp = zzp(iZzq);
            int i7 = iArr[i3];
            int i8 = iArr[i3 + 2];
            int i9 = i8 & i2;
            if (iZzp <= 17) {
                if (i9 != i5) {
                    r1 = i9 == i2 ? z : unsafe.getInt(obj, i9);
                    i5 = i9;
                }
                i = i5;
                r16 = r1;
                r5 = 1 << (i8 >>> 20);
            } else {
                r1 = r2;
                i = i5;
                r16 = r2 == true ? 1 : 0;
                r5 = z;
            }
            int i10 = iZzq & i2;
            if (iZzp >= zzgi.DOUBLE_LIST_PACKED.zza()) {
                zzgi.SINT64_LIST_PACKED.zza();
            }
            long j = i10;
            switch (iZzp) {
                case 0:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 1:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case 2:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(j2);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 3:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(j3);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 4:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(j4);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 5:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 6:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case 7:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy4 = zzfx.zzy(i7 << 3);
                        Zza = iZzy4 + 1;
                        i4 += Zza;
                    }
                    break;
                case 8:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzfp) {
                            iZzy5 = zzfx.zzy(i11);
                            iZzb = ((zzfp) object).zzd();
                            iZzy6 = zzfx.zzy(iZzb);
                        } else {
                            iZzy5 = zzfx.zzy(i11);
                            int i12 = zzjc.zza;
                            iZzb = zziz.zzb((String) object);
                            iZzy6 = zzfx.zzy(iZzb);
                        }
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case 9:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Object object2 = unsafe.getObject(obj, j);
                        zzib zzibVarZzt = zzt(i3);
                        int i13 = zzic.zza;
                        iZzy5 = zzfx.zzy(i7 << 3);
                        iZzb = ((zzfa) object2).zzi(zzibVarZzt);
                        iZzy6 = zzfx.zzy(iZzb);
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case 10:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        zzfp zzfpVar = (zzfp) unsafe.getObject(obj, j);
                        iZzy5 = zzfx.zzy(i7 << 3);
                        iZzb = zzfpVar.zzd();
                        iZzy6 = zzfx.zzy(iZzb);
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case 11:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i14 = unsafe.getInt(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzy(i14);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 12:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(j5);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 13:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case 14:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 15:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i15 = unsafe.getInt(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzy((i15 >> 31) ^ (i15 + i15));
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 16:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz((j6 >> 63) ^ (j6 + j6));
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 17:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zza = zzic.zza(i7, (zzhr) unsafe.getObject(obj, j), zzt(i3));
                        i4 += Zza;
                    }
                    break;
                case 18:
                    Zza = zzic.zze(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 19:
                    Zza = zzic.zzc(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i16 = zzic.zza;
                    if (list.size() == 0) {
                        Zzh = z;
                    } else {
                        Zzh = zzic.zzh(list) + (list.size() * zzfx.zzy(i7 << 3));
                    }
                    i4 += Zzh;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i17 = zzic.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzl(list2);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i18 = zzic.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzg(list3);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 23:
                    Zza = zzic.zze(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 24:
                    Zza = zzic.zzc(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i19 = zzic.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zza = z;
                    } else {
                        Zza = size2 * (zzfx.zzy(i7 << 3) + 1);
                    }
                    i4 += Zza;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i20 = zzic.zza;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zzh = z;
                    } else {
                        int iZzy12 = zzfx.zzy(i7 << 3) * size3;
                        if (r0 instanceof zzhd) {
                            zzhd zzhdVar = (zzhd) r0;
                            for (?? r6 = z; r6 < size3; r6++) {
                                Object objZza = zzhdVar.zza();
                                if (objZza instanceof zzfp) {
                                    Zzh = iZzy12;
                                    iZzb3 = ((zzfp) objZza).zzd();
                                    iZzy9 = zzfx.zzy(iZzb3);
                                } else {
                                    Zzh = iZzy12;
                                    int i21 = zzjc.zza;
                                    iZzb3 = zziz.zzb((String) objZza);
                                    iZzy9 = zzfx.zzy(iZzb3);
                                }
                                Zzh += iZzy9 + iZzb3;
                            }
                            Zzh = iZzy12;
                        } else {
                            for (?? r7 = z; r7 < size3; r7++) {
                                Object obj2 = r0.get(r7);
                                if (obj2 instanceof zzfp) {
                                    Zzh = iZzy12;
                                    iZzb2 = ((zzfp) obj2).zzd();
                                    iZzy8 = zzfx.zzy(iZzb2);
                                } else {
                                    Zzh = iZzy12;
                                    int i22 = zzjc.zza;
                                    iZzb2 = zziz.zzb((String) obj2);
                                    iZzy8 = zzfx.zzy(iZzb2);
                                }
                                Zzh += iZzy8 + iZzb2;
                            }
                            Zzh = iZzy12;
                        }
                    }
                    i4 += Zzh;
                    break;
                case 27:
                    ?? r8 = (List) unsafe.getObject(obj, j);
                    zzib zzibVarZzt2 = zzt(i3);
                    int i23 = zzic.zza;
                    int size4 = r8.size();
                    if (size4 == 0) {
                        Zzy = z;
                    } else {
                        int iZzy13 = zzfx.zzy(i7 << 3) * size4;
                        for (?? r9 = z; r9 < size4; r9++) {
                            Zzy = iZzy13;
                            int iZzi = ((zzfa) r8.get(r9)).zzi(zzibVarZzt2);
                            Zzy = (Zzy == true ? 1 : 0) + zzfx.zzy(iZzi) + iZzi;
                        }
                        Zzy = iZzy13;
                    }
                    i4 += Zzy;
                    break;
                case 28:
                    ?? r10 = (List) unsafe.getObject(obj, j);
                    int i24 = zzic.zza;
                    int size5 = r10.size();
                    if (size5 == 0) {
                        Zzy2 = z;
                    } else {
                        Zzy2 = size5 * zzfx.zzy(i7 << 3);
                        for (?? r11 = z; r11 < r10.size(); r11++) {
                            int iZzd = ((zzfp) r10.get(r11)).zzd();
                            Zzy2 += zzfx.zzy(iZzd) + iZzd;
                        }
                    }
                    i4 += Zzy2;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i25 = zzic.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzk(list5);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i26 = zzic.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzb(list6);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 31:
                    Zza = zzic.zzc(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 32:
                    Zza = zzic.zze(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i27 = zzic.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzi(list7);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i28 = zzic.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzj(list8);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 35:
                    iZzf = zzic.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 36:
                    iZzf = zzic.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 37:
                    iZzf = zzic.zzh((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 38:
                    iZzf = zzic.zzl((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 39:
                    iZzf = zzic.zzg((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 40:
                    iZzf = zzic.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 41:
                    iZzf = zzic.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i29 = zzic.zza;
                    iZzf = list9.size();
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 43:
                    iZzf = zzic.zzk((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 44:
                    iZzf = zzic.zzb((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 45:
                    iZzf = zzic.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 46:
                    iZzf = zzic.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 47:
                    iZzf = zzic.zzi((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 48:
                    iZzf = zzic.zzj((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    ?? r12 = (List) unsafe.getObject(obj, j);
                    zzib zzibVarZzt3 = zzt(i3);
                    int i30 = zzic.zza;
                    int size6 = r12.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        while (r3 < size6) {
                            r3 = z2;
                            int iZza2 = zzic.zza(i7, (zzhr) r12.get(r3), zzibVarZzt3);
                            r3++;
                            r4 = (r4 == true ? 1 : 0) + iZza2;
                        }
                        r3 = z2;
                    }
                    i4 += r4;
                    break;
                case 50:
                    zzhm zzhmVar = (zzhm) unsafe.getObject(obj, j);
                    zzhl zzhlVar = (zzhl) zzv(i3);
                    if (zzhmVar.isEmpty()) {
                        Zzh = z;
                    } else {
                        Zzh = z;
                        for (Map.Entry entry2 : zzhmVar.entrySet()) {
                            Zzh += zzhlVar.zza(i7, entry2.getKey(), entry2.getValue());
                        }
                    }
                    i4 += Zzh;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzM(obj, i7, i3)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case Elf64.Ehdr.E_EHSIZE /* 52 */:
                    if (zzM(obj, i7, i3)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case 53:
                    if (zzM(obj, i7, i3)) {
                        long jZzr = zzr(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(jZzr);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                    if (zzM(obj, i7, i3)) {
                        long jZzr2 = zzr(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(jZzr2);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 55:
                    if (zzM(obj, i7, i3)) {
                        long jZzm = zzm(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(jZzm);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 56:
                    if (zzM(obj, i7, i3)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 57:
                    if (zzM(obj, i7, i3)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                    if (zzM(obj, i7, i3)) {
                        iZzy4 = zzfx.zzy(i7 << 3);
                        Zza = iZzy4 + 1;
                        i4 += Zza;
                    }
                    break;
                case 59:
                    if (zzM(obj, i7, i3)) {
                        int i31 = i7 << 3;
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof zzfp) {
                            iZzy5 = zzfx.zzy(i31);
                            iZzb = ((zzfp) object3).zzd();
                            iZzy6 = zzfx.zzy(iZzb);
                        } else {
                            iZzy5 = zzfx.zzy(i31);
                            int i32 = zzjc.zza;
                            iZzb = zziz.zzb((String) object3);
                            iZzy6 = zzfx.zzy(iZzb);
                        }
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case 60:
                    if (zzM(obj, i7, i3)) {
                        Object object4 = unsafe.getObject(obj, j);
                        zzib zzibVarZzt4 = zzt(i3);
                        int i33 = zzic.zza;
                        iZzy5 = zzfx.zzy(i7 << 3);
                        iZzb = ((zzfa) object4).zzi(zzibVarZzt4);
                        iZzy6 = zzfx.zzy(iZzb);
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzM(obj, i7, i3)) {
                        zzfp zzfpVar2 = (zzfp) unsafe.getObject(obj, j);
                        iZzy5 = zzfx.zzy(i7 << 3);
                        iZzb = zzfpVar2.zzd();
                        iZzy6 = zzfx.zzy(iZzb);
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                    if (zzM(obj, i7, i3)) {
                        int iZzm = zzm(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzy(iZzm);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 63:
                    if (zzM(obj, i7, i3)) {
                        long jZzm2 = zzm(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(jZzm2);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 64:
                    if (zzM(obj, i7, i3)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzM(obj, i7, i3)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 66:
                    if (zzM(obj, i7, i3)) {
                        int iZzm2 = zzm(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzy((iZzm2 >> 31) ^ (iZzm2 + iZzm2));
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 67:
                    if (zzM(obj, i7, i3)) {
                        long jZzr3 = zzr(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz((jZzr3 >> 63) ^ (jZzr3 + jZzr3));
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 68:
                    if (zzM(obj, i7, i3)) {
                        Zza = zzic.zza(i7, (zzhr) unsafe.getObject(obj, j), zzt(i3));
                        i4 += Zza;
                    }
                    break;
            }
            i3 += 3;
            i5 = i;
            r2 = r16;
            z = false;
            i2 = 1048575;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int iHashCode = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzq = zzq(i3);
            int iZzp = zzp(iZzq);
            if (iZzp <= 50 || iZzp >= 69) {
                long j = iZzq & 1048575;
                int iHashCode2 = 37;
                switch (iZzp) {
                    case 0:
                        i = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzix.zza(obj, j));
                        byte[] bArr = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 1:
                        i = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzix.zzb(obj, j));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.zzd(obj, j);
                        byte[] bArr2 = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.zzd(obj, j);
                        byte[] bArr3 = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 4:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.zzd(obj, j);
                        byte[] bArr4 = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 6:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzgv.zza(zzix.zzt(obj, j));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 8:
                        i = iHashCode * 53;
                        iFloatToIntBits = ((String) zzix.zzf(obj, j)).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 9:
                        i2 = iHashCode * 53;
                        Object objZzf = zzix.zzf(obj, j);
                        if (objZzf != null) {
                            iHashCode2 = objZzf.hashCode();
                        }
                        iHashCode = i2 + iHashCode2;
                        break;
                    case 10:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzf(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 11:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 12:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 13:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.zzd(obj, j);
                        byte[] bArr5 = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 15:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.zzd(obj, j);
                        byte[] bArr6 = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 17:
                        i2 = iHashCode * 53;
                        Object objZzf2 = zzix.zzf(obj, j);
                        if (objZzf2 != null) {
                            iHashCode2 = objZzf2.hashCode();
                        }
                        iHashCode = i2 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzf(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 50:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzf(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                }
            }
        }
        int i4 = this.zzk;
        while (true) {
            int[] iArr = this.zzi;
            if (i4 >= iArr.length) {
                int iHashCode3 = (iHashCode * 53) + ((zzgp) obj).zzc.hashCode();
                return this.zzh ? (iHashCode3 * 53) + ((zzgm) obj).zzb.zza.hashCode() : iHashCode3;
            }
            int i5 = iArr[i4];
            if (!zzM(obj, 0, i5)) {
                iHashCode = (iHashCode * 53) + zzix.zzf(obj, zzq(i5) & 1048575).hashCode();
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x030c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0312  */
    /* JADX WARN: Code duplicated, block: B:121:0x0315  */
    /* JADX WARN: Code duplicated, block: B:129:0x0378  */
    /* JADX WARN: Code duplicated, block: B:130:0x0388  */
    /* JADX WARN: Code duplicated, block: B:133:0x038e  */
    /* JADX WARN: Code duplicated, block: B:135:0x039d  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:138:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:140:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:142:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:144:0x03d9 A[LOOP:4: B:143:0x03d7->B:144:0x03d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:153:0x0407 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0409  */
    /* JADX WARN: Code duplicated, block: B:156:0x041e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0428 A[LOOP:5: B:155:0x041c->B:158:0x0428, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x043c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0447  */
    /* JADX WARN: Code duplicated, block: B:163:0x044e  */
    /* JADX WARN: Code duplicated, block: B:165:0x045a  */
    /* JADX WARN: Code duplicated, block: B:167:0x045e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0461 A[LOOP:6: B:168:0x045f->B:169:0x0461, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:178:0x0484 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0486  */
    /* JADX WARN: Code duplicated, block: B:181:0x0499  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a1 A[LOOP:7: B:180:0x0497->B:183:0x04a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:188:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:189:0x04cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:193:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:195:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:197:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:199:0x050f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x0511  */
    /* JADX WARN: Code duplicated, block: B:202:0x051b  */
    /* JADX WARN: Code duplicated, block: B:206:0x0528  */
    /* JADX WARN: Code duplicated, block: B:207:0x0530  */
    /* JADX WARN: Code duplicated, block: B:210:0x0540  */
    /* JADX WARN: Code duplicated, block: B:213:0x0558  */
    /* JADX WARN: Code duplicated, block: B:218:0x0577  */
    /* JADX WARN: Code duplicated, block: B:220:0x0583  */
    /* JADX WARN: Code duplicated, block: B:222:0x058b  */
    /* JADX WARN: Code duplicated, block: B:224:0x058f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x0591  */
    /* JADX WARN: Code duplicated, block: B:226:0x0597  */
    /* JADX WARN: Code duplicated, block: B:229:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:231:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:233:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:235:0x05b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:248:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:250:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:251:0x061e  */
    /* JADX WARN: Code duplicated, block: B:253:0x062c  */
    /* JADX WARN: Code duplicated, block: B:255:0x063d  */
    /* JADX WARN: Code duplicated, block: B:257:0x0645  */
    /* JADX WARN: Code duplicated, block: B:259:0x064d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:260:0x064f  */
    /* JADX WARN: Code duplicated, block: B:261:0x0655  */
    /* JADX WARN: Code duplicated, block: B:264:0x0664  */
    /* JADX WARN: Code duplicated, block: B:266:0x066c  */
    /* JADX WARN: Code duplicated, block: B:268:0x0674 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:276:0x0696  */
    /* JADX WARN: Code duplicated, block: B:278:0x06a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:280:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:282:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:284:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:286:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:288:0x06cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:301:0x0705  */
    /* JADX WARN: Code duplicated, block: B:303:0x0708 A[PHI: r5 r6 r7 r8 r9 r10 r12 r14
      0x0708: PHI (r5v53 int) = (r5v31 int), (r5v32 int), (r5v33 int), (r5v40 int), (r5v56 int) binds: [B:462:0x09e8, B:438:0x096b, B:414:0x08f6, B:302:0x0707, B:134:0x039b] A[DONT_GENERATE, DONT_INLINE]
      0x0708: PHI (r6v32 int) = (r6v13 int), (r6v14 int), (r6v15 int), (r6v21 int), (r6v36 int) binds: [B:462:0x09e8, B:438:0x096b, B:414:0x08f6, B:302:0x0707, B:134:0x039b] A[DONT_GENERATE, DONT_INLINE]
      0x0708: PHI (r7v41 int) = (r7v13 int), (r7v14 int), (r7v15 int), (r7v21 int), (r7v45 int) binds: [B:462:0x09e8, B:438:0x096b, B:414:0x08f6, B:302:0x0707, B:134:0x039b] A[DONT_GENERATE, DONT_INLINE]
      0x0708: PHI (r8v64 int) = (r8v15 int), (r8v16 int), (r8v17 int), (r8v27 int), (r8v66 int) binds: [B:462:0x09e8, B:438:0x096b, B:414:0x08f6, B:302:0x0707, B:134:0x039b] A[DONT_GENERATE, DONT_INLINE]
      0x0708: PHI (r9v49 sun.misc.Unsafe) = 
      (r9v11 sun.misc.Unsafe)
      (r9v12 sun.misc.Unsafe)
      (r9v13 sun.misc.Unsafe)
      (r9v16 sun.misc.Unsafe)
      (r9v51 sun.misc.Unsafe)
     binds: [B:462:0x09e8, B:438:0x096b, B:414:0x08f6, B:302:0x0707, B:134:0x039b] A[DONT_GENERATE, DONT_INLINE]
      0x0708: PHI (r10v59 com.google.android.gms.internal.play_billing.zzfd) = 
      (r10v38 com.google.android.gms.internal.play_billing.zzfd)
      (r10v39 com.google.android.gms.internal.play_billing.zzfd)
      (r10v40 com.google.android.gms.internal.play_billing.zzfd)
      (r10v42 com.google.android.gms.internal.play_billing.zzfd)
      (r10v61 com.google.android.gms.internal.play_billing.zzfd)
     binds: [B:462:0x09e8, B:438:0x096b, B:414:0x08f6, B:302:0x0707, B:134:0x039b] A[DONT_GENERATE, DONT_INLINE]
      0x0708: PHI (r12v56 java.lang.String) = 
      (r12v18 java.lang.String)
      (r12v19 java.lang.String)
      (r12v20 java.lang.String)
      (r12v27 java.lang.String)
      (r12v60 java.lang.String)
     binds: [B:462:0x09e8, B:438:0x096b, B:414:0x08f6, B:302:0x0707, B:134:0x039b] A[DONT_GENERATE, DONT_INLINE]
      0x0708: PHI (r14v56 int) = (r14v37 int), (r14v38 int), (r14v39 int), (r14v46 int), (r14v61 int) binds: [B:462:0x09e8, B:438:0x096b, B:414:0x08f6, B:302:0x0707, B:134:0x039b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:304:0x0712  */
    /* JADX WARN: Code duplicated, block: B:306:0x0722  */
    /* JADX WARN: Code duplicated, block: B:308:0x072e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:310:0x0732  */
    /* JADX WARN: Code duplicated, block: B:312:0x0735  */
    /* JADX WARN: Code duplicated, block: B:314:0x073f  */
    /* JADX WARN: Code duplicated, block: B:315:0x0741  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:325:0x075d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:326:0x075f  */
    /* JADX WARN: Code duplicated, block: B:328:0x076d  */
    /* JADX WARN: Code duplicated, block: B:329:0x076f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:332:0x0776  */
    /* JADX WARN: Code duplicated, block: B:334:0x077e  */
    /* JADX WARN: Code duplicated, block: B:336:0x0788  */
    /* JADX WARN: Code duplicated, block: B:337:0x078a  */
    /* JADX WARN: Code duplicated, block: B:339:0x0790  */
    /* JADX WARN: Code duplicated, block: B:341:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:343:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:345:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:347:0x07be A[LOOP:15: B:346:0x07bc->B:347:0x07be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:356:0x07de  */
    /* JADX WARN: Code duplicated, block: B:358:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:360:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:362:0x07f8 A[LOOP:16: B:359:0x07ee->B:362:0x07f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:363:0x0802  */
    /* JADX WARN: Code duplicated, block: B:365:0x0812  */
    /* JADX WARN: Code duplicated, block: B:367:0x081e  */
    /* JADX WARN: Code duplicated, block: B:369:0x0822  */
    /* JADX WARN: Code duplicated, block: B:371:0x0830 A[LOOP:17: B:370:0x082e->B:371:0x0830, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:380:0x084f  */
    /* JADX WARN: Code duplicated, block: B:382:0x0852  */
    /* JADX WARN: Code duplicated, block: B:384:0x0861  */
    /* JADX WARN: Code duplicated, block: B:386:0x0869 A[LOOP:18: B:383:0x085f->B:386:0x0869, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:387:0x0873  */
    /* JADX WARN: Code duplicated, block: B:389:0x0883  */
    /* JADX WARN: Code duplicated, block: B:394:0x0896 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:395:0x0898  */
    /* JADX WARN: Code duplicated, block: B:397:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:399:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:401:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:403:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:405:0x08d7 A[LOOP:19: B:404:0x08d5->B:405:0x08d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:414:0x08f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:415:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:417:0x0907  */
    /* JADX WARN: Code duplicated, block: B:419:0x090f A[LOOP:20: B:416:0x0905->B:419:0x090f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:420:0x0919  */
    /* JADX WARN: Code duplicated, block: B:422:0x0928  */
    /* JADX WARN: Code duplicated, block: B:424:0x0934  */
    /* JADX WARN: Code duplicated, block: B:426:0x0938  */
    /* JADX WARN: Code duplicated, block: B:428:0x0946 A[LOOP:21: B:427:0x0944->B:428:0x0946, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:437:0x096a  */
    /* JADX WARN: Code duplicated, block: B:439:0x096d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0114  */
    /* JADX WARN: Code duplicated, block: B:441:0x0980  */
    /* JADX WARN: Code duplicated, block: B:443:0x0988 A[LOOP:22: B:440:0x097e->B:443:0x0988, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:444:0x0996  */
    /* JADX WARN: Code duplicated, block: B:446:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:448:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x0135  */
    /* JADX WARN: Code duplicated, block: B:450:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:452:0x09c3 A[LOOP:23: B:451:0x09c1->B:452:0x09c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:461:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:463:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:465:0x09fd  */
    /* JADX WARN: Code duplicated, block: B:467:0x0a05 A[LOOP:24: B:464:0x09fb->B:467:0x0a05, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:469:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:471:0x0a1d A[LOOP:3: B:468:0x0a13->B:471:0x0a1d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:480:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:482:0x0a82  */
    /* JADX WARN: Code duplicated, block: B:523:0x0ba5  */
    /* JADX WARN: Code duplicated, block: B:524:0x0bb2  */
    /* JADX WARN: Code duplicated, block: B:526:0x0bb5  */
    /* JADX WARN: Code duplicated, block: B:527:0x0bec  */
    /* JADX WARN: Code duplicated, block: B:528:0x0bfb  */
    /* JADX WARN: Code duplicated, block: B:530:0x0c0a  */
    /* JADX WARN: Code duplicated, block: B:531:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:532:0x0c2a  */
    /* JADX WARN: Code duplicated, block: B:534:0x0c3b  */
    /* JADX WARN: Code duplicated, block: B:535:0x0c50  */
    /* JADX WARN: Code duplicated, block: B:537:0x0c61  */
    /* JADX WARN: Code duplicated, block: B:543:0x0c81  */
    /* JADX WARN: Code duplicated, block: B:544:0x0c8c  */
    /* JADX WARN: Code duplicated, block: B:546:0x0c9e  */
    /* JADX WARN: Code duplicated, block: B:549:0x0caf  */
    /* JADX WARN: Code duplicated, block: B:551:0x0cc1  */
    /* JADX WARN: Code duplicated, block: B:552:0x0ce4 A[PHI: r0 r3 r4 r5 r6 r13 r14 r34
      0x0ce4: PHI (r0v221 int) = (r0v214 int), (r0v218 int), (r0v219 int), (r0v220 int), (r0v223 int) binds: [B:550:0x0cbf, B:545:0x0c9c, B:536:0x0c5f, B:533:0x0c39, B:531:0x0c26] A[DONT_GENERATE, DONT_INLINE]
      0x0ce4: PHI (r3v122 int) = (r3v116 int), (r3v119 int), (r3v120 int), (r3v121 int), (r3v124 int) binds: [B:550:0x0cbf, B:545:0x0c9c, B:536:0x0c5f, B:533:0x0c39, B:531:0x0c26] A[DONT_GENERATE, DONT_INLINE]
      0x0ce4: PHI (r4v94 java.lang.Object) = 
      (r4v89 java.lang.Object)
      (r4v91 java.lang.Object)
      (r4v92 java.lang.Object)
      (r4v93 java.lang.Object)
      (r4v96 java.lang.Object)
     binds: [B:550:0x0cbf, B:545:0x0c9c, B:536:0x0c5f, B:533:0x0c39, B:531:0x0c26] A[DONT_GENERATE, DONT_INLINE]
      0x0ce4: PHI (r5v88 int) = (r5v82 int), (r5v85 int), (r5v86 int), (r5v87 int), (r5v91 int) binds: [B:550:0x0cbf, B:545:0x0c9c, B:536:0x0c5f, B:533:0x0c39, B:531:0x0c26] A[DONT_GENERATE, DONT_INLINE]
      0x0ce4: PHI (r6v64 com.google.android.gms.internal.play_billing.zzfd) = 
      (r6v60 com.google.android.gms.internal.play_billing.zzfd)
      (r6v61 com.google.android.gms.internal.play_billing.zzfd)
      (r6v62 com.google.android.gms.internal.play_billing.zzfd)
      (r6v63 com.google.android.gms.internal.play_billing.zzfd)
      (r6v66 com.google.android.gms.internal.play_billing.zzfd)
     binds: [B:550:0x0cbf, B:545:0x0c9c, B:536:0x0c5f, B:533:0x0c39, B:531:0x0c26] A[DONT_GENERATE, DONT_INLINE]
      0x0ce4: PHI (r13v45 int) = (r13v41 int), (r13v42 int), (r13v43 int), (r13v44 int), (r13v47 int) binds: [B:550:0x0cbf, B:545:0x0c9c, B:536:0x0c5f, B:533:0x0c39, B:531:0x0c26] A[DONT_GENERATE, DONT_INLINE]
      0x0ce4: PHI (r14v78 sun.misc.Unsafe) = 
      (r14v74 sun.misc.Unsafe)
      (r14v75 sun.misc.Unsafe)
      (r14v76 sun.misc.Unsafe)
      (r14v77 sun.misc.Unsafe)
      (r14v80 sun.misc.Unsafe)
     binds: [B:550:0x0cbf, B:545:0x0c9c, B:536:0x0c5f, B:533:0x0c39, B:531:0x0c26] A[DONT_GENERATE, DONT_INLINE]
      0x0ce4: PHI (r34v22 java.lang.String) = 
      (r34v18 java.lang.String)
      (r34v19 java.lang.String)
      (r34v20 java.lang.String)
      (r34v21 java.lang.String)
      (r34v24 java.lang.String)
     binds: [B:550:0x0cbf, B:545:0x0c9c, B:536:0x0c5f, B:533:0x0c39, B:531:0x0c26] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:553:0x0ce9  */
    /* JADX WARN: Code duplicated, block: B:555:0x0cf7  */
    /* JADX WARN: Code duplicated, block: B:557:0x0cff  */
    /* JADX WARN: Code duplicated, block: B:558:0x0d03  */
    /* JADX WARN: Code duplicated, block: B:567:0x0d26  */
    /* JADX WARN: Code duplicated, block: B:569:0x0d33  */
    /* JADX WARN: Code duplicated, block: B:571:0x0d3f  */
    /* JADX WARN: Code duplicated, block: B:572:0x0d42  */
    /* JADX WARN: Code duplicated, block: B:574:0x0d50  */
    /* JADX WARN: Code duplicated, block: B:576:0x0d5e  */
    /* JADX WARN: Code duplicated, block: B:577:0x0d70  */
    /* JADX WARN: Code duplicated, block: B:579:0x0d7e  */
    /* JADX WARN: Code duplicated, block: B:57:0x018b  */
    /* JADX WARN: Code duplicated, block: B:580:0x0d90  */
    /* JADX WARN: Code duplicated, block: B:582:0x0d9d  */
    /* JADX WARN: Code duplicated, block: B:583:0x0daf  */
    /* JADX WARN: Code duplicated, block: B:585:0x0dbc  */
    /* JADX WARN: Code duplicated, block: B:587:0x0dd1  */
    /* JADX WARN: Code duplicated, block: B:589:0x0ddf  */
    /* JADX WARN: Code duplicated, block: B:590:0x0df4  */
    /* JADX WARN: Code duplicated, block: B:592:0x0e02  */
    /* JADX WARN: Code duplicated, block: B:593:0x0e17 A[PHI: r0 r3 r5 r6 r13 r14 r20 r34
      0x0e17: PHI (r0v232 int) = 
      (r0v204 int)
      (r0v205 int)
      (r0v206 int)
      (r0v207 int)
      (r0v208 int)
      (r0v209 int)
      (r0v211 int)
      (r0v212 int)
      (r0v221 int)
      (r0v226 int)
      (r0v233 int)
     binds: [B:591:0x0e00, B:588:0x0ddd, B:584:0x0dba, B:581:0x0d9b, B:578:0x0d7c, B:575:0x0d5c, B:568:0x0d31, B:554:0x0cf5, B:552:0x0ce4, B:527:0x0bec, B:523:0x0ba5] A[DONT_GENERATE, DONT_INLINE]
      0x0e17: PHI (r3v129 int) = 
      (r3v107 int)
      (r3v108 int)
      (r3v109 int)
      (r3v110 int)
      (r3v111 int)
      (r3v112 int)
      (r3v114 int)
      (r3v115 int)
      (r3v122 int)
      (r3v126 int)
      (r3v130 int)
     binds: [B:591:0x0e00, B:588:0x0ddd, B:584:0x0dba, B:581:0x0d9b, B:578:0x0d7c, B:575:0x0d5c, B:568:0x0d31, B:554:0x0cf5, B:552:0x0ce4, B:527:0x0bec, B:523:0x0ba5] A[DONT_GENERATE, DONT_INLINE]
      0x0e17: PHI (r5v97 java.lang.Object) = 
      (r5v73 java.lang.Object)
      (r5v74 java.lang.Object)
      (r5v75 java.lang.Object)
      (r5v76 java.lang.Object)
      (r5v77 java.lang.Object)
      (r5v78 java.lang.Object)
      (r5v80 java.lang.Object)
      (r5v81 java.lang.Object)
      (r5v89 java.lang.Object)
      (r5v93 java.lang.Object)
      (r5v98 java.lang.Object)
     binds: [B:591:0x0e00, B:588:0x0ddd, B:584:0x0dba, B:581:0x0d9b, B:578:0x0d7c, B:575:0x0d5c, B:568:0x0d31, B:554:0x0cf5, B:552:0x0ce4, B:527:0x0bec, B:523:0x0ba5] A[DONT_GENERATE, DONT_INLINE]
      0x0e17: PHI (r6v73 com.google.android.gms.internal.play_billing.zzfd) = 
      (r6v51 com.google.android.gms.internal.play_billing.zzfd)
      (r6v52 com.google.android.gms.internal.play_billing.zzfd)
      (r6v53 com.google.android.gms.internal.play_billing.zzfd)
      (r6v54 com.google.android.gms.internal.play_billing.zzfd)
      (r6v55 com.google.android.gms.internal.play_billing.zzfd)
      (r6v56 com.google.android.gms.internal.play_billing.zzfd)
      (r6v58 com.google.android.gms.internal.play_billing.zzfd)
      (r6v59 com.google.android.gms.internal.play_billing.zzfd)
      (r6v64 com.google.android.gms.internal.play_billing.zzfd)
      (r6v68 com.google.android.gms.internal.play_billing.zzfd)
      (r6v74 com.google.android.gms.internal.play_billing.zzfd)
     binds: [B:591:0x0e00, B:588:0x0ddd, B:584:0x0dba, B:581:0x0d9b, B:578:0x0d7c, B:575:0x0d5c, B:568:0x0d31, B:554:0x0cf5, B:552:0x0ce4, B:527:0x0bec, B:523:0x0ba5] A[DONT_GENERATE, DONT_INLINE]
      0x0e17: PHI (r13v54 int) = 
      (r13v32 int)
      (r13v33 int)
      (r13v34 int)
      (r13v35 int)
      (r13v36 int)
      (r13v37 int)
      (r13v39 int)
      (r13v40 int)
      (r13v45 int)
      (r13v49 int)
      (r13v55 int)
     binds: [B:591:0x0e00, B:588:0x0ddd, B:584:0x0dba, B:581:0x0d9b, B:578:0x0d7c, B:575:0x0d5c, B:568:0x0d31, B:554:0x0cf5, B:552:0x0ce4, B:527:0x0bec, B:523:0x0ba5] A[DONT_GENERATE, DONT_INLINE]
      0x0e17: PHI (r14v88 sun.misc.Unsafe) = 
      (r14v65 sun.misc.Unsafe)
      (r14v66 sun.misc.Unsafe)
      (r14v67 sun.misc.Unsafe)
      (r14v68 sun.misc.Unsafe)
      (r14v69 sun.misc.Unsafe)
      (r14v70 sun.misc.Unsafe)
      (r14v72 sun.misc.Unsafe)
      (r14v73 sun.misc.Unsafe)
      (r14v78 sun.misc.Unsafe)
      (r14v83 sun.misc.Unsafe)
      (r14v89 sun.misc.Unsafe)
     binds: [B:591:0x0e00, B:588:0x0ddd, B:584:0x0dba, B:581:0x0d9b, B:578:0x0d7c, B:575:0x0d5c, B:568:0x0d31, B:554:0x0cf5, B:552:0x0ce4, B:527:0x0bec, B:523:0x0ba5] A[DONT_GENERATE, DONT_INLINE]
      0x0e17: PHI (r20v27 int) = 
      (r20v20 int)
      (r20v20 int)
      (r20v20 int)
      (r20v20 int)
      (r20v20 int)
      (r20v20 int)
      (r20v20 int)
      (r20v20 int)
      (r20v22 int)
      (r20v20 int)
      (r20v20 int)
     binds: [B:591:0x0e00, B:588:0x0ddd, B:584:0x0dba, B:581:0x0d9b, B:578:0x0d7c, B:575:0x0d5c, B:568:0x0d31, B:554:0x0cf5, B:552:0x0ce4, B:527:0x0bec, B:523:0x0ba5] A[DONT_GENERATE, DONT_INLINE]
      0x0e17: PHI (r34v29 java.lang.String) = 
      (r34v9 java.lang.String)
      (r34v10 java.lang.String)
      (r34v11 java.lang.String)
      (r34v12 java.lang.String)
      (r34v13 java.lang.String)
      (r34v14 java.lang.String)
      (r34v16 java.lang.String)
      (r34v17 java.lang.String)
      (r34v22 java.lang.String)
      (r34v26 java.lang.String)
      (r34v30 java.lang.String)
     binds: [B:591:0x0e00, B:588:0x0ddd, B:584:0x0dba, B:581:0x0d9b, B:578:0x0d7c, B:575:0x0d5c, B:568:0x0d31, B:554:0x0cf5, B:552:0x0ce4, B:527:0x0bec, B:523:0x0ba5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:602:0x0e4a  */
    /* JADX WARN: Code duplicated, block: B:604:0x0e54  */
    /* JADX WARN: Code duplicated, block: B:606:0x0e5e  */
    /* JADX WARN: Code duplicated, block: B:609:0x0e76  */
    /* JADX WARN: Code duplicated, block: B:636:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x0233 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x0297 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x02af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x0401 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x03fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x047e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x0472 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x05dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x05d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x05cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x05c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x0690 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x0685 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:660:0x06ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x06f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x06f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x06e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x0757 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:0x0751 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x074b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:0x07d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x07d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x07cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x0849 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x0843 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:0x083d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:0x08f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:0x08ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x08e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x0964 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:0x095e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:0x0958 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x09e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:0x09db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:0x09d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x0a33 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:0x0e1a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x0e71 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x01db  */
    /* JADX WARN: Code duplicated, block: B:700:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x026a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:0x028e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:708:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:710:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:716:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:720:0x0351 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:721:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:722:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:723:0x0a52 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:724:0x0a44 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:725:0x0b90 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:726:0x0b7a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:0x0e30 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:730:0x0a6b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:0x0a31 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:746:0x0438 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:747:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:750:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:755:0x0550 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:757:0x053a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:760:0x05d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:761:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:762:0x05b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:768:0x068b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:769:0x067a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:770:0x0676 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:775:0x06d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:777:0x0887 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:778:0x06d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:787:0x0887 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:792:0x0887 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:794:0x0887 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:798:0x088c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:801:0x088c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:804:0x088c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0222  */
    /* JADX WARN: Code duplicated, block: B:85:0x0224  */
    /* JADX WARN: Code duplicated, block: B:92:0x0248  */
    /* JADX WARN: Code duplicated, block: B:98:0x0272  */
    final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzfd zzfdVar) throws IOException {
        Object obj2;
        String str;
        Unsafe unsafe;
        zzhu<T> zzhuVar;
        int i4;
        int i5;
        int iZzj;
        int i6;
        int i7;
        int iZzo;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        zzfd zzfdVar2;
        int i13;
        int i14;
        zzgc zzgcVar;
        zzhr zzhrVar;
        int i15;
        int[] iArr;
        int i16;
        boolean z;
        int iZzp;
        String str2;
        long j;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        byte b;
        int i23;
        int iZzl;
        boolean z2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        zzfd zzfdVar3;
        int i30;
        int i31;
        Unsafe unsafe2;
        Unsafe unsafe3;
        int i32;
        int i33;
        String str3;
        int i34;
        zzgu zzguVarZzd;
        int size;
        int i35;
        int i36;
        long j2;
        zzgu zzguVarZzd2;
        zzgu zzguVar;
        int i37;
        int i38;
        String str4;
        int i39;
        int i40;
        zzfd zzfdVar4;
        int i41;
        zzfz zzfzVar;
        int iZzi;
        zzfz zzfzVar2;
        int i42;
        int i43;
        zzgj zzgjVar;
        int iZzi2;
        zzgj zzgjVar2;
        int i44;
        int i45;
        zzhj zzhjVar;
        int iZzi3;
        zzhj zzhjVar2;
        int i46;
        int i47;
        Unsafe unsafe4;
        zzfd zzfdVar5;
        int i48;
        int i49;
        int iZzf;
        zzhj zzhjVar3;
        int iZzi4;
        zzhj zzhjVar4;
        int i50;
        int i51;
        zzgq zzgqVar;
        int iZzi5;
        zzgq zzgqVar2;
        int i52;
        int i53;
        zzff zzffVar;
        boolean z3;
        int iZzi6;
        boolean z4;
        zzff zzffVar2;
        int i54;
        int i55;
        boolean z5;
        int i56;
        int i57;
        int iZzi7;
        int i58;
        int i59;
        int iZzi8;
        int i60;
        Object obj3;
        int iZzi9;
        int i61;
        Unsafe unsafe5;
        int i62;
        int i63;
        int iZzi10;
        int i64;
        int i65;
        int iZzk;
        zzgs zzgsVarZzs;
        zziq zziqVar;
        int i66;
        int i67;
        Iterator it;
        Object objZzn;
        int iIntValue;
        int size2;
        Object objZzn2;
        int i68;
        int i69;
        int iIntValue2;
        zzgq zzgqVar3;
        int iZzi11;
        int iZzi12;
        zzgq zzgqVar4;
        int i70;
        int i71;
        zzhj zzhjVar5;
        int iZzi13;
        zzhj zzhjVar6;
        int iZzi14;
        int i72;
        int i73;
        int i74;
        zzib zzibVarZzt;
        int iZzi15;
        Unsafe unsafe6;
        boolean z6;
        Object object;
        int i75;
        boolean z7;
        boolean z8;
        Unsafe unsafe7;
        Object obj4;
        boolean z9;
        boolean z10;
        int i76;
        long j3;
        int i77;
        int iZzi16;
        int iZzl2;
        boolean z11;
        int i78;
        int i79;
        int i80;
        Object obj5;
        int i81;
        int i82;
        zzgs zzgsVarZzs2;
        int i83;
        zzhu<T> zzhuVar2 = this;
        Object obj6 = obj;
        i2 = i2;
        zzfd zzfdVar6 = zzfdVar;
        zzz(obj);
        Unsafe unsafe8 = zzb;
        int i84 = 0;
        int iZzh = i;
        int i85 = 0;
        int i86 = 0;
        int i87 = 0;
        int i88 = -1;
        int i89 = 1048575;
        while (true) {
            if (iZzh < i2) {
                int i90 = iZzh + 1;
                int i91 = bArr[iZzh];
                if (i91 < 0) {
                    iZzj = zzfe.zzj(i91, bArr, i90, zzfdVar6);
                    i86 = zzfdVar6.zza;
                } else {
                    i86 = i91;
                    iZzj = i90;
                }
                int i92 = (i86 == true ? 1 : 0) >>> 3;
                if (i92 > i88) {
                    iZzo = (i92 < zzhuVar2.zze || i92 > zzhuVar2.zzf) ? -1 : zzhuVar2.zzo(i92, i85 / 3);
                } else {
                    if (i92 < zzhuVar2.zze || i92 > zzhuVar2.zzf) {
                        i6 = -1;
                        i7 = -1;
                    } else {
                        iZzo = zzhuVar2.zzo(i92, i84);
                    }
                    if (i7 == i6) {
                        i15 = (i86 == true ? 1 : 0) & 7;
                        iArr = zzhuVar2.zzc;
                        i16 = iArr[i7 + 1];
                        z = i86 == true ? 1 : 0;
                        iZzp = zzp(i16);
                        str2 = "Failed to parse the message.";
                        j = i16 & 1048575;
                        if (iZzp <= 17) {
                            int i93 = iArr[i7 + 2];
                            i17 = 1 << (i93 >>> 20);
                            i18 = 1048575;
                            i19 = i93 & 1048575;
                            if (i19 != i89) {
                                if (i89 != 1048575) {
                                    unsafe8.putInt(obj6, i89, i87);
                                    i28 = i19;
                                    i18 = 1048575;
                                } else {
                                    i28 = i19;
                                }
                                if (i28 == i18) {
                                    i29 = 0;
                                } else {
                                    i29 = unsafe8.getInt(obj6, i28);
                                }
                                i10 = i28;
                                i87 = i29;
                            } else {
                                i10 = i89;
                            }
                            switch (iZzp) {
                                case 0:
                                    i20 = iZzj;
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 1) {
                                        iZzh = i20 + 8;
                                        i87 |= i17;
                                        zzix.zzl(obj6, j, Double.longBitsToDouble(zzfe.zzp(bArr, i20)));
                                        i85 = i21;
                                        i86 = i22;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                    } else {
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                case 1:
                                    i20 = iZzj;
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 5) {
                                        iZzh = i20 + 4;
                                        i87 |= i17;
                                        zzix.zzm(obj6, j, Float.intBitsToFloat(zzfe.zzb(bArr, i20)));
                                        i85 = i21;
                                        i86 = i22;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                    } else {
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i20 = iZzj;
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 0) {
                                        i23 = i17 | i87;
                                        iZzl = zzfe.zzl(bArr, i20, zzfdVar6);
                                        unsafe8.putLong(obj, j, zzfdVar6.zzb);
                                        i85 = i21;
                                        i86 = i22;
                                        i87 = i23;
                                        iZzh = iZzl;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                        i2 = i2;
                                    }
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                    break;
                                case 4:
                                case 11:
                                    i20 = iZzj;
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 0) {
                                        i87 |= i17;
                                        iZzh = zzfe.zzi(bArr, i20, zzfdVar6);
                                        unsafe8.putInt(obj6, j, zzfdVar6.zza);
                                        i85 = i21;
                                        i86 = i22;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                    } else {
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i20 = iZzj;
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 1) {
                                        iZzl = i20 + 8;
                                        i23 = i17 | i87;
                                        unsafe8.putLong(obj, j, zzfe.zzp(bArr, i20));
                                        i85 = i21;
                                        i86 = i22;
                                        i87 = i23;
                                        iZzh = iZzl;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                        i2 = i2;
                                    }
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                    break;
                                case 6:
                                case 13:
                                    i20 = iZzj;
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 5) {
                                        iZzh = i20 + 4;
                                        i87 |= i17;
                                        unsafe8.putInt(obj6, j, zzfe.zzb(bArr, i20));
                                        i85 = i21;
                                        i86 = i22;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                    } else {
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                case 7:
                                    i20 = iZzj;
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 0) {
                                        i87 |= i17;
                                        iZzh = zzfe.zzl(bArr, i20, zzfdVar6);
                                        if (zzfdVar6.zzb != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        zzix.zzk(obj6, j, z2);
                                        i85 = i21;
                                        i86 = i22;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                    } else {
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                case 8:
                                    i20 = iZzj;
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 2) {
                                        if ((i16 & 536870912) != 0) {
                                            i87 |= i17;
                                            iZzh = zzfe.zzg(bArr, i20, zzfdVar6);
                                        } else {
                                            iZzh = zzfe.zzi(bArr, i20, zzfdVar6);
                                            i24 = zzfdVar6.zza;
                                            if (i24 >= 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i94 = i87 | i17;
                                            if (i24 == 0) {
                                                zzfdVar6.zzc = "";
                                            } else {
                                                zzfdVar6.zzc = new String(bArr, iZzh, i24, StandardCharsets.UTF_8);
                                                iZzh += i24;
                                            }
                                            i87 = i94;
                                        }
                                        unsafe8.putObject(obj6, j, zzfdVar6.zzc);
                                        i85 = i21;
                                        i86 = i22;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                    } else {
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                case 9:
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 2) {
                                        Object objZzw = zzhuVar2.zzw(obj6, i21);
                                        iZzh = zzfe.zzn(objZzw, zzhuVar2.zzt(i21), bArr, iZzj, i2, zzfdVar);
                                        zzhuVar2.zzE(obj6, i21, objZzw);
                                        i87 |= i17;
                                        i85 = i21;
                                        i86 = i22;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                    } else {
                                        i20 = iZzj;
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                case 10:
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 2) {
                                        i87 |= i17;
                                        iZzh = zzfe.zza(bArr, iZzj, zzfdVar6);
                                        unsafe8.putObject(obj6, j, zzfdVar6.zzc);
                                        i85 = i21;
                                        i86 = i22;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                    } else {
                                        i20 = iZzj;
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                case 12:
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 0) {
                                        iZzh = zzfe.zzi(bArr, iZzj, zzfdVar6);
                                        i25 = zzfdVar6.zza;
                                        zzgs zzgsVarZzs3 = zzhuVar2.zzs(i21);
                                        if ((i16 & Integer.MIN_VALUE) != 0 || zzgsVarZzs3 == null || zzgsVarZzs3.zza(i25)) {
                                            i87 |= i17;
                                            unsafe8.putInt(obj6, j, i25);
                                        } else {
                                            zzd(obj).zzj(i22 == true ? 1 : 0, Long.valueOf(i25));
                                        }
                                        i85 = i21;
                                        i86 = i22;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                    } else {
                                        i20 = iZzj;
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                case 15:
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 0) {
                                        i87 |= i17;
                                        iZzh = zzfe.zzi(bArr, iZzj, zzfdVar6);
                                        unsafe8.putInt(obj6, j, zzft.zzb(zzfdVar6.zza));
                                        i85 = i21;
                                        i86 = i22;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                    } else {
                                        i20 = iZzj;
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                case 16:
                                    if (i15 == 0) {
                                        int iZzl3 = zzfe.zzl(bArr, iZzj, zzfdVar6);
                                        unsafe8.putLong(obj, j, zzft.zzc(zzfdVar6.zzb));
                                        iZzh = iZzl3;
                                        i87 |= i17;
                                        i86 = z ? 1 : 0;
                                        i85 = i7;
                                        i88 = i92;
                                        i89 = i10;
                                        i84 = 0;
                                        i2 = i2;
                                    } else {
                                        i20 = iZzj;
                                        i27 = z ? 1 : 0;
                                        i12 = 0;
                                        i26 = i7;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                                default:
                                    i20 = iZzj;
                                    i21 = i7;
                                    i22 = z ? 1 : 0;
                                    b = -1;
                                    if (i15 == 3) {
                                        int i95 = i87 | i17;
                                        Object objZzw2 = zzhuVar2.zzw(obj6, i21);
                                        int iZzm = zzfe.zzm(objZzw2, zzhuVar2.zzt(i21), bArr, i20, i2, (i92 << 3) | 4, zzfdVar);
                                        zzhuVar2.zzE(obj6, i21, objZzw2);
                                        i2 = i2;
                                        unsafe8 = unsafe8;
                                        zzfdVar6 = zzfdVar6;
                                        iZzh = iZzm;
                                        i84 = 0;
                                        i89 = i10;
                                        i86 = i22 == true ? 1 : 0;
                                        i88 = i92;
                                        i85 = i21;
                                        i87 = i95;
                                    } else {
                                        i26 = i21;
                                        i27 = i22;
                                        i12 = 0;
                                        unsafe = unsafe8;
                                        i11 = i92;
                                        i8 = i20;
                                        i13 = i26;
                                        zzfdVar2 = zzfdVar6;
                                        obj = obj6;
                                        i9 = i87;
                                        str = str2;
                                        i86 = i27;
                                    }
                                    break;
                            }
                        } else {
                            i9 = i87;
                            i10 = i89;
                            zzfdVar3 = zzfdVar6;
                            i12 = 0;
                            i30 = iZzj;
                            i31 = i7;
                            unsafe2 = unsafe8;
                            if (iZzp == 27) {
                                i33 = i30;
                                i13 = i31;
                                if (iZzp <= 49) {
                                    i36 = z ? 1 : 0;
                                    j2 = i16;
                                    zzguVarZzd2 = (zzgu) unsafe2.getObject(obj6, j);
                                    if (!zzguVarZzd2.zzc()) {
                                        int size3 = zzguVarZzd2.size();
                                        zzguVarZzd2 = zzguVarZzd2.zzd(size3 + size3);
                                        unsafe2.putObject(obj6, j, zzguVarZzd2);
                                    }
                                    zzguVar = zzguVarZzd2;
                                    switch (iZzp) {
                                        case 18:
                                        case 35:
                                            i37 = i2;
                                            unsafe2 = unsafe2;
                                            i38 = i33;
                                            str4 = str2;
                                            i39 = i36 == true ? 1 : 0;
                                            i40 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            i41 = i13;
                                            if (i15 == 2) {
                                                if (i15 == 1) {
                                                    iZzh = i38 + 8;
                                                    int i96 = zzfe.zza;
                                                    zzfzVar = (zzfz) zzguVar;
                                                    zzfzVar.zzf(Double.longBitsToDouble(zzfe.zzp(bArr, i38)));
                                                    while (iZzh < i37) {
                                                        iZzi = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                        if (i39 == zzfdVar4.zza) {
                                                            zzfzVar.zzf(Double.longBitsToDouble(zzfe.zzp(bArr, iZzi)));
                                                            iZzh = iZzi + 8;
                                                        }
                                                    }
                                                }
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                                zzhuVar2 = this;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                int i97 = zzfe.zza;
                                                zzfzVar2 = (zzfz) zzguVar;
                                                iZzh = zzfe.zzi(bArr, i38, zzfdVar4);
                                                i42 = zzfdVar4.zza;
                                                if (i42 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i42 <= bArr.length - iZzh) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i43 = iZzh + i42;
                                                zzfzVar2.zzg(zzfzVar2.size() + (i42 >> 3));
                                                while (iZzh < i43) {
                                                    zzfzVar2.zzf(Double.longBitsToDouble(zzfe.zzp(bArr, iZzh)));
                                                    iZzh += 8;
                                                }
                                                if (iZzh != i43) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            i37 = i2;
                                            unsafe2 = unsafe2;
                                            i38 = i33;
                                            str4 = str2;
                                            i39 = i36 == true ? 1 : 0;
                                            i40 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            i41 = i13;
                                            if (i15 == 2) {
                                                if (i15 == 5) {
                                                    iZzh = i38 + 4;
                                                    int i98 = zzfe.zza;
                                                    zzgjVar = (zzgj) zzguVar;
                                                    zzgjVar.zzf(Float.intBitsToFloat(zzfe.zzb(bArr, i38)));
                                                    while (iZzh < i37) {
                                                        iZzi2 = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                        if (i39 == zzfdVar4.zza) {
                                                            zzgjVar.zzf(Float.intBitsToFloat(zzfe.zzb(bArr, iZzi2)));
                                                            iZzh = iZzi2 + 4;
                                                        }
                                                    }
                                                }
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                                zzhuVar2 = this;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                int i99 = zzfe.zza;
                                                zzgjVar2 = (zzgj) zzguVar;
                                                iZzh = zzfe.zzi(bArr, i38, zzfdVar4);
                                                i44 = zzfdVar4.zza;
                                                if (i44 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i44 <= bArr.length - iZzh) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i45 = iZzh + i44;
                                                zzgjVar2.zzg(zzgjVar2.size() + (i44 >> 2));
                                                while (iZzh < i45) {
                                                    zzgjVar2.zzf(Float.intBitsToFloat(zzfe.zzb(bArr, iZzh)));
                                                    iZzh += 4;
                                                }
                                                if (iZzh != i45) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            i37 = i2;
                                            unsafe2 = unsafe2;
                                            i38 = i33;
                                            str4 = str2;
                                            i39 = i36 == true ? 1 : 0;
                                            i40 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            i41 = i13;
                                            if (i15 == 2) {
                                                if (i15 == 0) {
                                                    int i100 = zzfe.zza;
                                                    zzhjVar = (zzhj) zzguVar;
                                                    iZzh = zzfe.zzl(bArr, i38, zzfdVar4);
                                                    zzhjVar.zzf(zzfdVar4.zzb);
                                                    while (iZzh < i37) {
                                                        iZzi3 = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                        if (i39 == zzfdVar4.zza) {
                                                            iZzh = zzfe.zzl(bArr, iZzi3, zzfdVar4);
                                                            zzhjVar.zzf(zzfdVar4.zzb);
                                                        }
                                                    }
                                                }
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                                zzhuVar2 = this;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                int i101 = zzfe.zza;
                                                zzhjVar2 = (zzhj) zzguVar;
                                                iZzh = zzfe.zzi(bArr, i38, zzfdVar4);
                                                i46 = zzfdVar4.zza;
                                                if (i46 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i46 <= bArr.length - iZzh) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i47 = i46 + iZzh;
                                                while (iZzh < i47) {
                                                    iZzh = zzfe.zzl(bArr, iZzh, zzfdVar4);
                                                    zzhjVar2.zzf(zzfdVar4.zzb);
                                                }
                                                if (iZzh != i47) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            i37 = i2;
                                            unsafe4 = unsafe2;
                                            zzfdVar5 = zzfdVar3;
                                            i38 = i33;
                                            i41 = i13;
                                            str4 = str2;
                                            i48 = i36 == true ? 1 : 0;
                                            i40 = i92;
                                            if (i15 == 2) {
                                                if (i15 == 0) {
                                                    i39 = i48 == true ? 1 : 0;
                                                    unsafe2 = unsafe4;
                                                    zzfdVar4 = zzfdVar5;
                                                    iZzh = zzfe.zzk(i48 == true ? 1 : 0, bArr, i38, i2, zzguVar, zzfdVar);
                                                    str2 = str4;
                                                    i49 = i40;
                                                    i33 = i38;
                                                    i13 = i41;
                                                }
                                                unsafe2 = unsafe4;
                                                i39 = i48;
                                                zzfdVar4 = zzfdVar5;
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                                zzhuVar2 = this;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                iZzf = zzfe.zzf(bArr, i38, zzguVar, zzfdVar5);
                                                unsafe2 = unsafe4;
                                                i39 = i48;
                                                iZzh = iZzf;
                                                zzfdVar4 = zzfdVar5;
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                            }
                                            zzhuVar2 = this;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            i37 = i2;
                                            unsafe4 = unsafe2;
                                            zzfdVar5 = zzfdVar3;
                                            i38 = i33;
                                            i41 = i13;
                                            str4 = str2;
                                            i48 = i36 == true ? 1 : 0;
                                            i40 = i92;
                                            if (i15 == 2) {
                                                if (i15 == 1) {
                                                    iZzf = i38 + 8;
                                                    int i102 = zzfe.zza;
                                                    zzhjVar3 = (zzhj) zzguVar;
                                                    zzhjVar3.zzf(zzfe.zzp(bArr, i38));
                                                    while (iZzf < i37) {
                                                        iZzi4 = zzfe.zzi(bArr, iZzf, zzfdVar5);
                                                        if (i48 == zzfdVar5.zza) {
                                                            zzhjVar3.zzf(zzfe.zzp(bArr, iZzi4));
                                                            iZzf = iZzi4 + 8;
                                                        }
                                                    }
                                                }
                                                unsafe2 = unsafe4;
                                                i39 = i48;
                                                zzfdVar4 = zzfdVar5;
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                                zzhuVar2 = this;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                int i103 = zzfe.zza;
                                                zzhjVar4 = (zzhj) zzguVar;
                                                iZzf = zzfe.zzi(bArr, i38, zzfdVar5);
                                                i50 = zzfdVar5.zza;
                                                if (i50 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i50 <= bArr.length - iZzf) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i51 = iZzf + i50;
                                                zzhjVar4.zzg(zzhjVar4.size() + (i50 >> 3));
                                                while (iZzf < i51) {
                                                    zzhjVar4.zzf(zzfe.zzp(bArr, iZzf));
                                                    iZzf += 8;
                                                }
                                                if (iZzf != i51) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            unsafe2 = unsafe4;
                                            i39 = i48;
                                            iZzh = iZzf;
                                            zzfdVar4 = zzfdVar5;
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            i37 = i2;
                                            unsafe4 = unsafe2;
                                            zzfdVar5 = zzfdVar3;
                                            i38 = i33;
                                            i41 = i13;
                                            str4 = str2;
                                            i48 = i36 == true ? 1 : 0;
                                            i40 = i92;
                                            if (i15 == 2) {
                                                if (i15 == 5) {
                                                    iZzf = i38 + 4;
                                                    int i104 = zzfe.zza;
                                                    zzgqVar = (zzgq) zzguVar;
                                                    zzgqVar.zzh(zzfe.zzb(bArr, i38));
                                                    while (iZzf < i37) {
                                                        iZzi5 = zzfe.zzi(bArr, iZzf, zzfdVar5);
                                                        if (i48 == zzfdVar5.zza) {
                                                            zzgqVar.zzh(zzfe.zzb(bArr, iZzi5));
                                                            iZzf = iZzi5 + 4;
                                                        }
                                                    }
                                                }
                                                unsafe2 = unsafe4;
                                                i39 = i48;
                                                zzfdVar4 = zzfdVar5;
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                                zzhuVar2 = this;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                int i105 = zzfe.zza;
                                                zzgqVar2 = (zzgq) zzguVar;
                                                iZzf = zzfe.zzi(bArr, i38, zzfdVar5);
                                                i52 = zzfdVar5.zza;
                                                if (i52 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i52 <= bArr.length - iZzf) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i53 = iZzf + i52;
                                                zzgqVar2.zzi(zzgqVar2.size() + (i52 >> 2));
                                                while (iZzf < i53) {
                                                    zzgqVar2.zzh(zzfe.zzb(bArr, iZzf));
                                                    iZzf += 4;
                                                }
                                                if (iZzf != i53) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            unsafe2 = unsafe4;
                                            i39 = i48;
                                            iZzh = iZzf;
                                            zzfdVar4 = zzfdVar5;
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            i37 = i2;
                                            unsafe4 = unsafe2;
                                            zzfdVar5 = zzfdVar3;
                                            i38 = i33;
                                            i41 = i13;
                                            str4 = str2;
                                            i48 = i36 == true ? 1 : 0;
                                            i40 = i92;
                                            if (i15 == 2) {
                                                if (i15 == 0) {
                                                    int i106 = zzfe.zza;
                                                    zzffVar = (zzff) zzguVar;
                                                    iZzf = zzfe.zzl(bArr, i38, zzfdVar5);
                                                    if (zzfdVar5.zzb != 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    zzffVar.zze(z3);
                                                    while (iZzf < i37) {
                                                        iZzi6 = zzfe.zzi(bArr, iZzf, zzfdVar5);
                                                        if (i48 == zzfdVar5.zza) {
                                                            iZzf = zzfe.zzl(bArr, iZzi6, zzfdVar5);
                                                            if (zzfdVar5.zzb != 0) {
                                                                z4 = true;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            zzffVar.zze(z4);
                                                        }
                                                    }
                                                }
                                                unsafe2 = unsafe4;
                                                i39 = i48;
                                                zzfdVar4 = zzfdVar5;
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                                zzhuVar2 = this;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                int i107 = zzfe.zza;
                                                zzffVar2 = (zzff) zzguVar;
                                                iZzf = zzfe.zzi(bArr, i38, zzfdVar5);
                                                i54 = zzfdVar5.zza;
                                                if (i54 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i54 <= bArr.length - iZzf) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i55 = i54 + iZzf;
                                                while (iZzf < i55) {
                                                    iZzf = zzfe.zzl(bArr, iZzf, zzfdVar5);
                                                    if (zzfdVar5.zzb != 0) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    zzffVar2.zze(z5);
                                                }
                                                if (iZzf != i55) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            unsafe2 = unsafe4;
                                            i39 = i48;
                                            iZzh = iZzf;
                                            zzfdVar4 = zzfdVar5;
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        case 26:
                                            i37 = i2;
                                            unsafe4 = unsafe2;
                                            zzfdVar5 = zzfdVar3;
                                            i38 = i33;
                                            i41 = i13;
                                            str4 = str2;
                                            i48 = i36 == true ? 1 : 0;
                                            i40 = i92;
                                            if (i15 == 2) {
                                                if ((j2 & 536870912) == 0) {
                                                    iZzi8 = zzfe.zzi(bArr, i38, zzfdVar5);
                                                    i60 = zzfdVar5.zza;
                                                    if (i60 >= 0) {
                                                        throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i60 == 0) {
                                                        obj3 = "";
                                                        zzguVar.add(obj3);
                                                    } else {
                                                        obj3 = "";
                                                        zzguVar.add(new String(bArr, iZzi8, i60, StandardCharsets.UTF_8));
                                                        iZzi8 += i60;
                                                    }
                                                    while (iZzi8 < i37) {
                                                        iZzi9 = zzfe.zzi(bArr, iZzi8, zzfdVar5);
                                                        if (i48 == zzfdVar5.zza) {
                                                            iZzi8 = zzfe.zzi(bArr, iZzi9, zzfdVar5);
                                                            i61 = zzfdVar5.zza;
                                                            if (i61 >= 0) {
                                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i61 == 0) {
                                                                zzguVar.add(obj3);
                                                            } else {
                                                                zzguVar.add(new String(bArr, iZzi8, i61, StandardCharsets.UTF_8));
                                                                iZzi8 += i61;
                                                            }
                                                        } else {
                                                            i39 = i48 == true ? 1 : 0;
                                                            iZzh = iZzi8;
                                                            unsafe2 = unsafe4;
                                                        }
                                                    }
                                                    i39 = i48 == true ? 1 : 0;
                                                    iZzh = iZzi8;
                                                    unsafe2 = unsafe4;
                                                } else {
                                                    iZzf = zzfe.zzi(bArr, i38, zzfdVar5);
                                                    i56 = zzfdVar5.zza;
                                                    if (i56 >= 0) {
                                                        throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i56 == 0) {
                                                        zzguVar.add("");
                                                    } else {
                                                        i57 = iZzf + i56;
                                                        if (zzjc.zzb(bArr, iZzf, i57)) {
                                                            throw new zzhb("Protocol message had invalid UTF-8.");
                                                        }
                                                        zzguVar.add(new String(bArr, iZzf, i56, StandardCharsets.UTF_8));
                                                        iZzf = i57;
                                                    }
                                                    while (iZzf < i37) {
                                                        iZzi7 = zzfe.zzi(bArr, iZzf, zzfdVar5);
                                                        if (i48 == zzfdVar5.zza) {
                                                            iZzf = zzfe.zzi(bArr, iZzi7, zzfdVar5);
                                                            i58 = zzfdVar5.zza;
                                                            if (i58 >= 0) {
                                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i58 == 0) {
                                                                zzguVar.add("");
                                                            } else {
                                                                i59 = iZzf + i58;
                                                                if (zzjc.zzb(bArr, iZzf, i59)) {
                                                                    throw new zzhb("Protocol message had invalid UTF-8.");
                                                                }
                                                                zzguVar.add(new String(bArr, iZzf, i58, StandardCharsets.UTF_8));
                                                                iZzf = i59;
                                                            }
                                                        } else {
                                                            unsafe2 = unsafe4;
                                                            i39 = i48;
                                                            iZzh = iZzf;
                                                        }
                                                    }
                                                    unsafe2 = unsafe4;
                                                    i39 = i48;
                                                    iZzh = iZzf;
                                                }
                                                zzfdVar4 = zzfdVar5;
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                                zzhuVar2 = this;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                i39 = i48 == true ? 1 : 0;
                                                unsafe2 = unsafe4;
                                                zzfdVar4 = zzfdVar5;
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                                zzhuVar2 = this;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            }
                                            break;
                                        case 27:
                                            unsafe5 = unsafe2;
                                            zzfdVar3 = zzfdVar3;
                                            i62 = i36 == true ? 1 : 0;
                                            if (i15 == 2) {
                                                i37 = i2;
                                                int iZze = zzfe.zze(zzhuVar2.zzt(i13), i62 == true ? 1 : 0, bArr, i33, i2, zzguVar, zzfdVar);
                                                str2 = str2;
                                                i49 = i92;
                                                unsafe2 = unsafe5;
                                                zzfdVar4 = zzfdVar3;
                                                i13 = i13;
                                                zzhuVar2 = this;
                                                i39 = i62 == true ? 1 : 0;
                                                iZzh = iZze;
                                            } else {
                                                i37 = i2;
                                                zzhuVar2 = this;
                                                i13 = i13;
                                                i49 = i92;
                                                zzfdVar4 = zzfdVar3;
                                                i39 = i62;
                                                unsafe2 = unsafe5;
                                                iZzh = i33;
                                            }
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        case 28:
                                            unsafe5 = unsafe2;
                                            zzfdVar3 = zzfdVar3;
                                            i62 = i36 == true ? 1 : 0;
                                            if (i15 == 2) {
                                                iZzh = zzfe.zzi(bArr, i33, zzfdVar3);
                                                i63 = zzfdVar3.zza;
                                                if (i63 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i63 <= bArr.length - iZzh) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i63 == 0) {
                                                    zzguVar.add(zzfp.zza);
                                                } else {
                                                    zzguVar.add(zzfp.zzk(bArr, iZzh, i63));
                                                    iZzh += i63;
                                                }
                                                while (iZzh < i2) {
                                                    iZzi10 = zzfe.zzi(bArr, iZzh, zzfdVar3);
                                                    if (i62 == zzfdVar3.zza) {
                                                        i37 = i2;
                                                        i13 = i13;
                                                        i49 = i92;
                                                        zzfdVar4 = zzfdVar3;
                                                        i39 = i62;
                                                        unsafe2 = unsafe5;
                                                        if (iZzh != i33) {
                                                            i33 = i33;
                                                            i2 = i37;
                                                            i86 = i39;
                                                            zzfdVar6 = zzfdVar4;
                                                            i85 = i13;
                                                            i87 = i9;
                                                            i84 = 0;
                                                            i88 = i49;
                                                            i89 = i10;
                                                            obj6 = obj;
                                                            unsafe8 = unsafe2;
                                                        } else {
                                                            i33 = i33;
                                                            obj = obj;
                                                            i8 = iZzh;
                                                            i86 = i39;
                                                            unsafe = unsafe2;
                                                            zzfdVar2 = zzfdVar4;
                                                            i11 = i49;
                                                            str = str2;
                                                        }
                                                        break;
                                                    } else {
                                                        iZzh = zzfe.zzi(bArr, iZzi10, zzfdVar3);
                                                        i64 = zzfdVar3.zza;
                                                        if (i64 >= 0) {
                                                            throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i64 <= bArr.length - iZzh) {
                                                            throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i64 == 0) {
                                                            zzguVar.add(zzfp.zza);
                                                        } else {
                                                            zzguVar.add(zzfp.zzk(bArr, iZzh, i64));
                                                            iZzh += i64;
                                                        }
                                                    }
                                                }
                                                i37 = i2;
                                                i13 = i13;
                                                i49 = i92;
                                                zzfdVar4 = zzfdVar3;
                                                i39 = i62;
                                                unsafe2 = unsafe5;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                i37 = i2;
                                                i13 = i13;
                                                i49 = i92;
                                                zzfdVar4 = zzfdVar3;
                                                i39 = i62;
                                                unsafe2 = unsafe5;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            i65 = i2;
                                            i62 = i36 == true ? 1 : 0;
                                            if (i15 == 2) {
                                                if (i15 == 0) {
                                                    unsafe5 = unsafe2;
                                                    iZzk = zzfe.zzk(i62 == true ? 1 : 0, bArr, i33, i2, zzguVar, zzfdVar);
                                                }
                                                i39 = i62;
                                                i37 = i65;
                                                i49 = i92;
                                                zzfdVar4 = zzfdVar3;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                iZzk = zzfe.zzf(bArr, i33, zzguVar, zzfdVar3);
                                                unsafe5 = unsafe2;
                                            }
                                            zzgsVarZzs = zzhuVar2.zzs(i13);
                                            zziqVar = zzhuVar2.zzl;
                                            int i108 = zzic.zza;
                                            if (zzgsVarZzs != null) {
                                                i66 = iZzk;
                                                i67 = i13;
                                            } else if (zzguVar instanceof RandomAccess) {
                                                size2 = zzguVar.size();
                                                i66 = iZzk;
                                                objZzn2 = null;
                                                i68 = 0;
                                                i69 = 0;
                                                while (i68 < size2) {
                                                    int i109 = i13;
                                                    iIntValue2 = ((Integer) zzguVar.get(i68)).intValue();
                                                    if (zzgsVarZzs.zza(iIntValue2)) {
                                                        if (i68 != i69) {
                                                            zzguVar.set(i69, Integer.valueOf(iIntValue2));
                                                        }
                                                        i69++;
                                                    } else {
                                                        objZzn2 = zzic.zzn(obj6, i92, iIntValue2, objZzn2, zziqVar);
                                                    }
                                                    i68++;
                                                    i13 = i109;
                                                }
                                                i67 = i13;
                                                if (i69 != size2) {
                                                    zzguVar.subList(i69, size2).clear();
                                                }
                                            } else {
                                                i66 = iZzk;
                                                i67 = i13;
                                                it = zzguVar.iterator();
                                                objZzn = null;
                                                while (it.hasNext()) {
                                                    iIntValue = ((Integer) it.next()).intValue();
                                                    if (!zzgsVarZzs.zza(iIntValue)) {
                                                        objZzn = zzic.zzn(obj6, i92, iIntValue, objZzn, zziqVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            i37 = i65;
                                            iZzh = i66;
                                            i13 = i67;
                                            i49 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            i39 = i62;
                                            unsafe2 = unsafe5;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            i65 = i2;
                                            i62 = i36 == true ? 1 : 0;
                                            if (i15 == 2) {
                                                if (i15 == 0) {
                                                    int i110 = zzfe.zza;
                                                    zzgqVar3 = (zzgq) zzguVar;
                                                    iZzi11 = zzfe.zzi(bArr, i33, zzfdVar3);
                                                    zzgqVar3.zzh(zzft.zzb(zzfdVar3.zza));
                                                    while (iZzi11 < i65) {
                                                        iZzi12 = zzfe.zzi(bArr, iZzi11, zzfdVar3);
                                                        if (i62 == zzfdVar3.zza) {
                                                            iZzi11 = zzfe.zzi(bArr, iZzi12, zzfdVar3);
                                                            zzgqVar3.zzh(zzft.zzb(zzfdVar3.zza));
                                                        }
                                                    }
                                                }
                                                i39 = i62;
                                                i37 = i65;
                                                i49 = i92;
                                                zzfdVar4 = zzfdVar3;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                int i111 = zzfe.zza;
                                                zzgqVar4 = (zzgq) zzguVar;
                                                iZzi11 = zzfe.zzi(bArr, i33, zzfdVar3);
                                                i70 = zzfdVar3.zza;
                                                if (i70 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i70 <= bArr.length - iZzi11) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i71 = i70 + iZzi11;
                                                while (iZzi11 < i71) {
                                                    iZzi11 = zzfe.zzi(bArr, iZzi11, zzfdVar3);
                                                    zzgqVar4.zzh(zzft.zzb(zzfdVar3.zza));
                                                }
                                                if (iZzi11 != i71) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            i39 = i62;
                                            i37 = i65;
                                            iZzh = iZzi11;
                                            i49 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            if (i15 == 2) {
                                                int i112 = zzfe.zza;
                                                zzhjVar6 = (zzhj) zzguVar;
                                                iZzi14 = zzfe.zzi(bArr, i33, zzfdVar3);
                                                i72 = zzfdVar3.zza;
                                                if (i72 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i72 <= bArr.length - iZzi14) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i73 = i72 + iZzi14;
                                                while (iZzi14 < i73) {
                                                    iZzi14 = zzfe.zzl(bArr, iZzi14, zzfdVar3);
                                                    zzhjVar6.zzf(zzft.zzc(zzfdVar3.zzb));
                                                }
                                                if (iZzi14 == i73) {
                                                    throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i37 = i2;
                                                iZzh = iZzi14;
                                                i39 = i36 == true ? 1 : 0;
                                            } else if (i15 == 0) {
                                                i37 = i2;
                                                i39 = i36 == true ? 1 : 0;
                                                i49 = i92;
                                                zzfdVar4 = zzfdVar3;
                                                iZzh = i33;
                                                if (iZzh != i33) {
                                                    i33 = i33;
                                                    i2 = i37;
                                                    i86 = i39;
                                                    zzfdVar6 = zzfdVar4;
                                                    i85 = i13;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i88 = i49;
                                                    i89 = i10;
                                                    obj6 = obj;
                                                    unsafe8 = unsafe2;
                                                } else {
                                                    i33 = i33;
                                                    obj = obj;
                                                    i8 = iZzh;
                                                    i86 = i39;
                                                    unsafe = unsafe2;
                                                    zzfdVar2 = zzfdVar4;
                                                    i11 = i49;
                                                    str = str2;
                                                }
                                            } else {
                                                int i113 = zzfe.zza;
                                                zzhjVar5 = (zzhj) zzguVar;
                                                iZzi11 = zzfe.zzl(bArr, i33, zzfdVar3);
                                                zzhjVar5.zzf(zzft.zzc(zzfdVar3.zzb));
                                                i65 = i2;
                                                while (true) {
                                                    if (iZzi11 < i65) {
                                                        iZzi13 = zzfe.zzi(bArr, iZzi11, zzfdVar3);
                                                        i62 = i36;
                                                        if (i62 == zzfdVar3.zza) {
                                                            iZzi11 = zzfe.zzl(bArr, iZzi13, zzfdVar3);
                                                            zzhjVar5.zzf(zzft.zzc(zzfdVar3.zzb));
                                                            i36 = i62 == true ? 1 : 0;
                                                        }
                                                    } else {
                                                        i62 = i36;
                                                    }
                                                }
                                                i39 = i62;
                                                i37 = i65;
                                                iZzh = iZzi11;
                                            }
                                            i49 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                        default:
                                            i37 = i2;
                                            unsafe2 = unsafe2;
                                            i38 = i33;
                                            str4 = str2;
                                            i39 = i36 == true ? 1 : 0;
                                            i40 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            i41 = i13;
                                            if (i15 == 3) {
                                                i74 = ((i39 == true ? 1 : 0) & (-8)) | 4;
                                                zzhuVar2 = this;
                                                zzibVarZzt = zzhuVar2.zzt(i41);
                                                i49 = i40;
                                                i33 = i38;
                                                str2 = str4;
                                                i13 = i41;
                                                iZzh = zzfe.zzc(zzibVarZzt, bArr, i38, i2, i74, zzfdVar);
                                                zzguVar.add(zzfdVar4.zzc);
                                                while (iZzh < i37) {
                                                    iZzi15 = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                    if (i39 == zzfdVar4.zza) {
                                                        iZzh = zzfe.zzc(zzibVarZzt, bArr, iZzi15, i2, i74, zzfdVar);
                                                        zzguVar.add(zzfdVar4.zzc);
                                                    }
                                                }
                                            } else {
                                                str2 = str4;
                                                i49 = i40;
                                                i13 = i41;
                                                i33 = i38;
                                                zzhuVar2 = this;
                                                iZzh = i33;
                                            }
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                            break;
                                    }
                                } else {
                                    zzfdVar6 = zzfdVar3;
                                    unsafe6 = unsafe2;
                                    i34 = i92;
                                    z6 = z ? 1 : 0;
                                    i13 = i13;
                                    if (iZzp == 50) {
                                        i76 = i13;
                                        j3 = iArr[i13 + 2] & 1048575;
                                        switch (iZzp) {
                                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                obj = obj;
                                                if (i15 == 1) {
                                                    iZzi16 = i77 + 8;
                                                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzfe.zzp(bArr, i77))));
                                                    unsafe.putInt(obj, j3, i11);
                                                } else {
                                                    iZzi16 = i77;
                                                }
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i114 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i114;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case Elf64.Ehdr.E_EHSIZE /* 52 */:
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                obj = obj;
                                                if (i15 == 5) {
                                                    iZzi16 = i77 + 4;
                                                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzfe.zzb(bArr, i77))));
                                                    unsafe.putInt(obj, j3, i11);
                                                } else {
                                                    iZzi16 = i77;
                                                }
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i115 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i115;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case 53:
                                            case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                obj = obj;
                                                if (i15 == 0) {
                                                    iZzl2 = zzfe.zzl(bArr, i77, zzfdVar2);
                                                    unsafe.putObject(obj, j, Long.valueOf(zzfdVar2.zzb));
                                                    unsafe.putInt(obj, j3, i11);
                                                    iZzi16 = iZzl2;
                                                } else {
                                                    iZzi16 = i77;
                                                }
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i116 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i116;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case 55:
                                            case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                obj = obj;
                                                if (i15 == 0) {
                                                    iZzi16 = zzfe.zzi(bArr, i77, zzfdVar2);
                                                    unsafe.putObject(obj, j, Integer.valueOf(zzfdVar2.zza));
                                                    unsafe.putInt(obj, j3, i11);
                                                } else {
                                                    iZzi16 = i77;
                                                }
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i117 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i117;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case 56:
                                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                obj = obj;
                                                if (i15 == 1) {
                                                    iZzi16 = i77 + 8;
                                                    unsafe.putObject(obj, j, Long.valueOf(zzfe.zzp(bArr, i77)));
                                                    unsafe.putInt(obj, j3, i11);
                                                } else {
                                                    iZzi16 = i77;
                                                }
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i118 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i118;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                obj = obj;
                                                if (i15 == 5) {
                                                    iZzi16 = i77 + 4;
                                                    unsafe.putObject(obj, j, Integer.valueOf(zzfe.zzb(bArr, i77)));
                                                    unsafe.putInt(obj, j3, i11);
                                                } else {
                                                    iZzi16 = i77;
                                                }
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i119 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i119;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                obj = obj;
                                                if (i15 == 0) {
                                                    iZzl2 = zzfe.zzl(bArr, i77, zzfdVar2);
                                                    if (zzfdVar2.zzb != 0) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    unsafe.putObject(obj, j, Boolean.valueOf(z11));
                                                    unsafe.putInt(obj, j3, i11);
                                                    iZzi16 = iZzl2;
                                                } else {
                                                    iZzi16 = i77;
                                                }
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i1110 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i1110;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case 59:
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                obj = obj;
                                                if (i15 == 2) {
                                                    iZzi16 = zzfe.zzi(bArr, i77, zzfdVar2);
                                                    i78 = zzfdVar2.zza;
                                                    if (i78 == 0) {
                                                        unsafe.putObject(obj, j, "");
                                                    } else {
                                                        i79 = i16 & 536870912;
                                                        i80 = iZzi16 + i78;
                                                        if (i79 == 0 && !zzjc.zzb(bArr, iZzi16, i80)) {
                                                            throw new zzhb("Protocol message had invalid UTF-8.");
                                                        }
                                                        unsafe.putObject(obj, j, new String(bArr, iZzi16, i78, StandardCharsets.UTF_8));
                                                        iZzi16 = i80;
                                                    }
                                                    unsafe.putInt(obj, j3, i11);
                                                } else {
                                                    iZzi16 = i77;
                                                }
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i1111 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i1111;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case 60:
                                                obj5 = obj;
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i81 = i76;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                if (i15 == 2) {
                                                    Object objZzx = zzx(obj5, i11, i81);
                                                    int iZzn = zzfe.zzn(objZzx, zzt(i81), bArr, i77, i2, zzfdVar);
                                                    zzF(obj5, i11, i81, objZzx);
                                                    iZzi16 = iZzn;
                                                    i83 = i86 == true ? 1 : 0;
                                                    obj = obj5;
                                                    i76 = i81;
                                                } else {
                                                    i76 = i81;
                                                    obj = obj5;
                                                    iZzi16 = i77;
                                                }
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i1112 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i1112;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                                obj5 = obj;
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i81 = i76;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                if (i15 == 2) {
                                                    iZzi16 = zzfe.zza(bArr, i77, zzfdVar2);
                                                    unsafe.putObject(obj5, j, zzfdVar2.zzc);
                                                    unsafe.putInt(obj5, j3, i11);
                                                    i76 = i81;
                                                    obj = obj5;
                                                    if (iZzi16 != i77) {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        obj6 = obj;
                                                        zzfdVar6 = zzfdVar2;
                                                        unsafe8 = unsafe;
                                                        i87 = i9;
                                                        i84 = 0;
                                                        i85 = i76;
                                                        i89 = i10;
                                                        zzhuVar2 = this;
                                                        i2 = i2;
                                                        int i1113 = iZzi16;
                                                        i88 = i11;
                                                        iZzh = i1113;
                                                    } else {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        i8 = iZzi16;
                                                        i13 = i76;
                                                    }
                                                }
                                                i76 = i81;
                                                obj = obj5;
                                                iZzi16 = i77;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i1114 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i1114;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case 63:
                                                obj5 = obj;
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i81 = i76;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                if (i15 == 0) {
                                                    iZzi16 = zzfe.zzi(bArr, i77, zzfdVar2);
                                                    i82 = zzfdVar2.zza;
                                                    zzgsVarZzs2 = zzs(i81);
                                                    if (zzgsVarZzs2 != null || zzgsVarZzs2.zza(i82)) {
                                                        unsafe.putObject(obj5, j, Integer.valueOf(i82));
                                                        unsafe.putInt(obj5, j3, i11);
                                                    } else {
                                                        zzd(obj).zzj(i86 == true ? 1 : 0, Long.valueOf(i82));
                                                    }
                                                    i76 = i81;
                                                    obj = obj5;
                                                    if (iZzi16 != i77) {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        obj6 = obj;
                                                        zzfdVar6 = zzfdVar2;
                                                        unsafe8 = unsafe;
                                                        i87 = i9;
                                                        i84 = 0;
                                                        i85 = i76;
                                                        i89 = i10;
                                                        zzhuVar2 = this;
                                                        i2 = i2;
                                                        int i1115 = iZzi16;
                                                        i88 = i11;
                                                        iZzh = i1115;
                                                    } else {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        i8 = iZzi16;
                                                        i13 = i76;
                                                    }
                                                }
                                                i76 = i81;
                                                obj = obj5;
                                                iZzi16 = i77;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i1116 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i1116;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case 66:
                                                obj5 = obj;
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i81 = i76;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                if (i15 == 0) {
                                                    iZzi16 = zzfe.zzi(bArr, i77, zzfdVar2);
                                                    unsafe.putObject(obj5, j, Integer.valueOf(zzft.zzb(zzfdVar2.zza)));
                                                    unsafe.putInt(obj5, j3, i11);
                                                    i76 = i81;
                                                    obj = obj5;
                                                    if (iZzi16 != i77) {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        obj6 = obj;
                                                        zzfdVar6 = zzfdVar2;
                                                        unsafe8 = unsafe;
                                                        i87 = i9;
                                                        i84 = 0;
                                                        i85 = i76;
                                                        i89 = i10;
                                                        zzhuVar2 = this;
                                                        i2 = i2;
                                                        int i1117 = iZzi16;
                                                        i88 = i11;
                                                        iZzh = i1117;
                                                    } else {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        i8 = iZzi16;
                                                        i13 = i76;
                                                    }
                                                }
                                                i76 = i81;
                                                obj = obj5;
                                                iZzi16 = i77;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i1118 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i1118;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                            case 67:
                                                obj5 = obj;
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i81 = i76;
                                                i11 = i34;
                                                if (i15 == 0) {
                                                    int iZzl4 = zzfe.zzl(bArr, i77, zzfdVar2);
                                                    unsafe = unsafe6;
                                                    unsafe.putObject(obj5, j, Long.valueOf(zzft.zzc(zzfdVar2.zzb)));
                                                    unsafe.putInt(obj5, j3, i11);
                                                    iZzi16 = iZzl4;
                                                    i76 = i81;
                                                    obj = obj5;
                                                    if (iZzi16 != i77) {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        obj6 = obj;
                                                        zzfdVar6 = zzfdVar2;
                                                        unsafe8 = unsafe;
                                                        i87 = i9;
                                                        i84 = 0;
                                                        i85 = i76;
                                                        i89 = i10;
                                                        zzhuVar2 = this;
                                                        i2 = i2;
                                                        int i1119 = iZzi16;
                                                        i88 = i11;
                                                        iZzh = i1119;
                                                    } else {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        i8 = iZzi16;
                                                        i13 = i76;
                                                    }
                                                } else {
                                                    unsafe = unsafe6;
                                                    i76 = i81;
                                                    obj = obj5;
                                                    iZzi16 = i77;
                                                    if (iZzi16 != i77) {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        obj6 = obj;
                                                        zzfdVar6 = zzfdVar2;
                                                        unsafe8 = unsafe;
                                                        i87 = i9;
                                                        i84 = 0;
                                                        i85 = i76;
                                                        i89 = i10;
                                                        zzhuVar2 = this;
                                                        i2 = i2;
                                                        int i11110 = iZzi16;
                                                        i88 = i11;
                                                        iZzh = i11110;
                                                    } else {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        i8 = iZzi16;
                                                        i13 = i76;
                                                    }
                                                }
                                                break;
                                            case 68:
                                                if (i15 == 3) {
                                                    int i120 = ((z6 ? 1 : 0) & (-8)) | 4;
                                                    obj5 = obj;
                                                    i86 = z6 ? 1 : 0;
                                                    Object objZzx2 = zzx(obj5, i34, i76);
                                                    str = str2;
                                                    zzfdVar2 = zzfdVar6;
                                                    i11 = i34;
                                                    int iZzm2 = zzfe.zzm(objZzx2, zzt(i76), bArr, i33, i2, i120, zzfdVar);
                                                    zzF(obj5, i11, i76, objZzx2);
                                                    i77 = i33;
                                                    i76 = i76;
                                                    iZzi16 = iZzm2;
                                                    unsafe = unsafe6;
                                                    obj = obj5;
                                                    if (iZzi16 != i77) {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        obj6 = obj;
                                                        zzfdVar6 = zzfdVar2;
                                                        unsafe8 = unsafe;
                                                        i87 = i9;
                                                        i84 = 0;
                                                        i85 = i76;
                                                        i89 = i10;
                                                        zzhuVar2 = this;
                                                        i2 = i2;
                                                        int i11111 = iZzi16;
                                                        i88 = i11;
                                                        iZzh = i11111;
                                                    } else {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        i8 = iZzi16;
                                                        i13 = i76;
                                                    }
                                                } else {
                                                    str = str2;
                                                    i86 = z6 ? 1 : 0;
                                                    zzfdVar2 = zzfdVar6;
                                                    obj = obj;
                                                    i77 = i33;
                                                    i11 = i34;
                                                    unsafe = unsafe6;
                                                    iZzi16 = i77;
                                                    if (iZzi16 != i77) {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        obj6 = obj;
                                                        zzfdVar6 = zzfdVar2;
                                                        unsafe8 = unsafe;
                                                        i87 = i9;
                                                        i84 = 0;
                                                        i85 = i76;
                                                        i89 = i10;
                                                        zzhuVar2 = this;
                                                        i2 = i2;
                                                        int i11112 = iZzi16;
                                                        i88 = i11;
                                                        iZzh = i11112;
                                                    } else {
                                                        i11 = i11;
                                                        i86 = i83;
                                                        i8 = iZzi16;
                                                        i13 = i76;
                                                    }
                                                }
                                                break;
                                            default:
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                i77 = i33;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                obj = obj;
                                                iZzi16 = i77;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i11113 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i11113;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                                break;
                                        }
                                    } else if (i15 == 2) {
                                        Object objZzv = zzhuVar2.zzv(i13);
                                        object = unsafe6.getObject(obj, j);
                                        if (!((zzhm) object).zze()) {
                                            zzhm zzhmVarZzb = zzhm.zza().zzb();
                                            zzhn.zza(zzhmVarZzb, object);
                                            unsafe6.putObject(obj, j, zzhmVarZzb);
                                            object = zzhmVarZzb;
                                        }
                                        zzhk zzhkVarZzc = ((zzhl) objZzv).zzc();
                                        zzhm zzhmVar = (zzhm) object;
                                        int iZzi17 = zzfe.zzi(bArr, i33, zzfdVar6);
                                        i75 = zzfdVar6.zza;
                                        if (i75 >= 0 || i75 > i2 - iZzi17) {
                                            throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                        }
                                        int i121 = iZzi17 + i75;
                                        Object obj7 = zzhkVarZzc.zzb;
                                        Object obj8 = zzhkVarZzc.zzd;
                                        Object obj9 = obj7;
                                        Object obj10 = obj8;
                                        while (iZzi17 < i121) {
                                            int iZzj2 = iZzi17 + 1;
                                            int i122 = bArr[iZzi17];
                                            if (i122 < 0) {
                                                z7 = z6;
                                                iZzj2 = zzfe.zzj(i122, bArr, iZzj2, zzfdVar6);
                                                i122 = zzfdVar6.zza;
                                            }
                                            z7 = z6;
                                            obj10 = obj10;
                                            int i123 = i122 >>> 3;
                                            Object obj11 = obj9;
                                            int i124 = i122 & 7;
                                            Unsafe unsafe9 = unsafe6;
                                            if (i123 != 1) {
                                                if (i123 != 2) {
                                                    z10 = z7;
                                                    obj11 = obj11;
                                                    unsafe7 = unsafe9;
                                                    obj4 = obj8;
                                                    iZzi17 = zzfe.zzo(i122, bArr, iZzj2, i2, zzfdVar6);
                                                    z8 = z10;
                                                } else {
                                                    zzjg zzjgVar = zzhkVarZzc.zzc;
                                                    if (i124 == zzjgVar.zza()) {
                                                        Class<?> cls = obj8.getClass();
                                                        z8 = z7 ? 1 : 0;
                                                        obj11 = obj11;
                                                        obj4 = obj8;
                                                        unsafe7 = unsafe9;
                                                        iZzi17 = zzO(bArr, iZzj2, i2, zzjgVar, cls, zzfdVar);
                                                        obj10 = zzfdVar6.zzc;
                                                    } else {
                                                        z9 = z7;
                                                        unsafe7 = unsafe9;
                                                        obj4 = obj8;
                                                    }
                                                }
                                                obj9 = obj11;
                                                obj8 = obj4;
                                                unsafe6 = unsafe7;
                                                z7 = z8;
                                            } else {
                                                z8 = z7;
                                                unsafe7 = unsafe9;
                                                obj4 = obj8;
                                                zzjg zzjgVar2 = zzhkVarZzc.zza;
                                                if (i124 == zzjgVar2.zza()) {
                                                    z9 = z8;
                                                    iZzi17 = zzO(bArr, iZzj2, i2, zzjgVar2, null, zzfdVar);
                                                    obj9 = zzfdVar6.zzc;
                                                    obj10 = obj10;
                                                }
                                                obj8 = obj4;
                                                unsafe6 = unsafe7;
                                                z7 = z8;
                                            }
                                            z9 = z8;
                                            z10 = z9;
                                            iZzi17 = zzfe.zzo(i122, bArr, iZzj2, i2, zzfdVar6);
                                            z8 = z10;
                                            obj9 = obj11;
                                            obj8 = obj4;
                                            unsafe6 = unsafe7;
                                            z7 = z8;
                                        }
                                        z7 = z6;
                                        Object obj12 = obj9;
                                        Unsafe unsafe10 = unsafe6;
                                        boolean z12 = z7;
                                        if (iZzi17 != i121) {
                                            throw new zzhb(str2);
                                        }
                                        zzhmVar.put(obj12, obj10);
                                        if (i121 != i33) {
                                            zzhuVar2 = this;
                                            i86 = z12 ? 1 : 0;
                                            i2 = i2;
                                            iZzh = i121;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i34;
                                            i89 = i10;
                                            unsafe8 = unsafe10;
                                            obj6 = obj;
                                        } else {
                                            i86 = z12 ? 1 : 0;
                                            i8 = i121;
                                            zzfdVar2 = zzfdVar6;
                                            i11 = i34;
                                            str = str2;
                                            unsafe = unsafe10;
                                        }
                                    } else {
                                        unsafe3 = unsafe6;
                                        i32 = z6 ? 1 : 0;
                                        str3 = str2;
                                        str = str3;
                                        i86 = i32;
                                        zzfdVar2 = zzfdVar6;
                                        i8 = i33;
                                        i11 = i34;
                                        unsafe = unsafe3;
                                    }
                                }
                            } else if (i15 == 2) {
                                zzguVarZzd = (zzgu) unsafe2.getObject(obj6, j);
                                if (!zzguVarZzd.zzc()) {
                                    size = zzguVarZzd.size();
                                    if (size == 0) {
                                        i35 = 10;
                                    } else {
                                        i35 = size + size;
                                    }
                                    zzguVarZzd = zzguVarZzd.zzd(i35);
                                    unsafe2.putObject(obj6, j, zzguVarZzd);
                                }
                                zzib zzibVarZzt2 = zzhuVar2.zzt(i31);
                                i86 = z ? 1 : 0;
                                i2 = i2;
                                unsafe8 = unsafe2;
                                iZzh = zzfe.zze(zzibVarZzt2, z ? 1 : 0, bArr, i30, i2, zzguVarZzd, zzfdVar);
                                i88 = i92;
                                i85 = i31;
                                zzfdVar6 = zzfdVar3;
                                i87 = i9;
                                i84 = 0;
                                i89 = i10;
                            } else {
                                unsafe3 = unsafe2;
                                i13 = i31;
                                i32 = z ? 1 : 0;
                                i33 = i30;
                                zzfdVar6 = zzfdVar3;
                                str3 = str2;
                                i34 = i92;
                                str = str3;
                                i86 = i32;
                                zzfdVar2 = zzfdVar6;
                                i8 = i33;
                                i11 = i34;
                                unsafe = unsafe3;
                            }
                        }
                    } else {
                        i8 = iZzj;
                        i9 = i87;
                        i10 = i89;
                        obj = obj6;
                        str = "Failed to parse the message.";
                        i11 = i92;
                        i12 = i84;
                        unsafe = unsafe8;
                        zzfdVar2 = zzfdVar6;
                        i13 = i12;
                    }
                    if (i86 == i3 || i3 == 0) {
                        if (this.zzh) {
                            zzgcVar = zzfdVar2.zzd;
                            int i125 = zzgc.zzb;
                            int i126 = zzfc.zza;
                            if (zzgcVar != zzgc.zza) {
                                zzhrVar = this.zzg;
                                int i127 = zzfe.zza;
                                if (zzgcVar.zza(zzhrVar, i11) == null) {
                                    throw null;
                                }
                                i14 = i86;
                                iZzh = zzfe.zzh(i86 == true ? 1 : 0, bArr, i8, i2, zzd(obj), zzfdVar);
                            } else {
                                i14 = i86;
                                iZzh = zzfe.zzh(i14 == true ? 1 : 0, bArr, i8, i2, zzd(obj), zzfdVar);
                            }
                        } else {
                            i14 = i86;
                            iZzh = zzfe.zzh(i14 == true ? 1 : 0, bArr, i8, i2, zzd(obj), zzfdVar);
                        }
                        zzfdVar6 = zzfdVar2;
                        zzhuVar2 = this;
                        i88 = i11;
                        i86 = i14;
                        obj6 = obj;
                        i85 = i13;
                        unsafe8 = unsafe;
                        i87 = i9;
                        i84 = i12;
                        i89 = i10;
                        i2 = i2;
                    } else {
                        zzhuVar = this;
                        i4 = i8;
                        i5 = i86;
                        obj2 = obj;
                        i87 = i9;
                        i89 = i10;
                    }
                }
                i7 = iZzo;
                i6 = -1;
                if (i7 == i6) {
                    i15 = (i86 == true ? 1 : 0) & 7;
                    iArr = zzhuVar2.zzc;
                    i16 = iArr[i7 + 1];
                    z = i86 == true ? 1 : 0;
                    iZzp = zzp(i16);
                    str2 = "Failed to parse the message.";
                    j = i16 & 1048575;
                    if (iZzp <= 17) {
                        int i910 = iArr[i7 + 2];
                        i17 = 1 << (i910 >>> 20);
                        i18 = 1048575;
                        i19 = i910 & 1048575;
                        if (i19 != i89) {
                            if (i89 != 1048575) {
                                unsafe8.putInt(obj6, i89, i87);
                                i28 = i19;
                                i18 = 1048575;
                            } else {
                                i28 = i19;
                            }
                            if (i28 == i18) {
                                i29 = 0;
                            } else {
                                i29 = unsafe8.getInt(obj6, i28);
                            }
                            i10 = i28;
                            i87 = i29;
                        } else {
                            i10 = i89;
                        }
                        switch (iZzp) {
                            case 0:
                                i20 = iZzj;
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 1) {
                                    iZzh = i20 + 8;
                                    i87 |= i17;
                                    zzix.zzl(obj6, j, Double.longBitsToDouble(zzfe.zzp(bArr, i20)));
                                    i85 = i21;
                                    i86 = i22;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                } else {
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            case 1:
                                i20 = iZzj;
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 5) {
                                    iZzh = i20 + 4;
                                    i87 |= i17;
                                    zzix.zzm(obj6, j, Float.intBitsToFloat(zzfe.zzb(bArr, i20)));
                                    i85 = i21;
                                    i86 = i22;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                } else {
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            case 2:
                            case 3:
                                i20 = iZzj;
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 0) {
                                    i23 = i17 | i87;
                                    iZzl = zzfe.zzl(bArr, i20, zzfdVar6);
                                    unsafe8.putLong(obj, j, zzfdVar6.zzb);
                                    i85 = i21;
                                    i86 = i22;
                                    i87 = i23;
                                    iZzh = iZzl;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                    i2 = i2;
                                }
                                i26 = i21;
                                i27 = i22;
                                i12 = 0;
                                unsafe = unsafe8;
                                i11 = i92;
                                i8 = i20;
                                i13 = i26;
                                zzfdVar2 = zzfdVar6;
                                obj = obj6;
                                i9 = i87;
                                str = str2;
                                i86 = i27;
                                break;
                            case 4:
                            case 11:
                                i20 = iZzj;
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 0) {
                                    i87 |= i17;
                                    iZzh = zzfe.zzi(bArr, i20, zzfdVar6);
                                    unsafe8.putInt(obj6, j, zzfdVar6.zza);
                                    i85 = i21;
                                    i86 = i22;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                } else {
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            case 5:
                            case 14:
                                i20 = iZzj;
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 1) {
                                    iZzl = i20 + 8;
                                    i23 = i17 | i87;
                                    unsafe8.putLong(obj, j, zzfe.zzp(bArr, i20));
                                    i85 = i21;
                                    i86 = i22;
                                    i87 = i23;
                                    iZzh = iZzl;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                    i2 = i2;
                                }
                                i26 = i21;
                                i27 = i22;
                                i12 = 0;
                                unsafe = unsafe8;
                                i11 = i92;
                                i8 = i20;
                                i13 = i26;
                                zzfdVar2 = zzfdVar6;
                                obj = obj6;
                                i9 = i87;
                                str = str2;
                                i86 = i27;
                                break;
                            case 6:
                            case 13:
                                i20 = iZzj;
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 5) {
                                    iZzh = i20 + 4;
                                    i87 |= i17;
                                    unsafe8.putInt(obj6, j, zzfe.zzb(bArr, i20));
                                    i85 = i21;
                                    i86 = i22;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                } else {
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            case 7:
                                i20 = iZzj;
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 0) {
                                    i87 |= i17;
                                    iZzh = zzfe.zzl(bArr, i20, zzfdVar6);
                                    if (zzfdVar6.zzb != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    zzix.zzk(obj6, j, z2);
                                    i85 = i21;
                                    i86 = i22;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                } else {
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            case 8:
                                i20 = iZzj;
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 2) {
                                    if ((i16 & 536870912) != 0) {
                                        i87 |= i17;
                                        iZzh = zzfe.zzg(bArr, i20, zzfdVar6);
                                    } else {
                                        iZzh = zzfe.zzi(bArr, i20, zzfdVar6);
                                        i24 = zzfdVar6.zza;
                                        if (i24 >= 0) {
                                            throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        int i911 = i87 | i17;
                                        if (i24 == 0) {
                                            zzfdVar6.zzc = "";
                                        } else {
                                            zzfdVar6.zzc = new String(bArr, iZzh, i24, StandardCharsets.UTF_8);
                                            iZzh += i24;
                                        }
                                        i87 = i911;
                                    }
                                    unsafe8.putObject(obj6, j, zzfdVar6.zzc);
                                    i85 = i21;
                                    i86 = i22;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                } else {
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            case 9:
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 2) {
                                    Object objZzw3 = zzhuVar2.zzw(obj6, i21);
                                    iZzh = zzfe.zzn(objZzw3, zzhuVar2.zzt(i21), bArr, iZzj, i2, zzfdVar);
                                    zzhuVar2.zzE(obj6, i21, objZzw3);
                                    i87 |= i17;
                                    i85 = i21;
                                    i86 = i22;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                } else {
                                    i20 = iZzj;
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            case 10:
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 2) {
                                    i87 |= i17;
                                    iZzh = zzfe.zza(bArr, iZzj, zzfdVar6);
                                    unsafe8.putObject(obj6, j, zzfdVar6.zzc);
                                    i85 = i21;
                                    i86 = i22;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                } else {
                                    i20 = iZzj;
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            case 12:
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 0) {
                                    iZzh = zzfe.zzi(bArr, iZzj, zzfdVar6);
                                    i25 = zzfdVar6.zza;
                                    zzgs zzgsVarZzs4 = zzhuVar2.zzs(i21);
                                    if ((i16 & Integer.MIN_VALUE) != 0) {
                                        i87 |= i17;
                                        unsafe8.putInt(obj6, j, i25);
                                    } else {
                                        i87 |= i17;
                                        unsafe8.putInt(obj6, j, i25);
                                    }
                                    i85 = i21;
                                    i86 = i22;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                } else {
                                    i20 = iZzj;
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            case 15:
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 0) {
                                    i87 |= i17;
                                    iZzh = zzfe.zzi(bArr, iZzj, zzfdVar6);
                                    unsafe8.putInt(obj6, j, zzft.zzb(zzfdVar6.zza));
                                    i85 = i21;
                                    i86 = i22;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                } else {
                                    i20 = iZzj;
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            case 16:
                                if (i15 == 0) {
                                    int iZzl5 = zzfe.zzl(bArr, iZzj, zzfdVar6);
                                    unsafe8.putLong(obj, j, zzft.zzc(zzfdVar6.zzb));
                                    iZzh = iZzl5;
                                    i87 |= i17;
                                    i86 = z ? 1 : 0;
                                    i85 = i7;
                                    i88 = i92;
                                    i89 = i10;
                                    i84 = 0;
                                    i2 = i2;
                                } else {
                                    i20 = iZzj;
                                    i27 = z ? 1 : 0;
                                    i12 = 0;
                                    i26 = i7;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                            default:
                                i20 = iZzj;
                                i21 = i7;
                                i22 = z ? 1 : 0;
                                b = -1;
                                if (i15 == 3) {
                                    int i912 = i87 | i17;
                                    Object objZzw4 = zzhuVar2.zzw(obj6, i21);
                                    int iZzm3 = zzfe.zzm(objZzw4, zzhuVar2.zzt(i21), bArr, i20, i2, (i92 << 3) | 4, zzfdVar);
                                    zzhuVar2.zzE(obj6, i21, objZzw4);
                                    i2 = i2;
                                    unsafe8 = unsafe8;
                                    zzfdVar6 = zzfdVar6;
                                    iZzh = iZzm3;
                                    i84 = 0;
                                    i89 = i10;
                                    i86 = i22 == true ? 1 : 0;
                                    i88 = i92;
                                    i85 = i21;
                                    i87 = i912;
                                } else {
                                    i26 = i21;
                                    i27 = i22;
                                    i12 = 0;
                                    unsafe = unsafe8;
                                    i11 = i92;
                                    i8 = i20;
                                    i13 = i26;
                                    zzfdVar2 = zzfdVar6;
                                    obj = obj6;
                                    i9 = i87;
                                    str = str2;
                                    i86 = i27;
                                }
                                break;
                        }
                    } else {
                        i9 = i87;
                        i10 = i89;
                        zzfdVar3 = zzfdVar6;
                        i12 = 0;
                        i30 = iZzj;
                        i31 = i7;
                        unsafe2 = unsafe8;
                        if (iZzp == 27) {
                            i33 = i30;
                            i13 = i31;
                            if (iZzp <= 49) {
                                i36 = z ? 1 : 0;
                                j2 = i16;
                                zzguVarZzd2 = (zzgu) unsafe2.getObject(obj6, j);
                                if (!zzguVarZzd2.zzc()) {
                                    int size4 = zzguVarZzd2.size();
                                    zzguVarZzd2 = zzguVarZzd2.zzd(size4 + size4);
                                    unsafe2.putObject(obj6, j, zzguVarZzd2);
                                }
                                zzguVar = zzguVarZzd2;
                                switch (iZzp) {
                                    case 18:
                                    case 35:
                                        i37 = i2;
                                        unsafe2 = unsafe2;
                                        i38 = i33;
                                        str4 = str2;
                                        i39 = i36 == true ? 1 : 0;
                                        i40 = i92;
                                        zzfdVar4 = zzfdVar3;
                                        i41 = i13;
                                        if (i15 == 2) {
                                            if (i15 == 1) {
                                                iZzh = i38 + 8;
                                                int i913 = zzfe.zza;
                                                zzfzVar = (zzfz) zzguVar;
                                                zzfzVar.zzf(Double.longBitsToDouble(zzfe.zzp(bArr, i38)));
                                                while (iZzh < i37) {
                                                    iZzi = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                    if (i39 == zzfdVar4.zza) {
                                                        zzfzVar.zzf(Double.longBitsToDouble(zzfe.zzp(bArr, iZzi)));
                                                        iZzh = iZzi + 8;
                                                    }
                                                }
                                            }
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            int i914 = zzfe.zza;
                                            zzfzVar2 = (zzfz) zzguVar;
                                            iZzh = zzfe.zzi(bArr, i38, zzfdVar4);
                                            i42 = zzfdVar4.zza;
                                            if (i42 >= 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i42 <= bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i43 = iZzh + i42;
                                            zzfzVar2.zzg(zzfzVar2.size() + (i42 >> 3));
                                            while (iZzh < i43) {
                                                zzfzVar2.zzf(Double.longBitsToDouble(zzfe.zzp(bArr, iZzh)));
                                                iZzh += 8;
                                            }
                                            if (iZzh != i43) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str2 = str4;
                                        i49 = i40;
                                        i13 = i41;
                                        i33 = i38;
                                        zzhuVar2 = this;
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        i37 = i2;
                                        unsafe2 = unsafe2;
                                        i38 = i33;
                                        str4 = str2;
                                        i39 = i36 == true ? 1 : 0;
                                        i40 = i92;
                                        zzfdVar4 = zzfdVar3;
                                        i41 = i13;
                                        if (i15 == 2) {
                                            if (i15 == 5) {
                                                iZzh = i38 + 4;
                                                int i915 = zzfe.zza;
                                                zzgjVar = (zzgj) zzguVar;
                                                zzgjVar.zzf(Float.intBitsToFloat(zzfe.zzb(bArr, i38)));
                                                while (iZzh < i37) {
                                                    iZzi2 = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                    if (i39 == zzfdVar4.zza) {
                                                        zzgjVar.zzf(Float.intBitsToFloat(zzfe.zzb(bArr, iZzi2)));
                                                        iZzh = iZzi2 + 4;
                                                    }
                                                }
                                            }
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            int i916 = zzfe.zza;
                                            zzgjVar2 = (zzgj) zzguVar;
                                            iZzh = zzfe.zzi(bArr, i38, zzfdVar4);
                                            i44 = zzfdVar4.zza;
                                            if (i44 >= 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i44 <= bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i45 = iZzh + i44;
                                            zzgjVar2.zzg(zzgjVar2.size() + (i44 >> 2));
                                            while (iZzh < i45) {
                                                zzgjVar2.zzf(Float.intBitsToFloat(zzfe.zzb(bArr, iZzh)));
                                                iZzh += 4;
                                            }
                                            if (iZzh != i45) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str2 = str4;
                                        i49 = i40;
                                        i13 = i41;
                                        i33 = i38;
                                        zzhuVar2 = this;
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i37 = i2;
                                        unsafe2 = unsafe2;
                                        i38 = i33;
                                        str4 = str2;
                                        i39 = i36 == true ? 1 : 0;
                                        i40 = i92;
                                        zzfdVar4 = zzfdVar3;
                                        i41 = i13;
                                        if (i15 == 2) {
                                            if (i15 == 0) {
                                                int i1010 = zzfe.zza;
                                                zzhjVar = (zzhj) zzguVar;
                                                iZzh = zzfe.zzl(bArr, i38, zzfdVar4);
                                                zzhjVar.zzf(zzfdVar4.zzb);
                                                while (iZzh < i37) {
                                                    iZzi3 = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                    if (i39 == zzfdVar4.zza) {
                                                        iZzh = zzfe.zzl(bArr, iZzi3, zzfdVar4);
                                                        zzhjVar.zzf(zzfdVar4.zzb);
                                                    }
                                                }
                                            }
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            int i1011 = zzfe.zza;
                                            zzhjVar2 = (zzhj) zzguVar;
                                            iZzh = zzfe.zzi(bArr, i38, zzfdVar4);
                                            i46 = zzfdVar4.zza;
                                            if (i46 >= 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i46 <= bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i47 = i46 + iZzh;
                                            while (iZzh < i47) {
                                                iZzh = zzfe.zzl(bArr, iZzh, zzfdVar4);
                                                zzhjVar2.zzf(zzfdVar4.zzb);
                                            }
                                            if (iZzh != i47) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str2 = str4;
                                        i49 = i40;
                                        i13 = i41;
                                        i33 = i38;
                                        zzhuVar2 = this;
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i37 = i2;
                                        unsafe4 = unsafe2;
                                        zzfdVar5 = zzfdVar3;
                                        i38 = i33;
                                        i41 = i13;
                                        str4 = str2;
                                        i48 = i36 == true ? 1 : 0;
                                        i40 = i92;
                                        if (i15 == 2) {
                                            if (i15 == 0) {
                                                i39 = i48 == true ? 1 : 0;
                                                unsafe2 = unsafe4;
                                                zzfdVar4 = zzfdVar5;
                                                iZzh = zzfe.zzk(i48 == true ? 1 : 0, bArr, i38, i2, zzguVar, zzfdVar);
                                                str2 = str4;
                                                i49 = i40;
                                                i33 = i38;
                                                i13 = i41;
                                            }
                                            unsafe2 = unsafe4;
                                            i39 = i48;
                                            zzfdVar4 = zzfdVar5;
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            iZzf = zzfe.zzf(bArr, i38, zzguVar, zzfdVar5);
                                            unsafe2 = unsafe4;
                                            i39 = i48;
                                            iZzh = iZzf;
                                            zzfdVar4 = zzfdVar5;
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                        }
                                        zzhuVar2 = this;
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i37 = i2;
                                        unsafe4 = unsafe2;
                                        zzfdVar5 = zzfdVar3;
                                        i38 = i33;
                                        i41 = i13;
                                        str4 = str2;
                                        i48 = i36 == true ? 1 : 0;
                                        i40 = i92;
                                        if (i15 == 2) {
                                            if (i15 == 1) {
                                                iZzf = i38 + 8;
                                                int i1012 = zzfe.zza;
                                                zzhjVar3 = (zzhj) zzguVar;
                                                zzhjVar3.zzf(zzfe.zzp(bArr, i38));
                                                while (iZzf < i37) {
                                                    iZzi4 = zzfe.zzi(bArr, iZzf, zzfdVar5);
                                                    if (i48 == zzfdVar5.zza) {
                                                        zzhjVar3.zzf(zzfe.zzp(bArr, iZzi4));
                                                        iZzf = iZzi4 + 8;
                                                    }
                                                }
                                            }
                                            unsafe2 = unsafe4;
                                            i39 = i48;
                                            zzfdVar4 = zzfdVar5;
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            int i1013 = zzfe.zza;
                                            zzhjVar4 = (zzhj) zzguVar;
                                            iZzf = zzfe.zzi(bArr, i38, zzfdVar5);
                                            i50 = zzfdVar5.zza;
                                            if (i50 >= 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i50 <= bArr.length - iZzf) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i51 = iZzf + i50;
                                            zzhjVar4.zzg(zzhjVar4.size() + (i50 >> 3));
                                            while (iZzf < i51) {
                                                zzhjVar4.zzf(zzfe.zzp(bArr, iZzf));
                                                iZzf += 8;
                                            }
                                            if (iZzf != i51) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        unsafe2 = unsafe4;
                                        i39 = i48;
                                        iZzh = iZzf;
                                        zzfdVar4 = zzfdVar5;
                                        str2 = str4;
                                        i49 = i40;
                                        i13 = i41;
                                        i33 = i38;
                                        zzhuVar2 = this;
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i37 = i2;
                                        unsafe4 = unsafe2;
                                        zzfdVar5 = zzfdVar3;
                                        i38 = i33;
                                        i41 = i13;
                                        str4 = str2;
                                        i48 = i36 == true ? 1 : 0;
                                        i40 = i92;
                                        if (i15 == 2) {
                                            if (i15 == 5) {
                                                iZzf = i38 + 4;
                                                int i1014 = zzfe.zza;
                                                zzgqVar = (zzgq) zzguVar;
                                                zzgqVar.zzh(zzfe.zzb(bArr, i38));
                                                while (iZzf < i37) {
                                                    iZzi5 = zzfe.zzi(bArr, iZzf, zzfdVar5);
                                                    if (i48 == zzfdVar5.zza) {
                                                        zzgqVar.zzh(zzfe.zzb(bArr, iZzi5));
                                                        iZzf = iZzi5 + 4;
                                                    }
                                                }
                                            }
                                            unsafe2 = unsafe4;
                                            i39 = i48;
                                            zzfdVar4 = zzfdVar5;
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            int i1015 = zzfe.zza;
                                            zzgqVar2 = (zzgq) zzguVar;
                                            iZzf = zzfe.zzi(bArr, i38, zzfdVar5);
                                            i52 = zzfdVar5.zza;
                                            if (i52 >= 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i52 <= bArr.length - iZzf) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i53 = iZzf + i52;
                                            zzgqVar2.zzi(zzgqVar2.size() + (i52 >> 2));
                                            while (iZzf < i53) {
                                                zzgqVar2.zzh(zzfe.zzb(bArr, iZzf));
                                                iZzf += 4;
                                            }
                                            if (iZzf != i53) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        unsafe2 = unsafe4;
                                        i39 = i48;
                                        iZzh = iZzf;
                                        zzfdVar4 = zzfdVar5;
                                        str2 = str4;
                                        i49 = i40;
                                        i13 = i41;
                                        i33 = i38;
                                        zzhuVar2 = this;
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i37 = i2;
                                        unsafe4 = unsafe2;
                                        zzfdVar5 = zzfdVar3;
                                        i38 = i33;
                                        i41 = i13;
                                        str4 = str2;
                                        i48 = i36 == true ? 1 : 0;
                                        i40 = i92;
                                        if (i15 == 2) {
                                            if (i15 == 0) {
                                                int i1016 = zzfe.zza;
                                                zzffVar = (zzff) zzguVar;
                                                iZzf = zzfe.zzl(bArr, i38, zzfdVar5);
                                                if (zzfdVar5.zzb != 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                zzffVar.zze(z3);
                                                while (iZzf < i37) {
                                                    iZzi6 = zzfe.zzi(bArr, iZzf, zzfdVar5);
                                                    if (i48 == zzfdVar5.zza) {
                                                        iZzf = zzfe.zzl(bArr, iZzi6, zzfdVar5);
                                                        if (zzfdVar5.zzb != 0) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        zzffVar.zze(z4);
                                                    }
                                                }
                                            }
                                            unsafe2 = unsafe4;
                                            i39 = i48;
                                            zzfdVar4 = zzfdVar5;
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            int i1017 = zzfe.zza;
                                            zzffVar2 = (zzff) zzguVar;
                                            iZzf = zzfe.zzi(bArr, i38, zzfdVar5);
                                            i54 = zzfdVar5.zza;
                                            if (i54 >= 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i54 <= bArr.length - iZzf) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i55 = i54 + iZzf;
                                            while (iZzf < i55) {
                                                iZzf = zzfe.zzl(bArr, iZzf, zzfdVar5);
                                                if (zzfdVar5.zzb != 0) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                zzffVar2.zze(z5);
                                            }
                                            if (iZzf != i55) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        unsafe2 = unsafe4;
                                        i39 = i48;
                                        iZzh = iZzf;
                                        zzfdVar4 = zzfdVar5;
                                        str2 = str4;
                                        i49 = i40;
                                        i13 = i41;
                                        i33 = i38;
                                        zzhuVar2 = this;
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    case 26:
                                        i37 = i2;
                                        unsafe4 = unsafe2;
                                        zzfdVar5 = zzfdVar3;
                                        i38 = i33;
                                        i41 = i13;
                                        str4 = str2;
                                        i48 = i36 == true ? 1 : 0;
                                        i40 = i92;
                                        if (i15 == 2) {
                                            if ((j2 & 536870912) == 0) {
                                                iZzi8 = zzfe.zzi(bArr, i38, zzfdVar5);
                                                i60 = zzfdVar5.zza;
                                                if (i60 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i60 == 0) {
                                                    obj3 = "";
                                                    zzguVar.add(obj3);
                                                } else {
                                                    obj3 = "";
                                                    zzguVar.add(new String(bArr, iZzi8, i60, StandardCharsets.UTF_8));
                                                    iZzi8 += i60;
                                                }
                                                while (iZzi8 < i37) {
                                                    iZzi9 = zzfe.zzi(bArr, iZzi8, zzfdVar5);
                                                    if (i48 == zzfdVar5.zza) {
                                                        iZzi8 = zzfe.zzi(bArr, iZzi9, zzfdVar5);
                                                        i61 = zzfdVar5.zza;
                                                        if (i61 >= 0) {
                                                            throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i61 == 0) {
                                                            zzguVar.add(obj3);
                                                        } else {
                                                            zzguVar.add(new String(bArr, iZzi8, i61, StandardCharsets.UTF_8));
                                                            iZzi8 += i61;
                                                        }
                                                    } else {
                                                        i39 = i48 == true ? 1 : 0;
                                                        iZzh = iZzi8;
                                                        unsafe2 = unsafe4;
                                                    }
                                                }
                                                i39 = i48 == true ? 1 : 0;
                                                iZzh = iZzi8;
                                                unsafe2 = unsafe4;
                                            } else {
                                                iZzf = zzfe.zzi(bArr, i38, zzfdVar5);
                                                i56 = zzfdVar5.zza;
                                                if (i56 >= 0) {
                                                    throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i56 == 0) {
                                                    zzguVar.add("");
                                                } else {
                                                    i57 = iZzf + i56;
                                                    if (zzjc.zzb(bArr, iZzf, i57)) {
                                                        throw new zzhb("Protocol message had invalid UTF-8.");
                                                    }
                                                    zzguVar.add(new String(bArr, iZzf, i56, StandardCharsets.UTF_8));
                                                    iZzf = i57;
                                                }
                                                while (iZzf < i37) {
                                                    iZzi7 = zzfe.zzi(bArr, iZzf, zzfdVar5);
                                                    if (i48 == zzfdVar5.zza) {
                                                        iZzf = zzfe.zzi(bArr, iZzi7, zzfdVar5);
                                                        i58 = zzfdVar5.zza;
                                                        if (i58 >= 0) {
                                                            throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i58 == 0) {
                                                            zzguVar.add("");
                                                        } else {
                                                            i59 = iZzf + i58;
                                                            if (zzjc.zzb(bArr, iZzf, i59)) {
                                                                throw new zzhb("Protocol message had invalid UTF-8.");
                                                            }
                                                            zzguVar.add(new String(bArr, iZzf, i58, StandardCharsets.UTF_8));
                                                            iZzf = i59;
                                                        }
                                                    } else {
                                                        unsafe2 = unsafe4;
                                                        i39 = i48;
                                                        iZzh = iZzf;
                                                    }
                                                }
                                                unsafe2 = unsafe4;
                                                i39 = i48;
                                                iZzh = iZzf;
                                            }
                                            zzfdVar4 = zzfdVar5;
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            i39 = i48 == true ? 1 : 0;
                                            unsafe2 = unsafe4;
                                            zzfdVar4 = zzfdVar5;
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        }
                                        break;
                                    case 27:
                                        unsafe5 = unsafe2;
                                        zzfdVar3 = zzfdVar3;
                                        i62 = i36 == true ? 1 : 0;
                                        if (i15 == 2) {
                                            i37 = i2;
                                            int iZze2 = zzfe.zze(zzhuVar2.zzt(i13), i62 == true ? 1 : 0, bArr, i33, i2, zzguVar, zzfdVar);
                                            str2 = str2;
                                            i49 = i92;
                                            unsafe2 = unsafe5;
                                            zzfdVar4 = zzfdVar3;
                                            i13 = i13;
                                            zzhuVar2 = this;
                                            i39 = i62 == true ? 1 : 0;
                                            iZzh = iZze2;
                                        } else {
                                            i37 = i2;
                                            zzhuVar2 = this;
                                            i13 = i13;
                                            i49 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            i39 = i62;
                                            unsafe2 = unsafe5;
                                            iZzh = i33;
                                        }
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    case 28:
                                        unsafe5 = unsafe2;
                                        zzfdVar3 = zzfdVar3;
                                        i62 = i36 == true ? 1 : 0;
                                        if (i15 == 2) {
                                            iZzh = zzfe.zzi(bArr, i33, zzfdVar3);
                                            i63 = zzfdVar3.zza;
                                            if (i63 >= 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i63 <= bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i63 == 0) {
                                                zzguVar.add(zzfp.zza);
                                            } else {
                                                zzguVar.add(zzfp.zzk(bArr, iZzh, i63));
                                                iZzh += i63;
                                            }
                                            while (iZzh < i2) {
                                                iZzi10 = zzfe.zzi(bArr, iZzh, zzfdVar3);
                                                if (i62 == zzfdVar3.zza) {
                                                    i37 = i2;
                                                    i13 = i13;
                                                    i49 = i92;
                                                    zzfdVar4 = zzfdVar3;
                                                    i39 = i62;
                                                    unsafe2 = unsafe5;
                                                    if (iZzh != i33) {
                                                        i33 = i33;
                                                        i2 = i37;
                                                        i86 = i39;
                                                        zzfdVar6 = zzfdVar4;
                                                        i85 = i13;
                                                        i87 = i9;
                                                        i84 = 0;
                                                        i88 = i49;
                                                        i89 = i10;
                                                        obj6 = obj;
                                                        unsafe8 = unsafe2;
                                                    } else {
                                                        i33 = i33;
                                                        obj = obj;
                                                        i8 = iZzh;
                                                        i86 = i39;
                                                        unsafe = unsafe2;
                                                        zzfdVar2 = zzfdVar4;
                                                        i11 = i49;
                                                        str = str2;
                                                    }
                                                    break;
                                                } else {
                                                    iZzh = zzfe.zzi(bArr, iZzi10, zzfdVar3);
                                                    i64 = zzfdVar3.zza;
                                                    if (i64 >= 0) {
                                                        throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i64 <= bArr.length - iZzh) {
                                                        throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i64 == 0) {
                                                        zzguVar.add(zzfp.zza);
                                                    } else {
                                                        zzguVar.add(zzfp.zzk(bArr, iZzh, i64));
                                                        iZzh += i64;
                                                    }
                                                }
                                            }
                                            i37 = i2;
                                            i13 = i13;
                                            i49 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            i39 = i62;
                                            unsafe2 = unsafe5;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            i37 = i2;
                                            i13 = i13;
                                            i49 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            i39 = i62;
                                            unsafe2 = unsafe5;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i65 = i2;
                                        i62 = i36 == true ? 1 : 0;
                                        if (i15 == 2) {
                                            if (i15 == 0) {
                                                unsafe5 = unsafe2;
                                                iZzk = zzfe.zzk(i62 == true ? 1 : 0, bArr, i33, i2, zzguVar, zzfdVar);
                                            }
                                            i39 = i62;
                                            i37 = i65;
                                            i49 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            iZzk = zzfe.zzf(bArr, i33, zzguVar, zzfdVar3);
                                            unsafe5 = unsafe2;
                                        }
                                        zzgsVarZzs = zzhuVar2.zzs(i13);
                                        zziqVar = zzhuVar2.zzl;
                                        int i1018 = zzic.zza;
                                        if (zzgsVarZzs != null) {
                                            i66 = iZzk;
                                            i67 = i13;
                                        } else if (zzguVar instanceof RandomAccess) {
                                            size2 = zzguVar.size();
                                            i66 = iZzk;
                                            objZzn2 = null;
                                            i68 = 0;
                                            i69 = 0;
                                            while (i68 < size2) {
                                                int i1019 = i13;
                                                iIntValue2 = ((Integer) zzguVar.get(i68)).intValue();
                                                if (zzgsVarZzs.zza(iIntValue2)) {
                                                    if (i68 != i69) {
                                                        zzguVar.set(i69, Integer.valueOf(iIntValue2));
                                                    }
                                                    i69++;
                                                } else {
                                                    objZzn2 = zzic.zzn(obj6, i92, iIntValue2, objZzn2, zziqVar);
                                                }
                                                i68++;
                                                i13 = i1019;
                                            }
                                            i67 = i13;
                                            if (i69 != size2) {
                                                zzguVar.subList(i69, size2).clear();
                                            }
                                        } else {
                                            i66 = iZzk;
                                            i67 = i13;
                                            it = zzguVar.iterator();
                                            objZzn = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!zzgsVarZzs.zza(iIntValue)) {
                                                    objZzn = zzic.zzn(obj6, i92, iIntValue, objZzn, zziqVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        i37 = i65;
                                        iZzh = i66;
                                        i13 = i67;
                                        i49 = i92;
                                        zzfdVar4 = zzfdVar3;
                                        i39 = i62;
                                        unsafe2 = unsafe5;
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i65 = i2;
                                        i62 = i36 == true ? 1 : 0;
                                        if (i15 == 2) {
                                            if (i15 == 0) {
                                                int i1120 = zzfe.zza;
                                                zzgqVar3 = (zzgq) zzguVar;
                                                iZzi11 = zzfe.zzi(bArr, i33, zzfdVar3);
                                                zzgqVar3.zzh(zzft.zzb(zzfdVar3.zza));
                                                while (iZzi11 < i65) {
                                                    iZzi12 = zzfe.zzi(bArr, iZzi11, zzfdVar3);
                                                    if (i62 == zzfdVar3.zza) {
                                                        iZzi11 = zzfe.zzi(bArr, iZzi12, zzfdVar3);
                                                        zzgqVar3.zzh(zzft.zzb(zzfdVar3.zza));
                                                    }
                                                }
                                            }
                                            i39 = i62;
                                            i37 = i65;
                                            i49 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            int i1121 = zzfe.zza;
                                            zzgqVar4 = (zzgq) zzguVar;
                                            iZzi11 = zzfe.zzi(bArr, i33, zzfdVar3);
                                            i70 = zzfdVar3.zza;
                                            if (i70 >= 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i70 <= bArr.length - iZzi11) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i71 = i70 + iZzi11;
                                            while (iZzi11 < i71) {
                                                iZzi11 = zzfe.zzi(bArr, iZzi11, zzfdVar3);
                                                zzgqVar4.zzh(zzft.zzb(zzfdVar3.zza));
                                            }
                                            if (iZzi11 != i71) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i39 = i62;
                                        i37 = i65;
                                        iZzh = iZzi11;
                                        i49 = i92;
                                        zzfdVar4 = zzfdVar3;
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        if (i15 == 2) {
                                            int i1122 = zzfe.zza;
                                            zzhjVar6 = (zzhj) zzguVar;
                                            iZzi14 = zzfe.zzi(bArr, i33, zzfdVar3);
                                            i72 = zzfdVar3.zza;
                                            if (i72 >= 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i72 <= bArr.length - iZzi14) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i73 = i72 + iZzi14;
                                            while (iZzi14 < i73) {
                                                iZzi14 = zzfe.zzl(bArr, iZzi14, zzfdVar3);
                                                zzhjVar6.zzf(zzft.zzc(zzfdVar3.zzb));
                                            }
                                            if (iZzi14 == i73) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i37 = i2;
                                            iZzh = iZzi14;
                                            i39 = i36 == true ? 1 : 0;
                                        } else if (i15 == 0) {
                                            i37 = i2;
                                            i39 = i36 == true ? 1 : 0;
                                            i49 = i92;
                                            zzfdVar4 = zzfdVar3;
                                            iZzh = i33;
                                            if (iZzh != i33) {
                                                i33 = i33;
                                                i2 = i37;
                                                i86 = i39;
                                                zzfdVar6 = zzfdVar4;
                                                i85 = i13;
                                                i87 = i9;
                                                i84 = 0;
                                                i88 = i49;
                                                i89 = i10;
                                                obj6 = obj;
                                                unsafe8 = unsafe2;
                                            } else {
                                                i33 = i33;
                                                obj = obj;
                                                i8 = iZzh;
                                                i86 = i39;
                                                unsafe = unsafe2;
                                                zzfdVar2 = zzfdVar4;
                                                i11 = i49;
                                                str = str2;
                                            }
                                        } else {
                                            int i1123 = zzfe.zza;
                                            zzhjVar5 = (zzhj) zzguVar;
                                            iZzi11 = zzfe.zzl(bArr, i33, zzfdVar3);
                                            zzhjVar5.zzf(zzft.zzc(zzfdVar3.zzb));
                                            i65 = i2;
                                            while (true) {
                                                if (iZzi11 < i65) {
                                                    iZzi13 = zzfe.zzi(bArr, iZzi11, zzfdVar3);
                                                    i62 = i36;
                                                    if (i62 == zzfdVar3.zza) {
                                                        iZzi11 = zzfe.zzl(bArr, iZzi13, zzfdVar3);
                                                        zzhjVar5.zzf(zzft.zzc(zzfdVar3.zzb));
                                                        i36 = i62 == true ? 1 : 0;
                                                    }
                                                } else {
                                                    i62 = i36;
                                                }
                                            }
                                            i39 = i62;
                                            i37 = i65;
                                            iZzh = iZzi11;
                                        }
                                        i49 = i92;
                                        zzfdVar4 = zzfdVar3;
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                    default:
                                        i37 = i2;
                                        unsafe2 = unsafe2;
                                        i38 = i33;
                                        str4 = str2;
                                        i39 = i36 == true ? 1 : 0;
                                        i40 = i92;
                                        zzfdVar4 = zzfdVar3;
                                        i41 = i13;
                                        if (i15 == 3) {
                                            i74 = ((i39 == true ? 1 : 0) & (-8)) | 4;
                                            zzhuVar2 = this;
                                            zzibVarZzt = zzhuVar2.zzt(i41);
                                            i49 = i40;
                                            i33 = i38;
                                            str2 = str4;
                                            i13 = i41;
                                            iZzh = zzfe.zzc(zzibVarZzt, bArr, i38, i2, i74, zzfdVar);
                                            zzguVar.add(zzfdVar4.zzc);
                                            while (iZzh < i37) {
                                                iZzi15 = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                if (i39 == zzfdVar4.zza) {
                                                    iZzh = zzfe.zzc(zzibVarZzt, bArr, iZzi15, i2, i74, zzfdVar);
                                                    zzguVar.add(zzfdVar4.zzc);
                                                }
                                            }
                                        } else {
                                            str2 = str4;
                                            i49 = i40;
                                            i13 = i41;
                                            i33 = i38;
                                            zzhuVar2 = this;
                                            iZzh = i33;
                                        }
                                        if (iZzh != i33) {
                                            i33 = i33;
                                            i2 = i37;
                                            i86 = i39;
                                            zzfdVar6 = zzfdVar4;
                                            i85 = i13;
                                            i87 = i9;
                                            i84 = 0;
                                            i88 = i49;
                                            i89 = i10;
                                            obj6 = obj;
                                            unsafe8 = unsafe2;
                                        } else {
                                            i33 = i33;
                                            obj = obj;
                                            i8 = iZzh;
                                            i86 = i39;
                                            unsafe = unsafe2;
                                            zzfdVar2 = zzfdVar4;
                                            i11 = i49;
                                            str = str2;
                                        }
                                        break;
                                }
                            } else {
                                zzfdVar6 = zzfdVar3;
                                unsafe6 = unsafe2;
                                i34 = i92;
                                z6 = z ? 1 : 0;
                                i13 = i13;
                                if (iZzp == 50) {
                                    i76 = i13;
                                    j3 = iArr[i13 + 2] & 1048575;
                                    switch (iZzp) {
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            obj = obj;
                                            if (i15 == 1) {
                                                iZzi16 = i77 + 8;
                                                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzfe.zzp(bArr, i77))));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzi16 = i77;
                                            }
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i11114 = iZzi16;
                                                i88 = i11;
                                                iZzh = i11114;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case Elf64.Ehdr.E_EHSIZE /* 52 */:
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            obj = obj;
                                            if (i15 == 5) {
                                                iZzi16 = i77 + 4;
                                                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzfe.zzb(bArr, i77))));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzi16 = i77;
                                            }
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i11115 = iZzi16;
                                                i88 = i11;
                                                iZzh = i11115;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case 53:
                                        case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            obj = obj;
                                            if (i15 == 0) {
                                                iZzl2 = zzfe.zzl(bArr, i77, zzfdVar2);
                                                unsafe.putObject(obj, j, Long.valueOf(zzfdVar2.zzb));
                                                unsafe.putInt(obj, j3, i11);
                                                iZzi16 = iZzl2;
                                            } else {
                                                iZzi16 = i77;
                                            }
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i11116 = iZzi16;
                                                i88 = i11;
                                                iZzh = i11116;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case 55:
                                        case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            obj = obj;
                                            if (i15 == 0) {
                                                iZzi16 = zzfe.zzi(bArr, i77, zzfdVar2);
                                                unsafe.putObject(obj, j, Integer.valueOf(zzfdVar2.zza));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzi16 = i77;
                                            }
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i11117 = iZzi16;
                                                i88 = i11;
                                                iZzh = i11117;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case 56:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            obj = obj;
                                            if (i15 == 1) {
                                                iZzi16 = i77 + 8;
                                                unsafe.putObject(obj, j, Long.valueOf(zzfe.zzp(bArr, i77)));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzi16 = i77;
                                            }
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i11118 = iZzi16;
                                                i88 = i11;
                                                iZzh = i11118;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            obj = obj;
                                            if (i15 == 5) {
                                                iZzi16 = i77 + 4;
                                                unsafe.putObject(obj, j, Integer.valueOf(zzfe.zzb(bArr, i77)));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzi16 = i77;
                                            }
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i11119 = iZzi16;
                                                i88 = i11;
                                                iZzh = i11119;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            obj = obj;
                                            if (i15 == 0) {
                                                iZzl2 = zzfe.zzl(bArr, i77, zzfdVar2);
                                                if (zzfdVar2.zzb != 0) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                unsafe.putObject(obj, j, Boolean.valueOf(z11));
                                                unsafe.putInt(obj, j3, i11);
                                                iZzi16 = iZzl2;
                                            } else {
                                                iZzi16 = i77;
                                            }
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i111110 = iZzi16;
                                                i88 = i11;
                                                iZzh = i111110;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case 59:
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            obj = obj;
                                            if (i15 == 2) {
                                                iZzi16 = zzfe.zzi(bArr, i77, zzfdVar2);
                                                i78 = zzfdVar2.zza;
                                                if (i78 == 0) {
                                                    unsafe.putObject(obj, j, "");
                                                } else {
                                                    i79 = i16 & 536870912;
                                                    i80 = iZzi16 + i78;
                                                    if (i79 == 0) {
                                                    }
                                                    unsafe.putObject(obj, j, new String(bArr, iZzi16, i78, StandardCharsets.UTF_8));
                                                    iZzi16 = i80;
                                                }
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzi16 = i77;
                                            }
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i111111 = iZzi16;
                                                i88 = i11;
                                                iZzh = i111111;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case 60:
                                            obj5 = obj;
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i81 = i76;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            if (i15 == 2) {
                                                Object objZzx3 = zzx(obj5, i11, i81);
                                                int iZzn2 = zzfe.zzn(objZzx3, zzt(i81), bArr, i77, i2, zzfdVar);
                                                zzF(obj5, i11, i81, objZzx3);
                                                iZzi16 = iZzn2;
                                                i83 = i86 == true ? 1 : 0;
                                                obj = obj5;
                                                i76 = i81;
                                            } else {
                                                i76 = i81;
                                                obj = obj5;
                                                iZzi16 = i77;
                                            }
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i111112 = iZzi16;
                                                i88 = i11;
                                                iZzh = i111112;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                            obj5 = obj;
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i81 = i76;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            if (i15 == 2) {
                                                iZzi16 = zzfe.zza(bArr, i77, zzfdVar2);
                                                unsafe.putObject(obj5, j, zzfdVar2.zzc);
                                                unsafe.putInt(obj5, j3, i11);
                                                i76 = i81;
                                                obj = obj5;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i111113 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i111113;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                            }
                                            i76 = i81;
                                            obj = obj5;
                                            iZzi16 = i77;
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i111114 = iZzi16;
                                                i88 = i11;
                                                iZzh = i111114;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case 63:
                                            obj5 = obj;
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i81 = i76;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            if (i15 == 0) {
                                                iZzi16 = zzfe.zzi(bArr, i77, zzfdVar2);
                                                i82 = zzfdVar2.zza;
                                                zzgsVarZzs2 = zzs(i81);
                                                if (zzgsVarZzs2 != null) {
                                                    unsafe.putObject(obj5, j, Integer.valueOf(i82));
                                                    unsafe.putInt(obj5, j3, i11);
                                                } else {
                                                    unsafe.putObject(obj5, j, Integer.valueOf(i82));
                                                    unsafe.putInt(obj5, j3, i11);
                                                }
                                                i76 = i81;
                                                obj = obj5;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i111115 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i111115;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                            }
                                            i76 = i81;
                                            obj = obj5;
                                            iZzi16 = i77;
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i111116 = iZzi16;
                                                i88 = i11;
                                                iZzh = i111116;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case 66:
                                            obj5 = obj;
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i81 = i76;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            if (i15 == 0) {
                                                iZzi16 = zzfe.zzi(bArr, i77, zzfdVar2);
                                                unsafe.putObject(obj5, j, Integer.valueOf(zzft.zzb(zzfdVar2.zza)));
                                                unsafe.putInt(obj5, j3, i11);
                                                i76 = i81;
                                                obj = obj5;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i111117 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i111117;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                            }
                                            i76 = i81;
                                            obj = obj5;
                                            iZzi16 = i77;
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i111118 = iZzi16;
                                                i88 = i11;
                                                iZzh = i111118;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                        case 67:
                                            obj5 = obj;
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i81 = i76;
                                            i11 = i34;
                                            if (i15 == 0) {
                                                int iZzl6 = zzfe.zzl(bArr, i77, zzfdVar2);
                                                unsafe = unsafe6;
                                                unsafe.putObject(obj5, j, Long.valueOf(zzft.zzc(zzfdVar2.zzb)));
                                                unsafe.putInt(obj5, j3, i11);
                                                iZzi16 = iZzl6;
                                                i76 = i81;
                                                obj = obj5;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i111119 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i111119;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                            } else {
                                                unsafe = unsafe6;
                                                i76 = i81;
                                                obj = obj5;
                                                iZzi16 = i77;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i1111110 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i1111110;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                            }
                                            break;
                                        case 68:
                                            if (i15 == 3) {
                                                int i128 = ((z6 ? 1 : 0) & (-8)) | 4;
                                                obj5 = obj;
                                                i86 = z6 ? 1 : 0;
                                                Object objZzx4 = zzx(obj5, i34, i76);
                                                str = str2;
                                                zzfdVar2 = zzfdVar6;
                                                i11 = i34;
                                                int iZzm4 = zzfe.zzm(objZzx4, zzt(i76), bArr, i33, i2, i128, zzfdVar);
                                                zzF(obj5, i11, i76, objZzx4);
                                                i77 = i33;
                                                i76 = i76;
                                                iZzi16 = iZzm4;
                                                unsafe = unsafe6;
                                                obj = obj5;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i1111111 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i1111111;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                            } else {
                                                str = str2;
                                                i86 = z6 ? 1 : 0;
                                                zzfdVar2 = zzfdVar6;
                                                obj = obj;
                                                i77 = i33;
                                                i11 = i34;
                                                unsafe = unsafe6;
                                                iZzi16 = i77;
                                                if (iZzi16 != i77) {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    obj6 = obj;
                                                    zzfdVar6 = zzfdVar2;
                                                    unsafe8 = unsafe;
                                                    i87 = i9;
                                                    i84 = 0;
                                                    i85 = i76;
                                                    i89 = i10;
                                                    zzhuVar2 = this;
                                                    i2 = i2;
                                                    int i1111112 = iZzi16;
                                                    i88 = i11;
                                                    iZzh = i1111112;
                                                } else {
                                                    i11 = i11;
                                                    i86 = i83;
                                                    i8 = iZzi16;
                                                    i13 = i76;
                                                }
                                            }
                                            break;
                                        default:
                                            str = str2;
                                            i86 = z6 ? 1 : 0;
                                            zzfdVar2 = zzfdVar6;
                                            i77 = i33;
                                            i11 = i34;
                                            unsafe = unsafe6;
                                            obj = obj;
                                            iZzi16 = i77;
                                            if (iZzi16 != i77) {
                                                i11 = i11;
                                                i86 = i83;
                                                obj6 = obj;
                                                zzfdVar6 = zzfdVar2;
                                                unsafe8 = unsafe;
                                                i87 = i9;
                                                i84 = 0;
                                                i85 = i76;
                                                i89 = i10;
                                                zzhuVar2 = this;
                                                i2 = i2;
                                                int i1111113 = iZzi16;
                                                i88 = i11;
                                                iZzh = i1111113;
                                            } else {
                                                i11 = i11;
                                                i86 = i83;
                                                i8 = iZzi16;
                                                i13 = i76;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i15 == 2) {
                                        Object objZzv2 = zzhuVar2.zzv(i13);
                                        object = unsafe6.getObject(obj, j);
                                        if (!((zzhm) object).zze()) {
                                            zzhm zzhmVarZzb2 = zzhm.zza().zzb();
                                            zzhn.zza(zzhmVarZzb2, object);
                                            unsafe6.putObject(obj, j, zzhmVarZzb2);
                                            object = zzhmVarZzb2;
                                        }
                                        zzhk zzhkVarZzc2 = ((zzhl) objZzv2).zzc();
                                        zzhm zzhmVar2 = (zzhm) object;
                                        int iZzi18 = zzfe.zzi(bArr, i33, zzfdVar6);
                                        i75 = zzfdVar6.zza;
                                        if (i75 >= 0) {
                                        }
                                        throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                    }
                                    unsafe3 = unsafe6;
                                    i32 = z6 ? 1 : 0;
                                    str3 = str2;
                                    str = str3;
                                    i86 = i32;
                                    zzfdVar2 = zzfdVar6;
                                    i8 = i33;
                                    i11 = i34;
                                    unsafe = unsafe3;
                                }
                            }
                        } else if (i15 == 2) {
                            zzguVarZzd = (zzgu) unsafe2.getObject(obj6, j);
                            if (!zzguVarZzd.zzc()) {
                                size = zzguVarZzd.size();
                                if (size == 0) {
                                    i35 = 10;
                                } else {
                                    i35 = size + size;
                                }
                                zzguVarZzd = zzguVarZzd.zzd(i35);
                                unsafe2.putObject(obj6, j, zzguVarZzd);
                            }
                            zzib zzibVarZzt3 = zzhuVar2.zzt(i31);
                            i86 = z ? 1 : 0;
                            i2 = i2;
                            unsafe8 = unsafe2;
                            iZzh = zzfe.zze(zzibVarZzt3, z ? 1 : 0, bArr, i30, i2, zzguVarZzd, zzfdVar);
                            i88 = i92;
                            i85 = i31;
                            zzfdVar6 = zzfdVar3;
                            i87 = i9;
                            i84 = 0;
                            i89 = i10;
                        } else {
                            unsafe3 = unsafe2;
                            i13 = i31;
                            i32 = z ? 1 : 0;
                            i33 = i30;
                            zzfdVar6 = zzfdVar3;
                            str3 = str2;
                            i34 = i92;
                            str = str3;
                            i86 = i32;
                            zzfdVar2 = zzfdVar6;
                            i8 = i33;
                            i11 = i34;
                            unsafe = unsafe3;
                        }
                    }
                } else {
                    i8 = iZzj;
                    i9 = i87;
                    i10 = i89;
                    obj = obj6;
                    str = "Failed to parse the message.";
                    i11 = i92;
                    i12 = i84;
                    unsafe = unsafe8;
                    zzfdVar2 = zzfdVar6;
                    i13 = i12;
                }
                if (i86 == i3) {
                }
                if (this.zzh) {
                    zzgcVar = zzfdVar2.zzd;
                    int i129 = zzgc.zzb;
                    int i1210 = zzfc.zza;
                    if (zzgcVar != zzgc.zza) {
                        zzhrVar = this.zzg;
                        int i1211 = zzfe.zza;
                        if (zzgcVar.zza(zzhrVar, i11) == null) {
                            throw null;
                        }
                        i14 = i86;
                        iZzh = zzfe.zzh(i86 == true ? 1 : 0, bArr, i8, i2, zzd(obj), zzfdVar);
                    } else {
                        i14 = i86;
                        iZzh = zzfe.zzh(i14 == true ? 1 : 0, bArr, i8, i2, zzd(obj), zzfdVar);
                    }
                } else {
                    i14 = i86;
                    iZzh = zzfe.zzh(i14 == true ? 1 : 0, bArr, i8, i2, zzd(obj), zzfdVar);
                }
                zzfdVar6 = zzfdVar2;
                zzhuVar2 = this;
                i88 = i11;
                i86 = i14;
                obj6 = obj;
                i85 = i13;
                unsafe8 = unsafe;
                i87 = i9;
                i84 = i12;
                i89 = i10;
                i2 = i2;
            } else {
                obj2 = obj6;
                str = "Failed to parse the message.";
                unsafe = unsafe8;
                i3 = i3;
                zzhuVar = zzhuVar2;
                i4 = iZzh;
                i5 = i86;
            }
        }
        if (i89 != 1048575) {
            unsafe.putInt(obj2, i89, i87);
        }
        zzir zzirVar = null;
        for (int i130 = zzhuVar.zzj; i130 < zzhuVar.zzk; i130++) {
            zzirVar = (zzir) zzu(obj, zzhuVar.zzi[i130], zzirVar, zzhuVar.zzl, obj);
        }
        if (zzirVar != null) {
            ((zzgp) obj2).zzc = zzirVar;
        }
        if (i3 != 0) {
            String str5 = str;
            if (i4 > i2 || i5 != i3) {
                throw new zzhb(str5);
            }
        } else if (i4 != i2) {
            throw new zzhb(str);
        }
        return i4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final Object zze() {
        return ((zzgp) this.zzg).zzs();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void zzf(Object obj) {
        if (zzK(obj)) {
            if (obj instanceof zzgp) {
                zzgp zzgpVar = (zzgp) obj;
                zzgpVar.zzC(Integer.MAX_VALUE);
                zzgpVar.zza = 0;
                zzgpVar.zzA();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzq = zzq(i);
                int i2 = 1048575 & iZzq;
                int iZzp = zzp(iZzq);
                long j = i2;
                if (iZzp != 9) {
                    if (iZzp != 60 && iZzp != 68) {
                        switch (iZzp) {
                            case 17:
                                if (zzH(obj, i)) {
                                    zzt(i).zzf(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                ((zzgu) zzix.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzhm) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzM(obj, iArr[i], i)) {
                        zzt(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzH(obj, i)) {
                    zzt(i).zzf(zzb.getObject(obj, j));
                }
            }
            ((zzgp) obj).zzc.zzh();
            if (this.zzh) {
                ((zzgm) obj).zzb.zzg();
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void zzg(Object obj, Object obj2) {
        zzz(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzic.zzp(this.zzl, obj, obj2);
                if (this.zzh) {
                    zzic.zzo(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
            int iZzq = zzq(i);
            int i2 = 1048575 & iZzq;
            int iZzp = zzp(iZzq);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzp) {
                case 0:
                    if (zzH(obj2, i)) {
                        zzix.zzl(obj, j, zzix.zza(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 1:
                    if (zzH(obj2, i)) {
                        zzix.zzm(obj, j, zzix.zzb(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 2:
                    if (zzH(obj2, i)) {
                        zzix.zzo(obj, j, zzix.zzd(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 3:
                    if (zzH(obj2, i)) {
                        zzix.zzo(obj, j, zzix.zzd(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 4:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 5:
                    if (zzH(obj2, i)) {
                        zzix.zzo(obj, j, zzix.zzd(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 6:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 7:
                    if (zzH(obj2, i)) {
                        zzix.zzk(obj, j, zzix.zzt(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 8:
                    if (zzH(obj2, i)) {
                        zzix.zzp(obj, j, zzix.zzf(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 9:
                    zzA(obj, obj2, i);
                    break;
                case 10:
                    if (zzH(obj2, i)) {
                        zzix.zzp(obj, j, zzix.zzf(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 11:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 12:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 13:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 14:
                    if (zzH(obj2, i)) {
                        zzix.zzo(obj, j, zzix.zzd(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 15:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 16:
                    if (zzH(obj2, i)) {
                        zzix.zzo(obj, j, zzix.zzd(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 17:
                    zzA(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    zzgu zzguVarZzd = (zzgu) zzix.zzf(obj, j);
                    zzgu zzguVar = (zzgu) zzix.zzf(obj2, j);
                    int size = zzguVarZzd.size();
                    int size2 = zzguVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzguVarZzd.zzc()) {
                            zzguVarZzd = zzguVarZzd.zzd(size2 + size);
                        }
                        zzguVarZzd.addAll(zzguVar);
                    }
                    if (size > 0) {
                        zzguVar = zzguVarZzd;
                    }
                    zzix.zzp(obj, j, zzguVar);
                    break;
                case 50:
                    int i4 = zzic.zza;
                    zzix.zzp(obj, j, zzhn.zza(zzix.zzf(obj, j), zzix.zzf(obj2, j)));
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                case Elf64.Ehdr.E_EHSIZE /* 52 */:
                case 53:
                case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                case 55:
                case 56:
                case 57:
                case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                case 59:
                    if (zzM(obj2, i3, i)) {
                        zzix.zzp(obj, j, zzix.zzf(obj2, j));
                        zzD(obj, i3, i);
                    }
                    break;
                case 60:
                    zzB(obj, obj2, i);
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                case 63:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzM(obj2, i3, i)) {
                        zzix.zzp(obj, j, zzix.zzf(obj2, j));
                        zzD(obj, i3, i);
                    }
                    break;
                case 68:
                    zzB(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzfd zzfdVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzfdVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void zzi(Object obj, zzji zzjiVar) throws IOException {
        Map.Entry entry;
        int i;
        int i2;
        int i3;
        Map.Entry entry2;
        if (this.zzh) {
            zzgh zzghVar = ((zzgm) obj).zzb;
            if (zzghVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzghVar.zzf().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < iArr.length) {
            int iZzq = zzq(i7);
            int iZzp = zzp(iZzq);
            int i8 = iArr[i7];
            if (iZzp <= 17) {
                int i9 = iArr[i7 + 2];
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i6 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i9 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = iZzq & i4;
            switch (iZzp) {
                case 0:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzf(i8, zzix.zza(obj, j));
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 1:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzo(i8, zzix.zzb(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 2:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzt(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 3:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzL(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 4:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzr(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 5:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzm(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 6:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzk(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 7:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzb(i8, zzix.zzt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 8:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzP(i8, unsafe.getObject(obj, j), zzjiVar);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 9:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzw(i8, unsafe.getObject(obj, j), zzt(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 10:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzd(i8, (zzfp) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 11:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzJ(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 12:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzi(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 13:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzy(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 14:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzA(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 15:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzC(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 16:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzE(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 17:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzq(i8, unsafe.getObject(obj, j), zzt(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 18:
                    zzic.zzr(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 19:
                    zzic.zzv(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 20:
                    zzic.zzx(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 21:
                    zzic.zzD(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 22:
                    zzic.zzw(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 23:
                    zzic.zzu(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 24:
                    zzic.zzt(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 25:
                    zzic.zzq(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 26:
                    int i11 = iArr[i7];
                    List list = (List) unsafe.getObject(obj, j);
                    int i12 = zzic.zza;
                    if (list != null && !list.isEmpty()) {
                        zzjiVar.zzI(i11, list);
                    }
                    break;
                case 27:
                    int i13 = iArr[i7];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzib zzibVarZzt = zzt(i7);
                    int i14 = zzic.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i15 = 0; i15 < list2.size(); i15++) {
                            ((zzfy) zzjiVar).zzw(i13, list2.get(i15), zzibVarZzt);
                        }
                    }
                    break;
                case 28:
                    int i16 = iArr[i7];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i17 = zzic.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzjiVar.zze(i16, list3);
                    }
                    break;
                case 29:
                    zzic.zzC(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 30:
                    zzic.zzs(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 31:
                    zzic.zzy(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 32:
                    zzic.zzz(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 33:
                    zzic.zzA(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 34:
                    zzic.zzB(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 35:
                    zzic.zzr(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 36:
                    zzic.zzv(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 37:
                    zzic.zzx(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 38:
                    zzic.zzD(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 39:
                    zzic.zzw(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 40:
                    zzic.zzu(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 41:
                    zzic.zzt(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 42:
                    zzic.zzq(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 43:
                    zzic.zzC(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 44:
                    zzic.zzs(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 45:
                    zzic.zzy(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 46:
                    zzic.zzz(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 47:
                    zzic.zzA(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 48:
                    zzic.zzB(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    int i18 = iArr[i7];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzib zzibVarZzt2 = zzt(i7);
                    int i19 = zzic.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            ((zzfy) zzjiVar).zzq(i18, list4.get(i20), zzibVarZzt2);
                        }
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zzjiVar.zzv(i8, ((zzhl) zzv(i7)).zzc(), (zzhm) object);
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzf(i8, ((Double) zzix.zzf(obj, j)).doubleValue());
                    }
                    break;
                case Elf64.Ehdr.E_EHSIZE /* 52 */:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzo(i8, ((Float) zzix.zzf(obj, j)).floatValue());
                    }
                    break;
                case 53:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzt(i8, zzr(obj, j));
                    }
                    break;
                case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzL(i8, zzr(obj, j));
                    }
                    break;
                case 55:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzr(i8, zzm(obj, j));
                    }
                    break;
                case 56:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzm(i8, zzr(obj, j));
                    }
                    break;
                case 57:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzk(i8, zzm(obj, j));
                    }
                    break;
                case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzb(i8, ((Boolean) zzix.zzf(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (zzM(obj, i8, i7)) {
                        zzP(i8, unsafe.getObject(obj, j), zzjiVar);
                    }
                    break;
                case 60:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzw(i8, unsafe.getObject(obj, j), zzt(i7));
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzd(i8, (zzfp) unsafe.getObject(obj, j));
                    }
                    break;
                case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzJ(i8, zzm(obj, j));
                    }
                    break;
                case 63:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzi(i8, zzm(obj, j));
                    }
                    break;
                case 64:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzy(i8, zzm(obj, j));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzA(i8, zzr(obj, j));
                    }
                    break;
                case 66:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzC(i8, zzm(obj, j));
                    }
                    break;
                case 67:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzE(i8, zzr(obj, j));
                    }
                    break;
                case 68:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzq(i8, unsafe.getObject(obj, j), zzt(i7));
                    }
                    break;
            }
            entry2 = entry;
            i7 += 3;
            i5 = i;
            entry = entry2;
            i6 = i2;
            i4 = 1048575;
        }
        Map.Entry entry3 = entry;
        if (entry3 != null) {
            throw null;
        }
        ((zzgp) obj).zzc.zzl(zzjiVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzE;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzq = zzq(i);
            int iZzp = zzp(iZzq);
            if (iZzp <= 50 || iZzp >= 69) {
                long j = iZzq & 1048575;
                switch (iZzp) {
                    case 0:
                        if (!zzG(obj, obj2, i) || Double.doubleToLongBits(zzix.zza(obj, j)) != Double.doubleToLongBits(zzix.zza(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 1:
                        if (!zzG(obj, obj2, i) || Float.floatToIntBits(zzix.zzb(obj, j)) != Float.floatToIntBits(zzix.zzb(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 2:
                        if (!zzG(obj, obj2, i) || zzix.zzd(obj, j) != zzix.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 3:
                        if (!zzG(obj, obj2, i) || zzix.zzd(obj, j) != zzix.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 4:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 5:
                        if (!zzG(obj, obj2, i) || zzix.zzd(obj, j) != zzix.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 6:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 7:
                        if (!zzG(obj, obj2, i) || zzix.zzt(obj, j) != zzix.zzt(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 8:
                        if (!zzG(obj, obj2, i) || !zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 9:
                        if (!zzG(obj, obj2, i) || !zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 10:
                        if (!zzG(obj, obj2, i) || !zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 11:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 12:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 13:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 14:
                        if (!zzG(obj, obj2, i) || zzix.zzd(obj, j) != zzix.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 15:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 16:
                        if (!zzG(obj, obj2, i) || zzix.zzd(obj, j) != zzix.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 17:
                        if (!zzG(obj, obj2, i) || !zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                        zZzE = zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j));
                        break;
                    case 50:
                        zZzE = zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j));
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    case Elf64.Ehdr.E_EHSIZE /* 52 */:
                    case 53:
                    case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                    case 55:
                    case 56:
                    case 57:
                    case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                    case 59:
                    case 60:
                    case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                    case 63:
                    case 64:
                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    case 66:
                    case 67:
                    case 68:
                        if (!zzL(obj, obj2, i) || !zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    default:
                        continue;
                }
                if (!zZzE) {
                    return false;
                }
            }
        }
        int i2 = this.zzk;
        while (true) {
            int[] iArr = this.zzi;
            if (i2 >= iArr.length) {
                if (!((zzgp) obj).zzc.equals(((zzgp) obj2).zzc)) {
                    return false;
                }
                if (this.zzh) {
                    return ((zzgm) obj).zzb.equals(((zzgm) obj2).zzb);
                }
                return true;
            }
            int i3 = iArr[i2];
            if (!zzL(obj, obj2, i3)) {
                return false;
            }
            if (!zzM(obj, 0, i3)) {
                long jZzq = zzq(i3) & 1048575;
                if (!zzic.zzE(zzix.zzf(obj, jZzq), zzix.zzf(obj2, jZzq))) {
                    return false;
                }
            }
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0 A[LOOP:2: B:52:0x00df->B:57:0x00f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x010d A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzib
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        List list;
        zzib zzibVarZzt;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzj) {
            int i7 = this.zzi[i5];
            int iZzq = zzq(i7);
            int[] iArr = this.zzc;
            int i8 = iArr[i7 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i6) {
                if (i9 != 1048575) {
                    i4 = zzb.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i6;
                i2 = i4;
            }
            if ((268435456 & iZzq) != 0 && !zzI(obj, i7, i, i2, i10)) {
                return false;
            }
            int iZzp = zzp(iZzq);
            if (iZzp == 9 || iZzp == 17) {
                if (zzI(obj, i7, i, i2, i10) && !zzJ(obj, iZzq, zzt(i7))) {
                    return false;
                }
            } else if (iZzp == 27) {
                list = (List) zzix.zzf(obj, iZzq & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzibVarZzt = zzt(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzibVarZzt.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzp == 60 || iZzp == 68) {
                if (zzM(obj, iArr[i7], i7) && !zzJ(obj, iZzq, zzt(i7))) {
                    return false;
                }
            } else if (iZzp == 49) {
                list = (List) zzix.zzf(obj, iZzq & 1048575);
                if (list.isEmpty()) {
                    zzibVarZzt = zzt(i7);
                    while (i3 < list.size()) {
                        if (!zzibVarZzt.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzp != 50) {
                continue;
            } else {
                zzhm zzhmVar = (zzhm) zzix.zzf(obj, iZzq & 1048575);
                if (!zzhmVar.isEmpty() && ((zzhl) zzv(i7)).zzc().zzc.zzb() == zzjh.MESSAGE) {
                    zzib zzibVarZzb = null;
                    for (Object obj2 : zzhmVar.values()) {
                        if (zzibVarZzb == null) {
                            zzibVarZzb = zzhy.zza().zzb(obj2.getClass());
                        }
                        if (!zzibVarZzb.zzk(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return !this.zzh || ((zzgm) obj).zzb.zzj();
    }
}
