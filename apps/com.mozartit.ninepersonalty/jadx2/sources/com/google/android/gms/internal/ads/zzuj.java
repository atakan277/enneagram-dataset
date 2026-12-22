package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.util.Pair;
import com.facebook.appevents.AppEventsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzuj {
    public static final /* synthetic */ int zza = 0;
    private static final Pattern zzb = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap zzc = new HashMap();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x0243  */
    /* JADX WARN: Code duplicated, block: B:15:0x0064  */
    /* JADX WARN: Code duplicated, block: B:232:0x0410  */
    /* JADX WARN: Code duplicated, block: B:314:0x0541  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v76 int, still in use, count: 1, list:
      (r3v76 int) from 0x006d: IF  (r3v76 int) != (1567 int)  -> B:18:0x006f A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v76 int, still in use, count: 1, list:
      (r3v76 int) from 0x006d: IF  (r3v76 int) != (1567 int)  -> B:18:0x006f A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Pair zza(zzan zzanVar) {
        int i;
        int i2;
        int i3;
        Pair pair;
        int i4;
        int i5;
        Integer num;
        Pair pair2;
        int i6;
        int i7;
        int i8;
        Integer num2;
        Integer num3;
        String str = zzanVar.zzk;
        if (str != null) {
            String[] strArrSplit = str.split("\\.");
            int i9 = 3;
            int i10 = 2;
            if (!"video/dolby-vision".equals(zzanVar.zzn)) {
                switch (strArrSplit[0]) {
                    case "avc1":
                    case "avc2":
                        String str2 = zzanVar.zzk;
                        int length = strArrSplit.length;
                        if (length < 2) {
                            zzfk.zzf("MediaCodecUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str2)));
                            break;
                        } else {
                            try {
                                if (strArrSplit[1].length() == 6) {
                                    i = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                                    i2 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                                } else if (length < 3) {
                                    zzfk.zzf("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str2);
                                } else {
                                    i = Integer.parseInt(strArrSplit[1]);
                                    i2 = Integer.parseInt(strArrSplit[2]);
                                }
                                if (i == 66) {
                                    i10 = 1;
                                } else if (i != 77) {
                                    if (i == 88) {
                                        i10 = 4;
                                    } else if (i == 100) {
                                        i10 = 8;
                                    } else if (i == 110) {
                                        i10 = 16;
                                    } else if (i != 122) {
                                        i10 = i != 244 ? -1 : 64;
                                    } else {
                                        i10 = 32;
                                    }
                                }
                                if (i10 == -1) {
                                    zzfk.zzf("MediaCodecUtil", "Unknown AVC profile: " + i);
                                } else {
                                    switch (i2) {
                                        case 10:
                                            i3 = 1;
                                            break;
                                        case 11:
                                            i3 = 4;
                                            break;
                                        case 12:
                                            i3 = 8;
                                            break;
                                        case 13:
                                            i3 = 16;
                                            break;
                                        default:
                                            switch (i2) {
                                                case 20:
                                                    i3 = 32;
                                                    break;
                                                case 21:
                                                    i3 = 64;
                                                    break;
                                                case 22:
                                                    i3 = 128;
                                                    break;
                                                default:
                                                    switch (i2) {
                                                        case 30:
                                                            i3 = 256;
                                                            break;
                                                        case 31:
                                                            i3 = 512;
                                                            break;
                                                        case 32:
                                                            i3 = 1024;
                                                            break;
                                                        default:
                                                            switch (i2) {
                                                                case 40:
                                                                    i3 = 2048;
                                                                    break;
                                                                case 41:
                                                                    i3 = 4096;
                                                                    break;
                                                                case 42:
                                                                    i3 = 8192;
                                                                    break;
                                                                default:
                                                                    switch (i2) {
                                                                        case 50:
                                                                            i3 = 16384;
                                                                            break;
                                                                        case 51:
                                                                            i3 = 32768;
                                                                            break;
                                                                        case 52:
                                                                            i3 = 65536;
                                                                            break;
                                                                        default:
                                                                            i3 = -1;
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    if (i3 != -1) {
                                        pair = new Pair(Integer.valueOf(i10), Integer.valueOf(i3));
                                        return pair;
                                    }
                                    zzfk.zzf("MediaCodecUtil", "Unknown AVC level: " + i2);
                                }
                            } catch (NumberFormatException unused) {
                                zzfk.zzf("MediaCodecUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str2)));
                            }
                            break;
                        }
                        break;
                    case "vp09":
                        String str3 = zzanVar.zzk;
                        if (strArrSplit.length < 3) {
                            zzfk.zzf("MediaCodecUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str3)));
                            break;
                        } else {
                            try {
                                int i11 = Integer.parseInt(strArrSplit[1]);
                                int i12 = Integer.parseInt(strArrSplit[2]);
                                if (i11 == 0) {
                                    i4 = 1;
                                } else if (i11 == 1) {
                                    i4 = 2;
                                } else if (i11 != 2) {
                                    i4 = i11 != 3 ? -1 : 8;
                                } else {
                                    i4 = 4;
                                }
                                if (i4 == -1) {
                                    zzfk.zzf("MediaCodecUtil", "Unknown VP9 profile: " + i11);
                                } else {
                                    if (i12 == 10) {
                                        i10 = 1;
                                    } else if (i12 != 11) {
                                        if (i12 == 20) {
                                            i10 = 4;
                                        } else if (i12 == 21) {
                                            i10 = 8;
                                        } else if (i12 == 30) {
                                            i10 = 16;
                                        } else if (i12 == 31) {
                                            i10 = 32;
                                        } else if (i12 == 40) {
                                            i10 = 64;
                                        } else if (i12 == 41) {
                                            i10 = 128;
                                        } else if (i12 == 50) {
                                            i10 = 256;
                                        } else if (i12 != 51) {
                                            switch (i12) {
                                                case 60:
                                                    i10 = 2048;
                                                    break;
                                                case 61:
                                                    i10 = 4096;
                                                    break;
                                                case 62:
                                                    i10 = 8192;
                                                    break;
                                                default:
                                                    i10 = -1;
                                                    break;
                                            }
                                        } else {
                                            i10 = 512;
                                        }
                                    }
                                    if (i10 != -1) {
                                        pair = new Pair(Integer.valueOf(i4), Integer.valueOf(i10));
                                        return pair;
                                    }
                                    zzfk.zzf("MediaCodecUtil", "Unknown VP9 level: " + i12);
                                }
                            } catch (NumberFormatException unused2) {
                                zzfk.zzf("MediaCodecUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str3)));
                            }
                            break;
                        }
                        break;
                    case "hev1":
                    case "hvc1":
                        String str4 = zzanVar.zzk;
                        zzt zztVar = zzanVar.zzz;
                        if (strArrSplit.length >= 4) {
                            Matcher matcher = zzb.matcher(strArrSplit[1]);
                            if (!matcher.matches()) {
                                zzfk.zzf("MediaCodecUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str4)));
                            } else {
                                String strGroup = matcher.group(1);
                                if (AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(strGroup)) {
                                    i5 = 1;
                                } else if (!"2".equals(strGroup)) {
                                    zzfk.zzf("MediaCodecUtil", "Unknown HEVC profile string: ".concat(String.valueOf(strGroup)));
                                } else {
                                    i5 = (zztVar == null || zztVar.zzf != 6) ? 2 : 4096;
                                }
                                String str5 = strArrSplit[3];
                                if (str5 != null) {
                                    switch (str5.hashCode()) {
                                        case 70821:
                                            if (!str5.equals("H30")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 13;
                                            }
                                            break;
                                        case 70914:
                                            if (!str5.equals("H60")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 14;
                                            }
                                            break;
                                        case 70917:
                                            if (!str5.equals("H63")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 15;
                                            }
                                            break;
                                        case 71007:
                                            if (!str5.equals("H90")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 16;
                                            }
                                            break;
                                        case 71010:
                                            if (!str5.equals("H93")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 17;
                                            }
                                            break;
                                        case 74665:
                                            if (!str5.equals("L30")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 0;
                                            }
                                            break;
                                        case 74758:
                                            if (!str5.equals("L60")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 1;
                                            }
                                            break;
                                        case 74761:
                                            if (!str5.equals("L63")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 2;
                                            }
                                            break;
                                        case 74851:
                                            if (!str5.equals("L90")) {
                                                i9 = -1;
                                            }
                                            break;
                                        case 74854:
                                            if (!str5.equals("L93")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 4;
                                            }
                                            break;
                                        case 2193639:
                                            if (!str5.equals("H120")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 18;
                                            }
                                            break;
                                        case 2193642:
                                            if (!str5.equals("H123")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 19;
                                            }
                                            break;
                                        case 2193732:
                                            if (!str5.equals("H150")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 20;
                                            }
                                            break;
                                        case 2193735:
                                            if (!str5.equals("H153")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 21;
                                            }
                                            break;
                                        case 2193738:
                                            if (!str5.equals("H156")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 22;
                                            }
                                            break;
                                        case 2193825:
                                            if (!str5.equals("H180")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 23;
                                            }
                                            break;
                                        case 2193828:
                                            if (!str5.equals("H183")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 24;
                                            }
                                            break;
                                        case 2193831:
                                            if (!str5.equals("H186")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 25;
                                            }
                                            break;
                                        case 2312803:
                                            if (!str5.equals("L120")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 5;
                                            }
                                            break;
                                        case 2312806:
                                            if (!str5.equals("L123")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 6;
                                            }
                                            break;
                                        case 2312896:
                                            if (!str5.equals("L150")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 7;
                                            }
                                            break;
                                        case 2312899:
                                            if (!str5.equals("L153")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 8;
                                            }
                                            break;
                                        case 2312902:
                                            if (!str5.equals("L156")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 9;
                                            }
                                            break;
                                        case 2312989:
                                            if (!str5.equals("L180")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 10;
                                            }
                                            break;
                                        case 2312992:
                                            if (!str5.equals("L183")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 11;
                                            }
                                            break;
                                        case 2312995:
                                            if (!str5.equals("L186")) {
                                                i9 = -1;
                                            } else {
                                                i9 = 12;
                                            }
                                            break;
                                        default:
                                            i9 = -1;
                                            break;
                                    }
                                    switch (i9) {
                                        case 0:
                                            num = 1;
                                            break;
                                        case 1:
                                            num = 4;
                                            break;
                                        case 2:
                                            num = 16;
                                            break;
                                        case 3:
                                            num = 64;
                                            break;
                                        case 4:
                                            num = 256;
                                            break;
                                        case 5:
                                            num = 1024;
                                            break;
                                        case 6:
                                            num = 4096;
                                            break;
                                        case 7:
                                            num = 16384;
                                            break;
                                        case 8:
                                            num = 65536;
                                            break;
                                        case 9:
                                            num = 262144;
                                            break;
                                        case 10:
                                            num = 1048576;
                                            break;
                                        case 11:
                                            num = 4194304;
                                            break;
                                        case 12:
                                            num = 16777216;
                                            break;
                                        case 13:
                                            num = 2;
                                            break;
                                        case 14:
                                            num = 8;
                                            break;
                                        case 15:
                                            num = 32;
                                            break;
                                        case 16:
                                            num = 128;
                                            break;
                                        case 17:
                                            num = 512;
                                            break;
                                        case 18:
                                            num = 2048;
                                            break;
                                        case 19:
                                            num = 8192;
                                            break;
                                        case 20:
                                            num = 32768;
                                            break;
                                        case 21:
                                            num = 131072;
                                            break;
                                        case 22:
                                            num = 524288;
                                            break;
                                        case 23:
                                            num = 2097152;
                                            break;
                                        case 24:
                                            num = 8388608;
                                            break;
                                        case 25:
                                            num = 33554432;
                                            break;
                                        default:
                                            num = null;
                                            break;
                                    }
                                } else {
                                    num = null;
                                }
                                if (num != null) {
                                    pair2 = new Pair(Integer.valueOf(i5), num);
                                    return pair2;
                                }
                                zzfk.zzf("MediaCodecUtil", "Unknown HEVC level string: ".concat(String.valueOf(str5)));
                            }
                            break;
                        } else {
                            zzfk.zzf("MediaCodecUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str4)));
                            break;
                        }
                        break;
                    case "av01":
                        String str6 = zzanVar.zzk;
                        zzt zztVar2 = zzanVar.zzz;
                        if (strArrSplit.length < 4) {
                            zzfk.zzf("MediaCodecUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str6)));
                            break;
                        } else {
                            try {
                                int i13 = Integer.parseInt(strArrSplit[1]);
                                int i14 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                                int i15 = Integer.parseInt(strArrSplit[3]);
                                if (i13 != 0) {
                                    zzfk.zzf("MediaCodecUtil", "Unknown AV1 profile: " + i13);
                                } else {
                                    if (i15 == 8) {
                                        i6 = 1;
                                    } else if (i15 != 10) {
                                        zzfk.zzf("MediaCodecUtil", "Unknown AV1 bit depth: " + i15);
                                    } else {
                                        i6 = (zztVar2 == null || !(zztVar2.zzg != null || (i8 = zztVar2.zzf) == 7 || i8 == 6)) ? 2 : 4096;
                                    }
                                    switch (i14) {
                                        case 0:
                                            i7 = 1;
                                            break;
                                        case 1:
                                            i7 = 2;
                                            break;
                                        case 2:
                                            i7 = 4;
                                            break;
                                        case 3:
                                            i7 = 8;
                                            break;
                                        case 4:
                                            i7 = 16;
                                            break;
                                        case 5:
                                            i7 = 32;
                                            break;
                                        case 6:
                                            i7 = 64;
                                            break;
                                        case 7:
                                            i7 = 128;
                                            break;
                                        case 8:
                                            i7 = 256;
                                            break;
                                        case 9:
                                            i7 = 512;
                                            break;
                                        case 10:
                                            i7 = 1024;
                                            break;
                                        case 11:
                                            i7 = 2048;
                                            break;
                                        case 12:
                                            i7 = 4096;
                                            break;
                                        case 13:
                                            i7 = 8192;
                                            break;
                                        case 14:
                                            i7 = 16384;
                                            break;
                                        case 15:
                                            i7 = 32768;
                                            break;
                                        case 16:
                                            i7 = 65536;
                                            break;
                                        case 17:
                                            i7 = 131072;
                                            break;
                                        case 18:
                                            i7 = 262144;
                                            break;
                                        case 19:
                                            i7 = 524288;
                                            break;
                                        case 20:
                                            i7 = 1048576;
                                            break;
                                        case 21:
                                            i7 = 2097152;
                                            break;
                                        case 22:
                                            i7 = 4194304;
                                            break;
                                        case 23:
                                            i7 = 8388608;
                                            break;
                                        default:
                                            i7 = -1;
                                            break;
                                    }
                                    if (i7 != -1) {
                                        return new Pair(Integer.valueOf(i6), Integer.valueOf(i7));
                                    }
                                    zzfk.zzf("MediaCodecUtil", "Unknown AV1 level: " + i14);
                                }
                            } catch (NumberFormatException unused3) {
                                zzfk.zzf("MediaCodecUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str6)));
                            }
                            break;
                        }
                        break;
                    case "mp4a":
                        String str7 = zzanVar.zzk;
                        if (strArrSplit.length != 3) {
                            zzfk.zzf("MediaCodecUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str7)));
                            break;
                        } else {
                            try {
                                if ("audio/mp4a-latm".equals(zzcg.zzd(Integer.parseInt(strArrSplit[1], 16)))) {
                                    int i16 = Integer.parseInt(strArrSplit[2]);
                                    if (i16 == 17) {
                                        i9 = 17;
                                    } else if (i16 == 20) {
                                        i9 = 20;
                                    } else if (i16 == 23) {
                                        i9 = 23;
                                    } else if (i16 == 29) {
                                        i9 = 29;
                                    } else if (i16 == 39) {
                                        i9 = 39;
                                    } else if (i16 != 42) {
                                        switch (i16) {
                                            case 1:
                                                i9 = 1;
                                                break;
                                            case 2:
                                                i9 = 2;
                                                break;
                                            case 3:
                                                break;
                                            case 4:
                                                i9 = 4;
                                                break;
                                            case 5:
                                                i9 = 5;
                                                break;
                                            case 6:
                                                i9 = 6;
                                                break;
                                            default:
                                                i9 = -1;
                                                break;
                                        }
                                    } else {
                                        i9 = 42;
                                    }
                                    if (i9 != -1) {
                                        pair2 = new Pair(Integer.valueOf(i9), 0);
                                        return pair2;
                                    }
                                }
                            } catch (NumberFormatException unused4) {
                                zzfk.zzf("MediaCodecUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str7)));
                            }
                            break;
                        }
                        break;
                }
            } else {
                String str8 = zzanVar.zzk;
                if (strArrSplit.length < 3) {
                    zzfk.zzf("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: ".concat(String.valueOf(str8)));
                } else {
                    Matcher matcher2 = zzb.matcher(strArrSplit[1]);
                    if (matcher2.matches()) {
                        String strGroup2 = matcher2.group(1);
                        if (strGroup2 != null) {
                            if (strGroup2.hashCode() != 1567) {
                                switch (strGroup2) {
                                    case "00":
                                        num2 = 1;
                                        break;
                                    case "01":
                                        num2 = 2;
                                        break;
                                    case "02":
                                        num2 = 4;
                                        break;
                                    case "03":
                                        num2 = 8;
                                        break;
                                    case "04":
                                        num2 = 16;
                                        break;
                                    case "05":
                                        num2 = 32;
                                        break;
                                    case "06":
                                        num2 = 64;
                                        break;
                                    case "07":
                                        num2 = 128;
                                        break;
                                    case "08":
                                        num2 = 256;
                                        break;
                                    case "09":
                                        num2 = 512;
                                        break;
                                    default:
                                        num2 = null;
                                        break;
                                }
                            } else if (strGroup2.equals("10")) {
                                num2 = 1024;
                            } else {
                                num2 = null;
                            }
                        } else {
                            num2 = null;
                        }
                        if (num2 == null) {
                            zzfk.zzf("MediaCodecUtil", "Unknown Dolby Vision profile string: ".concat(String.valueOf(strGroup2)));
                        } else {
                            String str9 = strArrSplit[2];
                            if (str9 != null) {
                                str9.hashCode();
                                switch (str9) {
                                    case "01":
                                        num3 = 1;
                                        break;
                                    case "02":
                                        num3 = 2;
                                        break;
                                    case "03":
                                        num3 = 4;
                                        break;
                                    case "04":
                                        num3 = 8;
                                        break;
                                    case "05":
                                        num3 = 16;
                                        break;
                                    case "06":
                                        num3 = 32;
                                        break;
                                    case "07":
                                        num3 = 64;
                                        break;
                                    case "08":
                                        num3 = 128;
                                        break;
                                    case "09":
                                        num3 = 256;
                                        break;
                                    default:
                                        switch (str9) {
                                            case 1567:
                                                if (!str9.equals("10")) {
                                                    num3 = null;
                                                } else {
                                                    num3 = 512;
                                                }
                                                break;
                                            case 1568:
                                                if (!str9.equals("11")) {
                                                    num3 = null;
                                                } else {
                                                    num3 = 1024;
                                                }
                                                break;
                                            case 1569:
                                                if (!str9.equals("12")) {
                                                    num3 = null;
                                                } else {
                                                    num3 = 2048;
                                                }
                                                break;
                                            case 1570:
                                                if (!str9.equals("13")) {
                                                    num3 = null;
                                                } else {
                                                    num3 = 4096;
                                                }
                                                break;
                                            default:
                                                num3 = null;
                                                break;
                                        }
                                }
                            } else {
                                num3 = null;
                            }
                            if (num3 != null) {
                                return new Pair(num2, num3);
                            }
                            zzfk.zzf("MediaCodecUtil", "Unknown Dolby Vision level string: ".concat(String.valueOf(str9)));
                        }
                    } else {
                        zzfk.zzf("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: ".concat(String.valueOf(str8)));
                    }
                }
            }
        }
        return null;
    }

    public static zztp zzb() throws zzud {
        List listZze = zze("audio/raw", false, false);
        if (listZze.isEmpty()) {
            return null;
        }
        return (zztp) listZze.get(0);
    }

    public static String zzc(zzan zzanVar) {
        Pair pairZza;
        if ("audio/eac3-joc".equals(zzanVar.zzn)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(zzanVar.zzn) || (pairZza = zza(zzanVar)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairZza.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    public static List zzd(zztx zztxVar, zzan zzanVar, boolean z, boolean z2) throws zzud {
        String strZzc = zzc(zzanVar);
        return strZzc == null ? zzgbc.zzm() : zze(strZzc, z, z2);
    }

    public static synchronized List zze(String str, boolean z, boolean z2) throws zzud {
        zzub zzubVar = new zzub(str, z, z2);
        HashMap map = zzc;
        List list = (List) map.get(zzubVar);
        if (list != null) {
            return list;
        }
        int i = zzgd.zza;
        ArrayList arrayListZzh = zzh(zzubVar, new zzuh(z, z2));
        if (z && arrayListZzh.isEmpty() && zzgd.zza <= 23) {
            arrayListZzh = zzh(zzubVar, new zzug(null));
            if (!arrayListZzh.isEmpty()) {
                zzfk.zzf("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((zztp) arrayListZzh.get(0)).zza);
            }
        }
        if ("audio/raw".equals(str)) {
            if (zzgd.zza < 26 && zzgd.zzb.equals("R9") && arrayListZzh.size() == 1 && ((zztp) arrayListZzh.get(0)).zza.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayListZzh.add(zztp.zzc("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            zzi(arrayListZzh, new zzui() { // from class: com.google.android.gms.internal.ads.zztz
                @Override // com.google.android.gms.internal.ads.zzui
                public final int zza(Object obj) {
                    int i2 = zzuj.zza;
                    String str2 = ((zztp) obj).zza;
                    if (str2.startsWith("OMX.google") || str2.startsWith("c2.android")) {
                        return 1;
                    }
                    return (zzgd.zza >= 26 || !str2.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
                }
            });
        }
        if (zzgd.zza < 32 && arrayListZzh.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zztp) arrayListZzh.get(0)).zza)) {
            arrayListZzh.add((zztp) arrayListZzh.remove(0));
        }
        zzgbc zzgbcVarZzk = zzgbc.zzk(arrayListZzh);
        map.put(zzubVar, zzgbcVarZzk);
        return zzgbcVarZzk;
    }

    @RequiresNonNull({"#2.sampleMimeType"})
    public static List zzf(zztx zztxVar, zzan zzanVar, boolean z, boolean z2) throws zzud {
        List listZze = zze(zzanVar.zzn, z, z2);
        List listZzd = zzd(zztxVar, zzanVar, z, z2);
        zzgaz zzgazVar = new zzgaz();
        zzgazVar.zzh(listZze);
        zzgazVar.zzh(listZzd);
        return zzgazVar.zzi();
    }

    public static List zzg(List list, final zzan zzanVar) {
        ArrayList arrayList = new ArrayList(list);
        zzi(arrayList, new zzui() { // from class: com.google.android.gms.internal.ads.zzua
            @Override // com.google.android.gms.internal.ads.zzui
            public final int zza(Object obj) {
                int i = zzuj.zza;
                return ((zztp) obj).zzd(zzanVar) ? 1 : 0;
            }
        });
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018d A[Catch: Exception -> 0x021d, TryCatch #1 {Exception -> 0x021d, blocks: (B:80:0x0143, B:86:0x015a, B:92:0x016e, B:94:0x0174, B:99:0x0183, B:101:0x018d, B:111:0x01b7, B:102:0x0192, B:104:0x01a2, B:106:0x01aa, B:95:0x017a), top: B:152:0x0143 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0192 A[Catch: Exception -> 0x021d, TryCatch #1 {Exception -> 0x021d, blocks: (B:80:0x0143, B:86:0x015a, B:92:0x016e, B:94:0x0174, B:99:0x0183, B:101:0x018d, B:111:0x01b7, B:102:0x0192, B:104:0x01a2, B:106:0x01aa, B:95:0x017a), top: B:152:0x0143 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01a2 A[Catch: Exception -> 0x021d, TryCatch #1 {Exception -> 0x021d, blocks: (B:80:0x0143, B:86:0x015a, B:92:0x016e, B:94:0x0174, B:99:0x0183, B:101:0x018d, B:111:0x01b7, B:102:0x0192, B:104:0x01a2, B:106:0x01aa, B:95:0x017a), top: B:152:0x0143 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b7 A[Catch: Exception -> 0x021d, TRY_LEAVE, TryCatch #1 {Exception -> 0x021d, blocks: (B:80:0x0143, B:86:0x015a, B:92:0x016e, B:94:0x0174, B:99:0x0183, B:101:0x018d, B:111:0x01b7, B:102:0x0192, B:104:0x01a2, B:106:0x01aa, B:95:0x017a), top: B:152:0x0143 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x022c A[Catch: Exception -> 0x027a, TRY_ENTER, TryCatch #3 {Exception -> 0x027a, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0033, B:14:0x0041, B:16:0x0047, B:18:0x004d, B:20:0x0055, B:22:0x005d, B:24:0x0067, B:26:0x0071, B:28:0x007b, B:30:0x0085, B:32:0x008f, B:34:0x0099, B:36:0x00a3, B:38:0x00ad, B:40:0x00b7, B:42:0x00bd, B:44:0x00c5, B:46:0x00cd, B:48:0x00d5, B:137:0x0224, B:140:0x022c, B:142:0x0232, B:143:0x024c, B:144:0x026d, B:51:0x00de, B:52:0x00e1, B:54:0x00e9, B:57:0x00f4, B:59:0x00fc, B:62:0x0107, B:64:0x010f, B:67:0x011a, B:69:0x0122, B:72:0x012d, B:74:0x0135), top: B:156:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x024c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x026e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0140 A[EDGE_INSN: B:78:0x0140->B:79:0x0141 BREAK  A[LOOP:1: B:47:0x00d3->B:51:0x00de]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x016a  */
    /* JADX WARN: Code duplicated, block: B:90:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x016d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0174 A[Catch: Exception -> 0x021d, TryCatch #1 {Exception -> 0x021d, blocks: (B:80:0x0143, B:86:0x015a, B:92:0x016e, B:94:0x0174, B:99:0x0183, B:101:0x018d, B:111:0x01b7, B:102:0x0192, B:104:0x01a2, B:106:0x01aa, B:95:0x017a), top: B:152:0x0143 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x017a A[Catch: Exception -> 0x021d, TryCatch #1 {Exception -> 0x021d, blocks: (B:80:0x0143, B:86:0x015a, B:92:0x016e, B:94:0x0174, B:99:0x0183, B:101:0x018d, B:111:0x01b7, B:102:0x0192, B:104:0x01a2, B:106:0x01aa, B:95:0x017a), top: B:152:0x0143 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0180  */
    /* JADX WARN: Code duplicated, block: B:98:0x0182  */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    private static ArrayList zzh(zzub zzubVar, zzue zzueVar) throws zzud {
        String str;
        String str2;
        int i;
        int i2;
        String str3;
        boolean zZzd;
        boolean zZzc;
        boolean zIsHardwareAccelerated;
        boolean zZzj;
        String strZza;
        boolean zIsVendor;
        String str4;
        zzub zzubVar2 = zzubVar;
        try {
            ArrayList arrayList = new ArrayList();
            String str5 = zzubVar2.zza;
            boolean zZze = zzueVar.zze();
            int i3 = 0;
            for (int iZza = zzueVar.zza(); i3 < iZza; iZza = i2) {
                MediaCodecInfo mediaCodecInfoZzb = zzueVar.zzb(i3);
                if (zzgd.zza < 29 || !mediaCodecInfoZzb.isAlias()) {
                    String name = mediaCodecInfoZzb.getName();
                    if (mediaCodecInfoZzb.isEncoder() || ((!zZze && name.endsWith(".secure")) || ((zzgd.zza < 24 && (("OMX.SEC.aac.dec".equals(name) || "OMX.Exynos.AAC.Decoder".equals(name)) && "samsung".equals(zzgd.zzc) && (zzgd.zzb.startsWith("zeroflte") || zzgd.zzb.startsWith("zerolte") || zzgd.zzb.startsWith("zenlte") || "SC-05G".equals(zzgd.zzb) || "marinelteatt".equals(zzgd.zzb) || "404SC".equals(zzgd.zzb) || "SC-04G".equals(zzgd.zzb) || "SCV31".equals(zzgd.zzb)))) || (zzgd.zza <= 23 && "audio/eac3-joc".equals(str5) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(name))))) {
                        i = i3;
                        i2 = iZza;
                        str3 = str5;
                    } else {
                        String[] supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                        int length = supportedTypes.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                if (!str5.equals("video/dolby-vision")) {
                                    if (!str5.equals("audio/alac") || !"OMX.lge.alac.decoder".equals(name)) {
                                        if (!str5.equals("audio/flac") || !"OMX.lge.flac.decoder".equals(name)) {
                                            if (!str5.equals("audio/ac3") || !"OMX.lge.ac3.decoder".equals(name)) {
                                                str = null;
                                                break;
                                            }
                                            str = "audio/lg-ac3";
                                            break;
                                        }
                                        str = "audio/x-lg-flac";
                                        break;
                                    }
                                    str = "audio/x-lg-alac";
                                    break;
                                }
                                if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                    if (!"OMX.RTK.video.decoder".equals(name) && !"OMX.realtek.video.decoder.tunneled".equals(name)) {
                                        str = null;
                                        break;
                                    }
                                    str = "video/dv_hevc";
                                    break;
                                }
                                str = "video/hevcdv";
                                break;
                            }
                            str = supportedTypes[i4];
                            if (str.equalsIgnoreCase(str5)) {
                                break;
                            }
                            i4++;
                        }
                        if (str != null) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str);
                                boolean zZzd2 = zzueVar.zzd("tunneled-playback", str, capabilitiesForType);
                                boolean zZzc2 = zzueVar.zzc("tunneled-playback", str, capabilitiesForType);
                                if (zzubVar2.zzc) {
                                    if (zZzd2) {
                                        zZzd = zzueVar.zzd("secure-playback", str, capabilitiesForType);
                                        zZzc = zzueVar.zzc("secure-playback", str, capabilitiesForType);
                                        if (zzubVar2.zzb) {
                                            if (zZzd) {
                                                zZzd = true;
                                                if (zzgd.zza >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                    zIsHardwareAccelerated = false;
                                                } else {
                                                    zIsHardwareAccelerated = true;
                                                }
                                                zZzj = zzj(mediaCodecInfoZzb, str5);
                                                if (zzgd.zza >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzfxm.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (!zZze) {
                                                    if (!zZze) {
                                                        str4 = name;
                                                        i = i3;
                                                        i2 = iZza;
                                                        str3 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzubVar2.zzb) {
                                                        str4 = name;
                                                        i = i3;
                                                        i2 = iZza;
                                                        str3 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else {
                                                        str4 = name;
                                                        i = i3;
                                                        i2 = iZza;
                                                        str3 = str5;
                                                        arrayList.add(zztp.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    }
                                                } else if (!zZze) {
                                                    str4 = name;
                                                    i = i3;
                                                    i2 = iZza;
                                                    str3 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzubVar2.zzb) {
                                                    str4 = name;
                                                    i = i3;
                                                    i2 = iZza;
                                                    str3 = str5;
                                                    arrayList.add(zztp.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str4 = name;
                                                    i = i3;
                                                    i2 = iZza;
                                                    str3 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (!zZzc) {
                                            if (zzgd.zza >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (zzgd.zza >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfxm.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str4 = name;
                                                    i = i3;
                                                    i2 = iZza;
                                                    str3 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzubVar2.zzb) {
                                                    str4 = name;
                                                    i = i3;
                                                    i2 = iZza;
                                                    str3 = str5;
                                                    arrayList.add(zztp.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str4 = name;
                                                    i = i3;
                                                    i2 = iZza;
                                                    str3 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str4 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str3 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzubVar2.zzb) {
                                                str4 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str3 = str5;
                                                arrayList.add(zztp.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str4 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str3 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } else if (!zZzc2) {
                                    zZzd = zzueVar.zzd("secure-playback", str, capabilitiesForType);
                                    zZzc = zzueVar.zzc("secure-playback", str, capabilitiesForType);
                                    if (zzubVar2.zzb) {
                                        if (!zZzc) {
                                            if (zzgd.zza >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (zzgd.zza >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfxm.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = true;
                                                }
                                            }
                                            if (!zZze && zzubVar2.zzb == zZzd) {
                                                str4 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str3 = str5;
                                                arrayList.add(zztp.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else if (!zZze) {
                                                try {
                                                    if (zzubVar2.zzb) {
                                                        str4 = name;
                                                        i = i3;
                                                        i2 = iZza;
                                                        str3 = str5;
                                                        try {
                                                            arrayList.add(zztp.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                        } catch (Exception e) {
                                                            e = e;
                                                            str2 = str4;
                                                            if (zzgd.zza <= 23 || arrayList.isEmpty()) {
                                                                zzfk.zzc("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                                throw e;
                                                            }
                                                            zzfk.zzc("MediaCodecUtil", "Skipping codec " + str2 + " (failed to query capabilities)");
                                                        }
                                                    } else {
                                                        str4 = name;
                                                        i = i3;
                                                        i2 = iZza;
                                                        str3 = str5;
                                                        if (!zZze && zZzd) {
                                                            StringBuilder sb = new StringBuilder();
                                                            try {
                                                                sb.append(str4);
                                                                sb.append(".secure");
                                                                str2 = str4;
                                                                try {
                                                                    arrayList.add(zztp.zzc(sb.toString(), str3, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, true));
                                                                    break;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    if (zzgd.zza <= 23) {
                                                                    }
                                                                    zzfk.zzc("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                                    throw e;
                                                                }
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                                str2 = str4;
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    i = i3;
                                                    i2 = iZza;
                                                    str3 = str5;
                                                    str2 = name;
                                                    if (zzgd.zza <= 23) {
                                                    }
                                                    zzfk.zzc("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                    throw e;
                                                }
                                            } else {
                                                str4 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str3 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else if (zZzd) {
                                        zZzd = true;
                                        if (zzgd.zza >= 29) {
                                            zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                        } else if (zzj(mediaCodecInfoZzb, str5)) {
                                            zIsHardwareAccelerated = true;
                                        } else {
                                            zIsHardwareAccelerated = false;
                                        }
                                        zZzj = zzj(mediaCodecInfoZzb, str5);
                                        if (zzgd.zza >= 29) {
                                            zIsVendor = mediaCodecInfoZzb.isVendor();
                                        } else {
                                            strZza = zzfxm.zza(mediaCodecInfoZzb.getName());
                                            if (strZza.startsWith("omx.google.")) {
                                                zIsVendor = false;
                                            } else {
                                                zIsVendor = false;
                                            }
                                        }
                                        if (!zZze) {
                                            if (!zZze) {
                                                str4 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str3 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzubVar2.zzb) {
                                                str4 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str3 = str5;
                                                arrayList.add(zztp.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str4 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str3 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        } else if (!zZze) {
                                            str4 = name;
                                            i = i3;
                                            i2 = iZza;
                                            str3 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        } else if (zzubVar2.zzb) {
                                            str4 = name;
                                            i = i3;
                                            i2 = iZza;
                                            str3 = str5;
                                            arrayList.add(zztp.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                        } else {
                                            str4 = name;
                                            i = i3;
                                            i2 = iZza;
                                            str3 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                i = i3;
                                i2 = iZza;
                                str3 = str5;
                            } catch (Exception e5) {
                                e = e5;
                                str2 = name;
                                i = i3;
                                i2 = iZza;
                                str3 = str5;
                            }
                        } else {
                            i = i3;
                            i2 = iZza;
                            str3 = str5;
                        }
                    }
                } else {
                    i = i3;
                    i2 = iZza;
                    str3 = str5;
                }
                i3 = i + 1;
                zzubVar2 = zzubVar;
                str5 = str3;
            }
            return arrayList;
        } catch (Exception e6) {
            throw new zzud(e6, null);
        }
    }

    private static void zzi(List list, final zzui zzuiVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzty
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i = zzuj.zza;
                zzui zzuiVar2 = zzuiVar;
                return zzuiVar2.zza(obj2) - zzuiVar2.zza(obj);
            }
        });
    }

    private static boolean zzj(MediaCodecInfo mediaCodecInfo, String str) {
        if (zzgd.zza >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (zzcg.zzg(str)) {
            return true;
        }
        String strZza = zzfxm.zza(mediaCodecInfo.getName());
        if (strZza.startsWith("arc.")) {
            return false;
        }
        if (strZza.startsWith("omx.google.") || strZza.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strZza.startsWith("omx.sec.") && strZza.contains(".sw.")) || strZza.equals("omx.qcom.video.decoder.hevcswvdec") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
            return true;
        }
        return (strZza.startsWith("omx.") || strZza.startsWith("c2.")) ? false : true;
    }
}
