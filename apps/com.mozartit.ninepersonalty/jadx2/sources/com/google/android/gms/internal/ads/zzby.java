package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzby {
    private CharSequence zza;
    private CharSequence zzb;
    private CharSequence zzc;
    private CharSequence zzd;
    private CharSequence zze;
    private byte[] zzf;
    private Integer zzg;
    private Integer zzh;
    private Integer zzi;
    private Integer zzj;
    private Boolean zzk;
    private Integer zzl;
    private Integer zzm;
    private Integer zzn;
    private Integer zzo;
    private Integer zzp;
    private Integer zzq;
    private CharSequence zzr;
    private CharSequence zzs;
    private CharSequence zzt;
    private CharSequence zzu;
    private CharSequence zzv;
    private Integer zzw;

    public zzby() {
    }

    /* synthetic */ zzby(zzca zzcaVar, zzbx zzbxVar) {
        this.zza = zzcaVar.zzc;
        this.zzb = zzcaVar.zzd;
        this.zzc = zzcaVar.zze;
        this.zzd = zzcaVar.zzf;
        this.zze = zzcaVar.zzg;
        this.zzf = zzcaVar.zzh;
        this.zzg = zzcaVar.zzi;
        this.zzh = zzcaVar.zzj;
        this.zzi = zzcaVar.zzk;
        this.zzj = zzcaVar.zzl;
        this.zzk = zzcaVar.zzm;
        this.zzl = zzcaVar.zzo;
        this.zzm = zzcaVar.zzp;
        this.zzn = zzcaVar.zzq;
        this.zzo = zzcaVar.zzr;
        this.zzp = zzcaVar.zzs;
        this.zzq = zzcaVar.zzt;
        this.zzr = zzcaVar.zzu;
        this.zzs = zzcaVar.zzv;
        this.zzt = zzcaVar.zzw;
        this.zzu = zzcaVar.zzx;
        this.zzv = zzcaVar.zzy;
        this.zzw = zzcaVar.zzz;
    }

    public final zzby zza(byte[] bArr, int i) {
        if (this.zzf == null || zzgd.zzG(Integer.valueOf(i), 3) || !zzgd.zzG(this.zzg, 3)) {
            this.zzf = (byte[]) bArr.clone();
            this.zzg = Integer.valueOf(i);
        }
        return this;
    }

    public final zzby zzb(zzca zzcaVar) {
        if (zzcaVar != null) {
            CharSequence charSequence = zzcaVar.zzc;
            if (charSequence != null) {
                this.zza = charSequence;
            }
            CharSequence charSequence2 = zzcaVar.zzd;
            if (charSequence2 != null) {
                this.zzb = charSequence2;
            }
            CharSequence charSequence3 = zzcaVar.zze;
            if (charSequence3 != null) {
                this.zzc = charSequence3;
            }
            CharSequence charSequence4 = zzcaVar.zzf;
            if (charSequence4 != null) {
                this.zzd = charSequence4;
            }
            CharSequence charSequence5 = zzcaVar.zzg;
            if (charSequence5 != null) {
                this.zze = charSequence5;
            }
            byte[] bArr = zzcaVar.zzh;
            if (bArr != null) {
                Integer num = zzcaVar.zzi;
                this.zzf = (byte[]) bArr.clone();
                this.zzg = num;
            }
            Integer num2 = zzcaVar.zzj;
            if (num2 != null) {
                this.zzh = num2;
            }
            Integer num3 = zzcaVar.zzk;
            if (num3 != null) {
                this.zzi = num3;
            }
            Integer num4 = zzcaVar.zzl;
            if (num4 != null) {
                this.zzj = num4;
            }
            Boolean bool = zzcaVar.zzm;
            if (bool != null) {
                this.zzk = bool;
            }
            Integer num5 = zzcaVar.zzn;
            if (num5 != null) {
                this.zzl = num5;
            }
            Integer num6 = zzcaVar.zzo;
            if (num6 != null) {
                this.zzl = num6;
            }
            Integer num7 = zzcaVar.zzp;
            if (num7 != null) {
                this.zzm = num7;
            }
            Integer num8 = zzcaVar.zzq;
            if (num8 != null) {
                this.zzn = num8;
            }
            Integer num9 = zzcaVar.zzr;
            if (num9 != null) {
                this.zzo = num9;
            }
            Integer num10 = zzcaVar.zzs;
            if (num10 != null) {
                this.zzp = num10;
            }
            Integer num11 = zzcaVar.zzt;
            if (num11 != null) {
                this.zzq = num11;
            }
            CharSequence charSequence6 = zzcaVar.zzu;
            if (charSequence6 != null) {
                this.zzr = charSequence6;
            }
            CharSequence charSequence7 = zzcaVar.zzv;
            if (charSequence7 != null) {
                this.zzs = charSequence7;
            }
            CharSequence charSequence8 = zzcaVar.zzw;
            if (charSequence8 != null) {
                this.zzt = charSequence8;
            }
            CharSequence charSequence9 = zzcaVar.zzx;
            if (charSequence9 != null) {
                this.zzu = charSequence9;
            }
            CharSequence charSequence10 = zzcaVar.zzy;
            if (charSequence10 != null) {
                this.zzv = charSequence10;
            }
            Integer num12 = zzcaVar.zzz;
            if (num12 != null) {
                this.zzw = num12;
            }
        }
        return this;
    }

    public final zzby zzc(CharSequence charSequence) {
        this.zzd = charSequence;
        return this;
    }

    public final zzby zzd(CharSequence charSequence) {
        this.zzc = charSequence;
        return this;
    }

    public final zzby zze(CharSequence charSequence) {
        this.zzb = charSequence;
        return this;
    }

    public final zzby zzf(CharSequence charSequence) {
        this.zzs = charSequence;
        return this;
    }

    public final zzby zzg(CharSequence charSequence) {
        this.zzt = charSequence;
        return this;
    }

    public final zzby zzh(CharSequence charSequence) {
        this.zze = charSequence;
        return this;
    }

    public final zzby zzi(CharSequence charSequence) {
        this.zzu = charSequence;
        return this;
    }

    public final zzby zzj(Integer num) {
        this.zzn = num;
        return this;
    }

    public final zzby zzk(Integer num) {
        this.zzm = num;
        return this;
    }

    public final zzby zzl(Integer num) {
        this.zzl = num;
        return this;
    }

    public final zzby zzm(Integer num) {
        this.zzq = num;
        return this;
    }

    public final zzby zzn(Integer num) {
        this.zzp = num;
        return this;
    }

    public final zzby zzo(Integer num) {
        this.zzo = num;
        return this;
    }

    public final zzby zzp(CharSequence charSequence) {
        this.zzv = charSequence;
        return this;
    }

    public final zzby zzq(CharSequence charSequence) {
        this.zza = charSequence;
        return this;
    }

    public final zzby zzr(Integer num) {
        this.zzi = num;
        return this;
    }

    public final zzby zzs(Integer num) {
        this.zzh = num;
        return this;
    }

    public final zzby zzt(CharSequence charSequence) {
        this.zzr = charSequence;
        return this;
    }

    public final zzca zzu() {
        return new zzca(this);
    }
}
