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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007B;\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u000bJ\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR.\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\"\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001f"}, d2 = {"Ldev/hyo/openiap/UserChoiceBillingDetails;", "", "externalTransactionToken", "", "products", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "productDetailsAndroid", "Ldev/hyo/openiap/DeveloperProvidedBillingProductAndroid;", "originalExternalTransactionId", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getExternalTransactionToken", "()Ljava/lang/String;", "getProducts", "()Ljava/util/List;", "value", "getProductDetailsAndroid", "getOriginalExternalTransactionId", "toJson", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserChoiceBillingDetails {
    private final String externalTransactionToken;
    private String originalExternalTransactionId;
    private List<DeveloperProvidedBillingProductAndroid> productDetailsAndroid;
    private final List<String> products;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserChoiceBillingDetails copy$default(UserChoiceBillingDetails userChoiceBillingDetails, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userChoiceBillingDetails.externalTransactionToken;
        }
        if ((i & 2) != 0) {
            list = userChoiceBillingDetails.products;
        }
        return userChoiceBillingDetails.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final List<String> component2() {
        return this.products;
    }

    public final UserChoiceBillingDetails copy(String externalTransactionToken, List<String> products) {
        Intrinsics.checkNotNullParameter(externalTransactionToken, "externalTransactionToken");
        Intrinsics.checkNotNullParameter(products, "products");
        return new UserChoiceBillingDetails(externalTransactionToken, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserChoiceBillingDetails)) {
            return false;
        }
        UserChoiceBillingDetails userChoiceBillingDetails = (UserChoiceBillingDetails) other;
        return Intrinsics.areEqual(this.externalTransactionToken, userChoiceBillingDetails.externalTransactionToken) && Intrinsics.areEqual(this.products, userChoiceBillingDetails.products);
    }

    public int hashCode() {
        return (this.externalTransactionToken.hashCode() * 31) + this.products.hashCode();
    }

    public String toString() {
        return "UserChoiceBillingDetails(externalTransactionToken=" + this.externalTransactionToken + ", products=" + this.products + ")";
    }

    public UserChoiceBillingDetails(String externalTransactionToken, List<String> products) {
        Intrinsics.checkNotNullParameter(externalTransactionToken, "externalTransactionToken");
        Intrinsics.checkNotNullParameter(products, "products");
        this.externalTransactionToken = externalTransactionToken;
        this.products = products;
    }

    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final List<String> getProducts() {
        return this.products;
    }

    public final List<DeveloperProvidedBillingProductAndroid> getProductDetailsAndroid() {
        return this.productDetailsAndroid;
    }

    public final String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public /* synthetic */ UserChoiceBillingDetails(String str, List list, List list2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, list2, (i & 8) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserChoiceBillingDetails(String externalTransactionToken, List<String> products, List<DeveloperProvidedBillingProductAndroid> list, String str) {
        this(externalTransactionToken, products);
        Intrinsics.checkNotNullParameter(externalTransactionToken, "externalTransactionToken");
        Intrinsics.checkNotNullParameter(products, "products");
        this.productDetailsAndroid = list;
        this.originalExternalTransactionId = str;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/UserChoiceBillingDetails$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/UserChoiceBillingDetails;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UserChoiceBillingDetails fromJson(Map<String, ? extends Object> json) {
            ArrayList arrayListEmptyList;
            ArrayList arrayList;
            DeveloperProvidedBillingProductAndroid developerProvidedBillingProductAndroidFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("externalTransactionToken");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "";
            }
            Object obj2 = json.get("products");
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    String str2 = obj3 instanceof String ? (String) obj3 : null;
                    if (str2 != null) {
                        arrayList2.add(str2);
                    }
                }
                arrayListEmptyList = arrayList2;
            }
            Object obj4 = json.get("productDetailsAndroid");
            List list2 = obj4 instanceof List ? (List) obj4 : null;
            if (list2 != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : list2) {
                    Map<String, ? extends Object> map = obj5 instanceof Map ? (Map) obj5 : null;
                    if (map == null || (developerProvidedBillingProductAndroidFromJson = DeveloperProvidedBillingProductAndroid.INSTANCE.fromJson(map)) == null) {
                        throw new IllegalArgumentException("Missing required object for DeveloperProvidedBillingProductAndroid");
                    }
                    if (developerProvidedBillingProductAndroidFromJson != null) {
                        arrayList3.add(developerProvidedBillingProductAndroidFromJson);
                    }
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            Object obj6 = json.get("originalExternalTransactionId");
            return new UserChoiceBillingDetails(str, arrayListEmptyList, arrayList, obj6 instanceof String ? (String) obj6 : null);
        }
    }

    public final Map<String, Object> toJson() {
        ArrayList arrayList;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("__typename", "UserChoiceBillingDetails");
        pairArr[1] = TuplesKt.to("externalTransactionToken", this.externalTransactionToken);
        pairArr[2] = TuplesKt.to("originalExternalTransactionId", this.originalExternalTransactionId);
        pairArr[3] = TuplesKt.to("products", this.products);
        List<DeveloperProvidedBillingProductAndroid> list = this.productDetailsAndroid;
        if (list != null) {
            List<DeveloperProvidedBillingProductAndroid> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((DeveloperProvidedBillingProductAndroid) it.next()).toJson());
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        pairArr[4] = TuplesKt.to("productDetailsAndroid", arrayList);
        return MapsKt.mapOf(pairArr);
    }
}
