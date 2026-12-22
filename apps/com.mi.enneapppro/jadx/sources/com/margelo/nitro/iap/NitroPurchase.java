package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroPurchase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010\b\n\u0002\b5\b\u0087\b\u0018\u0000 ·\u00012\u00020\u0001:\u0002·\u0001Bá\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010&\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010'\u001a\u0004\u0018\u00010(\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010-\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0005\u0012\b\u00100\u001a\u0004\u0018\u00010\u0005\u0012\b\u00101\u001a\u0004\u0018\u00010\u0005\u0012\b\u00102\u001a\u0004\u0018\u00010\u0005\u0012\b\u00103\u001a\u0004\u0018\u000104\u0012\b\u00105\u001a\u0004\u0018\u00010\u0005\u0012\b\u00106\u001a\u0004\u0018\u00010\u0005\u0012\b\u00107\u001a\u0004\u0018\u00010\u0005\u0012\b\u00108\u001a\u0004\u0018\u00010(\u0012\b\u00109\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010:\u001a\u0004\u0018\u00010(\u0012\b\u0010;\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010<\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010=\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010?\u001a\u0004\u0018\u00010(\u0012\b\u0010@\u001a\u0004\u0018\u00010A¢\u0006\u0004\bB\u0010CJ\u0015\u0010\u0080\u0001\u001a\u00020\u00152\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\n\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0016J\n\u0010\u0084\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u0086\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\bHÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\n\u0010\u008b\u0001\u001a\u00020\u000eHÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020\u0010HÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\bHÆ\u0003J\n\u0010\u008e\u0001\u001a\u00020\u0013HÆ\u0003J\n\u0010\u008f\u0001\u001a\u00020\u0015HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010¢\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u000104HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010¬\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010®\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010¯\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010°\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010±\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010²\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010³\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010AHÆ\u0003JÆ\u0004\u0010µ\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00108\u001a\u0004\u0018\u00010(2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010?\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010AHÆ\u0001J\n\u0010¶\u0001\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010ER\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010GR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010GR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0016\u0010\u0011\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010JR\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0016\u0010\u0014\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010VR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010^R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u0010GR\u0018\u0010 \u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010GR\u0018\u0010!\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010GR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010GR\u0018\u0010#\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bd\u0010GR\u0018\u0010$\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010GR\u0018\u0010%\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u0010GR\u0018\u0010&\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bg\u0010^R\u0018\u0010'\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010hR\u0018\u0010)\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bi\u0010GR\u0018\u0010*\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bj\u0010GR\u0018\u0010+\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bk\u0010GR\u0018\u0010,\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010GR\u0018\u0010-\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bm\u0010^R\u0018\u0010.\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bn\u0010GR\u0018\u0010/\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u0010GR\u0018\u00100\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bp\u0010GR\u0018\u00101\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bq\u0010GR\u0018\u00102\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\br\u0010GR\u0018\u00103\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bs\u0010tR\u0018\u00105\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u0010GR\u0018\u00106\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bv\u0010GR\u0018\u00107\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bw\u0010GR\u0018\u00108\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bx\u0010hR\u0018\u00109\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\by\u0010^R\u0018\u0010:\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010hR\u0018\u0010;\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bz\u0010GR\u0018\u0010<\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b{\u0010GR\u0018\u0010=\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b|\u0010GR\u0018\u0010>\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b}\u0010GR\u0018\u0010?\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010hR\u0018\u0010@\u001a\u0004\u0018\u00010A8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b~\u0010\u007f¨\u0006¸\u0001"}, d2 = {"Lcom/margelo/nitro/iap/NitroPurchase;", "", "id", "", "transactionId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "productId", "transactionDate", "", "purchaseToken", "currentPlanId", "ids", "Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;", "platform", "Lcom/margelo/nitro/iap/IapPlatform;", "store", "Lcom/margelo/nitro/iap/IapStore;", FirebaseAnalytics.Param.QUANTITY, InAppPurchaseConstants.PURCHASE_STATE, "Lcom/margelo/nitro/iap/PurchaseState;", "isAutoRenewing", "", "advancedCommerceInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceInfoIOS;", "billingPlanTypeIOS", "Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "commitmentInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_TransactionCommitmentInfoIOS;", "quantityIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "originalTransactionDateIOS", "originalTransactionIdentifierIOS", "appAccountToken", "appBundleIdIOS", "countryCodeIOS", "currencyCodeIOS", "currencySymbolIOS", "environmentIOS", "expirationDateIOS", "isUpgradedIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "offerIOS", "ownershipTypeIOS", "reasonIOS", "reasonStringRepresentationIOS", "revocationDateIOS", "revocationReasonIOS", "storefrontCountryCodeIOS", "subscriptionGroupIdIOS", "transactionReasonIOS", "webOrderLineItemIdIOS", "renewalInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_NitroRenewalInfoIOS;", "purchaseTokenAndroid", "dataAndroid", "signatureAndroid", "autoRenewingAndroid", "purchaseStateAndroid", "isAcknowledgedAndroid", "packageNameAndroid", "obfuscatedAccountIdAndroid", "obfuscatedProfileIdAndroid", "developerPayloadAndroid", "isSuspendedAndroid", "pendingPurchaseUpdateAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_PendingPurchaseUpdateAndroid;", "<init>", "(Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Ljava/lang/String;DLcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;Lcom/margelo/nitro/iap/IapPlatform;Lcom/margelo/nitro/iap/IapStore;DLcom/margelo/nitro/iap/PurchaseState;ZLcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceInfoIOS;Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;Lcom/margelo/nitro/iap/Variant_NullType_TransactionCommitmentInfoIOS;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_NitroRenewalInfoIOS;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_PendingPurchaseUpdateAndroid;)V", "getId", "()Ljava/lang/String;", "getTransactionId", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getProductId", "getTransactionDate", "()D", "getPurchaseToken", "getCurrentPlanId", "getIds", "()Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;", "getPlatform", "()Lcom/margelo/nitro/iap/IapPlatform;", "getStore", "()Lcom/margelo/nitro/iap/IapStore;", "getQuantity", "getPurchaseState", "()Lcom/margelo/nitro/iap/PurchaseState;", "()Z", "getAdvancedCommerceInfoIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceInfoIOS;", "getBillingPlanTypeIOS", "()Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "getCommitmentInfoIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_TransactionCommitmentInfoIOS;", "getQuantityIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_Double;", "getOriginalTransactionDateIOS", "getOriginalTransactionIdentifierIOS", "getAppAccountToken", "getAppBundleIdIOS", "getCountryCodeIOS", "getCurrencyCodeIOS", "getCurrencySymbolIOS", "getEnvironmentIOS", "getExpirationDateIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "getOfferIOS", "getOwnershipTypeIOS", "getReasonIOS", "getReasonStringRepresentationIOS", "getRevocationDateIOS", "getRevocationReasonIOS", "getStorefrontCountryCodeIOS", "getSubscriptionGroupIdIOS", "getTransactionReasonIOS", "getWebOrderLineItemIdIOS", "getRenewalInfoIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroRenewalInfoIOS;", "getPurchaseTokenAndroid", "getDataAndroid", "getSignatureAndroid", "getAutoRenewingAndroid", "getPurchaseStateAndroid", "getPackageNameAndroid", "getObfuscatedAccountIdAndroid", "getObfuscatedProfileIdAndroid", "getDeveloperPayloadAndroid", "getPendingPurchaseUpdateAndroid", "()Lcom/margelo/nitro/iap/Variant_NullType_PendingPurchaseUpdateAndroid;", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroPurchase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_AdvancedCommerceInfoIOS advancedCommerceInfoIOS;
    private final Variant_NullType_String appAccountToken;
    private final Variant_NullType_String appBundleIdIOS;
    private final Variant_NullType_Boolean autoRenewingAndroid;
    private final SubscriptionBillingPlanTypeIOS billingPlanTypeIOS;
    private final Variant_NullType_TransactionCommitmentInfoIOS commitmentInfoIOS;
    private final Variant_NullType_String countryCodeIOS;
    private final Variant_NullType_String currencyCodeIOS;
    private final Variant_NullType_String currencySymbolIOS;
    private final Variant_NullType_String currentPlanId;
    private final Variant_NullType_String dataAndroid;
    private final Variant_NullType_String developerPayloadAndroid;
    private final Variant_NullType_String environmentIOS;
    private final Variant_NullType_Double expirationDateIOS;
    private final String id;
    private final Variant_NullType_Array_String_ ids;
    private final Variant_NullType_Boolean isAcknowledgedAndroid;
    private final boolean isAutoRenewing;
    private final Variant_NullType_Boolean isSuspendedAndroid;
    private final Variant_NullType_Boolean isUpgradedIOS;
    private final Variant_NullType_String obfuscatedAccountIdAndroid;
    private final Variant_NullType_String obfuscatedProfileIdAndroid;
    private final Variant_NullType_String offerIOS;
    private final Variant_NullType_Double originalTransactionDateIOS;
    private final Variant_NullType_String originalTransactionIdentifierIOS;
    private final Variant_NullType_String ownershipTypeIOS;
    private final Variant_NullType_String packageNameAndroid;
    private final Variant_NullType_PendingPurchaseUpdateAndroid pendingPurchaseUpdateAndroid;
    private final IapPlatform platform;
    private final String productId;
    private final PurchaseState purchaseState;
    private final Variant_NullType_Double purchaseStateAndroid;
    private final Variant_NullType_String purchaseToken;
    private final Variant_NullType_String purchaseTokenAndroid;
    private final double quantity;
    private final Variant_NullType_Double quantityIOS;
    private final Variant_NullType_String reasonIOS;
    private final Variant_NullType_String reasonStringRepresentationIOS;
    private final Variant_NullType_NitroRenewalInfoIOS renewalInfoIOS;
    private final Variant_NullType_Double revocationDateIOS;
    private final Variant_NullType_String revocationReasonIOS;
    private final Variant_NullType_String signatureAndroid;
    private final IapStore store;
    private final Variant_NullType_String storefrontCountryCodeIOS;
    private final Variant_NullType_String subscriptionGroupIdIOS;
    private final double transactionDate;
    private final Variant_NullType_String transactionId;
    private final Variant_NullType_String transactionReasonIOS;
    private final Variant_NullType_String webOrderLineItemIdIOS;

    @JvmStatic
    private static final NitroPurchase fromCpp(String str, Variant_NullType_String variant_NullType_String, String str2, double d, Variant_NullType_String variant_NullType_String2, Variant_NullType_String variant_NullType_String3, Variant_NullType_Array_String_ variant_NullType_Array_String_, IapPlatform iapPlatform, IapStore iapStore, double d2, PurchaseState purchaseState, boolean z, Variant_NullType_AdvancedCommerceInfoIOS variant_NullType_AdvancedCommerceInfoIOS, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Variant_NullType_TransactionCommitmentInfoIOS variant_NullType_TransactionCommitmentInfoIOS, Variant_NullType_Double variant_NullType_Double, Variant_NullType_Double variant_NullType_Double2, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7, Variant_NullType_String variant_NullType_String8, Variant_NullType_String variant_NullType_String9, Variant_NullType_String variant_NullType_String10, Variant_NullType_Double variant_NullType_Double3, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String11, Variant_NullType_String variant_NullType_String12, Variant_NullType_String variant_NullType_String13, Variant_NullType_String variant_NullType_String14, Variant_NullType_Double variant_NullType_Double4, Variant_NullType_String variant_NullType_String15, Variant_NullType_String variant_NullType_String16, Variant_NullType_String variant_NullType_String17, Variant_NullType_String variant_NullType_String18, Variant_NullType_String variant_NullType_String19, Variant_NullType_NitroRenewalInfoIOS variant_NullType_NitroRenewalInfoIOS, Variant_NullType_String variant_NullType_String20, Variant_NullType_String variant_NullType_String21, Variant_NullType_String variant_NullType_String22, Variant_NullType_Boolean variant_NullType_Boolean2, Variant_NullType_Double variant_NullType_Double5, Variant_NullType_Boolean variant_NullType_Boolean3, Variant_NullType_String variant_NullType_String23, Variant_NullType_String variant_NullType_String24, Variant_NullType_String variant_NullType_String25, Variant_NullType_String variant_NullType_String26, Variant_NullType_Boolean variant_NullType_Boolean4, Variant_NullType_PendingPurchaseUpdateAndroid variant_NullType_PendingPurchaseUpdateAndroid) {
        return INSTANCE.fromCpp(str, variant_NullType_String, str2, d, variant_NullType_String2, variant_NullType_String3, variant_NullType_Array_String_, iapPlatform, iapStore, d2, purchaseState, z, variant_NullType_AdvancedCommerceInfoIOS, subscriptionBillingPlanTypeIOS, variant_NullType_TransactionCommitmentInfoIOS, variant_NullType_Double, variant_NullType_Double2, variant_NullType_String4, variant_NullType_String5, variant_NullType_String6, variant_NullType_String7, variant_NullType_String8, variant_NullType_String9, variant_NullType_String10, variant_NullType_Double3, variant_NullType_Boolean, variant_NullType_String11, variant_NullType_String12, variant_NullType_String13, variant_NullType_String14, variant_NullType_Double4, variant_NullType_String15, variant_NullType_String16, variant_NullType_String17, variant_NullType_String18, variant_NullType_String19, variant_NullType_NitroRenewalInfoIOS, variant_NullType_String20, variant_NullType_String21, variant_NullType_String22, variant_NullType_Boolean2, variant_NullType_Double5, variant_NullType_Boolean3, variant_NullType_String23, variant_NullType_String24, variant_NullType_String25, variant_NullType_String26, variant_NullType_Boolean4, variant_NullType_PendingPurchaseUpdateAndroid);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PurchaseState getPurchaseState() {
        return this.purchaseState;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsAutoRenewing() {
        return this.isAutoRenewing;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Variant_NullType_AdvancedCommerceInfoIOS getAdvancedCommerceInfoIOS() {
        return this.advancedCommerceInfoIOS;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final SubscriptionBillingPlanTypeIOS getBillingPlanTypeIOS() {
        return this.billingPlanTypeIOS;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Variant_NullType_TransactionCommitmentInfoIOS getCommitmentInfoIOS() {
        return this.commitmentInfoIOS;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Variant_NullType_Double getQuantityIOS() {
        return this.quantityIOS;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Variant_NullType_Double getOriginalTransactionDateIOS() {
        return this.originalTransactionDateIOS;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Variant_NullType_String getOriginalTransactionIdentifierIOS() {
        return this.originalTransactionIdentifierIOS;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Variant_NullType_String getAppAccountToken() {
        return this.appAccountToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getTransactionId() {
        return this.transactionId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Variant_NullType_String getAppBundleIdIOS() {
        return this.appBundleIdIOS;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Variant_NullType_String getCountryCodeIOS() {
        return this.countryCodeIOS;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Variant_NullType_String getCurrencyCodeIOS() {
        return this.currencyCodeIOS;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Variant_NullType_String getCurrencySymbolIOS() {
        return this.currencySymbolIOS;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Variant_NullType_String getEnvironmentIOS() {
        return this.environmentIOS;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Variant_NullType_Double getExpirationDateIOS() {
        return this.expirationDateIOS;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Variant_NullType_Boolean getIsUpgradedIOS() {
        return this.isUpgradedIOS;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Variant_NullType_String getOfferIOS() {
        return this.offerIOS;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Variant_NullType_String getOwnershipTypeIOS() {
        return this.ownershipTypeIOS;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Variant_NullType_String getReasonIOS() {
        return this.reasonIOS;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Variant_NullType_String getReasonStringRepresentationIOS() {
        return this.reasonStringRepresentationIOS;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Variant_NullType_Double getRevocationDateIOS() {
        return this.revocationDateIOS;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Variant_NullType_String getRevocationReasonIOS() {
        return this.revocationReasonIOS;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final Variant_NullType_String getStorefrontCountryCodeIOS() {
        return this.storefrontCountryCodeIOS;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Variant_NullType_String getSubscriptionGroupIdIOS() {
        return this.subscriptionGroupIdIOS;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final Variant_NullType_String getTransactionReasonIOS() {
        return this.transactionReasonIOS;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final Variant_NullType_String getWebOrderLineItemIdIOS() {
        return this.webOrderLineItemIdIOS;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final Variant_NullType_NitroRenewalInfoIOS getRenewalInfoIOS() {
        return this.renewalInfoIOS;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final Variant_NullType_String getPurchaseTokenAndroid() {
        return this.purchaseTokenAndroid;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Variant_NullType_String getDataAndroid() {
        return this.dataAndroid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getTransactionDate() {
        return this.transactionDate;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final Variant_NullType_String getSignatureAndroid() {
        return this.signatureAndroid;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final Variant_NullType_Boolean getAutoRenewingAndroid() {
        return this.autoRenewingAndroid;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final Variant_NullType_Double getPurchaseStateAndroid() {
        return this.purchaseStateAndroid;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final Variant_NullType_Boolean getIsAcknowledgedAndroid() {
        return this.isAcknowledgedAndroid;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final Variant_NullType_String getPackageNameAndroid() {
        return this.packageNameAndroid;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final Variant_NullType_String getObfuscatedAccountIdAndroid() {
        return this.obfuscatedAccountIdAndroid;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final Variant_NullType_String getObfuscatedProfileIdAndroid() {
        return this.obfuscatedProfileIdAndroid;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final Variant_NullType_String getDeveloperPayloadAndroid() {
        return this.developerPayloadAndroid;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final Variant_NullType_Boolean getIsSuspendedAndroid() {
        return this.isSuspendedAndroid;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final Variant_NullType_PendingPurchaseUpdateAndroid getPendingPurchaseUpdateAndroid() {
        return this.pendingPurchaseUpdateAndroid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Variant_NullType_String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Variant_NullType_String getCurrentPlanId() {
        return this.currentPlanId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Variant_NullType_Array_String_ getIds() {
        return this.ids;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final IapPlatform getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final IapStore getStore() {
        return this.store;
    }

    public final NitroPurchase copy(String id, Variant_NullType_String transactionId, String productId, double transactionDate, Variant_NullType_String purchaseToken, Variant_NullType_String currentPlanId, Variant_NullType_Array_String_ ids, IapPlatform platform, IapStore store, double quantity, PurchaseState purchaseState, boolean isAutoRenewing, Variant_NullType_AdvancedCommerceInfoIOS advancedCommerceInfoIOS, SubscriptionBillingPlanTypeIOS billingPlanTypeIOS, Variant_NullType_TransactionCommitmentInfoIOS commitmentInfoIOS, Variant_NullType_Double quantityIOS, Variant_NullType_Double originalTransactionDateIOS, Variant_NullType_String originalTransactionIdentifierIOS, Variant_NullType_String appAccountToken, Variant_NullType_String appBundleIdIOS, Variant_NullType_String countryCodeIOS, Variant_NullType_String currencyCodeIOS, Variant_NullType_String currencySymbolIOS, Variant_NullType_String environmentIOS, Variant_NullType_Double expirationDateIOS, Variant_NullType_Boolean isUpgradedIOS, Variant_NullType_String offerIOS, Variant_NullType_String ownershipTypeIOS, Variant_NullType_String reasonIOS, Variant_NullType_String reasonStringRepresentationIOS, Variant_NullType_Double revocationDateIOS, Variant_NullType_String revocationReasonIOS, Variant_NullType_String storefrontCountryCodeIOS, Variant_NullType_String subscriptionGroupIdIOS, Variant_NullType_String transactionReasonIOS, Variant_NullType_String webOrderLineItemIdIOS, Variant_NullType_NitroRenewalInfoIOS renewalInfoIOS, Variant_NullType_String purchaseTokenAndroid, Variant_NullType_String dataAndroid, Variant_NullType_String signatureAndroid, Variant_NullType_Boolean autoRenewingAndroid, Variant_NullType_Double purchaseStateAndroid, Variant_NullType_Boolean isAcknowledgedAndroid, Variant_NullType_String packageNameAndroid, Variant_NullType_String obfuscatedAccountIdAndroid, Variant_NullType_String obfuscatedProfileIdAndroid, Variant_NullType_String developerPayloadAndroid, Variant_NullType_Boolean isSuspendedAndroid, Variant_NullType_PendingPurchaseUpdateAndroid pendingPurchaseUpdateAndroid) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(purchaseState, "purchaseState");
        return new NitroPurchase(id, transactionId, productId, transactionDate, purchaseToken, currentPlanId, ids, platform, store, quantity, purchaseState, isAutoRenewing, advancedCommerceInfoIOS, billingPlanTypeIOS, commitmentInfoIOS, quantityIOS, originalTransactionDateIOS, originalTransactionIdentifierIOS, appAccountToken, appBundleIdIOS, countryCodeIOS, currencyCodeIOS, currencySymbolIOS, environmentIOS, expirationDateIOS, isUpgradedIOS, offerIOS, ownershipTypeIOS, reasonIOS, reasonStringRepresentationIOS, revocationDateIOS, revocationReasonIOS, storefrontCountryCodeIOS, subscriptionGroupIdIOS, transactionReasonIOS, webOrderLineItemIdIOS, renewalInfoIOS, purchaseTokenAndroid, dataAndroid, signatureAndroid, autoRenewingAndroid, purchaseStateAndroid, isAcknowledgedAndroid, packageNameAndroid, obfuscatedAccountIdAndroid, obfuscatedProfileIdAndroid, developerPayloadAndroid, isSuspendedAndroid, pendingPurchaseUpdateAndroid);
    }

    public String toString() {
        return "NitroPurchase(id=" + this.id + ", transactionId=" + this.transactionId + ", productId=" + this.productId + ", transactionDate=" + this.transactionDate + ", purchaseToken=" + this.purchaseToken + ", currentPlanId=" + this.currentPlanId + ", ids=" + this.ids + ", platform=" + this.platform + ", store=" + this.store + ", quantity=" + this.quantity + ", purchaseState=" + this.purchaseState + ", isAutoRenewing=" + this.isAutoRenewing + ", advancedCommerceInfoIOS=" + this.advancedCommerceInfoIOS + ", billingPlanTypeIOS=" + this.billingPlanTypeIOS + ", commitmentInfoIOS=" + this.commitmentInfoIOS + ", quantityIOS=" + this.quantityIOS + ", originalTransactionDateIOS=" + this.originalTransactionDateIOS + ", originalTransactionIdentifierIOS=" + this.originalTransactionIdentifierIOS + ", appAccountToken=" + this.appAccountToken + ", appBundleIdIOS=" + this.appBundleIdIOS + ", countryCodeIOS=" + this.countryCodeIOS + ", currencyCodeIOS=" + this.currencyCodeIOS + ", currencySymbolIOS=" + this.currencySymbolIOS + ", environmentIOS=" + this.environmentIOS + ", expirationDateIOS=" + this.expirationDateIOS + ", isUpgradedIOS=" + this.isUpgradedIOS + ", offerIOS=" + this.offerIOS + ", ownershipTypeIOS=" + this.ownershipTypeIOS + ", reasonIOS=" + this.reasonIOS + ", reasonStringRepresentationIOS=" + this.reasonStringRepresentationIOS + ", revocationDateIOS=" + this.revocationDateIOS + ", revocationReasonIOS=" + this.revocationReasonIOS + ", storefrontCountryCodeIOS=" + this.storefrontCountryCodeIOS + ", subscriptionGroupIdIOS=" + this.subscriptionGroupIdIOS + ", transactionReasonIOS=" + this.transactionReasonIOS + ", webOrderLineItemIdIOS=" + this.webOrderLineItemIdIOS + ", renewalInfoIOS=" + this.renewalInfoIOS + ", purchaseTokenAndroid=" + this.purchaseTokenAndroid + ", dataAndroid=" + this.dataAndroid + ", signatureAndroid=" + this.signatureAndroid + ", autoRenewingAndroid=" + this.autoRenewingAndroid + ", purchaseStateAndroid=" + this.purchaseStateAndroid + ", isAcknowledgedAndroid=" + this.isAcknowledgedAndroid + ", packageNameAndroid=" + this.packageNameAndroid + ", obfuscatedAccountIdAndroid=" + this.obfuscatedAccountIdAndroid + ", obfuscatedProfileIdAndroid=" + this.obfuscatedProfileIdAndroid + ", developerPayloadAndroid=" + this.developerPayloadAndroid + ", isSuspendedAndroid=" + this.isSuspendedAndroid + ", pendingPurchaseUpdateAndroid=" + this.pendingPurchaseUpdateAndroid + ")";
    }

    public NitroPurchase(String id, Variant_NullType_String variant_NullType_String, String productId, double d, Variant_NullType_String variant_NullType_String2, Variant_NullType_String variant_NullType_String3, Variant_NullType_Array_String_ variant_NullType_Array_String_, IapPlatform platform, IapStore store, double d2, PurchaseState purchaseState, boolean z, Variant_NullType_AdvancedCommerceInfoIOS variant_NullType_AdvancedCommerceInfoIOS, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Variant_NullType_TransactionCommitmentInfoIOS variant_NullType_TransactionCommitmentInfoIOS, Variant_NullType_Double variant_NullType_Double, Variant_NullType_Double variant_NullType_Double2, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7, Variant_NullType_String variant_NullType_String8, Variant_NullType_String variant_NullType_String9, Variant_NullType_String variant_NullType_String10, Variant_NullType_Double variant_NullType_Double3, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String11, Variant_NullType_String variant_NullType_String12, Variant_NullType_String variant_NullType_String13, Variant_NullType_String variant_NullType_String14, Variant_NullType_Double variant_NullType_Double4, Variant_NullType_String variant_NullType_String15, Variant_NullType_String variant_NullType_String16, Variant_NullType_String variant_NullType_String17, Variant_NullType_String variant_NullType_String18, Variant_NullType_String variant_NullType_String19, Variant_NullType_NitroRenewalInfoIOS variant_NullType_NitroRenewalInfoIOS, Variant_NullType_String variant_NullType_String20, Variant_NullType_String variant_NullType_String21, Variant_NullType_String variant_NullType_String22, Variant_NullType_Boolean variant_NullType_Boolean2, Variant_NullType_Double variant_NullType_Double5, Variant_NullType_Boolean variant_NullType_Boolean3, Variant_NullType_String variant_NullType_String23, Variant_NullType_String variant_NullType_String24, Variant_NullType_String variant_NullType_String25, Variant_NullType_String variant_NullType_String26, Variant_NullType_Boolean variant_NullType_Boolean4, Variant_NullType_PendingPurchaseUpdateAndroid variant_NullType_PendingPurchaseUpdateAndroid) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(purchaseState, "purchaseState");
        this.id = id;
        this.transactionId = variant_NullType_String;
        this.productId = productId;
        this.transactionDate = d;
        this.purchaseToken = variant_NullType_String2;
        this.currentPlanId = variant_NullType_String3;
        this.ids = variant_NullType_Array_String_;
        this.platform = platform;
        this.store = store;
        this.quantity = d2;
        this.purchaseState = purchaseState;
        this.isAutoRenewing = z;
        this.advancedCommerceInfoIOS = variant_NullType_AdvancedCommerceInfoIOS;
        this.billingPlanTypeIOS = subscriptionBillingPlanTypeIOS;
        this.commitmentInfoIOS = variant_NullType_TransactionCommitmentInfoIOS;
        this.quantityIOS = variant_NullType_Double;
        this.originalTransactionDateIOS = variant_NullType_Double2;
        this.originalTransactionIdentifierIOS = variant_NullType_String4;
        this.appAccountToken = variant_NullType_String5;
        this.appBundleIdIOS = variant_NullType_String6;
        this.countryCodeIOS = variant_NullType_String7;
        this.currencyCodeIOS = variant_NullType_String8;
        this.currencySymbolIOS = variant_NullType_String9;
        this.environmentIOS = variant_NullType_String10;
        this.expirationDateIOS = variant_NullType_Double3;
        this.isUpgradedIOS = variant_NullType_Boolean;
        this.offerIOS = variant_NullType_String11;
        this.ownershipTypeIOS = variant_NullType_String12;
        this.reasonIOS = variant_NullType_String13;
        this.reasonStringRepresentationIOS = variant_NullType_String14;
        this.revocationDateIOS = variant_NullType_Double4;
        this.revocationReasonIOS = variant_NullType_String15;
        this.storefrontCountryCodeIOS = variant_NullType_String16;
        this.subscriptionGroupIdIOS = variant_NullType_String17;
        this.transactionReasonIOS = variant_NullType_String18;
        this.webOrderLineItemIdIOS = variant_NullType_String19;
        this.renewalInfoIOS = variant_NullType_NitroRenewalInfoIOS;
        this.purchaseTokenAndroid = variant_NullType_String20;
        this.dataAndroid = variant_NullType_String21;
        this.signatureAndroid = variant_NullType_String22;
        this.autoRenewingAndroid = variant_NullType_Boolean2;
        this.purchaseStateAndroid = variant_NullType_Double5;
        this.isAcknowledgedAndroid = variant_NullType_Boolean3;
        this.packageNameAndroid = variant_NullType_String23;
        this.obfuscatedAccountIdAndroid = variant_NullType_String24;
        this.obfuscatedProfileIdAndroid = variant_NullType_String25;
        this.developerPayloadAndroid = variant_NullType_String26;
        this.isSuspendedAndroid = variant_NullType_Boolean4;
        this.pendingPurchaseUpdateAndroid = variant_NullType_PendingPurchaseUpdateAndroid;
    }

    public final String getId() {
        return this.id;
    }

    public final Variant_NullType_String getTransactionId() {
        return this.transactionId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final double getTransactionDate() {
        return this.transactionDate;
    }

    public final Variant_NullType_String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final Variant_NullType_String getCurrentPlanId() {
        return this.currentPlanId;
    }

    public final Variant_NullType_Array_String_ getIds() {
        return this.ids;
    }

    public final IapPlatform getPlatform() {
        return this.platform;
    }

    public final IapStore getStore() {
        return this.store;
    }

    public final double getQuantity() {
        return this.quantity;
    }

    public final PurchaseState getPurchaseState() {
        return this.purchaseState;
    }

    public final boolean isAutoRenewing() {
        return this.isAutoRenewing;
    }

    public final Variant_NullType_AdvancedCommerceInfoIOS getAdvancedCommerceInfoIOS() {
        return this.advancedCommerceInfoIOS;
    }

    public final SubscriptionBillingPlanTypeIOS getBillingPlanTypeIOS() {
        return this.billingPlanTypeIOS;
    }

    public final Variant_NullType_TransactionCommitmentInfoIOS getCommitmentInfoIOS() {
        return this.commitmentInfoIOS;
    }

    public final Variant_NullType_Double getQuantityIOS() {
        return this.quantityIOS;
    }

    public final Variant_NullType_Double getOriginalTransactionDateIOS() {
        return this.originalTransactionDateIOS;
    }

    public final Variant_NullType_String getOriginalTransactionIdentifierIOS() {
        return this.originalTransactionIdentifierIOS;
    }

    public final Variant_NullType_String getAppAccountToken() {
        return this.appAccountToken;
    }

    public final Variant_NullType_String getAppBundleIdIOS() {
        return this.appBundleIdIOS;
    }

    public final Variant_NullType_String getCountryCodeIOS() {
        return this.countryCodeIOS;
    }

    public final Variant_NullType_String getCurrencyCodeIOS() {
        return this.currencyCodeIOS;
    }

    public final Variant_NullType_String getCurrencySymbolIOS() {
        return this.currencySymbolIOS;
    }

    public final Variant_NullType_String getEnvironmentIOS() {
        return this.environmentIOS;
    }

    public final Variant_NullType_Double getExpirationDateIOS() {
        return this.expirationDateIOS;
    }

    public final Variant_NullType_Boolean isUpgradedIOS() {
        return this.isUpgradedIOS;
    }

    public final Variant_NullType_String getOfferIOS() {
        return this.offerIOS;
    }

    public final Variant_NullType_String getOwnershipTypeIOS() {
        return this.ownershipTypeIOS;
    }

    public final Variant_NullType_String getReasonIOS() {
        return this.reasonIOS;
    }

    public final Variant_NullType_String getReasonStringRepresentationIOS() {
        return this.reasonStringRepresentationIOS;
    }

    public final Variant_NullType_Double getRevocationDateIOS() {
        return this.revocationDateIOS;
    }

    public final Variant_NullType_String getRevocationReasonIOS() {
        return this.revocationReasonIOS;
    }

    public final Variant_NullType_String getStorefrontCountryCodeIOS() {
        return this.storefrontCountryCodeIOS;
    }

    public final Variant_NullType_String getSubscriptionGroupIdIOS() {
        return this.subscriptionGroupIdIOS;
    }

    public final Variant_NullType_String getTransactionReasonIOS() {
        return this.transactionReasonIOS;
    }

    public final Variant_NullType_String getWebOrderLineItemIdIOS() {
        return this.webOrderLineItemIdIOS;
    }

    public final Variant_NullType_NitroRenewalInfoIOS getRenewalInfoIOS() {
        return this.renewalInfoIOS;
    }

    public final Variant_NullType_String getPurchaseTokenAndroid() {
        return this.purchaseTokenAndroid;
    }

    public final Variant_NullType_String getDataAndroid() {
        return this.dataAndroid;
    }

    public final Variant_NullType_String getSignatureAndroid() {
        return this.signatureAndroid;
    }

    public final Variant_NullType_Boolean getAutoRenewingAndroid() {
        return this.autoRenewingAndroid;
    }

    public final Variant_NullType_Double getPurchaseStateAndroid() {
        return this.purchaseStateAndroid;
    }

    public final Variant_NullType_Boolean isAcknowledgedAndroid() {
        return this.isAcknowledgedAndroid;
    }

    public final Variant_NullType_String getPackageNameAndroid() {
        return this.packageNameAndroid;
    }

    public final Variant_NullType_String getObfuscatedAccountIdAndroid() {
        return this.obfuscatedAccountIdAndroid;
    }

    public final Variant_NullType_String getObfuscatedProfileIdAndroid() {
        return this.obfuscatedProfileIdAndroid;
    }

    public final Variant_NullType_String getDeveloperPayloadAndroid() {
        return this.developerPayloadAndroid;
    }

    public final Variant_NullType_Boolean isSuspendedAndroid() {
        return this.isSuspendedAndroid;
    }

    public final Variant_NullType_PendingPurchaseUpdateAndroid getPendingPurchaseUpdateAndroid() {
        return this.pendingPurchaseUpdateAndroid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroPurchase)) {
            return false;
        }
        NitroPurchase nitroPurchase = (NitroPurchase) other;
        return Objects.deepEquals(this.id, nitroPurchase.id) && Objects.deepEquals(this.transactionId, nitroPurchase.transactionId) && Objects.deepEquals(this.productId, nitroPurchase.productId) && Objects.deepEquals(Double.valueOf(this.transactionDate), Double.valueOf(nitroPurchase.transactionDate)) && Objects.deepEquals(this.purchaseToken, nitroPurchase.purchaseToken) && Objects.deepEquals(this.currentPlanId, nitroPurchase.currentPlanId) && Objects.deepEquals(this.ids, nitroPurchase.ids) && Objects.deepEquals(this.platform, nitroPurchase.platform) && Objects.deepEquals(this.store, nitroPurchase.store) && Objects.deepEquals(Double.valueOf(this.quantity), Double.valueOf(nitroPurchase.quantity)) && Objects.deepEquals(this.purchaseState, nitroPurchase.purchaseState) && Objects.deepEquals(Boolean.valueOf(this.isAutoRenewing), Boolean.valueOf(nitroPurchase.isAutoRenewing)) && Objects.deepEquals(this.advancedCommerceInfoIOS, nitroPurchase.advancedCommerceInfoIOS) && Objects.deepEquals(this.billingPlanTypeIOS, nitroPurchase.billingPlanTypeIOS) && Objects.deepEquals(this.commitmentInfoIOS, nitroPurchase.commitmentInfoIOS) && Objects.deepEquals(this.quantityIOS, nitroPurchase.quantityIOS) && Objects.deepEquals(this.originalTransactionDateIOS, nitroPurchase.originalTransactionDateIOS) && Objects.deepEquals(this.originalTransactionIdentifierIOS, nitroPurchase.originalTransactionIdentifierIOS) && Objects.deepEquals(this.appAccountToken, nitroPurchase.appAccountToken) && Objects.deepEquals(this.appBundleIdIOS, nitroPurchase.appBundleIdIOS) && Objects.deepEquals(this.countryCodeIOS, nitroPurchase.countryCodeIOS) && Objects.deepEquals(this.currencyCodeIOS, nitroPurchase.currencyCodeIOS) && Objects.deepEquals(this.currencySymbolIOS, nitroPurchase.currencySymbolIOS) && Objects.deepEquals(this.environmentIOS, nitroPurchase.environmentIOS) && Objects.deepEquals(this.expirationDateIOS, nitroPurchase.expirationDateIOS) && Objects.deepEquals(this.isUpgradedIOS, nitroPurchase.isUpgradedIOS) && Objects.deepEquals(this.offerIOS, nitroPurchase.offerIOS) && Objects.deepEquals(this.ownershipTypeIOS, nitroPurchase.ownershipTypeIOS) && Objects.deepEquals(this.reasonIOS, nitroPurchase.reasonIOS) && Objects.deepEquals(this.reasonStringRepresentationIOS, nitroPurchase.reasonStringRepresentationIOS) && Objects.deepEquals(this.revocationDateIOS, nitroPurchase.revocationDateIOS) && Objects.deepEquals(this.revocationReasonIOS, nitroPurchase.revocationReasonIOS) && Objects.deepEquals(this.storefrontCountryCodeIOS, nitroPurchase.storefrontCountryCodeIOS) && Objects.deepEquals(this.subscriptionGroupIdIOS, nitroPurchase.subscriptionGroupIdIOS) && Objects.deepEquals(this.transactionReasonIOS, nitroPurchase.transactionReasonIOS) && Objects.deepEquals(this.webOrderLineItemIdIOS, nitroPurchase.webOrderLineItemIdIOS) && Objects.deepEquals(this.renewalInfoIOS, nitroPurchase.renewalInfoIOS) && Objects.deepEquals(this.purchaseTokenAndroid, nitroPurchase.purchaseTokenAndroid) && Objects.deepEquals(this.dataAndroid, nitroPurchase.dataAndroid) && Objects.deepEquals(this.signatureAndroid, nitroPurchase.signatureAndroid) && Objects.deepEquals(this.autoRenewingAndroid, nitroPurchase.autoRenewingAndroid) && Objects.deepEquals(this.purchaseStateAndroid, nitroPurchase.purchaseStateAndroid) && Objects.deepEquals(this.isAcknowledgedAndroid, nitroPurchase.isAcknowledgedAndroid) && Objects.deepEquals(this.packageNameAndroid, nitroPurchase.packageNameAndroid) && Objects.deepEquals(this.obfuscatedAccountIdAndroid, nitroPurchase.obfuscatedAccountIdAndroid) && Objects.deepEquals(this.obfuscatedProfileIdAndroid, nitroPurchase.obfuscatedProfileIdAndroid) && Objects.deepEquals(this.developerPayloadAndroid, nitroPurchase.developerPayloadAndroid) && Objects.deepEquals(this.isSuspendedAndroid, nitroPurchase.isSuspendedAndroid) && Objects.deepEquals(this.pendingPurchaseUpdateAndroid, nitroPurchase.pendingPurchaseUpdateAndroid);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.id, this.transactionId, this.productId, Double.valueOf(this.transactionDate), this.purchaseToken, this.currentPlanId, this.ids, this.platform, this.store, Double.valueOf(this.quantity), this.purchaseState, Boolean.valueOf(this.isAutoRenewing), this.advancedCommerceInfoIOS, this.billingPlanTypeIOS, this.commitmentInfoIOS, this.quantityIOS, this.originalTransactionDateIOS, this.originalTransactionIdentifierIOS, this.appAccountToken, this.appBundleIdIOS, this.countryCodeIOS, this.currencyCodeIOS, this.currencySymbolIOS, this.environmentIOS, this.expirationDateIOS, this.isUpgradedIOS, this.offerIOS, this.ownershipTypeIOS, this.reasonIOS, this.reasonStringRepresentationIOS, this.revocationDateIOS, this.revocationReasonIOS, this.storefrontCountryCodeIOS, this.subscriptionGroupIdIOS, this.transactionReasonIOS, this.webOrderLineItemIdIOS, this.renewalInfoIOS, this.purchaseTokenAndroid, this.dataAndroid, this.signatureAndroid, this.autoRenewingAndroid, this.purchaseStateAndroid, this.isAcknowledgedAndroid, this.packageNameAndroid, this.obfuscatedAccountIdAndroid, this.obfuscatedProfileIdAndroid, this.developerPayloadAndroid, this.isSuspendedAndroid, this.pendingPurchaseUpdateAndroid});
    }

    /* JADX INFO: compiled from: NitroPurchase.kt */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jâ\u0003\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010%\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010(\u001a\u0004\u0018\u00010\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010*\u001a\u0004\u0018\u00010!2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010\t2\b\u0010.\u001a\u0004\u0018\u00010\t2\b\u0010/\u001a\u0004\u0018\u00010\t2\b\u00100\u001a\u0004\u0018\u00010\t2\b\u00101\u001a\u0004\u0018\u00010!2\b\u00102\u001a\u0004\u0018\u00010\t2\b\u00103\u001a\u0004\u0018\u00010\t2\b\u00104\u001a\u0004\u0018\u00010\t2\b\u00105\u001a\u0004\u0018\u00010\t2\b\u00106\u001a\u0004\u0018\u00010\t2\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010\t2\b\u0010:\u001a\u0004\u0018\u00010\t2\b\u0010;\u001a\u0004\u0018\u00010\t2\b\u0010<\u001a\u0004\u0018\u00010,2\b\u0010=\u001a\u0004\u0018\u00010!2\b\u0010>\u001a\u0004\u0018\u00010,2\b\u0010?\u001a\u0004\u0018\u00010\t2\b\u0010@\u001a\u0004\u0018\u00010\t2\b\u0010A\u001a\u0004\u0018\u00010\t2\b\u0010B\u001a\u0004\u0018\u00010\t2\b\u0010C\u001a\u0004\u0018\u00010,2\b\u0010D\u001a\u0004\u0018\u00010EH\u0003¨\u0006F"}, d2 = {"Lcom/margelo/nitro/iap/NitroPurchase$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroPurchase;", "id", "", "transactionId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "productId", "transactionDate", "", "purchaseToken", "currentPlanId", "ids", "Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;", "platform", "Lcom/margelo/nitro/iap/IapPlatform;", "store", "Lcom/margelo/nitro/iap/IapStore;", FirebaseAnalytics.Param.QUANTITY, InAppPurchaseConstants.PURCHASE_STATE, "Lcom/margelo/nitro/iap/PurchaseState;", "isAutoRenewing", "", "advancedCommerceInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceInfoIOS;", "billingPlanTypeIOS", "Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "commitmentInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_TransactionCommitmentInfoIOS;", "quantityIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "originalTransactionDateIOS", "originalTransactionIdentifierIOS", "appAccountToken", "appBundleIdIOS", "countryCodeIOS", "currencyCodeIOS", "currencySymbolIOS", "environmentIOS", "expirationDateIOS", "isUpgradedIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "offerIOS", "ownershipTypeIOS", "reasonIOS", "reasonStringRepresentationIOS", "revocationDateIOS", "revocationReasonIOS", "storefrontCountryCodeIOS", "subscriptionGroupIdIOS", "transactionReasonIOS", "webOrderLineItemIdIOS", "renewalInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_NitroRenewalInfoIOS;", "purchaseTokenAndroid", "dataAndroid", "signatureAndroid", "autoRenewingAndroid", "purchaseStateAndroid", "isAcknowledgedAndroid", "packageNameAndroid", "obfuscatedAccountIdAndroid", "obfuscatedProfileIdAndroid", "developerPayloadAndroid", "isSuspendedAndroid", "pendingPurchaseUpdateAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_PendingPurchaseUpdateAndroid;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroPurchase fromCpp(String id, Variant_NullType_String transactionId, String productId, double transactionDate, Variant_NullType_String purchaseToken, Variant_NullType_String currentPlanId, Variant_NullType_Array_String_ ids, IapPlatform platform, IapStore store, double quantity, PurchaseState purchaseState, boolean isAutoRenewing, Variant_NullType_AdvancedCommerceInfoIOS advancedCommerceInfoIOS, SubscriptionBillingPlanTypeIOS billingPlanTypeIOS, Variant_NullType_TransactionCommitmentInfoIOS commitmentInfoIOS, Variant_NullType_Double quantityIOS, Variant_NullType_Double originalTransactionDateIOS, Variant_NullType_String originalTransactionIdentifierIOS, Variant_NullType_String appAccountToken, Variant_NullType_String appBundleIdIOS, Variant_NullType_String countryCodeIOS, Variant_NullType_String currencyCodeIOS, Variant_NullType_String currencySymbolIOS, Variant_NullType_String environmentIOS, Variant_NullType_Double expirationDateIOS, Variant_NullType_Boolean isUpgradedIOS, Variant_NullType_String offerIOS, Variant_NullType_String ownershipTypeIOS, Variant_NullType_String reasonIOS, Variant_NullType_String reasonStringRepresentationIOS, Variant_NullType_Double revocationDateIOS, Variant_NullType_String revocationReasonIOS, Variant_NullType_String storefrontCountryCodeIOS, Variant_NullType_String subscriptionGroupIdIOS, Variant_NullType_String transactionReasonIOS, Variant_NullType_String webOrderLineItemIdIOS, Variant_NullType_NitroRenewalInfoIOS renewalInfoIOS, Variant_NullType_String purchaseTokenAndroid, Variant_NullType_String dataAndroid, Variant_NullType_String signatureAndroid, Variant_NullType_Boolean autoRenewingAndroid, Variant_NullType_Double purchaseStateAndroid, Variant_NullType_Boolean isAcknowledgedAndroid, Variant_NullType_String packageNameAndroid, Variant_NullType_String obfuscatedAccountIdAndroid, Variant_NullType_String obfuscatedProfileIdAndroid, Variant_NullType_String developerPayloadAndroid, Variant_NullType_Boolean isSuspendedAndroid, Variant_NullType_PendingPurchaseUpdateAndroid pendingPurchaseUpdateAndroid) {
            return new NitroPurchase(id, transactionId, productId, transactionDate, purchaseToken, currentPlanId, ids, platform, store, quantity, purchaseState, isAutoRenewing, advancedCommerceInfoIOS, billingPlanTypeIOS, commitmentInfoIOS, quantityIOS, originalTransactionDateIOS, originalTransactionIdentifierIOS, appAccountToken, appBundleIdIOS, countryCodeIOS, currencyCodeIOS, currencySymbolIOS, environmentIOS, expirationDateIOS, isUpgradedIOS, offerIOS, ownershipTypeIOS, reasonIOS, reasonStringRepresentationIOS, revocationDateIOS, revocationReasonIOS, storefrontCountryCodeIOS, subscriptionGroupIdIOS, transactionReasonIOS, webOrderLineItemIdIOS, renewalInfoIOS, purchaseTokenAndroid, dataAndroid, signatureAndroid, autoRenewingAndroid, purchaseStateAndroid, isAcknowledgedAndroid, packageNameAndroid, obfuscatedAccountIdAndroid, obfuscatedProfileIdAndroid, developerPayloadAndroid, isSuspendedAndroid, pendingPurchaseUpdateAndroid);
        }
    }
}
