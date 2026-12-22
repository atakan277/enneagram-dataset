package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@23.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhco extends zzhcs {
    private static final Class zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzhco() {
        throw null;
    }

    /* synthetic */ zzhco(zzhcn zzhcnVar) {
        super(null);
    }

    private static List zzf(Object obj, long j, int i) {
        List list;
        List listZzf;
        List list2 = (List) zzhfa.zzh(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof zzhcm) {
                listZzf = new zzhcl(i);
            } else {
                listZzf = ((list2 instanceof zzhdn) && (list2 instanceof zzhca)) ? ((zzhca) list2).zzf(i) : new ArrayList(i);
            }
            zzhfa.zzv(obj, j, listZzf);
            return listZzf;
        }
        if (zza.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i);
            arrayList.addAll(list2);
            zzhfa.zzv(obj, j, arrayList);
            list = arrayList;
        } else {
            if (!(list2 instanceof zzhev)) {
                if (!(list2 instanceof zzhdn) || !(list2 instanceof zzhca)) {
                    return list2;
                }
                zzhca zzhcaVar = (zzhca) list2;
                if (zzhcaVar.zzc()) {
                    return list2;
                }
                zzhca zzhcaVarZzf = zzhcaVar.zzf(list2.size() + i);
                zzhfa.zzv(obj, j, zzhcaVarZzf);
                return zzhcaVarZzf;
            }
            zzhcl zzhclVar = new zzhcl(list2.size() + i);
            zzhclVar.addAll(zzhclVar.size(), (zzhev) list2);
            zzhfa.zzv(obj, j, zzhclVar);
            list = zzhclVar;
        }
        return list;
    }

    @Override // com.google.android.gms.internal.ads.zzhcs
    final List zza(Object obj, long j) {
        return zzf(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzhcs
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzhfa.zzh(obj, j);
        if (list instanceof zzhcm) {
            objUnmodifiableList = ((zzhcm) list).zzd();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzhdn) && (list instanceof zzhca)) {
                zzhca zzhcaVar = (zzhca) list;
                if (zzhcaVar.zzc()) {
                    zzhcaVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzhfa.zzv(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.ads.zzhcs
    final void zzc(Object obj, Object obj2, long j) {
        List list = (List) zzhfa.zzh(obj2, j);
        List listZzf = zzf(obj, j, list.size());
        int size = listZzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listZzf.addAll(list);
        }
        if (size > 0) {
            list = listZzf;
        }
        zzhfa.zzv(obj, j, list);
    }
}
