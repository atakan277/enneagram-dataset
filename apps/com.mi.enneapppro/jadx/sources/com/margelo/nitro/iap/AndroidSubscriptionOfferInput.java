package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSubscriptionOfferInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/margelo/nitro/iap/AndroidSubscriptionOfferInput;", "", "offerToken", "", "sku", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOfferToken", "()Ljava/lang/String;", "getSku", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AndroidSubscriptionOfferInput {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String offerToken;
    private final String sku;

    public static /* synthetic */ AndroidSubscriptionOfferInput copy$default(AndroidSubscriptionOfferInput androidSubscriptionOfferInput, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = androidSubscriptionOfferInput.offerToken;
        }
        if ((i & 2) != 0) {
            str2 = androidSubscriptionOfferInput.sku;
        }
        return androidSubscriptionOfferInput.copy(str, str2);
    }

    @JvmStatic
    private static final AndroidSubscriptionOfferInput fromCpp(String str, String str2) {
        return INSTANCE.fromCpp(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferToken() {
        return this.offerToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    public final AndroidSubscriptionOfferInput copy(String offerToken, String sku) {
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(sku, "sku");
        return new AndroidSubscriptionOfferInput(offerToken, sku);
    }

    public String toString() {
        return "AndroidSubscriptionOfferInput(offerToken=" + this.offerToken + ", sku=" + this.sku + ")";
    }

    public AndroidSubscriptionOfferInput(String offerToken, String sku) {
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.offerToken = offerToken;
        this.sku = sku;
    }

    public final String getOfferToken() {
        return this.offerToken;
    }

    public final String getSku() {
        return this.sku;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidSubscriptionOfferInput)) {
            return false;
        }
        AndroidSubscriptionOfferInput androidSubscriptionOfferInput = (AndroidSubscriptionOfferInput) other;
        return Objects.deepEquals(this.offerToken, androidSubscriptionOfferInput.offerToken) && Objects.deepEquals(this.sku, androidSubscriptionOfferInput.sku);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.offerToken, this.sku});
    }

    /* JADX INFO: compiled from: AndroidSubscriptionOfferInput.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¨\u0006\t"}, d2 = {"Lcom/margelo/nitro/iap/AndroidSubscriptionOfferInput$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/AndroidSubscriptionOfferInput;", "offerToken", "", "sku", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final AndroidSubscriptionOfferInput fromCpp(String offerToken, String sku) {
            return new AndroidSubscriptionOfferInput(offerToken, sku);
        }
    }
}
