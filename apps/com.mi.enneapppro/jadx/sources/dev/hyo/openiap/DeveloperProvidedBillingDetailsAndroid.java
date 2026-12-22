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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Ldev/hyo/openiap/DeveloperProvidedBillingDetailsAndroid;", "", "externalTransactionToken", "", "linkUri", "originalExternalTransactionId", "products", "", "Ldev/hyo/openiap/DeveloperProvidedBillingProductAndroid;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getExternalTransactionToken", "()Ljava/lang/String;", "getLinkUri", "getOriginalExternalTransactionId", "getProducts", "()Ljava/util/List;", "toJson", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeveloperProvidedBillingDetailsAndroid {
    private final String externalTransactionToken;
    private final String linkUri;
    private final String originalExternalTransactionId;
    private final List<DeveloperProvidedBillingProductAndroid> products;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeveloperProvidedBillingDetailsAndroid copy$default(DeveloperProvidedBillingDetailsAndroid developerProvidedBillingDetailsAndroid, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = developerProvidedBillingDetailsAndroid.externalTransactionToken;
        }
        if ((i & 2) != 0) {
            str2 = developerProvidedBillingDetailsAndroid.linkUri;
        }
        if ((i & 4) != 0) {
            str3 = developerProvidedBillingDetailsAndroid.originalExternalTransactionId;
        }
        if ((i & 8) != 0) {
            list = developerProvidedBillingDetailsAndroid.products;
        }
        return developerProvidedBillingDetailsAndroid.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLinkUri() {
        return this.linkUri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public final List<DeveloperProvidedBillingProductAndroid> component4() {
        return this.products;
    }

    public final DeveloperProvidedBillingDetailsAndroid copy(String externalTransactionToken, String linkUri, String originalExternalTransactionId, List<DeveloperProvidedBillingProductAndroid> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        return new DeveloperProvidedBillingDetailsAndroid(externalTransactionToken, linkUri, originalExternalTransactionId, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeveloperProvidedBillingDetailsAndroid)) {
            return false;
        }
        DeveloperProvidedBillingDetailsAndroid developerProvidedBillingDetailsAndroid = (DeveloperProvidedBillingDetailsAndroid) other;
        return Intrinsics.areEqual(this.externalTransactionToken, developerProvidedBillingDetailsAndroid.externalTransactionToken) && Intrinsics.areEqual(this.linkUri, developerProvidedBillingDetailsAndroid.linkUri) && Intrinsics.areEqual(this.originalExternalTransactionId, developerProvidedBillingDetailsAndroid.originalExternalTransactionId) && Intrinsics.areEqual(this.products, developerProvidedBillingDetailsAndroid.products);
    }

    public int hashCode() {
        String str = this.externalTransactionToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.linkUri;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originalExternalTransactionId;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.products.hashCode();
    }

    public String toString() {
        return "DeveloperProvidedBillingDetailsAndroid(externalTransactionToken=" + this.externalTransactionToken + ", linkUri=" + this.linkUri + ", originalExternalTransactionId=" + this.originalExternalTransactionId + ", products=" + this.products + ")";
    }

    public DeveloperProvidedBillingDetailsAndroid(String str, String str2, String str3, List<DeveloperProvidedBillingProductAndroid> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        this.externalTransactionToken = str;
        this.linkUri = str2;
        this.originalExternalTransactionId = str3;
        this.products = products;
    }

    public /* synthetic */ DeveloperProvidedBillingDetailsAndroid(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, list);
    }

    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final String getLinkUri() {
        return this.linkUri;
    }

    public final String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public final List<DeveloperProvidedBillingProductAndroid> getProducts() {
        return this.products;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/DeveloperProvidedBillingDetailsAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/DeveloperProvidedBillingDetailsAndroid;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DeveloperProvidedBillingDetailsAndroid fromJson(Map<String, ? extends Object> json) {
            ArrayList arrayListEmptyList;
            DeveloperProvidedBillingProductAndroid developerProvidedBillingProductAndroidFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("externalTransactionToken");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = json.get("linkUri");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = json.get("originalExternalTransactionId");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = json.get("products");
            List list = obj4 instanceof List ? (List) obj4 : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : list) {
                    Map<String, ? extends Object> map = obj5 instanceof Map ? (Map) obj5 : null;
                    if (map == null || (developerProvidedBillingProductAndroidFromJson = DeveloperProvidedBillingProductAndroid.INSTANCE.fromJson(map)) == null) {
                        throw new IllegalArgumentException("Missing required object for DeveloperProvidedBillingProductAndroid");
                    }
                    if (developerProvidedBillingProductAndroidFromJson != null) {
                        arrayList.add(developerProvidedBillingProductAndroidFromJson);
                    }
                }
                arrayListEmptyList = arrayList;
            } else {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            return new DeveloperProvidedBillingDetailsAndroid(str, str2, str3, arrayListEmptyList);
        }
    }

    public final Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("__typename", "DeveloperProvidedBillingDetailsAndroid");
        pairArr[1] = TuplesKt.to("externalTransactionToken", this.externalTransactionToken);
        pairArr[2] = TuplesKt.to("linkUri", this.linkUri);
        pairArr[3] = TuplesKt.to("originalExternalTransactionId", this.originalExternalTransactionId);
        List<DeveloperProvidedBillingProductAndroid> list = this.products;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((DeveloperProvidedBillingProductAndroid) it.next()).toJson());
        }
        pairArr[4] = TuplesKt.to("products", arrayList);
        return MapsKt.mapOf(pairArr);
    }
}
