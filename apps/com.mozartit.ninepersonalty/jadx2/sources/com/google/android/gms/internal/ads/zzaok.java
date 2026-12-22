package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzaok {
    private final zzafa zza;
    private final zzgs zzd;
    private final byte[] zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzl;
    private long zzm;
    private boolean zzn;
    private boolean zzo;
    private final SparseArray zzb = new SparseArray();
    private final SparseArray zzc = new SparseArray();
    private final zzaoj zzi = new zzaoj(null);
    private final zzaoj zzj = new zzaoj(null);
    private boolean zzk = false;

    public zzaok(zzafa zzafaVar, boolean z, boolean z2) {
        this.zza = zzafaVar;
        byte[] bArr = new byte[128];
        this.zze = bArr;
        this.zzd = new zzgs(bArr, 0, 0);
    }

    public final void zza(zzgp zzgpVar) {
        this.zzc.append(zzgpVar.zza, zzgpVar);
    }

    public final void zzb(zzgq zzgqVar) {
        this.zzb.append(zzgqVar.zzd, zzgqVar);
    }

    public final void zzc() {
        this.zzk = false;
    }

    public final void zzd(long j, int i, long j2, boolean z) {
        this.zzf = i;
        this.zzh = j2;
        this.zzg = j;
        this.zzo = z;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean zze(long j, int i, boolean z) {
        boolean z2 = false;
        if (this.zzf == 9) {
            if (z && this.zzk) {
                long j2 = this.zzg;
                int i2 = i + ((int) (j - j2));
                long j3 = this.zzm;
                if (j3 != -9223372036854775807L) {
                    boolean z3 = this.zzn;
                    long j4 = j2 - this.zzl;
                    this.zza.zzs(j3, z3 ? 1 : 0, (int) j4, i2, null);
                }
            }
            this.zzl = this.zzg;
            this.zzm = this.zzh;
            this.zzn = false;
            this.zzk = true;
        }
        boolean z4 = this.zzo;
        boolean z5 = this.zzn;
        int i3 = this.zzf;
        if (i3 == 5 || (z4 && i3 == 1)) {
            z2 = true;
        }
        boolean z6 = z5 | z2;
        this.zzn = z6;
        return z6;
    }
}
