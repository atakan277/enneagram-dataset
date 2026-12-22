package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Ldev/hyo/openiap/AdvancedCommerceItemIOS;", "", "details", "Ldev/hyo/openiap/AdvancedCommerceItemDetailsIOS;", "refunds", "", "Ldev/hyo/openiap/AdvancedCommerceRefundIOS;", "revocationDate", "", "<init>", "(Ldev/hyo/openiap/AdvancedCommerceItemDetailsIOS;Ljava/util/List;Ljava/lang/Double;)V", "getDetails", "()Ldev/hyo/openiap/AdvancedCommerceItemDetailsIOS;", "getRefunds", "()Ljava/util/List;", "getRevocationDate", "()Ljava/lang/Double;", "Ljava/lang/Double;", "toJson", "", "", "component1", "component2", "component3", "copy", "(Ldev/hyo/openiap/AdvancedCommerceItemDetailsIOS;Ljava/util/List;Ljava/lang/Double;)Ldev/hyo/openiap/AdvancedCommerceItemIOS;", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AdvancedCommerceItemIOS {
    private final AdvancedCommerceItemDetailsIOS details;
    private final List<AdvancedCommerceRefundIOS> refunds;
    private final Double revocationDate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public AdvancedCommerceItemIOS() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdvancedCommerceItemIOS copy$default(AdvancedCommerceItemIOS advancedCommerceItemIOS, AdvancedCommerceItemDetailsIOS advancedCommerceItemDetailsIOS, List list, Double d, int i, Object obj) {
        if ((i & 1) != 0) {
            advancedCommerceItemDetailsIOS = advancedCommerceItemIOS.details;
        }
        if ((i & 2) != 0) {
            list = advancedCommerceItemIOS.refunds;
        }
        if ((i & 4) != 0) {
            d = advancedCommerceItemIOS.revocationDate;
        }
        return advancedCommerceItemIOS.copy(advancedCommerceItemDetailsIOS, list, d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdvancedCommerceItemDetailsIOS getDetails() {
        return this.details;
    }

    public final List<AdvancedCommerceRefundIOS> component2() {
        return this.refunds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getRevocationDate() {
        return this.revocationDate;
    }

    public final AdvancedCommerceItemIOS copy(AdvancedCommerceItemDetailsIOS details, List<AdvancedCommerceRefundIOS> refunds, Double revocationDate) {
        return new AdvancedCommerceItemIOS(details, refunds, revocationDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvancedCommerceItemIOS)) {
            return false;
        }
        AdvancedCommerceItemIOS advancedCommerceItemIOS = (AdvancedCommerceItemIOS) other;
        return Intrinsics.areEqual(this.details, advancedCommerceItemIOS.details) && Intrinsics.areEqual(this.refunds, advancedCommerceItemIOS.refunds) && Intrinsics.areEqual((Object) this.revocationDate, (Object) advancedCommerceItemIOS.revocationDate);
    }

    public int hashCode() {
        AdvancedCommerceItemDetailsIOS advancedCommerceItemDetailsIOS = this.details;
        int iHashCode = (advancedCommerceItemDetailsIOS == null ? 0 : advancedCommerceItemDetailsIOS.hashCode()) * 31;
        List<AdvancedCommerceRefundIOS> list = this.refunds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Double d = this.revocationDate;
        return iHashCode2 + (d != null ? d.hashCode() : 0);
    }

    public String toString() {
        return "AdvancedCommerceItemIOS(details=" + this.details + ", refunds=" + this.refunds + ", revocationDate=" + this.revocationDate + ")";
    }

    public AdvancedCommerceItemIOS(AdvancedCommerceItemDetailsIOS advancedCommerceItemDetailsIOS, List<AdvancedCommerceRefundIOS> list, Double d) {
        this.details = advancedCommerceItemDetailsIOS;
        this.refunds = list;
        this.revocationDate = d;
    }

    public /* synthetic */ AdvancedCommerceItemIOS(AdvancedCommerceItemDetailsIOS advancedCommerceItemDetailsIOS, List list, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : advancedCommerceItemDetailsIOS, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : d);
    }

    public final AdvancedCommerceItemDetailsIOS getDetails() {
        return this.details;
    }

    public final List<AdvancedCommerceRefundIOS> getRefunds() {
        return this.refunds;
    }

    public final Double getRevocationDate() {
        return this.revocationDate;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/AdvancedCommerceItemIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/AdvancedCommerceItemIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AdvancedCommerceItemIOS fromJson(Map<String, ? extends Object> json) {
            ArrayList arrayList;
            AdvancedCommerceRefundIOS advancedCommerceRefundIOSFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("details");
            Map<String, ? extends Object> map = obj instanceof Map ? (Map) obj : null;
            AdvancedCommerceItemDetailsIOS advancedCommerceItemDetailsIOSFromJson = map != null ? AdvancedCommerceItemDetailsIOS.INSTANCE.fromJson(map) : null;
            Object obj2 = json.get("refunds");
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    Map<String, ? extends Object> map2 = obj3 instanceof Map ? (Map) obj3 : null;
                    if (map2 == null || (advancedCommerceRefundIOSFromJson = AdvancedCommerceRefundIOS.INSTANCE.fromJson(map2)) == null) {
                        throw new IllegalArgumentException("Missing required object for AdvancedCommerceRefundIOS");
                    }
                    if (advancedCommerceRefundIOSFromJson != null) {
                        arrayList2.add(advancedCommerceRefundIOSFromJson);
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            Object obj4 = json.get("revocationDate");
            Number number = obj4 instanceof Number ? (Number) obj4 : null;
            return new AdvancedCommerceItemIOS(advancedCommerceItemDetailsIOSFromJson, arrayList, number != null ? Double.valueOf(number.doubleValue()) : null);
        }
    }

    public final Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("__typename", "AdvancedCommerceItemIOS");
        AdvancedCommerceItemDetailsIOS advancedCommerceItemDetailsIOS = this.details;
        ArrayList arrayList = null;
        pairArr[1] = TuplesKt.to("details", advancedCommerceItemDetailsIOS != null ? advancedCommerceItemDetailsIOS.toJson() : null);
        List<AdvancedCommerceRefundIOS> list = this.refunds;
        if (list != null) {
            List<AdvancedCommerceRefundIOS> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((AdvancedCommerceRefundIOS) it.next()).toJson());
            }
            arrayList = arrayList2;
        }
        pairArr[2] = TuplesKt.to("refunds", arrayList);
        pairArr[3] = TuplesKt.to("revocationDate", this.revocationDate);
        return MapsKt.mapOf(pairArr);
    }
}
