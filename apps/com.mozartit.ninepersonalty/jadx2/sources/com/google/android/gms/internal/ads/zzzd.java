package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzzd extends zzza {
    private final boolean zze;
    private final zzys zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final boolean zzn;
    private final int zzo;
    private final boolean zzp;
    private final boolean zzq;
    private final int zzr;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x0144  */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:29:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x004e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0052  */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:42:0x0069  */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0129  */
    public zzzd(int i, zzde zzdeVar, int i2, zzys zzysVar, int i3, int i4, boolean z) {
        boolean z2;
        boolean z3;
        int i5;
        byte b;
        boolean z4;
        int i6;
        float f;
        int i7;
        super(i, zzdeVar, i2);
        this.zzf = zzysVar;
        int i8 = 1;
        int i9 = true != zzysVar.zzK ? 16 : 24;
        boolean z5 = zzysVar.zzJ;
        if (z) {
            zzan zzanVar = this.zzd;
            if (zzanVar.zzs != -1) {
                int i10 = zzysVar.zzd;
            }
            if (zzanVar.zzt != -1) {
                int i11 = zzysVar.zze;
            }
            float f2 = zzanVar.zzu;
            if (f2 != -1.0f) {
                int i12 = zzysVar.zzf;
                if (f2 > 2.1474836E9f) {
                    z2 = false;
                }
            }
            if (zzanVar.zzj != -1) {
                int i13 = zzysVar.zzg;
            }
            z2 = true;
        } else {
            z2 = false;
        }
        this.zze = z2;
        if (z) {
            zzan zzanVar2 = this.zzd;
            int i14 = zzanVar2.zzs;
            if (i14 != -1) {
                int i15 = zzysVar.zzh;
                if (i14 >= 0) {
                    i6 = zzanVar2.zzt;
                    if (i6 != -1) {
                        int i16 = zzysVar.zzi;
                        if (i6 >= 0) {
                            f = zzanVar2.zzu;
                            if (f != -1.0f) {
                                int i17 = zzysVar.zzj;
                                if (f >= 0.0f) {
                                    i7 = zzanVar2.zzj;
                                    if (i7 != -1) {
                                        int i18 = zzysVar.zzk;
                                        if (i7 >= 0) {
                                            z3 = false;
                                        }
                                    }
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                i7 = zzanVar2.zzj;
                                if (i7 != -1) {
                                    int i19 = zzysVar.zzk;
                                    if (i7 >= 0) {
                                        z3 = false;
                                    }
                                }
                                z3 = true;
                            }
                        } else {
                            z3 = false;
                        }
                    } else {
                        f = zzanVar2.zzu;
                        if (f != -1.0f) {
                            int i110 = zzysVar.zzj;
                            if (f >= 0.0f) {
                                i7 = zzanVar2.zzj;
                                if (i7 != -1) {
                                    int i111 = zzysVar.zzk;
                                    if (i7 >= 0) {
                                        z3 = false;
                                    }
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            i7 = zzanVar2.zzj;
                            if (i7 != -1) {
                                int i112 = zzysVar.zzk;
                                if (i7 >= 0) {
                                    z3 = false;
                                }
                            }
                            z3 = true;
                        }
                    }
                } else {
                    z3 = false;
                }
            } else {
                i6 = zzanVar2.zzt;
                if (i6 != -1) {
                    int i113 = zzysVar.zzi;
                    if (i6 >= 0) {
                        f = zzanVar2.zzu;
                        if (f != -1.0f) {
                            int i114 = zzysVar.zzj;
                            if (f >= 0.0f) {
                                i7 = zzanVar2.zzj;
                                if (i7 != -1) {
                                    int i115 = zzysVar.zzk;
                                    if (i7 >= 0) {
                                        z3 = false;
                                    }
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            i7 = zzanVar2.zzj;
                            if (i7 != -1) {
                                int i116 = zzysVar.zzk;
                                if (i7 >= 0) {
                                    z3 = false;
                                }
                            }
                            z3 = true;
                        }
                    } else {
                        z3 = false;
                    }
                } else {
                    f = zzanVar2.zzu;
                    if (f != -1.0f) {
                        int i117 = zzysVar.zzj;
                        if (f >= 0.0f) {
                            i7 = zzanVar2.zzj;
                            if (i7 != -1) {
                                int i118 = zzysVar.zzk;
                                if (i7 >= 0) {
                                    z3 = false;
                                }
                            }
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        i7 = zzanVar2.zzj;
                        if (i7 != -1) {
                            int i119 = zzysVar.zzk;
                            if (i7 >= 0) {
                                z3 = false;
                            }
                        }
                        z3 = true;
                    }
                }
            }
        } else {
            z3 = false;
        }
        this.zzg = z3;
        this.zzh = zzze.zzo(i3, false);
        zzan zzanVar3 = this.zzd;
        float f3 = zzanVar3.zzu;
        this.zzi = f3 != -1.0f && f3 >= 10.0f;
        this.zzj = zzanVar3.zzj;
        this.zzk = zzanVar3.zza();
        int i20 = this.zzd.zzg;
        int i21 = zzysVar.zzp;
        this.zzm = zzze.zzb(i20, 0);
        int i22 = this.zzd.zzg;
        this.zzn = i22 == 0 || (i22 & 1) != 0;
        int i23 = 0;
        while (true) {
            if (i23 >= zzysVar.zzo.size()) {
                i23 = Integer.MAX_VALUE;
                break;
            }
            String str = this.zzd.zzn;
            if (str != null && str.equals(zzysVar.zzo.get(i23))) {
                break;
            } else {
                i23++;
            }
        }
        this.zzl = i23;
        this.zzp = (i3 & 384) == 128;
        this.zzq = (i3 & 64) == 64;
        zzan zzanVar4 = this.zzd;
        String str2 = zzanVar4.zzn;
        if (str2 == null) {
            i5 = 0;
        } else {
            i5 = 4;
            switch (str2) {
                case "video/dolby-vision":
                    b = 0;
                    break;
                case "video/av01":
                    b = 1;
                    break;
                case "video/hevc":
                    b = 2;
                    break;
                case "video/avc":
                    b = 4;
                    break;
                case "video/x-vnd.on2.vp9":
                    b = 3;
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                i5 = 5;
            } else if (b != 1) {
                if (b == 2) {
                    i5 = 3;
                } else if (b == 3) {
                    i5 = 2;
                } else if (b != 4) {
                    i5 = 0;
                } else {
                    i5 = 1;
                }
            }
        }
        this.zzr = i5;
        if ((zzanVar4.zzg & 16384) != 0) {
            i8 = 0;
        } else {
            zzys zzysVar2 = this.zzf;
            if (!zzze.zzo(i3, zzysVar2.zzT) || (!(z4 = this.zze) && !zzysVar2.zzI)) {
                i8 = 0;
            } else if (zzze.zzo(i3, false) && this.zzg && z4 && zzanVar4.zzj != -1) {
                boolean z6 = zzysVar2.zzC;
                boolean z7 = zzysVar2.zzB;
                if ((i9 & i3) != 0) {
                    i8 = 2;
                }
            }
        }
        this.zzo = i8;
    }

    public static /* synthetic */ int zza(zzzd zzzdVar, zzzd zzzdVar2) {
        zzgcn zzgcnVarZza = (zzzdVar.zze && zzzdVar.zzh) ? zzze.zzb : zzze.zzb.zza();
        zzgar zzgarVarZzk = zzgar.zzk();
        boolean z = zzzdVar.zzf.zzB;
        return zzgarVarZzk.zzd(Integer.valueOf(zzzdVar.zzk), Integer.valueOf(zzzdVar2.zzk), zzgcnVarZza).zzd(Integer.valueOf(zzzdVar.zzj), Integer.valueOf(zzzdVar2.zzj), zzgcnVarZza).zza();
    }

    public static /* synthetic */ int zzd(zzzd zzzdVar, zzzd zzzdVar2) {
        zzgar zzgarVarZzd = zzgar.zzk().zze(zzzdVar.zzh, zzzdVar2.zzh).zzb(zzzdVar.zzm, zzzdVar2.zzm).zze(zzzdVar.zzn, zzzdVar2.zzn).zze(zzzdVar.zzi, zzzdVar2.zzi).zze(zzzdVar.zze, zzzdVar2.zze).zze(zzzdVar.zzg, zzzdVar2.zzg).zzd(Integer.valueOf(zzzdVar.zzl), Integer.valueOf(zzzdVar2.zzl), zzgcn.zzc().zza());
        boolean z = zzzdVar.zzp;
        zzgar zzgarVarZze = zzgarVarZzd.zze(z, zzzdVar2.zzp);
        boolean z2 = zzzdVar.zzq;
        zzgar zzgarVarZze2 = zzgarVarZze.zze(z2, zzzdVar2.zzq);
        if (z && z2) {
            zzgarVarZze2 = zzgarVarZze2.zzb(zzzdVar.zzr, zzzdVar2.zzr);
        }
        return zzgarVarZze2.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final int zzb() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final /* bridge */ /* synthetic */ boolean zzc(zzza zzzaVar) {
        zzzd zzzdVar = (zzzd) zzzaVar;
        if (!zzgd.zzG(this.zzd.zzn, zzzdVar.zzd.zzn)) {
            return false;
        }
        boolean z = this.zzf.zzL;
        return this.zzp == zzzdVar.zzp && this.zzq == zzzdVar.zzq;
    }
}
