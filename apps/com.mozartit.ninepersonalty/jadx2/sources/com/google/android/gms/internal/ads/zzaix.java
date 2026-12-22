package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzaix {
    public byte[] zzN;
    public zzafb zzT;
    public boolean zzU;
    public zzafa zzW;
    public int zzX;
    private int zzY;
    public String zza;
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public boolean zzg;
    public byte[] zzh;
    public zzaez zzi;
    public byte[] zzj;
    public zzae zzk;
    public int zzl = -1;
    public int zzm = -1;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = -1;
    public int zzq = 0;
    public int zzr = -1;
    public float zzs = 0.0f;
    public float zzt = 0.0f;
    public float zzu = 0.0f;
    public byte[] zzv = null;
    public int zzw = -1;
    public boolean zzx = false;
    public int zzy = -1;
    public int zzz = -1;
    public int zzA = -1;
    public int zzB = 1000;
    public int zzC = 200;
    public float zzD = -1.0f;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public float zzM = -1.0f;
    public int zzO = 1;
    public int zzP = -1;
    public int zzQ = 8000;
    public long zzR = 0;
    public long zzS = 0;
    public boolean zzV = true;
    private String zzZ = "eng";

    protected zzaix() {
    }

    private static Pair zzf(zzfu zzfuVar) throws zzch {
        try {
            zzfuVar.zzL(16);
            long jZzs = zzfuVar.zzs();
            if (jZzs == 1482049860) {
                return new Pair("video/divx", null);
            }
            if (jZzs == 859189832) {
                return new Pair("video/3gpp", null);
            }
            if (jZzs != 826496599) {
                zzfk.zzf("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair("video/x-unknown", null);
            }
            int iZzd = zzfuVar.zzd() + 20;
            byte[] bArrZzM = zzfuVar.zzM();
            while (true) {
                int length = bArrZzM.length;
                if (iZzd >= length - 4) {
                    throw zzch.zza("Failed to find FourCC VC1 initialization data", null);
                }
                int i = iZzd + 1;
                if (bArrZzM[iZzd] == 0 && bArrZzM[i] == 0 && bArrZzM[iZzd + 2] == 1 && bArrZzM[iZzd + 3] == 15) {
                    return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrZzM, iZzd, length)));
                }
                iZzd = i;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzch.zza("Error parsing FourCC private data", null);
        }
    }

    private static List zzg(byte[] bArr) throws zzch {
        int i;
        int i2;
        try {
            if (bArr[0] != 2) {
                throw zzch.zza("Error parsing vorbis codec private", null);
            }
            int i3 = 1;
            int i4 = 0;
            while (true) {
                int i5 = bArr[i3];
                i3++;
                i = i5 & 255;
                if (i != 255) {
                    break;
                }
                i4 += 255;
            }
            int i6 = i4 + i;
            int i7 = 0;
            while (true) {
                int i8 = bArr[i3];
                i3++;
                i2 = i8 & 255;
                if (i2 != 255) {
                    break;
                }
                i7 += 255;
            }
            int i9 = i7 + i2;
            if (bArr[i3] != 1) {
                throw zzch.zza("Error parsing vorbis codec private", null);
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, i3, bArr2, 0, i6);
            int i10 = i3 + i6;
            if (bArr[i10] != 3) {
                throw zzch.zza("Error parsing vorbis codec private", null);
            }
            int i11 = i10 + i9;
            if (bArr[i11] != 5) {
                throw zzch.zza("Error parsing vorbis codec private", null);
            }
            int length = bArr.length - i11;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i11, bArr3, 0, length);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzch.zza("Error parsing vorbis codec private", null);
        }
    }

    private static boolean zzh(zzfu zzfuVar) throws zzch {
        try {
            int iZzk = zzfuVar.zzk();
            if (iZzk == 1) {
                return true;
            }
            if (iZzk == 65534) {
                zzfuVar.zzK(24);
                if (zzfuVar.zzt() == zzaiy.zzf.getMostSignificantBits() && zzfuVar.zzt() == zzaiy.zzf.getLeastSignificantBits()) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzch.zza("Error parsing MS/ACM codec private", null);
        }
    }

    @EnsuresNonNull({"codecPrivate"})
    private final byte[] zzi(String str) throws zzch {
        byte[] bArr = this.zzj;
        if (bArr != null) {
            return bArr;
        }
        throw zzch.zza("Missing CodecPrivate for codec ".concat(String.valueOf(str)), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x0195  */
    /* JADX WARN: Code duplicated, block: B:132:0x0253 A[PHI: r10
      0x0253: PHI (r10v8 int) = (r10v2 int), (r10v3 int), (r10v4 int), (r10v5 int), (r10v6 int), (r10v0 int) binds: [B:136:0x026f, B:130:0x023a, B:127:0x021c, B:125:0x0217, B:123:0x0212, B:116:0x01ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:174:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:179:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:180:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:183:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:184:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:186:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:188:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:190:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:193:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:197:0x0404  */
    /* JADX WARN: Code duplicated, block: B:200:0x0414  */
    /* JADX WARN: Code duplicated, block: B:203:0x041a  */
    /* JADX WARN: Code duplicated, block: B:205:0x0420  */
    /* JADX WARN: Code duplicated, block: B:225:0x04db  */
    /* JADX WARN: Code duplicated, block: B:227:0x0502  */
    /* JADX WARN: Code duplicated, block: B:230:0x0507  */
    /* JADX WARN: Code duplicated, block: B:235:0x0527  */
    /* JADX WARN: Code duplicated, block: B:254:0x0573  */
    /* JADX WARN: Code duplicated, block: B:256:0x0593  */
    /* JADX WARN: Code duplicated, block: B:258:0x0599  */
    /* JADX WARN: Code duplicated, block: B:274:0x05cd  */
    @EnsuresNonNull({"this.output"})
    @RequiresNonNull({"codecId"})
    public final void zze(zzadx zzadxVar, int i) throws zzch {
        byte b;
        List listSingletonList;
        List listZzg;
        String str;
        String str2;
        int i2;
        String str3;
        int i3;
        zzal zzalVar;
        int i4;
        float f;
        zzt zztVarZzg;
        byte[] bArr;
        int i5;
        int i6;
        int i7;
        zzado zzadoVarZza;
        String str4 = this.zzb;
        int i8 = 1;
        int iZzl = 4;
        int i9 = 0;
        int iIntValue = -1;
        switch (str4) {
            case "V_MPEG4/ISO/AP":
                b = 6;
                break;
            case "V_MPEG4/ISO/SP":
                b = 4;
                break;
            case "A_MS/ACM":
                b = Ascii.ETB;
                break;
            case "A_TRUEHD":
                b = Ascii.DC2;
                break;
            case "A_VORBIS":
                b = Ascii.VT;
                break;
            case "A_MPEG/L2":
                b = Ascii.SO;
                break;
            case "A_MPEG/L3":
                b = Ascii.SI;
                break;
            case "V_MS/VFW/FOURCC":
                b = 9;
                break;
            case "S_DVBSUB":
                b = 32;
                break;
            case "V_MPEG4/ISO/ASP":
                b = 5;
                break;
            case "V_MPEG4/ISO/AVC":
                b = 7;
                break;
            case "S_VOBSUB":
                b = Ascii.RS;
                break;
            case "A_DTS/LOSSLESS":
                b = Ascii.NAK;
                break;
            case "A_AAC":
                b = Ascii.CR;
                break;
            case "A_AC3":
                b = Ascii.DLE;
                break;
            case "A_DTS":
                b = 19;
                break;
            case "V_AV1":
                b = 2;
                break;
            case "V_VP8":
                b = 0;
                break;
            case "V_VP9":
                b = 1;
                break;
            case "S_HDMV/PGS":
                b = Ascii.US;
                break;
            case "V_THEORA":
                b = 10;
                break;
            case "A_DTS/EXPRESS":
                b = Ascii.DC4;
                break;
            case "A_PCM/FLOAT/IEEE":
                b = Ascii.SUB;
                break;
            case "A_PCM/INT/BIG":
                b = Ascii.EM;
                break;
            case "A_PCM/INT/LIT":
                b = Ascii.CAN;
                break;
            case "S_TEXT/ASS":
                b = Ascii.FS;
                break;
            case "V_MPEGH/ISO/HEVC":
                b = 8;
                break;
            case "S_TEXT/WEBVTT":
                b = Ascii.GS;
                break;
            case "S_TEXT/UTF8":
                b = Ascii.ESC;
                break;
            case "V_MPEG2":
                b = 3;
                break;
            case "A_EAC3":
                b = 17;
                break;
            case "A_FLAC":
                b = Ascii.SYN;
                break;
            case "A_OPUS":
                b = Ascii.FF;
                break;
            default:
                b = -1;
                break;
        }
        String str5 = "audio/raw";
        switch (b) {
            case 0:
                str5 = "video/x-vnd.on2.vp8";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null && (zzadoVarZza = zzado.zza(new zzfu(this.zzN))) != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i10 = (z ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                } else if (zzcg.zzh(str3)) {
                    if (this.zzq == 0) {
                        i6 = this.zzo;
                        if (i6 == -1) {
                            i6 = this.zzl;
                        }
                        this.zzo = i6;
                        i7 = this.zzp;
                        if (i7 == -1) {
                            i7 = this.zzm;
                        }
                        this.zzp = i7;
                    }
                    i4 = this.zzo;
                    if (i4 != -1 || (i5 = this.zzp) == -1) {
                        f = -1.0f;
                    } else {
                        f = (this.zzm * i4) / (this.zzl * i5);
                    }
                    if (this.zzx) {
                        if (this.zzD != -1.0f || this.zzE == -1.0f || this.zzF == -1.0f || this.zzG == -1.0f || this.zzH == -1.0f || this.zzI == -1.0f || this.zzJ == -1.0f || this.zzK == -1.0f || this.zzL == -1.0f || this.zzM == -1.0f) {
                            bArr = null;
                        } else {
                            bArr = new byte[25];
                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferOrder.put((byte) 0);
                            byteBufferOrder.putShort((short) ((this.zzD * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) (this.zzL + 0.5f));
                            byteBufferOrder.putShort((short) (this.zzM + 0.5f));
                            byteBufferOrder.putShort((short) this.zzB);
                            byteBufferOrder.putShort((short) this.zzC);
                        }
                        zzr zzrVar = new zzr();
                        zzrVar.zzc(this.zzy);
                        zzrVar.zzb(this.zzA);
                        zzrVar.zzd(this.zzz);
                        zzrVar.zze(bArr);
                        zzrVar.zzf(this.zzn);
                        zzrVar.zza(this.zzn);
                        zztVarZzg = zzrVar.zzg();
                    } else {
                        zztVarZzg = null;
                    }
                    if (this.zza != null && zzaiy.zzg.containsKey(this.zza)) {
                        iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                    }
                    if (this.zzr == 0 || Float.compare(this.zzs, 0.0f) != 0 || Float.compare(this.zzt, 0.0f) != 0) {
                        i9 = iIntValue;
                    } else if (Float.compare(this.zzu, 0.0f) != 0) {
                        if (Float.compare(this.zzu, 90.0f) == 0) {
                            i9 = 90;
                        } else if (Float.compare(this.zzu, -180.0f) == 0 || Float.compare(this.zzu, 180.0f) == 0) {
                            i9 = 180;
                        } else if (Float.compare(this.zzu, -90.0f) == 0) {
                            i9 = 270;
                        } else {
                            i9 = iIntValue;
                        }
                    }
                    zzalVar.zzac(this.zzl);
                    zzalVar.zzI(this.zzm);
                    zzalVar.zzT(f);
                    zzalVar.zzW(i9);
                    zzalVar.zzU(this.zzv);
                    zzalVar.zzaa(this.zzw);
                    zzalVar.zzA(zztVarZzg);
                    i8 = 2;
                } else {
                    if ("application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                        throw zzch.zza("Unexpected MIME type.", null);
                    }
                    i8 = 3;
                }
                if (this.zza != null && !zzaiy.zzg.containsKey(this.zza)) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i10);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad = zzalVar.zzad();
                zzafa zzafaVarZzw = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw;
                zzafaVarZzw.zzl(zzanVarZzad);
                return;
            case 1:
                str5 = "video/x-vnd.on2.vp9";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z2 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i11 = (z2 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar2 = new zzr();
                            zzrVar2.zzc(this.zzy);
                            zzrVar2.zzb(this.zzA);
                            zzrVar2.zzd(this.zzz);
                            zzrVar2.zze(bArr);
                            zzrVar2.zzf(this.zzn);
                            zzrVar2.zza(this.zzn);
                            zztVarZzg = zzrVar2.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i11);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad2 = zzalVar.zzad();
                zzafa zzafaVarZzw2 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw2;
                zzafaVarZzw2.zzl(zzanVarZzad2);
                return;
            case 2:
                str5 = "video/av01";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z3 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i12 = (z3 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar3 = new zzr();
                            zzrVar3.zzc(this.zzy);
                            zzrVar3.zzb(this.zzA);
                            zzrVar3.zzd(this.zzz);
                            zzrVar3.zze(bArr);
                            zzrVar3.zzf(this.zzn);
                            zzrVar3.zza(this.zzn);
                            zztVarZzg = zzrVar3.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i12);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad3 = zzalVar.zzad();
                zzafa zzafaVarZzw3 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw3;
                zzafaVarZzw3.zzl(zzanVarZzad3);
                return;
            case 3:
                str5 = "video/mpeg2";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z4 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i13 = (z4 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar4 = new zzr();
                            zzrVar4.zzc(this.zzy);
                            zzrVar4.zzb(this.zzA);
                            zzrVar4.zzd(this.zzz);
                            zzrVar4.zze(bArr);
                            zzrVar4.zzf(this.zzn);
                            zzrVar4.zza(this.zzn);
                            zztVarZzg = zzrVar4.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i13);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad4 = zzalVar.zzad();
                zzafa zzafaVarZzw4 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw4;
                zzafaVarZzw4.zzl(zzanVarZzad4);
                return;
            case 4:
            case 5:
            case 6:
                byte[] bArr2 = this.zzj;
                listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                str5 = "video/mp4v-es";
                listZzg = listSingletonList;
                i2 = -1;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z5 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i14 = (z5 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar5 = new zzr();
                            zzrVar5.zzc(this.zzy);
                            zzrVar5.zzb(this.zzA);
                            zzrVar5.zzd(this.zzz);
                            zzrVar5.zze(bArr);
                            zzrVar5.zzf(this.zzn);
                            zzrVar5.zza(this.zzn);
                            zztVarZzg = zzrVar5.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i14);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad5 = zzalVar.zzad();
                zzafa zzafaVarZzw5 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw5;
                zzafaVarZzw5.zzl(zzanVarZzad5);
                return;
            case 7:
                zzacx zzacxVarZza = zzacx.zza(new zzfu(zzi(this.zzb)));
                listZzg = zzacxVarZza.zza;
                this.zzX = zzacxVarZza.zzb;
                str = zzacxVarZza.zzk;
                str5 = "video/avc";
                str2 = str;
                i2 = -1;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z6 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i15 = (z6 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar6 = new zzr();
                            zzrVar6.zzc(this.zzy);
                            zzrVar6.zzb(this.zzA);
                            zzrVar6.zzd(this.zzz);
                            zzrVar6.zze(bArr);
                            zzrVar6.zzf(this.zzn);
                            zzrVar6.zza(this.zzn);
                            zztVarZzg = zzrVar6.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i15);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad6 = zzalVar.zzad();
                zzafa zzafaVarZzw6 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw6;
                zzafaVarZzw6.zzl(zzanVarZzad6);
                return;
            case 8:
                zzaek zzaekVarZza = zzaek.zza(new zzfu(zzi(this.zzb)));
                listZzg = zzaekVarZza.zza;
                this.zzX = zzaekVarZza.zzb;
                str = zzaekVarZza.zzi;
                str5 = "video/hevc";
                str2 = str;
                i2 = -1;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z7 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i16 = (z7 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar7 = new zzr();
                            zzrVar7.zzc(this.zzy);
                            zzrVar7.zzb(this.zzA);
                            zzrVar7.zzd(this.zzz);
                            zzrVar7.zze(bArr);
                            zzrVar7.zzf(this.zzn);
                            zzrVar7.zza(this.zzn);
                            zztVarZzg = zzrVar7.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i16);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad7 = zzalVar.zzad();
                zzafa zzafaVarZzw7 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw7;
                zzafaVarZzw7.zzl(zzanVarZzad7);
                return;
            case 9:
                Pair pairZzf = zzf(new zzfu(zzi(this.zzb)));
                str5 = (String) pairZzf.first;
                listSingletonList = (List) pairZzf.second;
                listZzg = listSingletonList;
                i2 = -1;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z8 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i17 = (z8 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar8 = new zzr();
                            zzrVar8.zzc(this.zzy);
                            zzrVar8.zzb(this.zzA);
                            zzrVar8.zzd(this.zzz);
                            zzrVar8.zze(bArr);
                            zzrVar8.zzf(this.zzn);
                            zzrVar8.zza(this.zzn);
                            zztVarZzg = zzrVar8.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i17);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad8 = zzalVar.zzad();
                zzafa zzafaVarZzw8 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw8;
                zzafaVarZzw8.zzl(zzanVarZzad8);
                return;
            case 10:
                str5 = "video/x-unknown";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z9 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i18 = (z9 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar9 = new zzr();
                            zzrVar9.zzc(this.zzy);
                            zzrVar9.zzb(this.zzA);
                            zzrVar9.zzd(this.zzz);
                            zzrVar9.zze(bArr);
                            zzrVar9.zzf(this.zzn);
                            zzrVar9.zza(this.zzn);
                            zztVarZzg = zzrVar9.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i18);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad9 = zzalVar.zzad();
                zzafa zzafaVarZzw9 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw9;
                zzafaVarZzw9.zzl(zzanVarZzad9);
                return;
            case 11:
                str5 = "audio/vorbis";
                listZzg = zzg(zzi(str4));
                i2 = 8192;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z10 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i19 = (z10 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar10 = new zzr();
                            zzrVar10.zzc(this.zzy);
                            zzrVar10.zzb(this.zzA);
                            zzrVar10.zzd(this.zzz);
                            zzrVar10.zze(bArr);
                            zzrVar10.zzf(this.zzn);
                            zzrVar10.zza(this.zzn);
                            zztVarZzg = zzrVar10.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i19);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad10 = zzalVar.zzad();
                zzafa zzafaVarZzw10 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw10;
                zzafaVarZzw10.zzl(zzanVarZzad10);
                return;
            case 12:
                ArrayList arrayList = new ArrayList(3);
                arrayList.add(zzi(this.zzb));
                arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzR).array());
                arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzS).array());
                str5 = "audio/opus";
                listZzg = arrayList;
                i2 = 5760;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z11 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i110 = (z11 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar11 = new zzr();
                            zzrVar11.zzc(this.zzy);
                            zzrVar11.zzb(this.zzA);
                            zzrVar11.zzd(this.zzz);
                            zzrVar11.zze(bArr);
                            zzrVar11.zzf(this.zzn);
                            zzrVar11.zza(this.zzn);
                            zztVarZzg = zzrVar11.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i110);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad11 = zzalVar.zzad();
                zzafa zzafaVarZzw11 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw11;
                zzafaVarZzw11.zzl(zzanVarZzad11);
                return;
            case 13:
                List listSingletonList2 = Collections.singletonList(zzi(str4));
                zzacp zzacpVarZza = zzacq.zza(this.zzj);
                this.zzQ = zzacpVarZza.zza;
                this.zzO = zzacpVarZza.zzb;
                str5 = "audio/mp4a-latm";
                str2 = zzacpVarZza.zzc;
                iZzl = -1;
                listZzg = listSingletonList2;
                i2 = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z12 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i111 = (z12 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar12 = new zzr();
                            zzrVar12.zzc(this.zzy);
                            zzrVar12.zzb(this.zzA);
                            zzrVar12.zzd(this.zzz);
                            zzrVar12.zze(bArr);
                            zzrVar12.zzf(this.zzn);
                            zzrVar12.zza(this.zzn);
                            zztVarZzg = zzrVar12.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i111);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad12 = zzalVar.zzad();
                zzafa zzafaVarZzw12 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw12;
                zzafaVarZzw12.zzl(zzanVarZzad12);
                return;
            case 14:
                str5 = "audio/mpeg-L2";
                i2 = 4096;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z13 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i112 = (z13 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar13 = new zzr();
                            zzrVar13.zzc(this.zzy);
                            zzrVar13.zzb(this.zzA);
                            zzrVar13.zzd(this.zzz);
                            zzrVar13.zze(bArr);
                            zzrVar13.zzf(this.zzn);
                            zzrVar13.zza(this.zzn);
                            zztVarZzg = zzrVar13.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i112);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad13 = zzalVar.zzad();
                zzafa zzafaVarZzw13 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw13;
                zzafaVarZzw13.zzl(zzanVarZzad13);
                return;
            case 15:
                str5 = "audio/mpeg";
                i2 = 4096;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z14 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i113 = (z14 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar14 = new zzr();
                            zzrVar14.zzc(this.zzy);
                            zzrVar14.zzb(this.zzA);
                            zzrVar14.zzd(this.zzz);
                            zzrVar14.zze(bArr);
                            zzrVar14.zzf(this.zzn);
                            zzrVar14.zza(this.zzn);
                            zztVarZzg = zzrVar14.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i113);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad14 = zzalVar.zzad();
                zzafa zzafaVarZzw14 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw14;
                zzafaVarZzw14.zzl(zzanVarZzad14);
                return;
            case 16:
                str5 = "audio/ac3";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z15 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i114 = (z15 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar15 = new zzr();
                            zzrVar15.zzc(this.zzy);
                            zzrVar15.zzb(this.zzA);
                            zzrVar15.zzd(this.zzz);
                            zzrVar15.zze(bArr);
                            zzrVar15.zzf(this.zzn);
                            zzrVar15.zza(this.zzn);
                            zztVarZzg = zzrVar15.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i114);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad15 = zzalVar.zzad();
                zzafa zzafaVarZzw15 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw15;
                zzafaVarZzw15.zzl(zzanVarZzad15);
                return;
            case 17:
                str5 = "audio/eac3";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z16 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i115 = (z16 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar16 = new zzr();
                            zzrVar16.zzc(this.zzy);
                            zzrVar16.zzb(this.zzA);
                            zzrVar16.zzd(this.zzz);
                            zzrVar16.zze(bArr);
                            zzrVar16.zzf(this.zzn);
                            zzrVar16.zza(this.zzn);
                            zztVarZzg = zzrVar16.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i115);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad16 = zzalVar.zzad();
                zzafa zzafaVarZzw16 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw16;
                zzafaVarZzw16.zzl(zzanVarZzad16);
                return;
            case 18:
                this.zzT = new zzafb();
                str5 = "audio/true-hd";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z17 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i116 = (z17 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar17 = new zzr();
                            zzrVar17.zzc(this.zzy);
                            zzrVar17.zzb(this.zzA);
                            zzrVar17.zzd(this.zzz);
                            zzrVar17.zze(bArr);
                            zzrVar17.zzf(this.zzn);
                            zzrVar17.zza(this.zzn);
                            zztVarZzg = zzrVar17.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i116);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad17 = zzalVar.zzad();
                zzafa zzafaVarZzw17 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw17;
                zzafaVarZzw17.zzl(zzanVarZzad17);
                return;
            case 19:
            case 20:
                str5 = "audio/vnd.dts";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z18 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i117 = (z18 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar18 = new zzr();
                            zzrVar18.zzc(this.zzy);
                            zzrVar18.zzb(this.zzA);
                            zzrVar18.zzd(this.zzz);
                            zzrVar18.zze(bArr);
                            zzrVar18.zzf(this.zzn);
                            zzrVar18.zza(this.zzn);
                            zztVarZzg = zzrVar18.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i117);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad18 = zzalVar.zzad();
                zzafa zzafaVarZzw18 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw18;
                zzafaVarZzw18.zzl(zzanVarZzad18);
                return;
            case 21:
                str5 = "audio/vnd.dts.hd";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z19 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i118 = (z19 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar19 = new zzr();
                            zzrVar19.zzc(this.zzy);
                            zzrVar19.zzb(this.zzA);
                            zzrVar19.zzd(this.zzz);
                            zzrVar19.zze(bArr);
                            zzrVar19.zzf(this.zzn);
                            zzrVar19.zza(this.zzn);
                            zztVarZzg = zzrVar19.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i118);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad19 = zzalVar.zzad();
                zzafa zzafaVarZzw19 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw19;
                zzafaVarZzw19.zzl(zzanVarZzad19);
                return;
            case 22:
                listSingletonList = Collections.singletonList(zzi(str4));
                str5 = "audio/flac";
                listZzg = listSingletonList;
                i2 = -1;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z110 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i119 = (z110 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar110 = new zzr();
                            zzrVar110.zzc(this.zzy);
                            zzrVar110.zzb(this.zzA);
                            zzrVar110.zzd(this.zzz);
                            zzrVar110.zze(bArr);
                            zzrVar110.zzf(this.zzn);
                            zzrVar110.zza(this.zzn);
                            zztVarZzg = zzrVar110.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i119);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad110 = zzalVar.zzad();
                zzafa zzafaVarZzw110 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw110;
                zzafaVarZzw110.zzl(zzanVarZzad110);
                return;
            case 23:
                if (zzh(new zzfu(zzi(this.zzb)))) {
                    iZzl = zzgd.zzl(this.zzP);
                    if (iZzl == 0) {
                        zzfk.zzf("MatroskaExtractor", "Unsupported PCM bit depth: " + this.zzP + ". Setting mimeType to audio/x-unknown");
                    } else {
                        i2 = -1;
                        listZzg = null;
                        str2 = null;
                    }
                    if (this.zzN != null) {
                        str2 = zzadoVarZza.zza;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z111 = this.zzV;
                    if (true != this.zzU) {
                        i3 = 0;
                    } else {
                        i3 = 2;
                    }
                    int i1110 = (z111 ? 1 : 0) | i3;
                    zzalVar = new zzal();
                    if (zzcg.zzg(str3)) {
                        if (zzcg.zzh(str3)) {
                            if (this.zzq == 0) {
                                i6 = this.zzo;
                                if (i6 == -1) {
                                    i6 = this.zzl;
                                }
                                this.zzo = i6;
                                i7 = this.zzp;
                                if (i7 == -1) {
                                    i7 = this.zzm;
                                }
                                this.zzp = i7;
                            }
                            i4 = this.zzo;
                            if (i4 != -1) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.zzx) {
                                if (this.zzD != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                zzr zzrVar111 = new zzr();
                                zzrVar111.zzc(this.zzy);
                                zzrVar111.zzb(this.zzA);
                                zzrVar111.zzd(this.zzz);
                                zzrVar111.zze(bArr);
                                zzrVar111.zzf(this.zzn);
                                zzrVar111.zza(this.zzn);
                                zztVarZzg = zzrVar111.zzg();
                            } else {
                                zztVarZzg = null;
                            }
                            if (this.zza != null) {
                                iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                            }
                            if (this.zzr == 0) {
                                i9 = iIntValue;
                            } else {
                                i9 = iIntValue;
                            }
                            zzalVar.zzac(this.zzl);
                            zzalVar.zzI(this.zzm);
                            zzalVar.zzT(f);
                            zzalVar.zzW(i9);
                            zzalVar.zzU(this.zzv);
                            zzalVar.zzaa(this.zzw);
                            zzalVar.zzA(zztVarZzg);
                            i8 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        zzalVar.zzy(this.zzO);
                        zzalVar.zzY(this.zzQ);
                        zzalVar.zzR(iZzl);
                    }
                    if (this.zza != null) {
                        zzalVar.zzM(this.zza);
                    }
                    zzalVar.zzJ(i);
                    zzalVar.zzX(str3);
                    zzalVar.zzP(i2);
                    zzalVar.zzO(this.zzZ);
                    zzalVar.zzZ(i1110);
                    zzalVar.zzL(listZzg);
                    zzalVar.zzz(str2);
                    zzalVar.zzE(this.zzk);
                    zzan zzanVarZzad111 = zzalVar.zzad();
                    zzafa zzafaVarZzw111 = zzadxVar.zzw(this.zzc, i8);
                    this.zzW = zzafaVarZzw111;
                    zzafaVarZzw111.zzl(zzanVarZzad111);
                    return;
                }
                zzfk.zzf("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                str5 = "audio/x-unknown";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z112 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1111 = (z112 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar112 = new zzr();
                            zzrVar112.zzc(this.zzy);
                            zzrVar112.zzb(this.zzA);
                            zzrVar112.zzd(this.zzz);
                            zzrVar112.zze(bArr);
                            zzrVar112.zzf(this.zzn);
                            zzrVar112.zza(this.zzn);
                            zztVarZzg = zzrVar112.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i1111);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad112 = zzalVar.zzad();
                zzafa zzafaVarZzw112 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw112;
                zzafaVarZzw112.zzl(zzanVarZzad112);
                return;
            case 24:
                iZzl = zzgd.zzl(this.zzP);
                if (iZzl == 0) {
                    zzfk.zzf("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.zzP + ". Setting mimeType to audio/x-unknown");
                    str5 = "audio/x-unknown";
                    i2 = -1;
                    listZzg = null;
                    str2 = null;
                    iZzl = -1;
                } else {
                    i2 = -1;
                    listZzg = null;
                    str2 = null;
                }
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z113 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1112 = (z113 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar113 = new zzr();
                            zzrVar113.zzc(this.zzy);
                            zzrVar113.zzb(this.zzA);
                            zzrVar113.zzd(this.zzz);
                            zzrVar113.zze(bArr);
                            zzrVar113.zzf(this.zzn);
                            zzrVar113.zza(this.zzn);
                            zztVarZzg = zzrVar113.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i1112);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad113 = zzalVar.zzad();
                zzafa zzafaVarZzw113 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw113;
                zzafaVarZzw113.zzl(zzanVarZzad113);
                return;
            case 25:
                int i20 = this.zzP;
                if (i20 == 8) {
                    i2 = -1;
                    listZzg = null;
                    str2 = null;
                    iZzl = 3;
                } else {
                    if (i20 == 16) {
                        iZzl = 268435456;
                    } else if (i20 == 24) {
                        iZzl = 1342177280;
                    } else if (i20 == 32) {
                        iZzl = 1610612736;
                    } else {
                        zzfk.zzf("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + i20 + ". Setting mimeType to audio/x-unknown");
                        str5 = "audio/x-unknown";
                        i2 = -1;
                        listZzg = null;
                        str2 = null;
                        iZzl = -1;
                    }
                    i2 = -1;
                    listZzg = null;
                    str2 = null;
                }
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z114 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1113 = (z114 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar114 = new zzr();
                            zzrVar114.zzc(this.zzy);
                            zzrVar114.zzb(this.zzA);
                            zzrVar114.zzd(this.zzz);
                            zzrVar114.zze(bArr);
                            zzrVar114.zzf(this.zzn);
                            zzrVar114.zza(this.zzn);
                            zztVarZzg = zzrVar114.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i1113);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad114 = zzalVar.zzad();
                zzafa zzafaVarZzw114 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw114;
                zzafaVarZzw114.zzl(zzanVarZzad114);
                return;
            case 26:
                int i21 = this.zzP;
                if (i21 == 32) {
                    i2 = -1;
                    listZzg = null;
                    str2 = null;
                } else {
                    zzfk.zzf("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + i21 + ". Setting mimeType to audio/x-unknown");
                    str5 = "audio/x-unknown";
                    i2 = -1;
                    listZzg = null;
                    str2 = null;
                    iZzl = -1;
                }
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z115 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1114 = (z115 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar115 = new zzr();
                            zzrVar115.zzc(this.zzy);
                            zzrVar115.zzb(this.zzA);
                            zzrVar115.zzd(this.zzz);
                            zzrVar115.zze(bArr);
                            zzrVar115.zzf(this.zzn);
                            zzrVar115.zza(this.zzn);
                            zztVarZzg = zzrVar115.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i1114);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad115 = zzalVar.zzad();
                zzafa zzafaVarZzw115 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw115;
                zzafaVarZzw115.zzl(zzanVarZzad115);
                return;
            case 27:
                str5 = "application/x-subrip";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z116 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1115 = (z116 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar116 = new zzr();
                            zzrVar116.zzc(this.zzy);
                            zzrVar116.zzb(this.zzA);
                            zzrVar116.zzd(this.zzz);
                            zzrVar116.zze(bArr);
                            zzrVar116.zzf(this.zzn);
                            zzrVar116.zza(this.zzn);
                            zztVarZzg = zzrVar116.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i1115);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad116 = zzalVar.zzad();
                zzafa zzafaVarZzw116 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw116;
                zzafaVarZzw116.zzl(zzanVarZzad116);
                return;
            case 28:
                listZzg = zzgbc.zzo(zzaiy.zzc, zzi(this.zzb));
                str5 = "text/x-ssa";
                i2 = -1;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z117 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1116 = (z117 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar117 = new zzr();
                            zzrVar117.zzc(this.zzy);
                            zzrVar117.zzb(this.zzA);
                            zzrVar117.zzd(this.zzz);
                            zzrVar117.zze(bArr);
                            zzrVar117.zzf(this.zzn);
                            zzrVar117.zza(this.zzn);
                            zztVarZzg = zzrVar117.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i1116);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad117 = zzalVar.zzad();
                zzafa zzafaVarZzw117 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw117;
                zzafaVarZzw117.zzl(zzanVarZzad117);
                return;
            case 29:
                str5 = "text/vtt";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z118 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1117 = (z118 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar118 = new zzr();
                            zzrVar118.zzc(this.zzy);
                            zzrVar118.zzb(this.zzA);
                            zzrVar118.zzd(this.zzz);
                            zzrVar118.zze(bArr);
                            zzrVar118.zzf(this.zzn);
                            zzrVar118.zza(this.zzn);
                            zztVarZzg = zzrVar118.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i1117);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad118 = zzalVar.zzad();
                zzafa zzafaVarZzw118 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw118;
                zzafaVarZzw118.zzl(zzanVarZzad118);
                return;
            case 30:
                listSingletonList = zzgbc.zzn(zzi(str4));
                str5 = "application/vobsub";
                listZzg = listSingletonList;
                i2 = -1;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z119 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1118 = (z119 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar119 = new zzr();
                            zzrVar119.zzc(this.zzy);
                            zzrVar119.zzb(this.zzA);
                            zzrVar119.zzd(this.zzz);
                            zzrVar119.zze(bArr);
                            zzrVar119.zzf(this.zzn);
                            zzrVar119.zza(this.zzn);
                            zztVarZzg = zzrVar119.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i1118);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad119 = zzalVar.zzad();
                zzafa zzafaVarZzw119 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw119;
                zzafaVarZzw119.zzl(zzanVarZzad119);
                return;
            case 31:
                str5 = "application/pgs";
                i2 = -1;
                listZzg = null;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1110 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1119 = (z1110 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar1110 = new zzr();
                            zzrVar1110.zzc(this.zzy);
                            zzrVar1110.zzb(this.zzA);
                            zzrVar1110.zzd(this.zzz);
                            zzrVar1110.zze(bArr);
                            zzrVar1110.zzf(this.zzn);
                            zzrVar1110.zza(this.zzn);
                            zztVarZzg = zzrVar1110.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i1119);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad1110 = zzalVar.zzad();
                zzafa zzafaVarZzw1110 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw1110;
                zzafaVarZzw1110.zzl(zzanVarZzad1110);
                return;
            case 32:
                byte[] bArr3 = new byte[4];
                System.arraycopy(zzi(str4), 0, bArr3, 0, 4);
                listSingletonList = zzgbc.zzn(bArr3);
                str5 = "application/dvbsubs";
                listZzg = listSingletonList;
                i2 = -1;
                str2 = null;
                iZzl = -1;
                if (this.zzN != null) {
                    str2 = zzadoVarZza.zza;
                    str5 = "video/dolby-vision";
                }
                str3 = str5;
                boolean z1111 = this.zzV;
                if (true != this.zzU) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i11110 = (z1111 ? 1 : 0) | i3;
                zzalVar = new zzal();
                if (zzcg.zzg(str3)) {
                    if (zzcg.zzh(str3)) {
                        if (this.zzq == 0) {
                            i6 = this.zzo;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzo = i6;
                            i7 = this.zzp;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzp = i7;
                        }
                        i4 = this.zzo;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzx) {
                            if (this.zzD != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzr zzrVar1111 = new zzr();
                            zzrVar1111.zzc(this.zzy);
                            zzrVar1111.zzb(this.zzA);
                            zzrVar1111.zzd(this.zzz);
                            zzrVar1111.zze(bArr);
                            zzrVar1111.zzf(this.zzn);
                            zzrVar1111.zza(this.zzn);
                            zztVarZzg = zzrVar1111.zzg();
                        } else {
                            zztVarZzg = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzaiy.zzg.get(this.zza)).intValue();
                        }
                        if (this.zzr == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzalVar.zzac(this.zzl);
                        zzalVar.zzI(this.zzm);
                        zzalVar.zzT(f);
                        zzalVar.zzW(i9);
                        zzalVar.zzU(this.zzv);
                        zzalVar.zzaa(this.zzw);
                        zzalVar.zzA(zztVarZzg);
                        i8 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzalVar.zzy(this.zzO);
                    zzalVar.zzY(this.zzQ);
                    zzalVar.zzR(iZzl);
                }
                if (this.zza != null) {
                    zzalVar.zzM(this.zza);
                }
                zzalVar.zzJ(i);
                zzalVar.zzX(str3);
                zzalVar.zzP(i2);
                zzalVar.zzO(this.zzZ);
                zzalVar.zzZ(i11110);
                zzalVar.zzL(listZzg);
                zzalVar.zzz(str2);
                zzalVar.zzE(this.zzk);
                zzan zzanVarZzad1111 = zzalVar.zzad();
                zzafa zzafaVarZzw1111 = zzadxVar.zzw(this.zzc, i8);
                this.zzW = zzafaVarZzw1111;
                zzafaVarZzw1111.zzl(zzanVarZzad1111);
                return;
            default:
                throw zzch.zza("Unrecognized codec identifier.", null);
        }
    }
}
