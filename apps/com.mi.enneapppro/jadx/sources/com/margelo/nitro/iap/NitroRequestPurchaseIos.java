package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroRequestPurchaseIos.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 92\u00020\u0001:\u00019Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010+\u001a\u00020,H\u0016J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u007f\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006:"}, d2 = {"Lcom/margelo/nitro/iap/NitroRequestPurchaseIos;", "", "sku", "", "andDangerouslyFinishTransactionAutomatically", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "appAccountToken", "Lcom/margelo/nitro/iap/Variant_NullType_String;", FirebaseAnalytics.Param.QUANTITY, "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "withOffer", "Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_;", "advancedCommerceData", "billingPlanType", "Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "compactJWS", "promotionalOfferJWS", "Lcom/margelo/nitro/iap/Variant_NullType_PromotionalOfferJwsInputIOS;", "winBackOffer", "Lcom/margelo/nitro/iap/Variant_NullType_WinBackOfferInputIOS;", "<init>", "(Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_PromotionalOfferJwsInputIOS;Lcom/margelo/nitro/iap/Variant_NullType_WinBackOfferInputIOS;)V", "getSku", "()Ljava/lang/String;", "getAndDangerouslyFinishTransactionAutomatically", "()Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "getAppAccountToken", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getQuantity", "()Lcom/margelo/nitro/iap/Variant_NullType_Double;", "getWithOffer", "()Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_;", "getAdvancedCommerceData", "getBillingPlanType", "()Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "getCompactJWS", "getPromotionalOfferJWS", "()Lcom/margelo/nitro/iap/Variant_NullType_PromotionalOfferJwsInputIOS;", "getWinBackOffer", "()Lcom/margelo/nitro/iap/Variant_NullType_WinBackOfferInputIOS;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroRequestPurchaseIos {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_String advancedCommerceData;
    private final Variant_NullType_Boolean andDangerouslyFinishTransactionAutomatically;
    private final Variant_NullType_String appAccountToken;
    private final SubscriptionBillingPlanTypeIOS billingPlanType;
    private final Variant_NullType_String compactJWS;
    private final Variant_NullType_PromotionalOfferJwsInputIOS promotionalOfferJWS;
    private final Variant_NullType_Double quantity;
    private final String sku;
    private final Variant_NullType_WinBackOfferInputIOS winBackOffer;
    private final Variant_NullType_Map_String__String_ withOffer;

    @JvmStatic
    private static final NitroRequestPurchaseIos fromCpp(String str, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String, Variant_NullType_Double variant_NullType_Double, Variant_NullType_Map_String__String_ variant_NullType_Map_String__String_, Variant_NullType_String variant_NullType_String2, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Variant_NullType_String variant_NullType_String3, Variant_NullType_PromotionalOfferJwsInputIOS variant_NullType_PromotionalOfferJwsInputIOS, Variant_NullType_WinBackOfferInputIOS variant_NullType_WinBackOfferInputIOS) {
        return INSTANCE.fromCpp(str, variant_NullType_Boolean, variant_NullType_String, variant_NullType_Double, variant_NullType_Map_String__String_, variant_NullType_String2, subscriptionBillingPlanTypeIOS, variant_NullType_String3, variant_NullType_PromotionalOfferJwsInputIOS, variant_NullType_WinBackOfferInputIOS);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Variant_NullType_WinBackOfferInputIOS getWinBackOffer() {
        return this.winBackOffer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_Boolean getAndDangerouslyFinishTransactionAutomatically() {
        return this.andDangerouslyFinishTransactionAutomatically;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_String getAppAccountToken() {
        return this.appAccountToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Variant_NullType_Double getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Variant_NullType_Map_String__String_ getWithOffer() {
        return this.withOffer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Variant_NullType_String getAdvancedCommerceData() {
        return this.advancedCommerceData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SubscriptionBillingPlanTypeIOS getBillingPlanType() {
        return this.billingPlanType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Variant_NullType_String getCompactJWS() {
        return this.compactJWS;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Variant_NullType_PromotionalOfferJwsInputIOS getPromotionalOfferJWS() {
        return this.promotionalOfferJWS;
    }

    public final NitroRequestPurchaseIos copy(String sku, Variant_NullType_Boolean andDangerouslyFinishTransactionAutomatically, Variant_NullType_String appAccountToken, Variant_NullType_Double quantity, Variant_NullType_Map_String__String_ withOffer, Variant_NullType_String advancedCommerceData, SubscriptionBillingPlanTypeIOS billingPlanType, Variant_NullType_String compactJWS, Variant_NullType_PromotionalOfferJwsInputIOS promotionalOfferJWS, Variant_NullType_WinBackOfferInputIOS winBackOffer) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return new NitroRequestPurchaseIos(sku, andDangerouslyFinishTransactionAutomatically, appAccountToken, quantity, withOffer, advancedCommerceData, billingPlanType, compactJWS, promotionalOfferJWS, winBackOffer);
    }

    public String toString() {
        return "NitroRequestPurchaseIos(sku=" + this.sku + ", andDangerouslyFinishTransactionAutomatically=" + this.andDangerouslyFinishTransactionAutomatically + ", appAccountToken=" + this.appAccountToken + ", quantity=" + this.quantity + ", withOffer=" + this.withOffer + ", advancedCommerceData=" + this.advancedCommerceData + ", billingPlanType=" + this.billingPlanType + ", compactJWS=" + this.compactJWS + ", promotionalOfferJWS=" + this.promotionalOfferJWS + ", winBackOffer=" + this.winBackOffer + ")";
    }

    public NitroRequestPurchaseIos(String sku, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String, Variant_NullType_Double variant_NullType_Double, Variant_NullType_Map_String__String_ variant_NullType_Map_String__String_, Variant_NullType_String variant_NullType_String2, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Variant_NullType_String variant_NullType_String3, Variant_NullType_PromotionalOfferJwsInputIOS variant_NullType_PromotionalOfferJwsInputIOS, Variant_NullType_WinBackOfferInputIOS variant_NullType_WinBackOfferInputIOS) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.sku = sku;
        this.andDangerouslyFinishTransactionAutomatically = variant_NullType_Boolean;
        this.appAccountToken = variant_NullType_String;
        this.quantity = variant_NullType_Double;
        this.withOffer = variant_NullType_Map_String__String_;
        this.advancedCommerceData = variant_NullType_String2;
        this.billingPlanType = subscriptionBillingPlanTypeIOS;
        this.compactJWS = variant_NullType_String3;
        this.promotionalOfferJWS = variant_NullType_PromotionalOfferJwsInputIOS;
        this.winBackOffer = variant_NullType_WinBackOfferInputIOS;
    }

    public final String getSku() {
        return this.sku;
    }

    public final Variant_NullType_Boolean getAndDangerouslyFinishTransactionAutomatically() {
        return this.andDangerouslyFinishTransactionAutomatically;
    }

    public final Variant_NullType_String getAppAccountToken() {
        return this.appAccountToken;
    }

    public final Variant_NullType_Double getQuantity() {
        return this.quantity;
    }

    public final Variant_NullType_Map_String__String_ getWithOffer() {
        return this.withOffer;
    }

    public final Variant_NullType_String getAdvancedCommerceData() {
        return this.advancedCommerceData;
    }

    public final SubscriptionBillingPlanTypeIOS getBillingPlanType() {
        return this.billingPlanType;
    }

    public final Variant_NullType_String getCompactJWS() {
        return this.compactJWS;
    }

    public final Variant_NullType_PromotionalOfferJwsInputIOS getPromotionalOfferJWS() {
        return this.promotionalOfferJWS;
    }

    public final Variant_NullType_WinBackOfferInputIOS getWinBackOffer() {
        return this.winBackOffer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroRequestPurchaseIos)) {
            return false;
        }
        NitroRequestPurchaseIos nitroRequestPurchaseIos = (NitroRequestPurchaseIos) other;
        return Objects.deepEquals(this.sku, nitroRequestPurchaseIos.sku) && Objects.deepEquals(this.andDangerouslyFinishTransactionAutomatically, nitroRequestPurchaseIos.andDangerouslyFinishTransactionAutomatically) && Objects.deepEquals(this.appAccountToken, nitroRequestPurchaseIos.appAccountToken) && Objects.deepEquals(this.quantity, nitroRequestPurchaseIos.quantity) && Objects.deepEquals(this.withOffer, nitroRequestPurchaseIos.withOffer) && Objects.deepEquals(this.advancedCommerceData, nitroRequestPurchaseIos.advancedCommerceData) && Objects.deepEquals(this.billingPlanType, nitroRequestPurchaseIos.billingPlanType) && Objects.deepEquals(this.compactJWS, nitroRequestPurchaseIos.compactJWS) && Objects.deepEquals(this.promotionalOfferJWS, nitroRequestPurchaseIos.promotionalOfferJWS) && Objects.deepEquals(this.winBackOffer, nitroRequestPurchaseIos.winBackOffer);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.sku, this.andDangerouslyFinishTransactionAutomatically, this.appAccountToken, this.quantity, this.withOffer, this.advancedCommerceData, this.billingPlanType, this.compactJWS, this.promotionalOfferJWS, this.winBackOffer});
    }

    /* JADX INFO: compiled from: NitroRequestPurchaseIos.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jj\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0003¨\u0006\u0018"}, d2 = {"Lcom/margelo/nitro/iap/NitroRequestPurchaseIos$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroRequestPurchaseIos;", "sku", "", "andDangerouslyFinishTransactionAutomatically", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "appAccountToken", "Lcom/margelo/nitro/iap/Variant_NullType_String;", FirebaseAnalytics.Param.QUANTITY, "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "withOffer", "Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_;", "advancedCommerceData", "billingPlanType", "Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "compactJWS", "promotionalOfferJWS", "Lcom/margelo/nitro/iap/Variant_NullType_PromotionalOfferJwsInputIOS;", "winBackOffer", "Lcom/margelo/nitro/iap/Variant_NullType_WinBackOfferInputIOS;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroRequestPurchaseIos fromCpp(String sku, Variant_NullType_Boolean andDangerouslyFinishTransactionAutomatically, Variant_NullType_String appAccountToken, Variant_NullType_Double quantity, Variant_NullType_Map_String__String_ withOffer, Variant_NullType_String advancedCommerceData, SubscriptionBillingPlanTypeIOS billingPlanType, Variant_NullType_String compactJWS, Variant_NullType_PromotionalOfferJwsInputIOS promotionalOfferJWS, Variant_NullType_WinBackOfferInputIOS winBackOffer) {
            return new NitroRequestPurchaseIos(sku, andDangerouslyFinishTransactionAutomatically, appAccountToken, quantity, withOffer, advancedCommerceData, billingPlanType, compactJWS, promotionalOfferJWS, winBackOffer);
        }
    }
}
