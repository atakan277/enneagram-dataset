package com.google.android.gms.internal.measurement;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.soloader.Elf64;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes3.dex */
final class zznp<T> implements zznx<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzop.zzq();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zznm zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzoi zzl;
    private final zzls zzm;

    private zznp(int[] iArr, Object[] objArr, int i, int i2, zznm zznmVar, boolean z, int[] iArr2, int i3, int i4, zznr zznrVar, zzmy zzmyVar, zzoi zzoiVar, zzls zzlsVar, zznh zznhVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzlsVar != null && (zznmVar instanceof zzmc)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzoiVar;
        this.zzm = zzlsVar;
        this.zzg = zznmVar;
    }

    private static boolean zzA(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzmf) {
            return ((zzmf) obj).zzcf();
        }
        return true;
    }

    private static void zzB(Object obj) {
        if (zzA(obj)) {
            return;
        }
        String strValueOf = String.valueOf(obj);
        String.valueOf(strValueOf);
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(strValueOf)));
    }

    private static double zzC(Object obj, long j) {
        return ((Double) zzop.zzn(obj, j)).doubleValue();
    }

    private static float zzD(Object obj, long j) {
        return ((Float) zzop.zzn(obj, j)).floatValue();
    }

    private static int zzE(Object obj, long j) {
        return ((Integer) zzop.zzn(obj, j)).intValue();
    }

    private static long zzF(Object obj, long j) {
        return ((Long) zzop.zzn(obj, j)).longValue();
    }

    private static boolean zzG(Object obj, long j) {
        return ((Boolean) zzop.zzn(obj, j)).booleanValue();
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzJ(obj, i) == zzJ(obj2, i);
    }

    private final boolean zzI(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzJ(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zzJ(Object obj, int i) {
        int iZzy = zzy(i);
        long j = iZzy & 1048575;
        if (j != 1048575) {
            return (zzop.zzd(obj, j) & (1 << (iZzy >>> 20))) != 0;
        }
        int iZzx = zzx(i);
        long j2 = iZzx & 1048575;
        switch (zzz(iZzx)) {
            case 0:
                return Double.doubleToRawLongBits(zzop.zzl(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzop.zzj(obj, j2)) != 0;
            case 2:
                return zzop.zzf(obj, j2) != 0;
            case 3:
                return zzop.zzf(obj, j2) != 0;
            case 4:
                return zzop.zzd(obj, j2) != 0;
            case 5:
                return zzop.zzf(obj, j2) != 0;
            case 6:
                return zzop.zzd(obj, j2) != 0;
            case 7:
                return zzop.zzh(obj, j2);
            case 8:
                Object objZzn = zzop.zzn(obj, j2);
                if (objZzn instanceof String) {
                    return !((String) objZzn).isEmpty();
                }
                if (objZzn instanceof zzlh) {
                    return !zzlh.zzb.equals(objZzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzop.zzn(obj, j2) != null;
            case 10:
                return !zzlh.zzb.equals(zzop.zzn(obj, j2));
            case 11:
                return zzop.zzd(obj, j2) != 0;
            case 12:
                return zzop.zzd(obj, j2) != 0;
            case 13:
                return zzop.zzd(obj, j2) != 0;
            case 14:
                return zzop.zzf(obj, j2) != 0;
            case 15:
                return zzop.zzd(obj, j2) != 0;
            case 16:
                return zzop.zzf(obj, j2) != 0;
            case 17:
                return zzop.zzn(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzK(Object obj, int i) {
        int iZzy = zzy(i);
        long j = 1048575 & iZzy;
        if (j == 1048575) {
            return;
        }
        zzop.zze(obj, j, (1 << (iZzy >>> 20)) | zzop.zzd(obj, j));
    }

    private final boolean zzL(Object obj, int i, int i2) {
        return zzop.zzd(obj, (long) (zzy(i2) & 1048575)) == i;
    }

    private final void zzM(Object obj, int i, int i2) {
        zzop.zze(obj, zzy(i2) & 1048575, i);
    }

    private final int zzN(int i, int i2) {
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

    private static final int zzO(byte[] bArr, int i, int i2, zzot zzotVar, Class cls, zzkw zzkwVar) throws IOException {
        int i3;
        zzot zzotVar2 = zzot.DOUBLE;
        switch (zzotVar) {
            case DOUBLE:
                i3 = i + 8;
                zzkwVar.zzc = Double.valueOf(Double.longBitsToDouble(zzkx.zze(bArr, i)));
                break;
            case FLOAT:
                i3 = i + 4;
                zzkwVar.zzc = Float.valueOf(Float.intBitsToFloat(zzkx.zzd(bArr, i)));
                break;
            case INT64:
            case UINT64:
                int iZzc = zzkx.zzc(bArr, i, zzkwVar);
                zzkwVar.zzc = Long.valueOf(zzkwVar.zzb);
                return iZzc;
            case INT32:
            case UINT32:
            case ENUM:
                int iZza = zzkx.zza(bArr, i, zzkwVar);
                zzkwVar.zzc = Integer.valueOf(zzkwVar.zza);
                return iZza;
            case FIXED64:
            case SFIXED64:
                i3 = i + 8;
                zzkwVar.zzc = Long.valueOf(zzkx.zze(bArr, i));
                break;
            case FIXED32:
            case SFIXED32:
                i3 = i + 4;
                zzkwVar.zzc = Integer.valueOf(zzkx.zzd(bArr, i));
                break;
            case BOOL:
                int iZzc2 = zzkx.zzc(bArr, i, zzkwVar);
                zzkwVar.zzc = Boolean.valueOf(zzkwVar.zzb != 0);
                return iZzc2;
            case STRING:
                return zzkx.zzf(bArr, i, zzkwVar);
            case GROUP:
            default:
                throw new RuntimeException("unsupported field type.");
            case MESSAGE:
                return zzkx.zzh(zznu.zza().zzb(cls), bArr, i, i2, zzkwVar);
            case BYTES:
                return zzkx.zzg(bArr, i, zzkwVar);
            case SINT32:
                int iZza2 = zzkx.zza(bArr, i, zzkwVar);
                zzkwVar.zzc = Integer.valueOf(zzlj.zzb(zzkwVar.zza));
                return iZza2;
            case SINT64:
                int iZzc3 = zzkx.zzc(bArr, i, zzkwVar);
                zzkwVar.zzc = Long.valueOf(zzlj.zzc(zzkwVar.zzb));
                return iZzc3;
        }
        return i3;
    }

    private static final void zzP(int i, Object obj, zzov zzovVar) throws IOException {
        if (obj instanceof String) {
            zzovVar.zzm(i, (String) obj);
        } else {
            zzovVar.zzn(i, (zzlh) obj);
        }
    }

    static zzoj zzg(Object obj) {
        zzmf zzmfVar = (zzmf) obj;
        zzoj zzojVar = zzmfVar.zzc;
        if (zzojVar != zzoj.zza()) {
            return zzojVar;
        }
        zzoj zzojVarZzb = zzoj.zzb();
        zzmfVar.zzc = zzojVarZzb;
        return zzojVarZzb;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0265  */
    /* JADX WARN: Code duplicated, block: B:126:0x0268  */
    /* JADX WARN: Code duplicated, block: B:129:0x027f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0282  */
    /* JADX WARN: Code duplicated, block: B:169:0x0345  */
    /* JADX WARN: Code duplicated, block: B:183:0x0391  */
    /* JADX WARN: Code duplicated, block: B:186:0x039a  */
    static zznp zzl(Class cls, zznj zznjVar, zznr zznrVar, zzmy zzmyVar, zzoi zzoiVar, zzls zzlsVar, zznh zznhVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        char cCharAt;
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
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int i21;
        Field fieldZzm;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldZzm2;
        int i28;
        Object obj2;
        Field fieldZzm3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(zznjVar instanceof zznw)) {
            throw null;
        }
        zznw zznwVar = (zznw) zznjVar;
        String strZzd = zznwVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (strZzd.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i35 = iCharAt3 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                cCharAt13 = strZzd.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            iCharAt3 = i35 | (cCharAt13 << i36);
            i34 = i32;
        }
        if (iCharAt3 == 0) {
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            i5 = 0;
            i3 = 0;
            iArr = zza;
            i6 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt4 = strZzd.charAt(i34);
            if (iCharAt4 >= 55296) {
                int i38 = iCharAt4 & 8191;
                int i39 = 13;
                while (true) {
                    i14 = i37 + 1;
                    cCharAt8 = strZzd.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i14;
                }
                iCharAt4 = i38 | (cCharAt8 << i39);
                i37 = i14;
            }
            int i40 = i37 + 1;
            int iCharAt5 = strZzd.charAt(i37);
            if (iCharAt5 >= 55296) {
                int i41 = iCharAt5 & 8191;
                int i42 = 13;
                while (true) {
                    i13 = i40 + 1;
                    cCharAt7 = strZzd.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i13;
                }
                iCharAt5 = i41 | (cCharAt7 << i42);
                i40 = i13;
            }
            int i43 = i40 + 1;
            int iCharAt6 = strZzd.charAt(i40);
            if (iCharAt6 >= 55296) {
                int i44 = iCharAt6 & 8191;
                int i45 = 13;
                while (true) {
                    i12 = i43 + 1;
                    cCharAt6 = strZzd.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i12;
                }
                iCharAt6 = i44 | (cCharAt6 << i45);
                i43 = i12;
            }
            int i46 = i43 + 1;
            int iCharAt7 = strZzd.charAt(i43);
            if (iCharAt7 >= 55296) {
                int i47 = iCharAt7 & 8191;
                int i48 = 13;
                while (true) {
                    i11 = i46 + 1;
                    cCharAt5 = strZzd.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i11;
                }
                iCharAt7 = i47 | (cCharAt5 << i48);
                i46 = i11;
            }
            int i49 = i46 + 1;
            iCharAt = strZzd.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i10 = i49 + 1;
                    cCharAt4 = strZzd.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i10;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i10;
            }
            int i52 = i49 + 1;
            iCharAt2 = strZzd.charAt(i49);
            if (iCharAt2 >= 55296) {
                int i53 = iCharAt2 & 8191;
                int i54 = 13;
                while (true) {
                    i9 = i52 + 1;
                    cCharAt3 = strZzd.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i9;
                }
                iCharAt2 = i53 | (cCharAt3 << i54);
                i52 = i9;
            }
            int i55 = i52 + 1;
            int iCharAt8 = strZzd.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i8 = i55 + 1;
                    cCharAt2 = strZzd.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i8;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i8;
            }
            int i58 = i55 + 1;
            int iCharAt9 = strZzd.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt = strZzd.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i7;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i7;
            }
            int i61 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i2 = iCharAt6;
            i3 = iCharAt9;
            i4 = i61;
            iArr = iArr2;
            i5 = iCharAt7;
            i6 = iCharAt4;
            i34 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zznwVar.zze();
        Class<?> cls2 = zznwVar.zzb().getClass();
        int i62 = i3 + iCharAt2;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i63];
        int i64 = i3;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = strZzd.charAt(i34);
            if (iCharAt10 >= c) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    cCharAt12 = strZzd.charAt(i70);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i15 = i31;
            } else {
                i15 = i68;
            }
            int i72 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            if (iCharAt11 >= c) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i30 = i74 + 1;
                    cCharAt11 = strZzd.charAt(i74);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i30;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i16 = i30;
            } else {
                i16 = i72;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i76 = iCharAt11 & 255;
            int i77 = length;
            int i78 = iCharAt11 & 2048;
            int i79 = i5;
            if (i76 >= 51) {
                int i80 = i16 + 1;
                int iCharAt12 = strZzd.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i81 = iCharAt12 & 8191;
                    int i82 = i80;
                    int i83 = 13;
                    while (true) {
                        i29 = i82 + 1;
                        cCharAt10 = strZzd.charAt(i82);
                        i17 = i2;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i81 |= (cCharAt10 & 8191) << i83;
                        i83 += 13;
                        i82 = i29;
                        i2 = i17;
                    }
                    iCharAt12 = i81 | (cCharAt10 << i83);
                    i25 = i29;
                } else {
                    i17 = i2;
                    i25 = i80;
                }
                int i84 = i76 - 51;
                int i85 = i25;
                if (i84 == 9 || i84 == 17) {
                    i26 = i4 + 1;
                    int i86 = i67 / 3;
                    objArr[i86 + i86 + 1] = objArrZze[i4];
                } else {
                    if (i84 == 12) {
                        if (zznwVar.zzc() == 1 || i78 != 0) {
                            i26 = i4 + 1;
                            int i87 = i67 / 3;
                            objArr[i87 + i87 + 1] = objArrZze[i4];
                        } else {
                            i78 = 0;
                        }
                    }
                    i27 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i27];
                    if (obj instanceof Field) {
                        fieldZzm2 = (Field) obj;
                    } else {
                        fieldZzm2 = zzm(cls2, (String) obj);
                        objArrZze[i27] = fieldZzm2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzm2);
                    i28 = i27 + 1;
                    obj2 = objArrZze[i28];
                    int i88 = i78;
                    if (obj2 instanceof Field) {
                        fieldZzm3 = (Field) obj2;
                    } else {
                        fieldZzm3 = zzm(cls2, (String) obj2);
                        objArrZze[i28] = fieldZzm3;
                    }
                    i18 = i4;
                    i19 = i85;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm3);
                    i20 = 0;
                    strZzd = strZzd;
                    zznwVar = zznwVar;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i21 = i88;
                }
                i4 = i26;
                i27 = iCharAt12 + iCharAt12;
                obj = objArrZze[i27];
                if (obj instanceof Field) {
                    fieldZzm2 = (Field) obj;
                } else {
                    fieldZzm2 = zzm(cls2, (String) obj);
                    objArrZze[i27] = fieldZzm2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzm2);
                i28 = i27 + 1;
                obj2 = objArrZze[i28];
                int i89 = i78;
                if (obj2 instanceof Field) {
                    fieldZzm3 = (Field) obj2;
                } else {
                    fieldZzm3 = zzm(cls2, (String) obj2);
                    objArrZze[i28] = fieldZzm3;
                }
                i18 = i4;
                i19 = i85;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm3);
                i20 = 0;
                strZzd = strZzd;
                zznwVar = zznwVar;
                iObjectFieldOffset = iObjectFieldOffset4;
                i21 = i89;
            } else {
                i17 = i2;
                i18 = i4 + 1;
                Field fieldZzm4 = zzm(cls2, (String) objArrZze[i4]);
                if (i76 == 9 || i76 == 17) {
                    int i90 = i67 / 3;
                    objArr[i90 + i90 + 1] = fieldZzm4.getType();
                } else {
                    if (i76 != 27) {
                        if (i76 == 49) {
                            i24 = i4 + 2;
                            i23 = 1;
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            zznwVar = zznwVar;
                            if (zznwVar.zzc() == 1 || i78 != 0) {
                                i24 = i4 + 2;
                                int i91 = i67 / 3;
                                objArr[i91 + i91 + 1] = objArrZze[i18];
                                i18 = i24;
                            } else {
                                i78 = 0;
                            }
                        } else if (i76 == 50) {
                            int i92 = i4 + 2;
                            int i93 = i64 + 1;
                            iArr[i64] = i67;
                            int i94 = i67 / 3;
                            int i95 = i94 + i94;
                            objArr[i95] = objArrZze[i18];
                            if (i78 != 0) {
                                i18 = i4 + 3;
                                objArr[i95 + 1] = objArrZze[i92];
                                i64 = i93;
                                zznwVar = zznwVar;
                            } else {
                                i18 = i92;
                                i64 = i93;
                                i78 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i76 > 17) {
                            i19 = i16;
                            i20 = 0;
                        } else {
                            int i96 = i16 + 1;
                            int iCharAt13 = strZzd.charAt(i16);
                            if (iCharAt13 >= 55296) {
                                int i97 = iCharAt13 & 8191;
                                int i98 = 13;
                                while (true) {
                                    i22 = i96 + 1;
                                    cCharAt9 = strZzd.charAt(i96);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i97 |= (cCharAt9 & 8191) << i98;
                                    i98 += 13;
                                    i96 = i22;
                                }
                                iCharAt13 = i97 | (cCharAt9 << i98);
                                i96 = i22;
                            }
                            int i99 = i6 + i6 + (iCharAt13 / 32);
                            Object obj3 = objArrZze[i99];
                            i19 = i96;
                            if (obj3 instanceof Field) {
                                fieldZzm = (Field) obj3;
                            } else {
                                fieldZzm = zzm(cls2, (String) obj3);
                                objArrZze[i99] = fieldZzm;
                            }
                            i20 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm);
                        }
                        if (i76 >= 18 && i76 <= 49) {
                            iArr[i65] = iObjectFieldOffset;
                            i65++;
                        }
                        i21 = i78;
                    } else {
                        i23 = 1;
                        i24 = i4 + 2;
                    }
                    int i100 = i67 / 3;
                    objArr[i100 + i100 + i23] = objArrZze[i18];
                    i18 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i19 = i16;
                        i20 = 0;
                    } else {
                        i19 = i16;
                        i20 = 0;
                    }
                    if (i76 >= 18) {
                        iArr[i65] = iObjectFieldOffset;
                        i65++;
                    }
                    i21 = i78;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i19 = i16;
                    i20 = 0;
                } else {
                    i19 = i16;
                    i20 = 0;
                }
                if (i76 >= 18) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
                i21 = i78;
            }
            int i101 = i67 + 1;
            iArr3[i67] = iCharAt10;
            int i102 = i67 + 2;
            Class<?> cls3 = cls2;
            iArr3[i101] = iObjectFieldOffset | (i21 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i76 << 20);
            i67 += 3;
            iArr3[i102] = (i20 << 20) | iObjectFieldOffset2;
            strZzd = strZzd;
            i4 = i18;
            length = i77;
            i5 = i79;
            cls2 = cls3;
            zznwVar = zznwVar;
            i34 = i19;
            i2 = i17;
            c = 55296;
        }
        return new zznp(iArr3, objArr, i2, i5, zznwVar.zzb(), false, iArr, i3, i62, zznrVar, zzmyVar, zzoiVar, zzlsVar, zznhVar);
    }

    private static Field zzm(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + String.valueOf(name).length() + 29 + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString(), e);
        }
    }

    private final void zzn(Object obj, Object obj2, int i) {
        if (zzJ(obj2, i)) {
            int iZzx = zzx(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzx;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i2 = this.zzc[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zznx zznxVarZzp = zzp(i);
            if (!zzJ(obj, i)) {
                if (zzA(object)) {
                    Object objZza = zznxVarZzp.zza();
                    zznxVarZzp.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzK(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzA(object2)) {
                Object objZza2 = zznxVarZzp.zza();
                zznxVarZzp.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zznxVarZzp.zzd(object2, object);
        }
    }

    private final void zzo(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzL(obj2, i2, i)) {
            int iZzx = zzx(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzx;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = iArr[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zznx zznxVarZzp = zzp(i);
            if (!zzL(obj, i2, i)) {
                if (zzA(object)) {
                    Object objZza = zznxVarZzp.zza();
                    zznxVarZzp.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzM(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzA(object2)) {
                Object objZza2 = zznxVarZzp.zza();
                zznxVarZzp.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zznxVarZzp.zzd(object2, object);
        }
    }

    private final zznx zzp(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zznx zznxVar = (zznx) objArr[i3];
        if (zznxVar != null) {
            return zznxVar;
        }
        zznx zznxVarZzb = zznu.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zznxVarZzb;
        return zznxVarZzb;
    }

    private final Object zzq(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final zzmk zzr(int i) {
        int i2 = i / 3;
        return (zzmk) this.zzd[i2 + i2 + 1];
    }

    private final Object zzs(Object obj, int i) {
        zznx zznxVarZzp = zzp(i);
        int iZzx = zzx(i) & 1048575;
        if (!zzJ(obj, i)) {
            return zznxVarZzp.zza();
        }
        Object object = zzb.getObject(obj, iZzx);
        if (zzA(object)) {
            return object;
        }
        Object objZza = zznxVarZzp.zza();
        if (object != null) {
            zznxVarZzp.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzt(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzx(i) & 1048575, obj2);
        zzK(obj, i);
    }

    private final Object zzu(Object obj, int i, int i2) {
        zznx zznxVarZzp = zzp(i2);
        if (!zzL(obj, i, i2)) {
            return zznxVarZzp.zza();
        }
        Object object = zzb.getObject(obj, zzx(i2) & 1048575);
        if (zzA(object)) {
            return object;
        }
        Object objZza = zznxVarZzp.zza();
        if (object != null) {
            zznxVarZzp.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzv(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzx(i2) & 1048575, obj2);
        zzM(obj, i, i2);
    }

    private static boolean zzw(Object obj, int i, zznx zznxVar) {
        return zznxVar.zzk(zzop.zzn(obj, i & 1048575));
    }

    private final int zzx(int i) {
        return this.zzc[i + 1];
    }

    private final int zzy(int i) {
        return this.zzc[i + 2];
    }

    private static int zzz(int i) {
        return (i >>> 20) & 255;
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final Object zza() {
        return ((zzmf) this.zzg).zzch();
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final boolean zzb(Object obj, Object obj2) {
        boolean zZzB;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzx = zzx(i);
            long j = iZzx & 1048575;
            switch (zzz(iZzx)) {
                case 0:
                    if (!zzH(obj, obj2, i) || Double.doubleToLongBits(zzop.zzl(obj, j)) != Double.doubleToLongBits(zzop.zzl(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i) || Float.floatToIntBits(zzop.zzj(obj, j)) != Float.floatToIntBits(zzop.zzj(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i) || zzop.zzf(obj, j) != zzop.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i) || zzop.zzf(obj, j) != zzop.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i) || zzop.zzf(obj, j) != zzop.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i) || zzop.zzh(obj, j) != zzop.zzh(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i) || !zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i) || !zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i) || !zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i) || zzop.zzf(obj, j) != zzop.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i) || zzop.zzf(obj, j) != zzop.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i) || !zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zZzB = zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j));
                    break;
                case 50:
                    zZzB = zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j));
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
                    long jZzy = zzy(i) & 1048575;
                    if (zzop.zzd(obj, jZzy) != zzop.zzd(obj2, jZzy) || !zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzB) {
                return false;
            }
        }
        if (!((zzmf) obj).zzc.equals(((zzmf) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzmc) obj).zzb.equals(((zzmc) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final int zzc(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iHashCode = (i4 * 53) + ((zzmf) obj).zzc.hashCode();
                return this.zzh ? (iHashCode * 53) + ((zzmc) obj).zzb.zza.hashCode() : iHashCode;
            }
            int iZzx = zzx(i3);
            int i5 = 1048575 & iZzx;
            int iZzz = zzz(iZzx);
            int i6 = iArr[i3];
            long j = i5;
            int iHashCode2 = 37;
            switch (iZzz) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzop.zzl(obj, j));
                    byte[] bArr = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzop.zzj(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zzop.zzf(obj, j);
                    byte[] bArr2 = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zzop.zzf(obj, j);
                    byte[] bArr3 = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zzop.zzf(obj, j);
                    byte[] bArr4 = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i4 * 53;
                    iFloatToIntBits = zzmp.zzb(zzop.zzh(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i4 * 53;
                    iFloatToIntBits = ((String) zzop.zzn(obj, j)).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i4 * 53;
                    Object objZzn = zzop.zzn(obj, j);
                    if (objZzn != null) {
                        iHashCode2 = objZzn.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 10:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zzop.zzf(obj, j);
                    byte[] bArr5 = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zzop.zzf(obj, j);
                    byte[] bArr6 = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i4 * 53;
                    Object objZzn2 = zzop.zzn(obj, j);
                    if (objZzn2 != null) {
                        iHashCode2 = objZzn2.hashCode();
                    }
                    i4 = i2 + iHashCode2;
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
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzC(obj, j));
                        byte[] bArr7 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case Elf64.Ehdr.E_EHSIZE /* 52 */:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzD(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr8 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr9 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr10 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzmp.zzb(zzG(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = ((String) zzop.zzn(obj, j)).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr11 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr12 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final void zzd(Object obj, Object obj2) {
        zzB(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zznz.zzD(this.zzl, obj, obj2);
                if (this.zzh) {
                    zznz.zzC(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
            int iZzx = zzx(i);
            int i2 = 1048575 & iZzx;
            int iZzz = zzz(iZzx);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzz) {
                case 0:
                    if (zzJ(obj2, i)) {
                        zzop.zzm(obj, j, zzop.zzl(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 1:
                    if (zzJ(obj2, i)) {
                        zzop.zzk(obj, j, zzop.zzj(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 2:
                    if (zzJ(obj2, i)) {
                        zzop.zzg(obj, j, zzop.zzf(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 3:
                    if (zzJ(obj2, i)) {
                        zzop.zzg(obj, j, zzop.zzf(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 4:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 5:
                    if (zzJ(obj2, i)) {
                        zzop.zzg(obj, j, zzop.zzf(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 6:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 7:
                    if (zzJ(obj2, i)) {
                        zzop.zzi(obj, j, zzop.zzh(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 8:
                    if (zzJ(obj2, i)) {
                        zzop.zzo(obj, j, zzop.zzn(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 9:
                    zzn(obj, obj2, i);
                    break;
                case 10:
                    if (zzJ(obj2, i)) {
                        zzop.zzo(obj, j, zzop.zzn(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 11:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 12:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 13:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 14:
                    if (zzJ(obj2, i)) {
                        zzop.zzg(obj, j, zzop.zzf(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 15:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 16:
                    if (zzJ(obj2, i)) {
                        zzop.zzg(obj, j, zzop.zzf(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 17:
                    zzn(obj, obj2, i);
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
                    zzmo zzmoVarZzg = (zzmo) zzop.zzn(obj, j);
                    zzmo zzmoVar = (zzmo) zzop.zzn(obj2, j);
                    int size = zzmoVarZzg.size();
                    int size2 = zzmoVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzmoVarZzg.zza()) {
                            zzmoVarZzg = zzmoVarZzg.zzg(size2 + size);
                        }
                        zzmoVarZzg.addAll(zzmoVar);
                    }
                    if (size > 0) {
                        zzmoVar = zzmoVarZzg;
                    }
                    zzop.zzo(obj, j, zzmoVar);
                    break;
                case 50:
                    int i4 = zznz.zza;
                    zzop.zzo(obj, j, zznh.zza(zzop.zzn(obj, j), zzop.zzn(obj2, j)));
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
                    if (zzL(obj2, i3, i)) {
                        zzop.zzo(obj, j, zzop.zzn(obj2, j));
                        zzM(obj, i3, i);
                    }
                    break;
                case 60:
                    zzo(obj, obj2, i);
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                case 63:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzL(obj2, i3, i)) {
                        zzop.zzo(obj, j, zzop.zzn(obj2, j));
                        zzM(obj, i3, i);
                    }
                    break;
                case 68:
                    zzo(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0392  */
    /* JADX WARN: Code duplicated, block: B:207:0x0553  */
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
    /* JADX WARN: Type inference failed for: r0v279 */
    /* JADX WARN: Type inference failed for: r0v280 */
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
    /* JADX WARN: Type inference failed for: r1v118, types: [int] */
    /* JADX WARN: Type inference failed for: r1v121, types: [int] */
    /* JADX WARN: Type inference failed for: r1v158 */
    /* JADX WARN: Type inference failed for: r1v161 */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v78, types: [int] */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r2v31, types: [int] */
    /* JADX WARN: Type inference failed for: r2v39, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43, types: [int] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52, types: [int] */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81, types: [int] */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84, types: [int] */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v40, types: [int] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v47, types: [int] */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30, types: [int] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v37, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.measurement.zznx
    public final int zze(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iZzz;
        int iZzz2;
        int iZzz3;
        int iZzA;
        int iZzz4;
        int iZzz5;
        int iZzc;
        int iZzz6;
        ?? Zzo;
        int size;
        int iZzz7;
        int iZzB;
        int iZzB2;
        ?? r3;
        int iZzD;
        ?? Zzz;
        ?? Zzz2;
        int iZzx;
        int iZzz8;
        int iZzz9;
        ?? r4;
        ?? r6;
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
                int iZzi = i4 + ((zzmf) obj).zzc.zzi();
                if (!this.zzh) {
                    return iZzi;
                }
                zzoe zzoeVar = ((zzmc) obj).zzb.zza;
                int iZzc2 = zzoeVar.zzc();
                int iZzj = 0;
                for (int i6 = 0; i6 < iZzc2; i6++) {
                    Map.Entry entryZzd = zzoeVar.zzd(i6);
                    iZzj += zzlw.zzj((zzlv) ((zzob) entryZzd).zza(), entryZzd.getValue());
                }
                for (Map.Entry entry : zzoeVar.zze()) {
                    iZzj += zzlw.zzj((zzlv) entry.getKey(), entry.getValue());
                }
                return iZzi + iZzj;
            }
            int iZzx2 = zzx(i3);
            int iZzz10 = zzz(iZzx2);
            int i7 = iArr[i3];
            int i8 = iArr[i3 + 2];
            int i9 = i8 & i2;
            if (iZzz10 <= 17) {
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
            int i10 = iZzx2 & i2;
            if (iZzz10 >= zzlx.DOUBLE_LIST_PACKED.zza()) {
                zzlx.SINT64_LIST_PACKED.zza();
            }
            long j = i10;
            switch (iZzz10) {
                case 0:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 1:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case 2:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(j2);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 3:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(j3);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 4:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(j4);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 5:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 6:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case 7:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz4 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz4 + 1;
                        i4 += Zzz2;
                    }
                    break;
                case 8:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzlh) {
                            iZzz5 = zzlm.zzz(i11);
                            iZzc = ((zzlh) object).zzc();
                            iZzz6 = zzlm.zzz(iZzc);
                            Zzz2 = iZzz5 + iZzz6 + iZzc;
                            i4 += Zzz2;
                        } else {
                            iZzz3 = zzlm.zzz(i11);
                            iZzA = zzlm.zzB((String) object);
                            Zzz2 = iZzz3 + iZzA;
                            i4 += Zzz2;
                        }
                    }
                    break;
                case 9:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zzz2 = zznz.zzz(i7, unsafe.getObject(obj, j), zzp(i3));
                        i4 += Zzz2;
                    }
                    break;
                case 10:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        zzlh zzlhVar = (zzlh) unsafe.getObject(obj, j);
                        iZzz5 = zzlm.zzz(i7 << 3);
                        iZzc = zzlhVar.zzc();
                        iZzz6 = zzlm.zzz(iZzc);
                        Zzz2 = iZzz5 + iZzz6 + iZzc;
                        i4 += Zzz2;
                    }
                    break;
                case 11:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i12 = unsafe.getInt(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzz(i12);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 12:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(j5);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 13:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case 14:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 15:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i13 = unsafe.getInt(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzz((i13 >> 31) ^ (i13 + i13));
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 16:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA((j6 >> 63) ^ (j6 + j6));
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 17:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zzz2 = zzlm.zzG(i7, (zznm) unsafe.getObject(obj, j), zzp(i3));
                        i4 += Zzz2;
                    }
                    break;
                case 18:
                    Zzz2 = zznz.zzy(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 19:
                    Zzz2 = zznz.zzw(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i14 = zznz.zza;
                    if (list.size() == 0) {
                        Zzo = z;
                    } else {
                        Zzo = zznz.zzo(list) + (list.size() * zzlm.zzz(i7 << 3));
                    }
                    i4 += Zzo;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i15 = zznz.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzp(list2);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zznz.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzs(list3);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 23:
                    Zzz2 = zznz.zzy(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 24:
                    Zzz2 = zznz.zzw(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i17 = zznz.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zzz2 = z;
                    } else {
                        Zzz2 = size2 * (zzlm.zzz(i7 << 3) + 1);
                    }
                    i4 += Zzz2;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i18 = zznz.zza;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zzo = z;
                    } else {
                        int iZzz11 = zzlm.zzz(i7 << 3) * size3;
                        if (r0 instanceof zzmx) {
                            zzmx zzmxVar = (zzmx) r0;
                            for (?? r7 = z; r7 < size3; r7++) {
                                Object objZzc = zzmxVar.zzc();
                                if (objZzc instanceof zzlh) {
                                    Zzo = iZzz11;
                                    int iZzc3 = ((zzlh) objZzc).zzc();
                                    iZzB2 = Zzo + zzlm.zzz(iZzc3) + iZzc3;
                                } else {
                                    Zzo = iZzz11;
                                    iZzB2 = Zzo + zzlm.zzB((String) objZzc);
                                }
                                Zzo = iZzB2;
                            }
                            Zzo = iZzz11;
                        } else {
                            for (?? r8 = z; r8 < size3; r8++) {
                                Object obj2 = r0.get(r8);
                                if (obj2 instanceof zzlh) {
                                    Zzo = iZzz11;
                                    int iZzc4 = ((zzlh) obj2).zzc();
                                    iZzB = Zzo + zzlm.zzz(iZzc4) + iZzc4;
                                } else {
                                    Zzo = iZzz11;
                                    iZzB = Zzo + zzlm.zzB((String) obj2);
                                }
                                Zzo = iZzB;
                            }
                            Zzo = iZzz11;
                        }
                    }
                    i4 += Zzo;
                    break;
                case 27:
                    ?? r9 = (List) unsafe.getObject(obj, j);
                    zznx zznxVarZzp = zzp(i3);
                    int i19 = zznz.zza;
                    int size4 = r9.size();
                    if (size4 == 0) {
                        r3 = z;
                    } else {
                        int iZzz12 = zzlm.zzz(i7 << 3) * size4;
                        for (?? r10 = z; r10 < size4; r10++) {
                            Object obj3 = r9.get(r10);
                            if (obj3 instanceof zzmw) {
                                r3 = iZzz12;
                                int iZzb = ((zzmw) obj3).zzb();
                                iZzD = (r3 == true ? 1 : 0) + zzlm.zzz(iZzb) + iZzb;
                            } else {
                                r3 = iZzz12;
                                iZzD = (r3 == true ? 1 : 0) + zzlm.zzD((zznm) obj3, zznxVarZzp);
                            }
                            r3 = iZzD;
                        }
                        r3 = iZzz12;
                    }
                    i4 += r3;
                    break;
                case 28:
                    ?? r11 = (List) unsafe.getObject(obj, j);
                    int i20 = zznz.zza;
                    int size5 = r11.size();
                    if (size5 == 0) {
                        Zzz = z;
                    } else {
                        Zzz = size5 * zzlm.zzz(i7 << 3);
                        for (?? r12 = z; r12 < r11.size(); r12++) {
                            int iZzc5 = ((zzlh) r11.get(r12)).zzc();
                            Zzz += zzlm.zzz(iZzc5) + iZzc5;
                        }
                    }
                    i4 += Zzz;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i21 = zznz.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzt(list5);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i22 = zznz.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzr(list6);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 31:
                    Zzz2 = zznz.zzw(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 32:
                    Zzz2 = zznz.zzy(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i23 = zznz.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzu(list7);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i24 = zznz.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzq(list8);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 35:
                    iZzx = zznz.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 36:
                    iZzx = zznz.zzv((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 37:
                    iZzx = zznz.zzo((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 38:
                    iZzx = zznz.zzp((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 39:
                    iZzx = zznz.zzs((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 40:
                    iZzx = zznz.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 41:
                    iZzx = zznz.zzv((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i25 = zznz.zza;
                    iZzx = list9.size();
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 43:
                    iZzx = zznz.zzt((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 44:
                    iZzx = zznz.zzr((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 45:
                    iZzx = zznz.zzv((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 46:
                    iZzx = zznz.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 47:
                    iZzx = zznz.zzu((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 48:
                    iZzx = zznz.zzq((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    ?? r13 = (List) unsafe.getObject(obj, j);
                    zznx zznxVarZzp2 = zzp(i3);
                    int i26 = zznz.zza;
                    int size6 = r13.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        while (r6 < size6) {
                            r6 = z2;
                            int iZzG = zzlm.zzG(i7, (zznm) r13.get(r6), zznxVarZzp2);
                            r6++;
                            r4 = (r4 == true ? 1 : 0) + iZzG;
                        }
                        r6 = z2;
                    }
                    i4 += r4;
                    break;
                case 50:
                    zzng zzngVar = (zzng) unsafe.getObject(obj, j);
                    zznf zznfVar = (zznf) zzq(i3);
                    if (zzngVar.isEmpty()) {
                        Zzo = z;
                    } else {
                        Zzo = z;
                        for (Map.Entry entry2 : zzngVar.entrySet()) {
                            Zzo += zznfVar.zzd(i7, entry2.getKey(), entry2.getValue());
                        }
                    }
                    i4 += Zzo;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzL(obj, i7, i3)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case Elf64.Ehdr.E_EHSIZE /* 52 */:
                    if (zzL(obj, i7, i3)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case 53:
                    if (zzL(obj, i7, i3)) {
                        long jZzF = zzF(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(jZzF);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                    if (zzL(obj, i7, i3)) {
                        long jZzF2 = zzF(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(jZzF2);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 55:
                    if (zzL(obj, i7, i3)) {
                        long jZzE = zzE(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(jZzE);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 56:
                    if (zzL(obj, i7, i3)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 57:
                    if (zzL(obj, i7, i3)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                    if (zzL(obj, i7, i3)) {
                        iZzz4 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz4 + 1;
                        i4 += Zzz2;
                    }
                    break;
                case 59:
                    if (zzL(obj, i7, i3)) {
                        int i27 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzlh) {
                            iZzz5 = zzlm.zzz(i27);
                            iZzc = ((zzlh) object2).zzc();
                            iZzz6 = zzlm.zzz(iZzc);
                            Zzz2 = iZzz5 + iZzz6 + iZzc;
                            i4 += Zzz2;
                        } else {
                            iZzz3 = zzlm.zzz(i27);
                            iZzA = zzlm.zzB((String) object2);
                            Zzz2 = iZzz3 + iZzA;
                            i4 += Zzz2;
                        }
                    }
                    break;
                case 60:
                    if (zzL(obj, i7, i3)) {
                        Zzz2 = zznz.zzz(i7, unsafe.getObject(obj, j), zzp(i3));
                        i4 += Zzz2;
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzL(obj, i7, i3)) {
                        zzlh zzlhVar2 = (zzlh) unsafe.getObject(obj, j);
                        iZzz5 = zzlm.zzz(i7 << 3);
                        iZzc = zzlhVar2.zzc();
                        iZzz6 = zzlm.zzz(iZzc);
                        Zzz2 = iZzz5 + iZzz6 + iZzc;
                        i4 += Zzz2;
                    }
                    break;
                case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                    if (zzL(obj, i7, i3)) {
                        int iZzE = zzE(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzz(iZzE);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 63:
                    if (zzL(obj, i7, i3)) {
                        long jZzE2 = zzE(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(jZzE2);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 64:
                    if (zzL(obj, i7, i3)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzL(obj, i7, i3)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 66:
                    if (zzL(obj, i7, i3)) {
                        int iZzE2 = zzE(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzz((iZzE2 >> 31) ^ (iZzE2 + iZzE2));
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 67:
                    if (zzL(obj, i7, i3)) {
                        long jZzF3 = zzF(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA((jZzF3 >> 63) ^ (jZzF3 + jZzF3));
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 68:
                    if (zzL(obj, i7, i3)) {
                        Zzz2 = zzlm.zzG(i7, (zznm) unsafe.getObject(obj, j), zzp(i3));
                        i4 += Zzz2;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.measurement.zznx
    public final void zzf(Object obj, zzov zzovVar) throws IOException {
        Map.Entry entry;
        int i;
        int i2;
        int i3;
        Map.Entry entry2;
        if (this.zzh) {
            zzlw zzlwVar = ((zzmc) obj).zzb;
            if (zzlwVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzlwVar.zzc().next();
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
            int iZzx = zzx(i7);
            int iZzz = zzz(iZzx);
            int i8 = iArr[i7];
            if (iZzz <= 17) {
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
            long j = iZzx & i4;
            switch (iZzz) {
                case 0:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzf(i8, zzop.zzl(obj, j));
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
                        zzovVar.zze(i8, zzop.zzj(obj, j));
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
                        zzovVar.zzc(i8, unsafe.getLong(obj, j));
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
                        zzovVar.zzh(i8, unsafe.getLong(obj, j));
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
                        zzovVar.zzi(i8, unsafe.getInt(obj, j));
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
                        zzovVar.zzj(i8, unsafe.getLong(obj, j));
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
                        zzovVar.zzk(i8, unsafe.getInt(obj, j));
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
                        zzovVar.zzl(i8, zzop.zzh(obj, j));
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
                        zzP(i8, unsafe.getObject(obj, j), zzovVar);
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
                        zzovVar.zzr(i8, unsafe.getObject(obj, j), zzp(i7));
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
                        zzovVar.zzn(i8, (zzlh) unsafe.getObject(obj, j));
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
                        zzovVar.zzo(i8, unsafe.getInt(obj, j));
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
                        zzovVar.zzg(i8, unsafe.getInt(obj, j));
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
                        zzovVar.zzb(i8, unsafe.getInt(obj, j));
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
                        zzovVar.zzd(i8, unsafe.getLong(obj, j));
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
                        zzovVar.zzp(i8, unsafe.getInt(obj, j));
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
                        zzovVar.zzq(i8, unsafe.getLong(obj, j));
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
                        zzovVar.zzs(i8, unsafe.getObject(obj, j), zzp(i7));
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
                    zznz.zza(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 19:
                    zznz.zzb(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 20:
                    zznz.zzc(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 21:
                    zznz.zzd(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 22:
                    zznz.zzh(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 23:
                    zznz.zzf(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 24:
                    zznz.zzk(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 25:
                    zznz.zzn(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 26:
                    int i11 = iArr[i7];
                    List list = (List) unsafe.getObject(obj, j);
                    int i12 = zznz.zza;
                    if (list != null && !list.isEmpty()) {
                        zzovVar.zzF(i11, list);
                    }
                    break;
                case 27:
                    int i13 = iArr[i7];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zznx zznxVarZzp = zzp(i7);
                    int i14 = zznz.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i15 = 0; i15 < list2.size(); i15++) {
                            ((zzln) zzovVar).zzr(i13, list2.get(i15), zznxVarZzp);
                        }
                    }
                    break;
                case 28:
                    int i16 = iArr[i7];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i17 = zznz.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzovVar.zzG(i16, list3);
                    }
                    break;
                case 29:
                    zznz.zzi(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 30:
                    zznz.zzm(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 31:
                    zznz.zzl(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 32:
                    zznz.zzg(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 33:
                    zznz.zzj(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 34:
                    zznz.zze(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 35:
                    zznz.zza(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 36:
                    zznz.zzb(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 37:
                    zznz.zzc(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 38:
                    zznz.zzd(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 39:
                    zznz.zzh(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 40:
                    zznz.zzf(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 41:
                    zznz.zzk(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 42:
                    zznz.zzn(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 43:
                    zznz.zzi(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 44:
                    zznz.zzm(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 45:
                    zznz.zzl(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 46:
                    zznz.zzg(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 47:
                    zznz.zzj(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 48:
                    zznz.zze(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    int i18 = iArr[i7];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zznx zznxVarZzp2 = zzp(i7);
                    int i19 = zznz.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            ((zzln) zzovVar).zzs(i18, list4.get(i20), zznxVarZzp2);
                        }
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zzovVar.zzM(i8, ((zznf) zzq(i7)).zze(), (zzng) object);
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzf(i8, zzC(obj, j));
                    }
                    break;
                case Elf64.Ehdr.E_EHSIZE /* 52 */:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zze(i8, zzD(obj, j));
                    }
                    break;
                case 53:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzc(i8, zzF(obj, j));
                    }
                    break;
                case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzh(i8, zzF(obj, j));
                    }
                    break;
                case 55:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzi(i8, zzE(obj, j));
                    }
                    break;
                case 56:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzj(i8, zzF(obj, j));
                    }
                    break;
                case 57:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzk(i8, zzE(obj, j));
                    }
                    break;
                case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzl(i8, zzG(obj, j));
                    }
                    break;
                case 59:
                    if (zzL(obj, i8, i7)) {
                        zzP(i8, unsafe.getObject(obj, j), zzovVar);
                    }
                    break;
                case 60:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzr(i8, unsafe.getObject(obj, j), zzp(i7));
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzn(i8, (zzlh) unsafe.getObject(obj, j));
                    }
                    break;
                case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzo(i8, zzE(obj, j));
                    }
                    break;
                case 63:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzg(i8, zzE(obj, j));
                    }
                    break;
                case 64:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzb(i8, zzE(obj, j));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzd(i8, zzF(obj, j));
                    }
                    break;
                case 66:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzp(i8, zzE(obj, j));
                    }
                    break;
                case 67:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzq(i8, zzF(obj, j));
                    }
                    break;
                case 68:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzs(i8, unsafe.getObject(obj, j), zzp(i7));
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
        ((zzmf) obj).zzc.zzg(zzovVar);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0360  */
    /* JADX WARN: Code duplicated, block: B:122:0x0366  */
    /* JADX WARN: Code duplicated, block: B:123:0x0369  */
    /* JADX WARN: Code duplicated, block: B:128:0x039d  */
    /* JADX WARN: Code duplicated, block: B:132:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:133:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:135:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:137:0x03da  */
    /* JADX WARN: Code duplicated, block: B:138:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:140:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:142:0x040d A[LOOP:5: B:141:0x040b->B:142:0x040d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x041d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0427  */
    /* JADX WARN: Code duplicated, block: B:149:0x042b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0440  */
    /* JADX WARN: Code duplicated, block: B:153:0x0448 A[LOOP:6: B:150:0x043e->B:153:0x0448, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x0456  */
    /* JADX WARN: Code duplicated, block: B:155:0x045a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0461  */
    /* JADX WARN: Code duplicated, block: B:159:0x046e A[LOOP:7: B:158:0x046c->B:159:0x046e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x0485 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0487  */
    /* JADX WARN: Code duplicated, block: B:167:0x049a  */
    /* JADX WARN: Code duplicated, block: B:169:0x04a2 A[LOOP:8: B:166:0x0498->B:169:0x04a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:171:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:173:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:174:0x04c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:178:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:180:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:182:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:184:0x04fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:187:0x050d  */
    /* JADX WARN: Code duplicated, block: B:191:0x0524  */
    /* JADX WARN: Code duplicated, block: B:192:0x052c  */
    /* JADX WARN: Code duplicated, block: B:195:0x053e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0556  */
    /* JADX WARN: Code duplicated, block: B:202:0x0567  */
    /* JADX WARN: Code duplicated, block: B:204:0x0574  */
    /* JADX WARN: Code duplicated, block: B:206:0x057c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0580 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x0582  */
    /* JADX WARN: Code duplicated, block: B:210:0x0588  */
    /* JADX WARN: Code duplicated, block: B:213:0x0592  */
    /* JADX WARN: Code duplicated, block: B:215:0x059a  */
    /* JADX WARN: Code duplicated, block: B:217:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:219:0x05a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:233:0x05df  */
    /* JADX WARN: Code duplicated, block: B:237:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:239:0x060a  */
    /* JADX WARN: Code duplicated, block: B:241:0x0613  */
    /* JADX WARN: Code duplicated, block: B:243:0x061b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x061d  */
    /* JADX WARN: Code duplicated, block: B:245:0x0623  */
    /* JADX WARN: Code duplicated, block: B:248:0x0632  */
    /* JADX WARN: Code duplicated, block: B:250:0x063a  */
    /* JADX WARN: Code duplicated, block: B:252:0x0642 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x065f  */
    /* JADX WARN: Code duplicated, block: B:261:0x0669 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x066b  */
    /* JADX WARN: Code duplicated, block: B:263:0x066f  */
    /* JADX WARN: Code duplicated, block: B:265:0x0677  */
    /* JADX WARN: Code duplicated, block: B:268:0x0687  */
    /* JADX WARN: Code duplicated, block: B:270:0x068f  */
    /* JADX WARN: Code duplicated, block: B:272:0x0697 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:276:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:286:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:287:0x06da  */
    /* JADX WARN: Code duplicated, block: B:289:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:291:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:293:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:294:0x0700  */
    /* JADX WARN: Code duplicated, block: B:300:0x070f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:301:0x0711  */
    /* JADX WARN: Code duplicated, block: B:303:0x071f  */
    /* JADX WARN: Code duplicated, block: B:304:0x0721  */
    /* JADX WARN: Code duplicated, block: B:307:0x0727  */
    /* JADX WARN: Code duplicated, block: B:309:0x072f  */
    /* JADX WARN: Code duplicated, block: B:311:0x0739  */
    /* JADX WARN: Code duplicated, block: B:312:0x073b  */
    /* JADX WARN: Code duplicated, block: B:314:0x0740  */
    /* JADX WARN: Code duplicated, block: B:316:0x074d  */
    /* JADX WARN: Code duplicated, block: B:318:0x075c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x0768 A[LOOP:16: B:319:0x0766->B:320:0x0768, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:327:0x0782  */
    /* JADX WARN: Code duplicated, block: B:329:0x0785  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:331:0x0794  */
    /* JADX WARN: Code duplicated, block: B:333:0x079c A[LOOP:17: B:330:0x0792->B:333:0x079c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:334:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:336:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:338:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:340:0x07ce A[LOOP:18: B:339:0x07cc->B:340:0x07ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:347:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:349:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:351:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:353:0x0801 A[LOOP:19: B:350:0x07f7->B:353:0x0801, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:355:0x0812  */
    /* JADX WARN: Code duplicated, block: B:357:0x081f  */
    /* JADX WARN: Code duplicated, block: B:359:0x082a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:360:0x082c  */
    /* JADX WARN: Code duplicated, block: B:362:0x0841  */
    /* JADX WARN: Code duplicated, block: B:364:0x0849  */
    /* JADX WARN: Code duplicated, block: B:366:0x0858  */
    /* JADX WARN: Code duplicated, block: B:368:0x0865 A[LOOP:20: B:367:0x0863->B:368:0x0865, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:373:0x0879 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:374:0x087b  */
    /* JADX WARN: Code duplicated, block: B:376:0x088a  */
    /* JADX WARN: Code duplicated, block: B:378:0x0892 A[LOOP:21: B:375:0x0888->B:378:0x0892, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:379:0x089c  */
    /* JADX WARN: Code duplicated, block: B:381:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:383:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:385:0x08c6 A[LOOP:22: B:384:0x08c4->B:385:0x08c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:392:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:394:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:396:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:398:0x0901 A[LOOP:23: B:395:0x08f7->B:398:0x0901, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:401:0x0917  */
    /* JADX WARN: Code duplicated, block: B:403:0x0926  */
    /* JADX WARN: Code duplicated, block: B:405:0x0935  */
    /* JADX WARN: Code duplicated, block: B:407:0x0941 A[LOOP:24: B:406:0x093f->B:407:0x0941, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:415:0x0966  */
    /* JADX WARN: Code duplicated, block: B:417:0x096b  */
    /* JADX WARN: Code duplicated, block: B:419:0x097e  */
    /* JADX WARN: Code duplicated, block: B:421:0x0986 A[LOOP:25: B:418:0x097c->B:421:0x0986, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:424:0x099a  */
    /* JADX WARN: Code duplicated, block: B:426:0x09a2 A[LOOP:4: B:423:0x0998->B:426:0x09a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:427:0x09b4 A[PHI: r6 r11 r13 r19 r29
      0x09b4: PHI (r6v71 int) = (r6v48 int), (r6v50 int), (r6v73 int) binds: [B:416:0x0969, B:400:0x0913, B:136:0x03d8] A[DONT_GENERATE, DONT_INLINE]
      0x09b4: PHI (r11v53 int) = (r11v25 int), (r11v27 int), (r11v57 int) binds: [B:416:0x0969, B:400:0x0913, B:136:0x03d8] A[DONT_GENERATE, DONT_INLINE]
      0x09b4: PHI (r13v50 int) = (r13v14 int), (r13v16 int), (r13v54 int) binds: [B:416:0x0969, B:400:0x0913, B:136:0x03d8] A[DONT_GENERATE, DONT_INLINE]
      0x09b4: PHI (r19v19 java.lang.String) = (r19v3 java.lang.String), (r19v6 java.lang.String), (r19v1 java.lang.String) binds: [B:416:0x0969, B:400:0x0913, B:136:0x03d8] A[DONT_GENERATE, DONT_INLINE]
      0x09b4: PHI (r29v35 sun.misc.Unsafe) = (r29v2 sun.misc.Unsafe), (r29v4 sun.misc.Unsafe), (r29v37 sun.misc.Unsafe) binds: [B:416:0x0969, B:400:0x0913, B:136:0x03d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:434:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:436:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:438:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:474:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:476:0x0b2a A[PHI: r0 r8 r10 r15 r18
      0x0b2a: PHI (r0v64 java.lang.Object) = 
      (r0v48 java.lang.Object)
      (r0v50 java.lang.Object)
      (r0v51 java.lang.Object)
      (r0v54 java.lang.Object)
      (r32v0 java.lang.Object A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
     binds: [B:507:0x0c35, B:503:0x0c0c, B:500:0x0bf1, B:498:0x0be2, B:475:0x0b28] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r8v78 int) = (r8v61 int), (r8v62 int), (r8v63 int), (r8v68 int), (r19v21 int) binds: [B:507:0x0c35, B:503:0x0c0c, B:500:0x0bf1, B:498:0x0be2, B:475:0x0b28] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r10v69 int) = (r10v56 int), (r10v57 int), (r10v58 int), (r10v61 int), (r21v0 int) binds: [B:507:0x0c35, B:503:0x0c0c, B:500:0x0bf1, B:498:0x0be2, B:475:0x0b28] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r15v58 sun.misc.Unsafe) = 
      (r15v44 sun.misc.Unsafe)
      (r15v45 sun.misc.Unsafe)
      (r15v46 sun.misc.Unsafe)
      (r15v49 sun.misc.Unsafe)
      (r15v59 sun.misc.Unsafe)
     binds: [B:507:0x0c35, B:503:0x0c0c, B:500:0x0bf1, B:498:0x0be2, B:475:0x0b28] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r18v58 java.lang.String) = 
      (r18v45 java.lang.String)
      (r18v46 java.lang.String)
      (r18v47 java.lang.String)
      (r18v50 java.lang.String)
      (r10v48 java.lang.String)
     binds: [B:507:0x0c35, B:503:0x0c0c, B:500:0x0bf1, B:498:0x0be2, B:475:0x0b28] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:477:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:479:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:480:0x0b5a  */
    /* JADX WARN: Code duplicated, block: B:481:0x0b63  */
    /* JADX WARN: Code duplicated, block: B:483:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:484:0x0b84  */
    /* JADX WARN: Code duplicated, block: B:485:0x0b87  */
    /* JADX WARN: Code duplicated, block: B:487:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:489:0x0ba9  */
    /* JADX WARN: Code duplicated, block: B:491:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:497:0x0bd5  */
    /* JADX WARN: Code duplicated, block: B:499:0x0be6  */
    /* JADX WARN: Code duplicated, block: B:501:0x0bf3  */
    /* JADX WARN: Code duplicated, block: B:502:0x0c01  */
    /* JADX WARN: Code duplicated, block: B:504:0x0c0e  */
    /* JADX WARN: Code duplicated, block: B:506:0x0c2a  */
    /* JADX WARN: Code duplicated, block: B:508:0x0c37  */
    /* JADX WARN: Code duplicated, block: B:510:0x0c3f  */
    /* JADX WARN: Code duplicated, block: B:511:0x0c47  */
    /* JADX WARN: Code duplicated, block: B:520:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:522:0x0c80  */
    /* JADX WARN: Code duplicated, block: B:524:0x0c8a  */
    /* JADX WARN: Code duplicated, block: B:525:0x0c8c  */
    /* JADX WARN: Code duplicated, block: B:527:0x0c99  */
    /* JADX WARN: Code duplicated, block: B:529:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:530:0x0cba  */
    /* JADX WARN: Code duplicated, block: B:532:0x0cc9  */
    /* JADX WARN: Code duplicated, block: B:533:0x0cdb  */
    /* JADX WARN: Code duplicated, block: B:535:0x0ce9  */
    /* JADX WARN: Code duplicated, block: B:536:0x0cfb  */
    /* JADX WARN: Code duplicated, block: B:538:0x0d09  */
    /* JADX WARN: Code duplicated, block: B:539:0x0d1a  */
    /* JADX WARN: Code duplicated, block: B:541:0x0d29  */
    /* JADX WARN: Code duplicated, block: B:542:0x0d3e  */
    /* JADX WARN: Code duplicated, block: B:544:0x0d4d  */
    /* JADX WARN: Code duplicated, block: B:545:0x0d62 A[PHI: r0 r8 r10 r15 r18 r19
      0x0d62: PHI (r0v63 java.lang.Object) = 
      (r0v41 java.lang.Object)
      (r0v42 java.lang.Object)
      (r0v43 java.lang.Object)
      (r0v44 java.lang.Object)
      (r0v45 java.lang.Object)
      (r0v46 java.lang.Object)
      (r0v47 java.lang.Object)
      (r0v64 java.lang.Object)
     binds: [B:543:0x0d4b, B:540:0x0d27, B:537:0x0d07, B:534:0x0ce7, B:531:0x0cc7, B:528:0x0ca6, B:521:0x0c7e, B:476:0x0b2a] A[DONT_GENERATE, DONT_INLINE]
      0x0d62: PHI (r8v77 int) = (r8v54 int), (r8v55 int), (r8v56 int), (r8v57 int), (r8v58 int), (r8v59 int), (r8v60 int), (r8v78 int) binds: [B:543:0x0d4b, B:540:0x0d27, B:537:0x0d07, B:534:0x0ce7, B:531:0x0cc7, B:528:0x0ca6, B:521:0x0c7e, B:476:0x0b2a] A[DONT_GENERATE, DONT_INLINE]
      0x0d62: PHI (r10v68 int) = (r10v49 int), (r10v50 int), (r10v51 int), (r10v52 int), (r10v53 int), (r10v54 int), (r10v55 int), (r10v69 int) binds: [B:543:0x0d4b, B:540:0x0d27, B:537:0x0d07, B:534:0x0ce7, B:531:0x0cc7, B:528:0x0ca6, B:521:0x0c7e, B:476:0x0b2a] A[DONT_GENERATE, DONT_INLINE]
      0x0d62: PHI (r15v57 sun.misc.Unsafe) = 
      (r15v37 sun.misc.Unsafe)
      (r15v38 sun.misc.Unsafe)
      (r15v39 sun.misc.Unsafe)
      (r15v40 sun.misc.Unsafe)
      (r15v41 sun.misc.Unsafe)
      (r15v42 sun.misc.Unsafe)
      (r15v43 sun.misc.Unsafe)
      (r15v58 sun.misc.Unsafe)
     binds: [B:543:0x0d4b, B:540:0x0d27, B:537:0x0d07, B:534:0x0ce7, B:531:0x0cc7, B:528:0x0ca6, B:521:0x0c7e, B:476:0x0b2a] A[DONT_GENERATE, DONT_INLINE]
      0x0d62: PHI (r18v57 java.lang.String) = 
      (r18v38 java.lang.String)
      (r18v39 java.lang.String)
      (r18v40 java.lang.String)
      (r18v41 java.lang.String)
      (r18v42 java.lang.String)
      (r18v43 java.lang.String)
      (r18v44 java.lang.String)
      (r18v58 java.lang.String)
     binds: [B:543:0x0d4b, B:540:0x0d27, B:537:0x0d07, B:534:0x0ce7, B:531:0x0cc7, B:528:0x0ca6, B:521:0x0c7e, B:476:0x0b2a] A[DONT_GENERATE, DONT_INLINE]
      0x0d62: PHI (r19v34 int) = (r19v22 int), (r19v23 int), (r19v24 int), (r19v25 int), (r19v26 int), (r19v27 int), (r19v28 int), (r19v35 int) binds: [B:543:0x0d4b, B:540:0x0d27, B:537:0x0d07, B:534:0x0ce7, B:531:0x0cc7, B:528:0x0ca6, B:521:0x0c7e, B:476:0x0b2a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:547:0x0d65  */
    /* JADX WARN: Code duplicated, block: B:548:0x0d6d  */
    /* JADX WARN: Code duplicated, block: B:554:0x0d81  */
    /* JADX WARN: Code duplicated, block: B:556:0x0d8b  */
    /* JADX WARN: Code duplicated, block: B:558:0x0d95  */
    /* JADX WARN: Code duplicated, block: B:561:0x0da8  */
    /* JADX WARN: Code duplicated, block: B:58:0x0184  */
    /* JADX WARN: Code duplicated, block: B:610:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x026a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x02a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0354 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x0421 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x047f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x05cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x05c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x05bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x05b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x0659 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x06cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x06c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x06ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x06b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x0709 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x077c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x0776 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x07e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x07db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0873 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x08dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x08d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x0960 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x095a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x09ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x0da5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:660:0x0258 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x0297 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x02de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:0x02ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x09d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x09c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x033d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:0x03a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:0x0b0d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:0x0399 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x0351 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x09b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:0x04b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:0x04b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:722:0x054e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:724:0x0538 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:0x05c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:0x05ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:0x05a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:735:0x06c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:736:0x0648 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:737:0x0644 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0200  */
    /* JADX WARN: Code duplicated, block: B:742:0x069d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:0x06c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:745:0x0699 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0209  */
    /* JADX WARN: Code duplicated, block: B:754:0x0823 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:759:0x0823 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:761:0x0823 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:765:0x090f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:768:0x090f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0211  */
    /* JADX WARN: Code duplicated, block: B:771:0x0994 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0215  */
    /* JADX WARN: Code duplicated, block: B:79:0x021a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0250  */
    /* JADX WARN: Code duplicated, block: B:89:0x0252  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r4v115 */
    /* JADX WARN: Type inference failed for: r4v116 */
    /* JADX WARN: Type inference failed for: r4v117 */
    /* JADX WARN: Type inference failed for: r4v118 */
    /* JADX WARN: Type inference failed for: r4v119 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.android.gms.internal.measurement.zzoj] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    final int zzh(Object obj, byte[] bArr, int i, int i2, int i3, zzkw zzkwVar) throws IOException {
        String str;
        Unsafe unsafe;
        zzmk zzmkVarZzr;
        int i4;
        int iZzb;
        int i5;
        int iZzN;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        zzlr zzlrVar;
        zznm zznmVar;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        String str2;
        int iZzz;
        long j;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        zznp<T> zznpVar;
        int i22;
        int i23;
        int iZzc;
        boolean z;
        int i24;
        int i25;
        zznp<T> zznpVar2;
        int i26;
        int i27;
        zznp<T> zznpVar3;
        int i28;
        Unsafe unsafe2;
        int i29;
        zzmo zzmoVarZzg;
        int size;
        int i30;
        long j2;
        zzmo zzmoVar;
        zzmo zzmoVar2;
        int i31;
        Unsafe unsafe3;
        int i32;
        String str3;
        int i33;
        zzlo zzloVar;
        int iZza;
        zzlo zzloVar2;
        int i34;
        int i35;
        String str4;
        zzly zzlyVar;
        int iZza2;
        zzly zzlyVar2;
        int i36;
        int i37;
        int i38;
        zzna zznaVar;
        int iZza3;
        zzna zznaVar2;
        int i39;
        int i40;
        String str5;
        int i41;
        zzna zznaVar3;
        int iZza4;
        zzna zznaVar4;
        int i42;
        int i43;
        zzmg zzmgVar;
        int iZza5;
        zzmg zzmgVar2;
        int i44;
        int i45;
        zzky zzkyVar;
        boolean z2;
        int iZza6;
        boolean z3;
        zzky zzkyVar2;
        int i46;
        boolean z4;
        int i47;
        int i48;
        int iZza7;
        int i49;
        int i50;
        int iZza8;
        int i51;
        int i52;
        int i53;
        Object obj2;
        int iZza9;
        int i54;
        int i55;
        int iZza10;
        int i56;
        int iZza11;
        int i57;
        int iZzl;
        zzmk zzmkVarZzr2;
        zzoi zzoiVar;
        int i58;
        int i59;
        Iterator it;
        Object objZzE;
        int iIntValue;
        int size2;
        Object objZzE2;
        int i60;
        int i61;
        int iIntValue2;
        int i62;
        zzmg zzmgVar3;
        int iZza12;
        zzmg zzmgVar4;
        int i63;
        zzna zznaVar5;
        int iZza13;
        zzna zznaVar6;
        int i64;
        int i65;
        zznx zznxVarZzp;
        int iZza14;
        long j3;
        boolean z5;
        int iZza15;
        int i66;
        int i67;
        int i68;
        zzmk zzmkVarZzr3;
        Unsafe unsafe4;
        Object object;
        int i69;
        zzng zzngVar;
        int i70;
        zzne zzneVar;
        Object obj3;
        Object obj4;
        zznp<T> zznpVar4 = this;
        obj = obj;
        i2 = i2;
        i3 = i3;
        zzB(obj);
        Unsafe unsafe5 = zzb;
        int iZzo = i;
        int i71 = -1;
        int i72 = 0;
        int i73 = 0;
        int i74 = 0;
        int i75 = 1048575;
        while (true) {
            if (iZzo < i2) {
                int i76 = iZzo + 1;
                int i77 = bArr[iZzo];
                if (i77 < 0) {
                    iZzb = zzkx.zzb(i77, bArr, i76, zzkwVar);
                    i4 = zzkwVar.zza;
                } else {
                    i4 = i77;
                    iZzb = i76;
                }
                int i78 = i4 >>> 3;
                if (i78 > i71) {
                    iZzN = (i78 < zznpVar4.zze || i78 > zznpVar4.zzf) ? -1 : zznpVar4.zzN(i78, i72 / 3);
                } else {
                    if (i78 < zznpVar4.zze || i78 > zznpVar4.zzf) {
                        i5 = -1;
                        iZzN = -1;
                    } else {
                        iZzN = zznpVar4.zzN(i78, 0);
                    }
                    if (iZzN == i5) {
                        i12 = i4 & 7;
                        iArr = zznpVar4.zzc;
                        i13 = i4;
                        i14 = iArr[iZzN + 1];
                        str2 = "Failed to parse the message.";
                        iZzz = zzz(i14);
                        j = i14 & 1048575;
                        i9 = i78;
                        if (iZzz <= 17) {
                            int i79 = iArr[iZzN + 2];
                            i15 = 1 << (i79 >>> 20);
                            i16 = 1048575;
                            i17 = i79 & 1048575;
                            i18 = iZzb;
                            if (i17 != i75) {
                                if (i75 != 1048575) {
                                    unsafe5.putInt(obj, i75, i74);
                                    i16 = 1048575;
                                }
                                if (i17 == i16) {
                                    i74 = 0;
                                } else {
                                    i74 = unsafe5.getInt(obj, i17);
                                }
                            } else {
                                i17 = i75;
                            }
                            switch (iZzz) {
                                case 0:
                                    zznpVar = this;
                                    i19 = i17;
                                    i22 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 1) {
                                        zznpVar2 = zznpVar;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        iZzo = i22 + 8;
                                        i74 |= i15;
                                        zzop.zzm(obj, j, Double.longBitsToDouble(zzkx.zze(bArr, i22)));
                                        i73 = i21;
                                        zznpVar4 = zznpVar;
                                        i72 = i10;
                                        i75 = i19;
                                        i71 = i9;
                                    }
                                    break;
                                case 1:
                                    zznpVar = this;
                                    i19 = i17;
                                    i22 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 5) {
                                        zznpVar2 = zznpVar;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        iZzo = i22 + 4;
                                        i74 |= i15;
                                        zzop.zzk(obj, j, Float.intBitsToFloat(zzkx.zzd(bArr, i22)));
                                        i73 = i21;
                                        zznpVar4 = zznpVar;
                                        i72 = i10;
                                        i75 = i19;
                                        i71 = i9;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    zznpVar = this;
                                    i19 = i17;
                                    i22 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 0) {
                                        zznpVar2 = zznpVar;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        i23 = i15 | i74;
                                        iZzc = zzkx.zzc(bArr, i22, zzkwVar);
                                        unsafe5.putLong(obj, j, zzkwVar.zzb);
                                        i73 = i21;
                                        zznpVar4 = zznpVar;
                                        i72 = i10;
                                        i74 = i23;
                                        iZzo = iZzc;
                                        i75 = i19;
                                        i71 = i9;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    zznpVar = this;
                                    i19 = i17;
                                    i22 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 0) {
                                        zznpVar2 = zznpVar;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        i74 |= i15;
                                        iZzo = zzkx.zza(bArr, i22, zzkwVar);
                                        unsafe5.putInt(obj, j, zzkwVar.zza);
                                        i73 = i21;
                                        zznpVar4 = zznpVar;
                                        i72 = i10;
                                        i75 = i19;
                                        i71 = i9;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    zznpVar = this;
                                    i19 = i17;
                                    i22 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 1) {
                                        zznpVar2 = zznpVar;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        iZzc = i22 + 8;
                                        i23 = i15 | i74;
                                        unsafe5.putLong(obj, j, zzkx.zze(bArr, i22));
                                        i73 = i21;
                                        zznpVar4 = zznpVar;
                                        i72 = i10;
                                        i74 = i23;
                                        iZzo = iZzc;
                                        i75 = i19;
                                        i71 = i9;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    zznpVar = this;
                                    i19 = i17;
                                    i22 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 5) {
                                        zznpVar2 = zznpVar;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        iZzo = i22 + 4;
                                        i74 |= i15;
                                        unsafe5.putInt(obj, j, zzkx.zzd(bArr, i22));
                                        i73 = i21;
                                        zznpVar4 = zznpVar;
                                        i72 = i10;
                                        i75 = i19;
                                        i71 = i9;
                                    }
                                    break;
                                case 7:
                                    zznpVar = this;
                                    i19 = i17;
                                    i22 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 0) {
                                        zznpVar2 = zznpVar;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        i74 |= i15;
                                        iZzo = zzkx.zzc(bArr, i22, zzkwVar);
                                        if (zzkwVar.zzb != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        zzop.zzi(obj, j, z);
                                        i73 = i21;
                                        zznpVar4 = zznpVar;
                                        i72 = i10;
                                        i75 = i19;
                                        i71 = i9;
                                    }
                                    break;
                                case 8:
                                    zznpVar = this;
                                    i19 = i17;
                                    i22 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 2) {
                                        zznpVar2 = zznpVar;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        if ((i14 & 536870912) != 0) {
                                            i74 |= i15;
                                            iZzo = zzkx.zzf(bArr, i22, zzkwVar);
                                        } else {
                                            iZzo = zzkx.zza(bArr, i22, zzkwVar);
                                            i24 = zzkwVar.zza;
                                            if (i24 >= 0) {
                                                throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i80 = i74 | i15;
                                            if (i24 == 0) {
                                                zzkwVar.zzc = "";
                                            } else {
                                                zzkwVar.zzc = new String(bArr, iZzo, i24, zzmp.zza);
                                                iZzo += i24;
                                            }
                                            i74 = i80;
                                        }
                                        unsafe5.putObject(obj, j, zzkwVar.zzc);
                                        i73 = i21;
                                        zznpVar4 = zznpVar;
                                        i72 = i10;
                                        i75 = i19;
                                        i71 = i9;
                                    }
                                    break;
                                case 9:
                                    zznpVar = this;
                                    i19 = i17;
                                    i25 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 2) {
                                        Object objZzs = zznpVar.zzs(obj, i10);
                                        iZzo = zzkx.zzj(objZzs, zznpVar.zzp(i10), bArr, i25, i2, zzkwVar);
                                        zznpVar.zzt(obj, i10, objZzs);
                                        i73 = i21 == true ? 1 : 0;
                                        zznpVar4 = zznpVar;
                                        i74 |= i15;
                                        i72 = i10;
                                        i75 = i19;
                                        i71 = i9;
                                        i2 = i2;
                                    }
                                    i22 = i25;
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                    break;
                                case 10:
                                    zznpVar = this;
                                    i19 = i17;
                                    i25 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 2) {
                                        i22 = i25;
                                        zznpVar2 = zznpVar;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        i74 |= i15;
                                        iZzo = zzkx.zzg(bArr, i25, zzkwVar);
                                        unsafe5.putObject(obj, j, zzkwVar.zzc);
                                        i73 = i21;
                                        zznpVar4 = zznpVar;
                                        i72 = i10;
                                        i75 = i19;
                                        i71 = i9;
                                    }
                                    break;
                                case 12:
                                    i19 = i17;
                                    i20 = i18;
                                    i21 = i13 == true ? 1 : 0;
                                    i10 = iZzN;
                                    if (i12 == 0) {
                                        zznpVar2 = this;
                                        i22 = i20;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        iZzo = zzkx.zza(bArr, i20, zzkwVar);
                                        i26 = zzkwVar.zza;
                                        zznpVar = this;
                                        zzmk zzmkVarZzr4 = zznpVar.zzr(i10);
                                        if ((i14 & Integer.MIN_VALUE) != 0 || zzmkVarZzr4 == null || zzmkVarZzr4.zza(i26)) {
                                            i74 |= i15;
                                            unsafe5.putInt(obj, j, i26);
                                        } else {
                                            zzg(obj).zzk(i21 == true ? 1 : 0, Long.valueOf(i26));
                                        }
                                        i73 = i21;
                                        zznpVar4 = zznpVar;
                                        i72 = i10;
                                        i75 = i19;
                                        i71 = i9;
                                    }
                                    break;
                                case 15:
                                    i19 = i17;
                                    i20 = i18;
                                    i21 = i13 == true ? 1 : 0;
                                    i10 = iZzN;
                                    if (i12 == 0) {
                                        zznpVar2 = this;
                                        i22 = i20;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        i74 |= i15;
                                        iZzo = zzkx.zza(bArr, i20, zzkwVar);
                                        unsafe5.putInt(obj, j, zzlj.zzb(zzkwVar.zza));
                                        i73 = i21 == true ? 1 : 0;
                                        i72 = i10;
                                        i75 = i19;
                                        i71 = i9;
                                        zznpVar4 = this;
                                    }
                                    break;
                                case 16:
                                    if (i12 == 0) {
                                        i19 = i17;
                                        i20 = i18;
                                        i21 = i13 == true ? 1 : 0;
                                        i10 = iZzN;
                                        zznpVar2 = this;
                                        i22 = i20;
                                        i3 = i3;
                                        i11 = i21;
                                        i7 = i74;
                                        i6 = i22;
                                        zznpVar4 = zznpVar2;
                                        i8 = i19;
                                        str = str2;
                                        i9 = i9;
                                        unsafe = unsafe5;
                                    } else {
                                        int i81 = i74 | i15;
                                        int iZzc2 = zzkx.zzc(bArr, i18, zzkwVar);
                                        i19 = i17;
                                        unsafe5.putLong(obj, j, zzlj.zzc(zzkwVar.zzb));
                                        i73 = i13 == true ? 1 : 0;
                                        i74 = i81;
                                        i72 = iZzN;
                                        iZzo = iZzc2;
                                        i75 = i19;
                                        i71 = i9;
                                        zznpVar4 = this;
                                    }
                                    break;
                                default:
                                    zznpVar = this;
                                    i19 = i17;
                                    i22 = i18;
                                    i10 = iZzN;
                                    i21 = i13 == true ? 1 : 0;
                                    if (i12 == 3) {
                                        Object objZzs2 = zznpVar.zzs(obj, i10);
                                        iZzo = zzkx.zzk(objZzs2, zznpVar.zzp(i10), bArr, i22, i2, (i9 << 3) | 4, zzkwVar);
                                        zznpVar.zzt(obj, i10, objZzs2);
                                        i73 = i21 == true ? 1 : 0;
                                        i74 |= i15;
                                        i72 = i10;
                                        zznpVar4 = zznpVar;
                                        i75 = i19;
                                        i71 = i9;
                                        i2 = i2;
                                    }
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                    break;
                            }
                        } else {
                            i27 = iZzb;
                            i10 = iZzN;
                            i8 = i75;
                            zznpVar3 = zznpVar4;
                            i28 = i13 == true ? 1 : 0;
                            i7 = i74;
                            if (iZzz == 27) {
                                if (iZzz <= 49) {
                                    j2 = i14;
                                    zzmoVar = (zzmo) unsafe5.getObject(obj, j);
                                    if (zzmoVar.zza()) {
                                        zzmoVar2 = zzmoVar;
                                    } else {
                                        int size3 = zzmoVar.size();
                                        zzmo zzmoVarZzg2 = zzmoVar.zzg(size3 + size3);
                                        unsafe5.putObject(obj, j, zzmoVarZzg2);
                                        zzmoVar2 = zzmoVarZzg2;
                                    }
                                    switch (iZzz) {
                                        case 18:
                                        case 35:
                                            i31 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            str3 = str2;
                                            i33 = i9;
                                            if (i12 == 2) {
                                                str2 = str3;
                                                if (i12 == 1) {
                                                    iZzo = i32 + 8;
                                                    int i82 = zzkx.zza;
                                                    zzloVar = (zzlo) zzmoVar2;
                                                    zzloVar.zzf(Double.longBitsToDouble(zzkx.zze(bArr, i32)));
                                                    while (iZzo < i31) {
                                                        iZza = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i28 == zzkwVar.zza) {
                                                            zzloVar.zzf(Double.longBitsToDouble(zzkx.zze(bArr, iZza)));
                                                            iZzo = iZza + 8;
                                                        }
                                                    }
                                                }
                                                i9 = i33;
                                                i38 = i31;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                int i83 = zzkx.zza;
                                                zzloVar2 = (zzlo) zzmoVar2;
                                                iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                                i34 = zzkwVar.zza;
                                                i35 = iZzo + i34;
                                                if (i35 <= bArr.length) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzloVar2.zzh(zzloVar2.size() + (i34 / 8));
                                                while (iZzo < i35) {
                                                    zzloVar2.zzf(Double.longBitsToDouble(zzkx.zze(bArr, iZzo)));
                                                    iZzo += 8;
                                                    str3 = str3;
                                                }
                                                str2 = str3;
                                                if (iZzo != i35) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            i9 = i33;
                                            i38 = i31;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            i31 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            str4 = str2;
                                            i33 = i9;
                                            if (i12 == 2) {
                                                if (i12 == 5) {
                                                    iZzo = i32 + 4;
                                                    int i84 = zzkx.zza;
                                                    zzlyVar = (zzly) zzmoVar2;
                                                    zzlyVar.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, i32)));
                                                    while (iZzo < i31) {
                                                        iZza2 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i28 == zzkwVar.zza) {
                                                            zzlyVar.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, iZza2)));
                                                            iZzo = iZza2 + 4;
                                                        }
                                                    }
                                                }
                                                str2 = str4;
                                                i9 = i33;
                                                i38 = i31;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                int i85 = zzkx.zza;
                                                zzlyVar2 = (zzly) zzmoVar2;
                                                iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                                i36 = zzkwVar.zza;
                                                i37 = iZzo + i36;
                                                if (i37 <= bArr.length) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzlyVar2.zzh(zzlyVar2.size() + (i36 / 4));
                                                while (iZzo < i37) {
                                                    zzlyVar2.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, iZzo)));
                                                    iZzo += 4;
                                                }
                                                if (iZzo != i37) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            str2 = str4;
                                            i9 = i33;
                                            i38 = i31;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            i31 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            str4 = str2;
                                            i33 = i9;
                                            if (i12 == 2) {
                                                if (i12 == 0) {
                                                    int i86 = zzkx.zza;
                                                    zznaVar = (zzna) zzmoVar2;
                                                    iZzo = zzkx.zzc(bArr, i32, zzkwVar);
                                                    zznaVar.zzf(zzkwVar.zzb);
                                                    while (iZzo < i31) {
                                                        iZza3 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i28 == zzkwVar.zza) {
                                                            iZzo = zzkx.zzc(bArr, iZza3, zzkwVar);
                                                            zznaVar.zzf(zzkwVar.zzb);
                                                        }
                                                    }
                                                }
                                                str2 = str4;
                                                i9 = i33;
                                                i38 = i31;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                int i87 = zzkx.zza;
                                                zznaVar2 = (zzna) zzmoVar2;
                                                iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                                i39 = zzkwVar.zza + iZzo;
                                                while (iZzo < i39) {
                                                    iZzo = zzkx.zzc(bArr, iZzo, zzkwVar);
                                                    zznaVar2.zzf(zzkwVar.zzb);
                                                }
                                                if (iZzo != i39) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            str2 = str4;
                                            i9 = i33;
                                            i38 = i31;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            i40 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            str5 = str2;
                                            i41 = i9;
                                            if (i12 == 2) {
                                                iZzo = zzkx.zzm(bArr, i32, zzmoVar2, zzkwVar);
                                                str2 = str5;
                                                i9 = i41;
                                                i38 = i40;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else if (i12 == 0) {
                                                str2 = str5;
                                                i9 = i41;
                                                i38 = i2;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                iZzo = zzkx.zzl(i28 == true ? 1 : 0, bArr, i32, i2, zzmoVar2, zzkwVar);
                                                str2 = str5;
                                                i9 = i41;
                                                i38 = i2;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            i40 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            str5 = str2;
                                            i41 = i9;
                                            if (i12 == 2) {
                                                if (i12 == 1) {
                                                    iZzo = i32 + 8;
                                                    int i88 = zzkx.zza;
                                                    zznaVar3 = (zzna) zzmoVar2;
                                                    zznaVar3.zzf(zzkx.zze(bArr, i32));
                                                    while (iZzo < i40) {
                                                        iZza4 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i28 == zzkwVar.zza) {
                                                            zznaVar3.zzf(zzkx.zze(bArr, iZza4));
                                                            iZzo = iZza4 + 8;
                                                        }
                                                    }
                                                }
                                                str2 = str5;
                                                i9 = i41;
                                                i38 = i40;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                int i89 = zzkx.zza;
                                                zznaVar4 = (zzna) zzmoVar2;
                                                iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                                i42 = zzkwVar.zza;
                                                i43 = iZzo + i42;
                                                if (i43 <= bArr.length) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zznaVar4.zzh(zznaVar4.size() + (i42 / 8));
                                                while (iZzo < i43) {
                                                    zznaVar4.zzf(zzkx.zze(bArr, iZzo));
                                                    iZzo += 8;
                                                }
                                                if (iZzo != i43) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            str2 = str5;
                                            i9 = i41;
                                            i38 = i40;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            i40 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            str5 = str2;
                                            i41 = i9;
                                            if (i12 == 2) {
                                                if (i12 == 5) {
                                                    iZzo = i32 + 4;
                                                    int i90 = zzkx.zza;
                                                    zzmgVar = (zzmg) zzmoVar2;
                                                    zzmgVar.zzh(zzkx.zzd(bArr, i32));
                                                    while (iZzo < i40) {
                                                        iZza5 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i28 == zzkwVar.zza) {
                                                            zzmgVar.zzh(zzkx.zzd(bArr, iZza5));
                                                            iZzo = iZza5 + 4;
                                                        }
                                                    }
                                                }
                                                str2 = str5;
                                                i9 = i41;
                                                i38 = i40;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                int i91 = zzkx.zza;
                                                zzmgVar2 = (zzmg) zzmoVar2;
                                                iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                                i44 = zzkwVar.zza;
                                                i45 = iZzo + i44;
                                                if (i45 <= bArr.length) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzmgVar2.zzi(zzmgVar2.size() + (i44 / 4));
                                                while (iZzo < i45) {
                                                    zzmgVar2.zzh(zzkx.zzd(bArr, iZzo));
                                                    iZzo += 4;
                                                }
                                                if (iZzo != i45) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            str2 = str5;
                                            i9 = i41;
                                            i38 = i40;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            i40 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            str5 = str2;
                                            i41 = i9;
                                            if (i12 == 2) {
                                                if (i12 == 0) {
                                                    int i92 = zzkx.zza;
                                                    zzkyVar = (zzky) zzmoVar2;
                                                    iZzo = zzkx.zzc(bArr, i32, zzkwVar);
                                                    if (zzkwVar.zzb != 0) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    zzkyVar.zzf(z2);
                                                    while (iZzo < i40) {
                                                        iZza6 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i28 == zzkwVar.zza) {
                                                            iZzo = zzkx.zzc(bArr, iZza6, zzkwVar);
                                                            if (zzkwVar.zzb != 0) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            zzkyVar.zzf(z3);
                                                        }
                                                    }
                                                }
                                                str2 = str5;
                                                i9 = i41;
                                                i38 = i40;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                int i93 = zzkx.zza;
                                                zzkyVar2 = (zzky) zzmoVar2;
                                                iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                                i46 = zzkwVar.zza + iZzo;
                                                while (iZzo < i46) {
                                                    iZzo = zzkx.zzc(bArr, iZzo, zzkwVar);
                                                    if (zzkwVar.zzb != 0) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    zzkyVar2.zzf(z4);
                                                }
                                                if (iZzo != i46) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            str2 = str5;
                                            i9 = i41;
                                            i38 = i40;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                        case 26:
                                            i47 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            i48 = i9;
                                            if (i12 == 2) {
                                                str2 = str2;
                                                i9 = i48;
                                                i38 = i47;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                if ((j2 & 536870912) == 0) {
                                                    iZza7 = zzkx.zza(bArr, i32, zzkwVar);
                                                    i53 = zzkwVar.zza;
                                                    if (i53 >= 0) {
                                                        throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i53 == 0) {
                                                        obj2 = "";
                                                        zzmoVar2.add(obj2);
                                                    } else {
                                                        obj2 = r6;
                                                        zzmoVar2.add(new String(bArr, iZza7, i53, zzmp.zza));
                                                        iZza7 += i53;
                                                    }
                                                    while (iZza7 < i47) {
                                                        iZza9 = zzkx.zza(bArr, iZza7, zzkwVar);
                                                        if (i28 == zzkwVar.zza) {
                                                            iZza7 = zzkx.zza(bArr, iZza9, zzkwVar);
                                                            i54 = zzkwVar.zza;
                                                            if (i54 >= 0) {
                                                                throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i54 == 0) {
                                                                zzmoVar2.add(obj2);
                                                            } else {
                                                                zzmoVar2.add(new String(bArr, iZza7, i54, zzmp.zza));
                                                                iZza7 += i54;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    iZza7 = zzkx.zza(bArr, i32, zzkwVar);
                                                    i49 = zzkwVar.zza;
                                                    if (i49 >= 0) {
                                                        throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i49 == 0) {
                                                        zzmoVar2.add(r6);
                                                    } else {
                                                        i50 = iZza7 + i49;
                                                        if (zzos.zza(bArr, iZza7, i50)) {
                                                            throw new zzmr("Protocol message had invalid UTF-8.");
                                                        }
                                                        zzmoVar2.add(new String(bArr, iZza7, i49, zzmp.zza));
                                                        iZza7 = i50;
                                                    }
                                                    while (iZza7 < i47) {
                                                        iZza8 = zzkx.zza(bArr, iZza7, zzkwVar);
                                                        if (i28 == zzkwVar.zza) {
                                                            iZza7 = zzkx.zza(bArr, iZza8, zzkwVar);
                                                            i51 = zzkwVar.zza;
                                                            if (i51 >= 0) {
                                                                throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i51 == 0) {
                                                                zzmoVar2.add(r6);
                                                            } else {
                                                                i52 = iZza7 + i51;
                                                                if (zzos.zza(bArr, iZza7, i52)) {
                                                                    throw new zzmr("Protocol message had invalid UTF-8.");
                                                                }
                                                                zzmoVar2.add(new String(bArr, iZza7, i51, zzmp.zza));
                                                                iZza7 = i52;
                                                            }
                                                        }
                                                    }
                                                }
                                                iZzo = iZza7;
                                                str2 = str2;
                                                i9 = i48;
                                                i38 = i47;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            }
                                            break;
                                        case 27:
                                            i55 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            i48 = i9;
                                            if (i12 == 2) {
                                                i47 = i55;
                                                iZzo = zzkx.zzn(zzp(i10), i28 == true ? 1 : 0, bArr, i32, i2, zzmoVar2, zzkwVar);
                                                i9 = i48;
                                                i38 = i47;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            }
                                            i9 = i48;
                                            i38 = i55;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                        case 28:
                                            i55 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            i48 = i9;
                                            if (i12 == 2) {
                                                iZza10 = zzkx.zza(bArr, i32, zzkwVar);
                                                i56 = zzkwVar.zza;
                                                if (i56 >= 0) {
                                                    throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i56 <= bArr.length - iZza10) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i56 == 0) {
                                                    zzmoVar2.add(zzlh.zzb);
                                                } else {
                                                    zzmoVar2.add(zzlh.zzh(bArr, iZza10, i56));
                                                    iZza10 += i56;
                                                }
                                                while (iZza10 < i55) {
                                                    iZza11 = zzkx.zza(bArr, iZza10, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        iZzo = iZza10;
                                                        i9 = i48;
                                                        i38 = i55;
                                                        if (iZzo != i32) {
                                                            i3 = i3;
                                                            i11 = i28 == true ? 1 : 0;
                                                            i6 = iZzo;
                                                            str = str2;
                                                            i9 = i9;
                                                            unsafe = unsafe3;
                                                            zznpVar4 = this;
                                                        } else {
                                                            i3 = i3;
                                                            i73 = i28 == true ? 1 : 0;
                                                            i2 = i38;
                                                            i72 = i10;
                                                            i74 = i7;
                                                            i71 = i9;
                                                            i75 = i8;
                                                            unsafe5 = unsafe3;
                                                            zznpVar4 = this;
                                                        }
                                                        break;
                                                    } else {
                                                        iZza10 = zzkx.zza(bArr, iZza11, zzkwVar);
                                                        i57 = zzkwVar.zza;
                                                        if (i57 >= 0) {
                                                            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i57 <= bArr.length - iZza10) {
                                                            throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i57 == 0) {
                                                            zzmoVar2.add(zzlh.zzb);
                                                        } else {
                                                            zzmoVar2.add(zzlh.zzh(bArr, iZza10, i57));
                                                            iZza10 += i57;
                                                        }
                                                    }
                                                }
                                                iZzo = iZza10;
                                                i9 = i48;
                                                i38 = i55;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            }
                                            i9 = i48;
                                            i38 = i55;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            i55 = i2;
                                            i32 = i27;
                                            if (i12 == 2) {
                                                if (i12 == 0) {
                                                    iZzl = zzkx.zzl(i28 == true ? 1 : 0, bArr, i32, i2, zzmoVar2, zzkwVar);
                                                }
                                                unsafe3 = unsafe5;
                                                i38 = i55;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                iZzl = zzkx.zzm(bArr, i32, zzmoVar2, zzkwVar);
                                            }
                                            zzmkVarZzr2 = zzr(i10);
                                            zzoiVar = this.zzl;
                                            int i94 = zznz.zza;
                                            if (zzmkVarZzr2 != null) {
                                                i58 = iZzl;
                                                unsafe3 = unsafe5;
                                                i59 = i9;
                                            } else if (zzmoVar2 instanceof RandomAccess) {
                                                size2 = zzmoVar2.size();
                                                i58 = iZzl;
                                                objZzE2 = null;
                                                i60 = 0;
                                                i61 = 0;
                                                while (i60 < size2) {
                                                    iIntValue2 = ((Integer) zzmoVar2.get(i60)).intValue();
                                                    if (zzmkVarZzr2.zza(iIntValue2)) {
                                                        if (i60 != i61) {
                                                            zzmoVar2.set(i61, Integer.valueOf(iIntValue2));
                                                        }
                                                        i61++;
                                                        i62 = i9;
                                                    } else {
                                                        i62 = i9;
                                                        objZzE2 = zznz.zzE(obj, i62, iIntValue2, objZzE2, zzoiVar);
                                                    }
                                                    i60++;
                                                    i9 = i62;
                                                    unsafe5 = unsafe5;
                                                }
                                                unsafe3 = unsafe5;
                                                i59 = i9;
                                                if (i61 != size2) {
                                                    zzmoVar2.subList(i61, size2).clear();
                                                }
                                            } else {
                                                i58 = iZzl;
                                                unsafe3 = unsafe5;
                                                i59 = i9;
                                                it = zzmoVar2.iterator();
                                                objZzE = null;
                                                while (it.hasNext()) {
                                                    iIntValue = ((Integer) it.next()).intValue();
                                                    if (!zzmkVarZzr2.zza(iIntValue)) {
                                                        objZzE = zznz.zzE(obj, i59, iIntValue, objZzE, zzoiVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            i9 = i59;
                                            iZzo = i58;
                                            i38 = i55;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            i55 = i2;
                                            i32 = i27;
                                            if (i12 == 2) {
                                                if (i12 == 0) {
                                                    int i95 = zzkx.zza;
                                                    zzmgVar3 = (zzmg) zzmoVar2;
                                                    iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                                    zzmgVar3.zzh(zzlj.zzb(zzkwVar.zza));
                                                    while (iZzo < i55) {
                                                        iZza12 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i28 == zzkwVar.zza) {
                                                            iZzo = zzkx.zza(bArr, iZza12, zzkwVar);
                                                            zzmgVar3.zzh(zzlj.zzb(zzkwVar.zza));
                                                        }
                                                    }
                                                }
                                                unsafe3 = unsafe5;
                                                i38 = i55;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                int i96 = zzkx.zza;
                                                zzmgVar4 = (zzmg) zzmoVar2;
                                                iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                                i63 = zzkwVar.zza + iZzo;
                                                while (iZzo < i63) {
                                                    iZzo = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    zzmgVar4.zzh(zzlj.zzb(zzkwVar.zza));
                                                }
                                                if (iZzo != i63) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            unsafe3 = unsafe5;
                                            i38 = i55;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            if (i12 == 2) {
                                                i32 = i27;
                                                if (i12 == 0) {
                                                    unsafe3 = unsafe5;
                                                    i38 = i2;
                                                    iZzo = i32;
                                                    if (iZzo != i32) {
                                                        i3 = i3;
                                                        i11 = i28 == true ? 1 : 0;
                                                        i6 = iZzo;
                                                        str = str2;
                                                        i9 = i9;
                                                        unsafe = unsafe3;
                                                        zznpVar4 = this;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i28 == true ? 1 : 0;
                                                        i2 = i38;
                                                        i72 = i10;
                                                        i74 = i7;
                                                        i71 = i9;
                                                        i75 = i8;
                                                        unsafe5 = unsafe3;
                                                        zznpVar4 = this;
                                                    }
                                                } else {
                                                    int i97 = zzkx.zza;
                                                    zznaVar5 = (zzna) zzmoVar2;
                                                    iZzo = zzkx.zzc(bArr, i32, zzkwVar);
                                                    zznaVar5.zzf(zzlj.zzc(zzkwVar.zzb));
                                                    i55 = i2;
                                                    while (iZzo < i55) {
                                                        iZza13 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i28 == zzkwVar.zza) {
                                                            unsafe3 = unsafe5;
                                                            i38 = i55;
                                                            if (iZzo != i32) {
                                                                i3 = i3;
                                                                i11 = i28 == true ? 1 : 0;
                                                                i6 = iZzo;
                                                                str = str2;
                                                                i9 = i9;
                                                                unsafe = unsafe3;
                                                                zznpVar4 = this;
                                                            } else {
                                                                i3 = i3;
                                                                i73 = i28 == true ? 1 : 0;
                                                                i2 = i38;
                                                                i72 = i10;
                                                                i74 = i7;
                                                                i71 = i9;
                                                                i75 = i8;
                                                                unsafe5 = unsafe3;
                                                                zznpVar4 = this;
                                                            }
                                                        } else {
                                                            iZzo = zzkx.zzc(bArr, iZza13, zzkwVar);
                                                            zznaVar5.zzf(zzlj.zzc(zzkwVar.zzb));
                                                        }
                                                        break;
                                                    }
                                                    unsafe3 = unsafe5;
                                                    i38 = i55;
                                                    if (iZzo != i32) {
                                                        i3 = i3;
                                                        i11 = i28 == true ? 1 : 0;
                                                        i6 = iZzo;
                                                        str = str2;
                                                        i9 = i9;
                                                        unsafe = unsafe3;
                                                        zznpVar4 = this;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i28 == true ? 1 : 0;
                                                        i2 = i38;
                                                        i72 = i10;
                                                        i74 = i7;
                                                        i71 = i9;
                                                        i75 = i8;
                                                        unsafe5 = unsafe3;
                                                        zznpVar4 = this;
                                                    }
                                                }
                                            } else {
                                                int i98 = zzkx.zza;
                                                zznaVar6 = (zzna) zzmoVar2;
                                                i32 = i27;
                                                iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                                i64 = zzkwVar.zza + iZzo;
                                                while (iZzo < i64) {
                                                    iZzo = zzkx.zzc(bArr, iZzo, zzkwVar);
                                                    zznaVar6.zzf(zzlj.zzc(zzkwVar.zzb));
                                                }
                                                if (iZzo == i64) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                unsafe3 = unsafe5;
                                                i38 = i2;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            }
                                            break;
                                        default:
                                            i31 = i2;
                                            unsafe3 = unsafe5;
                                            i32 = i27;
                                            i33 = i9;
                                            if (i12 == 3) {
                                                i65 = ((i28 == true ? 1 : 0) & (-8)) | 4;
                                                zznxVarZzp = zzp(i10);
                                                i9 = i33;
                                                i38 = i31;
                                                iZzo = zzkx.zzi(zznxVarZzp, bArr, i32, i2, i65, zzkwVar);
                                                zzmoVar2.add(zzkwVar.zzc);
                                                while (iZzo < i38) {
                                                    iZza14 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        iZzo = zzkx.zzi(zznxVarZzp, bArr, iZza14, i2, i65, zzkwVar);
                                                        zzmoVar2.add(zzkwVar.zzc);
                                                    }
                                                }
                                            } else {
                                                i9 = i33;
                                                i38 = i31;
                                                iZzo = i32;
                                            }
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                            break;
                                    }
                                } else {
                                    unsafe2 = unsafe5;
                                    i29 = i27;
                                    str = str2;
                                    if (iZzz == 50) {
                                        i11 = i28 == true ? 1 : 0;
                                        zznpVar4 = this;
                                        j3 = iArr[i10 + 2] & 1048575;
                                        switch (iZzz) {
                                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                                obj = obj;
                                                str = str;
                                                i11 = i11 == true ? 1 : 0;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                i10 = i10;
                                                if (i12 == 1) {
                                                    iZzo = i29 + 8;
                                                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzkx.zze(bArr, i29))));
                                                    unsafe.putInt(obj, j3, i9);
                                                } else {
                                                    iZzo = i29;
                                                }
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case Elf64.Ehdr.E_EHSIZE /* 52 */:
                                                obj = obj;
                                                str = str;
                                                i11 = i11 == true ? 1 : 0;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                i10 = i10;
                                                if (i12 == 5) {
                                                    iZzo = i29 + 4;
                                                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzkx.zzd(bArr, i29))));
                                                    unsafe.putInt(obj, j3, i9);
                                                } else {
                                                    iZzo = i29;
                                                }
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case 53:
                                            case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                                                obj = obj;
                                                str = str;
                                                i11 = i11 == true ? 1 : 0;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                i10 = i10;
                                                if (i12 == 0) {
                                                    iZzo = zzkx.zzc(bArr, i29, zzkwVar);
                                                    unsafe.putObject(obj, j, Long.valueOf(zzkwVar.zzb));
                                                    unsafe.putInt(obj, j3, i9);
                                                } else {
                                                    iZzo = i29;
                                                }
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case 55:
                                            case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                                                obj = obj;
                                                str = str;
                                                i11 = i11 == true ? 1 : 0;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                i10 = i10;
                                                if (i12 == 0) {
                                                    iZzo = zzkx.zza(bArr, i29, zzkwVar);
                                                    unsafe.putObject(obj, j, Integer.valueOf(zzkwVar.zza));
                                                    unsafe.putInt(obj, j3, i9);
                                                } else {
                                                    iZzo = i29;
                                                }
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case 56:
                                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                                obj = obj;
                                                str = str;
                                                i11 = i11 == true ? 1 : 0;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                i10 = i10;
                                                if (i12 == 1) {
                                                    iZzo = i29 + 8;
                                                    unsafe.putObject(obj, j, Long.valueOf(zzkx.zze(bArr, i29)));
                                                    unsafe.putInt(obj, j3, i9);
                                                } else {
                                                    iZzo = i29;
                                                }
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case 57:
                                            case 64:
                                                obj = obj;
                                                str = str;
                                                i11 = i11 == true ? 1 : 0;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                i10 = i10;
                                                if (i12 == 5) {
                                                    iZzo = i29 + 4;
                                                    unsafe.putObject(obj, j, Integer.valueOf(zzkx.zzd(bArr, i29)));
                                                    unsafe.putInt(obj, j3, i9);
                                                } else {
                                                    iZzo = i29;
                                                }
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                                                obj = obj;
                                                str = str;
                                                i11 = i11 == true ? 1 : 0;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                i10 = i10;
                                                if (i12 == 0) {
                                                    iZzo = zzkx.zzc(bArr, i29, zzkwVar);
                                                    if (zzkwVar.zzb != 0) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    unsafe.putObject(obj, j, Boolean.valueOf(z5));
                                                    unsafe.putInt(obj, j3, i9);
                                                } else {
                                                    iZzo = i29;
                                                }
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case 59:
                                                obj = obj;
                                                str = str;
                                                i11 = i11 == true ? 1 : 0;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                if (i12 == 2) {
                                                    iZza15 = zzkx.zza(bArr, i29, zzkwVar);
                                                    i66 = zzkwVar.zza;
                                                    if (i66 == 0) {
                                                        unsafe.putObject(obj, j, "");
                                                    } else {
                                                        i67 = iZza15 + i66;
                                                        if ((i14 & 536870912) == 0 && !zzos.zza(bArr, iZza15, i67)) {
                                                            throw new zzmr("Protocol message had invalid UTF-8.");
                                                        }
                                                        unsafe.putObject(obj, j, new String(bArr, iZza15, i66, zzmp.zza));
                                                        iZza15 = i67;
                                                    }
                                                    unsafe.putInt(obj, j3, i9);
                                                    iZzo = iZza15;
                                                } else {
                                                    i10 = i10;
                                                    iZzo = i29;
                                                }
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case 60:
                                                obj = obj;
                                                str = str;
                                                i11 = i11 == true ? 1 : 0;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                if (i12 == 2) {
                                                    Object objZzu = zznpVar4.zzu(obj, i9, i10);
                                                    iZzo = zzkx.zzj(objZzu, zznpVar4.zzp(i10), bArr, i29, i2, zzkwVar);
                                                    zznpVar4.zzv(obj, i9, i10, objZzu);
                                                    i10 = i10;
                                                    if (iZzo != i29) {
                                                        i3 = i3;
                                                        i6 = iZzo;
                                                        i10 = i10;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i11 == true ? 1 : 0;
                                                        i71 = i9;
                                                        unsafe5 = unsafe;
                                                        i72 = i10;
                                                    }
                                                    i74 = i7;
                                                    i75 = i8;
                                                    i2 = i2;
                                                }
                                                i10 = i10;
                                                iZzo = i29;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                                obj = obj;
                                                str = str;
                                                i11 = i11 == true ? 1 : 0;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                if (i12 == 2) {
                                                    int iZzg = zzkx.zzg(bArr, i29, zzkwVar);
                                                    unsafe.putObject(obj, j, zzkwVar.zzc);
                                                    unsafe.putInt(obj, j3, i9);
                                                    iZzo = iZzg;
                                                    i10 = i10;
                                                    if (iZzo != i29) {
                                                        i3 = i3;
                                                        i6 = iZzo;
                                                        i10 = i10;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i11 == true ? 1 : 0;
                                                        i71 = i9;
                                                        unsafe5 = unsafe;
                                                        i72 = i10;
                                                    }
                                                    i74 = i7;
                                                    i75 = i8;
                                                    i2 = i2;
                                                }
                                                i10 = i10;
                                                iZzo = i29;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case 63:
                                                obj = obj;
                                                str = str;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                if (i12 == 0) {
                                                    iZzo = zzkx.zza(bArr, i29, zzkwVar);
                                                    i68 = zzkwVar.zza;
                                                    zzmkVarZzr3 = zznpVar4.zzr(i10);
                                                    if (zzmkVarZzr3 != null || zzmkVarZzr3.zza(i68)) {
                                                        i11 = i11 == true ? 1 : 0;
                                                        unsafe.putObject(obj, j, Integer.valueOf(i68));
                                                        unsafe.putInt(obj, j3, i9);
                                                    } else {
                                                        zzoj zzojVarZzg = zzg(obj);
                                                        Long lValueOf = Long.valueOf(i68);
                                                        i11 = i11 == true ? 1 : 0;
                                                        zzojVarZzg.zzk(i11 == true ? 1 : 0, lValueOf);
                                                    }
                                                    i10 = i10;
                                                    if (iZzo != i29) {
                                                        i3 = i3;
                                                        i6 = iZzo;
                                                        i10 = i10;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i11 == true ? 1 : 0;
                                                        i71 = i9;
                                                        unsafe5 = unsafe;
                                                        i72 = i10;
                                                    }
                                                    i74 = i7;
                                                    i75 = i8;
                                                    i2 = i2;
                                                }
                                                i11 = i11 == true ? 1 : 0;
                                                i10 = i10;
                                                iZzo = i29;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case 66:
                                                obj = obj;
                                                str = str;
                                                i9 = i9;
                                                unsafe = unsafe2;
                                                if (i12 == 0) {
                                                    iZzo = zzkx.zza(bArr, i29, zzkwVar);
                                                    unsafe.putObject(obj, j, Integer.valueOf(zzlj.zzb(zzkwVar.zza)));
                                                    unsafe.putInt(obj, j3, i9);
                                                    i11 = i11 == true ? 1 : 0;
                                                    i10 = i10;
                                                    if (iZzo != i29) {
                                                        i3 = i3;
                                                        i6 = iZzo;
                                                        i10 = i10;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i11 == true ? 1 : 0;
                                                        i71 = i9;
                                                        unsafe5 = unsafe;
                                                        i72 = i10;
                                                    }
                                                    i74 = i7;
                                                    i75 = i8;
                                                    i2 = i2;
                                                }
                                                i11 = i11 == true ? 1 : 0;
                                                i10 = i10;
                                                iZzo = i29;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                            case 67:
                                                obj = obj;
                                                str = str;
                                                i9 = i9;
                                                if (i12 == 0) {
                                                    unsafe = unsafe2;
                                                    i11 = i11 == true ? 1 : 0;
                                                    i10 = i10;
                                                    iZzo = i29;
                                                    if (iZzo != i29) {
                                                        i3 = i3;
                                                        i6 = iZzo;
                                                        i10 = i10;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i11 == true ? 1 : 0;
                                                        i71 = i9;
                                                        unsafe5 = unsafe;
                                                        i72 = i10;
                                                    }
                                                    i74 = i7;
                                                    i75 = i8;
                                                    i2 = i2;
                                                } else {
                                                    int iZzc3 = zzkx.zzc(bArr, i29, zzkwVar);
                                                    unsafe = unsafe2;
                                                    unsafe.putObject(obj, j, Long.valueOf(zzlj.zzc(zzkwVar.zzb)));
                                                    unsafe.putInt(obj, j3, i9);
                                                    iZzo = iZzc3;
                                                    i11 = i11 == true ? 1 : 0;
                                                    i10 = i10;
                                                    if (iZzo != i29) {
                                                        i3 = i3;
                                                        i6 = iZzo;
                                                        i10 = i10;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i11 == true ? 1 : 0;
                                                        i71 = i9;
                                                        unsafe5 = unsafe;
                                                        i72 = i10;
                                                    }
                                                    i74 = i7;
                                                    i75 = i8;
                                                    i2 = i2;
                                                }
                                                break;
                                            case 68:
                                                if (i12 == 3) {
                                                    unsafe = unsafe2;
                                                    i10 = i10;
                                                    iZzo = i29;
                                                    if (iZzo != i29) {
                                                        i3 = i3;
                                                        i6 = iZzo;
                                                        i10 = i10;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i11 == true ? 1 : 0;
                                                        i71 = i9;
                                                        unsafe5 = unsafe;
                                                        i72 = i10;
                                                    }
                                                    i74 = i7;
                                                    i75 = i8;
                                                    i2 = i2;
                                                } else {
                                                    int i99 = ((i11 == true ? 1 : 0) & (-8)) | 4;
                                                    obj = obj;
                                                    Object objZzu2 = zznpVar4.zzu(obj, i9, i10);
                                                    str = str;
                                                    i9 = i9;
                                                    iZzo = zzkx.zzk(objZzu2, zznpVar4.zzp(i10), bArr, i29, i2, i99, zzkwVar);
                                                    zznpVar4.zzv(obj, i9, i10, objZzu2);
                                                    i11 = i11 == true ? 1 : 0;
                                                    unsafe = unsafe2;
                                                    i10 = i10;
                                                    if (iZzo != i29) {
                                                        i3 = i3;
                                                        i6 = iZzo;
                                                        i10 = i10;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i11 == true ? 1 : 0;
                                                        i71 = i9;
                                                        unsafe5 = unsafe;
                                                        i72 = i10;
                                                    }
                                                    i74 = i7;
                                                    i75 = i8;
                                                    i2 = i2;
                                                }
                                                break;
                                            default:
                                                unsafe = unsafe2;
                                                i10 = i10;
                                                iZzo = i29;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                                break;
                                        }
                                    } else if (i12 == 2) {
                                        Object objZzq = zzq(i10);
                                        unsafe4 = unsafe2;
                                        object = unsafe4.getObject(obj, j);
                                        if (!((zzng) object).zze()) {
                                            zzng zzngVarZzc = zzng.zza().zzc();
                                            zznh.zza(zzngVarZzc, object);
                                            unsafe4.putObject(obj, j, zzngVarZzc);
                                            object = zzngVarZzc;
                                        }
                                        zzne zzneVarZze = ((zznf) objZzq).zze();
                                        zzng zzngVar2 = (zzng) object;
                                        int iZza16 = zzkx.zza(bArr, i29, zzkwVar);
                                        i69 = zzkwVar.zza;
                                        if (i69 >= 0 || i69 > i2 - iZza16) {
                                            throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                        }
                                        int i100 = iZza16 + i69;
                                        Object obj5 = zzneVarZze.zzb;
                                        Object obj6 = zzneVarZze.zzd;
                                        Object obj7 = obj6;
                                        while (iZza16 < i100) {
                                            Object obj8 = obj5;
                                            int iZzb2 = iZza16 + 1;
                                            int i101 = bArr[iZza16];
                                            if (i101 < 0) {
                                                iZzb2 = zzkx.zzb(i101, bArr, iZzb2, zzkwVar);
                                                i101 = zzkwVar.zza;
                                            }
                                            zzng zzngVar3 = zzngVar2;
                                            int i102 = i101 >>> 3;
                                            unsafe4 = unsafe4;
                                            int i103 = i101 & 7;
                                            if (i102 != 1) {
                                                if (i102 == 2) {
                                                    zzot zzotVar = zzneVarZze.zzc;
                                                    if (i103 == zzotVar.zzb()) {
                                                        iZza16 = zzO(bArr, iZzb2, i2, zzotVar, obj6.getClass(), zzkwVar);
                                                        Object obj9 = zzkwVar.zzc;
                                                        zzngVar2 = zzngVar3;
                                                        zzneVarZze = zzneVarZze;
                                                        obj6 = obj6;
                                                        i28 = i28 == true ? 1 : 0;
                                                        obj7 = obj9;
                                                        obj5 = obj8;
                                                    }
                                                }
                                                zzngVar = zzngVar3;
                                                i70 = i28;
                                                zzneVar = zzneVarZze;
                                                obj3 = obj6;
                                                obj4 = obj8;
                                            } else {
                                                zzngVar = zzngVar3;
                                                i70 = i28;
                                                zzneVar = zzneVarZze;
                                                obj3 = obj6;
                                                obj4 = obj8;
                                                zzot zzotVar2 = zzneVar.zza;
                                                if (i103 == zzotVar2.zzb()) {
                                                    iZza16 = zzO(bArr, iZzb2, i2, zzotVar2, null, zzkwVar);
                                                    obj5 = zzkwVar.zzc;
                                                    zzngVar2 = zzngVar;
                                                    zzneVarZze = zzneVar;
                                                }
                                                obj6 = obj3;
                                                i28 = i70;
                                            }
                                            iZza16 = zzkx.zzp(i101, bArr, iZzb2, i2, zzkwVar);
                                            zzngVar2 = zzngVar;
                                            zzneVarZze = zzneVar;
                                            obj5 = obj4;
                                            obj6 = obj3;
                                            i28 = i70;
                                        }
                                        int i104 = i28;
                                        Object obj10 = obj5;
                                        zzng zzngVar4 = zzngVar2;
                                        Unsafe unsafe6 = unsafe4;
                                        if (iZza16 != i100) {
                                            throw new zzmr(str);
                                        }
                                        zzngVar4.put(obj10, obj7);
                                        zznpVar4 = this;
                                        obj = obj;
                                        if (i100 != i29) {
                                            i3 = i3;
                                            i2 = i2;
                                            i72 = i10;
                                            iZzo = i100;
                                            i73 = i104 == true ? 1 : 0;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe6;
                                        } else {
                                            i3 = i3;
                                            str = str;
                                            i6 = i100;
                                            i11 = i104 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe6;
                                        }
                                    } else {
                                        zznpVar4 = this;
                                        obj = obj;
                                        str = str;
                                        i6 = i29;
                                        i11 = i28 == true ? 1 : 0;
                                        i9 = i9;
                                        unsafe = unsafe2;
                                        i3 = i3;
                                    }
                                }
                            } else if (i12 == 2) {
                                zzmoVarZzg = (zzmo) unsafe5.getObject(obj, j);
                                if (!zzmoVarZzg.zza()) {
                                    size = zzmoVarZzg.size();
                                    if (size == 0) {
                                        i30 = 10;
                                    } else {
                                        i30 = size + size;
                                    }
                                    zzmoVarZzg = zzmoVarZzg.zzg(i30);
                                    unsafe5.putObject(obj, j, zzmoVarZzg);
                                }
                                iZzo = zzkx.zzn(zznpVar3.zzp(i10), i28 == true ? 1 : 0, bArr, i27, i2, zzmoVarZzg, zzkwVar);
                                i2 = i2;
                                i3 = i3;
                                i73 = i28 == true ? 1 : 0;
                                i72 = i10;
                                i74 = i7;
                                i71 = i9;
                                i75 = i8;
                                zznpVar4 = this;
                            } else {
                                unsafe2 = unsafe5;
                                i29 = i27;
                                str = str2;
                                zznpVar4 = this;
                                obj = obj;
                                str = str;
                                i6 = i29;
                                i11 = i28 == true ? 1 : 0;
                                i9 = i9;
                                unsafe = unsafe2;
                                i3 = i3;
                            }
                        }
                    } else {
                        i6 = iZzb;
                        i7 = i74;
                        i8 = i75;
                        str = "Failed to parse the message.";
                        unsafe = unsafe5;
                        i9 = i78;
                        i10 = 0;
                        i11 = i4;
                    }
                    if (i11 == i3 || i3 == 0) {
                        if (zznpVar4.zzh) {
                            zzlrVar = zzkwVar.zzd;
                            int i105 = zzlr.zzb;
                            int i106 = zznu.zza;
                            if (zzlrVar != zzlr.zza) {
                                zznmVar = zznpVar4.zzg;
                                int i107 = zzkx.zza;
                                if (zzlrVar.zzb(zznmVar, i9) == null) {
                                    throw null;
                                }
                                iZzo = zzkx.zzo(i11 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                            } else {
                                iZzo = zzkx.zzo(i11 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                            }
                        } else {
                            iZzo = zzkx.zzo(i11 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                        }
                        i73 = i11;
                        i71 = i9;
                        i72 = i10;
                        unsafe5 = unsafe;
                        i74 = i7;
                        i75 = i8;
                        i2 = i2;
                    } else {
                        iZzo = i6;
                        i73 = i11;
                        i74 = i7;
                        i75 = i8;
                    }
                }
                i5 = -1;
                if (iZzN == i5) {
                    i12 = i4 & 7;
                    iArr = zznpVar4.zzc;
                    i13 = i4;
                    i14 = iArr[iZzN + 1];
                    str2 = "Failed to parse the message.";
                    iZzz = zzz(i14);
                    j = i14 & 1048575;
                    i9 = i78;
                    if (iZzz <= 17) {
                        int i710 = iArr[iZzN + 2];
                        i15 = 1 << (i710 >>> 20);
                        i16 = 1048575;
                        i17 = i710 & 1048575;
                        i18 = iZzb;
                        if (i17 != i75) {
                            if (i75 != 1048575) {
                                unsafe5.putInt(obj, i75, i74);
                                i16 = 1048575;
                            }
                            if (i17 == i16) {
                                i74 = 0;
                            } else {
                                i74 = unsafe5.getInt(obj, i17);
                            }
                        } else {
                            i17 = i75;
                        }
                        switch (iZzz) {
                            case 0:
                                zznpVar = this;
                                i19 = i17;
                                i22 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 1) {
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    iZzo = i22 + 8;
                                    i74 |= i15;
                                    zzop.zzm(obj, j, Double.longBitsToDouble(zzkx.zze(bArr, i22)));
                                    i73 = i21;
                                    zznpVar4 = zznpVar;
                                    i72 = i10;
                                    i75 = i19;
                                    i71 = i9;
                                }
                                break;
                            case 1:
                                zznpVar = this;
                                i19 = i17;
                                i22 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 5) {
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    iZzo = i22 + 4;
                                    i74 |= i15;
                                    zzop.zzk(obj, j, Float.intBitsToFloat(zzkx.zzd(bArr, i22)));
                                    i73 = i21;
                                    zznpVar4 = zznpVar;
                                    i72 = i10;
                                    i75 = i19;
                                    i71 = i9;
                                }
                                break;
                            case 2:
                            case 3:
                                zznpVar = this;
                                i19 = i17;
                                i22 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 0) {
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    i23 = i15 | i74;
                                    iZzc = zzkx.zzc(bArr, i22, zzkwVar);
                                    unsafe5.putLong(obj, j, zzkwVar.zzb);
                                    i73 = i21;
                                    zznpVar4 = zznpVar;
                                    i72 = i10;
                                    i74 = i23;
                                    iZzo = iZzc;
                                    i75 = i19;
                                    i71 = i9;
                                }
                                break;
                            case 4:
                            case 11:
                                zznpVar = this;
                                i19 = i17;
                                i22 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 0) {
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    i74 |= i15;
                                    iZzo = zzkx.zza(bArr, i22, zzkwVar);
                                    unsafe5.putInt(obj, j, zzkwVar.zza);
                                    i73 = i21;
                                    zznpVar4 = zznpVar;
                                    i72 = i10;
                                    i75 = i19;
                                    i71 = i9;
                                }
                                break;
                            case 5:
                            case 14:
                                zznpVar = this;
                                i19 = i17;
                                i22 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 1) {
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    iZzc = i22 + 8;
                                    i23 = i15 | i74;
                                    unsafe5.putLong(obj, j, zzkx.zze(bArr, i22));
                                    i73 = i21;
                                    zznpVar4 = zznpVar;
                                    i72 = i10;
                                    i74 = i23;
                                    iZzo = iZzc;
                                    i75 = i19;
                                    i71 = i9;
                                }
                                break;
                            case 6:
                            case 13:
                                zznpVar = this;
                                i19 = i17;
                                i22 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 5) {
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    iZzo = i22 + 4;
                                    i74 |= i15;
                                    unsafe5.putInt(obj, j, zzkx.zzd(bArr, i22));
                                    i73 = i21;
                                    zznpVar4 = zznpVar;
                                    i72 = i10;
                                    i75 = i19;
                                    i71 = i9;
                                }
                                break;
                            case 7:
                                zznpVar = this;
                                i19 = i17;
                                i22 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 0) {
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    i74 |= i15;
                                    iZzo = zzkx.zzc(bArr, i22, zzkwVar);
                                    if (zzkwVar.zzb != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    zzop.zzi(obj, j, z);
                                    i73 = i21;
                                    zznpVar4 = zznpVar;
                                    i72 = i10;
                                    i75 = i19;
                                    i71 = i9;
                                }
                                break;
                            case 8:
                                zznpVar = this;
                                i19 = i17;
                                i22 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 2) {
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    if ((i14 & 536870912) != 0) {
                                        i74 |= i15;
                                        iZzo = zzkx.zzf(bArr, i22, zzkwVar);
                                    } else {
                                        iZzo = zzkx.zza(bArr, i22, zzkwVar);
                                        i24 = zzkwVar.zza;
                                        if (i24 >= 0) {
                                            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        int i810 = i74 | i15;
                                        if (i24 == 0) {
                                            zzkwVar.zzc = "";
                                        } else {
                                            zzkwVar.zzc = new String(bArr, iZzo, i24, zzmp.zza);
                                            iZzo += i24;
                                        }
                                        i74 = i810;
                                    }
                                    unsafe5.putObject(obj, j, zzkwVar.zzc);
                                    i73 = i21;
                                    zznpVar4 = zznpVar;
                                    i72 = i10;
                                    i75 = i19;
                                    i71 = i9;
                                }
                                break;
                            case 9:
                                zznpVar = this;
                                i19 = i17;
                                i25 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 2) {
                                    Object objZzs3 = zznpVar.zzs(obj, i10);
                                    iZzo = zzkx.zzj(objZzs3, zznpVar.zzp(i10), bArr, i25, i2, zzkwVar);
                                    zznpVar.zzt(obj, i10, objZzs3);
                                    i73 = i21 == true ? 1 : 0;
                                    zznpVar4 = zznpVar;
                                    i74 |= i15;
                                    i72 = i10;
                                    i75 = i19;
                                    i71 = i9;
                                    i2 = i2;
                                }
                                i22 = i25;
                                zznpVar2 = zznpVar;
                                i3 = i3;
                                i11 = i21;
                                i7 = i74;
                                i6 = i22;
                                zznpVar4 = zznpVar2;
                                i8 = i19;
                                str = str2;
                                i9 = i9;
                                unsafe = unsafe5;
                                break;
                            case 10:
                                zznpVar = this;
                                i19 = i17;
                                i25 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 2) {
                                    i22 = i25;
                                    zznpVar2 = zznpVar;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    i74 |= i15;
                                    iZzo = zzkx.zzg(bArr, i25, zzkwVar);
                                    unsafe5.putObject(obj, j, zzkwVar.zzc);
                                    i73 = i21;
                                    zznpVar4 = zznpVar;
                                    i72 = i10;
                                    i75 = i19;
                                    i71 = i9;
                                }
                                break;
                            case 12:
                                i19 = i17;
                                i20 = i18;
                                i21 = i13 == true ? 1 : 0;
                                i10 = iZzN;
                                if (i12 == 0) {
                                    zznpVar2 = this;
                                    i22 = i20;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    iZzo = zzkx.zza(bArr, i20, zzkwVar);
                                    i26 = zzkwVar.zza;
                                    zznpVar = this;
                                    zzmk zzmkVarZzr5 = zznpVar.zzr(i10);
                                    if ((i14 & Integer.MIN_VALUE) != 0) {
                                        i74 |= i15;
                                        unsafe5.putInt(obj, j, i26);
                                    } else {
                                        i74 |= i15;
                                        unsafe5.putInt(obj, j, i26);
                                    }
                                    i73 = i21;
                                    zznpVar4 = zznpVar;
                                    i72 = i10;
                                    i75 = i19;
                                    i71 = i9;
                                }
                                break;
                            case 15:
                                i19 = i17;
                                i20 = i18;
                                i21 = i13 == true ? 1 : 0;
                                i10 = iZzN;
                                if (i12 == 0) {
                                    zznpVar2 = this;
                                    i22 = i20;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    i74 |= i15;
                                    iZzo = zzkx.zza(bArr, i20, zzkwVar);
                                    unsafe5.putInt(obj, j, zzlj.zzb(zzkwVar.zza));
                                    i73 = i21 == true ? 1 : 0;
                                    i72 = i10;
                                    i75 = i19;
                                    i71 = i9;
                                    zznpVar4 = this;
                                }
                                break;
                            case 16:
                                if (i12 == 0) {
                                    i19 = i17;
                                    i20 = i18;
                                    i21 = i13 == true ? 1 : 0;
                                    i10 = iZzN;
                                    zznpVar2 = this;
                                    i22 = i20;
                                    i3 = i3;
                                    i11 = i21;
                                    i7 = i74;
                                    i6 = i22;
                                    zznpVar4 = zznpVar2;
                                    i8 = i19;
                                    str = str2;
                                    i9 = i9;
                                    unsafe = unsafe5;
                                } else {
                                    int i811 = i74 | i15;
                                    int iZzc4 = zzkx.zzc(bArr, i18, zzkwVar);
                                    i19 = i17;
                                    unsafe5.putLong(obj, j, zzlj.zzc(zzkwVar.zzb));
                                    i73 = i13 == true ? 1 : 0;
                                    i74 = i811;
                                    i72 = iZzN;
                                    iZzo = iZzc4;
                                    i75 = i19;
                                    i71 = i9;
                                    zznpVar4 = this;
                                }
                                break;
                            default:
                                zznpVar = this;
                                i19 = i17;
                                i22 = i18;
                                i10 = iZzN;
                                i21 = i13 == true ? 1 : 0;
                                if (i12 == 3) {
                                    Object objZzs4 = zznpVar.zzs(obj, i10);
                                    iZzo = zzkx.zzk(objZzs4, zznpVar.zzp(i10), bArr, i22, i2, (i9 << 3) | 4, zzkwVar);
                                    zznpVar.zzt(obj, i10, objZzs4);
                                    i73 = i21 == true ? 1 : 0;
                                    i74 |= i15;
                                    i72 = i10;
                                    zznpVar4 = zznpVar;
                                    i75 = i19;
                                    i71 = i9;
                                    i2 = i2;
                                }
                                zznpVar2 = zznpVar;
                                i3 = i3;
                                i11 = i21;
                                i7 = i74;
                                i6 = i22;
                                zznpVar4 = zznpVar2;
                                i8 = i19;
                                str = str2;
                                i9 = i9;
                                unsafe = unsafe5;
                                break;
                        }
                    } else {
                        i27 = iZzb;
                        i10 = iZzN;
                        i8 = i75;
                        zznpVar3 = zznpVar4;
                        i28 = i13 == true ? 1 : 0;
                        i7 = i74;
                        if (iZzz == 27) {
                            if (iZzz <= 49) {
                                j2 = i14;
                                zzmoVar = (zzmo) unsafe5.getObject(obj, j);
                                if (zzmoVar.zza()) {
                                    int size4 = zzmoVar.size();
                                    zzmo zzmoVarZzg3 = zzmoVar.zzg(size4 + size4);
                                    unsafe5.putObject(obj, j, zzmoVarZzg3);
                                    zzmoVar2 = zzmoVarZzg3;
                                } else {
                                    zzmoVar2 = zzmoVar;
                                }
                                switch (iZzz) {
                                    case 18:
                                    case 35:
                                        i31 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        str3 = str2;
                                        i33 = i9;
                                        if (i12 == 2) {
                                            str2 = str3;
                                            if (i12 == 1) {
                                                iZzo = i32 + 8;
                                                int i812 = zzkx.zza;
                                                zzloVar = (zzlo) zzmoVar2;
                                                zzloVar.zzf(Double.longBitsToDouble(zzkx.zze(bArr, i32)));
                                                while (iZzo < i31) {
                                                    iZza = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        zzloVar.zzf(Double.longBitsToDouble(zzkx.zze(bArr, iZza)));
                                                        iZzo = iZza + 8;
                                                    }
                                                }
                                            }
                                            i9 = i33;
                                            i38 = i31;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else {
                                            int i813 = zzkx.zza;
                                            zzloVar2 = (zzlo) zzmoVar2;
                                            iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                            i34 = zzkwVar.zza;
                                            i35 = iZzo + i34;
                                            if (i35 <= bArr.length) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzloVar2.zzh(zzloVar2.size() + (i34 / 8));
                                            while (iZzo < i35) {
                                                zzloVar2.zzf(Double.longBitsToDouble(zzkx.zze(bArr, iZzo)));
                                                iZzo += 8;
                                                str3 = str3;
                                            }
                                            str2 = str3;
                                            if (iZzo != i35) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i9 = i33;
                                        i38 = i31;
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        i31 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        str4 = str2;
                                        i33 = i9;
                                        if (i12 == 2) {
                                            if (i12 == 5) {
                                                iZzo = i32 + 4;
                                                int i814 = zzkx.zza;
                                                zzlyVar = (zzly) zzmoVar2;
                                                zzlyVar.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, i32)));
                                                while (iZzo < i31) {
                                                    iZza2 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        zzlyVar.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, iZza2)));
                                                        iZzo = iZza2 + 4;
                                                    }
                                                }
                                            }
                                            str2 = str4;
                                            i9 = i33;
                                            i38 = i31;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else {
                                            int i815 = zzkx.zza;
                                            zzlyVar2 = (zzly) zzmoVar2;
                                            iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                            i36 = zzkwVar.zza;
                                            i37 = iZzo + i36;
                                            if (i37 <= bArr.length) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzlyVar2.zzh(zzlyVar2.size() + (i36 / 4));
                                            while (iZzo < i37) {
                                                zzlyVar2.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, iZzo)));
                                                iZzo += 4;
                                            }
                                            if (iZzo != i37) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str2 = str4;
                                        i9 = i33;
                                        i38 = i31;
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i31 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        str4 = str2;
                                        i33 = i9;
                                        if (i12 == 2) {
                                            if (i12 == 0) {
                                                int i816 = zzkx.zza;
                                                zznaVar = (zzna) zzmoVar2;
                                                iZzo = zzkx.zzc(bArr, i32, zzkwVar);
                                                zznaVar.zzf(zzkwVar.zzb);
                                                while (iZzo < i31) {
                                                    iZza3 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        iZzo = zzkx.zzc(bArr, iZza3, zzkwVar);
                                                        zznaVar.zzf(zzkwVar.zzb);
                                                    }
                                                }
                                            }
                                            str2 = str4;
                                            i9 = i33;
                                            i38 = i31;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else {
                                            int i817 = zzkx.zza;
                                            zznaVar2 = (zzna) zzmoVar2;
                                            iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                            i39 = zzkwVar.zza + iZzo;
                                            while (iZzo < i39) {
                                                iZzo = zzkx.zzc(bArr, iZzo, zzkwVar);
                                                zznaVar2.zzf(zzkwVar.zzb);
                                            }
                                            if (iZzo != i39) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str2 = str4;
                                        i9 = i33;
                                        i38 = i31;
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i40 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        str5 = str2;
                                        i41 = i9;
                                        if (i12 == 2) {
                                            iZzo = zzkx.zzm(bArr, i32, zzmoVar2, zzkwVar);
                                            str2 = str5;
                                            i9 = i41;
                                            i38 = i40;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else if (i12 == 0) {
                                            str2 = str5;
                                            i9 = i41;
                                            i38 = i2;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else {
                                            iZzo = zzkx.zzl(i28 == true ? 1 : 0, bArr, i32, i2, zzmoVar2, zzkwVar);
                                            str2 = str5;
                                            i9 = i41;
                                            i38 = i2;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i40 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        str5 = str2;
                                        i41 = i9;
                                        if (i12 == 2) {
                                            if (i12 == 1) {
                                                iZzo = i32 + 8;
                                                int i818 = zzkx.zza;
                                                zznaVar3 = (zzna) zzmoVar2;
                                                zznaVar3.zzf(zzkx.zze(bArr, i32));
                                                while (iZzo < i40) {
                                                    iZza4 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        zznaVar3.zzf(zzkx.zze(bArr, iZza4));
                                                        iZzo = iZza4 + 8;
                                                    }
                                                }
                                            }
                                            str2 = str5;
                                            i9 = i41;
                                            i38 = i40;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else {
                                            int i819 = zzkx.zza;
                                            zznaVar4 = (zzna) zzmoVar2;
                                            iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                            i42 = zzkwVar.zza;
                                            i43 = iZzo + i42;
                                            if (i43 <= bArr.length) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zznaVar4.zzh(zznaVar4.size() + (i42 / 8));
                                            while (iZzo < i43) {
                                                zznaVar4.zzf(zzkx.zze(bArr, iZzo));
                                                iZzo += 8;
                                            }
                                            if (iZzo != i43) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str2 = str5;
                                        i9 = i41;
                                        i38 = i40;
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i40 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        str5 = str2;
                                        i41 = i9;
                                        if (i12 == 2) {
                                            if (i12 == 5) {
                                                iZzo = i32 + 4;
                                                int i910 = zzkx.zza;
                                                zzmgVar = (zzmg) zzmoVar2;
                                                zzmgVar.zzh(zzkx.zzd(bArr, i32));
                                                while (iZzo < i40) {
                                                    iZza5 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        zzmgVar.zzh(zzkx.zzd(bArr, iZza5));
                                                        iZzo = iZza5 + 4;
                                                    }
                                                }
                                            }
                                            str2 = str5;
                                            i9 = i41;
                                            i38 = i40;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else {
                                            int i911 = zzkx.zza;
                                            zzmgVar2 = (zzmg) zzmoVar2;
                                            iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                            i44 = zzkwVar.zza;
                                            i45 = iZzo + i44;
                                            if (i45 <= bArr.length) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzmgVar2.zzi(zzmgVar2.size() + (i44 / 4));
                                            while (iZzo < i45) {
                                                zzmgVar2.zzh(zzkx.zzd(bArr, iZzo));
                                                iZzo += 4;
                                            }
                                            if (iZzo != i45) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str2 = str5;
                                        i9 = i41;
                                        i38 = i40;
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i40 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        str5 = str2;
                                        i41 = i9;
                                        if (i12 == 2) {
                                            if (i12 == 0) {
                                                int i912 = zzkx.zza;
                                                zzkyVar = (zzky) zzmoVar2;
                                                iZzo = zzkx.zzc(bArr, i32, zzkwVar);
                                                if (zzkwVar.zzb != 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                zzkyVar.zzf(z2);
                                                while (iZzo < i40) {
                                                    iZza6 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        iZzo = zzkx.zzc(bArr, iZza6, zzkwVar);
                                                        if (zzkwVar.zzb != 0) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        zzkyVar.zzf(z3);
                                                    }
                                                }
                                            }
                                            str2 = str5;
                                            i9 = i41;
                                            i38 = i40;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else {
                                            int i913 = zzkx.zza;
                                            zzkyVar2 = (zzky) zzmoVar2;
                                            iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                            i46 = zzkwVar.zza + iZzo;
                                            while (iZzo < i46) {
                                                iZzo = zzkx.zzc(bArr, iZzo, zzkwVar);
                                                if (zzkwVar.zzb != 0) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                zzkyVar2.zzf(z4);
                                            }
                                            if (iZzo != i46) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str2 = str5;
                                        i9 = i41;
                                        i38 = i40;
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                    case 26:
                                        i47 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        i48 = i9;
                                        if (i12 == 2) {
                                            str2 = str2;
                                            i9 = i48;
                                            i38 = i47;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else {
                                            if ((j2 & 536870912) == 0) {
                                                iZza7 = zzkx.zza(bArr, i32, zzkwVar);
                                                i53 = zzkwVar.zza;
                                                if (i53 >= 0) {
                                                    throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i53 == 0) {
                                                    obj2 = "";
                                                    zzmoVar2.add(obj2);
                                                } else {
                                                    obj2 = r6;
                                                    zzmoVar2.add(new String(bArr, iZza7, i53, zzmp.zza));
                                                    iZza7 += i53;
                                                }
                                                while (iZza7 < i47) {
                                                    iZza9 = zzkx.zza(bArr, iZza7, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        iZza7 = zzkx.zza(bArr, iZza9, zzkwVar);
                                                        i54 = zzkwVar.zza;
                                                        if (i54 >= 0) {
                                                            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i54 == 0) {
                                                            zzmoVar2.add(obj2);
                                                        } else {
                                                            zzmoVar2.add(new String(bArr, iZza7, i54, zzmp.zza));
                                                            iZza7 += i54;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZza7 = zzkx.zza(bArr, i32, zzkwVar);
                                                i49 = zzkwVar.zza;
                                                if (i49 >= 0) {
                                                    throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i49 == 0) {
                                                    zzmoVar2.add(r6);
                                                } else {
                                                    i50 = iZza7 + i49;
                                                    if (zzos.zza(bArr, iZza7, i50)) {
                                                        throw new zzmr("Protocol message had invalid UTF-8.");
                                                    }
                                                    zzmoVar2.add(new String(bArr, iZza7, i49, zzmp.zza));
                                                    iZza7 = i50;
                                                }
                                                while (iZza7 < i47) {
                                                    iZza8 = zzkx.zza(bArr, iZza7, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        iZza7 = zzkx.zza(bArr, iZza8, zzkwVar);
                                                        i51 = zzkwVar.zza;
                                                        if (i51 >= 0) {
                                                            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i51 == 0) {
                                                            zzmoVar2.add(r6);
                                                        } else {
                                                            i52 = iZza7 + i51;
                                                            if (zzos.zza(bArr, iZza7, i52)) {
                                                                throw new zzmr("Protocol message had invalid UTF-8.");
                                                            }
                                                            zzmoVar2.add(new String(bArr, iZza7, i51, zzmp.zza));
                                                            iZza7 = i52;
                                                        }
                                                    }
                                                }
                                            }
                                            iZzo = iZza7;
                                            str2 = str2;
                                            i9 = i48;
                                            i38 = i47;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        }
                                        break;
                                    case 27:
                                        i55 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        i48 = i9;
                                        if (i12 == 2) {
                                            i47 = i55;
                                            iZzo = zzkx.zzn(zzp(i10), i28 == true ? 1 : 0, bArr, i32, i2, zzmoVar2, zzkwVar);
                                            i9 = i48;
                                            i38 = i47;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        }
                                        i9 = i48;
                                        i38 = i55;
                                        iZzo = i32;
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                    case 28:
                                        i55 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        i48 = i9;
                                        if (i12 == 2) {
                                            iZza10 = zzkx.zza(bArr, i32, zzkwVar);
                                            i56 = zzkwVar.zza;
                                            if (i56 >= 0) {
                                                throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i56 <= bArr.length - iZza10) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i56 == 0) {
                                                zzmoVar2.add(zzlh.zzb);
                                            } else {
                                                zzmoVar2.add(zzlh.zzh(bArr, iZza10, i56));
                                                iZza10 += i56;
                                            }
                                            while (iZza10 < i55) {
                                                iZza11 = zzkx.zza(bArr, iZza10, zzkwVar);
                                                if (i28 == zzkwVar.zza) {
                                                    iZzo = iZza10;
                                                    i9 = i48;
                                                    i38 = i55;
                                                    if (iZzo != i32) {
                                                        i3 = i3;
                                                        i11 = i28 == true ? 1 : 0;
                                                        i6 = iZzo;
                                                        str = str2;
                                                        i9 = i9;
                                                        unsafe = unsafe3;
                                                        zznpVar4 = this;
                                                    } else {
                                                        i3 = i3;
                                                        i73 = i28 == true ? 1 : 0;
                                                        i2 = i38;
                                                        i72 = i10;
                                                        i74 = i7;
                                                        i71 = i9;
                                                        i75 = i8;
                                                        unsafe5 = unsafe3;
                                                        zznpVar4 = this;
                                                    }
                                                    break;
                                                } else {
                                                    iZza10 = zzkx.zza(bArr, iZza11, zzkwVar);
                                                    i57 = zzkwVar.zza;
                                                    if (i57 >= 0) {
                                                        throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i57 <= bArr.length - iZza10) {
                                                        throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i57 == 0) {
                                                        zzmoVar2.add(zzlh.zzb);
                                                    } else {
                                                        zzmoVar2.add(zzlh.zzh(bArr, iZza10, i57));
                                                        iZza10 += i57;
                                                    }
                                                }
                                            }
                                            iZzo = iZza10;
                                            i9 = i48;
                                            i38 = i55;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        }
                                        i9 = i48;
                                        i38 = i55;
                                        iZzo = i32;
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i55 = i2;
                                        i32 = i27;
                                        if (i12 == 2) {
                                            if (i12 == 0) {
                                                iZzl = zzkx.zzl(i28 == true ? 1 : 0, bArr, i32, i2, zzmoVar2, zzkwVar);
                                            }
                                            unsafe3 = unsafe5;
                                            i38 = i55;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else {
                                            iZzl = zzkx.zzm(bArr, i32, zzmoVar2, zzkwVar);
                                        }
                                        zzmkVarZzr2 = zzr(i10);
                                        zzoiVar = this.zzl;
                                        int i914 = zznz.zza;
                                        if (zzmkVarZzr2 != null) {
                                            i58 = iZzl;
                                            unsafe3 = unsafe5;
                                            i59 = i9;
                                        } else if (zzmoVar2 instanceof RandomAccess) {
                                            size2 = zzmoVar2.size();
                                            i58 = iZzl;
                                            objZzE2 = null;
                                            i60 = 0;
                                            i61 = 0;
                                            while (i60 < size2) {
                                                iIntValue2 = ((Integer) zzmoVar2.get(i60)).intValue();
                                                if (zzmkVarZzr2.zza(iIntValue2)) {
                                                    if (i60 != i61) {
                                                        zzmoVar2.set(i61, Integer.valueOf(iIntValue2));
                                                    }
                                                    i61++;
                                                    i62 = i9;
                                                } else {
                                                    i62 = i9;
                                                    objZzE2 = zznz.zzE(obj, i62, iIntValue2, objZzE2, zzoiVar);
                                                }
                                                i60++;
                                                i9 = i62;
                                                unsafe5 = unsafe5;
                                            }
                                            unsafe3 = unsafe5;
                                            i59 = i9;
                                            if (i61 != size2) {
                                                zzmoVar2.subList(i61, size2).clear();
                                            }
                                        } else {
                                            i58 = iZzl;
                                            unsafe3 = unsafe5;
                                            i59 = i9;
                                            it = zzmoVar2.iterator();
                                            objZzE = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!zzmkVarZzr2.zza(iIntValue)) {
                                                    objZzE = zznz.zzE(obj, i59, iIntValue, objZzE, zzoiVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        i9 = i59;
                                        iZzo = i58;
                                        i38 = i55;
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i55 = i2;
                                        i32 = i27;
                                        if (i12 == 2) {
                                            if (i12 == 0) {
                                                int i915 = zzkx.zza;
                                                zzmgVar3 = (zzmg) zzmoVar2;
                                                iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                                zzmgVar3.zzh(zzlj.zzb(zzkwVar.zza));
                                                while (iZzo < i55) {
                                                    iZza12 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        iZzo = zzkx.zza(bArr, iZza12, zzkwVar);
                                                        zzmgVar3.zzh(zzlj.zzb(zzkwVar.zza));
                                                    }
                                                }
                                            }
                                            unsafe3 = unsafe5;
                                            i38 = i55;
                                            iZzo = i32;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        } else {
                                            int i916 = zzkx.zza;
                                            zzmgVar4 = (zzmg) zzmoVar2;
                                            iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                            i63 = zzkwVar.zza + iZzo;
                                            while (iZzo < i63) {
                                                iZzo = zzkx.zza(bArr, iZzo, zzkwVar);
                                                zzmgVar4.zzh(zzlj.zzb(zzkwVar.zza));
                                            }
                                            if (iZzo != i63) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        unsafe3 = unsafe5;
                                        i38 = i55;
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        if (i12 == 2) {
                                            i32 = i27;
                                            if (i12 == 0) {
                                                unsafe3 = unsafe5;
                                                i38 = i2;
                                                iZzo = i32;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            } else {
                                                int i917 = zzkx.zza;
                                                zznaVar5 = (zzna) zzmoVar2;
                                                iZzo = zzkx.zzc(bArr, i32, zzkwVar);
                                                zznaVar5.zzf(zzlj.zzc(zzkwVar.zzb));
                                                i55 = i2;
                                                while (iZzo < i55) {
                                                    iZza13 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i28 == zzkwVar.zza) {
                                                        unsafe3 = unsafe5;
                                                        i38 = i55;
                                                        if (iZzo != i32) {
                                                            i3 = i3;
                                                            i11 = i28 == true ? 1 : 0;
                                                            i6 = iZzo;
                                                            str = str2;
                                                            i9 = i9;
                                                            unsafe = unsafe3;
                                                            zznpVar4 = this;
                                                        } else {
                                                            i3 = i3;
                                                            i73 = i28 == true ? 1 : 0;
                                                            i2 = i38;
                                                            i72 = i10;
                                                            i74 = i7;
                                                            i71 = i9;
                                                            i75 = i8;
                                                            unsafe5 = unsafe3;
                                                            zznpVar4 = this;
                                                        }
                                                    } else {
                                                        iZzo = zzkx.zzc(bArr, iZza13, zzkwVar);
                                                        zznaVar5.zzf(zzlj.zzc(zzkwVar.zzb));
                                                    }
                                                    break;
                                                }
                                                unsafe3 = unsafe5;
                                                i38 = i55;
                                                if (iZzo != i32) {
                                                    i3 = i3;
                                                    i11 = i28 == true ? 1 : 0;
                                                    i6 = iZzo;
                                                    str = str2;
                                                    i9 = i9;
                                                    unsafe = unsafe3;
                                                    zznpVar4 = this;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i28 == true ? 1 : 0;
                                                    i2 = i38;
                                                    i72 = i10;
                                                    i74 = i7;
                                                    i71 = i9;
                                                    i75 = i8;
                                                    unsafe5 = unsafe3;
                                                    zznpVar4 = this;
                                                }
                                            }
                                        } else {
                                            int i918 = zzkx.zza;
                                            zznaVar6 = (zzna) zzmoVar2;
                                            i32 = i27;
                                            iZzo = zzkx.zza(bArr, i32, zzkwVar);
                                            i64 = zzkwVar.zza + iZzo;
                                            while (iZzo < i64) {
                                                iZzo = zzkx.zzc(bArr, iZzo, zzkwVar);
                                                zznaVar6.zzf(zzlj.zzc(zzkwVar.zzb));
                                            }
                                            if (iZzo == i64) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            unsafe3 = unsafe5;
                                            i38 = i2;
                                            if (iZzo != i32) {
                                                i3 = i3;
                                                i11 = i28 == true ? 1 : 0;
                                                i6 = iZzo;
                                                str = str2;
                                                i9 = i9;
                                                unsafe = unsafe3;
                                                zznpVar4 = this;
                                            } else {
                                                i3 = i3;
                                                i73 = i28 == true ? 1 : 0;
                                                i2 = i38;
                                                i72 = i10;
                                                i74 = i7;
                                                i71 = i9;
                                                i75 = i8;
                                                unsafe5 = unsafe3;
                                                zznpVar4 = this;
                                            }
                                        }
                                        break;
                                    default:
                                        i31 = i2;
                                        unsafe3 = unsafe5;
                                        i32 = i27;
                                        i33 = i9;
                                        if (i12 == 3) {
                                            i65 = ((i28 == true ? 1 : 0) & (-8)) | 4;
                                            zznxVarZzp = zzp(i10);
                                            i9 = i33;
                                            i38 = i31;
                                            iZzo = zzkx.zzi(zznxVarZzp, bArr, i32, i2, i65, zzkwVar);
                                            zzmoVar2.add(zzkwVar.zzc);
                                            while (iZzo < i38) {
                                                iZza14 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                if (i28 == zzkwVar.zza) {
                                                    iZzo = zzkx.zzi(zznxVarZzp, bArr, iZza14, i2, i65, zzkwVar);
                                                    zzmoVar2.add(zzkwVar.zzc);
                                                }
                                            }
                                        } else {
                                            i9 = i33;
                                            i38 = i31;
                                            iZzo = i32;
                                        }
                                        if (iZzo != i32) {
                                            i3 = i3;
                                            i11 = i28 == true ? 1 : 0;
                                            i6 = iZzo;
                                            str = str2;
                                            i9 = i9;
                                            unsafe = unsafe3;
                                            zznpVar4 = this;
                                        } else {
                                            i3 = i3;
                                            i73 = i28 == true ? 1 : 0;
                                            i2 = i38;
                                            i72 = i10;
                                            i74 = i7;
                                            i71 = i9;
                                            i75 = i8;
                                            unsafe5 = unsafe3;
                                            zznpVar4 = this;
                                        }
                                        break;
                                }
                            } else {
                                unsafe2 = unsafe5;
                                i29 = i27;
                                str = str2;
                                if (iZzz == 50) {
                                    i11 = i28 == true ? 1 : 0;
                                    zznpVar4 = this;
                                    j3 = iArr[i10 + 2] & 1048575;
                                    switch (iZzz) {
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                            obj = obj;
                                            str = str;
                                            i11 = i11 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            i10 = i10;
                                            if (i12 == 1) {
                                                iZzo = i29 + 8;
                                                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzkx.zze(bArr, i29))));
                                                unsafe.putInt(obj, j3, i9);
                                            } else {
                                                iZzo = i29;
                                            }
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case Elf64.Ehdr.E_EHSIZE /* 52 */:
                                            obj = obj;
                                            str = str;
                                            i11 = i11 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            i10 = i10;
                                            if (i12 == 5) {
                                                iZzo = i29 + 4;
                                                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzkx.zzd(bArr, i29))));
                                                unsafe.putInt(obj, j3, i9);
                                            } else {
                                                iZzo = i29;
                                            }
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case 53:
                                        case Elf64.Ehdr.E_PHENTSIZE /* 54 */:
                                            obj = obj;
                                            str = str;
                                            i11 = i11 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            i10 = i10;
                                            if (i12 == 0) {
                                                iZzo = zzkx.zzc(bArr, i29, zzkwVar);
                                                unsafe.putObject(obj, j, Long.valueOf(zzkwVar.zzb));
                                                unsafe.putInt(obj, j3, i9);
                                            } else {
                                                iZzo = i29;
                                            }
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case 55:
                                        case Elf64.Ehdr.E_SHSTRNDX /* 62 */:
                                            obj = obj;
                                            str = str;
                                            i11 = i11 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            i10 = i10;
                                            if (i12 == 0) {
                                                iZzo = zzkx.zza(bArr, i29, zzkwVar);
                                                unsafe.putObject(obj, j, Integer.valueOf(zzkwVar.zza));
                                                unsafe.putInt(obj, j3, i9);
                                            } else {
                                                iZzo = i29;
                                            }
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case 56:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                            obj = obj;
                                            str = str;
                                            i11 = i11 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            i10 = i10;
                                            if (i12 == 1) {
                                                iZzo = i29 + 8;
                                                unsafe.putObject(obj, j, Long.valueOf(zzkx.zze(bArr, i29)));
                                                unsafe.putInt(obj, j3, i9);
                                            } else {
                                                iZzo = i29;
                                            }
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case 57:
                                        case 64:
                                            obj = obj;
                                            str = str;
                                            i11 = i11 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            i10 = i10;
                                            if (i12 == 5) {
                                                iZzo = i29 + 4;
                                                unsafe.putObject(obj, j, Integer.valueOf(zzkx.zzd(bArr, i29)));
                                                unsafe.putInt(obj, j3, i9);
                                            } else {
                                                iZzo = i29;
                                            }
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case Elf64.Ehdr.E_SHENTSIZE /* 58 */:
                                            obj = obj;
                                            str = str;
                                            i11 = i11 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            i10 = i10;
                                            if (i12 == 0) {
                                                iZzo = zzkx.zzc(bArr, i29, zzkwVar);
                                                if (zzkwVar.zzb != 0) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                unsafe.putObject(obj, j, Boolean.valueOf(z5));
                                                unsafe.putInt(obj, j3, i9);
                                            } else {
                                                iZzo = i29;
                                            }
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case 59:
                                            obj = obj;
                                            str = str;
                                            i11 = i11 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            if (i12 == 2) {
                                                iZza15 = zzkx.zza(bArr, i29, zzkwVar);
                                                i66 = zzkwVar.zza;
                                                if (i66 == 0) {
                                                    unsafe.putObject(obj, j, "");
                                                } else {
                                                    i67 = iZza15 + i66;
                                                    if ((i14 & 536870912) == 0) {
                                                    }
                                                    unsafe.putObject(obj, j, new String(bArr, iZza15, i66, zzmp.zza));
                                                    iZza15 = i67;
                                                }
                                                unsafe.putInt(obj, j3, i9);
                                                iZzo = iZza15;
                                            } else {
                                                i10 = i10;
                                                iZzo = i29;
                                            }
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case 60:
                                            obj = obj;
                                            str = str;
                                            i11 = i11 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            if (i12 == 2) {
                                                Object objZzu3 = zznpVar4.zzu(obj, i9, i10);
                                                iZzo = zzkx.zzj(objZzu3, zznpVar4.zzp(i10), bArr, i29, i2, zzkwVar);
                                                zznpVar4.zzv(obj, i9, i10, objZzu3);
                                                i10 = i10;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                            }
                                            i10 = i10;
                                            iZzo = i29;
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                            obj = obj;
                                            str = str;
                                            i11 = i11 == true ? 1 : 0;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            if (i12 == 2) {
                                                int iZzg2 = zzkx.zzg(bArr, i29, zzkwVar);
                                                unsafe.putObject(obj, j, zzkwVar.zzc);
                                                unsafe.putInt(obj, j3, i9);
                                                iZzo = iZzg2;
                                                i10 = i10;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                            }
                                            i10 = i10;
                                            iZzo = i29;
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case 63:
                                            obj = obj;
                                            str = str;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            if (i12 == 0) {
                                                iZzo = zzkx.zza(bArr, i29, zzkwVar);
                                                i68 = zzkwVar.zza;
                                                zzmkVarZzr3 = zznpVar4.zzr(i10);
                                                if (zzmkVarZzr3 != null) {
                                                    i11 = i11 == true ? 1 : 0;
                                                    unsafe.putObject(obj, j, Integer.valueOf(i68));
                                                    unsafe.putInt(obj, j3, i9);
                                                } else {
                                                    i11 = i11 == true ? 1 : 0;
                                                    unsafe.putObject(obj, j, Integer.valueOf(i68));
                                                    unsafe.putInt(obj, j3, i9);
                                                }
                                                i10 = i10;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                            }
                                            i11 = i11 == true ? 1 : 0;
                                            i10 = i10;
                                            iZzo = i29;
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case 66:
                                            obj = obj;
                                            str = str;
                                            i9 = i9;
                                            unsafe = unsafe2;
                                            if (i12 == 0) {
                                                iZzo = zzkx.zza(bArr, i29, zzkwVar);
                                                unsafe.putObject(obj, j, Integer.valueOf(zzlj.zzb(zzkwVar.zza)));
                                                unsafe.putInt(obj, j3, i9);
                                                i11 = i11 == true ? 1 : 0;
                                                i10 = i10;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                            }
                                            i11 = i11 == true ? 1 : 0;
                                            i10 = i10;
                                            iZzo = i29;
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                        case 67:
                                            obj = obj;
                                            str = str;
                                            i9 = i9;
                                            if (i12 == 0) {
                                                unsafe = unsafe2;
                                                i11 = i11 == true ? 1 : 0;
                                                i10 = i10;
                                                iZzo = i29;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                            } else {
                                                int iZzc5 = zzkx.zzc(bArr, i29, zzkwVar);
                                                unsafe = unsafe2;
                                                unsafe.putObject(obj, j, Long.valueOf(zzlj.zzc(zzkwVar.zzb)));
                                                unsafe.putInt(obj, j3, i9);
                                                iZzo = iZzc5;
                                                i11 = i11 == true ? 1 : 0;
                                                i10 = i10;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                            }
                                            break;
                                        case 68:
                                            if (i12 == 3) {
                                                unsafe = unsafe2;
                                                i10 = i10;
                                                iZzo = i29;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                            } else {
                                                int i919 = ((i11 == true ? 1 : 0) & (-8)) | 4;
                                                obj = obj;
                                                Object objZzu4 = zznpVar4.zzu(obj, i9, i10);
                                                str = str;
                                                i9 = i9;
                                                iZzo = zzkx.zzk(objZzu4, zznpVar4.zzp(i10), bArr, i29, i2, i919, zzkwVar);
                                                zznpVar4.zzv(obj, i9, i10, objZzu4);
                                                i11 = i11 == true ? 1 : 0;
                                                unsafe = unsafe2;
                                                i10 = i10;
                                                if (iZzo != i29) {
                                                    i3 = i3;
                                                    i6 = iZzo;
                                                    i10 = i10;
                                                } else {
                                                    i3 = i3;
                                                    i73 = i11 == true ? 1 : 0;
                                                    i71 = i9;
                                                    unsafe5 = unsafe;
                                                    i72 = i10;
                                                }
                                                i74 = i7;
                                                i75 = i8;
                                                i2 = i2;
                                            }
                                            break;
                                        default:
                                            unsafe = unsafe2;
                                            i10 = i10;
                                            iZzo = i29;
                                            if (iZzo != i29) {
                                                i3 = i3;
                                                i6 = iZzo;
                                                i10 = i10;
                                            } else {
                                                i3 = i3;
                                                i73 = i11 == true ? 1 : 0;
                                                i71 = i9;
                                                unsafe5 = unsafe;
                                                i72 = i10;
                                            }
                                            i74 = i7;
                                            i75 = i8;
                                            i2 = i2;
                                            break;
                                    }
                                } else {
                                    if (i12 == 2) {
                                        Object objZzq2 = zzq(i10);
                                        unsafe4 = unsafe2;
                                        object = unsafe4.getObject(obj, j);
                                        if (!((zzng) object).zze()) {
                                            zzng zzngVarZzc2 = zzng.zza().zzc();
                                            zznh.zza(zzngVarZzc2, object);
                                            unsafe4.putObject(obj, j, zzngVarZzc2);
                                            object = zzngVarZzc2;
                                        }
                                        zzne zzneVarZze2 = ((zznf) objZzq2).zze();
                                        zzng zzngVar5 = (zzng) object;
                                        int iZza17 = zzkx.zza(bArr, i29, zzkwVar);
                                        i69 = zzkwVar.zza;
                                        if (i69 >= 0) {
                                        }
                                        throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                    }
                                    zznpVar4 = this;
                                    obj = obj;
                                    str = str;
                                    i6 = i29;
                                    i11 = i28 == true ? 1 : 0;
                                    i9 = i9;
                                    unsafe = unsafe2;
                                    i3 = i3;
                                }
                            }
                        } else if (i12 == 2) {
                            zzmoVarZzg = (zzmo) unsafe5.getObject(obj, j);
                            if (!zzmoVarZzg.zza()) {
                                size = zzmoVarZzg.size();
                                if (size == 0) {
                                    i30 = 10;
                                } else {
                                    i30 = size + size;
                                }
                                zzmoVarZzg = zzmoVarZzg.zzg(i30);
                                unsafe5.putObject(obj, j, zzmoVarZzg);
                            }
                            iZzo = zzkx.zzn(zznpVar3.zzp(i10), i28 == true ? 1 : 0, bArr, i27, i2, zzmoVarZzg, zzkwVar);
                            i2 = i2;
                            i3 = i3;
                            i73 = i28 == true ? 1 : 0;
                            i72 = i10;
                            i74 = i7;
                            i71 = i9;
                            i75 = i8;
                            zznpVar4 = this;
                        } else {
                            unsafe2 = unsafe5;
                            i29 = i27;
                            str = str2;
                            zznpVar4 = this;
                            obj = obj;
                            str = str;
                            i6 = i29;
                            i11 = i28 == true ? 1 : 0;
                            i9 = i9;
                            unsafe = unsafe2;
                            i3 = i3;
                        }
                    }
                } else {
                    i6 = iZzb;
                    i7 = i74;
                    i8 = i75;
                    str = "Failed to parse the message.";
                    unsafe = unsafe5;
                    i9 = i78;
                    i10 = 0;
                    i11 = i4;
                }
                if (i11 == i3) {
                }
                if (zznpVar4.zzh) {
                    zzlrVar = zzkwVar.zzd;
                    int i108 = zzlr.zzb;
                    int i109 = zznu.zza;
                    if (zzlrVar != zzlr.zza) {
                        zznmVar = zznpVar4.zzg;
                        int i1010 = zzkx.zza;
                        if (zzlrVar.zzb(zznmVar, i9) == null) {
                            throw null;
                        }
                        iZzo = zzkx.zzo(i11 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                    } else {
                        iZzo = zzkx.zzo(i11 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                    }
                } else {
                    iZzo = zzkx.zzo(i11 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                }
                i73 = i11;
                i71 = i9;
                i72 = i10;
                unsafe5 = unsafe;
                i74 = i7;
                i75 = i8;
                i2 = i2;
            } else {
                str = "Failed to parse the message.";
                unsafe = unsafe5;
            }
        }
        if (i75 != 1048575) {
            unsafe.putInt(obj, i75, i74);
        }
        int i110 = zznpVar4.zzj;
        ?? Zza = 0;
        while (i110 < zznpVar4.zzk) {
            int[] iArr2 = zznpVar4.zzi;
            zzoi zzoiVar2 = zznpVar4.zzl;
            int[] iArr3 = zznpVar4.zzc;
            int i111 = iArr2[i110];
            int i112 = iArr3[i111];
            Object objZzn = zzop.zzn(obj, zznpVar4.zzx(i111) & 1048575);
            if (objZzn != null && (zzmkVarZzr = zznpVar4.zzr(i111)) != null) {
                zzne zzneVarZze3 = ((zznf) zznpVar4.zzq(i111)).zze();
                Iterator it2 = ((zzng) objZzn).entrySet().iterator();
                Zza = Zza;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (zzmkVarZzr.zza(((Integer) entry.getValue()).intValue())) {
                        Zza = Zza;
                    } else {
                        if (Zza == 0) {
                            Zza = zzoiVar2.zza(obj);
                        }
                        int iZzc6 = zznf.zzc(zzneVarZze3, entry.getKey(), entry.getValue());
                        zzlh zzlhVar = zzlh.zzb;
                        byte[] bArr2 = new byte[iZzc6];
                        int i113 = zzlm.zzb;
                        zzlk zzlkVar = new zzlk(bArr2, 0, iZzc6);
                        try {
                            zznf.zzb(zzlkVar, zzneVarZze3, entry.getKey(), entry.getValue());
                            ((zzoj) Zza).zzk((i112 << 3) | 2, zzle.zza(zzlkVar, bArr2));
                            it2.remove();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    Zza = Zza;
                }
            }
            i110++;
            zznpVar4 = this;
            Zza = (zzoj) Zza;
        }
        if (Zza != 0) {
            ((zzmf) obj).zzc = Zza;
        }
        if (i3 != 0) {
            String str6 = str;
            if (iZzo > i2 || i73 != i3) {
                throw new zzmr(str6);
            }
        } else if (iZzo != i2) {
            throw new zzmr(str);
        }
        return iZzo;
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzkw zzkwVar) throws IOException {
        zzh(obj, bArr, i, i2, 0, zzkwVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zznx
    public final void zzj(Object obj) {
        if (zzA(obj)) {
            if (obj instanceof zzmf) {
                zzmf zzmfVar = (zzmf) obj;
                zzmfVar.zzcm(Integer.MAX_VALUE);
                zzmfVar.zza = 0;
                zzmfVar.zzcg();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzx = zzx(i);
                int i2 = 1048575 & iZzx;
                int iZzz = zzz(iZzx);
                long j = i2;
                if (iZzz != 9) {
                    if (iZzz != 60 && iZzz != 68) {
                        switch (iZzz) {
                            case 17:
                                if (zzJ(obj, i)) {
                                    zzp(i).zzj(zzb.getObject(obj, j));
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
                                ((zzmo) zzop.zzn(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzng) object).zzd();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzL(obj, iArr[i], i)) {
                        zzp(i).zzj(zzb.getObject(obj, j));
                    }
                } else if (zzJ(obj, i)) {
                    zzp(i).zzj(zzb.getObject(obj, j));
                }
            }
            this.zzl.zzb(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f1 A[LOOP:2: B:53:0x00e0->B:58:0x00f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x010e A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zznx
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        List list;
        zznx zznxVarZzp;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int iZzx = zzx(i7);
            int i9 = iArr2[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = zzb.getInt(obj, i10);
                }
                i2 = i4;
                i = i10;
            } else {
                i = i6;
                i2 = i4;
            }
            if ((268435456 & iZzx) != 0 && !zzI(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZzz = zzz(iZzx);
            if (iZzz == 9 || iZzz == 17) {
                if (zzI(obj, i7, i, i2, i11) && !zzw(obj, iZzx, zzp(i7))) {
                    return false;
                }
            } else if (iZzz == 27) {
                list = (List) zzop.zzn(obj, iZzx & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zznxVarZzp = zzp(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zznxVarZzp.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzz == 60 || iZzz == 68) {
                if (zzL(obj, i8, i7) && !zzw(obj, iZzx, zzp(i7))) {
                    return false;
                }
            } else if (iZzz == 49) {
                list = (List) zzop.zzn(obj, iZzx & 1048575);
                if (list.isEmpty()) {
                    zznxVarZzp = zzp(i7);
                    while (i3 < list.size()) {
                        if (!zznxVarZzp.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzz != 50) {
                continue;
            } else {
                zzng zzngVar = (zzng) zzop.zzn(obj, iZzx & 1048575);
                if (!zzngVar.isEmpty() && ((zznf) zzq(i7)).zze().zzc.zza() == zzou.MESSAGE) {
                    zznx zznxVarZzb = null;
                    for (Object obj2 : zzngVar.values()) {
                        if (zznxVarZzb == null) {
                            zznxVarZzb = zznu.zza().zzb(obj2.getClass());
                        }
                        if (!zznxVarZzb.zzk(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return !this.zzh || ((zzmc) obj).zzb.zze();
    }
}
