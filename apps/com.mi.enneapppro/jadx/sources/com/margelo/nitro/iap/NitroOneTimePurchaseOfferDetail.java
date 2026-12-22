package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroOneTimePurchaseOfferDetail.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0001DB\u0085\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u00102\u001a\u000203H\u0016J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\fHÆ\u0003¢\u0006\u0002\u0010#J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0016HÆ\u0003J¦\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0002\u0010BJ\t\u0010C\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0016\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006E"}, d2 = {"Lcom/margelo/nitro/iap/NitroOneTimePurchaseOfferDetail;", "", "discountDisplayInfo", "Lcom/margelo/nitro/iap/Variant_NullType_NitroDiscountDisplayInfoAndroid;", "formattedPrice", "", "fullPriceMicros", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "limitedQuantityInfo", "Lcom/margelo/nitro/iap/Variant_NullType_NitroLimitedQuantityInfoAndroid;", Constants.GP_IAP_OFFER_ID, "offerTags", "", "offerToken", "preorderDetailsAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_NitroPreorderDetailsAndroid;", Constants.GP_IAP_PRICE_AMOUNT_MICROS_V5V7, Constants.GP_IAP_PRICE_CURRENCY_CODE_V5V7, "purchaseOptionId", "rentalDetailsAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_NitroRentalDetailsAndroid;", "validTimeWindow", "Lcom/margelo/nitro/iap/Variant_NullType_NitroValidTimeWindowAndroid;", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_NitroDiscountDisplayInfoAndroid;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_NitroLimitedQuantityInfoAndroid;Lcom/margelo/nitro/iap/Variant_NullType_String;[Ljava/lang/String;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_NitroPreorderDetailsAndroid;Ljava/lang/String;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_NitroRentalDetailsAndroid;Lcom/margelo/nitro/iap/Variant_NullType_NitroValidTimeWindowAndroid;)V", "getDiscountDisplayInfo", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroDiscountDisplayInfoAndroid;", "getFormattedPrice", "()Ljava/lang/String;", "getFullPriceMicros", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getLimitedQuantityInfo", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroLimitedQuantityInfoAndroid;", "getOfferId", "getOfferTags", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getOfferToken", "getPreorderDetailsAndroid", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroPreorderDetailsAndroid;", "getPriceAmountMicros", "getPriceCurrencyCode", "getPurchaseOptionId", "getRentalDetailsAndroid", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroRentalDetailsAndroid;", "getValidTimeWindow", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroValidTimeWindowAndroid;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Lcom/margelo/nitro/iap/Variant_NullType_NitroDiscountDisplayInfoAndroid;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_NitroLimitedQuantityInfoAndroid;Lcom/margelo/nitro/iap/Variant_NullType_String;[Ljava/lang/String;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_NitroPreorderDetailsAndroid;Ljava/lang/String;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_NitroRentalDetailsAndroid;Lcom/margelo/nitro/iap/Variant_NullType_NitroValidTimeWindowAndroid;)Lcom/margelo/nitro/iap/NitroOneTimePurchaseOfferDetail;", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroOneTimePurchaseOfferDetail {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_NitroDiscountDisplayInfoAndroid discountDisplayInfo;
    private final String formattedPrice;
    private final Variant_NullType_String fullPriceMicros;
    private final Variant_NullType_NitroLimitedQuantityInfoAndroid limitedQuantityInfo;
    private final Variant_NullType_String offerId;
    private final String[] offerTags;
    private final String offerToken;
    private final Variant_NullType_NitroPreorderDetailsAndroid preorderDetailsAndroid;
    private final String priceAmountMicros;
    private final String priceCurrencyCode;
    private final Variant_NullType_String purchaseOptionId;
    private final Variant_NullType_NitroRentalDetailsAndroid rentalDetailsAndroid;
    private final Variant_NullType_NitroValidTimeWindowAndroid validTimeWindow;

    @JvmStatic
    private static final NitroOneTimePurchaseOfferDetail fromCpp(Variant_NullType_NitroDiscountDisplayInfoAndroid variant_NullType_NitroDiscountDisplayInfoAndroid, String str, Variant_NullType_String variant_NullType_String, Variant_NullType_NitroLimitedQuantityInfoAndroid variant_NullType_NitroLimitedQuantityInfoAndroid, Variant_NullType_String variant_NullType_String2, String[] strArr, String str2, Variant_NullType_NitroPreorderDetailsAndroid variant_NullType_NitroPreorderDetailsAndroid, String str3, String str4, Variant_NullType_String variant_NullType_String3, Variant_NullType_NitroRentalDetailsAndroid variant_NullType_NitroRentalDetailsAndroid, Variant_NullType_NitroValidTimeWindowAndroid variant_NullType_NitroValidTimeWindowAndroid) {
        return INSTANCE.fromCpp(variant_NullType_NitroDiscountDisplayInfoAndroid, str, variant_NullType_String, variant_NullType_NitroLimitedQuantityInfoAndroid, variant_NullType_String2, strArr, str2, variant_NullType_NitroPreorderDetailsAndroid, str3, str4, variant_NullType_String3, variant_NullType_NitroRentalDetailsAndroid, variant_NullType_NitroValidTimeWindowAndroid);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_NitroDiscountDisplayInfoAndroid getDiscountDisplayInfo() {
        return this.discountDisplayInfo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPriceCurrencyCode() {
        return this.priceCurrencyCode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Variant_NullType_String getPurchaseOptionId() {
        return this.purchaseOptionId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Variant_NullType_NitroRentalDetailsAndroid getRentalDetailsAndroid() {
        return this.rentalDetailsAndroid;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Variant_NullType_NitroValidTimeWindowAndroid getValidTimeWindow() {
        return this.validTimeWindow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_String getFullPriceMicros() {
        return this.fullPriceMicros;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Variant_NullType_NitroLimitedQuantityInfoAndroid getLimitedQuantityInfo() {
        return this.limitedQuantityInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Variant_NullType_String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String[] getOfferTags() {
        return this.offerTags;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOfferToken() {
        return this.offerToken;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Variant_NullType_NitroPreorderDetailsAndroid getPreorderDetailsAndroid() {
        return this.preorderDetailsAndroid;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPriceAmountMicros() {
        return this.priceAmountMicros;
    }

    public final NitroOneTimePurchaseOfferDetail copy(Variant_NullType_NitroDiscountDisplayInfoAndroid discountDisplayInfo, String formattedPrice, Variant_NullType_String fullPriceMicros, Variant_NullType_NitroLimitedQuantityInfoAndroid limitedQuantityInfo, Variant_NullType_String offerId, String[] offerTags, String offerToken, Variant_NullType_NitroPreorderDetailsAndroid preorderDetailsAndroid, String priceAmountMicros, String priceCurrencyCode, Variant_NullType_String purchaseOptionId, Variant_NullType_NitroRentalDetailsAndroid rentalDetailsAndroid, Variant_NullType_NitroValidTimeWindowAndroid validTimeWindow) {
        Intrinsics.checkNotNullParameter(formattedPrice, "formattedPrice");
        Intrinsics.checkNotNullParameter(offerTags, "offerTags");
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(priceAmountMicros, "priceAmountMicros");
        Intrinsics.checkNotNullParameter(priceCurrencyCode, "priceCurrencyCode");
        return new NitroOneTimePurchaseOfferDetail(discountDisplayInfo, formattedPrice, fullPriceMicros, limitedQuantityInfo, offerId, offerTags, offerToken, preorderDetailsAndroid, priceAmountMicros, priceCurrencyCode, purchaseOptionId, rentalDetailsAndroid, validTimeWindow);
    }

    public String toString() {
        return "NitroOneTimePurchaseOfferDetail(discountDisplayInfo=" + this.discountDisplayInfo + ", formattedPrice=" + this.formattedPrice + ", fullPriceMicros=" + this.fullPriceMicros + ", limitedQuantityInfo=" + this.limitedQuantityInfo + ", offerId=" + this.offerId + ", offerTags=" + Arrays.toString(this.offerTags) + ", offerToken=" + this.offerToken + ", preorderDetailsAndroid=" + this.preorderDetailsAndroid + ", priceAmountMicros=" + this.priceAmountMicros + ", priceCurrencyCode=" + this.priceCurrencyCode + ", purchaseOptionId=" + this.purchaseOptionId + ", rentalDetailsAndroid=" + this.rentalDetailsAndroid + ", validTimeWindow=" + this.validTimeWindow + ")";
    }

    public NitroOneTimePurchaseOfferDetail(Variant_NullType_NitroDiscountDisplayInfoAndroid variant_NullType_NitroDiscountDisplayInfoAndroid, String formattedPrice, Variant_NullType_String variant_NullType_String, Variant_NullType_NitroLimitedQuantityInfoAndroid variant_NullType_NitroLimitedQuantityInfoAndroid, Variant_NullType_String variant_NullType_String2, String[] offerTags, String offerToken, Variant_NullType_NitroPreorderDetailsAndroid variant_NullType_NitroPreorderDetailsAndroid, String priceAmountMicros, String priceCurrencyCode, Variant_NullType_String variant_NullType_String3, Variant_NullType_NitroRentalDetailsAndroid variant_NullType_NitroRentalDetailsAndroid, Variant_NullType_NitroValidTimeWindowAndroid variant_NullType_NitroValidTimeWindowAndroid) {
        Intrinsics.checkNotNullParameter(formattedPrice, "formattedPrice");
        Intrinsics.checkNotNullParameter(offerTags, "offerTags");
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(priceAmountMicros, "priceAmountMicros");
        Intrinsics.checkNotNullParameter(priceCurrencyCode, "priceCurrencyCode");
        this.discountDisplayInfo = variant_NullType_NitroDiscountDisplayInfoAndroid;
        this.formattedPrice = formattedPrice;
        this.fullPriceMicros = variant_NullType_String;
        this.limitedQuantityInfo = variant_NullType_NitroLimitedQuantityInfoAndroid;
        this.offerId = variant_NullType_String2;
        this.offerTags = offerTags;
        this.offerToken = offerToken;
        this.preorderDetailsAndroid = variant_NullType_NitroPreorderDetailsAndroid;
        this.priceAmountMicros = priceAmountMicros;
        this.priceCurrencyCode = priceCurrencyCode;
        this.purchaseOptionId = variant_NullType_String3;
        this.rentalDetailsAndroid = variant_NullType_NitroRentalDetailsAndroid;
        this.validTimeWindow = variant_NullType_NitroValidTimeWindowAndroid;
    }

    public final Variant_NullType_NitroDiscountDisplayInfoAndroid getDiscountDisplayInfo() {
        return this.discountDisplayInfo;
    }

    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    public final Variant_NullType_String getFullPriceMicros() {
        return this.fullPriceMicros;
    }

    public final Variant_NullType_NitroLimitedQuantityInfoAndroid getLimitedQuantityInfo() {
        return this.limitedQuantityInfo;
    }

    public final Variant_NullType_String getOfferId() {
        return this.offerId;
    }

    public final String[] getOfferTags() {
        return this.offerTags;
    }

    public final String getOfferToken() {
        return this.offerToken;
    }

    public final Variant_NullType_NitroPreorderDetailsAndroid getPreorderDetailsAndroid() {
        return this.preorderDetailsAndroid;
    }

    public final String getPriceAmountMicros() {
        return this.priceAmountMicros;
    }

    public final String getPriceCurrencyCode() {
        return this.priceCurrencyCode;
    }

    public final Variant_NullType_String getPurchaseOptionId() {
        return this.purchaseOptionId;
    }

    public final Variant_NullType_NitroRentalDetailsAndroid getRentalDetailsAndroid() {
        return this.rentalDetailsAndroid;
    }

    public final Variant_NullType_NitroValidTimeWindowAndroid getValidTimeWindow() {
        return this.validTimeWindow;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroOneTimePurchaseOfferDetail)) {
            return false;
        }
        NitroOneTimePurchaseOfferDetail nitroOneTimePurchaseOfferDetail = (NitroOneTimePurchaseOfferDetail) other;
        return Objects.deepEquals(this.discountDisplayInfo, nitroOneTimePurchaseOfferDetail.discountDisplayInfo) && Objects.deepEquals(this.formattedPrice, nitroOneTimePurchaseOfferDetail.formattedPrice) && Objects.deepEquals(this.fullPriceMicros, nitroOneTimePurchaseOfferDetail.fullPriceMicros) && Objects.deepEquals(this.limitedQuantityInfo, nitroOneTimePurchaseOfferDetail.limitedQuantityInfo) && Objects.deepEquals(this.offerId, nitroOneTimePurchaseOfferDetail.offerId) && Objects.deepEquals(this.offerTags, nitroOneTimePurchaseOfferDetail.offerTags) && Objects.deepEquals(this.offerToken, nitroOneTimePurchaseOfferDetail.offerToken) && Objects.deepEquals(this.preorderDetailsAndroid, nitroOneTimePurchaseOfferDetail.preorderDetailsAndroid) && Objects.deepEquals(this.priceAmountMicros, nitroOneTimePurchaseOfferDetail.priceAmountMicros) && Objects.deepEquals(this.priceCurrencyCode, nitroOneTimePurchaseOfferDetail.priceCurrencyCode) && Objects.deepEquals(this.purchaseOptionId, nitroOneTimePurchaseOfferDetail.purchaseOptionId) && Objects.deepEquals(this.rentalDetailsAndroid, nitroOneTimePurchaseOfferDetail.rentalDetailsAndroid) && Objects.deepEquals(this.validTimeWindow, nitroOneTimePurchaseOfferDetail.validTimeWindow);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.discountDisplayInfo, this.formattedPrice, this.fullPriceMicros, this.limitedQuantityInfo, this.offerId, this.offerTags, this.offerToken, this.preorderDetailsAndroid, this.priceAmountMicros, this.priceCurrencyCode, this.purchaseOptionId, this.rentalDetailsAndroid, this.validTimeWindow});
    }

    /* JADX INFO: compiled from: NitroOneTimePurchaseOfferDetail.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008b\u0001\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0003¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/margelo/nitro/iap/NitroOneTimePurchaseOfferDetail$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroOneTimePurchaseOfferDetail;", "discountDisplayInfo", "Lcom/margelo/nitro/iap/Variant_NullType_NitroDiscountDisplayInfoAndroid;", "formattedPrice", "", "fullPriceMicros", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "limitedQuantityInfo", "Lcom/margelo/nitro/iap/Variant_NullType_NitroLimitedQuantityInfoAndroid;", Constants.GP_IAP_OFFER_ID, "offerTags", "", "offerToken", "preorderDetailsAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_NitroPreorderDetailsAndroid;", Constants.GP_IAP_PRICE_AMOUNT_MICROS_V5V7, Constants.GP_IAP_PRICE_CURRENCY_CODE_V5V7, "purchaseOptionId", "rentalDetailsAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_NitroRentalDetailsAndroid;", "validTimeWindow", "Lcom/margelo/nitro/iap/Variant_NullType_NitroValidTimeWindowAndroid;", "(Lcom/margelo/nitro/iap/Variant_NullType_NitroDiscountDisplayInfoAndroid;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_NitroLimitedQuantityInfoAndroid;Lcom/margelo/nitro/iap/Variant_NullType_String;[Ljava/lang/String;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_NitroPreorderDetailsAndroid;Ljava/lang/String;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_NitroRentalDetailsAndroid;Lcom/margelo/nitro/iap/Variant_NullType_NitroValidTimeWindowAndroid;)Lcom/margelo/nitro/iap/NitroOneTimePurchaseOfferDetail;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroOneTimePurchaseOfferDetail fromCpp(Variant_NullType_NitroDiscountDisplayInfoAndroid discountDisplayInfo, String formattedPrice, Variant_NullType_String fullPriceMicros, Variant_NullType_NitroLimitedQuantityInfoAndroid limitedQuantityInfo, Variant_NullType_String offerId, String[] offerTags, String offerToken, Variant_NullType_NitroPreorderDetailsAndroid preorderDetailsAndroid, String priceAmountMicros, String priceCurrencyCode, Variant_NullType_String purchaseOptionId, Variant_NullType_NitroRentalDetailsAndroid rentalDetailsAndroid, Variant_NullType_NitroValidTimeWindowAndroid validTimeWindow) {
            return new NitroOneTimePurchaseOfferDetail(discountDisplayInfo, formattedPrice, fullPriceMicros, limitedQuantityInfo, offerId, offerTags, offerToken, preorderDetailsAndroid, priceAmountMicros, priceCurrencyCode, purchaseOptionId, rentalDetailsAndroid, validTimeWindow);
        }
    }
}
