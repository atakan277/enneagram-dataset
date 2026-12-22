package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzahq {
    public static final zzaho zza = new zzaho() { // from class: com.google.android.gms.internal.ads.zzahn
    };

    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x0102  */
    /* JADX WARN: Code duplicated, block: B:58:0x010c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc A[SYNTHETIC] */
    public static final zzcd zza(byte[] bArr, int i, zzaho zzahoVar, zzagr zzagrVar) {
        boolean z;
        zzahp zzahpVar;
        int i2;
        int iZze;
        zzahr zzahrVarZzf;
        ArrayList arrayList = new ArrayList();
        zzfu zzfuVar = new zzfu(bArr, i);
        boolean z2 = false;
        if (zzfuVar.zzb() < 10) {
            zzfk.zzf("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iZzo = zzfuVar.zzo();
            if (iZzo == 4801587) {
                int iZzm = zzfuVar.zzm();
                zzfuVar.zzL(1);
                int iZzm2 = zzfuVar.zzm();
                int iZzl = zzfuVar.zzl();
                if (iZzm != 2) {
                    if (iZzm == 3) {
                        if ((iZzm2 & 64) != 0) {
                            int iZzg = zzfuVar.zzg();
                            zzfuVar.zzL(iZzg);
                            iZzl -= iZzg + 4;
                        }
                    } else if (iZzm == 4) {
                        if ((iZzm2 & 64) != 0) {
                            int iZzl2 = zzfuVar.zzl();
                            zzfuVar.zzL(iZzl2 - 4);
                            iZzl -= iZzl2;
                        }
                        if ((iZzm2 & 16) != 0) {
                            iZzl -= 10;
                        }
                    } else {
                        zzfk.zzf("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iZzm);
                    }
                    if (iZzm < 4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    zzahpVar = new zzahp(iZzm, z, iZzl);
                } else if ((iZzm2 & 64) != 0) {
                    zzfk.zzf("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iZzm < 4 || (iZzm2 & 128) == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zzahpVar = new zzahp(iZzm, z, iZzl);
                }
                if (zzahpVar == null) {
                    return null;
                }
                int iZzd = zzfuVar.zzd();
                i2 = zzahpVar.zza == 2 ? 6 : 10;
                iZze = zzahpVar.zzc;
                if (zzahpVar.zzb) {
                    iZze = zze(zzfuVar, zzahpVar.zzc);
                }
                zzfuVar.zzJ(iZzd + iZze);
                if (!zzk(zzfuVar, zzahpVar.zza, i2, false)) {
                    if (zzahpVar.zza == 4 || !zzk(zzfuVar, 4, i2, true)) {
                        zzfk.zzf("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + zzahpVar.zza);
                        return null;
                    }
                    z2 = true;
                }
                while (zzfuVar.zzb() >= i2) {
                    zzahrVarZzf = zzf(zzahpVar.zza, zzfuVar, z2, i2, zzahoVar);
                    if (zzahrVarZzf != null) {
                        arrayList.add(zzahrVarZzf);
                    }
                }
                return new zzcd(arrayList);
            }
            zzfk.zzf("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.valueOf(String.format("%06X", Integer.valueOf(iZzo)))));
        }
        zzahpVar = null;
        if (zzahpVar == null) {
            return null;
        }
        int iZzd2 = zzfuVar.zzd();
        if (zzahpVar.zza == 2) {
        }
        iZze = zzahpVar.zzc;
        if (zzahpVar.zzb) {
            iZze = zze(zzfuVar, zzahpVar.zzc);
        }
        zzfuVar.zzJ(iZzd2 + iZze);
        if (!zzk(zzfuVar, zzahpVar.zza, i2, false)) {
            if (zzahpVar.zza == 4) {
            }
            zzfk.zzf("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + zzahpVar.zza);
            return null;
        }
        while (zzfuVar.zzb() >= i2) {
            zzahrVarZzf = zzf(zzahpVar.zza, zzfuVar, z2, i2, zzahoVar);
            if (zzahrVarZzf != null) {
                arrayList.add(zzahrVarZzf);
            }
        }
        return new zzcd(arrayList);
    }

    private static int zzb(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    private static int zzc(byte[] bArr, int i, int i2) {
        int iZzd = zzd(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iZzd;
        }
        while (true) {
            int length = bArr.length;
            if (iZzd >= length - 1) {
                return length;
            }
            int i3 = iZzd + 1;
            if ((iZzd - i) % 2 == 0 && bArr[i3] == 0) {
                return iZzd;
            }
            iZzd = zzd(bArr, i3);
        }
    }

    private static int zzd(byte[] bArr, int i) {
        while (true) {
            int length = bArr.length;
            if (i >= length) {
                return length;
            }
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
    }

    private static int zze(zzfu zzfuVar, int i) {
        byte[] bArrZzM = zzfuVar.zzM();
        int iZzd = zzfuVar.zzd();
        int i2 = iZzd;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iZzd + i) {
                return i;
            }
            if ((bArrZzM[i2] & 255) == 255 && bArrZzM[i3] == 0) {
                System.arraycopy(bArrZzM, i2 + 2, bArrZzM, i3, (i - (i2 - iZzd)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 15151. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private static com.google.android.gms.internal.ads.zzahr zzf(int r35, com.google.android.gms.internal.ads.zzfu r36, boolean r37, int r38, com.google.android.gms.internal.ads.zzaho r39) {
        /*
            Method dump skipped, instruction units count: 1515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahq.zzf(int, com.google.android.gms.internal.ads.zzfu, boolean, int, com.google.android.gms.internal.ads.zzaho):com.google.android.gms.internal.ads.zzahr");
    }

    private static zzgbc zzg(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return zzgbc.zzn("");
        }
        zzgaz zzgazVar = new zzgaz();
        int iZzc = zzc(bArr, i2, i);
        while (i2 < iZzc) {
            zzgazVar.zzf(new String(bArr, i2, iZzc - i2, zzj(i)));
            i2 = zzb(i) + iZzc;
            iZzc = zzc(bArr, i2, i);
        }
        zzgbc zzgbcVarZzi = zzgazVar.zzi();
        return zzgbcVarZzi.isEmpty() ? zzgbc.zzn("") : zzgbcVarZzi;
    }

    private static String zzh(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    private static String zzi(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0069 A[Catch: all -> 0x00a5, TryCatch #0 {all -> 0x00a5, blocks: (B:3:0x0008, B:7:0x0015, B:18:0x003d, B:21:0x0047, B:23:0x0069, B:27:0x006f, B:39:0x0089, B:40:0x008b, B:43:0x0091, B:46:0x009b, B:29:0x0079, B:33:0x0080, B:8:0x0022), top: B:53:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0079 A[Catch: all -> 0x00a5, TryCatch #0 {all -> 0x00a5, blocks: (B:3:0x0008, B:7:0x0015, B:18:0x003d, B:21:0x0047, B:23:0x0069, B:27:0x006f, B:39:0x0089, B:40:0x008b, B:43:0x0091, B:46:0x009b, B:29:0x0079, B:33:0x0080, B:8:0x0022), top: B:53:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089 A[Catch: all -> 0x00a5, TryCatch #0 {all -> 0x00a5, blocks: (B:3:0x0008, B:7:0x0015, B:18:0x003d, B:21:0x0047, B:23:0x0069, B:27:0x006f, B:39:0x0089, B:40:0x008b, B:43:0x0091, B:46:0x009b, B:29:0x0079, B:33:0x0080, B:8:0x0022), top: B:53:0x0008 }] */
    private static boolean zzk(zzfu zzfuVar, int i, int i2, boolean z) {
        boolean z2;
        int iZzo;
        long jZzo;
        int iZzq;
        int i3;
        int iZzd = zzfuVar.zzd();
        while (true) {
            try {
                z2 = true;
                z2 = true;
                int i4 = 1;
                int i5 = 1;
                if (zzfuVar.zzb() >= i2) {
                    if (i >= 3) {
                        iZzo = zzfuVar.zzg();
                        jZzo = zzfuVar.zzu();
                        iZzq = zzfuVar.zzq();
                    } else {
                        iZzo = zzfuVar.zzo();
                        jZzo = zzfuVar.zzo();
                        iZzq = 0;
                    }
                    if (iZzo != 0 || jZzo != 0 || iZzq != 0) {
                        if (i != 4 || z) {
                            if (i == 4) {
                                if ((iZzq & 64) != 0) {
                                    i4 = 0;
                                }
                                int i6 = i4;
                                i5 = iZzq & 1;
                                i3 = i6;
                            } else {
                                if (i == 3) {
                                    if ((iZzq & 32) != 0) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                    if ((iZzq & 128) != 0) {
                                    }
                                } else {
                                    i3 = 0;
                                }
                                i5 = 0;
                            }
                            if (i5 != 0) {
                                i3 += 4;
                            }
                            if (jZzo >= i3 && zzfuVar.zzb() >= jZzo) {
                                zzfuVar.zzL((int) jZzo);
                            }
                        } else if ((8421504 & jZzo) == 0) {
                            long j = ((jZzo >> 16) & 255) << 14;
                            jZzo = ((jZzo >> 24) << 21) | j | (jZzo & 255) | (((jZzo >> 8) & 255) << 7);
                            if (i == 4) {
                                if ((iZzq & 64) != 0) {
                                    i4 = 0;
                                }
                                int i7 = i4;
                                i5 = iZzq & 1;
                                i3 = i7;
                            } else {
                                if (i == 3) {
                                    if ((iZzq & 32) != 0) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                    if ((iZzq & 128) != 0) {
                                    }
                                } else {
                                    i3 = 0;
                                }
                                i5 = 0;
                            }
                            if (i5 != 0) {
                                i3 += 4;
                            }
                            if (jZzo >= i3) {
                                zzfuVar.zzL((int) jZzo);
                            }
                        }
                        z2 = false;
                        break;
                    }
                    break;
                }
                break;
            } catch (Throwable th) {
                zzfuVar.zzK(iZzd);
                throw th;
            }
        }
        zzfuVar.zzK(iZzd);
        return z2;
    }

    private static byte[] zzl(byte[] bArr, int i, int i2) {
        return i2 <= i ? zzgd.zzf : Arrays.copyOfRange(bArr, i, i2);
    }

    private static Charset zzj(int i) {
        if (i == 1) {
            return zzfxs.zzf;
        }
        if (i != 2) {
            return i != 3 ? zzfxs.zzb : zzfxs.zzc;
        }
        return zzfxs.zzd;
    }
}
