package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzanc {
    private static final Pattern zza = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern zzb = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final zzfu zzc = new zzfu();
    private final StringBuilder zzd = new StringBuilder();

    static String zza(zzfu zzfuVar, StringBuilder sb) {
        zzc(zzfuVar);
        if (zzfuVar.zzb() == 0) {
            return null;
        }
        String strZzd = zzd(zzfuVar, sb);
        if (!"".equals(strZzd)) {
            return strZzd;
        }
        char cZzm = (char) zzfuVar.zzm();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cZzm);
        return sb2.toString();
    }

    static void zzc(zzfu zzfuVar) {
        while (true) {
            for (boolean z = true; zzfuVar.zzb() > 0 && z; z = false) {
                char c = (char) zzfuVar.zzM()[zzfuVar.zzd()];
                if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
                    zzfuVar.zzL(1);
                } else {
                    int iZzd = zzfuVar.zzd();
                    int iZze = zzfuVar.zze();
                    byte[] bArrZzM = zzfuVar.zzM();
                    if (iZzd + 2 <= iZze) {
                        int i = iZzd + 1;
                        if (bArrZzM[iZzd] == 47) {
                            int i2 = i + 1;
                            if (bArrZzM[i] == 42) {
                                while (true) {
                                    int i3 = i2 + 1;
                                    if (i3 >= iZze) {
                                        break;
                                    }
                                    if (((char) bArrZzM[i2]) == '*' && ((char) bArrZzM[i3]) == '/') {
                                        iZze = i3 + 1;
                                        i2 = iZze;
                                    } else {
                                        i2 = i3;
                                    }
                                }
                                zzfuVar.zzL(iZze - zzfuVar.zzd());
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }

    private static String zzd(zzfu zzfuVar, StringBuilder sb) {
        char c;
        sb.setLength(0);
        int iZzd = zzfuVar.zzd();
        int iZze = zzfuVar.zze();
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (iZzd < iZze && !z) {
                    c = (char) zzfuVar.zzM()[iZzd];
                    if ((c >= 'A' && c <= 'Z') || ((c >= 'a' && c <= 'z') || ((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                        break;
                    }
                    z = true;
                } else {
                    break loop0;
                }
            }
            sb.append(c);
            iZzd++;
        }
        zzfuVar.zzL(iZzd - zzfuVar.zzd());
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:104:0x0200  */
    /* JADX WARN: Code duplicated, block: B:106:0x0208  */
    /* JADX WARN: Code duplicated, block: B:107:0x020d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0215  */
    /* JADX WARN: Code duplicated, block: B:115:0x0228  */
    /* JADX WARN: Code duplicated, block: B:117:0x022e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0236  */
    /* JADX WARN: Code duplicated, block: B:121:0x023e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0243  */
    /* JADX WARN: Code duplicated, block: B:124:0x024b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0250  */
    /* JADX WARN: Code duplicated, block: B:127:0x0258  */
    /* JADX WARN: Code duplicated, block: B:129:0x0260  */
    /* JADX WARN: Code duplicated, block: B:130:0x0265  */
    /* JADX WARN: Code duplicated, block: B:132:0x026d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0275  */
    /* JADX WARN: Code duplicated, block: B:135:0x027a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0282  */
    /* JADX WARN: Code duplicated, block: B:139:0x0292  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:144:0x02be  */
    /* JADX WARN: Code duplicated, block: B:150:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:152:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:155:0x02df  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x02e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:163:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:164:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:176:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0044  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ea  */
    /* JADX WARN: Instruction removed from duplicated block: B:139:0x0292, please report this as an issue */
    public final List zzb(zzfu zzfuVar) {
        String strTrim;
        String string;
        Matcher matcher;
        String strGroup;
        int iHashCode;
        byte b;
        boolean z;
        int i = 0;
        this.zzd.setLength(0);
        int iZzd = zzfuVar.zzd();
        while (!TextUtils.isEmpty(zzfuVar.zzy(zzfxs.zzc))) {
        }
        this.zzc.zzI(zzfuVar.zzM(), zzfuVar.zzd());
        this.zzc.zzK(iZzd);
        ArrayList arrayList = new ArrayList();
        while (true) {
            zzfu zzfuVar2 = this.zzc;
            StringBuilder sb = this.zzd;
            zzc(zzfuVar2);
            if (zzfuVar2.zzb() >= 5 && "::cue".equals(zzfuVar2.zzA(5, zzfxs.zzc))) {
                int iZzd2 = zzfuVar2.zzd();
                String strZza = zza(zzfuVar2, sb);
                if (strZza == null) {
                    strTrim = null;
                } else if ("{".equals(strZza)) {
                    zzfuVar2.zzK(iZzd2);
                    strTrim = "";
                } else {
                    if ("(".equals(strZza)) {
                        int iZzd3 = zzfuVar2.zzd();
                        int iZze = zzfuVar2.zze();
                        boolean z2 = false;
                        while (iZzd3 < iZze && !z2) {
                            int i2 = iZzd3 + 1;
                            z2 = ((char) zzfuVar2.zzM()[iZzd3]) == ')';
                            iZzd3 = i2;
                        }
                        strTrim = zzfuVar2.zzA((iZzd3 - 1) - zzfuVar2.zzd(), zzfxs.zzc).trim();
                    } else {
                        strTrim = null;
                    }
                    if (!")".equals(zza(zzfuVar2, sb))) {
                        strTrim = null;
                    }
                }
            } else {
                strTrim = null;
            }
            if (strTrim == null || !"{".equals(zza(this.zzc, this.zzd))) {
                break;
            }
            zzand zzandVar = new zzand();
            if (!"".equals(strTrim)) {
                int iIndexOf = strTrim.indexOf(91);
                if (iIndexOf != -1) {
                    Matcher matcher2 = zza.matcher(strTrim.substring(iIndexOf));
                    if (matcher2.matches()) {
                        String strGroup2 = matcher2.group(1);
                        strGroup2.getClass();
                        zzandVar.zzv(strGroup2);
                    }
                    strTrim = strTrim.substring(i, iIndexOf);
                }
                int i3 = zzgd.zza;
                String[] strArrSplit = strTrim.split("\\.", -1);
                String str = strArrSplit[i];
                int iIndexOf2 = str.indexOf(35);
                if (iIndexOf2 != -1) {
                    zzandVar.zzu(str.substring(i, iIndexOf2));
                    zzandVar.zzt(str.substring(iIndexOf2 + 1));
                } else {
                    zzandVar.zzu(str);
                }
                int length = strArrSplit.length;
                if (length > 1) {
                    zzandVar.zzs((String[]) Arrays.copyOfRange(strArrSplit, 1, length));
                }
            }
            boolean z3 = false;
            String strZza2 = null;
            while (!z3) {
                zzfu zzfuVar3 = this.zzc;
                StringBuilder sb2 = this.zzd;
                int iZzd4 = zzfuVar3.zzd();
                strZza2 = zza(zzfuVar3, sb2);
                z3 = strZza2 == null || "}".equals(strZza2);
                if (!z3) {
                    this.zzc.zzK(iZzd4);
                    zzfu zzfuVar4 = this.zzc;
                    StringBuilder sb3 = this.zzd;
                    zzc(zzfuVar4);
                    String strZzd = zzd(zzfuVar4, sb3);
                    if (!"".equals(strZzd) && ":".equals(zza(zzfuVar4, sb3))) {
                        zzc(zzfuVar4);
                        StringBuilder sb4 = new StringBuilder();
                        boolean z4 = false;
                        while (true) {
                            if (z4) {
                                string = sb4.toString();
                                break;
                            }
                            int iZzd5 = zzfuVar4.zzd();
                            String strZza3 = zza(zzfuVar4, sb3);
                            if (strZza3 == null) {
                                string = null;
                                break;
                            }
                            if ("}".equals(strZza3) || ";".equals(strZza3)) {
                                zzfuVar4.zzK(iZzd5);
                                z4 = true;
                            } else {
                                sb4.append(strZza3);
                            }
                        }
                        if (string != null && !"".equals(string)) {
                            int iZzd6 = zzfuVar4.zzd();
                            String strZza4 = zza(zzfuVar4, sb3);
                            if (";".equals(strZza4)) {
                                if (TypedValues.Custom.S_COLOR.equals(strZzd)) {
                                    zzandVar.zzk(zzet.zza(string));
                                } else if ("background-color".equals(strZzd)) {
                                    zzandVar.zzh(zzet.zza(string));
                                } else if ("ruby-position".equals(strZzd)) {
                                    if ("over".equals(string)) {
                                        zzandVar.zzp(1);
                                    } else if ("under".equals(string)) {
                                        zzandVar.zzp(2);
                                    }
                                } else if ("text-combine-upright".equals(strZzd)) {
                                    if ("all".equals(string)) {
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                    zzandVar.zzj(z);
                                } else if ("text-decoration".equals(strZzd)) {
                                    if ("underline".equals(string)) {
                                        zzandVar.zzq(true);
                                    }
                                } else if ("font-family".equals(strZzd)) {
                                    zzandVar.zzl(string);
                                } else if ("font-weight".equals(strZzd)) {
                                    if ("bold".equals(string)) {
                                        zzandVar.zzi(true);
                                    }
                                } else if ("font-style".equals(strZzd)) {
                                    if ("italic".equals(string)) {
                                        zzandVar.zzo(true);
                                    }
                                } else if ("font-size".equals(strZzd)) {
                                    matcher = zzb.matcher(zzfxm.zza(string));
                                    if (matcher.matches()) {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        iHashCode = strGroup.hashCode();
                                        if (iHashCode != 37) {
                                            if (iHashCode != 3240) {
                                                if (iHashCode != 3592) {
                                                    b = -1;
                                                } else {
                                                    b = 0;
                                                }
                                            } else if (strGroup.equals("em")) {
                                                b = 1;
                                            } else {
                                                b = -1;
                                            }
                                        } else if (strGroup.equals("%")) {
                                            b = 2;
                                        } else {
                                            b = -1;
                                        }
                                        if (b != 0) {
                                            zzandVar.zzn(1);
                                        } else if (b != 1) {
                                            zzandVar.zzn(2);
                                        } else {
                                            if (b == 2) {
                                                throw new IllegalStateException();
                                            }
                                            zzandVar.zzn(3);
                                        }
                                        String strGroup3 = matcher.group(1);
                                        strGroup3.getClass();
                                        zzandVar.zzm(Float.parseFloat(strGroup3));
                                    } else {
                                        zzfk.zzf("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                    }
                                } else {
                                    continue;
                                }
                            } else if ("}".equals(strZza4)) {
                                zzfuVar4.zzK(iZzd6);
                                if (TypedValues.Custom.S_COLOR.equals(strZzd)) {
                                    zzandVar.zzk(zzet.zza(string));
                                } else if ("background-color".equals(strZzd)) {
                                    zzandVar.zzh(zzet.zza(string));
                                } else if ("ruby-position".equals(strZzd)) {
                                    if ("over".equals(string)) {
                                        zzandVar.zzp(1);
                                    } else if ("under".equals(string)) {
                                        zzandVar.zzp(2);
                                    }
                                } else if ("text-combine-upright".equals(strZzd)) {
                                    if ("all".equals(string) || string.startsWith("digits")) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    zzandVar.zzj(z);
                                } else if ("text-decoration".equals(strZzd)) {
                                    if ("underline".equals(string)) {
                                        zzandVar.zzq(true);
                                    }
                                } else if ("font-family".equals(strZzd)) {
                                    zzandVar.zzl(string);
                                } else if ("font-weight".equals(strZzd)) {
                                    if ("bold".equals(string)) {
                                        zzandVar.zzi(true);
                                    }
                                } else if ("font-style".equals(strZzd)) {
                                    if ("italic".equals(string)) {
                                        zzandVar.zzo(true);
                                    }
                                } else if ("font-size".equals(strZzd)) {
                                    matcher = zzb.matcher(zzfxm.zza(string));
                                    if (matcher.matches()) {
                                        zzfk.zzf("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                    } else {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        iHashCode = strGroup.hashCode();
                                        if (iHashCode != 37) {
                                            if (iHashCode != 3240) {
                                                if (iHashCode != 3592 && strGroup.equals("px")) {
                                                    b = 0;
                                                } else {
                                                    b = -1;
                                                }
                                            } else if (strGroup.equals("em")) {
                                                b = 1;
                                            } else {
                                                b = -1;
                                            }
                                        } else if (strGroup.equals("%")) {
                                            b = 2;
                                        } else {
                                            b = -1;
                                        }
                                        if (b != 0) {
                                            zzandVar.zzn(1);
                                        } else if (b != 1) {
                                            zzandVar.zzn(2);
                                        } else {
                                            if (b == 2) {
                                                throw new IllegalStateException();
                                            }
                                            zzandVar.zzn(3);
                                        }
                                        String strGroup4 = matcher.group(1);
                                        strGroup4.getClass();
                                        zzandVar.zzm(Float.parseFloat(strGroup4));
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
            if ("}".equals(strZza2)) {
                arrayList.add(zzandVar);
            }
            i = 0;
        }
        return arrayList;
    }
}
