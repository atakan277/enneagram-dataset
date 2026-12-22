package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0001*Bi\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jm\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006+"}, d2 = {"Ldev/hyo/openiap/AdvancedCommerceInfoIOS;", "", "description", "", "displayName", "estimatedTax", FirebaseAnalytics.Param.ITEMS, "", "Ldev/hyo/openiap/AdvancedCommerceItemIOS;", "requestReferenceId", "taxCode", "taxExclusivePrice", "taxRate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getDisplayName", "getEstimatedTax", "getItems", "()Ljava/util/List;", "getRequestReferenceId", "getTaxCode", "getTaxExclusivePrice", "getTaxRate", "toJson", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AdvancedCommerceInfoIOS {
    private final String description;
    private final String displayName;
    private final String estimatedTax;
    private final List<AdvancedCommerceItemIOS> items;
    private final String requestReferenceId;
    private final String taxCode;
    private final String taxExclusivePrice;
    private final String taxRate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEstimatedTax() {
        return this.estimatedTax;
    }

    public final List<AdvancedCommerceItemIOS> component4() {
        return this.items;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRequestReferenceId() {
        return this.requestReferenceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTaxCode() {
        return this.taxCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTaxExclusivePrice() {
        return this.taxExclusivePrice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTaxRate() {
        return this.taxRate;
    }

    public final AdvancedCommerceInfoIOS copy(String description, String displayName, String estimatedTax, List<AdvancedCommerceItemIOS> items, String requestReferenceId, String taxCode, String taxExclusivePrice, String taxRate) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new AdvancedCommerceInfoIOS(description, displayName, estimatedTax, items, requestReferenceId, taxCode, taxExclusivePrice, taxRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvancedCommerceInfoIOS)) {
            return false;
        }
        AdvancedCommerceInfoIOS advancedCommerceInfoIOS = (AdvancedCommerceInfoIOS) other;
        return Intrinsics.areEqual(this.description, advancedCommerceInfoIOS.description) && Intrinsics.areEqual(this.displayName, advancedCommerceInfoIOS.displayName) && Intrinsics.areEqual(this.estimatedTax, advancedCommerceInfoIOS.estimatedTax) && Intrinsics.areEqual(this.items, advancedCommerceInfoIOS.items) && Intrinsics.areEqual(this.requestReferenceId, advancedCommerceInfoIOS.requestReferenceId) && Intrinsics.areEqual(this.taxCode, advancedCommerceInfoIOS.taxCode) && Intrinsics.areEqual(this.taxExclusivePrice, advancedCommerceInfoIOS.taxExclusivePrice) && Intrinsics.areEqual(this.taxRate, advancedCommerceInfoIOS.taxRate);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.estimatedTax;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.items.hashCode()) * 31;
        String str4 = this.requestReferenceId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.taxCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.taxExclusivePrice;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.taxRate;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "AdvancedCommerceInfoIOS(description=" + this.description + ", displayName=" + this.displayName + ", estimatedTax=" + this.estimatedTax + ", items=" + this.items + ", requestReferenceId=" + this.requestReferenceId + ", taxCode=" + this.taxCode + ", taxExclusivePrice=" + this.taxExclusivePrice + ", taxRate=" + this.taxRate + ")";
    }

    public AdvancedCommerceInfoIOS(String str, String str2, String str3, List<AdvancedCommerceItemIOS> items, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.description = str;
        this.displayName = str2;
        this.estimatedTax = str3;
        this.items = items;
        this.requestReferenceId = str4;
        this.taxCode = str5;
        this.taxExclusivePrice = str6;
        this.taxRate = str7;
    }

    public /* synthetic */ AdvancedCommerceInfoIOS(String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, list, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getEstimatedTax() {
        return this.estimatedTax;
    }

    public final List<AdvancedCommerceItemIOS> getItems() {
        return this.items;
    }

    public final String getRequestReferenceId() {
        return this.requestReferenceId;
    }

    public final String getTaxCode() {
        return this.taxCode;
    }

    public final String getTaxExclusivePrice() {
        return this.taxExclusivePrice;
    }

    public final String getTaxRate() {
        return this.taxRate;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/AdvancedCommerceInfoIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/AdvancedCommerceInfoIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AdvancedCommerceInfoIOS fromJson(Map<String, ? extends Object> json) {
            List listEmptyList;
            AdvancedCommerceItemIOS advancedCommerceItemIOSFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("description");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = json.get("displayName");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = json.get("estimatedTax");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = json.get(FirebaseAnalytics.Param.ITEMS);
            List list = obj4 instanceof List ? (List) obj4 : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : list) {
                    Map<String, ? extends Object> map = obj5 instanceof Map ? (Map) obj5 : null;
                    if (map == null || (advancedCommerceItemIOSFromJson = AdvancedCommerceItemIOS.INSTANCE.fromJson(map)) == null) {
                        throw new IllegalArgumentException("Missing required object for AdvancedCommerceItemIOS");
                    }
                    if (advancedCommerceItemIOSFromJson != null) {
                        arrayList.add(advancedCommerceItemIOSFromJson);
                    }
                }
                listEmptyList = arrayList;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            Object obj6 = json.get("requestReferenceId");
            String str4 = obj6 instanceof String ? (String) obj6 : null;
            Object obj7 = json.get("taxCode");
            String str5 = obj7 instanceof String ? (String) obj7 : null;
            Object obj8 = json.get("taxExclusivePrice");
            String str6 = obj8 instanceof String ? (String) obj8 : null;
            Object obj9 = json.get("taxRate");
            return new AdvancedCommerceInfoIOS(str, str2, str3, listEmptyList, str4, str5, str6, obj9 instanceof String ? (String) obj9 : null);
        }
    }

    public final Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("__typename", "AdvancedCommerceInfoIOS");
        pairArr[1] = TuplesKt.to("description", this.description);
        pairArr[2] = TuplesKt.to("displayName", this.displayName);
        pairArr[3] = TuplesKt.to("estimatedTax", this.estimatedTax);
        List<AdvancedCommerceItemIOS> list = this.items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AdvancedCommerceItemIOS) it.next()).toJson());
        }
        pairArr[4] = TuplesKt.to(FirebaseAnalytics.Param.ITEMS, arrayList);
        pairArr[5] = TuplesKt.to("requestReferenceId", this.requestReferenceId);
        pairArr[6] = TuplesKt.to("taxCode", this.taxCode);
        pairArr[7] = TuplesKt.to("taxExclusivePrice", this.taxExclusivePrice);
        pairArr[8] = TuplesKt.to("taxRate", this.taxRate);
        return MapsKt.mapOf(pairArr);
    }
}
