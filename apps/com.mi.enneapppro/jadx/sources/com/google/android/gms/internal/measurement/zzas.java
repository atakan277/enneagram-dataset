package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzas implements Iterable, zzao {
    private final String zza;

    public zzas(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzas) {
            return this.zza.equals(((zzas) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzar(this);
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        return sb.toString();
    }

    final /* synthetic */ String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        return this.zza;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0182  */
    /* JADX WARN: Code duplicated, block: B:104:0x018c  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:110:0x0204  */
    /* JADX WARN: Code duplicated, block: B:112:0x0215  */
    /* JADX WARN: Code duplicated, block: B:113:0x022f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0239  */
    /* JADX WARN: Code duplicated, block: B:117:0x0251  */
    /* JADX WARN: Code duplicated, block: B:119:0x0281  */
    /* JADX WARN: Code duplicated, block: B:121:0x0293  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:131:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:138:0x0318  */
    /* JADX WARN: Code duplicated, block: B:141:0x031f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0323 A[LOOP:0: B:142:0x0321->B:143:0x0323, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0337  */
    /* JADX WARN: Code duplicated, block: B:147:0x0349  */
    /* JADX WARN: Code duplicated, block: B:148:0x035d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0369  */
    /* JADX WARN: Code duplicated, block: B:152:0x0374  */
    /* JADX WARN: Code duplicated, block: B:155:0x0384  */
    /* JADX WARN: Code duplicated, block: B:156:0x0397  */
    /* JADX WARN: Code duplicated, block: B:159:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:160:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:162:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:164:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:167:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:168:0x040e  */
    /* JADX WARN: Code duplicated, block: B:169:0x041b  */
    /* JADX WARN: Code duplicated, block: B:171:0x042d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0443  */
    /* JADX WARN: Code duplicated, block: B:176:0x0457  */
    /* JADX WARN: Code duplicated, block: B:178:0x045b  */
    /* JADX WARN: Code duplicated, block: B:181:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:183:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:184:0x04db  */
    /* JADX WARN: Code duplicated, block: B:187:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:188:0x0512  */
    /* JADX WARN: Code duplicated, block: B:189:0x0516  */
    /* JADX WARN: Code duplicated, block: B:192:0x052a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0540  */
    /* JADX WARN: Code duplicated, block: B:196:0x0543  */
    /* JADX WARN: Code duplicated, block: B:199:0x055c  */
    /* JADX WARN: Code duplicated, block: B:200:0x055f  */
    /* JADX WARN: Code duplicated, block: B:202:0x0574  */
    /* JADX WARN: Code duplicated, block: B:205:0x0589  */
    /* JADX WARN: Code duplicated, block: B:208:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:209:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:211:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:213:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:214:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:222:0x0614  */
    /* JADX WARN: Code duplicated, block: B:224:0x0620  */
    /* JADX WARN: Code duplicated, block: B:227:0x062e A[LOOP:1: B:225:0x0628->B:227:0x062e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:230:0x064e  */
    /* JADX WARN: Code duplicated, block: B:232:0x0660  */
    /* JADX WARN: Code duplicated, block: B:233:0x0679  */
    /* JADX WARN: Code duplicated, block: B:245:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9 A[PHI: r4
      0x00b9: PHI (r4v82 java.lang.String) = 
      (r4v5 java.lang.String)
      (r4v6 java.lang.String)
      (r4v7 java.lang.String)
      (r4v9 java.lang.String)
      (r4v10 java.lang.String)
      (r4v11 java.lang.String)
      (r4v12 java.lang.String)
      (r4v13 java.lang.String)
      (r4v15 java.lang.String)
      (r4v16 java.lang.String)
      (r4v17 java.lang.String)
      (r4v18 java.lang.String)
      (r4v19 java.lang.String)
      (r4v20 java.lang.String)
      (r4v23 java.lang.String)
      (r4v83 java.lang.String)
     binds: [B:89:0x014e, B:86:0x0140, B:257:?, B:256:?, B:255:?, B:254:?, B:253:?, B:252:?, B:251:?, B:250:?, B:249:?, B:248:?, B:247:?, B:246:?, B:245:?, B:43:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:68:0x0105  */
    /* JADX WARN: Code duplicated, block: B:69:0x0108  */
    /* JADX WARN: Code duplicated, block: B:71:0x010e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0110  */
    /* JADX WARN: Code duplicated, block: B:74:0x0116  */
    /* JADX WARN: Code duplicated, block: B:75:0x0119  */
    /* JADX WARN: Code duplicated, block: B:77:0x011f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0121  */
    /* JADX WARN: Code duplicated, block: B:80:0x0127  */
    /* JADX WARN: Code duplicated, block: B:82:0x012c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0132  */
    /* JADX WARN: Code duplicated, block: B:85:0x013a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0142  */
    /* JADX WARN: Code duplicated, block: B:88:0x0148  */
    /* JADX WARN: Code duplicated, block: B:90:0x0150  */
    /* JADX WARN: Code duplicated, block: B:92:0x0157  */
    /* JADX WARN: Code duplicated, block: B:94:0x0161  */
    /* JADX WARN: Code duplicated, block: B:95:0x0166  */
    /* JADX WARN: Code duplicated, block: B:96:0x0169  */
    /* JADX WARN: Code duplicated, block: B:98:0x0175  */
    /* JADX WARN: Code duplicated, block: B:99:0x0177 A[PHI: r3 r4 r6
      0x0177: PHI (r3v63 java.lang.String) = (r3v2 java.lang.String), (r3v3 java.lang.String), (r3v64 java.lang.String) binds: [B:97:0x0173, B:95:0x0166, B:44:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r4v81 java.lang.String) = (r4v3 java.lang.String), (r4v4 java.lang.String), (r4v82 java.lang.String) binds: [B:97:0x0173, B:95:0x0166, B:44:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r6v37 java.lang.String) = (r6v1 java.lang.String), (r6v2 java.lang.String), (r6v38 java.lang.String) binds: [B:97:0x0173, B:95:0x0166, B:44:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzcA(String str, zzg zzgVar, List list) {
        String str2;
        String str3;
        String str4;
        String str5;
        byte b;
        String strZzc;
        String str6;
        String str7;
        int iZzi;
        zzas zzasVar;
        StringBuilder sb;
        int i;
        String str8;
        zzao zzaoVarZza;
        int i2;
        double dDoubleValue;
        double dDoubleValue2;
        double dZzi;
        String strZzc2;
        zzao zzaoVarZza2;
        String str9;
        String str10;
        int iIndexOf;
        zzas zzasVar2;
        String str11;
        double dDoubleValue3;
        double dZzi2;
        double dMin;
        double length;
        double dZzi3;
        double dMin2;
        String str12;
        ArrayList arrayList;
        String strZzc3;
        long jZzh;
        String[] strArrSplit;
        int length2;
        int i3;
        int i4;
        boolean zIsEmpty;
        String str13;
        zzg zzgVar2;
        int iZzi2;
        int length3;
        if (!"charAt".equals(str) && !"concat".equals(str) && !"hasOwnProperty".equals(str) && !"indexOf".equals(str) && !"lastIndexOf".equals(str) && !"match".equals(str) && !"replace".equals(str) && !"search".equals(str) && !"slice".equals(str) && !"split".equals(str) && !"substring".equals(str) && !"toLowerCase".equals(str) && !"toLocaleLowerCase".equals(str) && !InAppPurchaseConstants.METHOD_TO_STRING.equals(str) && !"toUpperCase".equals(str)) {
            str2 = "toLocaleUpperCase";
            if (!str2.equals(str)) {
                if (!"trim".equals(str)) {
                    throw new IllegalArgumentException(String.format("%s is not a String function", str));
                }
            }
            switch (str.hashCode()) {
                case -1789698943:
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    if (str.equals(str4)) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case -1776922004:
                    str3 = "charAt";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    if (str.equals(str5)) {
                        b = Ascii.SO;
                        str4 = r4;
                    } else {
                        str4 = r4;
                        b = -1;
                    }
                    break;
                case -1464939364:
                    str3 = "charAt";
                    if (str.equals("toLocaleLowerCase")) {
                        b = Ascii.FF;
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    }
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                    break;
                case -1361633751:
                    str3 = "charAt";
                    if (str.equals(str3)) {
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = 0;
                    } else {
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case -1354795244:
                    if (str.equals("concat")) {
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = 1;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case -1137582698:
                    if (str.equals("toLowerCase")) {
                        b = Ascii.CR;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        b = 7;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case -726908483:
                    if (str.equals(str2)) {
                        b = Ascii.VT;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        b = 4;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case -399551817:
                    if (str.equals("toUpperCase")) {
                        b = Ascii.SI;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case 3568674:
                    if (str.equals("trim")) {
                        b = Ascii.DLE;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case 103668165:
                    if (str.equals("match")) {
                        b = 5;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case 109526418:
                    if (str.equals("slice")) {
                        b = 8;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case 109648666:
                    if (str.equals("split")) {
                        b = 9;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case 530542161:
                    if (str.equals("substring")) {
                        b = 10;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case 1094496948:
                    if (str.equals("replace")) {
                        b = 6;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        b = 3;
                        str3 = "charAt";
                        str4 = r4;
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    } else {
                        str3 = "charAt";
                        str4 = "hasOwnProperty";
                        str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                        b = -1;
                    }
                    break;
                default:
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                    break;
            }
            strZzc = "undefined";
            str6 = str4;
            str7 = str3;
            switch (b) {
                case 0:
                    zzh.zzc(str7, 1, list);
                    if (list.isEmpty()) {
                        iZzi = 0;
                    } else {
                        iZzi = (int) zzh.zzi(zzgVar.zza((zzao) list.get(0)).zzd().doubleValue());
                    }
                    String str14 = this.zza;
                    return (iZzi >= 0 || iZzi >= str14.length()) ? zzao.zzm : new zzas(String.valueOf(str14.charAt(iZzi)));
                case 1:
                    zzasVar = this;
                    if (!list.isEmpty()) {
                        sb = new StringBuilder(zzasVar.zza);
                        for (i = 0; i < list.size(); i++) {
                            sb.append(zzgVar.zza((zzao) list.get(i)).zzc());
                        }
                        return new zzas(sb.toString());
                    }
                    return zzasVar;
                case 2:
                    zzh.zza(str6, 1, list);
                    str8 = this.zza;
                    zzaoVarZza = zzgVar.zza((zzao) list.get(0));
                    if ("length".equals(zzaoVarZza.zzc())) {
                        return zzaf.zzk;
                    }
                    double dDoubleValue4 = zzaoVarZza.zzd().doubleValue();
                    return (dDoubleValue4 == Math.floor(dDoubleValue4) || (i2 = (int) dDoubleValue4) < 0 || i2 >= str8.length()) ? zzaf.zzl : zzaf.zzk;
                case 3:
                    zzh.zzc("indexOf", 2, list);
                    String str15 = this.zza;
                    String strZzc4 = list.size() > 0 ? zzgVar.zza((zzao) list.get(0)).zzc() : "undefined";
                    if (list.size() < 2) {
                        dDoubleValue = 0.0d;
                    } else {
                        dDoubleValue = zzgVar.zza((zzao) list.get(1)).zzd().doubleValue();
                    }
                    return new zzah(Double.valueOf(str15.indexOf(strZzc4, (int) zzh.zzi(dDoubleValue))));
                case 4:
                    zzh.zzc("lastIndexOf", 2, list);
                    String str16 = this.zza;
                    String strZzc5 = list.size() > 0 ? zzgVar.zza((zzao) list.get(0)).zzc() : "undefined";
                    if (list.size() < 2) {
                        dDoubleValue2 = Double.NaN;
                    } else {
                        dDoubleValue2 = zzgVar.zza((zzao) list.get(1)).zzd().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue2)) {
                        dZzi = Double.POSITIVE_INFINITY;
                    } else {
                        dZzi = zzh.zzi(dDoubleValue2);
                    }
                    return new zzah(Double.valueOf(str16.lastIndexOf(strZzc5, (int) dZzi)));
                case 5:
                    zzh.zzc("match", 1, list);
                    String str17 = this.zza;
                    if (list.size() <= 0) {
                        strZzc2 = "";
                    } else {
                        strZzc2 = zzgVar.zza((zzao) list.get(0)).zzc();
                    }
                    Matcher matcher = Pattern.compile(strZzc2).matcher(str17);
                    return matcher.find() ? new zzae(Arrays.asList(new zzas(matcher.group()))) : zzao.zzg;
                case 6:
                    zzasVar = this;
                    zzh.zzc("replace", 2, list);
                    zzaoVarZza2 = zzao.zzf;
                    if (!list.isEmpty()) {
                        strZzc = zzgVar.zza((zzao) list.get(0)).zzc();
                        if (list.size() > 1) {
                            zzaoVarZza2 = zzgVar.zza((zzao) list.get(1));
                        }
                    }
                    str9 = strZzc;
                    str10 = zzasVar.zza;
                    iIndexOf = str10.indexOf(str9);
                    if (iIndexOf >= 0) {
                        if (zzaoVarZza2 instanceof zzai) {
                            zzaoVarZza2 = ((zzai) zzaoVarZza2).zza(zzgVar, Arrays.asList(new zzas(str9), new zzah(Double.valueOf(iIndexOf)), zzasVar));
                        }
                        String strSubstring = str10.substring(0, iIndexOf);
                        String strZzc6 = zzaoVarZza2.zzc();
                        String strSubstring2 = str10.substring(iIndexOf + str9.length());
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strSubstring).length() + String.valueOf(strZzc6).length() + String.valueOf(strSubstring2).length());
                        sb2.append(strSubstring);
                        sb2.append(strZzc6);
                        sb2.append(strSubstring2);
                        zzasVar2 = new zzas(sb2.toString());
                        return zzasVar2;
                    }
                    return zzasVar;
                case 7:
                    zzh.zzc("search", 1, list);
                    Matcher matcher2 = Pattern.compile(list.isEmpty() ? "undefined" : zzgVar.zza((zzao) list.get(0)).zzc()).matcher(this.zza);
                    return matcher2.find() ? new zzah(Double.valueOf(matcher2.start())) : new zzah(Double.valueOf(-1.0d));
                case 8:
                    zzh.zzc("slice", 2, list);
                    str11 = this.zza;
                    if (list.isEmpty()) {
                        dDoubleValue3 = 0.0d;
                    } else {
                        dDoubleValue3 = zzgVar.zza((zzao) list.get(0)).zzd().doubleValue();
                    }
                    dZzi2 = zzh.zzi(dDoubleValue3);
                    if (dZzi2 < 0.0d) {
                        dMin = Math.max(((double) str11.length()) + dZzi2, 0.0d);
                    } else {
                        dMin = Math.min(dZzi2, str11.length());
                    }
                    if (list.size() > 1) {
                        length = zzgVar.zza((zzao) list.get(1)).zzd().doubleValue();
                    } else {
                        length = str11.length();
                    }
                    dZzi3 = zzh.zzi(length);
                    if (dZzi3 < 0.0d) {
                        dMin2 = Math.max(((double) str11.length()) + dZzi3, 0.0d);
                    } else {
                        dMin2 = Math.min(dZzi3, str11.length());
                    }
                    int i5 = (int) dMin;
                    return new zzas(str11.substring(i5, Math.max(0, ((int) dMin2) - i5) + i5));
                case 9:
                    zzh.zzc("split", 2, list);
                    str12 = this.zza;
                    if (str12.length() == 0) {
                        return new zzae(Arrays.asList(this));
                    }
                    arrayList = new ArrayList();
                    if (list.isEmpty()) {
                        arrayList.add(this);
                    } else {
                        strZzc3 = zzgVar.zza((zzao) list.get(0)).zzc();
                        if (list.size() > 1) {
                            jZzh = zzh.zzh(zzgVar.zza((zzao) list.get(1)).zzd().doubleValue());
                        } else {
                            jZzh = 2147483647L;
                        }
                        if (jZzh == 0) {
                            return new zzae();
                        }
                        strArrSplit = str12.split(Pattern.quote(strZzc3), ((int) jZzh) + 1);
                        length2 = strArrSplit.length;
                        if (strZzc3.isEmpty() || length2 <= 0) {
                            i3 = length2;
                            i4 = 0;
                        } else {
                            zIsEmpty = strArrSplit[0].isEmpty();
                            i3 = length2 - 1;
                            if (!strArrSplit[i3].isEmpty()) {
                                i4 = zIsEmpty;
                                i3 = length2;
                                i4 = zIsEmpty;
                            }
                        }
                        i4 = zIsEmpty;
                        if (length2 > jZzh) {
                            i3--;
                        }
                        while (i4 < i3) {
                            arrayList.add(new zzas(strArrSplit[i4]));
                            i4++;
                        }
                    }
                    return new zzae(arrayList);
                case 10:
                    zzh.zzc("substring", 2, list);
                    str13 = this.zza;
                    if (list.isEmpty()) {
                        zzgVar2 = zzgVar;
                        iZzi2 = 0;
                    } else {
                        zzgVar2 = zzgVar;
                        iZzi2 = (int) zzh.zzi(zzgVar2.zza((zzao) list.get(0)).zzd().doubleValue());
                    }
                    if (list.size() > 1) {
                        length3 = (int) zzh.zzi(zzgVar2.zza((zzao) list.get(1)).zzd().doubleValue());
                    } else {
                        length3 = str13.length();
                    }
                    int iMin = Math.min(Math.max(iZzi2, 0), str13.length());
                    int iMin2 = Math.min(Math.max(length3, 0), str13.length());
                    zzasVar2 = new zzas(str13.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                    return zzasVar2;
                case 11:
                    zzh.zza(str2, 0, list);
                    return new zzas(this.zza.toUpperCase());
                case 12:
                    zzh.zza("toLocaleLowerCase", 0, list);
                    return new zzas(this.zza.toLowerCase());
                case 13:
                    zzh.zza("toLowerCase", 0, list);
                    return new zzas(this.zza.toLowerCase(Locale.ENGLISH));
                case 14:
                    zzasVar = this;
                    zzh.zza(str5, 0, list);
                    return zzasVar;
                case 15:
                    zzh.zza("toUpperCase", 0, list);
                    return new zzas(this.zza.toUpperCase(Locale.ENGLISH));
                case 16:
                    zzh.zza("toUpperCase", 0, list);
                    return new zzas(this.zza.trim());
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str2 = "toLocaleUpperCase";
        switch (str.hashCode()) {
            case -1789698943:
                str3 = "charAt";
                str4 = r4;
                str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                if (str.equals(str4)) {
                    b = 2;
                } else {
                    b = -1;
                }
                break;
            case -1776922004:
                str3 = "charAt";
                str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                if (str.equals(str5)) {
                    b = Ascii.SO;
                    str4 = r4;
                } else {
                    str4 = r4;
                    b = -1;
                }
                break;
            case -1464939364:
                str3 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    b = Ascii.FF;
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                }
                str4 = "hasOwnProperty";
                str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                b = -1;
                break;
            case -1361633751:
                str3 = "charAt";
                if (str.equals(str3)) {
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = 0;
                } else {
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = 1;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b = Ascii.CR;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    b = 7;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case -726908483:
                if (str.equals(str2)) {
                    b = Ascii.VT;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b = 4;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    b = Ascii.SI;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case 3568674:
                if (str.equals("trim")) {
                    b = Ascii.DLE;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case 103668165:
                if (str.equals("match")) {
                    b = 5;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b = 8;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case 109648666:
                if (str.equals("split")) {
                    b = 9;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b = 10;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b = 6;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b = 3;
                    str3 = "charAt";
                    str4 = r4;
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                } else {
                    str3 = "charAt";
                    str4 = "hasOwnProperty";
                    str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                    b = -1;
                }
                break;
            default:
                str3 = "charAt";
                str4 = "hasOwnProperty";
                str5 = InAppPurchaseConstants.METHOD_TO_STRING;
                b = -1;
                break;
        }
        strZzc = "undefined";
        str6 = str4;
        str7 = str3;
        switch (b) {
            case 0:
                zzh.zzc(str7, 1, list);
                if (list.isEmpty()) {
                    iZzi = (int) zzh.zzi(zzgVar.zza((zzao) list.get(0)).zzd().doubleValue());
                } else {
                    iZzi = 0;
                }
                String str18 = this.zza;
                if (iZzi >= 0) {
                }
                break;
            case 1:
                zzasVar = this;
                if (!list.isEmpty()) {
                    sb = new StringBuilder(zzasVar.zza);
                    while (i < list.size()) {
                        sb.append(zzgVar.zza((zzao) list.get(i)).zzc());
                    }
                    return new zzas(sb.toString());
                }
                return zzasVar;
            case 2:
                zzh.zza(str6, 1, list);
                str8 = this.zza;
                zzaoVarZza = zzgVar.zza((zzao) list.get(0));
                if ("length".equals(zzaoVarZza.zzc())) {
                    return zzaf.zzk;
                }
                double dDoubleValue5 = zzaoVarZza.zzd().doubleValue();
                if (dDoubleValue5 == Math.floor(dDoubleValue5)) {
                }
                break;
            case 3:
                zzh.zzc("indexOf", 2, list);
                String str19 = this.zza;
                String strZzc7 = list.size() > 0 ? zzgVar.zza((zzao) list.get(0)).zzc() : "undefined";
                if (list.size() < 2) {
                    dDoubleValue = 0.0d;
                } else {
                    dDoubleValue = zzgVar.zza((zzao) list.get(1)).zzd().doubleValue();
                }
                return new zzah(Double.valueOf(str19.indexOf(strZzc7, (int) zzh.zzi(dDoubleValue))));
            case 4:
                zzh.zzc("lastIndexOf", 2, list);
                String str110 = this.zza;
                String strZzc8 = list.size() > 0 ? zzgVar.zza((zzao) list.get(0)).zzc() : "undefined";
                if (list.size() < 2) {
                    dDoubleValue2 = Double.NaN;
                } else {
                    dDoubleValue2 = zzgVar.zza((zzao) list.get(1)).zzd().doubleValue();
                }
                if (Double.isNaN(dDoubleValue2)) {
                    dZzi = Double.POSITIVE_INFINITY;
                } else {
                    dZzi = zzh.zzi(dDoubleValue2);
                }
                return new zzah(Double.valueOf(str110.lastIndexOf(strZzc8, (int) dZzi)));
            case 5:
                zzh.zzc("match", 1, list);
                String str111 = this.zza;
                if (list.size() <= 0) {
                    strZzc2 = "";
                } else {
                    strZzc2 = zzgVar.zza((zzao) list.get(0)).zzc();
                }
                Matcher matcher3 = Pattern.compile(strZzc2).matcher(str111);
                if (matcher3.find()) {
                }
            case 6:
                zzasVar = this;
                zzh.zzc("replace", 2, list);
                zzaoVarZza2 = zzao.zzf;
                if (!list.isEmpty()) {
                    strZzc = zzgVar.zza((zzao) list.get(0)).zzc();
                    if (list.size() > 1) {
                        zzaoVarZza2 = zzgVar.zza((zzao) list.get(1));
                    }
                }
                str9 = strZzc;
                str10 = zzasVar.zza;
                iIndexOf = str10.indexOf(str9);
                if (iIndexOf >= 0) {
                    if (zzaoVarZza2 instanceof zzai) {
                        zzaoVarZza2 = ((zzai) zzaoVarZza2).zza(zzgVar, Arrays.asList(new zzas(str9), new zzah(Double.valueOf(iIndexOf)), zzasVar));
                    }
                    String strSubstring3 = str10.substring(0, iIndexOf);
                    String strZzc9 = zzaoVarZza2.zzc();
                    String strSubstring4 = str10.substring(iIndexOf + str9.length());
                    StringBuilder sb3 = new StringBuilder(String.valueOf(strSubstring3).length() + String.valueOf(strZzc9).length() + String.valueOf(strSubstring4).length());
                    sb3.append(strSubstring3);
                    sb3.append(strZzc9);
                    sb3.append(strSubstring4);
                    zzasVar2 = new zzas(sb3.toString());
                    return zzasVar2;
                }
                return zzasVar;
            case 7:
                zzh.zzc("search", 1, list);
                Matcher matcher4 = Pattern.compile(list.isEmpty() ? "undefined" : zzgVar.zza((zzao) list.get(0)).zzc()).matcher(this.zza);
                if (matcher4.find()) {
                }
            case 8:
                zzh.zzc("slice", 2, list);
                str11 = this.zza;
                if (list.isEmpty()) {
                    dDoubleValue3 = zzgVar.zza((zzao) list.get(0)).zzd().doubleValue();
                } else {
                    dDoubleValue3 = 0.0d;
                }
                dZzi2 = zzh.zzi(dDoubleValue3);
                if (dZzi2 < 0.0d) {
                    dMin = Math.max(((double) str11.length()) + dZzi2, 0.0d);
                } else {
                    dMin = Math.min(dZzi2, str11.length());
                }
                if (list.size() > 1) {
                    length = zzgVar.zza((zzao) list.get(1)).zzd().doubleValue();
                } else {
                    length = str11.length();
                }
                dZzi3 = zzh.zzi(length);
                if (dZzi3 < 0.0d) {
                    dMin2 = Math.max(((double) str11.length()) + dZzi3, 0.0d);
                } else {
                    dMin2 = Math.min(dZzi3, str11.length());
                }
                int i6 = (int) dMin;
                return new zzas(str11.substring(i6, Math.max(0, ((int) dMin2) - i6) + i6));
            case 9:
                zzh.zzc("split", 2, list);
                str12 = this.zza;
                if (str12.length() == 0) {
                    return new zzae(Arrays.asList(this));
                }
                arrayList = new ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    strZzc3 = zzgVar.zza((zzao) list.get(0)).zzc();
                    if (list.size() > 1) {
                        jZzh = zzh.zzh(zzgVar.zza((zzao) list.get(1)).zzd().doubleValue());
                    } else {
                        jZzh = 2147483647L;
                    }
                    if (jZzh == 0) {
                        return new zzae();
                    }
                    strArrSplit = str12.split(Pattern.quote(strZzc3), ((int) jZzh) + 1);
                    length2 = strArrSplit.length;
                    if (strZzc3.isEmpty()) {
                        i3 = length2;
                        i4 = 0;
                    } else {
                        i3 = length2;
                        i4 = 0;
                    }
                    i4 = zIsEmpty;
                    if (length2 > jZzh) {
                        i3--;
                    }
                    while (i4 < i3) {
                        arrayList.add(new zzas(strArrSplit[i4]));
                        i4++;
                    }
                }
                return new zzae(arrayList);
            case 10:
                zzh.zzc("substring", 2, list);
                str13 = this.zza;
                if (list.isEmpty()) {
                    zzgVar2 = zzgVar;
                    iZzi2 = (int) zzh.zzi(zzgVar2.zza((zzao) list.get(0)).zzd().doubleValue());
                } else {
                    zzgVar2 = zzgVar;
                    iZzi2 = 0;
                }
                if (list.size() > 1) {
                    length3 = (int) zzh.zzi(zzgVar2.zza((zzao) list.get(1)).zzd().doubleValue());
                } else {
                    length3 = str13.length();
                }
                int iMin3 = Math.min(Math.max(iZzi2, 0), str13.length());
                int iMin4 = Math.min(Math.max(length3, 0), str13.length());
                zzasVar2 = new zzas(str13.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
                return zzasVar2;
            case 11:
                zzh.zza(str2, 0, list);
                return new zzas(this.zza.toUpperCase());
            case 12:
                zzh.zza("toLocaleLowerCase", 0, list);
                return new zzas(this.zza.toLowerCase());
            case 13:
                zzh.zza("toLowerCase", 0, list);
                return new zzas(this.zza.toLowerCase(Locale.ENGLISH));
            case 14:
                zzasVar = this;
                zzh.zza(str5, 0, list);
                return zzasVar;
            case 15:
                zzh.zza("toUpperCase", 0, list);
                return new zzas(this.zza.toUpperCase(Locale.ENGLISH));
            case 16:
                zzh.zza("toUpperCase", 0, list);
                return new zzas(this.zza.trim());
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Double zzd() {
        String str = this.zza;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Boolean zze() {
        return Boolean.valueOf(!this.zza.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Iterator zzf() {
        return new zzaq(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzt() {
        return new zzas(this.zza);
    }
}
