package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeveloperProvidedBillingDetailsAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010JB\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/margelo/nitro/iap/DeveloperProvidedBillingDetailsAndroid;", "", "externalTransactionToken", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "linkUri", "originalExternalTransactionId", "products", "", "Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;[Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;)V", "getExternalTransactionToken", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getLinkUri", "getOriginalExternalTransactionId", "getProducts", "()[Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;", "[Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "(Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;[Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;)Lcom/margelo/nitro/iap/DeveloperProvidedBillingDetailsAndroid;", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeveloperProvidedBillingDetailsAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_String externalTransactionToken;
    private final Variant_NullType_String linkUri;
    private final Variant_NullType_String originalExternalTransactionId;
    private final DeveloperProvidedBillingProductAndroid[] products;

    public static /* synthetic */ DeveloperProvidedBillingDetailsAndroid copy$default(DeveloperProvidedBillingDetailsAndroid developerProvidedBillingDetailsAndroid, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, Variant_NullType_String variant_NullType_String3, DeveloperProvidedBillingProductAndroid[] developerProvidedBillingProductAndroidArr, int i, Object obj) {
        if ((i & 1) != 0) {
            variant_NullType_String = developerProvidedBillingDetailsAndroid.externalTransactionToken;
        }
        if ((i & 2) != 0) {
            variant_NullType_String2 = developerProvidedBillingDetailsAndroid.linkUri;
        }
        if ((i & 4) != 0) {
            variant_NullType_String3 = developerProvidedBillingDetailsAndroid.originalExternalTransactionId;
        }
        if ((i & 8) != 0) {
            developerProvidedBillingProductAndroidArr = developerProvidedBillingDetailsAndroid.products;
        }
        return developerProvidedBillingDetailsAndroid.copy(variant_NullType_String, variant_NullType_String2, variant_NullType_String3, developerProvidedBillingProductAndroidArr);
    }

    @JvmStatic
    private static final DeveloperProvidedBillingDetailsAndroid fromCpp(Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, Variant_NullType_String variant_NullType_String3, DeveloperProvidedBillingProductAndroid[] developerProvidedBillingProductAndroidArr) {
        return INSTANCE.fromCpp(variant_NullType_String, variant_NullType_String2, variant_NullType_String3, developerProvidedBillingProductAndroidArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getLinkUri() {
        return this.linkUri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DeveloperProvidedBillingProductAndroid[] getProducts() {
        return this.products;
    }

    public final DeveloperProvidedBillingDetailsAndroid copy(Variant_NullType_String externalTransactionToken, Variant_NullType_String linkUri, Variant_NullType_String originalExternalTransactionId, DeveloperProvidedBillingProductAndroid[] products) {
        Intrinsics.checkNotNullParameter(products, "products");
        return new DeveloperProvidedBillingDetailsAndroid(externalTransactionToken, linkUri, originalExternalTransactionId, products);
    }

    public String toString() {
        return "DeveloperProvidedBillingDetailsAndroid(externalTransactionToken=" + this.externalTransactionToken + ", linkUri=" + this.linkUri + ", originalExternalTransactionId=" + this.originalExternalTransactionId + ", products=" + Arrays.toString(this.products) + ")";
    }

    public DeveloperProvidedBillingDetailsAndroid(Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, Variant_NullType_String variant_NullType_String3, DeveloperProvidedBillingProductAndroid[] products) {
        Intrinsics.checkNotNullParameter(products, "products");
        this.externalTransactionToken = variant_NullType_String;
        this.linkUri = variant_NullType_String2;
        this.originalExternalTransactionId = variant_NullType_String3;
        this.products = products;
    }

    public final Variant_NullType_String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final Variant_NullType_String getLinkUri() {
        return this.linkUri;
    }

    public final Variant_NullType_String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public final DeveloperProvidedBillingProductAndroid[] getProducts() {
        return this.products;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeveloperProvidedBillingDetailsAndroid)) {
            return false;
        }
        DeveloperProvidedBillingDetailsAndroid developerProvidedBillingDetailsAndroid = (DeveloperProvidedBillingDetailsAndroid) other;
        return Objects.deepEquals(this.externalTransactionToken, developerProvidedBillingDetailsAndroid.externalTransactionToken) && Objects.deepEquals(this.linkUri, developerProvidedBillingDetailsAndroid.linkUri) && Objects.deepEquals(this.originalExternalTransactionId, developerProvidedBillingDetailsAndroid.originalExternalTransactionId) && Objects.deepEquals(this.products, developerProvidedBillingDetailsAndroid.products);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.externalTransactionToken, this.linkUri, this.originalExternalTransactionId, this.products});
    }

    /* JADX INFO: compiled from: DeveloperProvidedBillingDetailsAndroid.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/margelo/nitro/iap/DeveloperProvidedBillingDetailsAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/DeveloperProvidedBillingDetailsAndroid;", "externalTransactionToken", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "linkUri", "originalExternalTransactionId", "products", "", "Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;", "(Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;[Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;)Lcom/margelo/nitro/iap/DeveloperProvidedBillingDetailsAndroid;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final DeveloperProvidedBillingDetailsAndroid fromCpp(Variant_NullType_String externalTransactionToken, Variant_NullType_String linkUri, Variant_NullType_String originalExternalTransactionId, DeveloperProvidedBillingProductAndroid[] products) {
            return new DeveloperProvidedBillingDetailsAndroid(externalTransactionToken, linkUri, originalExternalTransactionId, products);
        }
    }
}
