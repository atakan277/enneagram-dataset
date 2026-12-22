package dev.hyo.openiap.listener;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import dev.hyo.openiap.DeveloperProvidedBillingProductAndroid;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeveloperProvidedBillingListener.kt */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated(message = "Use DeveloperProvidedBillingDetailsAndroid instead. Scheduled for removal in OpenIAP 3.0.")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Ldev/hyo/openiap/listener/DeveloperProvidedBillingDetails;", "", "externalTransactionToken", "", "linkUri", "originalExternalTransactionId", "products", "", "Ldev/hyo/openiap/DeveloperProvidedBillingProductAndroid;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getExternalTransactionToken", "()Ljava/lang/String;", "getLinkUri", "getOriginalExternalTransactionId", "getProducts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeveloperProvidedBillingDetails {
    public static final int $stable = 8;
    private final String externalTransactionToken;
    private final String linkUri;
    private final String originalExternalTransactionId;
    private final List<DeveloperProvidedBillingProductAndroid> products;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeveloperProvidedBillingDetails copy$default(DeveloperProvidedBillingDetails developerProvidedBillingDetails, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = developerProvidedBillingDetails.externalTransactionToken;
        }
        if ((i & 2) != 0) {
            str2 = developerProvidedBillingDetails.linkUri;
        }
        if ((i & 4) != 0) {
            str3 = developerProvidedBillingDetails.originalExternalTransactionId;
        }
        if ((i & 8) != 0) {
            list = developerProvidedBillingDetails.products;
        }
        return developerProvidedBillingDetails.copy(str, str2, str3, list);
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

    public final DeveloperProvidedBillingDetails copy(String externalTransactionToken, String linkUri, String originalExternalTransactionId, List<DeveloperProvidedBillingProductAndroid> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        return new DeveloperProvidedBillingDetails(externalTransactionToken, linkUri, originalExternalTransactionId, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeveloperProvidedBillingDetails)) {
            return false;
        }
        DeveloperProvidedBillingDetails developerProvidedBillingDetails = (DeveloperProvidedBillingDetails) other;
        return Intrinsics.areEqual(this.externalTransactionToken, developerProvidedBillingDetails.externalTransactionToken) && Intrinsics.areEqual(this.linkUri, developerProvidedBillingDetails.linkUri) && Intrinsics.areEqual(this.originalExternalTransactionId, developerProvidedBillingDetails.originalExternalTransactionId) && Intrinsics.areEqual(this.products, developerProvidedBillingDetails.products);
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
        return "DeveloperProvidedBillingDetails(externalTransactionToken=" + this.externalTransactionToken + ", linkUri=" + this.linkUri + ", originalExternalTransactionId=" + this.originalExternalTransactionId + ", products=" + this.products + ")";
    }

    public DeveloperProvidedBillingDetails(String str, String str2, String str3, List<DeveloperProvidedBillingProductAndroid> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        this.externalTransactionToken = str;
        this.linkUri = str2;
        this.originalExternalTransactionId = str3;
        this.products = products;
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

    public /* synthetic */ DeveloperProvidedBillingDetails(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<DeveloperProvidedBillingProductAndroid> getProducts() {
        return this.products;
    }
}
