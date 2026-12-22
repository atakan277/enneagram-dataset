package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzpu;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes3.dex */
final class zzad extends zzos {
    private String zza;
    private Set zzb;
    private Map zzc;
    private Long zzd;
    private Long zze;

    zzad(zzpg zzpgVar) {
        super(zzpgVar);
    }

    private final zzy zzc(Integer num) {
        if (this.zzc.containsKey(num)) {
            return (zzy) this.zzc.get(num);
        }
        zzy zzyVar = new zzy(this, this.zza, null);
        this.zzc.put(num, zzyVar);
        return zzyVar;
    }

    private final boolean zzd(int i, int i2) {
        zzy zzyVar = (zzy) this.zzc.get(Integer.valueOf(i));
        if (zzyVar == null) {
            return false;
        }
        return zzyVar.zzc().get(i2);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x029a A[Catch: all -> 0x02d3, SQLiteException -> 0x02d6, LOOP:11: B:105:0x029a->B:112:0x02ca, LOOP_START, PHI: r7
      0x029a: PHI (r7v6 int) = (r7v5 int), (r7v10 int) binds: [B:104:0x0298, B:112:0x02ca] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {SQLiteException -> 0x02d6, blocks: (B:103:0x0294, B:105:0x029a, B:107:0x02aa, B:108:0x02b2, B:113:0x02cc), top: B:436:0x0294 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02aa A[Catch: all -> 0x02d3, SQLiteException -> 0x02d6, TryCatch #3 {SQLiteException -> 0x02d6, blocks: (B:103:0x0294, B:105:0x029a, B:107:0x02aa, B:108:0x02b2, B:113:0x02cc), top: B:436:0x0294 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02c6 A[PHI: r0 r5
      0x02c6: PHI (r0v57 java.util.Map) = (r0v43 java.util.Map), (r0v59 java.util.Map), (r0v37 java.util.Map) binds: [B:128:0x02f9, B:114:0x02d0, B:110:0x02c4] A[DONT_GENERATE, DONT_INLINE]
      0x02c6: PHI (r5v22 android.database.Cursor) = (r5v9 android.database.Cursor), (r5v23 android.database.Cursor), (r5v23 android.database.Cursor) binds: [B:128:0x02f9, B:114:0x02d0, B:110:0x02c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x02ca A[LOOP:11: B:105:0x029a->B:112:0x02ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02cc A[Catch: all -> 0x02d3, SQLiteException -> 0x02d6, TRY_ENTER, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x02d6, blocks: (B:103:0x0294, B:105:0x029a, B:107:0x02aa, B:108:0x02b2, B:113:0x02cc), top: B:436:0x0294 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x030f  */
    /* JADX WARN: Code duplicated, block: B:136:0x031d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0339  */
    /* JADX WARN: Code duplicated, block: B:164:0x040a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0417  */
    /* JADX WARN: Code duplicated, block: B:170:0x043c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0451  */
    /* JADX WARN: Code duplicated, block: B:180:0x046b  */
    /* JADX WARN: Code duplicated, block: B:181:0x0474  */
    /* JADX WARN: Code duplicated, block: B:185:0x0480  */
    /* JADX WARN: Code duplicated, block: B:191:0x0495  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:203:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:205:0x0502  */
    /* JADX WARN: Code duplicated, block: B:206:0x0506  */
    /* JADX WARN: Code duplicated, block: B:211:0x0523 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:236:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:239:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:245:0x0603  */
    /* JADX WARN: Code duplicated, block: B:255:0x0654 A[Catch: all -> 0x06bf, SQLiteException -> 0x06c1, LOOP:8: B:255:0x0654->B:271:0x06ae, LOOP_START, PHI: r8
      0x0654: PHI (r8v16 com.google.android.gms.measurement.internal.zzbc) = (r8v11 com.google.android.gms.measurement.internal.zzbc), (r8v20 com.google.android.gms.measurement.internal.zzbc) binds: [B:254:0x0652, B:271:0x06ae] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #18 {all -> 0x06bf, blocks: (B:253:0x064e, B:255:0x0654, B:256:0x0659, B:258:0x066a, B:261:0x067c, B:263:0x0689, B:266:0x06a1, B:294:0x06da, B:265:0x068e, B:273:0x06b3), top: B:454:0x064e }] */
    /* JADX WARN: Code duplicated, block: B:260:0x067a  */
    /* JADX WARN: Code duplicated, block: B:262:0x0685  */
    /* JADX WARN: Code duplicated, block: B:269:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:271:0x06ae A[LOOP:8: B:255:0x0654->B:271:0x06ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:272:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:275:0x06b9 A[PHI: r0 r5 r25 r26 r28
      0x06b9: PHI (r0v73 java.util.Map) = (r0v75 java.util.Map), (r0v83 java.util.Map) binds: [B:295:0x06ef, B:274:0x06b7] A[DONT_GENERATE, DONT_INLINE]
      0x06b9: PHI (r5v39 android.database.Cursor) = (r5v40 android.database.Cursor), (r5v43 android.database.Cursor) binds: [B:295:0x06ef, B:274:0x06b7] A[DONT_GENERATE, DONT_INLINE]
      0x06b9: PHI (r25v4 java.lang.String) = (r25v5 java.lang.String), (r25v7 java.lang.String) binds: [B:295:0x06ef, B:274:0x06b7] A[DONT_GENERATE, DONT_INLINE]
      0x06b9: PHI (r26v5 com.google.android.gms.measurement.internal.zzbc) = (r26v6 com.google.android.gms.measurement.internal.zzbc), (r26v10 com.google.android.gms.measurement.internal.zzbc) binds: [B:295:0x06ef, B:274:0x06b7] A[DONT_GENERATE, DONT_INLINE]
      0x06b9: PHI (r28v7 java.lang.String) = (r28v8 java.lang.String), (r28v11 java.lang.String) binds: [B:295:0x06ef, B:274:0x06b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:301:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:305:0x0712  */
    /* JADX WARN: Code duplicated, block: B:311:0x0747  */
    /* JADX WARN: Code duplicated, block: B:313:0x0772 A[LOOP:10: B:309:0x0741->B:313:0x0772, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:319:0x079f  */
    /* JADX WARN: Code duplicated, block: B:322:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:325:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:327:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:334:0x080d A[Catch: SQLiteException -> 0x086e, all -> 0x0896, LOOP:3: B:334:0x080d->B:487:?, LOOP_START, TRY_LEAVE, TryCatch #16 {SQLiteException -> 0x086e, blocks: (B:332:0x0807, B:334:0x080d, B:335:0x0812), top: B:453:0x0807 }] */
    /* JADX WARN: Code duplicated, block: B:339:0x0833 A[Catch: SQLiteException -> 0x086c, all -> 0x0896, TryCatch #15 {SQLiteException -> 0x086c, blocks: (B:337:0x0823, B:339:0x0833, B:340:0x083b, B:343:0x0854, B:342:0x0840, B:349:0x0862), top: B:451:0x0823 }] */
    /* JADX WARN: Code duplicated, block: B:346:0x085c  */
    /* JADX WARN: Code duplicated, block: B:348:0x0861  */
    /* JADX WARN: Code duplicated, block: B:351:0x0868 A[PHI: r0 r9
      0x0868: PHI (r0v140 java.util.Map) = (r0v142 java.util.Map), (r0v149 java.util.Map) binds: [B:364:0x088f, B:350:0x0866] A[DONT_GENERATE, DONT_INLINE]
      0x0868: PHI (r9v24 android.database.Cursor) = (r9v25 android.database.Cursor), (r9v27 android.database.Cursor) binds: [B:364:0x088f, B:350:0x0866] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:372:0x089e  */
    /* JADX WARN: Code duplicated, block: B:376:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:379:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:382:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:384:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:386:0x090c  */
    /* JADX WARN: Code duplicated, block: B:387:0x0917  */
    /* JADX WARN: Code duplicated, block: B:389:0x0943  */
    /* JADX WARN: Code duplicated, block: B:392:0x094b  */
    /* JADX WARN: Code duplicated, block: B:401:0x099b  */
    /* JADX WARN: Code duplicated, block: B:402:0x09a4  */
    /* JADX WARN: Code duplicated, block: B:406:0x09b3 A[PHI: r30
      0x09b3: PHI (r30v7 java.util.Map) = (r30v8 java.util.Map), (r0v121 java.util.Map) binds: [B:405:0x09b1, B:403:0x09a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:411:0x09db  */
    /* JADX WARN: Code duplicated, block: B:416:0x0a3d A[Catch: SQLiteException -> 0x0a51, TRY_LEAVE, TryCatch #30 {SQLiteException -> 0x0a51, blocks: (B:414:0x0a33, B:416:0x0a3d), top: B:469:0x0a33 }] */
    /* JADX WARN: Code duplicated, block: B:425:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:482:0x08c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x09bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:490:0x0987 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x09af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:496:0x0a68 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x05dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:500:0x05f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x05c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x05c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:505:0x06a7 A[EDGE_INSN: B:505:0x06a7->B:268:0x06a7 BREAK  A[LOOP:8: B:255:0x0654->B:271:0x06ae], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x0736 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x0728 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:509:0x0789 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x070c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:515:0x077e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:516:0x02c4 A[EDGE_INSN: B:516:0x02c4->B:110:0x02c4 BREAK  A[LOOP:11: B:105:0x029a->B:112:0x02ca], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:519:0x03f5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x0581 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x045d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:543:0x044b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:545:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:0x048f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:559:0x0216 A[EDGE_INSN: B:559:0x0216->B:77:0x0216 BREAK  A[LOOP:20: B:68:0x01ce->B:80:0x021e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x017d  */
    /* JADX WARN: Code duplicated, block: B:63:0x01bb A[Catch: SQLiteException -> 0x0226, all -> 0x0a75, TRY_LEAVE, TryCatch #11 {all -> 0x0a75, blocks: (B:61:0x01b5, B:63:0x01bb, B:67:0x01c9, B:68:0x01ce, B:69:0x01d8, B:70:0x01e8, B:75:0x0210, B:72:0x01f5, B:74:0x0209, B:89:0x0232), top: B:446:0x01b5 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c9 A[Catch: SQLiteException -> 0x0226, all -> 0x0a75, TRY_ENTER, TryCatch #11 {all -> 0x0a75, blocks: (B:61:0x01b5, B:63:0x01bb, B:67:0x01c9, B:68:0x01ce, B:69:0x01d8, B:70:0x01e8, B:75:0x0210, B:72:0x01f5, B:74:0x0209, B:89:0x0232), top: B:446:0x01b5 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0218  */
    /* JADX WARN: Code duplicated, block: B:80:0x021e A[LOOP:20: B:68:0x01ce->B:80:0x021e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0255  */
    /* JADX WARN: Code duplicated, block: B:97:0x025b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0266  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v192, types: [android.content.ContentValues] */
    /* JADX WARN: Type inference failed for: r4v29, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v60, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v65, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v68 */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    final List zzb(String str, List list, List list2, Long l, Long l2, boolean z) throws Throwable {
        int i;
        int i2;
        boolean z2;
        ?? r5;
        Map map;
        Cursor cursor;
        Cursor cursorQuery;
        Map map2;
        Map map3;
        Iterator it;
        String str2;
        int iIntValue;
        com.google.android.gms.internal.measurement.zzii zziiVar;
        BitSet bitSet;
        BitSet bitSet2;
        ArrayMap arrayMap;
        List<com.google.android.gms.internal.measurement.zzff> list3;
        int i3;
        String str3;
        Long lValueOf;
        String str4;
        Map arrayMap2;
        ?? Zze;
        Cursor cursorRawQuery;
        ArrayMap arrayMap3;
        Iterator it2;
        com.google.android.gms.internal.measurement.zzii zziiVar2;
        List list4;
        Map map4;
        Iterator it3;
        int i4;
        Integer numValueOf;
        List arrayList;
        String str5;
        zzz zzzVar;
        ArrayMap arrayMap4;
        Iterator it4;
        com.google.android.gms.internal.measurement.zzhs zzhsVar;
        com.google.android.gms.internal.measurement.zzhs zzhsVarZza;
        zzpg zzpgVar;
        zzbc zzbcVarZzaf;
        long j;
        String strZzd;
        Map mapEmptyMap;
        String str6;
        Iterator it5;
        int iIntValue2;
        Set set;
        Integer numValueOf2;
        boolean zZzd;
        zzaa zzaaVar;
        String str7;
        ArrayMap arrayMap5;
        Cursor cursorQuery2;
        String str8;
        Integer numValueOf3;
        List list5;
        List arrayList2;
        String str9;
        ArrayList arrayList3;
        Iterator it6;
        zzav zzavVarZzj;
        String str10;
        ContentValues contentValues;
        ArrayMap arrayMap6;
        Iterator it7;
        String strZzc;
        Map mapEmptyMap2;
        Iterator it8;
        int iIntValue3;
        Set set2;
        Integer numValueOf4;
        Iterator it9;
        boolean zZzd2;
        com.google.android.gms.internal.measurement.zzfn zzfnVar;
        zzic zzicVar;
        Integer numValueOf5;
        zzac zzacVar;
        Integer numValueOf6;
        String str11;
        ArrayMap arrayMap7;
        Cursor cursor2;
        Cursor cursorQuery3;
        Integer numValueOf7;
        List arrayList4;
        ArrayMap arrayMap8;
        int i5;
        Cursor cursorQuery4;
        List arrayList5;
        String str12 = "current_results";
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zza = str;
        this.zzb = new HashSet();
        this.zzc = new ArrayMap();
        this.zzd = l;
        this.zze = l2;
        Iterator it10 = list.iterator();
        while (true) {
            i = 0;
            i2 = 1;
            if (!it10.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(((com.google.android.gms.internal.measurement.zzhs) it10.next()).zzd())) {
                z2 = true;
                break;
            }
        }
        zzpu.zza();
        zzic zzicVar2 = this.zzu;
        boolean zZzp = zzicVar2.zzc().zzp(this.zza, zzfy.zzaF);
        zzpu.zza();
        boolean zZzp2 = zzicVar2.zzc().zzp(this.zza, zzfy.zzaE);
        if (z2) {
            zzav zzavVarZzj2 = this.zzg.zzj();
            String str13 = this.zza;
            zzavVarZzj2.zzaw();
            zzavVarZzj2.zzg();
            Preconditions.checkNotEmpty(str13);
            ?? contentValues2 = new ContentValues();
            ?? r6 = 0;
            contentValues2.put("current_session_count", r6);
            try {
                r6 = "events";
                zzavVarZzj2.zze().update("events", contentValues2, "app_id = ?", new String[]{str13});
                r5 = "events";
            } catch (SQLiteException e) {
                zzavVarZzj2.zzu.zzaV().zzb().zzc("Error resetting session-scoped event counts. appId", zzgu.zzl(str13), e);
                r5 = r6;
            }
        }
        Map mapEmptyMap3 = Collections.emptyMap();
        String str14 = "Failed to merge filter. appId";
        String str15 = "audience_id";
        if (zZzp2 && zZzp) {
            zzav zzavVarZzj3 = this.zzg.zzj();
            String str16 = this.zza;
            Preconditions.checkNotEmpty(str16);
            ArrayMap arrayMap9 = new ArrayMap();
            try {
                try {
                    cursorQuery4 = zzavVarZzj3.zze().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str16}, null, null, null);
                    try {
                        if (cursorQuery4.moveToFirst()) {
                            while (true) {
                                try {
                                    com.google.android.gms.internal.measurement.zzff zzffVar = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpk.zzw(com.google.android.gms.internal.measurement.zzff.zzn(), cursorQuery4.getBlob(i2))).zzbc();
                                    if (zzffVar.zzg()) {
                                        Integer numValueOf8 = Integer.valueOf(cursorQuery4.getInt(i));
                                        List list6 = (List) arrayMap9.get(numValueOf8);
                                        if (list6 == null) {
                                            arrayList5 = new ArrayList();
                                            arrayMap9.put(numValueOf8, arrayList5);
                                        } else {
                                            arrayList5 = list6;
                                        }
                                        arrayList5.add(zzffVar);
                                    }
                                } catch (IOException e2) {
                                    zzavVarZzj3.zzu.zzaV().zzb().zzc("Failed to merge filter. appId", zzgu.zzl(str16), e2);
                                }
                                if (!cursorQuery4.moveToNext()) {
                                    break;
                                }
                                i = 0;
                                i2 = 1;
                            }
                            if (cursorQuery4 != null) {
                                cursorQuery4.close();
                            }
                            map = arrayMap9;
                        } else {
                            mapEmptyMap3 = Collections.emptyMap();
                            if (cursorQuery4 != null) {
                                cursorQuery4.close();
                            }
                            map = mapEmptyMap3;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        zzavVarZzj3.zzu.zzaV().zzb().zzc("Database error querying filters. appId", zzgu.zzl(str16), e);
                        mapEmptyMap3 = Collections.emptyMap();
                        if (cursorQuery4 != null) {
                        }
                        map = mapEmptyMap3;
                        zzav zzavVarZzj4 = this.zzg.zzj();
                        String str17 = this.zza;
                        zzavVarZzj4.zzaw();
                        zzavVarZzj4.zzg();
                        Preconditions.checkNotEmpty(str17);
                        cursorQuery = zzavVarZzj4.zze().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str17}, null, null, null);
                        try {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    arrayMap8 = new ArrayMap();
                                    while (true) {
                                        i5 = cursorQuery.getInt(0);
                                        try {
                                            arrayMap8.put(Integer.valueOf(i5), (com.google.android.gms.internal.measurement.zzii) ((com.google.android.gms.internal.measurement.zzih) zzpk.zzw(com.google.android.gms.internal.measurement.zzii.zzi(), cursorQuery.getBlob(1))).zzbc());
                                        } catch (IOException e4) {
                                            zzavVarZzj4.zzu.zzaV().zzb().zzd("Failed to merge filter results. appId, audienceId, error", zzgu.zzl(str17), Integer.valueOf(i5), e4);
                                        }
                                        try {
                                            if (!cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            arrayMap8 = arrayMap8;
                                            str15 = str15;
                                        } catch (SQLiteException e5) {
                                            e = e5;
                                            zzavVarZzj4.zzu.zzaV().zzb().zzc("Database error querying filter results. appId", zzgu.zzl(str17), e);
                                            Map mapEmptyMap4 = Collections.emptyMap();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map2 = mapEmptyMap4;
                                        }
                                    }
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    map2 = arrayMap8;
                                } else {
                                    Map mapEmptyMap5 = Collections.emptyMap();
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    map2 = mapEmptyMap5;
                                    str15 = "audience_id";
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e6) {
                            e = e6;
                            str15 = "audience_id";
                        }
                        if (map2.isEmpty()) {
                            str2 = "Failed to merge filter. appId";
                        } else {
                            HashSet hashSet = new HashSet(map2.keySet());
                            if (z2) {
                                String str18 = this.zza;
                                zzav zzavVarZzj5 = this.zzg.zzj();
                                str4 = this.zza;
                                zzavVarZzj5.zzaw();
                                zzavVarZzj5.zzg();
                                Preconditions.checkNotEmpty(str4);
                                arrayMap2 = new ArrayMap();
                                Zze = zzavVarZzj5.zze();
                                try {
                                    try {
                                        i4 = 0;
                                        cursorRawQuery = Zze.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str4, str4});
                                        try {
                                            if (cursorRawQuery.moveToFirst()) {
                                                while (true) {
                                                    numValueOf = Integer.valueOf(cursorRawQuery.getInt(i4));
                                                    arrayList = (List) arrayMap2.get(numValueOf);
                                                    if (arrayList == null) {
                                                        arrayList = new ArrayList();
                                                        arrayMap2.put(numValueOf, arrayList);
                                                    }
                                                    arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                    if (!cursorRawQuery.moveToNext()) {
                                                        break;
                                                    }
                                                    i4 = 0;
                                                }
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                            } else {
                                                arrayMap2 = Collections.emptyMap();
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                            }
                                        } catch (SQLiteException e7) {
                                            e = e7;
                                            zzavVarZzj5.zzu.zzaV().zzb().zzc("Database error querying scoped filters. appId", zzgu.zzl(str4), e);
                                            arrayMap2 = Collections.emptyMap();
                                            if (cursorRawQuery != null) {
                                            }
                                            Preconditions.checkNotEmpty(str18);
                                            Preconditions.checkNotNull(map2);
                                            arrayMap3 = new ArrayMap();
                                            if (!map2.isEmpty()) {
                                                it2 = map2.keySet().iterator();
                                                while (it2.hasNext()) {
                                                    int iIntValue4 = ((Integer) it2.next()).intValue();
                                                    Integer numValueOf9 = Integer.valueOf(iIntValue4);
                                                    zziiVar2 = (com.google.android.gms.internal.measurement.zzii) map2.get(numValueOf9);
                                                    list4 = (List) arrayMap2.get(numValueOf9);
                                                    if (list4 != null) {
                                                    }
                                                    map4 = arrayMap2;
                                                    it3 = it2;
                                                    arrayMap3.put(numValueOf9, zziiVar2);
                                                    arrayMap2 = map4;
                                                    it2 = it3;
                                                }
                                            }
                                            map3 = arrayMap3;
                                            it = hashSet.iterator();
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(Integer.valueOf(iIntValue));
                                                bitSet = new BitSet();
                                                bitSet2 = new BitSet();
                                                arrayMap = new ArrayMap();
                                                if (zziiVar != null) {
                                                    for (com.google.android.gms.internal.measurement.zzhq zzhqVar : zziiVar.zze()) {
                                                        if (zzhqVar.zza()) {
                                                            Integer numValueOf10 = Integer.valueOf(zzhqVar.zzb());
                                                            if (zzhqVar.zzc()) {
                                                                lValueOf = Long.valueOf(zzhqVar.zzd());
                                                            } else {
                                                                lValueOf = null;
                                                            }
                                                            arrayMap.put(numValueOf10, lValueOf);
                                                        }
                                                    }
                                                }
                                                ArrayMap arrayMap10 = new ArrayMap();
                                                if (zziiVar != null) {
                                                    for (com.google.android.gms.internal.measurement.zzik zzikVar : zziiVar.zzg()) {
                                                        if (!zzikVar.zza()) {
                                                        }
                                                    }
                                                }
                                                Map map5 = map3;
                                                if (zziiVar != null) {
                                                    i3 = 0;
                                                    while (i3 < zziiVar.zzb() * 64) {
                                                        if (zzpk.zzn(zziiVar.zza(), i3)) {
                                                            str3 = str14;
                                                            this.zzu.zzaV().zzk().zzc("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                                                            bitSet2.set(i3);
                                                            if (zzpk.zzn(zziiVar.zzc(), i3)) {
                                                                bitSet.set(i3);
                                                            }
                                                            i3++;
                                                            str14 = str3;
                                                        } else {
                                                            str3 = str14;
                                                        }
                                                        arrayMap.remove(Integer.valueOf(i3));
                                                        i3++;
                                                        str14 = str3;
                                                    }
                                                }
                                                String str19 = str14;
                                                Integer numValueOf11 = Integer.valueOf(iIntValue);
                                                com.google.android.gms.internal.measurement.zzii zziiVar3 = (com.google.android.gms.internal.measurement.zzii) map2.get(numValueOf11);
                                                if (!zZzp2) {
                                                }
                                                this.zzc.put(Integer.valueOf(iIntValue), new zzy(this, this.zza, zziiVar3, bitSet, bitSet2, arrayMap, arrayMap10, null));
                                                str14 = str19;
                                                map = map;
                                                map3 = map5;
                                                map2 = map2;
                                            }
                                            str2 = str14;
                                            str5 = str15;
                                            if (!list.isEmpty()) {
                                                zzzVar = new zzz(this, null);
                                                arrayMap4 = new ArrayMap();
                                                it4 = list.iterator();
                                                while (it4.hasNext()) {
                                                    zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it4.next();
                                                    zzhsVarZza = zzzVar.zza(this.zza, zzhsVar);
                                                    if (zzhsVarZza != null) {
                                                        zzpgVar = this.zzg;
                                                        zzbcVarZzaf = zzpgVar.zzj().zzaf(this.zza, zzhsVar, zzhsVarZza.zzd());
                                                        zzpgVar.zzj().zzh(zzbcVarZzaf);
                                                        if (z) {
                                                            continue;
                                                        } else {
                                                            j = zzbcVarZzaf.zzc;
                                                            strZzd = zzhsVarZza.zzd();
                                                            mapEmptyMap = (Map) arrayMap4.get(strZzd);
                                                            if (mapEmptyMap == null) {
                                                                zzav zzavVarZzj6 = zzpgVar.zzj();
                                                                str7 = this.zza;
                                                                zzavVarZzj6.zzaw();
                                                                zzavVarZzj6.zzg();
                                                                Preconditions.checkNotEmpty(str7);
                                                                Preconditions.checkNotEmpty(strZzd);
                                                                arrayMap5 = new ArrayMap();
                                                                SQLiteDatabase sQLiteDatabaseZze = zzavVarZzj6.zze();
                                                                try {
                                                                    try {
                                                                        String[] strArr = new String[2];
                                                                        str8 = str5;
                                                                        try {
                                                                            strArr[0] = str8;
                                                                            strArr[1] = "data";
                                                                            str5 = str8;
                                                                            str6 = str12;
                                                                            try {
                                                                                cursorQuery2 = sQLiteDatabaseZze.query("event_filters", strArr, "app_id=? AND event_name=?", new String[]{str7, strZzd}, null, null, null);
                                                                                try {
                                                                                    try {
                                                                                        if (cursorQuery2.moveToFirst()) {
                                                                                            while (true) {
                                                                                                try {
                                                                                                    com.google.android.gms.internal.measurement.zzff zzffVar2 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpk.zzw(com.google.android.gms.internal.measurement.zzff.zzn(), cursorQuery2.getBlob(1))).zzbc();
                                                                                                    numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                    list5 = (List) arrayMap5.get(numValueOf3);
                                                                                                    if (list5 == null) {
                                                                                                        zzbcVarZzaf = zzbcVarZzaf;
                                                                                                        try {
                                                                                                            arrayList2 = new ArrayList();
                                                                                                            arrayMap5.put(numValueOf3, arrayList2);
                                                                                                        } catch (SQLiteException e8) {
                                                                                                            e = e8;
                                                                                                            zzavVarZzj6.zzu.zzaV().zzb().zzc(r8, zzgu.zzl(str7), e);
                                                                                                            mapEmptyMap = Collections.emptyMap();
                                                                                                            if (cursorQuery2 != null) {
                                                                                                                cursorQuery2.close();
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        zzbcVarZzaf = zzbcVarZzaf;
                                                                                                        arrayList2 = list5;
                                                                                                    }
                                                                                                    arrayList2.add(zzffVar2);
                                                                                                } catch (IOException e9) {
                                                                                                    zzbcVarZzaf = zzbcVarZzaf;
                                                                                                    zzavVarZzj6.zzu.zzaV().zzb().zzc(str2, zzgu.zzl(str7), e9);
                                                                                                }
                                                                                                if (!cursorQuery2.moveToNext()) {
                                                                                                    break;
                                                                                                }
                                                                                                zzbcVarZzaf = zzbcVarZzaf;
                                                                                            }
                                                                                            if (cursorQuery2 != null) {
                                                                                                cursorQuery2.close();
                                                                                            }
                                                                                            mapEmptyMap = arrayMap5;
                                                                                        } else {
                                                                                            zzbcVarZzaf = zzbcVarZzaf;
                                                                                            mapEmptyMap = Collections.emptyMap();
                                                                                            if (cursorQuery2 != null) {
                                                                                                cursorQuery2.close();
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th2) {
                                                                                        th = th2;
                                                                                        if (cursorQuery2 != null) {
                                                                                            cursorQuery2.close();
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                } catch (SQLiteException e10) {
                                                                                    e = e10;
                                                                                    zzbcVarZzaf = zzbcVarZzaf;
                                                                                }
                                                                            } catch (SQLiteException e11) {
                                                                                e = e11;
                                                                                cursorQuery2 = null;
                                                                                zzavVarZzj6.zzu.zzaV().zzb().zzc(r8, zzgu.zzl(str7), e);
                                                                                mapEmptyMap = Collections.emptyMap();
                                                                                if (cursorQuery2 != null) {
                                                                                    cursorQuery2.close();
                                                                                }
                                                                                arrayMap4.put(strZzd, mapEmptyMap);
                                                                                it5 = mapEmptyMap.keySet().iterator();
                                                                                while (it5.hasNext()) {
                                                                                    iIntValue2 = ((Integer) it5.next()).intValue();
                                                                                    set = this.zzb;
                                                                                    numValueOf2 = Integer.valueOf(iIntValue2);
                                                                                    if (set.contains(numValueOf2)) {
                                                                                        this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", numValueOf2);
                                                                                    } else {
                                                                                        zZzd = true;
                                                                                        for (com.google.android.gms.internal.measurement.zzff zzffVar3 : (List) mapEmptyMap.get(numValueOf2)) {
                                                                                            zzaaVar = new zzaa(this, this.zza, iIntValue2, zzffVar3);
                                                                                            zZzd = zzaaVar.zzd(this.zzd, this.zze, zzhsVarZza, j, zzbcVarZzaf, zzd(iIntValue2, zzffVar3.zzb()));
                                                                                            if (!zZzd) {
                                                                                                this.zzb.add(Integer.valueOf(iIntValue2));
                                                                                                break;
                                                                                            }
                                                                                            zzc(Integer.valueOf(iIntValue2)).zza(zzaaVar);
                                                                                        }
                                                                                        if (!zZzd) {
                                                                                            this.zzb.add(Integer.valueOf(iIntValue2));
                                                                                        }
                                                                                    }
                                                                                }
                                                                                zzzVar = zzzVar;
                                                                                it4 = it4;
                                                                                str12 = str6;
                                                                            }
                                                                        } catch (SQLiteException e12) {
                                                                            e = e12;
                                                                            str5 = str8;
                                                                            str6 = str12;
                                                                            cursorQuery2 = null;
                                                                            zzavVarZzj6.zzu.zzaV().zzb().zzc(r8, zzgu.zzl(str7), e);
                                                                            mapEmptyMap = Collections.emptyMap();
                                                                            if (cursorQuery2 != null) {
                                                                                cursorQuery2.close();
                                                                            }
                                                                            arrayMap4.put(strZzd, mapEmptyMap);
                                                                            it5 = mapEmptyMap.keySet().iterator();
                                                                            while (it5.hasNext()) {
                                                                                iIntValue2 = ((Integer) it5.next()).intValue();
                                                                                set = this.zzb;
                                                                                numValueOf2 = Integer.valueOf(iIntValue2);
                                                                                if (set.contains(numValueOf2)) {
                                                                                    this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", numValueOf2);
                                                                                } else {
                                                                                    zZzd = true;
                                                                                    while (r5.hasNext()) {
                                                                                        zzaaVar = new zzaa(this, this.zza, iIntValue2, zzffVar3);
                                                                                        zZzd = zzaaVar.zzd(this.zzd, this.zze, zzhsVarZza, j, zzbcVarZzaf, zzd(iIntValue2, zzffVar3.zzb()));
                                                                                        if (!zZzd) {
                                                                                            this.zzb.add(Integer.valueOf(iIntValue2));
                                                                                            break;
                                                                                        }
                                                                                        zzc(Integer.valueOf(iIntValue2)).zza(zzaaVar);
                                                                                    }
                                                                                    if (!zZzd) {
                                                                                        this.zzb.add(Integer.valueOf(iIntValue2));
                                                                                    }
                                                                                }
                                                                            }
                                                                            zzzVar = zzzVar;
                                                                            it4 = it4;
                                                                            str12 = str6;
                                                                        }
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        cursorQuery2 = null;
                                                                    }
                                                                } catch (SQLiteException e13) {
                                                                    e = e13;
                                                                }
                                                                arrayMap4.put(strZzd, mapEmptyMap);
                                                            } else {
                                                                zzbcVarZzaf = zzbcVarZzaf;
                                                                str6 = str12;
                                                            }
                                                            it5 = mapEmptyMap.keySet().iterator();
                                                            while (it5.hasNext()) {
                                                                iIntValue2 = ((Integer) it5.next()).intValue();
                                                                set = this.zzb;
                                                                numValueOf2 = Integer.valueOf(iIntValue2);
                                                                if (set.contains(numValueOf2)) {
                                                                    this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", numValueOf2);
                                                                } else {
                                                                    zZzd = true;
                                                                    while (r5.hasNext()) {
                                                                        zzaaVar = new zzaa(this, this.zza, iIntValue2, zzffVar3);
                                                                        zZzd = zzaaVar.zzd(this.zzd, this.zze, zzhsVarZza, j, zzbcVarZzaf, zzd(iIntValue2, zzffVar3.zzb()));
                                                                        if (!zZzd) {
                                                                            this.zzb.add(Integer.valueOf(iIntValue2));
                                                                            break;
                                                                        }
                                                                        zzc(Integer.valueOf(iIntValue2)).zza(zzaaVar);
                                                                    }
                                                                    if (!zZzd) {
                                                                        this.zzb.add(Integer.valueOf(iIntValue2));
                                                                    }
                                                                }
                                                            }
                                                            zzzVar = zzzVar;
                                                            it4 = it4;
                                                            str12 = str6;
                                                        }
                                                    }
                                                }
                                            }
                                            str9 = str12;
                                            if (z) {
                                                return new ArrayList();
                                            }
                                            if (!list2.isEmpty()) {
                                                arrayMap6 = new ArrayMap();
                                                it7 = list2.iterator();
                                                while (it7.hasNext()) {
                                                    com.google.android.gms.internal.measurement.zziu zziuVar = (com.google.android.gms.internal.measurement.zziu) it7.next();
                                                    strZzc = zziuVar.zzc();
                                                    mapEmptyMap2 = (Map) arrayMap6.get(strZzc);
                                                    if (mapEmptyMap2 == null) {
                                                        zzav zzavVarZzj7 = this.zzg.zzj();
                                                        str11 = this.zza;
                                                        zzavVarZzj7.zzaw();
                                                        zzavVarZzj7.zzg();
                                                        Preconditions.checkNotEmpty(str11);
                                                        Preconditions.checkNotEmpty(strZzc);
                                                        arrayMap7 = new ArrayMap();
                                                        SQLiteDatabase sQLiteDatabaseZze2 = zzavVarZzj7.zze();
                                                        try {
                                                            try {
                                                                String[] strArr2 = new String[2];
                                                                try {
                                                                    strArr2[0] = str5;
                                                                    strArr2[1] = "data";
                                                                    String[] strArr3 = new String[2];
                                                                    strArr3[0] = str11;
                                                                    strArr3[1] = strZzc;
                                                                    cursorQuery3 = sQLiteDatabaseZze2.query("property_filters", strArr2, "app_id=? AND property_name=?", strArr3, null, null, null);
                                                                    try {
                                                                        try {
                                                                            if (cursorQuery3.moveToFirst()) {
                                                                                do {
                                                                                    try {
                                                                                        com.google.android.gms.internal.measurement.zzfn zzfnVar2 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpk.zzw(com.google.android.gms.internal.measurement.zzfn.zzi(), cursorQuery3.getBlob(1))).zzbc();
                                                                                        try {
                                                                                            numValueOf7 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                            arrayList4 = (List) arrayMap7.get(numValueOf7);
                                                                                            if (arrayList4 == null) {
                                                                                                arrayList4 = new ArrayList();
                                                                                                arrayMap7.put(numValueOf7, arrayList4);
                                                                                            }
                                                                                            arrayList4.add(zzfnVar2);
                                                                                        } catch (SQLiteException e14) {
                                                                                            e = e14;
                                                                                            zzavVarZzj7.zzu.zzaV().zzb().zzc("Database error querying filters. appId", zzgu.zzl(str11), e);
                                                                                            mapEmptyMap2 = Collections.emptyMap();
                                                                                            if (cursorQuery3 != null) {
                                                                                                cursorQuery3.close();
                                                                                            }
                                                                                        }
                                                                                    } catch (IOException e15) {
                                                                                        zzavVarZzj7.zzu.zzaV().zzb().zzc("Failed to merge filter", zzgu.zzl(str11), e15);
                                                                                    }
                                                                                } while (cursorQuery3.moveToNext());
                                                                                if (cursorQuery3 != null) {
                                                                                    cursorQuery3.close();
                                                                                }
                                                                                mapEmptyMap2 = arrayMap7;
                                                                            } else {
                                                                                mapEmptyMap2 = Collections.emptyMap();
                                                                                if (cursorQuery3 != null) {
                                                                                    cursorQuery3.close();
                                                                                }
                                                                            }
                                                                        } catch (SQLiteException e16) {
                                                                            e = e16;
                                                                        }
                                                                        arrayMap6.put(strZzc, mapEmptyMap2);
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        cursor2 = cursorQuery3;
                                                                        if (cursor2 != null) {
                                                                            cursor2.close();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } catch (SQLiteException e17) {
                                                                    e = e17;
                                                                    cursorQuery3 = null;
                                                                    zzavVarZzj7.zzu.zzaV().zzb().zzc("Database error querying filters. appId", zzgu.zzl(str11), e);
                                                                    mapEmptyMap2 = Collections.emptyMap();
                                                                    if (cursorQuery3 != null) {
                                                                        cursorQuery3.close();
                                                                    }
                                                                    arrayMap6.put(strZzc, mapEmptyMap2);
                                                                    it8 = mapEmptyMap2.keySet().iterator();
                                                                    while (it8.hasNext()) {
                                                                        iIntValue3 = ((Integer) it8.next()).intValue();
                                                                        set2 = this.zzb;
                                                                        numValueOf4 = Integer.valueOf(iIntValue3);
                                                                        if (set2.contains(numValueOf4)) {
                                                                            this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", numValueOf4);
                                                                            break;
                                                                        }
                                                                        it9 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                                                                        zZzd2 = true;
                                                                        while (true) {
                                                                            if (it9.hasNext()) {
                                                                                zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it9.next();
                                                                                zzicVar = this.zzu;
                                                                                if (Log.isLoggable(zzicVar.zzaV().zzn(), 2)) {
                                                                                    zzgs zzgsVarZzk = zzicVar.zzaV().zzk();
                                                                                    Integer numValueOf12 = Integer.valueOf(iIntValue3);
                                                                                    if (zzfnVar.zza()) {
                                                                                        numValueOf6 = Integer.valueOf(zzfnVar.zzb());
                                                                                    } else {
                                                                                        numValueOf6 = null;
                                                                                    }
                                                                                    zzgsVarZzk.zzd("Evaluating filter. audience, filter, property", numValueOf12, numValueOf6, zzicVar.zzl().zzc(zzfnVar.zzc()));
                                                                                    zzicVar.zzaV().zzk().zzb("Filter definition", this.zzg.zzp().zzk(zzfnVar));
                                                                                }
                                                                                if (zzfnVar.zza()) {
                                                                                }
                                                                                zzgs zzgsVarZze = zzicVar.zzaV().zze();
                                                                                Object objZzl = zzgu.zzl(this.zza);
                                                                                if (zzfnVar.zza()) {
                                                                                    numValueOf5 = Integer.valueOf(zzfnVar.zzb());
                                                                                } else {
                                                                                    numValueOf5 = null;
                                                                                }
                                                                                zzgsVarZze.zzc("Invalid property filter ID. appId, id", objZzl, String.valueOf(numValueOf5));
                                                                                this.zzb.add(Integer.valueOf(iIntValue3));
                                                                                mapEmptyMap2 = mapEmptyMap2;
                                                                            } else {
                                                                                mapEmptyMap2 = mapEmptyMap2;
                                                                            }
                                                                            if (!zZzd2) {
                                                                                this.zzb.add(Integer.valueOf(iIntValue3));
                                                                            }
                                                                            mapEmptyMap2 = mapEmptyMap2;
                                                                            zzc(Integer.valueOf(iIntValue3)).zza(zzacVar);
                                                                            mapEmptyMap2 = mapEmptyMap2;
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                cursor2 = null;
                                                            }
                                                        } catch (SQLiteException e18) {
                                                            e = e18;
                                                        }
                                                    }
                                                    it8 = mapEmptyMap2.keySet().iterator();
                                                    while (it8.hasNext()) {
                                                        iIntValue3 = ((Integer) it8.next()).intValue();
                                                        set2 = this.zzb;
                                                        numValueOf4 = Integer.valueOf(iIntValue3);
                                                        if (set2.contains(numValueOf4)) {
                                                            this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", numValueOf4);
                                                            break;
                                                            break;
                                                        }
                                                        it9 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                                                        zZzd2 = true;
                                                        while (true) {
                                                            if (it9.hasNext()) {
                                                                zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it9.next();
                                                                zzicVar = this.zzu;
                                                                if (Log.isLoggable(zzicVar.zzaV().zzn(), 2)) {
                                                                    zzgs zzgsVarZzk2 = zzicVar.zzaV().zzk();
                                                                    Integer numValueOf13 = Integer.valueOf(iIntValue3);
                                                                    if (zzfnVar.zza()) {
                                                                        numValueOf6 = Integer.valueOf(zzfnVar.zzb());
                                                                    } else {
                                                                        numValueOf6 = null;
                                                                    }
                                                                    zzgsVarZzk2.zzd("Evaluating filter. audience, filter, property", numValueOf13, numValueOf6, zzicVar.zzl().zzc(zzfnVar.zzc()));
                                                                    zzicVar.zzaV().zzk().zzb("Filter definition", this.zzg.zzp().zzk(zzfnVar));
                                                                }
                                                                if (zzfnVar.zza()) {
                                                                }
                                                                zzgs zzgsVarZze2 = zzicVar.zzaV().zze();
                                                                Object objZzl2 = zzgu.zzl(this.zza);
                                                                if (zzfnVar.zza()) {
                                                                    numValueOf5 = Integer.valueOf(zzfnVar.zzb());
                                                                } else {
                                                                    numValueOf5 = null;
                                                                }
                                                                zzgsVarZze2.zzc("Invalid property filter ID. appId, id", objZzl2, String.valueOf(numValueOf5));
                                                                this.zzb.add(Integer.valueOf(iIntValue3));
                                                                mapEmptyMap2 = mapEmptyMap2;
                                                            } else {
                                                                mapEmptyMap2 = mapEmptyMap2;
                                                            }
                                                            if (!zZzd2) {
                                                                this.zzb.add(Integer.valueOf(iIntValue3));
                                                            }
                                                            mapEmptyMap2 = mapEmptyMap2;
                                                            zzc(Integer.valueOf(iIntValue3)).zza(zzacVar);
                                                            mapEmptyMap2 = mapEmptyMap2;
                                                        }
                                                    }
                                                }
                                            }
                                            arrayList3 = new ArrayList();
                                            Set setKeySet = this.zzc.keySet();
                                            setKeySet.removeAll(this.zzb);
                                            it6 = setKeySet.iterator();
                                            while (it6.hasNext()) {
                                                int iIntValue5 = ((Integer) it6.next()).intValue();
                                                Map map6 = this.zzc;
                                                Integer numValueOf14 = Integer.valueOf(iIntValue5);
                                                zzy zzyVar = (zzy) map6.get(numValueOf14);
                                                Preconditions.checkNotNull(zzyVar);
                                                com.google.android.gms.internal.measurement.zzhg zzhgVarZzb = zzyVar.zzb(iIntValue5);
                                                arrayList3.add(zzhgVarZzb);
                                                zzavVarZzj = this.zzg.zzj();
                                                str10 = this.zza;
                                                com.google.android.gms.internal.measurement.zzii zziiVarZzc = zzhgVarZzb.zzc();
                                                zzavVarZzj.zzaw();
                                                zzavVarZzj.zzg();
                                                Preconditions.checkNotEmpty(str10);
                                                Preconditions.checkNotNull(zziiVarZzc);
                                                byte[] bArrZzcc = zziiVarZzc.zzcc();
                                                contentValues = new ContentValues();
                                                contentValues.put("app_id", str10);
                                                String str20 = str5;
                                                contentValues.put(str20, numValueOf14);
                                                String str21 = str9;
                                                contentValues.put(str21, bArrZzcc);
                                                try {
                                                    try {
                                                        if (zzavVarZzj.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                            zzavVarZzj.zzu.zzaV().zzb().zzb("Failed to insert filter results (got -1). appId", zzgu.zzl(str10));
                                                        }
                                                    } catch (SQLiteException e19) {
                                                        e = e19;
                                                        zzavVarZzj.zzu.zzaV().zzb().zzc("Error storing filter results. appId", zzgu.zzl(str10), e);
                                                    }
                                                } catch (SQLiteException e20) {
                                                    e = e20;
                                                }
                                                str9 = str21;
                                                str5 = str20;
                                            }
                                            return arrayList3;
                                        }
                                    } catch (SQLiteException e21) {
                                        e = e21;
                                        cursorRawQuery = null;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        Zze = 0;
                                        if (Zze != 0) {
                                            Zze.close();
                                        }
                                        throw th;
                                    }
                                    Preconditions.checkNotEmpty(str18);
                                    Preconditions.checkNotNull(map2);
                                    arrayMap3 = new ArrayMap();
                                    if (!map2.isEmpty()) {
                                        it2 = map2.keySet().iterator();
                                        while (it2.hasNext()) {
                                            int iIntValue6 = ((Integer) it2.next()).intValue();
                                            Integer numValueOf15 = Integer.valueOf(iIntValue6);
                                            zziiVar2 = (com.google.android.gms.internal.measurement.zzii) map2.get(numValueOf15);
                                            list4 = (List) arrayMap2.get(numValueOf15);
                                            if (list4 != null) {
                                            }
                                            map4 = arrayMap2;
                                            it3 = it2;
                                            arrayMap3.put(numValueOf15, zziiVar2);
                                            arrayMap2 = map4;
                                            it2 = it3;
                                        }
                                    }
                                    map3 = arrayMap3;
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            } else {
                                map3 = map2;
                            }
                            it = hashSet.iterator();
                            while (it.hasNext()) {
                                iIntValue = ((Integer) it.next()).intValue();
                                zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(Integer.valueOf(iIntValue));
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                arrayMap = new ArrayMap();
                                if (zziiVar != null) {
                                    while (r2.hasNext()) {
                                        if (zzhqVar.zza()) {
                                            Integer numValueOf16 = Integer.valueOf(zzhqVar.zzb());
                                            if (zzhqVar.zzc()) {
                                                lValueOf = Long.valueOf(zzhqVar.zzd());
                                            } else {
                                                lValueOf = null;
                                            }
                                            arrayMap.put(numValueOf16, lValueOf);
                                        }
                                    }
                                }
                                ArrayMap arrayMap11 = new ArrayMap();
                                if (zziiVar != null) {
                                    while (r2.hasNext()) {
                                        if (!zzikVar.zza()) {
                                        }
                                    }
                                }
                                Map map7 = map3;
                                if (zziiVar != null) {
                                    i3 = 0;
                                    while (i3 < zziiVar.zzb() * 64) {
                                        if (zzpk.zzn(zziiVar.zza(), i3)) {
                                            str3 = str14;
                                            this.zzu.zzaV().zzk().zzc("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                                            bitSet2.set(i3);
                                            if (zzpk.zzn(zziiVar.zzc(), i3)) {
                                                bitSet.set(i3);
                                            }
                                            i3++;
                                            str14 = str3;
                                        } else {
                                            str3 = str14;
                                        }
                                        arrayMap.remove(Integer.valueOf(i3));
                                        i3++;
                                        str14 = str3;
                                    }
                                }
                                String str110 = str14;
                                Integer numValueOf17 = Integer.valueOf(iIntValue);
                                com.google.android.gms.internal.measurement.zzii zziiVar4 = (com.google.android.gms.internal.measurement.zzii) map2.get(numValueOf17);
                                if (!zZzp2) {
                                }
                                this.zzc.put(Integer.valueOf(iIntValue), new zzy(this, this.zza, zziiVar4, bitSet, bitSet2, arrayMap, arrayMap11, null));
                                str14 = str110;
                                map = map;
                                map3 = map7;
                                map2 = map2;
                            }
                            str2 = str14;
                        }
                        str5 = str15;
                        if (!list.isEmpty()) {
                            zzzVar = new zzz(this, null);
                            arrayMap4 = new ArrayMap();
                            it4 = list.iterator();
                            while (it4.hasNext()) {
                                zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it4.next();
                                zzhsVarZza = zzzVar.zza(this.zza, zzhsVar);
                                if (zzhsVarZza != null) {
                                    zzpgVar = this.zzg;
                                    zzbcVarZzaf = zzpgVar.zzj().zzaf(this.zza, zzhsVar, zzhsVarZza.zzd());
                                    zzpgVar.zzj().zzh(zzbcVarZzaf);
                                    if (z) {
                                        j = zzbcVarZzaf.zzc;
                                        strZzd = zzhsVarZza.zzd();
                                        mapEmptyMap = (Map) arrayMap4.get(strZzd);
                                        if (mapEmptyMap == null) {
                                            zzav zzavVarZzj8 = zzpgVar.zzj();
                                            str7 = this.zza;
                                            zzavVarZzj8.zzaw();
                                            zzavVarZzj8.zzg();
                                            Preconditions.checkNotEmpty(str7);
                                            Preconditions.checkNotEmpty(strZzd);
                                            arrayMap5 = new ArrayMap();
                                            SQLiteDatabase sQLiteDatabaseZze3 = zzavVarZzj8.zze();
                                            String[] strArr4 = new String[2];
                                            str8 = str5;
                                            strArr4[0] = str8;
                                            strArr4[1] = "data";
                                            str5 = str8;
                                            str6 = str12;
                                            cursorQuery2 = sQLiteDatabaseZze3.query("event_filters", strArr4, "app_id=? AND event_name=?", new String[]{str7, strZzd}, null, null, null);
                                            if (cursorQuery2.moveToFirst()) {
                                                while (true) {
                                                    com.google.android.gms.internal.measurement.zzff zzffVar4 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpk.zzw(com.google.android.gms.internal.measurement.zzff.zzn(), cursorQuery2.getBlob(1))).zzbc();
                                                    numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                                    list5 = (List) arrayMap5.get(numValueOf3);
                                                    if (list5 == null) {
                                                        zzbcVarZzaf = zzbcVarZzaf;
                                                        arrayList2 = new ArrayList();
                                                        arrayMap5.put(numValueOf3, arrayList2);
                                                    } else {
                                                        zzbcVarZzaf = zzbcVarZzaf;
                                                        arrayList2 = list5;
                                                    }
                                                    arrayList2.add(zzffVar4);
                                                    if (!cursorQuery2.moveToNext()) {
                                                        break;
                                                        break;
                                                    }
                                                    zzbcVarZzaf = zzbcVarZzaf;
                                                }
                                                if (cursorQuery2 != null) {
                                                    cursorQuery2.close();
                                                }
                                                mapEmptyMap = arrayMap5;
                                            } else {
                                                zzbcVarZzaf = zzbcVarZzaf;
                                                mapEmptyMap = Collections.emptyMap();
                                                if (cursorQuery2 != null) {
                                                    cursorQuery2.close();
                                                }
                                            }
                                            arrayMap4.put(strZzd, mapEmptyMap);
                                        } else {
                                            zzbcVarZzaf = zzbcVarZzaf;
                                            str6 = str12;
                                        }
                                        it5 = mapEmptyMap.keySet().iterator();
                                        while (it5.hasNext()) {
                                            iIntValue2 = ((Integer) it5.next()).intValue();
                                            set = this.zzb;
                                            numValueOf2 = Integer.valueOf(iIntValue2);
                                            if (set.contains(numValueOf2)) {
                                                this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", numValueOf2);
                                            } else {
                                                zZzd = true;
                                                while (r5.hasNext()) {
                                                    zzaaVar = new zzaa(this, this.zza, iIntValue2, zzffVar3);
                                                    zZzd = zzaaVar.zzd(this.zzd, this.zze, zzhsVarZza, j, zzbcVarZzaf, zzd(iIntValue2, zzffVar3.zzb()));
                                                    if (!zZzd) {
                                                        this.zzb.add(Integer.valueOf(iIntValue2));
                                                        break;
                                                    }
                                                    zzc(Integer.valueOf(iIntValue2)).zza(zzaaVar);
                                                }
                                                if (!zZzd) {
                                                    this.zzb.add(Integer.valueOf(iIntValue2));
                                                }
                                            }
                                        }
                                        zzzVar = zzzVar;
                                        it4 = it4;
                                        str12 = str6;
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        str9 = str12;
                        if (z) {
                            return new ArrayList();
                        }
                        if (!list2.isEmpty()) {
                            arrayMap6 = new ArrayMap();
                            it7 = list2.iterator();
                            while (it7.hasNext()) {
                                com.google.android.gms.internal.measurement.zziu zziuVar2 = (com.google.android.gms.internal.measurement.zziu) it7.next();
                                strZzc = zziuVar2.zzc();
                                mapEmptyMap2 = (Map) arrayMap6.get(strZzc);
                                if (mapEmptyMap2 == null) {
                                    zzav zzavVarZzj9 = this.zzg.zzj();
                                    str11 = this.zza;
                                    zzavVarZzj9.zzaw();
                                    zzavVarZzj9.zzg();
                                    Preconditions.checkNotEmpty(str11);
                                    Preconditions.checkNotEmpty(strZzc);
                                    arrayMap7 = new ArrayMap();
                                    SQLiteDatabase sQLiteDatabaseZze4 = zzavVarZzj9.zze();
                                    String[] strArr5 = new String[2];
                                    strArr5[0] = str5;
                                    strArr5[1] = "data";
                                    String[] strArr6 = new String[2];
                                    strArr6[0] = str11;
                                    strArr6[1] = strZzc;
                                    cursorQuery3 = sQLiteDatabaseZze4.query("property_filters", strArr5, "app_id=? AND property_name=?", strArr6, null, null, null);
                                    if (cursorQuery3.moveToFirst()) {
                                        do {
                                            com.google.android.gms.internal.measurement.zzfn zzfnVar3 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpk.zzw(com.google.android.gms.internal.measurement.zzfn.zzi(), cursorQuery3.getBlob(1))).zzbc();
                                            numValueOf7 = Integer.valueOf(cursorQuery3.getInt(0));
                                            arrayList4 = (List) arrayMap7.get(numValueOf7);
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                                arrayMap7.put(numValueOf7, arrayList4);
                                            }
                                            arrayList4.add(zzfnVar3);
                                        } while (cursorQuery3.moveToNext());
                                        if (cursorQuery3 != null) {
                                            cursorQuery3.close();
                                        }
                                        mapEmptyMap2 = arrayMap7;
                                    } else {
                                        mapEmptyMap2 = Collections.emptyMap();
                                        if (cursorQuery3 != null) {
                                            cursorQuery3.close();
                                        }
                                    }
                                    arrayMap6.put(strZzc, mapEmptyMap2);
                                }
                                it8 = mapEmptyMap2.keySet().iterator();
                                while (it8.hasNext()) {
                                    iIntValue3 = ((Integer) it8.next()).intValue();
                                    set2 = this.zzb;
                                    numValueOf4 = Integer.valueOf(iIntValue3);
                                    if (set2.contains(numValueOf4)) {
                                        this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", numValueOf4);
                                        break;
                                        break;
                                    }
                                    it9 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                                    zZzd2 = true;
                                    while (true) {
                                        if (it9.hasNext()) {
                                            zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it9.next();
                                            zzicVar = this.zzu;
                                            if (Log.isLoggable(zzicVar.zzaV().zzn(), 2)) {
                                                zzgs zzgsVarZzk3 = zzicVar.zzaV().zzk();
                                                Integer numValueOf18 = Integer.valueOf(iIntValue3);
                                                if (zzfnVar.zza()) {
                                                    numValueOf6 = Integer.valueOf(zzfnVar.zzb());
                                                } else {
                                                    numValueOf6 = null;
                                                }
                                                zzgsVarZzk3.zzd("Evaluating filter. audience, filter, property", numValueOf18, numValueOf6, zzicVar.zzl().zzc(zzfnVar.zzc()));
                                                zzicVar.zzaV().zzk().zzb("Filter definition", this.zzg.zzp().zzk(zzfnVar));
                                            }
                                            if (zzfnVar.zza()) {
                                            }
                                            zzgs zzgsVarZze3 = zzicVar.zzaV().zze();
                                            Object objZzl3 = zzgu.zzl(this.zza);
                                            if (zzfnVar.zza()) {
                                                numValueOf5 = Integer.valueOf(zzfnVar.zzb());
                                            } else {
                                                numValueOf5 = null;
                                            }
                                            zzgsVarZze3.zzc("Invalid property filter ID. appId, id", objZzl3, String.valueOf(numValueOf5));
                                            this.zzb.add(Integer.valueOf(iIntValue3));
                                            mapEmptyMap2 = mapEmptyMap2;
                                        } else {
                                            mapEmptyMap2 = mapEmptyMap2;
                                        }
                                        if (!zZzd2) {
                                            this.zzb.add(Integer.valueOf(iIntValue3));
                                        }
                                        mapEmptyMap2 = mapEmptyMap2;
                                        zzc(Integer.valueOf(iIntValue3)).zza(zzacVar);
                                        mapEmptyMap2 = mapEmptyMap2;
                                    }
                                }
                            }
                        }
                        arrayList3 = new ArrayList();
                        Set setKeySet2 = this.zzc.keySet();
                        setKeySet2.removeAll(this.zzb);
                        it6 = setKeySet2.iterator();
                        while (it6.hasNext()) {
                            int iIntValue7 = ((Integer) it6.next()).intValue();
                            Map map8 = this.zzc;
                            Integer numValueOf19 = Integer.valueOf(iIntValue7);
                            zzy zzyVar2 = (zzy) map8.get(numValueOf19);
                            Preconditions.checkNotNull(zzyVar2);
                            com.google.android.gms.internal.measurement.zzhg zzhgVarZzb2 = zzyVar2.zzb(iIntValue7);
                            arrayList3.add(zzhgVarZzb2);
                            zzavVarZzj = this.zzg.zzj();
                            str10 = this.zza;
                            com.google.android.gms.internal.measurement.zzii zziiVarZzc2 = zzhgVarZzb2.zzc();
                            zzavVarZzj.zzaw();
                            zzavVarZzj.zzg();
                            Preconditions.checkNotEmpty(str10);
                            Preconditions.checkNotNull(zziiVarZzc2);
                            byte[] bArrZzcc2 = zziiVarZzc2.zzcc();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str10);
                            String str22 = str5;
                            contentValues.put(str22, numValueOf19);
                            String str23 = str9;
                            contentValues.put(str23, bArrZzcc2);
                            if (zzavVarZzj.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                zzavVarZzj.zzu.zzaV().zzb().zzb("Failed to insert filter results (got -1). appId", zzgu.zzl(str10));
                            }
                            str9 = str23;
                            str5 = str22;
                        }
                        return arrayList3;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    if (r5 != 0) {
                        r5.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e22) {
                e = e22;
                cursorQuery4 = null;
            } catch (Throwable th9) {
                th = th9;
                r5 = 0;
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
        } else {
            map = mapEmptyMap3;
        }
        zzav zzavVarZzj10 = this.zzg.zzj();
        String str111 = this.zza;
        zzavVarZzj10.zzaw();
        zzavVarZzj10.zzg();
        Preconditions.checkNotEmpty(str111);
        try {
            cursorQuery = zzavVarZzj10.zze().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str111}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                Map mapEmptyMap6 = Collections.emptyMap();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                map2 = mapEmptyMap6;
                str15 = "audience_id";
            } else {
                arrayMap8 = new ArrayMap();
                while (true) {
                    i5 = cursorQuery.getInt(0);
                    arrayMap8.put(Integer.valueOf(i5), (com.google.android.gms.internal.measurement.zzii) ((com.google.android.gms.internal.measurement.zzih) zzpk.zzw(com.google.android.gms.internal.measurement.zzii.zzi(), cursorQuery.getBlob(1))).zzbc());
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    arrayMap8 = arrayMap8;
                    str15 = str15;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                map2 = arrayMap8;
            }
        } catch (SQLiteException e23) {
            e = e23;
            str15 = "audience_id";
            cursorQuery = null;
        } catch (Throwable th10) {
            th = th10;
            cursor = null;
        }
        if (map2.isEmpty()) {
            str2 = "Failed to merge filter. appId";
        } else {
            HashSet hashSet2 = new HashSet(map2.keySet());
            if (z2) {
                String str112 = this.zza;
                zzav zzavVarZzj11 = this.zzg.zzj();
                str4 = this.zza;
                zzavVarZzj11.zzaw();
                zzavVarZzj11.zzg();
                Preconditions.checkNotEmpty(str4);
                arrayMap2 = new ArrayMap();
                Zze = zzavVarZzj11.zze();
                i4 = 0;
                cursorRawQuery = Zze.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str4, str4});
                if (cursorRawQuery.moveToFirst()) {
                    while (true) {
                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(i4));
                        arrayList = (List) arrayMap2.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayMap2.put(numValueOf, arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                        if (!cursorRawQuery.moveToNext()) {
                            break;
                            break;
                        }
                        i4 = 0;
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } else {
                    arrayMap2 = Collections.emptyMap();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
                Preconditions.checkNotEmpty(str112);
                Preconditions.checkNotNull(map2);
                arrayMap3 = new ArrayMap();
                if (!map2.isEmpty()) {
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        int iIntValue8 = ((Integer) it2.next()).intValue();
                        Integer numValueOf110 = Integer.valueOf(iIntValue8);
                        zziiVar2 = (com.google.android.gms.internal.measurement.zzii) map2.get(numValueOf110);
                        list4 = (List) arrayMap2.get(numValueOf110);
                        if (list4 != null || list4.isEmpty()) {
                            map4 = arrayMap2;
                            it3 = it2;
                            arrayMap3.put(numValueOf110, zziiVar2);
                            arrayMap2 = map4;
                            it2 = it3;
                        } else {
                            zzpg zzpgVar2 = this.zzg;
                            map4 = arrayMap2;
                            List listZzq = zzpgVar2.zzp().zzq(zziiVar2.zzc(), list4);
                            if (listZzq.isEmpty()) {
                                arrayMap2 = map4;
                            } else {
                                com.google.android.gms.internal.measurement.zzih zzihVar = (com.google.android.gms.internal.measurement.zzih) zziiVar2.zzcl();
                                zzihVar.zzd();
                                zzihVar.zzc(listZzq);
                                List listZzq2 = zzpgVar2.zzp().zzq(zziiVar2.zza(), list4);
                                zzihVar.zzb();
                                zzihVar.zza(listZzq2);
                                ArrayList arrayList6 = new ArrayList();
                                Iterator it11 = zziiVar2.zze().iterator();
                                while (it11.hasNext()) {
                                    Iterator it12 = it2;
                                    com.google.android.gms.internal.measurement.zzhq zzhqVar2 = (com.google.android.gms.internal.measurement.zzhq) it11.next();
                                    Iterator it13 = it11;
                                    if (!list4.contains(Integer.valueOf(zzhqVar2.zzb()))) {
                                        arrayList6.add(zzhqVar2);
                                    }
                                    it2 = it12;
                                    it11 = it13;
                                }
                                it3 = it2;
                                zzihVar.zzf();
                                zzihVar.zze(arrayList6);
                                ArrayList arrayList7 = new ArrayList();
                                for (com.google.android.gms.internal.measurement.zzik zzikVar2 : zziiVar2.zzg()) {
                                    if (!list4.contains(Integer.valueOf(zzikVar2.zzb()))) {
                                        arrayList7.add(zzikVar2);
                                    }
                                }
                                zzihVar.zzh();
                                zzihVar.zzg(arrayList7);
                                arrayMap3.put(Integer.valueOf(iIntValue8), (com.google.android.gms.internal.measurement.zzii) zzihVar.zzbc());
                                arrayMap2 = map4;
                                it2 = it3;
                            }
                        }
                    }
                }
                map3 = arrayMap3;
            } else {
                map3 = map2;
            }
            it = hashSet2.iterator();
            while (it.hasNext()) {
                iIntValue = ((Integer) it.next()).intValue();
                zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(Integer.valueOf(iIntValue));
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                arrayMap = new ArrayMap();
                if (zziiVar != null && zziiVar.zzf() != 0) {
                    while (r2.hasNext()) {
                        if (zzhqVar.zza()) {
                            Integer numValueOf111 = Integer.valueOf(zzhqVar.zzb());
                            if (zzhqVar.zzc()) {
                                lValueOf = Long.valueOf(zzhqVar.zzd());
                            } else {
                                lValueOf = null;
                            }
                            arrayMap.put(numValueOf111, lValueOf);
                        }
                    }
                }
                ArrayMap arrayMap12 = new ArrayMap();
                if (zziiVar != null && zziiVar.zzh() != 0) {
                    while (r2.hasNext()) {
                        if (!zzikVar.zza() && zzikVar.zzd() > 0) {
                            arrayMap12.put(Integer.valueOf(zzikVar.zzb()), Long.valueOf(zzikVar.zze(zzikVar.zzd() - 1)));
                            map3 = map3;
                        }
                    }
                }
                Map map9 = map3;
                if (zziiVar != null) {
                    i3 = 0;
                    while (i3 < zziiVar.zzb() * 64) {
                        if (zzpk.zzn(zziiVar.zza(), i3)) {
                            str3 = str14;
                            this.zzu.zzaV().zzk().zzc("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (zzpk.zzn(zziiVar.zzc(), i3)) {
                                bitSet.set(i3);
                            }
                            i3++;
                            str14 = str3;
                        } else {
                            str3 = str14;
                        }
                        arrayMap.remove(Integer.valueOf(i3));
                        i3++;
                        str14 = str3;
                    }
                }
                String str113 = str14;
                Integer numValueOf112 = Integer.valueOf(iIntValue);
                com.google.android.gms.internal.measurement.zzii zziiVar5 = (com.google.android.gms.internal.measurement.zzii) map2.get(numValueOf112);
                if (!zZzp2 && zZzp && (list3 = (List) map.get(numValueOf112)) != null && this.zze != null && this.zzd != null) {
                    for (com.google.android.gms.internal.measurement.zzff zzffVar5 : list3) {
                        int iZzb = zzffVar5.zzb();
                        long jLongValue = this.zze.longValue() / 1000;
                        if (zzffVar5.zzj()) {
                            jLongValue = this.zzd.longValue() / 1000;
                        }
                        Integer numValueOf20 = Integer.valueOf(iZzb);
                        if (arrayMap.containsKey(numValueOf20)) {
                            arrayMap.put(numValueOf20, Long.valueOf(jLongValue));
                        }
                        if (arrayMap12.containsKey(numValueOf20)) {
                            arrayMap12.put(numValueOf20, Long.valueOf(jLongValue));
                        }
                    }
                }
                this.zzc.put(Integer.valueOf(iIntValue), new zzy(this, this.zza, zziiVar5, bitSet, bitSet2, arrayMap, arrayMap12, null));
                str14 = str113;
                map = map;
                map3 = map9;
                map2 = map2;
            }
            str2 = str14;
        }
        str5 = str15;
        if (!list.isEmpty()) {
            zzzVar = new zzz(this, null);
            arrayMap4 = new ArrayMap();
            it4 = list.iterator();
            while (it4.hasNext()) {
                zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it4.next();
                zzhsVarZza = zzzVar.zza(this.zza, zzhsVar);
                if (zzhsVarZza != null) {
                    zzpgVar = this.zzg;
                    zzbcVarZzaf = zzpgVar.zzj().zzaf(this.zza, zzhsVar, zzhsVarZza.zzd());
                    zzpgVar.zzj().zzh(zzbcVarZzaf);
                    if (z) {
                        j = zzbcVarZzaf.zzc;
                        strZzd = zzhsVarZza.zzd();
                        mapEmptyMap = (Map) arrayMap4.get(strZzd);
                        if (mapEmptyMap == null) {
                            zzav zzavVarZzj12 = zzpgVar.zzj();
                            str7 = this.zza;
                            zzavVarZzj12.zzaw();
                            zzavVarZzj12.zzg();
                            Preconditions.checkNotEmpty(str7);
                            Preconditions.checkNotEmpty(strZzd);
                            arrayMap5 = new ArrayMap();
                            SQLiteDatabase sQLiteDatabaseZze5 = zzavVarZzj12.zze();
                            String[] strArr7 = new String[2];
                            str8 = str5;
                            strArr7[0] = str8;
                            strArr7[1] = "data";
                            str5 = str8;
                            str6 = str12;
                            cursorQuery2 = sQLiteDatabaseZze5.query("event_filters", strArr7, "app_id=? AND event_name=?", new String[]{str7, strZzd}, null, null, null);
                            if (cursorQuery2.moveToFirst()) {
                                while (true) {
                                    com.google.android.gms.internal.measurement.zzff zzffVar6 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpk.zzw(com.google.android.gms.internal.measurement.zzff.zzn(), cursorQuery2.getBlob(1))).zzbc();
                                    numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                    list5 = (List) arrayMap5.get(numValueOf3);
                                    if (list5 == null) {
                                        zzbcVarZzaf = zzbcVarZzaf;
                                        arrayList2 = new ArrayList();
                                        arrayMap5.put(numValueOf3, arrayList2);
                                    } else {
                                        zzbcVarZzaf = zzbcVarZzaf;
                                        arrayList2 = list5;
                                    }
                                    arrayList2.add(zzffVar6);
                                    if (!cursorQuery2.moveToNext()) {
                                        break;
                                        break;
                                    }
                                    zzbcVarZzaf = zzbcVarZzaf;
                                }
                                if (cursorQuery2 != null) {
                                    cursorQuery2.close();
                                }
                                mapEmptyMap = arrayMap5;
                            } else {
                                zzbcVarZzaf = zzbcVarZzaf;
                                mapEmptyMap = Collections.emptyMap();
                                if (cursorQuery2 != null) {
                                    cursorQuery2.close();
                                }
                            }
                            arrayMap4.put(strZzd, mapEmptyMap);
                        } else {
                            zzbcVarZzaf = zzbcVarZzaf;
                            str6 = str12;
                        }
                        it5 = mapEmptyMap.keySet().iterator();
                        while (it5.hasNext()) {
                            iIntValue2 = ((Integer) it5.next()).intValue();
                            set = this.zzb;
                            numValueOf2 = Integer.valueOf(iIntValue2);
                            if (set.contains(numValueOf2)) {
                                this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", numValueOf2);
                            } else {
                                zZzd = true;
                                while (r5.hasNext()) {
                                    zzaaVar = new zzaa(this, this.zza, iIntValue2, zzffVar3);
                                    zZzd = zzaaVar.zzd(this.zzd, this.zze, zzhsVarZza, j, zzbcVarZzaf, zzd(iIntValue2, zzffVar3.zzb()));
                                    if (!zZzd) {
                                        this.zzb.add(Integer.valueOf(iIntValue2));
                                        break;
                                    }
                                    zzc(Integer.valueOf(iIntValue2)).zza(zzaaVar);
                                }
                                if (!zZzd) {
                                    this.zzb.add(Integer.valueOf(iIntValue2));
                                }
                            }
                        }
                        zzzVar = zzzVar;
                        it4 = it4;
                        str12 = str6;
                    } else {
                        continue;
                    }
                }
            }
        }
        str9 = str12;
        if (z) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            arrayMap6 = new ArrayMap();
            it7 = list2.iterator();
            while (it7.hasNext()) {
                com.google.android.gms.internal.measurement.zziu zziuVar3 = (com.google.android.gms.internal.measurement.zziu) it7.next();
                strZzc = zziuVar3.zzc();
                mapEmptyMap2 = (Map) arrayMap6.get(strZzc);
                if (mapEmptyMap2 == null) {
                    zzav zzavVarZzj13 = this.zzg.zzj();
                    str11 = this.zza;
                    zzavVarZzj13.zzaw();
                    zzavVarZzj13.zzg();
                    Preconditions.checkNotEmpty(str11);
                    Preconditions.checkNotEmpty(strZzc);
                    arrayMap7 = new ArrayMap();
                    SQLiteDatabase sQLiteDatabaseZze6 = zzavVarZzj13.zze();
                    String[] strArr8 = new String[2];
                    strArr8[0] = str5;
                    strArr8[1] = "data";
                    String[] strArr9 = new String[2];
                    strArr9[0] = str11;
                    strArr9[1] = strZzc;
                    cursorQuery3 = sQLiteDatabaseZze6.query("property_filters", strArr8, "app_id=? AND property_name=?", strArr9, null, null, null);
                    if (cursorQuery3.moveToFirst()) {
                        do {
                            com.google.android.gms.internal.measurement.zzfn zzfnVar4 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpk.zzw(com.google.android.gms.internal.measurement.zzfn.zzi(), cursorQuery3.getBlob(1))).zzbc();
                            numValueOf7 = Integer.valueOf(cursorQuery3.getInt(0));
                            arrayList4 = (List) arrayMap7.get(numValueOf7);
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                                arrayMap7.put(numValueOf7, arrayList4);
                            }
                            arrayList4.add(zzfnVar4);
                        } while (cursorQuery3.moveToNext());
                        if (cursorQuery3 != null) {
                            cursorQuery3.close();
                        }
                        mapEmptyMap2 = arrayMap7;
                    } else {
                        mapEmptyMap2 = Collections.emptyMap();
                        if (cursorQuery3 != null) {
                            cursorQuery3.close();
                        }
                    }
                    arrayMap6.put(strZzc, mapEmptyMap2);
                }
                it8 = mapEmptyMap2.keySet().iterator();
                while (it8.hasNext()) {
                    iIntValue3 = ((Integer) it8.next()).intValue();
                    set2 = this.zzb;
                    numValueOf4 = Integer.valueOf(iIntValue3);
                    if (set2.contains(numValueOf4)) {
                        this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", numValueOf4);
                        break;
                        break;
                    }
                    it9 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                    zZzd2 = true;
                    while (true) {
                        if (it9.hasNext()) {
                            zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it9.next();
                            zzicVar = this.zzu;
                            if (Log.isLoggable(zzicVar.zzaV().zzn(), 2)) {
                                zzgs zzgsVarZzk4 = zzicVar.zzaV().zzk();
                                Integer numValueOf113 = Integer.valueOf(iIntValue3);
                                if (zzfnVar.zza()) {
                                    numValueOf6 = Integer.valueOf(zzfnVar.zzb());
                                } else {
                                    numValueOf6 = null;
                                }
                                zzgsVarZzk4.zzd("Evaluating filter. audience, filter, property", numValueOf113, numValueOf6, zzicVar.zzl().zzc(zzfnVar.zzc()));
                                zzicVar.zzaV().zzk().zzb("Filter definition", this.zzg.zzp().zzk(zzfnVar));
                            }
                            if (zzfnVar.zza() || zzfnVar.zzb() > 256) {
                                zzgs zzgsVarZze4 = zzicVar.zzaV().zze();
                                Object objZzl4 = zzgu.zzl(this.zza);
                                if (zzfnVar.zza()) {
                                    numValueOf5 = Integer.valueOf(zzfnVar.zzb());
                                } else {
                                    numValueOf5 = null;
                                }
                                zzgsVarZze4.zzc("Invalid property filter ID. appId, id", objZzl4, String.valueOf(numValueOf5));
                                this.zzb.add(Integer.valueOf(iIntValue3));
                                mapEmptyMap2 = mapEmptyMap2;
                            } else {
                                zzacVar = new zzac(this, this.zza, iIntValue3, zzfnVar);
                                zZzd2 = zzacVar.zzd(this.zzd, this.zze, zziuVar3, zzd(iIntValue3, zzfnVar.zzb()));
                                if (zZzd2) {
                                    zzc(Integer.valueOf(iIntValue3)).zza(zzacVar);
                                    mapEmptyMap2 = mapEmptyMap2;
                                } else {
                                    this.zzb.add(Integer.valueOf(iIntValue3));
                                }
                            }
                        } else {
                            mapEmptyMap2 = mapEmptyMap2;
                        }
                        if (!zZzd2) {
                            this.zzb.add(Integer.valueOf(iIntValue3));
                        }
                        mapEmptyMap2 = mapEmptyMap2;
                    }
                }
            }
        }
        arrayList3 = new ArrayList();
        Set setKeySet3 = this.zzc.keySet();
        setKeySet3.removeAll(this.zzb);
        it6 = setKeySet3.iterator();
        while (it6.hasNext()) {
            int iIntValue9 = ((Integer) it6.next()).intValue();
            Map map10 = this.zzc;
            Integer numValueOf114 = Integer.valueOf(iIntValue9);
            zzy zzyVar3 = (zzy) map10.get(numValueOf114);
            Preconditions.checkNotNull(zzyVar3);
            com.google.android.gms.internal.measurement.zzhg zzhgVarZzb3 = zzyVar3.zzb(iIntValue9);
            arrayList3.add(zzhgVarZzb3);
            zzavVarZzj = this.zzg.zzj();
            str10 = this.zza;
            com.google.android.gms.internal.measurement.zzii zziiVarZzc3 = zzhgVarZzb3.zzc();
            zzavVarZzj.zzaw();
            zzavVarZzj.zzg();
            Preconditions.checkNotEmpty(str10);
            Preconditions.checkNotNull(zziiVarZzc3);
            byte[] bArrZzcc3 = zziiVarZzc3.zzcc();
            contentValues = new ContentValues();
            contentValues.put("app_id", str10);
            String str24 = str5;
            contentValues.put(str24, numValueOf114);
            String str25 = str9;
            contentValues.put(str25, bArrZzcc3);
            if (zzavVarZzj.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                zzavVarZzj.zzu.zzaV().zzb().zzb("Failed to insert filter results (got -1). appId", zzgu.zzl(str10));
            }
            str9 = str25;
            str5 = str24;
        }
        return arrayList3;
    }

    @Override // com.google.android.gms.measurement.internal.zzos
    protected final boolean zzbb() {
        return false;
    }
}
