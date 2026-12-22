package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserChoiceBillingDetails.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003¢\u0006\u0002\u0010\u0013J@\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/margelo/nitro/iap/UserChoiceBillingDetails;", "", "externalTransactionToken", "", "originalExternalTransactionId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "productDetailsAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;", "products", "", "<init>", "(Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;[Ljava/lang/String;)V", "getExternalTransactionToken", "()Ljava/lang/String;", "getOriginalExternalTransactionId", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getProductDetailsAndroid", "()Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;", "getProducts", "()[Ljava/lang/String;", "[Ljava/lang/String;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;[Ljava/lang/String;)Lcom/margelo/nitro/iap/UserChoiceBillingDetails;", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserChoiceBillingDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String externalTransactionToken;
    private final Variant_NullType_String originalExternalTransactionId;
    private final Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ productDetailsAndroid;
    private final String[] products;

    public static /* synthetic */ UserChoiceBillingDetails copy$default(UserChoiceBillingDetails userChoiceBillingDetails, String str, Variant_NullType_String variant_NullType_String, Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ variant_NullType_Array_DeveloperProvidedBillingProductAndroid_, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userChoiceBillingDetails.externalTransactionToken;
        }
        if ((i & 2) != 0) {
            variant_NullType_String = userChoiceBillingDetails.originalExternalTransactionId;
        }
        if ((i & 4) != 0) {
            variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ = userChoiceBillingDetails.productDetailsAndroid;
        }
        if ((i & 8) != 0) {
            strArr = userChoiceBillingDetails.products;
        }
        return userChoiceBillingDetails.copy(str, variant_NullType_String, variant_NullType_Array_DeveloperProvidedBillingProductAndroid_, strArr);
    }

    @JvmStatic
    private static final UserChoiceBillingDetails fromCpp(String str, Variant_NullType_String variant_NullType_String, Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ variant_NullType_Array_DeveloperProvidedBillingProductAndroid_, String[] strArr) {
        return INSTANCE.fromCpp(str, variant_NullType_String, variant_NullType_Array_DeveloperProvidedBillingProductAndroid_, strArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ getProductDetailsAndroid() {
        return this.productDetailsAndroid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String[] getProducts() {
        return this.products;
    }

    public final UserChoiceBillingDetails copy(String externalTransactionToken, Variant_NullType_String originalExternalTransactionId, Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ productDetailsAndroid, String[] products) {
        Intrinsics.checkNotNullParameter(externalTransactionToken, "externalTransactionToken");
        Intrinsics.checkNotNullParameter(products, "products");
        return new UserChoiceBillingDetails(externalTransactionToken, originalExternalTransactionId, productDetailsAndroid, products);
    }

    public String toString() {
        return "UserChoiceBillingDetails(externalTransactionToken=" + this.externalTransactionToken + ", originalExternalTransactionId=" + this.originalExternalTransactionId + ", productDetailsAndroid=" + this.productDetailsAndroid + ", products=" + Arrays.toString(this.products) + ")";
    }

    public UserChoiceBillingDetails(String externalTransactionToken, Variant_NullType_String variant_NullType_String, Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ variant_NullType_Array_DeveloperProvidedBillingProductAndroid_, String[] products) {
        Intrinsics.checkNotNullParameter(externalTransactionToken, "externalTransactionToken");
        Intrinsics.checkNotNullParameter(products, "products");
        this.externalTransactionToken = externalTransactionToken;
        this.originalExternalTransactionId = variant_NullType_String;
        this.productDetailsAndroid = variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;
        this.products = products;
    }

    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final Variant_NullType_String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public final Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ getProductDetailsAndroid() {
        return this.productDetailsAndroid;
    }

    public final String[] getProducts() {
        return this.products;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserChoiceBillingDetails)) {
            return false;
        }
        UserChoiceBillingDetails userChoiceBillingDetails = (UserChoiceBillingDetails) other;
        return Objects.deepEquals(this.externalTransactionToken, userChoiceBillingDetails.externalTransactionToken) && Objects.deepEquals(this.originalExternalTransactionId, userChoiceBillingDetails.originalExternalTransactionId) && Objects.deepEquals(this.productDetailsAndroid, userChoiceBillingDetails.productDetailsAndroid) && Objects.deepEquals(this.products, userChoiceBillingDetails.products);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.externalTransactionToken, this.originalExternalTransactionId, this.productDetailsAndroid, this.products});
    }

    /* JADX INFO: compiled from: UserChoiceBillingDetails.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rH\u0003¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/margelo/nitro/iap/UserChoiceBillingDetails$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/UserChoiceBillingDetails;", "externalTransactionToken", "", "originalExternalTransactionId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "productDetailsAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;", "products", "", "(Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;[Ljava/lang/String;)Lcom/margelo/nitro/iap/UserChoiceBillingDetails;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final UserChoiceBillingDetails fromCpp(String externalTransactionToken, Variant_NullType_String originalExternalTransactionId, Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ productDetailsAndroid, String[] products) {
            return new UserChoiceBillingDetails(externalTransactionToken, originalExternalTransactionId, productDetailsAndroid, products);
        }
    }
}
