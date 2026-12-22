package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroRequestPurchaseAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0001<By\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010,\u001a\u00020-H\u0016J\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0096\u0001\u00109\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u0010:J\t\u0010;\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001dR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006="}, d2 = {"Lcom/margelo/nitro/iap/NitroRequestPurchaseAndroid;", "", "skus", "", "", "obfuscatedAccountId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "obfuscatedProfileId", "isOfferPersonalized", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "offerToken", "subscriptionOffers", "Lcom/margelo/nitro/iap/Variant_NullType_Array_AndroidSubscriptionOfferInput_;", "replacementMode", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "purchaseToken", "originalExternalTransactionId", "developerBillingOption", "Lcom/margelo/nitro/iap/Variant_NullType_DeveloperBillingOptionParamsAndroid;", "subscriptionProductReplacementParams", "Lcom/margelo/nitro/iap/Variant_NullType_SubscriptionProductReplacementParamsAndroid;", "<init>", "([Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Array_AndroidSubscriptionOfferInput_;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_DeveloperBillingOptionParamsAndroid;Lcom/margelo/nitro/iap/Variant_NullType_SubscriptionProductReplacementParamsAndroid;)V", "getSkus", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getObfuscatedAccountId", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getObfuscatedProfileId", "()Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "getOfferToken", "getSubscriptionOffers", "()Lcom/margelo/nitro/iap/Variant_NullType_Array_AndroidSubscriptionOfferInput_;", "getReplacementMode", "()Lcom/margelo/nitro/iap/Variant_NullType_Double;", "getPurchaseToken", "getOriginalExternalTransactionId", "getDeveloperBillingOption", "()Lcom/margelo/nitro/iap/Variant_NullType_DeveloperBillingOptionParamsAndroid;", "getSubscriptionProductReplacementParams", "()Lcom/margelo/nitro/iap/Variant_NullType_SubscriptionProductReplacementParamsAndroid;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "([Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Array_AndroidSubscriptionOfferInput_;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_DeveloperBillingOptionParamsAndroid;Lcom/margelo/nitro/iap/Variant_NullType_SubscriptionProductReplacementParamsAndroid;)Lcom/margelo/nitro/iap/NitroRequestPurchaseAndroid;", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroRequestPurchaseAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_DeveloperBillingOptionParamsAndroid developerBillingOption;
    private final Variant_NullType_Boolean isOfferPersonalized;
    private final Variant_NullType_String obfuscatedAccountId;
    private final Variant_NullType_String obfuscatedProfileId;
    private final Variant_NullType_String offerToken;
    private final Variant_NullType_String originalExternalTransactionId;
    private final Variant_NullType_String purchaseToken;
    private final Variant_NullType_Double replacementMode;
    private final String[] skus;
    private final Variant_NullType_Array_AndroidSubscriptionOfferInput_ subscriptionOffers;
    private final Variant_NullType_SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParams;

    @JvmStatic
    private static final NitroRequestPurchaseAndroid fromCpp(String[] strArr, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String3, Variant_NullType_Array_AndroidSubscriptionOfferInput_ variant_NullType_Array_AndroidSubscriptionOfferInput_, Variant_NullType_Double variant_NullType_Double, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_DeveloperBillingOptionParamsAndroid variant_NullType_DeveloperBillingOptionParamsAndroid, Variant_NullType_SubscriptionProductReplacementParamsAndroid variant_NullType_SubscriptionProductReplacementParamsAndroid) {
        return INSTANCE.fromCpp(strArr, variant_NullType_String, variant_NullType_String2, variant_NullType_Boolean, variant_NullType_String3, variant_NullType_Array_AndroidSubscriptionOfferInput_, variant_NullType_Double, variant_NullType_String4, variant_NullType_String5, variant_NullType_DeveloperBillingOptionParamsAndroid, variant_NullType_SubscriptionProductReplacementParamsAndroid);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String[] getSkus() {
        return this.skus;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Variant_NullType_DeveloperBillingOptionParamsAndroid getDeveloperBillingOption() {
        return this.developerBillingOption;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Variant_NullType_SubscriptionProductReplacementParamsAndroid getSubscriptionProductReplacementParams() {
        return this.subscriptionProductReplacementParams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getObfuscatedAccountId() {
        return this.obfuscatedAccountId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_String getObfuscatedProfileId() {
        return this.obfuscatedProfileId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Variant_NullType_Boolean getIsOfferPersonalized() {
        return this.isOfferPersonalized;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Variant_NullType_String getOfferToken() {
        return this.offerToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Variant_NullType_Array_AndroidSubscriptionOfferInput_ getSubscriptionOffers() {
        return this.subscriptionOffers;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Variant_NullType_Double getReplacementMode() {
        return this.replacementMode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Variant_NullType_String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Variant_NullType_String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public final NitroRequestPurchaseAndroid copy(String[] skus, Variant_NullType_String obfuscatedAccountId, Variant_NullType_String obfuscatedProfileId, Variant_NullType_Boolean isOfferPersonalized, Variant_NullType_String offerToken, Variant_NullType_Array_AndroidSubscriptionOfferInput_ subscriptionOffers, Variant_NullType_Double replacementMode, Variant_NullType_String purchaseToken, Variant_NullType_String originalExternalTransactionId, Variant_NullType_DeveloperBillingOptionParamsAndroid developerBillingOption, Variant_NullType_SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParams) {
        Intrinsics.checkNotNullParameter(skus, "skus");
        return new NitroRequestPurchaseAndroid(skus, obfuscatedAccountId, obfuscatedProfileId, isOfferPersonalized, offerToken, subscriptionOffers, replacementMode, purchaseToken, originalExternalTransactionId, developerBillingOption, subscriptionProductReplacementParams);
    }

    public String toString() {
        return "NitroRequestPurchaseAndroid(skus=" + Arrays.toString(this.skus) + ", obfuscatedAccountId=" + this.obfuscatedAccountId + ", obfuscatedProfileId=" + this.obfuscatedProfileId + ", isOfferPersonalized=" + this.isOfferPersonalized + ", offerToken=" + this.offerToken + ", subscriptionOffers=" + this.subscriptionOffers + ", replacementMode=" + this.replacementMode + ", purchaseToken=" + this.purchaseToken + ", originalExternalTransactionId=" + this.originalExternalTransactionId + ", developerBillingOption=" + this.developerBillingOption + ", subscriptionProductReplacementParams=" + this.subscriptionProductReplacementParams + ")";
    }

    public NitroRequestPurchaseAndroid(String[] skus, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String3, Variant_NullType_Array_AndroidSubscriptionOfferInput_ variant_NullType_Array_AndroidSubscriptionOfferInput_, Variant_NullType_Double variant_NullType_Double, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_DeveloperBillingOptionParamsAndroid variant_NullType_DeveloperBillingOptionParamsAndroid, Variant_NullType_SubscriptionProductReplacementParamsAndroid variant_NullType_SubscriptionProductReplacementParamsAndroid) {
        Intrinsics.checkNotNullParameter(skus, "skus");
        this.skus = skus;
        this.obfuscatedAccountId = variant_NullType_String;
        this.obfuscatedProfileId = variant_NullType_String2;
        this.isOfferPersonalized = variant_NullType_Boolean;
        this.offerToken = variant_NullType_String3;
        this.subscriptionOffers = variant_NullType_Array_AndroidSubscriptionOfferInput_;
        this.replacementMode = variant_NullType_Double;
        this.purchaseToken = variant_NullType_String4;
        this.originalExternalTransactionId = variant_NullType_String5;
        this.developerBillingOption = variant_NullType_DeveloperBillingOptionParamsAndroid;
        this.subscriptionProductReplacementParams = variant_NullType_SubscriptionProductReplacementParamsAndroid;
    }

    public final String[] getSkus() {
        return this.skus;
    }

    public final Variant_NullType_String getObfuscatedAccountId() {
        return this.obfuscatedAccountId;
    }

    public final Variant_NullType_String getObfuscatedProfileId() {
        return this.obfuscatedProfileId;
    }

    public final Variant_NullType_Boolean isOfferPersonalized() {
        return this.isOfferPersonalized;
    }

    public final Variant_NullType_String getOfferToken() {
        return this.offerToken;
    }

    public final Variant_NullType_Array_AndroidSubscriptionOfferInput_ getSubscriptionOffers() {
        return this.subscriptionOffers;
    }

    public final Variant_NullType_Double getReplacementMode() {
        return this.replacementMode;
    }

    public final Variant_NullType_String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final Variant_NullType_String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public final Variant_NullType_DeveloperBillingOptionParamsAndroid getDeveloperBillingOption() {
        return this.developerBillingOption;
    }

    public final Variant_NullType_SubscriptionProductReplacementParamsAndroid getSubscriptionProductReplacementParams() {
        return this.subscriptionProductReplacementParams;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroRequestPurchaseAndroid)) {
            return false;
        }
        NitroRequestPurchaseAndroid nitroRequestPurchaseAndroid = (NitroRequestPurchaseAndroid) other;
        return Objects.deepEquals(this.skus, nitroRequestPurchaseAndroid.skus) && Objects.deepEquals(this.obfuscatedAccountId, nitroRequestPurchaseAndroid.obfuscatedAccountId) && Objects.deepEquals(this.obfuscatedProfileId, nitroRequestPurchaseAndroid.obfuscatedProfileId) && Objects.deepEquals(this.isOfferPersonalized, nitroRequestPurchaseAndroid.isOfferPersonalized) && Objects.deepEquals(this.offerToken, nitroRequestPurchaseAndroid.offerToken) && Objects.deepEquals(this.subscriptionOffers, nitroRequestPurchaseAndroid.subscriptionOffers) && Objects.deepEquals(this.replacementMode, nitroRequestPurchaseAndroid.replacementMode) && Objects.deepEquals(this.purchaseToken, nitroRequestPurchaseAndroid.purchaseToken) && Objects.deepEquals(this.originalExternalTransactionId, nitroRequestPurchaseAndroid.originalExternalTransactionId) && Objects.deepEquals(this.developerBillingOption, nitroRequestPurchaseAndroid.developerBillingOption) && Objects.deepEquals(this.subscriptionProductReplacementParams, nitroRequestPurchaseAndroid.subscriptionProductReplacementParams);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.skus, this.obfuscatedAccountId, this.obfuscatedProfileId, this.isOfferPersonalized, this.offerToken, this.subscriptionOffers, this.replacementMode, this.purchaseToken, this.originalExternalTransactionId, this.developerBillingOption, this.subscriptionProductReplacementParams});
    }

    /* JADX INFO: compiled from: NitroRequestPurchaseAndroid.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u007f\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0003¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/margelo/nitro/iap/NitroRequestPurchaseAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroRequestPurchaseAndroid;", "skus", "", "", "obfuscatedAccountId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "obfuscatedProfileId", "isOfferPersonalized", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "offerToken", "subscriptionOffers", "Lcom/margelo/nitro/iap/Variant_NullType_Array_AndroidSubscriptionOfferInput_;", "replacementMode", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "purchaseToken", "originalExternalTransactionId", "developerBillingOption", "Lcom/margelo/nitro/iap/Variant_NullType_DeveloperBillingOptionParamsAndroid;", "subscriptionProductReplacementParams", "Lcom/margelo/nitro/iap/Variant_NullType_SubscriptionProductReplacementParamsAndroid;", "([Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Array_AndroidSubscriptionOfferInput_;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_DeveloperBillingOptionParamsAndroid;Lcom/margelo/nitro/iap/Variant_NullType_SubscriptionProductReplacementParamsAndroid;)Lcom/margelo/nitro/iap/NitroRequestPurchaseAndroid;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroRequestPurchaseAndroid fromCpp(String[] skus, Variant_NullType_String obfuscatedAccountId, Variant_NullType_String obfuscatedProfileId, Variant_NullType_Boolean isOfferPersonalized, Variant_NullType_String offerToken, Variant_NullType_Array_AndroidSubscriptionOfferInput_ subscriptionOffers, Variant_NullType_Double replacementMode, Variant_NullType_String purchaseToken, Variant_NullType_String originalExternalTransactionId, Variant_NullType_DeveloperBillingOptionParamsAndroid developerBillingOption, Variant_NullType_SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParams) {
            return new NitroRequestPurchaseAndroid(skus, obfuscatedAccountId, obfuscatedProfileId, isOfferPersonalized, offerToken, subscriptionOffers, replacementMode, purchaseToken, originalExternalTransactionId, developerBillingOption, subscriptionProductReplacementParams);
        }
    }
}
