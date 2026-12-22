package dev.hyo.openiap.helpers;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import dev.hyo.openiap.AndroidSubscriptionOfferInput;
import dev.hyo.openiap.DeveloperBillingOptionParamsAndroid;
import dev.hyo.openiap.ProductQueryType;
import dev.hyo.openiap.SubscriptionProductReplacementParamsAndroid;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonHelpers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\b\u0081\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010$J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u00109\u001a\u00020\u0015HÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001bJ²\u0001\u0010;\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u00062\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\rHÖ\u0001J\t\u0010@\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u0005\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b-\u0010\u001b¨\u0006A"}, d2 = {"Ldev/hyo/openiap/helpers/AndroidPurchaseArgs;", "", "skus", "", "", "isOfferPersonalized", "", "obfuscatedAccountId", "obfuscatedProfileId", "offerToken", "purchaseToken", "originalExternalTransactionId", "replacementMode", "", "subscriptionOffers", "Ldev/hyo/openiap/AndroidSubscriptionOfferInput;", "subscriptionProductReplacementParams", "Ldev/hyo/openiap/SubscriptionProductReplacementParamsAndroid;", "developerBillingOption", "Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;", "type", "Ldev/hyo/openiap/ProductQueryType;", "useAlternativeBilling", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ldev/hyo/openiap/SubscriptionProductReplacementParamsAndroid;Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;Ldev/hyo/openiap/ProductQueryType;Ljava/lang/Boolean;)V", "getSkus", "()Ljava/util/List;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getObfuscatedAccountId", "()Ljava/lang/String;", "getObfuscatedProfileId", "getOfferToken", "getPurchaseToken", "getOriginalExternalTransactionId", "getReplacementMode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSubscriptionOffers", "getSubscriptionProductReplacementParams", "()Ldev/hyo/openiap/SubscriptionProductReplacementParamsAndroid;", "getDeveloperBillingOption", "()Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;", "getType", "()Ldev/hyo/openiap/ProductQueryType;", "getUseAlternativeBilling", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ldev/hyo/openiap/SubscriptionProductReplacementParamsAndroid;Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;Ldev/hyo/openiap/ProductQueryType;Ljava/lang/Boolean;)Ldev/hyo/openiap/helpers/AndroidPurchaseArgs;", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AndroidPurchaseArgs {
    public static final int $stable = 8;
    private final DeveloperBillingOptionParamsAndroid developerBillingOption;
    private final Boolean isOfferPersonalized;
    private final String obfuscatedAccountId;
    private final String obfuscatedProfileId;
    private final String offerToken;
    private final String originalExternalTransactionId;
    private final String purchaseToken;
    private final Integer replacementMode;
    private final List<String> skus;
    private final List<AndroidSubscriptionOfferInput> subscriptionOffers;
    private final SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParams;
    private final ProductQueryType type;
    private final Boolean useAlternativeBilling;

    public final List<String> component1() {
        return this.skus;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final SubscriptionProductReplacementParamsAndroid getSubscriptionProductReplacementParams() {
        return this.subscriptionProductReplacementParams;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final DeveloperBillingOptionParamsAndroid getDeveloperBillingOption() {
        return this.developerBillingOption;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ProductQueryType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getUseAlternativeBilling() {
        return this.useAlternativeBilling;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsOfferPersonalized() {
        return this.isOfferPersonalized;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getObfuscatedAccountId() {
        return this.obfuscatedAccountId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getObfuscatedProfileId() {
        return this.obfuscatedProfileId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOfferToken() {
        return this.offerToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getReplacementMode() {
        return this.replacementMode;
    }

    public final List<AndroidSubscriptionOfferInput> component9() {
        return this.subscriptionOffers;
    }

    public final AndroidPurchaseArgs copy(List<String> skus, Boolean isOfferPersonalized, String obfuscatedAccountId, String obfuscatedProfileId, String offerToken, String purchaseToken, String originalExternalTransactionId, Integer replacementMode, List<AndroidSubscriptionOfferInput> subscriptionOffers, SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParams, DeveloperBillingOptionParamsAndroid developerBillingOption, ProductQueryType type, Boolean useAlternativeBilling) {
        Intrinsics.checkNotNullParameter(skus, "skus");
        Intrinsics.checkNotNullParameter(type, "type");
        return new AndroidPurchaseArgs(skus, isOfferPersonalized, obfuscatedAccountId, obfuscatedProfileId, offerToken, purchaseToken, originalExternalTransactionId, replacementMode, subscriptionOffers, subscriptionProductReplacementParams, developerBillingOption, type, useAlternativeBilling);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidPurchaseArgs)) {
            return false;
        }
        AndroidPurchaseArgs androidPurchaseArgs = (AndroidPurchaseArgs) other;
        return Intrinsics.areEqual(this.skus, androidPurchaseArgs.skus) && Intrinsics.areEqual(this.isOfferPersonalized, androidPurchaseArgs.isOfferPersonalized) && Intrinsics.areEqual(this.obfuscatedAccountId, androidPurchaseArgs.obfuscatedAccountId) && Intrinsics.areEqual(this.obfuscatedProfileId, androidPurchaseArgs.obfuscatedProfileId) && Intrinsics.areEqual(this.offerToken, androidPurchaseArgs.offerToken) && Intrinsics.areEqual(this.purchaseToken, androidPurchaseArgs.purchaseToken) && Intrinsics.areEqual(this.originalExternalTransactionId, androidPurchaseArgs.originalExternalTransactionId) && Intrinsics.areEqual(this.replacementMode, androidPurchaseArgs.replacementMode) && Intrinsics.areEqual(this.subscriptionOffers, androidPurchaseArgs.subscriptionOffers) && Intrinsics.areEqual(this.subscriptionProductReplacementParams, androidPurchaseArgs.subscriptionProductReplacementParams) && Intrinsics.areEqual(this.developerBillingOption, androidPurchaseArgs.developerBillingOption) && this.type == androidPurchaseArgs.type && Intrinsics.areEqual(this.useAlternativeBilling, androidPurchaseArgs.useAlternativeBilling);
    }

    public int hashCode() {
        int iHashCode = this.skus.hashCode() * 31;
        Boolean bool = this.isOfferPersonalized;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.obfuscatedAccountId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.obfuscatedProfileId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.offerToken;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.purchaseToken;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.originalExternalTransactionId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.replacementMode;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        List<AndroidSubscriptionOfferInput> list = this.subscriptionOffers;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParamsAndroid = this.subscriptionProductReplacementParams;
        int iHashCode10 = (iHashCode9 + (subscriptionProductReplacementParamsAndroid == null ? 0 : subscriptionProductReplacementParamsAndroid.hashCode())) * 31;
        DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroid = this.developerBillingOption;
        int iHashCode11 = (((iHashCode10 + (developerBillingOptionParamsAndroid == null ? 0 : developerBillingOptionParamsAndroid.hashCode())) * 31) + this.type.hashCode()) * 31;
        Boolean bool2 = this.useAlternativeBilling;
        return iHashCode11 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "AndroidPurchaseArgs(skus=" + this.skus + ", isOfferPersonalized=" + this.isOfferPersonalized + ", obfuscatedAccountId=" + this.obfuscatedAccountId + ", obfuscatedProfileId=" + this.obfuscatedProfileId + ", offerToken=" + this.offerToken + ", purchaseToken=" + this.purchaseToken + ", originalExternalTransactionId=" + this.originalExternalTransactionId + ", replacementMode=" + this.replacementMode + ", subscriptionOffers=" + this.subscriptionOffers + ", subscriptionProductReplacementParams=" + this.subscriptionProductReplacementParams + ", developerBillingOption=" + this.developerBillingOption + ", type=" + this.type + ", useAlternativeBilling=" + this.useAlternativeBilling + ")";
    }

    public AndroidPurchaseArgs(List<String> skus, Boolean bool, String str, String str2, String str3, String str4, String str5, Integer num, List<AndroidSubscriptionOfferInput> list, SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParamsAndroid, DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroid, ProductQueryType type, Boolean bool2) {
        Intrinsics.checkNotNullParameter(skus, "skus");
        Intrinsics.checkNotNullParameter(type, "type");
        this.skus = skus;
        this.isOfferPersonalized = bool;
        this.obfuscatedAccountId = str;
        this.obfuscatedProfileId = str2;
        this.offerToken = str3;
        this.purchaseToken = str4;
        this.originalExternalTransactionId = str5;
        this.replacementMode = num;
        this.subscriptionOffers = list;
        this.subscriptionProductReplacementParams = subscriptionProductReplacementParamsAndroid;
        this.developerBillingOption = developerBillingOptionParamsAndroid;
        this.type = type;
        this.useAlternativeBilling = bool2;
    }

    public final List<String> getSkus() {
        return this.skus;
    }

    public final Boolean isOfferPersonalized() {
        return this.isOfferPersonalized;
    }

    public final String getObfuscatedAccountId() {
        return this.obfuscatedAccountId;
    }

    public final String getObfuscatedProfileId() {
        return this.obfuscatedProfileId;
    }

    public final String getOfferToken() {
        return this.offerToken;
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public final Integer getReplacementMode() {
        return this.replacementMode;
    }

    public final List<AndroidSubscriptionOfferInput> getSubscriptionOffers() {
        return this.subscriptionOffers;
    }

    public final SubscriptionProductReplacementParamsAndroid getSubscriptionProductReplacementParams() {
        return this.subscriptionProductReplacementParams;
    }

    public final DeveloperBillingOptionParamsAndroid getDeveloperBillingOption() {
        return this.developerBillingOption;
    }

    public final ProductQueryType getType() {
        return this.type;
    }

    public final Boolean getUseAlternativeBilling() {
        return this.useAlternativeBilling;
    }
}
