package dev.hyo.openiap.utils;

import androidx.exifinterface.media.ExifInterface;
import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.facebook.appevents.internal.Constants;
import dev.hyo.openiap.DiscountAmountAndroid;
import dev.hyo.openiap.DiscountDisplayInfoAndroid;
import dev.hyo.openiap.DiscountOffer;
import dev.hyo.openiap.DiscountOfferType;
import dev.hyo.openiap.IapPlatform;
import dev.hyo.openiap.IapStore;
import dev.hyo.openiap.InstallmentPlanDetailsAndroid;
import dev.hyo.openiap.LimitedQuantityInfoAndroid;
import dev.hyo.openiap.PaymentMode;
import dev.hyo.openiap.PendingPurchaseUpdateAndroid;
import dev.hyo.openiap.PreorderDetailsAndroid;
import dev.hyo.openiap.PricingPhaseAndroid;
import dev.hyo.openiap.PricingPhasesAndroid;
import dev.hyo.openiap.ProductAndroid;
import dev.hyo.openiap.ProductAndroidOneTimePurchaseOfferDetail;
import dev.hyo.openiap.ProductStatusAndroid;
import dev.hyo.openiap.ProductSubscriptionAndroid;
import dev.hyo.openiap.ProductSubscriptionAndroidOfferDetails;
import dev.hyo.openiap.ProductType;
import dev.hyo.openiap.PurchaseAndroid;
import dev.hyo.openiap.PurchaseState;
import dev.hyo.openiap.RentalDetailsAndroid;
import dev.hyo.openiap.SubscriptionOffer;
import dev.hyo.openiap.SubscriptionPeriod;
import dev.hyo.openiap.SubscriptionPeriodUnit;
import dev.hyo.openiap.ValidTimeWindowAndroid;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BillingConverters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\u001d\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000eJ\u001d\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0011J\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0014H\u0002J\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0014H\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\fH\u0002J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020#H\u0002J\f\u0010$\u001a\u00020%*\u00020\u001eH\u0002J\n\u0010&\u001a\u00020\n*\u00020'J\n\u0010(\u001a\u00020\u0010*\u00020'J\u001e\u0010)\u001a\u00020**\u00020+2\u0006\u0010,\u001a\u00020\f2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\f¨\u0006."}, d2 = {"Ldev/hyo/openiap/utils/BillingConverters;", "", "<init>", "()V", "productStatusFromUnfetchedStatus", "Ldev/hyo/openiap/ProductStatusAndroid;", "statusCode", "", "productStatusFromUnfetchedStatus$openiap_playRelease", "unavailableInAppProduct", "Ldev/hyo/openiap/ProductAndroid;", "productId", "", "status", "unavailableInAppProduct$openiap_playRelease", "unavailableSubscriptionProduct", "Ldev/hyo/openiap/ProductSubscriptionAndroid;", "unavailableSubscriptionProduct$openiap_playRelease", "toOfferDetail", "Ldev/hyo/openiap/ProductAndroidOneTimePurchaseOfferDetail;", "Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;", "toDiscountOffer", "Ldev/hyo/openiap/DiscountOffer;", "parseBillingPeriod", "Ldev/hyo/openiap/SubscriptionPeriod;", Constants.GP_IAP_BILLING_PERIOD, "findBasePricingPhase", "Lcom/android/billingclient/api/ProductDetails$PricingPhase;", "offers", "", "Lcom/android/billingclient/api/ProductDetails$SubscriptionOfferDetails;", "determinePaymentMode", "Ldev/hyo/openiap/PaymentMode;", Constants.GP_IAP_RECURRENCE_MODE, Constants.GP_IAP_PRICE_AMOUNT_MICROS_V5V7, "", "toSubscriptionOffer", "Ldev/hyo/openiap/SubscriptionOffer;", "toInAppProduct", "Lcom/android/billingclient/api/ProductDetails;", "toSubscriptionProduct", "toPurchase", "Ldev/hyo/openiap/PurchaseAndroid;", "Lcom/android/billingclient/api/Purchase;", "productType", Constants.GP_IAP_BASE_PLAN_ID, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BillingConverters {
    public static final int $stable = 0;
    public static final BillingConverters INSTANCE = new BillingConverters();

    private BillingConverters() {
    }

    public final ProductStatusAndroid productStatusFromUnfetchedStatus$openiap_playRelease(int statusCode) {
        if (statusCode == 3) {
            return ProductStatusAndroid.NotFound;
        }
        if (statusCode == 4) {
            return ProductStatusAndroid.NoOffersAvailable;
        }
        return ProductStatusAndroid.Unknown;
    }

    public final ProductAndroid unavailableInAppProduct$openiap_playRelease(String productId, ProductStatusAndroid status) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new ProductAndroid("", null, "", null, null, "", productId, "", null, IapPlatform.Android, null, status, null, null, "", ProductType.InApp, 12554, null);
    }

    public final ProductSubscriptionAndroid unavailableSubscriptionProduct$openiap_playRelease(String productId, ProductStatusAndroid status) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new ProductSubscriptionAndroid("", null, "", null, null, "", productId, "", null, IapPlatform.Android, null, status, CollectionsKt.emptyList(), CollectionsKt.emptyList(), "", ProductType.Subs, 266, null);
    }

    private final ProductAndroidOneTimePurchaseOfferDetail toOfferDetail(ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails) {
        Object objM4249constructorimpl;
        Object objM4249constructorimpl2;
        DiscountDisplayInfoAndroid discountDisplayInfoAndroid;
        DiscountAmountAndroid discountAmountAndroid;
        ValidTimeWindowAndroid validTimeWindowAndroid;
        Object objM4249constructorimpl3;
        Object objM4249constructorimpl4;
        RentalDetailsAndroid rentalDetailsAndroid;
        Object objM4249constructorimpl5;
        Object objM4249constructorimpl6;
        Object objM4249constructorimpl7;
        Object objM4249constructorimpl8;
        Object objM4249constructorimpl9;
        ProductDetails.OneTimePurchaseOfferDetails.DiscountDisplayInfo discountDisplayInfo = oneTimePurchaseOfferDetails.getDiscountDisplayInfo();
        if (discountDisplayInfo != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(discountDisplayInfo.getPercentageDiscount());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                objM4249constructorimpl = null;
            }
            Integer num = (Integer) objM4249constructorimpl;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ProductDetails.OneTimePurchaseOfferDetails.DiscountDisplayInfo.DiscountAmount discountAmount = discountDisplayInfo.getDiscountAmount();
                if (discountAmount != null) {
                    String strValueOf = String.valueOf(discountAmount.getDiscountAmountMicros());
                    String formattedDiscountAmount = discountAmount.getFormattedDiscountAmount();
                    Intrinsics.checkNotNullExpressionValue(formattedDiscountAmount, "getFormattedDiscountAmount(...)");
                    discountAmountAndroid = new DiscountAmountAndroid(strValueOf, formattedDiscountAmount);
                } else {
                    discountAmountAndroid = null;
                }
                objM4249constructorimpl2 = Result.m4249constructorimpl(discountAmountAndroid);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl2)) {
                objM4249constructorimpl2 = null;
            }
            discountDisplayInfoAndroid = new DiscountDisplayInfoAndroid((DiscountAmountAndroid) objM4249constructorimpl2, num);
        } else {
            discountDisplayInfoAndroid = null;
        }
        ProductDetails.OneTimePurchaseOfferDetails.ValidTimeWindow validTimeWindow = oneTimePurchaseOfferDetails.getValidTimeWindow();
        if (validTimeWindow != null) {
            validTimeWindowAndroid = new ValidTimeWindowAndroid(String.valueOf(validTimeWindow.getEndTimeMillis()), String.valueOf(validTimeWindow.getStartTimeMillis()));
        } else {
            validTimeWindowAndroid = null;
        }
        ProductDetails.OneTimePurchaseOfferDetails.LimitedQuantityInfo limitedQuantityInfo = oneTimePurchaseOfferDetails.getLimitedQuantityInfo();
        LimitedQuantityInfoAndroid limitedQuantityInfoAndroid = limitedQuantityInfo != null ? new LimitedQuantityInfoAndroid(limitedQuantityInfo.getMaximumQuantity(), limitedQuantityInfo.getRemainingQuantity()) : null;
        try {
            Result.Companion companion5 = Result.INSTANCE;
            objM4249constructorimpl3 = Result.m4249constructorimpl(oneTimePurchaseOfferDetails.getPreorderDetails());
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM4249constructorimpl3 = Result.m4249constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl3)) {
            objM4249constructorimpl3 = null;
        }
        ProductDetails.OneTimePurchaseOfferDetails.PreorderDetails preorderDetails = (ProductDetails.OneTimePurchaseOfferDetails.PreorderDetails) objM4249constructorimpl3;
        PreorderDetailsAndroid preorderDetailsAndroid = preorderDetails != null ? new PreorderDetailsAndroid(String.valueOf(preorderDetails.getPreorderPresaleEndTimeMillis()), String.valueOf(preorderDetails.getPreorderReleaseTimeMillis())) : null;
        try {
            Result.Companion companion7 = Result.INSTANCE;
            objM4249constructorimpl4 = Result.m4249constructorimpl(oneTimePurchaseOfferDetails.getRentalDetails());
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM4249constructorimpl4 = Result.m4249constructorimpl(ResultKt.createFailure(th4));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl4)) {
            objM4249constructorimpl4 = null;
        }
        ProductDetails.OneTimePurchaseOfferDetails.RentalDetails rentalDetails = (ProductDetails.OneTimePurchaseOfferDetails.RentalDetails) objM4249constructorimpl4;
        if (rentalDetails != null) {
            String rentalPeriod = rentalDetails.getRentalPeriod();
            Intrinsics.checkNotNullExpressionValue(rentalPeriod, "getRentalPeriod(...)");
            try {
                Result.Companion companion9 = Result.INSTANCE;
                objM4249constructorimpl9 = Result.m4249constructorimpl(rentalDetails.getRentalExpirationPeriod());
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.INSTANCE;
                objM4249constructorimpl9 = Result.m4249constructorimpl(ResultKt.createFailure(th5));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl9)) {
                objM4249constructorimpl9 = null;
            }
            rentalDetailsAndroid = new RentalDetailsAndroid((String) objM4249constructorimpl9, rentalPeriod);
        } else {
            rentalDetailsAndroid = null;
        }
        try {
            Result.Companion companion11 = Result.INSTANCE;
            objM4249constructorimpl5 = Result.m4249constructorimpl(oneTimePurchaseOfferDetails.getPurchaseOptionId());
        } catch (Throwable th6) {
            Result.Companion companion12 = Result.INSTANCE;
            objM4249constructorimpl5 = Result.m4249constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl5)) {
            objM4249constructorimpl5 = null;
        }
        String str = (String) objM4249constructorimpl5;
        try {
            Result.Companion companion13 = Result.INSTANCE;
            objM4249constructorimpl6 = Result.m4249constructorimpl(oneTimePurchaseOfferDetails.getOfferId());
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.INSTANCE;
            objM4249constructorimpl6 = Result.m4249constructorimpl(ResultKt.createFailure(th7));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl6)) {
            objM4249constructorimpl6 = null;
        }
        String str2 = (String) objM4249constructorimpl6;
        String offerToken = oneTimePurchaseOfferDetails.getOfferToken();
        if (offerToken == null) {
            offerToken = "";
        }
        String str3 = offerToken;
        try {
            Result.Companion companion15 = Result.INSTANCE;
            List<String> offerTags = oneTimePurchaseOfferDetails.getOfferTags();
            if (offerTags == null) {
                offerTags = CollectionsKt.emptyList();
            }
            objM4249constructorimpl7 = Result.m4249constructorimpl(offerTags);
        } catch (Throwable th8) {
            Result.Companion companion16 = Result.INSTANCE;
            objM4249constructorimpl7 = Result.m4249constructorimpl(ResultKt.createFailure(th8));
        }
        if (Result.m4252exceptionOrNullimpl(objM4249constructorimpl7) != null) {
            objM4249constructorimpl7 = CollectionsKt.emptyList();
        }
        List list = (List) objM4249constructorimpl7;
        String formattedPrice = oneTimePurchaseOfferDetails.getFormattedPrice();
        Intrinsics.checkNotNullExpressionValue(formattedPrice, "getFormattedPrice(...)");
        String priceCurrencyCode = oneTimePurchaseOfferDetails.getPriceCurrencyCode();
        Intrinsics.checkNotNullExpressionValue(priceCurrencyCode, "getPriceCurrencyCode(...)");
        String strValueOf2 = String.valueOf(oneTimePurchaseOfferDetails.getPriceAmountMicros());
        try {
            Result.Companion companion17 = Result.INSTANCE;
            Long fullPriceMicros = oneTimePurchaseOfferDetails.getFullPriceMicros();
            objM4249constructorimpl8 = Result.m4249constructorimpl(fullPriceMicros != null ? fullPriceMicros.toString() : null);
        } catch (Throwable th9) {
            Result.Companion companion18 = Result.INSTANCE;
            objM4249constructorimpl8 = Result.m4249constructorimpl(ResultKt.createFailure(th9));
        }
        return new ProductAndroidOneTimePurchaseOfferDetail(discountDisplayInfoAndroid, formattedPrice, (String) (Result.m4255isFailureimpl(objM4249constructorimpl8) ? null : objM4249constructorimpl8), limitedQuantityInfoAndroid, str2, list, str3, preorderDetailsAndroid, strValueOf2, priceCurrencyCode, str, rentalDetailsAndroid, validTimeWindowAndroid);
    }

    private final DiscountOffer toDiscountOffer(ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails) {
        Object objM4249constructorimpl;
        Object objM4249constructorimpl2;
        Object objM4249constructorimpl3;
        Object objM4249constructorimpl4;
        Object objM4249constructorimpl5;
        Object objM4249constructorimpl6;
        Object objM4249constructorimpl7;
        Object objM4249constructorimpl8;
        RentalDetailsAndroid rentalDetailsAndroid;
        Object objM4249constructorimpl9;
        Object objM4249constructorimpl10;
        ProductDetails.OneTimePurchaseOfferDetails.DiscountDisplayInfo.DiscountAmount discountAmount;
        ProductDetails.OneTimePurchaseOfferDetails.DiscountDisplayInfo.DiscountAmount discountAmount2;
        ProductDetails.OneTimePurchaseOfferDetails.DiscountDisplayInfo discountDisplayInfo = oneTimePurchaseOfferDetails.getDiscountDisplayInfo();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(oneTimePurchaseOfferDetails.getOfferId());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
            objM4249constructorimpl = null;
        }
        String str = (String) objM4249constructorimpl;
        String formattedPrice = oneTimePurchaseOfferDetails.getFormattedPrice();
        Intrinsics.checkNotNullExpressionValue(formattedPrice, "getFormattedPrice(...)");
        double priceAmountMicros = oneTimePurchaseOfferDetails.getPriceAmountMicros() / 1000000.0d;
        String priceCurrencyCode = oneTimePurchaseOfferDetails.getPriceCurrencyCode();
        Intrinsics.checkNotNullExpressionValue(priceCurrencyCode, "getPriceCurrencyCode(...)");
        DiscountOfferType discountOfferType = DiscountOfferType.OneTime;
        String offerToken = oneTimePurchaseOfferDetails.getOfferToken();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            List<String> offerTags = oneTimePurchaseOfferDetails.getOfferTags();
            if (offerTags == null) {
                offerTags = CollectionsKt.emptyList();
            }
            objM4249constructorimpl2 = Result.m4249constructorimpl(offerTags);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4252exceptionOrNullimpl(objM4249constructorimpl2) != null) {
            objM4249constructorimpl2 = CollectionsKt.emptyList();
        }
        List list = (List) objM4249constructorimpl2;
        try {
            Result.Companion companion5 = Result.INSTANCE;
            Long fullPriceMicros = oneTimePurchaseOfferDetails.getFullPriceMicros();
            objM4249constructorimpl3 = Result.m4249constructorimpl(fullPriceMicros != null ? fullPriceMicros.toString() : null);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM4249constructorimpl3 = Result.m4249constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl3)) {
            objM4249constructorimpl3 = null;
        }
        String str2 = (String) objM4249constructorimpl3;
        try {
            Result.Companion companion7 = Result.INSTANCE;
            objM4249constructorimpl4 = Result.m4249constructorimpl(discountDisplayInfo != null ? discountDisplayInfo.getPercentageDiscount() : null);
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM4249constructorimpl4 = Result.m4249constructorimpl(ResultKt.createFailure(th4));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl4)) {
            objM4249constructorimpl4 = null;
        }
        Integer num = (Integer) objM4249constructorimpl4;
        try {
            Result.Companion companion9 = Result.INSTANCE;
            objM4249constructorimpl5 = Result.m4249constructorimpl((discountDisplayInfo == null || (discountAmount2 = discountDisplayInfo.getDiscountAmount()) == null) ? null : Long.valueOf(discountAmount2.getDiscountAmountMicros()).toString());
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.INSTANCE;
            objM4249constructorimpl5 = Result.m4249constructorimpl(ResultKt.createFailure(th5));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl5)) {
            objM4249constructorimpl5 = null;
        }
        String str3 = (String) objM4249constructorimpl5;
        try {
            Result.Companion companion11 = Result.INSTANCE;
            objM4249constructorimpl6 = Result.m4249constructorimpl((discountDisplayInfo == null || (discountAmount = discountDisplayInfo.getDiscountAmount()) == null) ? null : discountAmount.getFormattedDiscountAmount());
        } catch (Throwable th6) {
            Result.Companion companion12 = Result.INSTANCE;
            objM4249constructorimpl6 = Result.m4249constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl6)) {
            objM4249constructorimpl6 = null;
        }
        String str4 = (String) objM4249constructorimpl6;
        ProductDetails.OneTimePurchaseOfferDetails.ValidTimeWindow validTimeWindow = oneTimePurchaseOfferDetails.getValidTimeWindow();
        ValidTimeWindowAndroid validTimeWindowAndroid = validTimeWindow != null ? new ValidTimeWindowAndroid(String.valueOf(validTimeWindow.getEndTimeMillis()), String.valueOf(validTimeWindow.getStartTimeMillis())) : null;
        ProductDetails.OneTimePurchaseOfferDetails.LimitedQuantityInfo limitedQuantityInfo = oneTimePurchaseOfferDetails.getLimitedQuantityInfo();
        LimitedQuantityInfoAndroid limitedQuantityInfoAndroid = limitedQuantityInfo != null ? new LimitedQuantityInfoAndroid(limitedQuantityInfo.getMaximumQuantity(), limitedQuantityInfo.getRemainingQuantity()) : null;
        try {
            Result.Companion companion13 = Result.INSTANCE;
            objM4249constructorimpl7 = Result.m4249constructorimpl(oneTimePurchaseOfferDetails.getPreorderDetails());
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.INSTANCE;
            objM4249constructorimpl7 = Result.m4249constructorimpl(ResultKt.createFailure(th7));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl7)) {
            objM4249constructorimpl7 = null;
        }
        ProductDetails.OneTimePurchaseOfferDetails.PreorderDetails preorderDetails = (ProductDetails.OneTimePurchaseOfferDetails.PreorderDetails) objM4249constructorimpl7;
        PreorderDetailsAndroid preorderDetailsAndroid = preorderDetails != null ? new PreorderDetailsAndroid(String.valueOf(preorderDetails.getPreorderPresaleEndTimeMillis()), String.valueOf(preorderDetails.getPreorderReleaseTimeMillis())) : null;
        try {
            Result.Companion companion15 = Result.INSTANCE;
            objM4249constructorimpl8 = Result.m4249constructorimpl(oneTimePurchaseOfferDetails.getRentalDetails());
        } catch (Throwable th8) {
            Result.Companion companion16 = Result.INSTANCE;
            objM4249constructorimpl8 = Result.m4249constructorimpl(ResultKt.createFailure(th8));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl8)) {
            objM4249constructorimpl8 = null;
        }
        ProductDetails.OneTimePurchaseOfferDetails.RentalDetails rentalDetails = (ProductDetails.OneTimePurchaseOfferDetails.RentalDetails) objM4249constructorimpl8;
        if (rentalDetails != null) {
            String rentalPeriod = rentalDetails.getRentalPeriod();
            Intrinsics.checkNotNullExpressionValue(rentalPeriod, "getRentalPeriod(...)");
            try {
                Result.Companion companion17 = Result.INSTANCE;
                objM4249constructorimpl10 = Result.m4249constructorimpl(rentalDetails.getRentalExpirationPeriod());
            } catch (Throwable th9) {
                Result.Companion companion18 = Result.INSTANCE;
                objM4249constructorimpl10 = Result.m4249constructorimpl(ResultKt.createFailure(th9));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl10)) {
                objM4249constructorimpl10 = null;
            }
            rentalDetailsAndroid = new RentalDetailsAndroid((String) objM4249constructorimpl10, rentalPeriod);
        } else {
            rentalDetailsAndroid = null;
        }
        try {
            Result.Companion companion19 = Result.INSTANCE;
            objM4249constructorimpl9 = Result.m4249constructorimpl(oneTimePurchaseOfferDetails.getPurchaseOptionId());
        } catch (Throwable th10) {
            Result.Companion companion20 = Result.INSTANCE;
            objM4249constructorimpl9 = Result.m4249constructorimpl(ResultKt.createFailure(th10));
        }
        return new DiscountOffer(priceCurrencyCode, str3, formattedPrice, str4, str2, str, limitedQuantityInfoAndroid, list, offerToken, num, preorderDetailsAndroid, priceAmountMicros, (String) (Result.m4255isFailureimpl(objM4249constructorimpl9) ? null : objM4249constructorimpl9), rentalDetailsAndroid, discountOfferType, validTimeWindowAndroid);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    private final SubscriptionPeriod parseBillingPeriod(String billingPeriod) {
        MatchResult matchResultFind$default;
        Integer intOrNull;
        SubscriptionPeriodUnit subscriptionPeriodUnit;
        String str = billingPeriod;
        if (str.length() == 0 || (matchResultFind$default = Regex.find$default(new Regex("P(\\d+)([DWMY])"), str, 0, 2, null)) == null || (intOrNull = StringsKt.toIntOrNull(matchResultFind$default.getGroupValues().get(1))) == null) {
            return null;
        }
        int iIntValue = intOrNull.intValue();
        String str2 = matchResultFind$default.getGroupValues().get(2);
        int iHashCode = str2.hashCode();
        if (iHashCode != 68) {
            if (iHashCode != 77) {
                if (iHashCode != 87) {
                    if (iHashCode == 89 && str2.equals("Y")) {
                        subscriptionPeriodUnit = SubscriptionPeriodUnit.Year;
                    } else {
                        subscriptionPeriodUnit = SubscriptionPeriodUnit.Unknown;
                    }
                } else if (str2.equals(ExifInterface.LONGITUDE_WEST)) {
                    subscriptionPeriodUnit = SubscriptionPeriodUnit.Week;
                } else {
                    subscriptionPeriodUnit = SubscriptionPeriodUnit.Unknown;
                }
            } else if (str2.equals("M")) {
                subscriptionPeriodUnit = SubscriptionPeriodUnit.Month;
            } else {
                subscriptionPeriodUnit = SubscriptionPeriodUnit.Unknown;
            }
        } else if (str2.equals("D")) {
            subscriptionPeriodUnit = SubscriptionPeriodUnit.Day;
        } else {
            subscriptionPeriodUnit = SubscriptionPeriodUnit.Unknown;
        }
        return new SubscriptionPeriod(subscriptionPeriodUnit, iIntValue);
    }

    private final ProductDetails.PricingPhase findBasePricingPhase(List<ProductDetails.SubscriptionOfferDetails> offers) {
        ProductDetails.PricingPhases pricingPhases;
        List<ProductDetails.PricingPhase> pricingPhaseList;
        ProductDetails.PricingPhase pricingPhase;
        Iterator<ProductDetails.SubscriptionOfferDetails> it = offers.iterator();
        do {
            Object obj = null;
            if (it.hasNext()) {
                List<ProductDetails.PricingPhase> pricingPhaseList2 = it.next().getPricingPhases().getPricingPhaseList();
                Intrinsics.checkNotNullExpressionValue(pricingPhaseList2, "getPricingPhaseList(...)");
                for (Object obj2 : pricingPhaseList2) {
                    if (((ProductDetails.PricingPhase) obj2).getRecurrenceMode() == 1) {
                        obj = obj2;
                        break;
                    }
                }
                pricingPhase = (ProductDetails.PricingPhase) obj;
            } else {
                ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) CollectionsKt.firstOrNull((List) offers);
                if (subscriptionOfferDetails == null || (pricingPhases = subscriptionOfferDetails.getPricingPhases()) == null || (pricingPhaseList = pricingPhases.getPricingPhaseList()) == null) {
                    return null;
                }
                return (ProductDetails.PricingPhase) CollectionsKt.lastOrNull((List) pricingPhaseList);
            }
        } while (pricingPhase == null);
        return pricingPhase;
    }

    private final PaymentMode determinePaymentMode(int recurrenceMode, long priceAmountMicros) {
        if (priceAmountMicros == 0) {
            return PaymentMode.FreeTrial;
        }
        if (recurrenceMode == 3) {
            return PaymentMode.PayUpFront;
        }
        if (recurrenceMode == 2) {
            return PaymentMode.PayAsYouGo;
        }
        if (recurrenceMode == 1) {
            return PaymentMode.PayAsYouGo;
        }
        return PaymentMode.Unknown;
    }

    private final SubscriptionOffer toSubscriptionOffer(ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails) {
        Object objM4249constructorimpl;
        String billingPeriod;
        List<ProductDetails.PricingPhase> pricingPhaseList = subscriptionOfferDetails.getPricingPhases().getPricingPhaseList();
        Intrinsics.checkNotNullExpressionValue(pricingPhaseList, "getPricingPhaseList(...)");
        ProductDetails.PricingPhase pricingPhase = (ProductDetails.PricingPhase) CollectionsKt.firstOrNull((List) pricingPhaseList);
        String formattedPrice = pricingPhase != null ? pricingPhase.getFormattedPrice() : null;
        String str = formattedPrice == null ? "" : formattedPrice;
        String priceCurrencyCode = pricingPhase != null ? pricingPhase.getPriceCurrencyCode() : null;
        String str2 = priceCurrencyCode == null ? "" : priceCurrencyCode;
        double priceAmountMicros = pricingPhase != null ? pricingPhase.getPriceAmountMicros() / 1000000.0d : 0.0d;
        SubscriptionPeriod billingPeriod2 = (pricingPhase == null || (billingPeriod = pricingPhase.getBillingPeriod()) == null) ? null : INSTANCE.parseBillingPeriod(billingPeriod);
        PaymentMode paymentModeDeterminePaymentMode = pricingPhase != null ? INSTANCE.determinePaymentMode(pricingPhase.getRecurrenceMode(), pricingPhase.getPriceAmountMicros()) : null;
        DiscountOfferType discountOfferType = ((subscriptionOfferDetails.getOfferId() == null && pricingPhase != null && pricingPhase.getPriceAmountMicros() == 0) || subscriptionOfferDetails.getOfferId() == null) ? DiscountOfferType.Introductory : DiscountOfferType.Promotional;
        DiscountOfferType discountOfferType2 = discountOfferType;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(subscriptionOfferDetails.getInstallmentPlanDetails());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
            objM4249constructorimpl = null;
        }
        ProductDetails.InstallmentPlanDetails installmentPlanDetails = (ProductDetails.InstallmentPlanDetails) objM4249constructorimpl;
        InstallmentPlanDetailsAndroid installmentPlanDetailsAndroid = installmentPlanDetails != null ? new InstallmentPlanDetailsAndroid(installmentPlanDetails.getInstallmentPlanCommitmentPaymentsCount(), installmentPlanDetails.getSubsequentInstallmentPlanCommitmentPaymentsCount()) : null;
        String offerId = subscriptionOfferDetails.getOfferId();
        if (offerId == null) {
            offerId = subscriptionOfferDetails.getBasePlanId();
            Intrinsics.checkNotNullExpressionValue(offerId, "getBasePlanId(...)");
        }
        String str3 = offerId;
        Integer numValueOf = pricingPhase != null ? Integer.valueOf(pricingPhase.getBillingCycleCount()) : null;
        String basePlanId = subscriptionOfferDetails.getBasePlanId();
        String offerToken = subscriptionOfferDetails.getOfferToken();
        List<String> offerTags = subscriptionOfferDetails.getOfferTags();
        List<ProductDetails.PricingPhase> pricingPhaseList2 = subscriptionOfferDetails.getPricingPhases().getPricingPhaseList();
        Intrinsics.checkNotNullExpressionValue(pricingPhaseList2, "getPricingPhaseList(...)");
        List<ProductDetails.PricingPhase> list = pricingPhaseList2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ProductDetails.PricingPhase pricingPhase2 : list) {
            int billingCycleCount = pricingPhase2.getBillingCycleCount();
            String billingPeriod3 = pricingPhase2.getBillingPeriod();
            Intrinsics.checkNotNullExpressionValue(billingPeriod3, "getBillingPeriod(...)");
            String formattedPrice2 = pricingPhase2.getFormattedPrice();
            Intrinsics.checkNotNullExpressionValue(formattedPrice2, "getFormattedPrice(...)");
            String strValueOf = String.valueOf(pricingPhase2.getPriceAmountMicros());
            String priceCurrencyCode2 = pricingPhase2.getPriceCurrencyCode();
            Intrinsics.checkNotNullExpressionValue(priceCurrencyCode2, "getPriceCurrencyCode(...)");
            arrayList.add(new PricingPhaseAndroid(billingCycleCount, billingPeriod3, formattedPrice2, strValueOf, priceCurrencyCode2, pricingPhase2.getRecurrenceMode()));
        }
        return new SubscriptionOffer(basePlanId, str2, str, str3, installmentPlanDetailsAndroid, null, null, null, null, offerTags, offerToken, paymentModeDeterminePaymentMode, billingPeriod2, numValueOf, priceAmountMicros, new PricingPhasesAndroid(arrayList), null, null, discountOfferType2, 197088, null);
    }

    public final ProductAndroid toInAppProduct(ProductDetails productDetails) {
        Object objM4249constructorimpl;
        List listListOf;
        Intrinsics.checkNotNullParameter(productDetails, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(productDetails.getOneTimePurchaseOfferDetailsList());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
        }
        ArrayList arrayListListOf = null;
        if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
            objM4249constructorimpl = null;
        }
        List listEmptyList = (List) objM4249constructorimpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
        String formattedPrice = oneTimePurchaseOfferDetails != null ? oneTimePurchaseOfferDetails.getFormattedPrice() : null;
        String str = formattedPrice == null ? "" : formattedPrice;
        String priceCurrencyCode = oneTimePurchaseOfferDetails != null ? oneTimePurchaseOfferDetails.getPriceCurrencyCode() : null;
        String str2 = priceCurrencyCode == null ? "" : priceCurrencyCode;
        long priceAmountMicros = oneTimePurchaseOfferDetails != null ? oneTimePurchaseOfferDetails.getPriceAmountMicros() : 0L;
        List list = listEmptyList;
        if (!list.isEmpty()) {
            List<ProductDetails.OneTimePurchaseOfferDetails> list2 = listEmptyList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails2 : list2) {
                BillingConverters billingConverters = INSTANCE;
                Intrinsics.checkNotNull(oneTimePurchaseOfferDetails2);
                arrayList.add(billingConverters.toOfferDetail(oneTimePurchaseOfferDetails2));
            }
            listListOf = arrayList;
        } else {
            listListOf = oneTimePurchaseOfferDetails != null ? CollectionsKt.listOf(INSTANCE.toOfferDetail(oneTimePurchaseOfferDetails)) : null;
        }
        if (!list.isEmpty()) {
            List<ProductDetails.OneTimePurchaseOfferDetails> list3 = listEmptyList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails3 : list3) {
                BillingConverters billingConverters2 = INSTANCE;
                Intrinsics.checkNotNull(oneTimePurchaseOfferDetails3);
                arrayList2.add(billingConverters2.toDiscountOffer(oneTimePurchaseOfferDetails3));
            }
            arrayListListOf = arrayList2;
        } else if (oneTimePurchaseOfferDetails != null) {
            arrayListListOf = CollectionsKt.listOf(INSTANCE.toDiscountOffer(oneTimePurchaseOfferDetails));
        }
        String description = productDetails.getDescription();
        String description2 = productDetails.getDescription();
        Intrinsics.checkNotNullExpressionValue(description2, "getDescription(...)");
        String name = productDetails.getName();
        String productId = productDetails.getProductId();
        Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
        String name2 = productDetails.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        IapPlatform iapPlatform = IapPlatform.Android;
        Double dValueOf = Double.valueOf(priceAmountMicros / 1000000.0d);
        ProductStatusAndroid productStatusAndroid = ProductStatusAndroid.Ok;
        String title = productDetails.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        return new ProductAndroid(str2, description, description2, arrayListListOf, name, str, productId, name2, listListOf, iapPlatform, dValueOf, productStatusAndroid, null, null, title, ProductType.InApp);
    }

    public final ProductSubscriptionAndroid toSubscriptionProduct(ProductDetails productDetails) {
        Object objM4249constructorimpl;
        List listListOf;
        List listListOf2;
        Object objM4249constructorimpl2;
        Intrinsics.checkNotNullParameter(productDetails, "<this>");
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
        if (subscriptionOfferDetails == null) {
            subscriptionOfferDetails = CollectionsKt.emptyList();
        }
        ProductDetails.PricingPhase pricingPhaseFindBasePricingPhase = findBasePricingPhase(subscriptionOfferDetails);
        String formattedPrice = pricingPhaseFindBasePricingPhase != null ? pricingPhaseFindBasePricingPhase.getFormattedPrice() : null;
        String str = formattedPrice == null ? "" : formattedPrice;
        String priceCurrencyCode = pricingPhaseFindBasePricingPhase != null ? pricingPhaseFindBasePricingPhase.getPriceCurrencyCode() : null;
        String str2 = priceCurrencyCode == null ? "" : priceCurrencyCode;
        List<ProductDetails.SubscriptionOfferDetails> list = subscriptionOfferDetails;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) it.next();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4249constructorimpl2 = Result.m4249constructorimpl(subscriptionOfferDetails2.getInstallmentPlanDetails());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl2)) {
                objM4249constructorimpl2 = null;
            }
            ProductDetails.InstallmentPlanDetails installmentPlanDetails = (ProductDetails.InstallmentPlanDetails) objM4249constructorimpl2;
            InstallmentPlanDetailsAndroid installmentPlanDetailsAndroid = installmentPlanDetails != null ? new InstallmentPlanDetailsAndroid(installmentPlanDetails.getInstallmentPlanCommitmentPaymentsCount(), installmentPlanDetails.getSubsequentInstallmentPlanCommitmentPaymentsCount()) : null;
            String basePlanId = subscriptionOfferDetails2.getBasePlanId();
            Intrinsics.checkNotNullExpressionValue(basePlanId, "getBasePlanId(...)");
            String offerId = subscriptionOfferDetails2.getOfferId();
            List<String> offerTags = subscriptionOfferDetails2.getOfferTags();
            Intrinsics.checkNotNullExpressionValue(offerTags, "getOfferTags(...)");
            String offerToken = subscriptionOfferDetails2.getOfferToken();
            Intrinsics.checkNotNullExpressionValue(offerToken, "getOfferToken(...)");
            List<ProductDetails.PricingPhase> pricingPhaseList = subscriptionOfferDetails2.getPricingPhases().getPricingPhaseList();
            Intrinsics.checkNotNullExpressionValue(pricingPhaseList, "getPricingPhaseList(...)");
            List<ProductDetails.PricingPhase> list2 = pricingPhaseList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i));
            for (ProductDetails.PricingPhase pricingPhase : list2) {
                int billingCycleCount = pricingPhase.getBillingCycleCount();
                String billingPeriod = pricingPhase.getBillingPeriod();
                Intrinsics.checkNotNullExpressionValue(billingPeriod, "getBillingPeriod(...)");
                String formattedPrice2 = pricingPhase.getFormattedPrice();
                Intrinsics.checkNotNullExpressionValue(formattedPrice2, "getFormattedPrice(...)");
                String strValueOf = String.valueOf(pricingPhase.getPriceAmountMicros());
                String priceCurrencyCode2 = pricingPhase.getPriceCurrencyCode();
                Intrinsics.checkNotNullExpressionValue(priceCurrencyCode2, "getPriceCurrencyCode(...)");
                arrayList2.add(new PricingPhaseAndroid(billingCycleCount, billingPeriod, formattedPrice2, strValueOf, priceCurrencyCode2, pricingPhase.getRecurrenceMode()));
                it = it;
            }
            arrayList.add(new ProductSubscriptionAndroidOfferDetails(basePlanId, installmentPlanDetailsAndroid, offerId, offerTags, offerToken, new PricingPhasesAndroid(arrayList2)));
            i = 10;
        }
        ArrayList arrayList3 = arrayList;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails3 : list) {
            BillingConverters billingConverters = INSTANCE;
            Intrinsics.checkNotNull(subscriptionOfferDetails3);
            arrayList4.add(billingConverters.toSubscriptionOffer(subscriptionOfferDetails3));
        }
        ArrayList arrayList5 = arrayList4;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(productDetails.getOneTimePurchaseOfferDetailsList());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
            objM4249constructorimpl = null;
        }
        List listEmptyList = (List) objM4249constructorimpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list3 = listEmptyList;
        if (!list3.isEmpty()) {
            List<ProductDetails.OneTimePurchaseOfferDetails> list4 = listEmptyList;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            for (ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails : list4) {
                BillingConverters billingConverters2 = INSTANCE;
                Intrinsics.checkNotNull(oneTimePurchaseOfferDetails);
                arrayList6.add(billingConverters2.toOfferDetail(oneTimePurchaseOfferDetails));
            }
            listListOf = arrayList6;
        } else {
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails2 = productDetails.getOneTimePurchaseOfferDetails();
            listListOf = oneTimePurchaseOfferDetails2 != null ? CollectionsKt.listOf(INSTANCE.toOfferDetail(oneTimePurchaseOfferDetails2)) : null;
        }
        if (!list3.isEmpty()) {
            List<ProductDetails.OneTimePurchaseOfferDetails> list5 = listEmptyList;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            for (ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails3 : list5) {
                BillingConverters billingConverters3 = INSTANCE;
                Intrinsics.checkNotNull(oneTimePurchaseOfferDetails3);
                arrayList7.add(billingConverters3.toDiscountOffer(oneTimePurchaseOfferDetails3));
            }
            listListOf2 = arrayList7;
        } else {
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails4 = productDetails.getOneTimePurchaseOfferDetails();
            listListOf2 = oneTimePurchaseOfferDetails4 != null ? CollectionsKt.listOf(INSTANCE.toDiscountOffer(oneTimePurchaseOfferDetails4)) : null;
        }
        String description = productDetails.getDescription();
        String description2 = productDetails.getDescription();
        Intrinsics.checkNotNullExpressionValue(description2, "getDescription(...)");
        String name = productDetails.getName();
        String productId = productDetails.getProductId();
        Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
        String name2 = productDetails.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        IapPlatform iapPlatform = IapPlatform.Android;
        Double dValueOf = pricingPhaseFindBasePricingPhase != null ? Double.valueOf(pricingPhaseFindBasePricingPhase.getPriceAmountMicros() / 1000000.0d) : null;
        ProductStatusAndroid productStatusAndroid = ProductStatusAndroid.Ok;
        String title = productDetails.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        return new ProductSubscriptionAndroid(str2, description, description2, listListOf2, name, str, productId, name2, listListOf, iapPlatform, dValueOf, productStatusAndroid, arrayList3, arrayList5, title, ProductType.Subs);
    }

    public static /* synthetic */ PurchaseAndroid toPurchase$default(BillingConverters billingConverters, Purchase purchase, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return billingConverters.toPurchase(purchase, str, str2);
    }

    public final PurchaseAndroid toPurchase(Purchase purchase, String productType, String str) {
        Object objM4249constructorimpl;
        Boolean bool;
        Object objM4249constructorimpl2;
        PendingPurchaseUpdateAndroid pendingPurchaseUpdateAndroid;
        Intrinsics.checkNotNullParameter(purchase, "<this>");
        Intrinsics.checkNotNullParameter(productType, "productType");
        PurchaseState purchaseStateFromBillingState = BillingConvertersKt.fromBillingState(PurchaseState.INSTANCE, purchase.getPurchaseState());
        if (Intrinsics.areEqual(productType, BillingClient.ProductType.SUBS)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Object objInvoke = purchase.getClass().getMethod("isSuspended", new Class[0]).invoke(purchase, new Object[0]);
                objM4249constructorimpl = Result.m4249constructorimpl(objInvoke instanceof Boolean ? (Boolean) objInvoke : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                objM4249constructorimpl = null;
            }
            bool = (Boolean) objM4249constructorimpl;
        } else {
            bool = null;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM4249constructorimpl2 = Result.m4249constructorimpl(purchase.getPendingPurchaseUpdate());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4255isFailureimpl(objM4249constructorimpl2)) {
            objM4249constructorimpl2 = null;
        }
        Purchase.PendingPurchaseUpdate pendingPurchaseUpdate = (Purchase.PendingPurchaseUpdate) objM4249constructorimpl2;
        if (pendingPurchaseUpdate != null) {
            List<String> products = pendingPurchaseUpdate.getProducts();
            Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
            String purchaseToken = pendingPurchaseUpdate.getPurchaseToken();
            Intrinsics.checkNotNullExpressionValue(purchaseToken, "getPurchaseToken(...)");
            pendingPurchaseUpdateAndroid = new PendingPurchaseUpdateAndroid(products, purchaseToken);
        } else {
            pendingPurchaseUpdateAndroid = null;
        }
        boolean zIsAutoRenewing = purchase.isAutoRenewing();
        String originalJson = purchase.getOriginalJson();
        String developerPayload = purchase.getDeveloperPayload();
        String orderId = purchase.getOrderId();
        if (orderId == null) {
            orderId = purchase.getPurchaseToken();
            Intrinsics.checkNotNullExpressionValue(orderId, "getPurchaseToken(...)");
        }
        String str2 = orderId;
        List<String> products2 = purchase.getProducts();
        boolean zIsAcknowledged = purchase.isAcknowledged();
        boolean zIsAutoRenewing2 = purchase.isAutoRenewing();
        AccountIdentifiers accountIdentifiers = purchase.getAccountIdentifiers();
        String obfuscatedAccountId = accountIdentifiers != null ? accountIdentifiers.getObfuscatedAccountId() : null;
        AccountIdentifiers accountIdentifiers2 = purchase.getAccountIdentifiers();
        String obfuscatedProfileId = accountIdentifiers2 != null ? accountIdentifiers2.getObfuscatedProfileId() : null;
        String packageName = purchase.getPackageName();
        IapPlatform iapPlatform = IapPlatform.Android;
        List<String> products3 = purchase.getProducts();
        Intrinsics.checkNotNullExpressionValue(products3, "getProducts(...)");
        String str3 = (String) CollectionsKt.firstOrNull((List) products3);
        if (str3 == null) {
            str3 = "";
        }
        return new PurchaseAndroid(Boolean.valueOf(zIsAutoRenewing), str, originalJson, developerPayload, str2, products2, Boolean.valueOf(zIsAcknowledged), zIsAutoRenewing2, bool, obfuscatedAccountId, obfuscatedProfileId, packageName, pendingPurchaseUpdateAndroid, iapPlatform, str3, purchaseStateFromBillingState, purchase.getPurchaseToken(), purchase.getQuantity(), purchase.getSignature(), IapStore.Google, purchase.getPurchaseTime(), purchase.getOrderId());
    }
}
