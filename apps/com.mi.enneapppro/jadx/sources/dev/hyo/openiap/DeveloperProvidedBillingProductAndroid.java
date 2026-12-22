package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Ldev/hyo/openiap/DeveloperProvidedBillingProductAndroid;", "", "id", "", "offerToken", "type", "Ldev/hyo/openiap/ProductType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/ProductType;)V", "getId", "()Ljava/lang/String;", "getOfferToken", "getType", "()Ldev/hyo/openiap/ProductType;", "toJson", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeveloperProvidedBillingProductAndroid {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String id;
    private final String offerToken;
    private final ProductType type;

    public static /* synthetic */ DeveloperProvidedBillingProductAndroid copy$default(DeveloperProvidedBillingProductAndroid developerProvidedBillingProductAndroid, String str, String str2, ProductType productType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = developerProvidedBillingProductAndroid.id;
        }
        if ((i & 2) != 0) {
            str2 = developerProvidedBillingProductAndroid.offerToken;
        }
        if ((i & 4) != 0) {
            productType = developerProvidedBillingProductAndroid.type;
        }
        return developerProvidedBillingProductAndroid.copy(str, str2, productType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferToken() {
        return this.offerToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProductType getType() {
        return this.type;
    }

    public final DeveloperProvidedBillingProductAndroid copy(String id, String offerToken, ProductType type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        return new DeveloperProvidedBillingProductAndroid(id, offerToken, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeveloperProvidedBillingProductAndroid)) {
            return false;
        }
        DeveloperProvidedBillingProductAndroid developerProvidedBillingProductAndroid = (DeveloperProvidedBillingProductAndroid) other;
        return Intrinsics.areEqual(this.id, developerProvidedBillingProductAndroid.id) && Intrinsics.areEqual(this.offerToken, developerProvidedBillingProductAndroid.offerToken) && this.type == developerProvidedBillingProductAndroid.type;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.offerToken;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "DeveloperProvidedBillingProductAndroid(id=" + this.id + ", offerToken=" + this.offerToken + ", type=" + this.type + ")";
    }

    public DeveloperProvidedBillingProductAndroid(String id, String str, ProductType type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.offerToken = str;
        this.type = type;
    }

    public /* synthetic */ DeveloperProvidedBillingProductAndroid(String str, String str2, ProductType productType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, productType);
    }

    public final String getId() {
        return this.id;
    }

    public final String getOfferToken() {
        return this.offerToken;
    }

    public final ProductType getType() {
        return this.type;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/DeveloperProvidedBillingProductAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/DeveloperProvidedBillingProductAndroid;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DeveloperProvidedBillingProductAndroid fromJson(Map<String, ? extends Object> json) {
            ProductType productTypeFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("id");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "";
            }
            Object obj2 = json.get("offerToken");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = json.get("type");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            if (str3 == null || (productTypeFromJson = ProductType.INSTANCE.fromJson(str3)) == null) {
                productTypeFromJson = ProductType.InApp;
            }
            return new DeveloperProvidedBillingProductAndroid(str, str2, productTypeFromJson);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("__typename", "DeveloperProvidedBillingProductAndroid"), TuplesKt.to("id", this.id), TuplesKt.to("offerToken", this.offerToken), TuplesKt.to("type", this.type.toJson()));
    }
}
