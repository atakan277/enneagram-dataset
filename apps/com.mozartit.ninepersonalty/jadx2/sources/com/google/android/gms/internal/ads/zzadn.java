package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.common.base.Ascii;
import com.google.common.net.HttpHeaders;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzadn implements zzaea {
    private static final int[] zzb = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20};
    private static final zzadm zzc = new zzadm(new zzadl() { // from class: com.google.android.gms.internal.ads.zzadj
        @Override // com.google.android.gms.internal.ads.zzadl
        public final Constructor zza() {
            if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(zzadu.class).getConstructor(Integer.TYPE);
            }
            return null;
        }
    });
    private static final zzadm zzd = new zzadm(new zzadl() { // from class: com.google.android.gms.internal.ads.zzadk
        @Override // com.google.android.gms.internal.ads.zzadl
        public final Constructor zza() {
            return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(zzadu.class).getConstructor(new Class[0]);
        }
    });
    private zzgbc zze;
    private final zzalt zzf = new zzalo();

    /* JADX WARN: Code duplicated, block: B:107:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:134:0x01f1  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzaea
    public final synchronized zzadu[] zza(Uri uri, Map map) {
        byte b;
        int i;
        int i2;
        zzadu[] zzaduVarArr;
        ArrayList arrayList = new ArrayList(20);
        List list = (List) map.get(HttpHeaders.CONTENT_TYPE);
        String str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
        if (str != null) {
            String strZze = zzcg.zze(str);
            switch (strZze.hashCode()) {
                case -2123537834:
                    if (strZze.equals("audio/eac3-joc")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case -1662384011:
                    if (strZze.equals("video/mp2p")) {
                        b = Ascii.DC4;
                    } else {
                        b = -1;
                    }
                    break;
                case -1662384007:
                    if (strZze.equals("video/mp2t")) {
                        b = Ascii.NAK;
                    } else {
                        b = -1;
                    }
                    break;
                case -1662095187:
                    if (strZze.equals("video/webm")) {
                        b = Ascii.FF;
                    } else {
                        b = -1;
                    }
                    break;
                case -1606874997:
                    if (strZze.equals("audio/amr-wb")) {
                        b = 6;
                    } else {
                        b = -1;
                    }
                    break;
                case -1487464690:
                    if (strZze.equals("image/heif")) {
                        b = Ascii.GS;
                    } else {
                        b = -1;
                    }
                    break;
                case -1487394660:
                    if (strZze.equals("image/jpeg")) {
                        b = Ascii.CAN;
                    } else {
                        b = -1;
                    }
                    break;
                case -1487018032:
                    if (strZze.equals("image/webp")) {
                        b = Ascii.ESC;
                    } else {
                        b = -1;
                    }
                    break;
                case -1248337486:
                    if (strZze.equals("application/mp4")) {
                        b = Ascii.DC2;
                    } else {
                        b = -1;
                    }
                    break;
                case -1079884372:
                    if (strZze.equals("video/x-msvideo")) {
                        b = Ascii.EM;
                    } else {
                        b = -1;
                    }
                    break;
                case -1004728940:
                    if (strZze.equals("text/vtt")) {
                        b = Ascii.ETB;
                    } else {
                        b = -1;
                    }
                    break;
                case -879272239:
                    if (strZze.equals("image/bmp")) {
                        b = Ascii.FS;
                    } else {
                        b = -1;
                    }
                    break;
                case -879258763:
                    if (strZze.equals("image/png")) {
                        b = Ascii.SUB;
                    } else {
                        b = -1;
                    }
                    break;
                case -387023398:
                    if (strZze.equals("audio/x-matroska")) {
                        b = Ascii.VT;
                    } else {
                        b = -1;
                    }
                    break;
                case -43467528:
                    if (strZze.equals("application/webm")) {
                        b = Ascii.SO;
                    } else {
                        b = -1;
                    }
                    break;
                case 13915911:
                    if (strZze.equals("video/x-flv")) {
                        b = 8;
                    } else {
                        b = -1;
                    }
                    break;
                case 187078296:
                    if (strZze.equals("audio/ac3")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    break;
                case 187078297:
                    if (strZze.equals("audio/ac4")) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                    break;
                case 187078669:
                    if (strZze.equals("audio/amr")) {
                        b = 4;
                    } else {
                        b = -1;
                    }
                    break;
                case 187090232:
                    if (strZze.equals("audio/mp4")) {
                        b = 17;
                    } else {
                        b = -1;
                    }
                    break;
                case 187091926:
                    if (strZze.equals("audio/ogg")) {
                        b = 19;
                    } else {
                        b = -1;
                    }
                    break;
                case 187099443:
                    if (strZze.equals("audio/wav")) {
                        b = Ascii.SYN;
                    } else {
                        b = -1;
                    }
                    break;
                case 1331848029:
                    if (strZze.equals("video/mp4")) {
                        b = Ascii.DLE;
                    } else {
                        b = -1;
                    }
                    break;
                case 1503095341:
                    if (strZze.equals("audio/3gpp")) {
                        b = 5;
                    } else {
                        b = -1;
                    }
                    break;
                case 1504578661:
                    if (strZze.equals("audio/eac3")) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                    break;
                case 1504619009:
                    if (strZze.equals("audio/flac")) {
                        b = 7;
                    } else {
                        b = -1;
                    }
                    break;
                case 1504824762:
                    if (strZze.equals("audio/midi")) {
                        b = 9;
                    } else {
                        b = -1;
                    }
                    break;
                case 1504831518:
                    if (strZze.equals("audio/mpeg")) {
                        b = Ascii.SI;
                    } else {
                        b = -1;
                    }
                    break;
                case 1505118770:
                    if (strZze.equals("audio/webm")) {
                        b = Ascii.CR;
                    } else {
                        b = -1;
                    }
                    break;
                case 2039520277:
                    if (strZze.equals("video/x-matroska")) {
                        b = 10;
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
                case 1:
                case 2:
                    i = 0;
                    break;
                case 3:
                    i = 1;
                    break;
                case 4:
                case 5:
                case 6:
                    i = 3;
                    break;
                case 7:
                    i = 4;
                    break;
                case 8:
                    i = 5;
                    break;
                case 9:
                    i = 15;
                    break;
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    i = 6;
                    break;
                case 15:
                    i = 7;
                    break;
                case 16:
                case 17:
                case 18:
                    i = 8;
                    break;
                case 19:
                    i = 9;
                    break;
                case 20:
                    i = 10;
                    break;
                case 21:
                    i = 11;
                    break;
                case 22:
                    i = 12;
                    break;
                case 23:
                    i = 13;
                    break;
                case 24:
                    i = 14;
                    break;
                case 25:
                    i = 16;
                    break;
                case 26:
                    i = 17;
                    break;
                case 27:
                    i = 18;
                    break;
                case 28:
                    i = 19;
                    break;
                case 29:
                    i = 20;
                    break;
                default:
                    i = -1;
                    break;
            }
        } else {
            i = -1;
        }
        if (i != -1) {
            zzb(i, arrayList);
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            i2 = -1;
        } else if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            i2 = 0;
        } else if (lastPathSegment.endsWith(".ac4")) {
            i2 = 1;
        } else if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            i2 = 2;
        } else if (lastPathSegment.endsWith(".amr")) {
            i2 = 3;
        } else if (lastPathSegment.endsWith(".flac")) {
            i2 = 4;
        } else if (lastPathSegment.endsWith(".flv")) {
            i2 = 5;
        } else if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            i2 = 15;
        } else if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            i2 = 6;
        } else if (lastPathSegment.endsWith(".mp3")) {
            i2 = 7;
        } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            i2 = 8;
        } else if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            i2 = 9;
        } else if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            i2 = 10;
        } else if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            i2 = 11;
        } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            i2 = 12;
        } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            i2 = 13;
        } else if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            i2 = 14;
        } else if (lastPathSegment.endsWith(".avi")) {
            i2 = 16;
        } else if (lastPathSegment.endsWith(".png")) {
            i2 = 17;
        } else if (lastPathSegment.endsWith(".webp")) {
            i2 = 18;
        } else if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            i2 = 19;
        } else if (lastPathSegment.endsWith(".heic")) {
            i2 = 20;
        } else {
            i2 = -1;
        }
        if (i2 != -1 && i2 != i) {
            zzb(i2, arrayList);
        }
        int[] iArr = zzb;
        for (int i3 = 0; i3 < 20; i3++) {
            int i4 = iArr[i3];
            if (i4 != i && i4 != i2) {
                zzb(i4, arrayList);
            }
        }
        zzaduVarArr = new zzadu[arrayList.size()];
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            zzaduVarArr[i5] = (zzadu) arrayList.get(i5);
        }
        return zzaduVarArr;
    }

    private final void zzb(int i, List list) {
        switch (i) {
            case 0:
                list.add(new zzanr());
                break;
            case 1:
                list.add(new zzanu());
                break;
            case 2:
                list.add(new zzanx(0));
                break;
            case 3:
                list.add(new zzafi(0));
                break;
            case 4:
                zzadu zzaduVarZza = zzc.zza(0);
                if (zzaduVarZza == null) {
                    list.add(new zzaga(0));
                } else {
                    list.add(zzaduVarZza);
                }
                break;
            case 5:
                list.add(new zzagd());
                break;
            case 6:
                list.add(new zzaiy(this.zzf, 2));
                break;
            case 7:
                list.add(new zzajg(0));
                break;
            case 8:
                list.add(new zzakd(this.zzf, 32));
                list.add(new zzakj(this.zzf, 16));
                break;
            case 9:
                list.add(new zzala());
                break;
            case 10:
                list.add(new zzapa());
                break;
            case 11:
                if (this.zze == null) {
                    this.zze = zzgbc.zzm();
                }
                list.add(new zzapk(1, 1, this.zzf, new zzgb(0L), new zzanz(0, this.zze), 112800));
                break;
            case 12:
                list.add(new zzapw());
                break;
            case 14:
                list.add(new zzagj(0));
                break;
            case 15:
                zzadu zzaduVarZza2 = zzd.zza(new Object[0]);
                if (zzaduVarZza2 != null) {
                    list.add(zzaduVarZza2);
                }
                break;
            case 16:
                list.add(new zzafn(1, this.zzf));
                break;
            case 17:
                list.add(new zzall());
                break;
            case 18:
                list.add(new zzaqb());
                break;
            case 19:
                list.add(new zzafu());
                break;
            case 20:
                list.add(new zzagi());
                break;
        }
    }
}
