package com.google.android.gms.internal.ads;

import android.text.Layout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.share.internal.MessengerShareContentUtility;
import com.facebook.share.internal.ShareConstants;
import com.google.common.base.Ascii;
import com.mozartit.ninepersonalty.AllConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzamv implements zzalv {
    private final XmlPullParserFactory zzi;
    private static final Pattern zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern zzb = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final Pattern zzf = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    private static final Pattern zzg = Pattern.compile("^(\\d+) (\\d+)$");
    private static final zzamt zzh = new zzamt(30.0f, 1, 1);

    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    private static long zzc(String str, zzamt zzamtVar) throws zzalr {
        double d;
        double d2;
        Matcher matcher = zzc.matcher(str);
        byte b = 2;
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            long j = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            long j2 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d3 = j + j2;
            double d4 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d5 = AllConstants.default_current_player_level_progress;
            double d6 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d7 = d3 + d4;
            String strGroup5 = matcher.group(5);
            double d8 = strGroup5 != null ? Long.parseLong(strGroup5) / zzamtVar.zza : 0.0d;
            double d9 = d7 + d6;
            String strGroup6 = matcher.group(6);
            if (strGroup6 != null) {
                d5 = (Long.parseLong(strGroup6) / ((double) zzamtVar.zzb)) / ((double) zzamtVar.zza);
            }
            return (long) ((d9 + d8 + d5) * 1000000.0d);
        }
        Matcher matcher2 = zzd.matcher(str);
        if (!matcher2.matches()) {
            throw new zzalr("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d10 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        int iHashCode = strGroup8.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode != 115) {
                            if (iHashCode == 116 && strGroup8.equals("t")) {
                                b = 5;
                            } else {
                                b = -1;
                            }
                        } else if (!strGroup8.equals("s")) {
                            b = -1;
                        }
                    } else if (strGroup8.equals("ms")) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                } else if (strGroup8.equals("m")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (strGroup8.equals("h")) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (strGroup8.equals("f")) {
            b = 4;
        } else {
            b = -1;
        }
        if (b != 0) {
            if (b != 1) {
                if (b == 3) {
                    d2 = 1000.0d;
                } else if (b == 4) {
                    d2 = zzamtVar.zza;
                } else if (b == 5) {
                    d2 = zzamtVar.zzc;
                }
                d10 /= d2;
            } else {
                d = 60.0d;
            }
            return (long) (d10 * 1000000.0d);
        }
        d = 3600.0d;
        d10 *= d;
        return (long) (d10 * 1000000.0d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    private static Layout.Alignment zzd(String str) {
        byte b;
        switch (zzfxm.zza(str)) {
            case "center":
                b = 4;
                break;
            case "end":
                b = 3;
                break;
            case "left":
                b = 0;
                break;
            case "right":
                b = 2;
                break;
            case "start":
                b = 1;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (b == 2 || b == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (b != 4) {
            return null;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private static zzamy zze(zzamy zzamyVar) {
        return zzamyVar == null ? new zzamy() : zzamyVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:52:0x00c1  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static zzamy zzf(XmlPullParser xmlPullParser, zzamy zzamyVar) {
        byte b;
        Matcher matcher;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            byte b2 = -1;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        b = 6;
                    } else {
                        b = -1;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        b = 7;
                    } else {
                        b = -1;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        b = Ascii.FF;
                    } else {
                        b = -1;
                    }
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        b = 5;
                    } else {
                        b = -1;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        b = 10;
                    } else {
                        b = -1;
                    }
                    break;
                case 94842723:
                    if (attributeName.equals(TypedValues.Custom.S_COLOR)) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        b = Ascii.SO;
                    } else {
                        b = -1;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        b = 9;
                    } else {
                        b = -1;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        b = 4;
                    } else {
                        b = -1;
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        b = Ascii.CR;
                    } else {
                        b = -1;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        b = Ascii.VT;
                    } else {
                        b = -1;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        b = 8;
                    } else {
                        b = -1;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    if (AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE.equals(xmlPullParser.getName())) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzs(attributeValue);
                    }
                    break;
                case 1:
                    zzamyVar = zze(zzamyVar);
                    try {
                        zzamyVar.zzm(zzet.zzb(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        zzfk.zzf("TtmlParser", "Failed parsing background value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 2:
                    zzamyVar = zze(zzamyVar);
                    try {
                        zzamyVar.zzo(zzet.zzb(attributeValue));
                    } catch (IllegalArgumentException unused2) {
                        zzfk.zzf("TtmlParser", "Failed parsing color value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 3:
                    zzamyVar = zze(zzamyVar);
                    zzamyVar.zzp(attributeValue);
                    break;
                case 4:
                    try {
                        zzamyVar = zze(zzamyVar);
                        int i2 = zzgd.zza;
                        String[] strArrSplit = attributeValue.split("\\s+", -1);
                        int length = strArrSplit.length;
                        if (length == 1) {
                            matcher = zze.matcher(attributeValue);
                        } else {
                            if (length != 2) {
                                throw new zzalr("Invalid number of entries for fontSize: " + length + ".");
                            }
                            matcher = zze.matcher(strArrSplit[1]);
                            zzfk.zzf("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                        }
                        if (!matcher.matches()) {
                            throw new zzalr("Invalid expression for fontSize: '" + attributeValue + "'.");
                        }
                        String strGroup = matcher.group(3);
                        strGroup.getClass();
                        int iHashCode = strGroup.hashCode();
                        if (iHashCode != 37) {
                            if (iHashCode != 3240) {
                                if (iHashCode == 3592 && strGroup.equals("px")) {
                                    b2 = 0;
                                }
                            } else if (strGroup.equals("em")) {
                                b2 = 1;
                            }
                        } else if (strGroup.equals("%")) {
                            b2 = 2;
                        }
                        if (b2 == 0) {
                            zzamyVar.zzr(1);
                        } else if (b2 == 1) {
                            zzamyVar.zzr(2);
                        } else {
                            if (b2 != 2) {
                                throw new zzalr("Invalid unit for fontSize: '" + strGroup + "'.");
                            }
                            zzamyVar.zzr(3);
                        }
                        String strGroup2 = matcher.group(1);
                        strGroup2.getClass();
                        zzamyVar.zzq(Float.parseFloat(strGroup2));
                    } catch (zzalr unused3) {
                        zzfk.zzf("TtmlParser", "Failed parsing fontSize value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 5:
                    zzamyVar = zze(zzamyVar);
                    zzamyVar.zzn("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    zzamyVar = zze(zzamyVar);
                    zzamyVar.zzt("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    zzamyVar = zze(zzamyVar);
                    zzamyVar.zzz(zzd(attributeValue));
                    break;
                case 8:
                    zzamyVar = zze(zzamyVar);
                    zzamyVar.zzv(zzd(attributeValue));
                    break;
                case 9:
                    String strZza = zzfxm.zza(attributeValue);
                    int iHashCode2 = strZza.hashCode();
                    if (iHashCode2 != 96673) {
                        if (iHashCode2 == 3387192 && strZza.equals("none")) {
                            b2 = 0;
                        }
                    } else if (strZza.equals("all")) {
                        b2 = 1;
                    }
                    if (b2 == 0) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzA(false);
                    } else if (b2 == 1) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzA(true);
                    }
                    break;
                case 10:
                    String strZza2 = zzfxm.zza(attributeValue);
                    switch (strZza2.hashCode()) {
                        case -618561360:
                            if (strZza2.equals("baseContainer")) {
                                b2 = 2;
                            }
                            break;
                        case -410956671:
                            if (strZza2.equals("container")) {
                                b2 = 0;
                            }
                            break;
                        case -250518009:
                            if (strZza2.equals("delimiter")) {
                                b2 = 5;
                            }
                            break;
                        case -136074796:
                            if (strZza2.equals("textContainer")) {
                                b2 = 4;
                            }
                            break;
                        case 3016401:
                            if (strZza2.equals("base")) {
                                b2 = 1;
                            }
                            break;
                        case 3556653:
                            if (strZza2.equals("text")) {
                                b2 = 3;
                            }
                            break;
                    }
                    if (b2 == 0) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzx(1);
                    } else if (b2 == 1 || b2 == 2) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzx(2);
                    } else if (b2 == 3 || b2 == 4) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzx(3);
                    } else if (b2 == 5) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzx(4);
                    }
                    break;
                case 11:
                    String strZza3 = zzfxm.zza(attributeValue);
                    int iHashCode3 = strZza3.hashCode();
                    if (iHashCode3 != -1392885889) {
                        if (iHashCode3 == 92734940 && strZza3.equals("after")) {
                            b2 = 1;
                        }
                    } else if (strZza3.equals("before")) {
                        b2 = 0;
                    }
                    if (b2 == 0) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzw(1);
                    } else if (b2 == 1) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzw(2);
                    }
                    break;
                case 12:
                    String strZza4 = zzfxm.zza(attributeValue);
                    switch (strZza4.hashCode()) {
                        case -1461280213:
                            if (strZza4.equals("nounderline")) {
                                b2 = 3;
                            }
                            break;
                        case -1026963764:
                            if (strZza4.equals("underline")) {
                                b2 = 2;
                            }
                            break;
                        case 913457136:
                            if (strZza4.equals("nolinethrough")) {
                                b2 = 1;
                            }
                            break;
                        case 1679736913:
                            if (strZza4.equals("linethrough")) {
                                b2 = 0;
                            }
                            break;
                    }
                    if (b2 == 0) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzu(true);
                    } else if (b2 == 1) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzu(false);
                    } else if (b2 == 2) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzC(true);
                    } else if (b2 == 3) {
                        zzamyVar = zze(zzamyVar);
                        zzamyVar.zzC(false);
                    }
                    break;
                case 13:
                    zzamyVar = zze(zzamyVar);
                    zzamyVar.zzB(zzamr.zza(attributeValue));
                    break;
                case 14:
                    zzamyVar = zze(zzamyVar);
                    Matcher matcher2 = zza.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher2.matches()) {
                        try {
                            String strGroup3 = matcher2.group(1);
                            strGroup3.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup3)));
                        } catch (NumberFormatException e) {
                            zzfk.zzg("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e);
                        }
                    } else {
                        zzfk.zzf("TtmlParser", "Invalid value for shear: ".concat(String.valueOf(attributeValue)));
                    }
                    zzamyVar.zzy(fMin);
                    break;
            }
        }
        return zzamyVar;
    }

    private static String[] zzg(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        int i = zzgd.zza;
        return strTrim.split("\\s+", -1);
    }

    @Override // com.google.android.gms.internal.ads.zzalv
    public final void zza(byte[] bArr, int i, int i2, zzalu zzaluVar, zzev zzevVar) {
        zzalp.zza(zzb(bArr, i, i2), zzaluVar, zzevVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x0269 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x026f A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, LOOP:1: B:113:0x026f->B:254:0x04e9, LOOP_START, PHI: r2 r5 r11
      0x026f: PHI (r2v35 java.lang.String) = (r2v16 java.lang.String), (r2v73 java.lang.String) binds: [B:112:0x026d, B:254:0x04e9] A[DONT_GENERATE, DONT_INLINE]
      0x026f: PHI (r5v7 java.util.HashMap) = (r5v1 java.util.HashMap), (r5v24 java.util.HashMap) binds: [B:112:0x026d, B:254:0x04e9] A[DONT_GENERATE, DONT_INLINE]
      0x026f: PHI (r11v10 com.google.android.gms.internal.ads.zzamt) = (r11v5 com.google.android.gms.internal.ads.zzamt), (r11v27 com.google.android.gms.internal.ads.zzamt) binds: [B:112:0x026d, B:254:0x04e9] A[DONT_GENERATE, DONT_INLINE], TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0278 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0287 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0291 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, LOOP:2: B:118:0x028f->B:119:0x0291, LOOP_END, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ab A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02af A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02b9 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_ENTER, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x02bf A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, LOOP:3: B:129:0x02bf->B:432:?, LOOP_START, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02ca A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02e3 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:141:0x02f0 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02f8 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x030e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0339 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0341 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x0343 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x034d  */
    /* JADX WARN: Code duplicated, block: B:168:0x037a A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0388  */
    /* JADX WARN: Code duplicated, block: B:178:0x03b4 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x03ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x03bc A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:192:0x03f5 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0402  */
    /* JADX WARN: Code duplicated, block: B:198:0x0408  */
    /* JADX WARN: Code duplicated, block: B:201:0x0412  */
    /* JADX WARN: Code duplicated, block: B:203:0x041a  */
    /* JADX WARN: Code duplicated, block: B:204:0x041c  */
    /* JADX WARN: Code duplicated, block: B:206:0x041f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0423  */
    /* JADX WARN: Code duplicated, block: B:210:0x042a  */
    /* JADX WARN: Code duplicated, block: B:211:0x0434  */
    /* JADX WARN: Code duplicated, block: B:215:0x0443 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x044f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0454  */
    /* JADX WARN: Code duplicated, block: B:223:0x045a  */
    /* JADX WARN: Code duplicated, block: B:226:0x0464  */
    /* JADX WARN: Code duplicated, block: B:228:0x046c  */
    /* JADX WARN: Code duplicated, block: B:229:0x046e  */
    /* JADX WARN: Code duplicated, block: B:231:0x0476  */
    /* JADX WARN: Code duplicated, block: B:232:0x0478  */
    /* JADX WARN: Code duplicated, block: B:234:0x047b  */
    /* JADX WARN: Code duplicated, block: B:240:0x0485  */
    /* JADX WARN: Code duplicated, block: B:241:0x0488  */
    /* JADX WARN: Code duplicated, block: B:244:0x04a3 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x04ae A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x04c0 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x04cb A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x04d8 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x04e9 A[LOOP:1: B:113:0x026f->B:254:0x04e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:263:0x0523  */
    /* JADX WARN: Code duplicated, block: B:265:0x052b  */
    /* JADX WARN: Code duplicated, block: B:266:0x052d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0533  */
    /* JADX WARN: Code duplicated, block: B:269:0x0535  */
    /* JADX WARN: Code duplicated, block: B:271:0x053d  */
    /* JADX WARN: Code duplicated, block: B:272:0x053f  */
    /* JADX WARN: Code duplicated, block: B:274:0x0547  */
    /* JADX WARN: Code duplicated, block: B:275:0x0549  */
    /* JADX WARN: Code duplicated, block: B:277:0x0551  */
    /* JADX WARN: Code duplicated, block: B:278:0x0553  */
    /* JADX WARN: Code duplicated, block: B:280:0x0559  */
    /* JADX WARN: Code duplicated, block: B:281:0x055b  */
    /* JADX WARN: Code duplicated, block: B:283:0x055e  */
    /* JADX WARN: Code duplicated, block: B:285:0x0561  */
    /* JADX WARN: Code duplicated, block: B:287:0x0564  */
    /* JADX WARN: Code duplicated, block: B:289:0x0567  */
    /* JADX WARN: Code duplicated, block: B:291:0x056a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x056c  */
    /* JADX WARN: Code duplicated, block: B:295:0x0576  */
    /* JADX WARN: Code duplicated, block: B:299:0x057f A[Catch: zzalr -> 0x0596, IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #1 {zzalr -> 0x0596, blocks: (B:296:0x0577, B:299:0x057f, B:302:0x0589), top: B:398:0x0577 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0586  */
    /* JADX WARN: Code duplicated, block: B:302:0x0589 A[Catch: zzalr -> 0x0596, IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #1 {zzalr -> 0x0596, blocks: (B:296:0x0577, B:299:0x057f, B:302:0x0589), top: B:398:0x0577 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x0591  */
    /* JADX WARN: Code duplicated, block: B:308:0x059b  */
    /* JADX WARN: Code duplicated, block: B:310:0x05a3 A[Catch: zzalr -> 0x05e3, IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #6 {zzalr -> 0x05e3, blocks: (B:312:0x05b2, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:339:0x05f5), top: B:408:0x05b2 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x05ab A[Catch: zzalr -> 0x05e3, IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #6 {zzalr -> 0x05e3, blocks: (B:312:0x05b2, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:339:0x05f5), top: B:408:0x05b2 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x05c7 A[Catch: zzalr -> 0x05e3, IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #6 {zzalr -> 0x05e3, blocks: (B:312:0x05b2, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:339:0x05f5), top: B:408:0x05b2 }] */
    /* JADX WARN: Code duplicated, block: B:321:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:323:0x05d1 A[Catch: zzalr -> 0x05e3, IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #6 {zzalr -> 0x05e3, blocks: (B:312:0x05b2, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:339:0x05f5), top: B:408:0x05b2 }] */
    /* JADX WARN: Code duplicated, block: B:324:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:327:0x05da A[Catch: zzalr -> 0x05e3, IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #6 {zzalr -> 0x05e3, blocks: (B:312:0x05b2, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:339:0x05f5), top: B:408:0x05b2 }] */
    /* JADX WARN: Code duplicated, block: B:328:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:329:0x05e1 A[PHI: r29 r36
      0x05e1: PHI (r29v3 long) = (r29v1 long), (r29v5 long) binds: [B:320:0x05cb, B:327:0x05da] A[DONT_GENERATE, DONT_INLINE]
      0x05e1: PHI (r36v4 long) = (r36v1 long), (r36v6 long) binds: [B:320:0x05cb, B:327:0x05da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:332:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:335:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:337:0x05ee A[Catch: zzalr -> 0x05e3, IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #6 {zzalr -> 0x05e3, blocks: (B:312:0x05b2, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:339:0x05f5), top: B:408:0x05b2 }] */
    /* JADX WARN: Code duplicated, block: B:338:0x05f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:339:0x05f5 A[Catch: zzalr -> 0x05e3, IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #6 {zzalr -> 0x05e3, blocks: (B:312:0x05b2, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:339:0x05f5), top: B:408:0x05b2 }] */
    /* JADX WARN: Code duplicated, block: B:342:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:343:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:344:0x0601  */
    /* JADX WARN: Code duplicated, block: B:349:0x0616 A[Catch: zzalr -> 0x0626, IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #9 {zzalr -> 0x0626, blocks: (B:347:0x0611, B:349:0x0616), top: B:414:0x0611 }] */
    /* JADX WARN: Code duplicated, block: B:396:0x0512 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x056e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x04e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0180  */
    /* JADX WARN: Code duplicated, block: B:64:0x0182 A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x018e A[Catch: IOException -> 0x06bc, XmlPullParserException -> 0x06c6, TRY_LEAVE, TryCatch #17 {IOException -> 0x06bc, XmlPullParserException -> 0x06c6, blocks: (B:3:0x0006, B:6:0x0060, B:8:0x006b, B:11:0x0075, B:14:0x007f, B:16:0x0087, B:18:0x008e, B:21:0x0098, B:25:0x00aa, B:27:0x00c9, B:29:0x00d7, B:31:0x00de, B:33:0x00ea, B:35:0x00f5, B:61:0x0178, B:78:0x01cf, B:81:0x01dd, B:83:0x01e3, B:85:0x01eb, B:87:0x01f3, B:89:0x01fb, B:91:0x0203, B:93:0x020b, B:95:0x0211, B:97:0x0219, B:99:0x0221, B:101:0x0227, B:103:0x022d, B:105:0x0235, B:107:0x023d, B:110:0x0246, B:384:0x06a4, B:111:0x0269, B:113:0x026f, B:115:0x0278, B:117:0x0287, B:119:0x0291, B:121:0x02a5, B:123:0x02ab, B:251:0x04dd, B:124:0x02af, B:127:0x02b9, B:129:0x02bf, B:131:0x02ca, B:133:0x02d0, B:134:0x02d7, B:137:0x02e3, B:250:0x04d8, B:141:0x02f0, B:143:0x02f8, B:147:0x0311, B:149:0x0318, B:151:0x0326, B:166:0x0372, B:168:0x037a, B:171:0x0389, B:173:0x0390, B:175:0x039e, B:190:0x03ed, B:192:0x03f5, B:213:0x043b, B:215:0x0443, B:242:0x048c, B:177:0x03a9, B:178:0x03b4, B:181:0x03bc, B:184:0x03c8, B:186:0x03cf, B:188:0x03db, B:243:0x0498, B:244:0x04a3, B:245:0x04ae, B:153:0x032f, B:154:0x0339, B:157:0x0343, B:160:0x034e, B:162:0x0355, B:164:0x0361, B:246:0x04b5, B:247:0x04c0, B:248:0x04cb, B:256:0x04f5, B:259:0x0512, B:312:0x05b2, B:293:0x056e, B:296:0x0577, B:358:0x0633, B:299:0x057f, B:302:0x0589, B:309:0x059e, B:310:0x05a3, B:311:0x05ab, B:319:0x05c7, B:323:0x05d1, B:327:0x05da, B:337:0x05ee, B:345:0x0603, B:347:0x0611, B:349:0x0616, B:339:0x05f5, B:64:0x0182, B:66:0x018e, B:69:0x0199, B:71:0x01a0, B:73:0x01ac, B:75:0x01b6, B:39:0x010d, B:41:0x0119, B:44:0x0124, B:46:0x012b, B:48:0x0137, B:54:0x014d, B:56:0x0154, B:60:0x016e, B:364:0x0653, B:367:0x0662, B:369:0x066c, B:371:0x0679, B:373:0x0681, B:377:0x0695, B:381:0x069d), top: B:426:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0198  */
    public final zzalq zzb(byte[] bArr, int i, int i2) {
        String str;
        HashMap map;
        ArrayDeque arrayDeque;
        zzamz zzamzVar;
        int i3;
        String str2;
        HashMap map2;
        zzamt zzamtVar;
        zzamt zzamtVar2;
        zzalr zzalrVar;
        int attributeCount;
        String[] strArr;
        String strSubstring;
        String str3;
        long jZzc;
        long jZzc2;
        long jZzc3;
        int i4;
        zzams zzamsVar;
        long j;
        zzams zzamsVarZzb;
        long j2;
        long j3;
        String attributeName;
        String attributeValue;
        byte b;
        String[] strArrZzg;
        String strZza;
        String strZza2;
        String str4;
        Pattern pattern;
        Matcher matcher;
        Pattern pattern2;
        Matcher matcher2;
        float f;
        float f2;
        String strZza3;
        Matcher matcher3;
        Matcher matcher4;
        float f3;
        float f4;
        String strZza4;
        float f5;
        int i5;
        String strZza5;
        int i6;
        zzamw zzamwVar;
        String strZza6;
        int iHashCode;
        byte b2;
        String strZza7;
        int iHashCode2;
        byte b3;
        String strZza8;
        String strZza9;
        zzamy zzamyVarZzf;
        String strZzE;
        String[] strArrZzg2;
        int length;
        int i7;
        float f6;
        zzamt zzamtVar3;
        boolean z;
        String strZza10;
        Matcher matcher5;
        String str5 = "";
        String str6 = "http://www.w3.org/ns/ttml#parameter";
        try {
            XmlPullParser xmlPullParserNewPullParser = this.zzi.newPullParser();
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            map4.put("", new zzamw("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque2 = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            zzamt zzamtVar4 = zzh;
            zzamz zzamzVar2 = null;
            zzamu zzamuVar = null;
            int i8 = 0;
            int i9 = 15;
            while (eventType != 1) {
                zzams zzamsVar2 = (zzams) arrayDeque2.peek();
                if (i8 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    str = str5;
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(str6, "frameRate");
                            int i10 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 30;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(str6, "frameRateMultiplier");
                            if (attributeValue3 != null) {
                                int i11 = zzgd.zza;
                                String[] strArrSplit = attributeValue3.split(" ", -1);
                                zzeq.zze(strArrSplit.length == 2, "frameRateMultiplier doesn't have 2 parts");
                                f6 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
                            } else {
                                f6 = 1.0f;
                            }
                            zzamt zzamtVar5 = zzh;
                            int i12 = zzamtVar5.zzb;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(str6, "subFrameRate");
                            int i13 = attributeValue4 != null ? Integer.parseInt(attributeValue4) : i12;
                            int i14 = zzamtVar5.zzc;
                            String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(str6, "tickRate");
                            zzamt zzamtVar6 = new zzamt(i10 * f6, i13, attributeValue5 != null ? Integer.parseInt(attributeValue5) : i14);
                            String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(str6, "cellResolution");
                            if (attributeValue6 == null) {
                                str6 = str6;
                                zzamtVar3 = zzamtVar6;
                                i9 = 15;
                            } else {
                                Matcher matcher6 = zzg.matcher(attributeValue6);
                                if (matcher6.matches()) {
                                    try {
                                        String strGroup = matcher6.group(1);
                                        strGroup.getClass();
                                        int i15 = Integer.parseInt(strGroup);
                                        String strGroup2 = matcher6.group(2);
                                        strGroup2.getClass();
                                        int i16 = Integer.parseInt(strGroup2);
                                        if (i15 == 0) {
                                            i9 = i16;
                                            z = false;
                                        } else if (i16 != 0) {
                                            i9 = i16;
                                            z = true;
                                        } else {
                                            z = false;
                                            i9 = 0;
                                        }
                                        try {
                                            StringBuilder sb = new StringBuilder();
                                            zzamtVar3 = zzamtVar6;
                                            try {
                                                sb.append("Invalid cell resolution ");
                                                sb.append(i15);
                                                sb.append(" ");
                                                sb.append(i9);
                                                zzeq.zze(z, sb.toString());
                                            } catch (NumberFormatException unused) {
                                                zzfk.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue6));
                                                i9 = 15;
                                            }
                                        } catch (NumberFormatException unused2) {
                                            zzamtVar3 = zzamtVar6;
                                            zzfk.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue6));
                                            i9 = 15;
                                            strZza10 = zzge.zza(xmlPullParserNewPullParser, "extent");
                                            if (strZza10 == null) {
                                                zzamuVar = null;
                                            } else {
                                                matcher5 = zzf.matcher(strZza10);
                                                if (matcher5.matches()) {
                                                    try {
                                                        String strGroup3 = matcher5.group(1);
                                                        strGroup3.getClass();
                                                        int i17 = Integer.parseInt(strGroup3);
                                                        String strGroup4 = matcher5.group(2);
                                                        strGroup4.getClass();
                                                        zzamuVar = new zzamu(i17, Integer.parseInt(strGroup4));
                                                    } catch (NumberFormatException unused3) {
                                                        zzfk.zzf("TtmlParser", "Ignoring malformed tts extent: ".concat(strZza10));
                                                        zzamuVar = null;
                                                    }
                                                } else {
                                                    zzfk.zzf("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strZza10));
                                                }
                                                zzamuVar = null;
                                            }
                                            zzamtVar4 = zzamtVar3;
                                            str2 = "metadata";
                                            if (name.equals("tt")) {
                                                if ("head".equals(name)) {
                                                    while (true) {
                                                        xmlPullParserNewPullParser.next();
                                                        if (zzge.zzc(xmlPullParserNewPullParser, AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE)) {
                                                            strZza9 = zzge.zza(xmlPullParserNewPullParser, AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE);
                                                            zzamyVarZzf = zzf(xmlPullParserNewPullParser, new zzamy());
                                                            if (strZza9 != null) {
                                                                strArrZzg2 = zzg(strZza9);
                                                                i7 = 0;
                                                                for (length = strArrZzg2.length; i7 < length; length = length) {
                                                                    zzamyVarZzf.zzl((zzamy) map3.get(strArrZzg2[i7]));
                                                                    i7++;
                                                                }
                                                            }
                                                            strZzE = zzamyVarZzf.zzE();
                                                            if (strZzE != null) {
                                                                map3.put(strZzE, zzamyVarZzf);
                                                            }
                                                        } else {
                                                            zzamtVar4 = zzamtVar4;
                                                            if (zzge.zzc(xmlPullParserNewPullParser, "region")) {
                                                                strZza = zzge.zza(xmlPullParserNewPullParser, "id");
                                                                if (strZza == null) {
                                                                    str4 = str2;
                                                                    map2 = map3;
                                                                } else {
                                                                    strZza2 = zzge.zza(xmlPullParserNewPullParser, "origin");
                                                                    if (strZza2 != null) {
                                                                        pattern = zzb;
                                                                        matcher = pattern.matcher(strZza2);
                                                                        pattern2 = zzf;
                                                                        str4 = str2;
                                                                        matcher2 = pattern2.matcher(strZza2);
                                                                        if (matcher.matches()) {
                                                                            map2 = map3;
                                                                            String strGroup5 = matcher.group(1);
                                                                            strGroup5.getClass();
                                                                            float f7 = Float.parseFloat(strGroup5) / 100.0f;
                                                                            String strGroup6 = matcher.group(2);
                                                                            strGroup6.getClass();
                                                                            f2 = Float.parseFloat(strGroup6) / 100.0f;
                                                                            f = f7;
                                                                            strZza3 = zzge.zza(xmlPullParserNewPullParser, "extent");
                                                                            if (strZza3 != null) {
                                                                                matcher3 = pattern.matcher(strZza3);
                                                                                matcher4 = pattern2.matcher(strZza3);
                                                                                if (matcher3.matches()) {
                                                                                    String strGroup7 = matcher3.group(1);
                                                                                    strGroup7.getClass();
                                                                                    float f8 = Float.parseFloat(strGroup7) / 100.0f;
                                                                                    String strGroup8 = matcher3.group(2);
                                                                                    strGroup8.getClass();
                                                                                    f3 = Float.parseFloat(strGroup8) / 100.0f;
                                                                                    f4 = f8;
                                                                                    strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                    if (strZza4 != null) {
                                                                                        strZza7 = zzfxm.zza(strZza4);
                                                                                        iHashCode2 = strZza7.hashCode();
                                                                                        if (iHashCode2 != -1364013995) {
                                                                                            if (iHashCode2 != 92734940) {
                                                                                                b3 = -1;
                                                                                            } else {
                                                                                                b3 = 1;
                                                                                            }
                                                                                        } else if (strZza7.equals("center")) {
                                                                                            b3 = 0;
                                                                                        } else {
                                                                                            b3 = -1;
                                                                                        }
                                                                                        if (b3 != 0) {
                                                                                            f5 = f2 + (f3 / 2.0f);
                                                                                            i5 = 1;
                                                                                        } else if (b3 != 1) {
                                                                                            f5 = f2;
                                                                                            i5 = 0;
                                                                                        } else {
                                                                                            f5 = f2 + f3;
                                                                                            i5 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        f5 = f2;
                                                                                        i5 = 0;
                                                                                    }
                                                                                    float f9 = 1.0f / i9;
                                                                                    strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                    if (strZza5 != null) {
                                                                                        strZza6 = zzfxm.zza(strZza5);
                                                                                        iHashCode = strZza6.hashCode();
                                                                                        if (iHashCode != 3694) {
                                                                                            if (iHashCode != 3553396) {
                                                                                                if (iHashCode != 3553576) {
                                                                                                    b2 = -1;
                                                                                                } else {
                                                                                                    b2 = 2;
                                                                                                }
                                                                                            } else if (strZza6.equals("tblr")) {
                                                                                                b2 = 1;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                        } else if (strZza6.equals("tb")) {
                                                                                            b2 = 0;
                                                                                        } else {
                                                                                            b2 = -1;
                                                                                        }
                                                                                        if (b2 != 0) {
                                                                                            i6 = 2;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = Integer.MIN_VALUE;
                                                                                    }
                                                                                    zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f9, i6);
                                                                                } else if (matcher4.matches()) {
                                                                                    zzfk.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(strZza2));
                                                                                } else if (zzamuVar == null) {
                                                                                    zzfk.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                                                } else {
                                                                                    String strGroup9 = matcher4.group(1);
                                                                                    strGroup9.getClass();
                                                                                    int i18 = Integer.parseInt(strGroup9);
                                                                                    String strGroup10 = matcher4.group(2);
                                                                                    strGroup10.getClass();
                                                                                    int i19 = Integer.parseInt(strGroup10);
                                                                                    float f10 = i18 / zzamuVar.zza;
                                                                                    f3 = i19 / zzamuVar.zzb;
                                                                                    f4 = f10;
                                                                                    strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                    if (strZza4 != null) {
                                                                                        strZza7 = zzfxm.zza(strZza4);
                                                                                        iHashCode2 = strZza7.hashCode();
                                                                                        if (iHashCode2 != -1364013995) {
                                                                                            if (iHashCode2 != 92734940) {
                                                                                                b3 = -1;
                                                                                            } else {
                                                                                                b3 = 1;
                                                                                            }
                                                                                        } else if (strZza7.equals("center")) {
                                                                                            b3 = 0;
                                                                                        } else {
                                                                                            b3 = -1;
                                                                                        }
                                                                                        if (b3 != 0) {
                                                                                            f5 = f2 + (f3 / 2.0f);
                                                                                            i5 = 1;
                                                                                        } else if (b3 != 1) {
                                                                                            f5 = f2;
                                                                                            i5 = 0;
                                                                                        } else {
                                                                                            f5 = f2 + f3;
                                                                                            i5 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        f5 = f2;
                                                                                        i5 = 0;
                                                                                    }
                                                                                    float f11 = 1.0f / i9;
                                                                                    strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                    if (strZza5 != null) {
                                                                                        strZza6 = zzfxm.zza(strZza5);
                                                                                        iHashCode = strZza6.hashCode();
                                                                                        if (iHashCode != 3694) {
                                                                                            if (iHashCode != 3553396) {
                                                                                                if (iHashCode != 3553576) {
                                                                                                    b2 = -1;
                                                                                                } else {
                                                                                                    b2 = 2;
                                                                                                }
                                                                                            } else if (strZza6.equals("tblr")) {
                                                                                                b2 = 1;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                        } else if (strZza6.equals("tb")) {
                                                                                            b2 = 0;
                                                                                        } else {
                                                                                            b2 = -1;
                                                                                        }
                                                                                        if (b2 != 0) {
                                                                                            i6 = 2;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = Integer.MIN_VALUE;
                                                                                    }
                                                                                    zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f11, i6);
                                                                                }
                                                                                if (zzamwVar != null) {
                                                                                    map4.put(zzamwVar.zza, zzamwVar);
                                                                                }
                                                                            } else {
                                                                                zzfk.zzf("TtmlParser", "Ignoring region without an extent");
                                                                            }
                                                                        } else {
                                                                            map2 = map3;
                                                                            if (!matcher2.matches()) {
                                                                                zzfk.zzf("TtmlParser", "Ignoring region with unsupported origin: ".concat(strZza2));
                                                                            } else if (zzamuVar == null) {
                                                                                zzfk.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                                            } else {
                                                                                String strGroup11 = matcher2.group(1);
                                                                                strGroup11.getClass();
                                                                                int i20 = Integer.parseInt(strGroup11);
                                                                                String strGroup12 = matcher2.group(2);
                                                                                strGroup12.getClass();
                                                                                float f12 = Integer.parseInt(strGroup12);
                                                                                f = i20 / zzamuVar.zza;
                                                                                f2 = f12 / zzamuVar.zzb;
                                                                                strZza3 = zzge.zza(xmlPullParserNewPullParser, "extent");
                                                                                if (strZza3 != null) {
                                                                                    matcher3 = pattern.matcher(strZza3);
                                                                                    matcher4 = pattern2.matcher(strZza3);
                                                                                    if (matcher3.matches()) {
                                                                                        String strGroup13 = matcher3.group(1);
                                                                                        strGroup13.getClass();
                                                                                        float f13 = Float.parseFloat(strGroup13) / 100.0f;
                                                                                        String strGroup14 = matcher3.group(2);
                                                                                        strGroup14.getClass();
                                                                                        f3 = Float.parseFloat(strGroup14) / 100.0f;
                                                                                        f4 = f13;
                                                                                        strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                        if (strZza4 != null) {
                                                                                            strZza7 = zzfxm.zza(strZza4);
                                                                                            iHashCode2 = strZza7.hashCode();
                                                                                            if (iHashCode2 != -1364013995) {
                                                                                                if (iHashCode2 != 92734940) {
                                                                                                    b3 = -1;
                                                                                                } else {
                                                                                                    b3 = 1;
                                                                                                }
                                                                                            } else if (strZza7.equals("center")) {
                                                                                                b3 = 0;
                                                                                            } else {
                                                                                                b3 = -1;
                                                                                            }
                                                                                            if (b3 != 0) {
                                                                                                f5 = f2 + (f3 / 2.0f);
                                                                                                i5 = 1;
                                                                                            } else if (b3 != 1) {
                                                                                                f5 = f2;
                                                                                                i5 = 0;
                                                                                            } else {
                                                                                                f5 = f2 + f3;
                                                                                                i5 = 2;
                                                                                            }
                                                                                        } else {
                                                                                            f5 = f2;
                                                                                            i5 = 0;
                                                                                        }
                                                                                        float f14 = 1.0f / i9;
                                                                                        strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                        if (strZza5 != null) {
                                                                                            strZza6 = zzfxm.zza(strZza5);
                                                                                            iHashCode = strZza6.hashCode();
                                                                                            if (iHashCode != 3694) {
                                                                                                if (iHashCode != 3553396) {
                                                                                                    if (iHashCode != 3553576) {
                                                                                                        b2 = -1;
                                                                                                    } else {
                                                                                                        b2 = 2;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tblr")) {
                                                                                                    b2 = 1;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                            } else if (strZza6.equals("tb")) {
                                                                                                b2 = 0;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                            if (b2 != 0) {
                                                                                                i6 = 2;
                                                                                            } else {
                                                                                                i6 = 2;
                                                                                            }
                                                                                        } else {
                                                                                            i6 = Integer.MIN_VALUE;
                                                                                        }
                                                                                        zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f14, i6);
                                                                                    } else if (matcher4.matches()) {
                                                                                        zzfk.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(strZza2));
                                                                                    } else if (zzamuVar == null) {
                                                                                        zzfk.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                                                    } else {
                                                                                        String strGroup15 = matcher4.group(1);
                                                                                        strGroup15.getClass();
                                                                                        int i110 = Integer.parseInt(strGroup15);
                                                                                        String strGroup16 = matcher4.group(2);
                                                                                        strGroup16.getClass();
                                                                                        int i111 = Integer.parseInt(strGroup16);
                                                                                        float f15 = i110 / zzamuVar.zza;
                                                                                        f3 = i111 / zzamuVar.zzb;
                                                                                        f4 = f15;
                                                                                        strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                        if (strZza4 != null) {
                                                                                            strZza7 = zzfxm.zza(strZza4);
                                                                                            iHashCode2 = strZza7.hashCode();
                                                                                            if (iHashCode2 != -1364013995) {
                                                                                                if (iHashCode2 != 92734940) {
                                                                                                    b3 = -1;
                                                                                                } else {
                                                                                                    b3 = 1;
                                                                                                }
                                                                                            } else if (strZza7.equals("center")) {
                                                                                                b3 = 0;
                                                                                            } else {
                                                                                                b3 = -1;
                                                                                            }
                                                                                            if (b3 != 0) {
                                                                                                f5 = f2 + (f3 / 2.0f);
                                                                                                i5 = 1;
                                                                                            } else if (b3 != 1) {
                                                                                                f5 = f2;
                                                                                                i5 = 0;
                                                                                            } else {
                                                                                                f5 = f2 + f3;
                                                                                                i5 = 2;
                                                                                            }
                                                                                        } else {
                                                                                            f5 = f2;
                                                                                            i5 = 0;
                                                                                        }
                                                                                        float f16 = 1.0f / i9;
                                                                                        strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                        if (strZza5 != null) {
                                                                                            strZza6 = zzfxm.zza(strZza5);
                                                                                            iHashCode = strZza6.hashCode();
                                                                                            if (iHashCode != 3694) {
                                                                                                if (iHashCode != 3553396) {
                                                                                                    if (iHashCode != 3553576) {
                                                                                                        b2 = -1;
                                                                                                    } else {
                                                                                                        b2 = 2;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tblr")) {
                                                                                                    b2 = 1;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                            } else if (strZza6.equals("tb")) {
                                                                                                b2 = 0;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                            if (b2 != 0) {
                                                                                                i6 = 2;
                                                                                            } else {
                                                                                                i6 = 2;
                                                                                            }
                                                                                        } else {
                                                                                            i6 = Integer.MIN_VALUE;
                                                                                        }
                                                                                        zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f16, i6);
                                                                                    }
                                                                                    if (zzamwVar != null) {
                                                                                        map4.put(zzamwVar.zza, zzamwVar);
                                                                                    }
                                                                                } else {
                                                                                    zzfk.zzf("TtmlParser", "Ignoring region without an extent");
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        str4 = str2;
                                                                        map2 = map3;
                                                                        zzfk.zzf("TtmlParser", "Ignoring region without an origin");
                                                                    }
                                                                }
                                                                zzamwVar = null;
                                                                if (zzamwVar != null) {
                                                                    map4.put(zzamwVar.zza, zzamwVar);
                                                                }
                                                            } else if (zzge.zzc(xmlPullParserNewPullParser, str2)) {
                                                                do {
                                                                    xmlPullParserNewPullParser.next();
                                                                    if (zzge.zzc(xmlPullParserNewPullParser, MessengerShareContentUtility.MEDIA_IMAGE)) {
                                                                        map5.put(strZza8, xmlPullParserNewPullParser.nextText());
                                                                    }
                                                                } while (!zzge.zzb(xmlPullParserNewPullParser, str2));
                                                            }
                                                            if (zzge.zzb(xmlPullParserNewPullParser, "head")) {
                                                                zzamtVar2 = zzamtVar4;
                                                                arrayDeque = arrayDeque2;
                                                            } else {
                                                                zzamtVar4 = zzamtVar4;
                                                                str2 = str4;
                                                                map3 = map2;
                                                            }
                                                        }
                                                        str4 = str2;
                                                        map2 = map3;
                                                        if (zzge.zzb(xmlPullParserNewPullParser, "head")) {
                                                            zzamtVar2 = zzamtVar4;
                                                            arrayDeque = arrayDeque2;
                                                        } else {
                                                            zzamtVar4 = zzamtVar4;
                                                            str2 = str4;
                                                            map3 = map2;
                                                        }
                                                    }
                                                } else {
                                                    map2 = map3;
                                                    zzamtVar = zzamtVar4;
                                                    attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                                    zzamy zzamyVarZzf2 = zzf(xmlPullParserNewPullParser, null);
                                                    strArr = null;
                                                    strSubstring = null;
                                                    str3 = str;
                                                    jZzc = -9223372036854775807L;
                                                    jZzc2 = -9223372036854775807L;
                                                    jZzc3 = -9223372036854775807L;
                                                    i4 = 0;
                                                    while (i4 < attributeCount) {
                                                        attributeName = xmlPullParserNewPullParser.getAttributeName(i4);
                                                        attributeValue = xmlPullParserNewPullParser.getAttributeValue(i4);
                                                        switch (attributeName) {
                                                            case "region":
                                                                b = 4;
                                                                break;
                                                            case "dur":
                                                                b = 2;
                                                                break;
                                                            case "end":
                                                                b = 1;
                                                                break;
                                                            case "begin":
                                                                b = 0;
                                                                break;
                                                            case "style":
                                                                b = 3;
                                                                break;
                                                            case "backgroundImage":
                                                                b = 5;
                                                                break;
                                                            default:
                                                                b = -1;
                                                                break;
                                                        }
                                                        if (b == 0) {
                                                            zzamtVar2 = zzamtVar;
                                                            jZzc2 = zzc(attributeValue, zzamtVar2);
                                                        } else if (b == 1) {
                                                            zzamtVar2 = zzamtVar;
                                                            jZzc = zzc(attributeValue, zzamtVar2);
                                                        } else if (b != 2) {
                                                            if (b == 3) {
                                                                strArrZzg = zzg(attributeValue);
                                                                if (strArrZzg.length > 0) {
                                                                    strArr = strArrZzg;
                                                                }
                                                            } else if (b != 4) {
                                                                if (b == 5) {
                                                                    if (attributeValue.startsWith("#")) {
                                                                        strSubstring = attributeValue.substring(1);
                                                                    }
                                                                }
                                                            } else if (map4.containsKey(attributeValue)) {
                                                                str3 = attributeValue;
                                                            }
                                                            zzamtVar2 = zzamtVar;
                                                        } else {
                                                            zzamtVar2 = zzamtVar;
                                                            jZzc3 = zzc(attributeValue, zzamtVar2);
                                                        }
                                                        i4++;
                                                        zzamtVar = zzamtVar2;
                                                    }
                                                    zzamtVar2 = zzamtVar;
                                                    if (zzamsVar2 != null) {
                                                        j3 = zzamsVar2.zzd;
                                                        if (j3 == -9223372036854775807L) {
                                                            zzamsVar = zzamsVar2;
                                                        } else {
                                                            if (jZzc2 != -9223372036854775807L) {
                                                                jZzc2 += j3;
                                                            } else {
                                                                jZzc2 = -9223372036854775807L;
                                                            }
                                                            if (jZzc != -9223372036854775807L) {
                                                                jZzc += j3;
                                                                zzamsVar = zzamsVar2;
                                                            } else {
                                                                zzamsVar = zzamsVar2;
                                                                jZzc = -9223372036854775807L;
                                                            }
                                                        }
                                                    } else {
                                                        zzamsVar = null;
                                                    }
                                                    if (jZzc != -9223372036854775807L) {
                                                        j = jZzc;
                                                    } else if (jZzc3 != -9223372036854775807L) {
                                                        j = jZzc2 + jZzc3;
                                                    } else if (zzamsVar != null) {
                                                        j2 = zzamsVar.zze;
                                                        if (j2 != -9223372036854775807L) {
                                                            j = j2;
                                                        } else {
                                                            j = -9223372036854775807L;
                                                        }
                                                    } else {
                                                        j = -9223372036854775807L;
                                                    }
                                                    zzamsVarZzb = zzams.zzb(xmlPullParserNewPullParser.getName(), jZzc2, j, zzamyVarZzf2, strArr, str3, strSubstring, zzamsVar);
                                                    arrayDeque = arrayDeque2;
                                                    arrayDeque.push(zzamsVarZzb);
                                                    if (zzamsVar2 != null) {
                                                        zzamsVar2.zzf(zzamsVarZzb);
                                                    }
                                                }
                                                zzamtVar4 = zzamtVar2;
                                                zzamuVar = zzamuVar;
                                                i9 = i9;
                                                zzamzVar2 = zzamzVar2;
                                                i8 = i8;
                                                map = map2;
                                            } else {
                                                if ("head".equals(name)) {
                                                    while (true) {
                                                        xmlPullParserNewPullParser.next();
                                                        if (zzge.zzc(xmlPullParserNewPullParser, AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE)) {
                                                            strZza9 = zzge.zza(xmlPullParserNewPullParser, AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE);
                                                            zzamyVarZzf = zzf(xmlPullParserNewPullParser, new zzamy());
                                                            if (strZza9 != null) {
                                                                strArrZzg2 = zzg(strZza9);
                                                                i7 = 0;
                                                                while (i7 < length) {
                                                                    zzamyVarZzf.zzl((zzamy) map3.get(strArrZzg2[i7]));
                                                                    i7++;
                                                                }
                                                            }
                                                            strZzE = zzamyVarZzf.zzE();
                                                            if (strZzE != null) {
                                                                map3.put(strZzE, zzamyVarZzf);
                                                            }
                                                        } else {
                                                            zzamtVar4 = zzamtVar4;
                                                            if (zzge.zzc(xmlPullParserNewPullParser, "region")) {
                                                                strZza = zzge.zza(xmlPullParserNewPullParser, "id");
                                                                if (strZza == null) {
                                                                    str4 = str2;
                                                                    map2 = map3;
                                                                } else {
                                                                    strZza2 = zzge.zza(xmlPullParserNewPullParser, "origin");
                                                                    if (strZza2 != null) {
                                                                        pattern = zzb;
                                                                        matcher = pattern.matcher(strZza2);
                                                                        pattern2 = zzf;
                                                                        str4 = str2;
                                                                        matcher2 = pattern2.matcher(strZza2);
                                                                        if (matcher.matches()) {
                                                                            map2 = map3;
                                                                            try {
                                                                                String strGroup17 = matcher.group(1);
                                                                                strGroup17.getClass();
                                                                                float f17 = Float.parseFloat(strGroup17) / 100.0f;
                                                                                String strGroup18 = matcher.group(2);
                                                                                strGroup18.getClass();
                                                                                f2 = Float.parseFloat(strGroup18) / 100.0f;
                                                                                f = f17;
                                                                                strZza3 = zzge.zza(xmlPullParserNewPullParser, "extent");
                                                                                if (strZza3 != null) {
                                                                                    matcher3 = pattern.matcher(strZza3);
                                                                                    matcher4 = pattern2.matcher(strZza3);
                                                                                    if (matcher3.matches()) {
                                                                                        try {
                                                                                            String strGroup19 = matcher3.group(1);
                                                                                            strGroup19.getClass();
                                                                                            float f18 = Float.parseFloat(strGroup19) / 100.0f;
                                                                                            String strGroup110 = matcher3.group(2);
                                                                                            strGroup110.getClass();
                                                                                            f3 = Float.parseFloat(strGroup110) / 100.0f;
                                                                                            f4 = f18;
                                                                                            strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfxm.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 != 0) {
                                                                                                    f5 = f2 + (f3 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f5 = f2;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f5 = f2 + f3;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f5 = f2;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f19 = 1.0f / i9;
                                                                                            strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfxm.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f19, i6);
                                                                                        } catch (NumberFormatException unused4) {
                                                                                            zzfk.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(strZza2));
                                                                                            zzamwVar = null;
                                                                                        }
                                                                                    } else if (matcher4.matches()) {
                                                                                        zzfk.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(strZza2));
                                                                                    } else if (zzamuVar == null) {
                                                                                        zzfk.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                                                    } else {
                                                                                        try {
                                                                                            String strGroup111 = matcher4.group(1);
                                                                                            strGroup111.getClass();
                                                                                            int i112 = Integer.parseInt(strGroup111);
                                                                                            String strGroup112 = matcher4.group(2);
                                                                                            strGroup112.getClass();
                                                                                            int i113 = Integer.parseInt(strGroup112);
                                                                                            float f110 = i112 / zzamuVar.zza;
                                                                                            f3 = i113 / zzamuVar.zzb;
                                                                                            f4 = f110;
                                                                                            strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfxm.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 != 0) {
                                                                                                    f5 = f2 + (f3 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f5 = f2;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f5 = f2 + f3;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f5 = f2;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f111 = 1.0f / i9;
                                                                                            strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfxm.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f111, i6);
                                                                                        } catch (NumberFormatException unused5) {
                                                                                            zzfk.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(strZza2));
                                                                                            zzamwVar = null;
                                                                                        }
                                                                                    }
                                                                                    if (zzamwVar != null) {
                                                                                        map4.put(zzamwVar.zza, zzamwVar);
                                                                                    }
                                                                                } else {
                                                                                    zzfk.zzf("TtmlParser", "Ignoring region without an extent");
                                                                                }
                                                                            } catch (NumberFormatException unused6) {
                                                                                zzfk.zzf("TtmlParser", "Ignoring region with malformed origin: ".concat(strZza2));
                                                                            }
                                                                        } else {
                                                                            map2 = map3;
                                                                            if (!matcher2.matches()) {
                                                                                zzfk.zzf("TtmlParser", "Ignoring region with unsupported origin: ".concat(strZza2));
                                                                            } else if (zzamuVar == null) {
                                                                                zzfk.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                                            } else {
                                                                                try {
                                                                                    String strGroup113 = matcher2.group(1);
                                                                                    strGroup113.getClass();
                                                                                    int i21 = Integer.parseInt(strGroup113);
                                                                                    String strGroup114 = matcher2.group(2);
                                                                                    strGroup114.getClass();
                                                                                    float f112 = Integer.parseInt(strGroup114);
                                                                                    f = i21 / zzamuVar.zza;
                                                                                    f2 = f112 / zzamuVar.zzb;
                                                                                    strZza3 = zzge.zza(xmlPullParserNewPullParser, "extent");
                                                                                    if (strZza3 != null) {
                                                                                        matcher3 = pattern.matcher(strZza3);
                                                                                        matcher4 = pattern2.matcher(strZza3);
                                                                                        if (matcher3.matches()) {
                                                                                            String strGroup115 = matcher3.group(1);
                                                                                            strGroup115.getClass();
                                                                                            float f113 = Float.parseFloat(strGroup115) / 100.0f;
                                                                                            String strGroup116 = matcher3.group(2);
                                                                                            strGroup116.getClass();
                                                                                            f3 = Float.parseFloat(strGroup116) / 100.0f;
                                                                                            f4 = f113;
                                                                                            strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfxm.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 != 0) {
                                                                                                    f5 = f2 + (f3 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f5 = f2;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f5 = f2 + f3;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f5 = f2;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f114 = 1.0f / i9;
                                                                                            strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfxm.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f114, i6);
                                                                                        } else if (matcher4.matches()) {
                                                                                            zzfk.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(strZza2));
                                                                                        } else if (zzamuVar == null) {
                                                                                            zzfk.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                                                        } else {
                                                                                            String strGroup117 = matcher4.group(1);
                                                                                            strGroup117.getClass();
                                                                                            int i114 = Integer.parseInt(strGroup117);
                                                                                            String strGroup118 = matcher4.group(2);
                                                                                            strGroup118.getClass();
                                                                                            int i115 = Integer.parseInt(strGroup118);
                                                                                            float f115 = i114 / zzamuVar.zza;
                                                                                            f3 = i115 / zzamuVar.zzb;
                                                                                            f4 = f115;
                                                                                            strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfxm.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 != 0) {
                                                                                                    f5 = f2 + (f3 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f5 = f2;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f5 = f2 + f3;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f5 = f2;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f116 = 1.0f / i9;
                                                                                            strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfxm.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f116, i6);
                                                                                        }
                                                                                        if (zzamwVar != null) {
                                                                                            map4.put(zzamwVar.zza, zzamwVar);
                                                                                        }
                                                                                    } else {
                                                                                        zzfk.zzf("TtmlParser", "Ignoring region without an extent");
                                                                                    }
                                                                                } catch (NumberFormatException unused7) {
                                                                                    zzfk.zzf("TtmlParser", "Ignoring region with malformed origin: ".concat(strZza2));
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        str4 = str2;
                                                                        map2 = map3;
                                                                        zzfk.zzf("TtmlParser", "Ignoring region without an origin");
                                                                    }
                                                                }
                                                                zzamwVar = null;
                                                                if (zzamwVar != null) {
                                                                    map4.put(zzamwVar.zza, zzamwVar);
                                                                }
                                                            } else if (zzge.zzc(xmlPullParserNewPullParser, str2)) {
                                                                do {
                                                                    xmlPullParserNewPullParser.next();
                                                                    if (zzge.zzc(xmlPullParserNewPullParser, MessengerShareContentUtility.MEDIA_IMAGE)) {
                                                                        map5.put(strZza8, xmlPullParserNewPullParser.nextText());
                                                                    }
                                                                } while (!zzge.zzb(xmlPullParserNewPullParser, str2));
                                                            }
                                                            if (zzge.zzb(xmlPullParserNewPullParser, "head")) {
                                                                zzamtVar2 = zzamtVar4;
                                                                arrayDeque = arrayDeque2;
                                                            } else {
                                                                zzamtVar4 = zzamtVar4;
                                                                str2 = str4;
                                                                map3 = map2;
                                                            }
                                                        }
                                                        str4 = str2;
                                                        map2 = map3;
                                                        if (zzge.zzb(xmlPullParserNewPullParser, "head")) {
                                                            zzamtVar2 = zzamtVar4;
                                                            arrayDeque = arrayDeque2;
                                                        } else {
                                                            zzamtVar4 = zzamtVar4;
                                                            str2 = str4;
                                                            map3 = map2;
                                                        }
                                                    }
                                                } else {
                                                    map2 = map3;
                                                    zzamtVar = zzamtVar4;
                                                    try {
                                                        attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                                        zzamy zzamyVarZzf3 = zzf(xmlPullParserNewPullParser, null);
                                                        strArr = null;
                                                        strSubstring = null;
                                                        str3 = str;
                                                        jZzc = -9223372036854775807L;
                                                        jZzc2 = -9223372036854775807L;
                                                        jZzc3 = -9223372036854775807L;
                                                        i4 = 0;
                                                        while (i4 < attributeCount) {
                                                            try {
                                                                attributeName = xmlPullParserNewPullParser.getAttributeName(i4);
                                                                attributeValue = xmlPullParserNewPullParser.getAttributeValue(i4);
                                                                switch (attributeName) {
                                                                    case -934795532:
                                                                        if (!attributeName.equals("region")) {
                                                                            b = 4;
                                                                        } else {
                                                                            b = -1;
                                                                        }
                                                                        break;
                                                                    case 99841:
                                                                        if (!attributeName.equals("dur")) {
                                                                            b = 2;
                                                                        } else {
                                                                            b = -1;
                                                                        }
                                                                        break;
                                                                    case 100571:
                                                                        if (!attributeName.equals("end")) {
                                                                            b = 1;
                                                                        } else {
                                                                            b = -1;
                                                                        }
                                                                        break;
                                                                    case 93616297:
                                                                        if (!attributeName.equals("begin")) {
                                                                            b = 0;
                                                                        } else {
                                                                            b = -1;
                                                                        }
                                                                        break;
                                                                    case 109780401:
                                                                        if (!attributeName.equals(AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE)) {
                                                                            b = 3;
                                                                        } else {
                                                                            b = -1;
                                                                        }
                                                                        break;
                                                                    case 1292595405:
                                                                        if (!attributeName.equals("backgroundImage")) {
                                                                            b = 5;
                                                                        } else {
                                                                            b = -1;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        b = -1;
                                                                        break;
                                                                }
                                                                if (b == 0) {
                                                                    zzamtVar2 = zzamtVar;
                                                                    jZzc2 = zzc(attributeValue, zzamtVar2);
                                                                } else if (b == 1) {
                                                                    zzamtVar2 = zzamtVar;
                                                                    jZzc = zzc(attributeValue, zzamtVar2);
                                                                } else if (b != 2) {
                                                                    if (b == 3) {
                                                                        strArrZzg = zzg(attributeValue);
                                                                        if (strArrZzg.length > 0) {
                                                                            strArr = strArrZzg;
                                                                        }
                                                                    } else if (b != 4) {
                                                                        if (b == 5) {
                                                                            try {
                                                                                if (attributeValue.startsWith("#")) {
                                                                                    try {
                                                                                        strSubstring = attributeValue.substring(1);
                                                                                    } catch (zzalr e) {
                                                                                        e = e;
                                                                                        zzalrVar = e;
                                                                                        zzamtVar2 = zzamtVar;
                                                                                        arrayDeque = arrayDeque2;
                                                                                        zzfk.zzg("TtmlParser", "Suppressing parser error", zzalrVar);
                                                                                        zzamtVar4 = zzamtVar2;
                                                                                        map = map2;
                                                                                        i8 = 1;
                                                                                        xmlPullParserNewPullParser.next();
                                                                                        eventType = xmlPullParserNewPullParser.getEventType();
                                                                                        map3 = map;
                                                                                        arrayDeque2 = arrayDeque;
                                                                                        str5 = str;
                                                                                        str6 = str6;
                                                                                    }
                                                                                }
                                                                            } catch (zzalr e2) {
                                                                                e = e2;
                                                                            }
                                                                        }
                                                                    } else if (map4.containsKey(attributeValue)) {
                                                                        str3 = attributeValue;
                                                                    }
                                                                    zzamtVar2 = zzamtVar;
                                                                } else {
                                                                    zzamtVar2 = zzamtVar;
                                                                    jZzc3 = zzc(attributeValue, zzamtVar2);
                                                                }
                                                                try {
                                                                    i4++;
                                                                    zzamtVar = zzamtVar2;
                                                                } catch (zzalr e3) {
                                                                    e = e3;
                                                                    zzalrVar = e;
                                                                    arrayDeque = arrayDeque2;
                                                                    zzfk.zzg("TtmlParser", "Suppressing parser error", zzalrVar);
                                                                    zzamtVar4 = zzamtVar2;
                                                                    map = map2;
                                                                    i8 = 1;
                                                                    xmlPullParserNewPullParser.next();
                                                                    eventType = xmlPullParserNewPullParser.getEventType();
                                                                    map3 = map;
                                                                    arrayDeque2 = arrayDeque;
                                                                    str5 = str;
                                                                    str6 = str6;
                                                                }
                                                            } catch (zzalr e4) {
                                                                e = e4;
                                                                zzamtVar2 = zzamtVar;
                                                            }
                                                        }
                                                        zzamtVar2 = zzamtVar;
                                                        if (zzamsVar2 != null) {
                                                            j3 = zzamsVar2.zzd;
                                                            if (j3 == -9223372036854775807L) {
                                                                zzamsVar = zzamsVar2;
                                                            } else {
                                                                if (jZzc2 != -9223372036854775807L) {
                                                                    jZzc2 += j3;
                                                                } else {
                                                                    jZzc2 = -9223372036854775807L;
                                                                }
                                                                if (jZzc != -9223372036854775807L) {
                                                                    jZzc += j3;
                                                                    zzamsVar = zzamsVar2;
                                                                } else {
                                                                    zzamsVar = zzamsVar2;
                                                                    jZzc = -9223372036854775807L;
                                                                }
                                                            }
                                                        } else {
                                                            zzamsVar = null;
                                                        }
                                                        if (jZzc != -9223372036854775807L) {
                                                            j = jZzc;
                                                        } else if (jZzc3 != -9223372036854775807L) {
                                                            j = jZzc2 + jZzc3;
                                                        } else if (zzamsVar != null) {
                                                            j2 = zzamsVar.zze;
                                                            if (j2 != -9223372036854775807L) {
                                                                j = j2;
                                                            } else {
                                                                j = -9223372036854775807L;
                                                            }
                                                        } else {
                                                            j = -9223372036854775807L;
                                                        }
                                                        try {
                                                            zzamsVarZzb = zzams.zzb(xmlPullParserNewPullParser.getName(), jZzc2, j, zzamyVarZzf3, strArr, str3, strSubstring, zzamsVar);
                                                            arrayDeque = arrayDeque2;
                                                            try {
                                                                arrayDeque.push(zzamsVarZzb);
                                                                if (zzamsVar2 != null) {
                                                                    zzamsVar2.zzf(zzamsVarZzb);
                                                                }
                                                            } catch (zzalr e5) {
                                                                e = e5;
                                                                zzalrVar = e;
                                                                zzfk.zzg("TtmlParser", "Suppressing parser error", zzalrVar);
                                                                zzamtVar4 = zzamtVar2;
                                                                map = map2;
                                                                i8 = 1;
                                                            }
                                                        } catch (zzalr e6) {
                                                            e = e6;
                                                            arrayDeque = arrayDeque2;
                                                        }
                                                    } catch (zzalr e7) {
                                                        e = e7;
                                                        zzamtVar2 = zzamtVar;
                                                        arrayDeque = arrayDeque2;
                                                    }
                                                }
                                                zzamtVar4 = zzamtVar2;
                                                zzamuVar = zzamuVar;
                                                i9 = i9;
                                                zzamzVar2 = zzamzVar2;
                                                i8 = i8;
                                                map = map2;
                                            }
                                            xmlPullParserNewPullParser.next();
                                            eventType = xmlPullParserNewPullParser.getEventType();
                                            map3 = map;
                                            arrayDeque2 = arrayDeque;
                                            str5 = str;
                                            str6 = str6;
                                        }
                                    } catch (NumberFormatException unused8) {
                                        str6 = str6;
                                    }
                                } else {
                                    zzfk.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue6));
                                    str6 = str6;
                                    zzamtVar3 = zzamtVar6;
                                    i9 = 15;
                                }
                            }
                            strZza10 = zzge.zza(xmlPullParserNewPullParser, "extent");
                            if (strZza10 == null) {
                                zzamuVar = null;
                            } else {
                                matcher5 = zzf.matcher(strZza10);
                                if (matcher5.matches()) {
                                    zzfk.zzf("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strZza10));
                                } else {
                                    String strGroup20 = matcher5.group(1);
                                    strGroup20.getClass();
                                    int i116 = Integer.parseInt(strGroup20);
                                    String strGroup21 = matcher5.group(2);
                                    strGroup21.getClass();
                                    zzamuVar = new zzamu(i116, Integer.parseInt(strGroup21));
                                }
                                zzamuVar = null;
                            }
                            zzamtVar4 = zzamtVar3;
                        } else {
                            str6 = str6;
                            arrayDeque2 = arrayDeque2;
                            zzamzVar2 = zzamzVar2;
                            i8 = i8;
                            zzamuVar = zzamuVar;
                            i9 = i9;
                        }
                        str2 = "metadata";
                        if (name.equals("tt") || name.equals("head") || name.equals("body") || name.equals("div") || name.equals("p") || name.equals("span") || name.equals("br") || name.equals(AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE) || name.equals("styling") || name.equals("layout") || name.equals("region") || name.equals("metadata") || name.equals(MessengerShareContentUtility.MEDIA_IMAGE) || name.equals(ShareConstants.WEB_DIALOG_PARAM_DATA) || name.equals("information")) {
                            if ("head".equals(name)) {
                                while (true) {
                                    xmlPullParserNewPullParser.next();
                                    if (zzge.zzc(xmlPullParserNewPullParser, AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE)) {
                                        strZza9 = zzge.zza(xmlPullParserNewPullParser, AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE);
                                        zzamyVarZzf = zzf(xmlPullParserNewPullParser, new zzamy());
                                        if (strZza9 != null) {
                                            strArrZzg2 = zzg(strZza9);
                                            i7 = 0;
                                            while (i7 < length) {
                                                zzamyVarZzf.zzl((zzamy) map3.get(strArrZzg2[i7]));
                                                i7++;
                                            }
                                        }
                                        strZzE = zzamyVarZzf.zzE();
                                        if (strZzE != null) {
                                            map3.put(strZzE, zzamyVarZzf);
                                        }
                                    } else {
                                        zzamtVar4 = zzamtVar4;
                                        if (zzge.zzc(xmlPullParserNewPullParser, "region")) {
                                            strZza = zzge.zza(xmlPullParserNewPullParser, "id");
                                            if (strZza == null) {
                                                str4 = str2;
                                                map2 = map3;
                                            } else {
                                                strZza2 = zzge.zza(xmlPullParserNewPullParser, "origin");
                                                if (strZza2 != null) {
                                                    pattern = zzb;
                                                    matcher = pattern.matcher(strZza2);
                                                    pattern2 = zzf;
                                                    str4 = str2;
                                                    matcher2 = pattern2.matcher(strZza2);
                                                    if (matcher.matches()) {
                                                        map2 = map3;
                                                        String strGroup119 = matcher.group(1);
                                                        strGroup119.getClass();
                                                        float f117 = Float.parseFloat(strGroup119) / 100.0f;
                                                        String strGroup120 = matcher.group(2);
                                                        strGroup120.getClass();
                                                        f2 = Float.parseFloat(strGroup120) / 100.0f;
                                                        f = f117;
                                                        strZza3 = zzge.zza(xmlPullParserNewPullParser, "extent");
                                                        if (strZza3 != null) {
                                                            matcher3 = pattern.matcher(strZza3);
                                                            matcher4 = pattern2.matcher(strZza3);
                                                            if (matcher3.matches()) {
                                                                String strGroup1110 = matcher3.group(1);
                                                                strGroup1110.getClass();
                                                                float f118 = Float.parseFloat(strGroup1110) / 100.0f;
                                                                String strGroup1111 = matcher3.group(2);
                                                                strGroup1111.getClass();
                                                                f3 = Float.parseFloat(strGroup1111) / 100.0f;
                                                                f4 = f118;
                                                                strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                if (strZza4 != null) {
                                                                    strZza7 = zzfxm.zza(strZza4);
                                                                    iHashCode2 = strZza7.hashCode();
                                                                    if (iHashCode2 != -1364013995) {
                                                                        if (iHashCode2 != 92734940 && strZza7.equals("after")) {
                                                                            b3 = 1;
                                                                        } else {
                                                                            b3 = -1;
                                                                        }
                                                                    } else if (strZza7.equals("center")) {
                                                                        b3 = 0;
                                                                    } else {
                                                                        b3 = -1;
                                                                    }
                                                                    if (b3 != 0) {
                                                                        f5 = f2 + (f3 / 2.0f);
                                                                        i5 = 1;
                                                                    } else if (b3 != 1) {
                                                                        f5 = f2;
                                                                        i5 = 0;
                                                                    } else {
                                                                        f5 = f2 + f3;
                                                                        i5 = 2;
                                                                    }
                                                                } else {
                                                                    f5 = f2;
                                                                    i5 = 0;
                                                                }
                                                                float f119 = 1.0f / i9;
                                                                strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                if (strZza5 != null) {
                                                                    strZza6 = zzfxm.zza(strZza5);
                                                                    iHashCode = strZza6.hashCode();
                                                                    if (iHashCode != 3694) {
                                                                        if (iHashCode != 3553396) {
                                                                            if (iHashCode != 3553576 && strZza6.equals("tbrl")) {
                                                                                b2 = 2;
                                                                            } else {
                                                                                b2 = -1;
                                                                            }
                                                                        } else if (strZza6.equals("tblr")) {
                                                                            b2 = 1;
                                                                        } else {
                                                                            b2 = -1;
                                                                        }
                                                                    } else if (strZza6.equals("tb")) {
                                                                        b2 = 0;
                                                                    } else {
                                                                        b2 = -1;
                                                                    }
                                                                    if (b2 != 0 || b2 == 1) {
                                                                        i6 = 2;
                                                                    } else if (b2 != 2) {
                                                                        i6 = Integer.MIN_VALUE;
                                                                    } else {
                                                                        i6 = 1;
                                                                    }
                                                                } else {
                                                                    i6 = Integer.MIN_VALUE;
                                                                }
                                                                zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f119, i6);
                                                            } else if (matcher4.matches()) {
                                                                zzfk.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(strZza2));
                                                            } else if (zzamuVar == null) {
                                                                zzfk.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                            } else {
                                                                String strGroup1112 = matcher4.group(1);
                                                                strGroup1112.getClass();
                                                                int i117 = Integer.parseInt(strGroup1112);
                                                                String strGroup1113 = matcher4.group(2);
                                                                strGroup1113.getClass();
                                                                int i118 = Integer.parseInt(strGroup1113);
                                                                float f1110 = i117 / zzamuVar.zza;
                                                                f3 = i118 / zzamuVar.zzb;
                                                                f4 = f1110;
                                                                strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                if (strZza4 != null) {
                                                                    strZza7 = zzfxm.zza(strZza4);
                                                                    iHashCode2 = strZza7.hashCode();
                                                                    if (iHashCode2 != -1364013995) {
                                                                        if (iHashCode2 != 92734940) {
                                                                            b3 = -1;
                                                                        } else {
                                                                            b3 = 1;
                                                                        }
                                                                    } else if (strZza7.equals("center")) {
                                                                        b3 = 0;
                                                                    } else {
                                                                        b3 = -1;
                                                                    }
                                                                    if (b3 != 0) {
                                                                        f5 = f2 + (f3 / 2.0f);
                                                                        i5 = 1;
                                                                    } else if (b3 != 1) {
                                                                        f5 = f2;
                                                                        i5 = 0;
                                                                    } else {
                                                                        f5 = f2 + f3;
                                                                        i5 = 2;
                                                                    }
                                                                } else {
                                                                    f5 = f2;
                                                                    i5 = 0;
                                                                }
                                                                float f1111 = 1.0f / i9;
                                                                strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                if (strZza5 != null) {
                                                                    strZza6 = zzfxm.zza(strZza5);
                                                                    iHashCode = strZza6.hashCode();
                                                                    if (iHashCode != 3694) {
                                                                        if (iHashCode != 3553396) {
                                                                            if (iHashCode != 3553576) {
                                                                                b2 = -1;
                                                                            } else {
                                                                                b2 = 2;
                                                                            }
                                                                        } else if (strZza6.equals("tblr")) {
                                                                            b2 = 1;
                                                                        } else {
                                                                            b2 = -1;
                                                                        }
                                                                    } else if (strZza6.equals("tb")) {
                                                                        b2 = 0;
                                                                    } else {
                                                                        b2 = -1;
                                                                    }
                                                                    if (b2 != 0) {
                                                                        i6 = 2;
                                                                    } else {
                                                                        i6 = 2;
                                                                    }
                                                                } else {
                                                                    i6 = Integer.MIN_VALUE;
                                                                }
                                                                zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f1111, i6);
                                                            }
                                                            if (zzamwVar != null) {
                                                                map4.put(zzamwVar.zza, zzamwVar);
                                                            }
                                                        } else {
                                                            zzfk.zzf("TtmlParser", "Ignoring region without an extent");
                                                        }
                                                    } else {
                                                        map2 = map3;
                                                        if (!matcher2.matches()) {
                                                            zzfk.zzf("TtmlParser", "Ignoring region with unsupported origin: ".concat(strZza2));
                                                        } else if (zzamuVar == null) {
                                                            zzfk.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                        } else {
                                                            String strGroup1114 = matcher2.group(1);
                                                            strGroup1114.getClass();
                                                            int i22 = Integer.parseInt(strGroup1114);
                                                            String strGroup1115 = matcher2.group(2);
                                                            strGroup1115.getClass();
                                                            float f1112 = Integer.parseInt(strGroup1115);
                                                            f = i22 / zzamuVar.zza;
                                                            f2 = f1112 / zzamuVar.zzb;
                                                            strZza3 = zzge.zza(xmlPullParserNewPullParser, "extent");
                                                            if (strZza3 != null) {
                                                                matcher3 = pattern.matcher(strZza3);
                                                                matcher4 = pattern2.matcher(strZza3);
                                                                if (matcher3.matches()) {
                                                                    String strGroup1116 = matcher3.group(1);
                                                                    strGroup1116.getClass();
                                                                    float f1113 = Float.parseFloat(strGroup1116) / 100.0f;
                                                                    String strGroup1117 = matcher3.group(2);
                                                                    strGroup1117.getClass();
                                                                    f3 = Float.parseFloat(strGroup1117) / 100.0f;
                                                                    f4 = f1113;
                                                                    strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                    if (strZza4 != null) {
                                                                        strZza7 = zzfxm.zza(strZza4);
                                                                        iHashCode2 = strZza7.hashCode();
                                                                        if (iHashCode2 != -1364013995) {
                                                                            if (iHashCode2 != 92734940) {
                                                                                b3 = -1;
                                                                            } else {
                                                                                b3 = 1;
                                                                            }
                                                                        } else if (strZza7.equals("center")) {
                                                                            b3 = 0;
                                                                        } else {
                                                                            b3 = -1;
                                                                        }
                                                                        if (b3 != 0) {
                                                                            f5 = f2 + (f3 / 2.0f);
                                                                            i5 = 1;
                                                                        } else if (b3 != 1) {
                                                                            f5 = f2;
                                                                            i5 = 0;
                                                                        } else {
                                                                            f5 = f2 + f3;
                                                                            i5 = 2;
                                                                        }
                                                                    } else {
                                                                        f5 = f2;
                                                                        i5 = 0;
                                                                    }
                                                                    float f1114 = 1.0f / i9;
                                                                    strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                    if (strZza5 != null) {
                                                                        strZza6 = zzfxm.zza(strZza5);
                                                                        iHashCode = strZza6.hashCode();
                                                                        if (iHashCode != 3694) {
                                                                            if (iHashCode != 3553396) {
                                                                                if (iHashCode != 3553576) {
                                                                                    b2 = -1;
                                                                                } else {
                                                                                    b2 = 2;
                                                                                }
                                                                            } else if (strZza6.equals("tblr")) {
                                                                                b2 = 1;
                                                                            } else {
                                                                                b2 = -1;
                                                                            }
                                                                        } else if (strZza6.equals("tb")) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = -1;
                                                                        }
                                                                        if (b2 != 0) {
                                                                            i6 = 2;
                                                                        } else {
                                                                            i6 = 2;
                                                                        }
                                                                    } else {
                                                                        i6 = Integer.MIN_VALUE;
                                                                    }
                                                                    zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f1114, i6);
                                                                } else if (matcher4.matches()) {
                                                                    zzfk.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(strZza2));
                                                                } else if (zzamuVar == null) {
                                                                    zzfk.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                                } else {
                                                                    String strGroup1118 = matcher4.group(1);
                                                                    strGroup1118.getClass();
                                                                    int i119 = Integer.parseInt(strGroup1118);
                                                                    String strGroup1119 = matcher4.group(2);
                                                                    strGroup1119.getClass();
                                                                    int i1110 = Integer.parseInt(strGroup1119);
                                                                    float f1115 = i119 / zzamuVar.zza;
                                                                    f3 = i1110 / zzamuVar.zzb;
                                                                    f4 = f1115;
                                                                    strZza4 = zzge.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                    if (strZza4 != null) {
                                                                        strZza7 = zzfxm.zza(strZza4);
                                                                        iHashCode2 = strZza7.hashCode();
                                                                        if (iHashCode2 != -1364013995) {
                                                                            if (iHashCode2 != 92734940) {
                                                                                b3 = -1;
                                                                            } else {
                                                                                b3 = 1;
                                                                            }
                                                                        } else if (strZza7.equals("center")) {
                                                                            b3 = 0;
                                                                        } else {
                                                                            b3 = -1;
                                                                        }
                                                                        if (b3 != 0) {
                                                                            f5 = f2 + (f3 / 2.0f);
                                                                            i5 = 1;
                                                                        } else if (b3 != 1) {
                                                                            f5 = f2;
                                                                            i5 = 0;
                                                                        } else {
                                                                            f5 = f2 + f3;
                                                                            i5 = 2;
                                                                        }
                                                                    } else {
                                                                        f5 = f2;
                                                                        i5 = 0;
                                                                    }
                                                                    float f1116 = 1.0f / i9;
                                                                    strZza5 = zzge.zza(xmlPullParserNewPullParser, "writingMode");
                                                                    if (strZza5 != null) {
                                                                        strZza6 = zzfxm.zza(strZza5);
                                                                        iHashCode = strZza6.hashCode();
                                                                        if (iHashCode != 3694) {
                                                                            if (iHashCode != 3553396) {
                                                                                if (iHashCode != 3553576) {
                                                                                    b2 = -1;
                                                                                } else {
                                                                                    b2 = 2;
                                                                                }
                                                                            } else if (strZza6.equals("tblr")) {
                                                                                b2 = 1;
                                                                            } else {
                                                                                b2 = -1;
                                                                            }
                                                                        } else if (strZza6.equals("tb")) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = -1;
                                                                        }
                                                                        if (b2 != 0) {
                                                                            i6 = 2;
                                                                        } else {
                                                                            i6 = 2;
                                                                        }
                                                                    } else {
                                                                        i6 = Integer.MIN_VALUE;
                                                                    }
                                                                    zzamwVar = new zzamw(strZza, f, f5, 0, i5, f4, f3, 1, f1116, i6);
                                                                }
                                                                if (zzamwVar != null) {
                                                                    map4.put(zzamwVar.zza, zzamwVar);
                                                                }
                                                            } else {
                                                                zzfk.zzf("TtmlParser", "Ignoring region without an extent");
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    str4 = str2;
                                                    map2 = map3;
                                                    zzfk.zzf("TtmlParser", "Ignoring region without an origin");
                                                }
                                            }
                                            zzamwVar = null;
                                            if (zzamwVar != null) {
                                                map4.put(zzamwVar.zza, zzamwVar);
                                            }
                                        } else if (zzge.zzc(xmlPullParserNewPullParser, str2)) {
                                            do {
                                                xmlPullParserNewPullParser.next();
                                                if (zzge.zzc(xmlPullParserNewPullParser, MessengerShareContentUtility.MEDIA_IMAGE) && (strZza8 = zzge.zza(xmlPullParserNewPullParser, "id")) != null) {
                                                    map5.put(strZza8, xmlPullParserNewPullParser.nextText());
                                                }
                                            } while (!zzge.zzb(xmlPullParserNewPullParser, str2));
                                        }
                                        if (zzge.zzb(xmlPullParserNewPullParser, "head")) {
                                            zzamtVar2 = zzamtVar4;
                                            arrayDeque = arrayDeque2;
                                        } else {
                                            zzamtVar4 = zzamtVar4;
                                            str2 = str4;
                                            map3 = map2;
                                        }
                                    }
                                    str4 = str2;
                                    map2 = map3;
                                    if (zzge.zzb(xmlPullParserNewPullParser, "head")) {
                                        zzamtVar2 = zzamtVar4;
                                        arrayDeque = arrayDeque2;
                                    } else {
                                        zzamtVar4 = zzamtVar4;
                                        str2 = str4;
                                        map3 = map2;
                                    }
                                }
                            } else {
                                map2 = map3;
                                zzamtVar = zzamtVar4;
                                attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                zzamy zzamyVarZzf4 = zzf(xmlPullParserNewPullParser, null);
                                strArr = null;
                                strSubstring = null;
                                str3 = str;
                                jZzc = -9223372036854775807L;
                                jZzc2 = -9223372036854775807L;
                                jZzc3 = -9223372036854775807L;
                                i4 = 0;
                                while (i4 < attributeCount) {
                                    attributeName = xmlPullParserNewPullParser.getAttributeName(i4);
                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(i4);
                                    switch (attributeName) {
                                        case -934795532:
                                            if (!attributeName.equals("region")) {
                                                b = 4;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 99841:
                                            if (!attributeName.equals("dur")) {
                                                b = 2;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 100571:
                                            if (!attributeName.equals("end")) {
                                                b = 1;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 93616297:
                                            if (!attributeName.equals("begin")) {
                                                b = 0;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 109780401:
                                            if (!attributeName.equals(AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE)) {
                                                b = 3;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 1292595405:
                                            if (!attributeName.equals("backgroundImage")) {
                                                b = 5;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    if (b == 0) {
                                        zzamtVar2 = zzamtVar;
                                        jZzc2 = zzc(attributeValue, zzamtVar2);
                                    } else if (b == 1) {
                                        zzamtVar2 = zzamtVar;
                                        jZzc = zzc(attributeValue, zzamtVar2);
                                    } else if (b != 2) {
                                        if (b == 3) {
                                            strArrZzg = zzg(attributeValue);
                                            if (strArrZzg.length > 0) {
                                                strArr = strArrZzg;
                                            }
                                        } else if (b != 4) {
                                            if (b == 5) {
                                                if (attributeValue.startsWith("#")) {
                                                    strSubstring = attributeValue.substring(1);
                                                }
                                            }
                                        } else if (map4.containsKey(attributeValue)) {
                                            str3 = attributeValue;
                                        }
                                        zzamtVar2 = zzamtVar;
                                    } else {
                                        zzamtVar2 = zzamtVar;
                                        jZzc3 = zzc(attributeValue, zzamtVar2);
                                    }
                                    i4++;
                                    zzamtVar = zzamtVar2;
                                }
                                zzamtVar2 = zzamtVar;
                                if (zzamsVar2 != null) {
                                    j3 = zzamsVar2.zzd;
                                    if (j3 == -9223372036854775807L) {
                                        zzamsVar = zzamsVar2;
                                    } else {
                                        if (jZzc2 != -9223372036854775807L) {
                                            jZzc2 += j3;
                                        } else {
                                            jZzc2 = -9223372036854775807L;
                                        }
                                        if (jZzc != -9223372036854775807L) {
                                            jZzc += j3;
                                            zzamsVar = zzamsVar2;
                                        } else {
                                            zzamsVar = zzamsVar2;
                                            jZzc = -9223372036854775807L;
                                        }
                                    }
                                } else {
                                    zzamsVar = null;
                                }
                                if (jZzc != -9223372036854775807L) {
                                    j = jZzc;
                                } else if (jZzc3 != -9223372036854775807L) {
                                    j = jZzc2 + jZzc3;
                                } else if (zzamsVar != null) {
                                    j2 = zzamsVar.zze;
                                    if (j2 != -9223372036854775807L) {
                                        j = j2;
                                    } else {
                                        j = -9223372036854775807L;
                                    }
                                } else {
                                    j = -9223372036854775807L;
                                }
                                zzamsVarZzb = zzams.zzb(xmlPullParserNewPullParser.getName(), jZzc2, j, zzamyVarZzf4, strArr, str3, strSubstring, zzamsVar);
                                arrayDeque = arrayDeque2;
                                arrayDeque.push(zzamsVarZzb);
                                if (zzamsVar2 != null) {
                                    zzamsVar2.zzf(zzamsVarZzb);
                                }
                            }
                            zzamtVar4 = zzamtVar2;
                            zzamuVar = zzamuVar;
                            i9 = i9;
                            zzamzVar2 = zzamzVar2;
                            i8 = i8;
                            map = map2;
                        } else {
                            zzfk.zze("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            map = map3;
                            arrayDeque = arrayDeque2;
                        }
                        i8 = 1;
                    } else {
                        str6 = str6;
                        HashMap map6 = map3;
                        arrayDeque = arrayDeque2;
                        zzamzVar = zzamzVar2;
                        i3 = i8;
                        if (eventType == 4) {
                            zzamsVar2.getClass();
                            zzamsVar2.zzf(zzams.zzc(xmlPullParserNewPullParser.getText()));
                        } else {
                            if (eventType == 3) {
                                if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                    zzams zzamsVar3 = (zzams) arrayDeque.peek();
                                    zzamsVar3.getClass();
                                    map = map6;
                                    zzamzVar2 = new zzamz(zzamsVar3, map, map4, map5);
                                } else {
                                    map = map6;
                                    zzamzVar2 = zzamzVar;
                                }
                                arrayDeque.pop();
                            }
                            i8 = i3;
                        }
                        map = map6;
                        zzamzVar2 = zzamzVar;
                        i8 = i3;
                    }
                } else {
                    str = str5;
                    str6 = str6;
                    map = map3;
                    arrayDeque = arrayDeque2;
                    zzamzVar = zzamzVar2;
                    i3 = i8;
                    if (eventType == 2) {
                        i8 = i3 + 1;
                    } else {
                        if (eventType == 3) {
                            i8 = i3 - 1;
                        }
                        zzamzVar2 = zzamzVar;
                        i8 = i3;
                    }
                    zzamzVar2 = zzamzVar;
                }
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
                map3 = map;
                arrayDeque2 = arrayDeque;
                str5 = str;
                str6 = str6;
            }
            zzamz zzamzVar3 = zzamzVar2;
            zzamzVar3.getClass();
            return zzamzVar3;
        } catch (IOException e8) {
            throw new IllegalStateException("Unexpected error when reading input.", e8);
        } catch (XmlPullParserException e9) {
            throw new IllegalStateException("Unable to decode source", e9);
        }
    }

    public zzamv() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.zzi = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }
}
