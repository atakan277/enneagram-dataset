package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroProduct.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b)\b\u0087\b\u0018\u0000 \u0087\u00012\u00020\u0001:\u0002\u0087\u0001Bí\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0007\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010$\u001a\u0004\u0018\u00010\r\u0012\b\u0010%\u001a\u0004\u0018\u00010\r\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010'\u001a\u0004\u0018\u00010\r\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010+\u001a\u0004\u0018\u00010,\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b.\u0010/J\u0013\u0010[\u001a\u00020\\2\b\u0010]\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010^\u001a\u00020_H\u0016J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010i\u001a\u00020\u000fHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010s\u001a\u00020\u001bHÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010,HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jº\u0003\u0010\u0085\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\n\u0010\u0086\u0001\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00101R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00105R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00101R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u00101R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u00105R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010?R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u00105R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u00105R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u00105R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u00105R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u00105R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010;R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010;R\u0016\u0010\u001a\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u00105R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u00105R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010;R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u00105R\u0018\u0010 \u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u00105R\u0018\u0010!\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u00105R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u00105R\u0018\u0010#\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u00105R\u0018\u0010$\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010;R\u0018\u0010%\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010;R\u0018\u0010&\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u00105R\u0018\u0010'\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010;R\u0018\u0010(\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u00105R\u0018\u0010)\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u00105R\u0018\u0010*\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u00105R\u0018\u0010+\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0018\u0010-\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u00105¨\u0006\u0088\u0001"}, d2 = {"Lcom/margelo/nitro/iap/NitroProduct;", "", "id", "", "title", "description", "debugDescription", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "type", "displayName", "displayPrice", FirebaseAnalytics.Param.CURRENCY, FirebaseAnalytics.Param.PRICE, "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "platform", "Lcom/margelo/nitro/iap/IapPlatform;", "typeIOS", "isFamilyShareableIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "jsonRepresentationIOS", "pricingTermsIOS", "subscriptionInfoIOS", "discountsIOS", "introductoryPriceIOS", "introductoryPriceAsAmountIOS", "introductoryPriceNumberOfPeriodsIOS", "introductoryPricePaymentModeIOS", "Lcom/margelo/nitro/iap/PaymentModeIOS;", "introductoryPriceSubscriptionPeriodIOS", "subscriptionGroupIdIOS", "subscriptionPeriodNumberIOS", "subscriptionPeriodUnitIOS", "subscriptionOffers", "discountOffers", "nameAndroid", "originalPriceAndroid", "originalPriceAmountMicrosAndroid", "introductoryPriceCyclesAndroid", "introductoryPricePeriodAndroid", "introductoryPriceValueAndroid", "subscriptionPeriodAndroid", "freeTrialPeriodAndroid", "subscriptionOfferDetailsAndroid", "oneTimePurchaseOfferDetailsAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_;", "productStatusAndroid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Ljava/lang/String;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/IapPlatform;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/PaymentModeIOS;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_;Lcom/margelo/nitro/iap/Variant_NullType_String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "getDebugDescription", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getType", "getDisplayName", "getDisplayPrice", "getCurrency", "getPrice", "()Lcom/margelo/nitro/iap/Variant_NullType_Double;", "getPlatform", "()Lcom/margelo/nitro/iap/IapPlatform;", "getTypeIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "getJsonRepresentationIOS", "getPricingTermsIOS", "getSubscriptionInfoIOS", "getDiscountsIOS", "getIntroductoryPriceIOS", "getIntroductoryPriceAsAmountIOS", "getIntroductoryPriceNumberOfPeriodsIOS", "getIntroductoryPricePaymentModeIOS", "()Lcom/margelo/nitro/iap/PaymentModeIOS;", "getIntroductoryPriceSubscriptionPeriodIOS", "getSubscriptionGroupIdIOS", "getSubscriptionPeriodNumberIOS", "getSubscriptionPeriodUnitIOS", "getSubscriptionOffers", "getDiscountOffers", "getNameAndroid", "getOriginalPriceAndroid", "getOriginalPriceAmountMicrosAndroid", "getIntroductoryPriceCyclesAndroid", "getIntroductoryPricePeriodAndroid", "getIntroductoryPriceValueAndroid", "getSubscriptionPeriodAndroid", "getFreeTrialPeriodAndroid", "getSubscriptionOfferDetailsAndroid", "getOneTimePurchaseOfferDetailsAndroid", "()Lcom/margelo/nitro/iap/Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_;", "getProductStatusAndroid", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroProduct {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String currency;
    private final Variant_NullType_String debugDescription;
    private final String description;
    private final Variant_NullType_String discountOffers;
    private final Variant_NullType_String discountsIOS;
    private final Variant_NullType_String displayName;
    private final String displayPrice;
    private final Variant_NullType_String freeTrialPeriodAndroid;
    private final String id;
    private final Variant_NullType_Double introductoryPriceAsAmountIOS;
    private final Variant_NullType_Double introductoryPriceCyclesAndroid;
    private final Variant_NullType_String introductoryPriceIOS;
    private final Variant_NullType_Double introductoryPriceNumberOfPeriodsIOS;
    private final PaymentModeIOS introductoryPricePaymentModeIOS;
    private final Variant_NullType_String introductoryPricePeriodAndroid;
    private final Variant_NullType_String introductoryPriceSubscriptionPeriodIOS;
    private final Variant_NullType_Double introductoryPriceValueAndroid;
    private final Variant_NullType_Boolean isFamilyShareableIOS;
    private final Variant_NullType_String jsonRepresentationIOS;
    private final Variant_NullType_String nameAndroid;
    private final Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_ oneTimePurchaseOfferDetailsAndroid;
    private final Variant_NullType_Double originalPriceAmountMicrosAndroid;
    private final Variant_NullType_String originalPriceAndroid;
    private final IapPlatform platform;
    private final Variant_NullType_Double price;
    private final Variant_NullType_String pricingTermsIOS;
    private final Variant_NullType_String productStatusAndroid;
    private final Variant_NullType_String subscriptionGroupIdIOS;
    private final Variant_NullType_String subscriptionInfoIOS;
    private final Variant_NullType_String subscriptionOfferDetailsAndroid;
    private final Variant_NullType_String subscriptionOffers;
    private final Variant_NullType_String subscriptionPeriodAndroid;
    private final Variant_NullType_Double subscriptionPeriodNumberIOS;
    private final Variant_NullType_String subscriptionPeriodUnitIOS;
    private final String title;
    private final String type;
    private final Variant_NullType_String typeIOS;

    @JvmStatic
    private static final NitroProduct fromCpp(String str, String str2, String str3, Variant_NullType_String variant_NullType_String, String str4, Variant_NullType_String variant_NullType_String2, String str5, String str6, Variant_NullType_Double variant_NullType_Double, IapPlatform iapPlatform, Variant_NullType_String variant_NullType_String3, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7, Variant_NullType_String variant_NullType_String8, Variant_NullType_Double variant_NullType_Double2, Variant_NullType_Double variant_NullType_Double3, PaymentModeIOS paymentModeIOS, Variant_NullType_String variant_NullType_String9, Variant_NullType_String variant_NullType_String10, Variant_NullType_Double variant_NullType_Double4, Variant_NullType_String variant_NullType_String11, Variant_NullType_String variant_NullType_String12, Variant_NullType_String variant_NullType_String13, Variant_NullType_String variant_NullType_String14, Variant_NullType_String variant_NullType_String15, Variant_NullType_Double variant_NullType_Double5, Variant_NullType_Double variant_NullType_Double6, Variant_NullType_String variant_NullType_String16, Variant_NullType_Double variant_NullType_Double7, Variant_NullType_String variant_NullType_String17, Variant_NullType_String variant_NullType_String18, Variant_NullType_String variant_NullType_String19, Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_ variant_NullType_Array_NitroOneTimePurchaseOfferDetail_, Variant_NullType_String variant_NullType_String20) {
        return INSTANCE.fromCpp(str, str2, str3, variant_NullType_String, str4, variant_NullType_String2, str5, str6, variant_NullType_Double, iapPlatform, variant_NullType_String3, variant_NullType_Boolean, variant_NullType_String4, variant_NullType_String5, variant_NullType_String6, variant_NullType_String7, variant_NullType_String8, variant_NullType_Double2, variant_NullType_Double3, paymentModeIOS, variant_NullType_String9, variant_NullType_String10, variant_NullType_Double4, variant_NullType_String11, variant_NullType_String12, variant_NullType_String13, variant_NullType_String14, variant_NullType_String15, variant_NullType_Double5, variant_NullType_Double6, variant_NullType_String16, variant_NullType_Double7, variant_NullType_String17, variant_NullType_String18, variant_NullType_String19, variant_NullType_Array_NitroOneTimePurchaseOfferDetail_, variant_NullType_String20);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final IapPlatform getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Variant_NullType_String getTypeIOS() {
        return this.typeIOS;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Variant_NullType_Boolean getIsFamilyShareableIOS() {
        return this.isFamilyShareableIOS;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Variant_NullType_String getJsonRepresentationIOS() {
        return this.jsonRepresentationIOS;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Variant_NullType_String getPricingTermsIOS() {
        return this.pricingTermsIOS;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Variant_NullType_String getSubscriptionInfoIOS() {
        return this.subscriptionInfoIOS;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Variant_NullType_String getDiscountsIOS() {
        return this.discountsIOS;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Variant_NullType_String getIntroductoryPriceIOS() {
        return this.introductoryPriceIOS;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Variant_NullType_Double getIntroductoryPriceAsAmountIOS() {
        return this.introductoryPriceAsAmountIOS;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Variant_NullType_Double getIntroductoryPriceNumberOfPeriodsIOS() {
        return this.introductoryPriceNumberOfPeriodsIOS;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final PaymentModeIOS getIntroductoryPricePaymentModeIOS() {
        return this.introductoryPricePaymentModeIOS;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Variant_NullType_String getIntroductoryPriceSubscriptionPeriodIOS() {
        return this.introductoryPriceSubscriptionPeriodIOS;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Variant_NullType_String getSubscriptionGroupIdIOS() {
        return this.subscriptionGroupIdIOS;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Variant_NullType_Double getSubscriptionPeriodNumberIOS() {
        return this.subscriptionPeriodNumberIOS;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Variant_NullType_String getSubscriptionPeriodUnitIOS() {
        return this.subscriptionPeriodUnitIOS;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Variant_NullType_String getSubscriptionOffers() {
        return this.subscriptionOffers;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Variant_NullType_String getDiscountOffers() {
        return this.discountOffers;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Variant_NullType_String getNameAndroid() {
        return this.nameAndroid;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Variant_NullType_String getOriginalPriceAndroid() {
        return this.originalPriceAndroid;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Variant_NullType_Double getOriginalPriceAmountMicrosAndroid() {
        return this.originalPriceAmountMicrosAndroid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Variant_NullType_Double getIntroductoryPriceCyclesAndroid() {
        return this.introductoryPriceCyclesAndroid;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Variant_NullType_String getIntroductoryPricePeriodAndroid() {
        return this.introductoryPricePeriodAndroid;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Variant_NullType_Double getIntroductoryPriceValueAndroid() {
        return this.introductoryPriceValueAndroid;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final Variant_NullType_String getSubscriptionPeriodAndroid() {
        return this.subscriptionPeriodAndroid;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Variant_NullType_String getFreeTrialPeriodAndroid() {
        return this.freeTrialPeriodAndroid;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final Variant_NullType_String getSubscriptionOfferDetailsAndroid() {
        return this.subscriptionOfferDetailsAndroid;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_ getOneTimePurchaseOfferDetailsAndroid() {
        return this.oneTimePurchaseOfferDetailsAndroid;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final Variant_NullType_String getProductStatusAndroid() {
        return this.productStatusAndroid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Variant_NullType_String getDebugDescription() {
        return this.debugDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Variant_NullType_String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Variant_NullType_Double getPrice() {
        return this.price;
    }

    public final NitroProduct copy(String id, String title, String description, Variant_NullType_String debugDescription, String type, Variant_NullType_String displayName, String displayPrice, String currency, Variant_NullType_Double price, IapPlatform platform, Variant_NullType_String typeIOS, Variant_NullType_Boolean isFamilyShareableIOS, Variant_NullType_String jsonRepresentationIOS, Variant_NullType_String pricingTermsIOS, Variant_NullType_String subscriptionInfoIOS, Variant_NullType_String discountsIOS, Variant_NullType_String introductoryPriceIOS, Variant_NullType_Double introductoryPriceAsAmountIOS, Variant_NullType_Double introductoryPriceNumberOfPeriodsIOS, PaymentModeIOS introductoryPricePaymentModeIOS, Variant_NullType_String introductoryPriceSubscriptionPeriodIOS, Variant_NullType_String subscriptionGroupIdIOS, Variant_NullType_Double subscriptionPeriodNumberIOS, Variant_NullType_String subscriptionPeriodUnitIOS, Variant_NullType_String subscriptionOffers, Variant_NullType_String discountOffers, Variant_NullType_String nameAndroid, Variant_NullType_String originalPriceAndroid, Variant_NullType_Double originalPriceAmountMicrosAndroid, Variant_NullType_Double introductoryPriceCyclesAndroid, Variant_NullType_String introductoryPricePeriodAndroid, Variant_NullType_Double introductoryPriceValueAndroid, Variant_NullType_String subscriptionPeriodAndroid, Variant_NullType_String freeTrialPeriodAndroid, Variant_NullType_String subscriptionOfferDetailsAndroid, Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_ oneTimePurchaseOfferDetailsAndroid, Variant_NullType_String productStatusAndroid) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(introductoryPricePaymentModeIOS, "introductoryPricePaymentModeIOS");
        return new NitroProduct(id, title, description, debugDescription, type, displayName, displayPrice, currency, price, platform, typeIOS, isFamilyShareableIOS, jsonRepresentationIOS, pricingTermsIOS, subscriptionInfoIOS, discountsIOS, introductoryPriceIOS, introductoryPriceAsAmountIOS, introductoryPriceNumberOfPeriodsIOS, introductoryPricePaymentModeIOS, introductoryPriceSubscriptionPeriodIOS, subscriptionGroupIdIOS, subscriptionPeriodNumberIOS, subscriptionPeriodUnitIOS, subscriptionOffers, discountOffers, nameAndroid, originalPriceAndroid, originalPriceAmountMicrosAndroid, introductoryPriceCyclesAndroid, introductoryPricePeriodAndroid, introductoryPriceValueAndroid, subscriptionPeriodAndroid, freeTrialPeriodAndroid, subscriptionOfferDetailsAndroid, oneTimePurchaseOfferDetailsAndroid, productStatusAndroid);
    }

    public String toString() {
        return "NitroProduct(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", debugDescription=" + this.debugDescription + ", type=" + this.type + ", displayName=" + this.displayName + ", displayPrice=" + this.displayPrice + ", currency=" + this.currency + ", price=" + this.price + ", platform=" + this.platform + ", typeIOS=" + this.typeIOS + ", isFamilyShareableIOS=" + this.isFamilyShareableIOS + ", jsonRepresentationIOS=" + this.jsonRepresentationIOS + ", pricingTermsIOS=" + this.pricingTermsIOS + ", subscriptionInfoIOS=" + this.subscriptionInfoIOS + ", discountsIOS=" + this.discountsIOS + ", introductoryPriceIOS=" + this.introductoryPriceIOS + ", introductoryPriceAsAmountIOS=" + this.introductoryPriceAsAmountIOS + ", introductoryPriceNumberOfPeriodsIOS=" + this.introductoryPriceNumberOfPeriodsIOS + ", introductoryPricePaymentModeIOS=" + this.introductoryPricePaymentModeIOS + ", introductoryPriceSubscriptionPeriodIOS=" + this.introductoryPriceSubscriptionPeriodIOS + ", subscriptionGroupIdIOS=" + this.subscriptionGroupIdIOS + ", subscriptionPeriodNumberIOS=" + this.subscriptionPeriodNumberIOS + ", subscriptionPeriodUnitIOS=" + this.subscriptionPeriodUnitIOS + ", subscriptionOffers=" + this.subscriptionOffers + ", discountOffers=" + this.discountOffers + ", nameAndroid=" + this.nameAndroid + ", originalPriceAndroid=" + this.originalPriceAndroid + ", originalPriceAmountMicrosAndroid=" + this.originalPriceAmountMicrosAndroid + ", introductoryPriceCyclesAndroid=" + this.introductoryPriceCyclesAndroid + ", introductoryPricePeriodAndroid=" + this.introductoryPricePeriodAndroid + ", introductoryPriceValueAndroid=" + this.introductoryPriceValueAndroid + ", subscriptionPeriodAndroid=" + this.subscriptionPeriodAndroid + ", freeTrialPeriodAndroid=" + this.freeTrialPeriodAndroid + ", subscriptionOfferDetailsAndroid=" + this.subscriptionOfferDetailsAndroid + ", oneTimePurchaseOfferDetailsAndroid=" + this.oneTimePurchaseOfferDetailsAndroid + ", productStatusAndroid=" + this.productStatusAndroid + ")";
    }

    public NitroProduct(String id, String title, String description, Variant_NullType_String variant_NullType_String, String type, Variant_NullType_String variant_NullType_String2, String str, String str2, Variant_NullType_Double variant_NullType_Double, IapPlatform platform, Variant_NullType_String variant_NullType_String3, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7, Variant_NullType_String variant_NullType_String8, Variant_NullType_Double variant_NullType_Double2, Variant_NullType_Double variant_NullType_Double3, PaymentModeIOS introductoryPricePaymentModeIOS, Variant_NullType_String variant_NullType_String9, Variant_NullType_String variant_NullType_String10, Variant_NullType_Double variant_NullType_Double4, Variant_NullType_String variant_NullType_String11, Variant_NullType_String variant_NullType_String12, Variant_NullType_String variant_NullType_String13, Variant_NullType_String variant_NullType_String14, Variant_NullType_String variant_NullType_String15, Variant_NullType_Double variant_NullType_Double5, Variant_NullType_Double variant_NullType_Double6, Variant_NullType_String variant_NullType_String16, Variant_NullType_Double variant_NullType_Double7, Variant_NullType_String variant_NullType_String17, Variant_NullType_String variant_NullType_String18, Variant_NullType_String variant_NullType_String19, Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_ variant_NullType_Array_NitroOneTimePurchaseOfferDetail_, Variant_NullType_String variant_NullType_String20) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(introductoryPricePaymentModeIOS, "introductoryPricePaymentModeIOS");
        this.id = id;
        this.title = title;
        this.description = description;
        this.debugDescription = variant_NullType_String;
        this.type = type;
        this.displayName = variant_NullType_String2;
        this.displayPrice = str;
        this.currency = str2;
        this.price = variant_NullType_Double;
        this.platform = platform;
        this.typeIOS = variant_NullType_String3;
        this.isFamilyShareableIOS = variant_NullType_Boolean;
        this.jsonRepresentationIOS = variant_NullType_String4;
        this.pricingTermsIOS = variant_NullType_String5;
        this.subscriptionInfoIOS = variant_NullType_String6;
        this.discountsIOS = variant_NullType_String7;
        this.introductoryPriceIOS = variant_NullType_String8;
        this.introductoryPriceAsAmountIOS = variant_NullType_Double2;
        this.introductoryPriceNumberOfPeriodsIOS = variant_NullType_Double3;
        this.introductoryPricePaymentModeIOS = introductoryPricePaymentModeIOS;
        this.introductoryPriceSubscriptionPeriodIOS = variant_NullType_String9;
        this.subscriptionGroupIdIOS = variant_NullType_String10;
        this.subscriptionPeriodNumberIOS = variant_NullType_Double4;
        this.subscriptionPeriodUnitIOS = variant_NullType_String11;
        this.subscriptionOffers = variant_NullType_String12;
        this.discountOffers = variant_NullType_String13;
        this.nameAndroid = variant_NullType_String14;
        this.originalPriceAndroid = variant_NullType_String15;
        this.originalPriceAmountMicrosAndroid = variant_NullType_Double5;
        this.introductoryPriceCyclesAndroid = variant_NullType_Double6;
        this.introductoryPricePeriodAndroid = variant_NullType_String16;
        this.introductoryPriceValueAndroid = variant_NullType_Double7;
        this.subscriptionPeriodAndroid = variant_NullType_String17;
        this.freeTrialPeriodAndroid = variant_NullType_String18;
        this.subscriptionOfferDetailsAndroid = variant_NullType_String19;
        this.oneTimePurchaseOfferDetailsAndroid = variant_NullType_Array_NitroOneTimePurchaseOfferDetail_;
        this.productStatusAndroid = variant_NullType_String20;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Variant_NullType_String getDebugDescription() {
        return this.debugDescription;
    }

    public final String getType() {
        return this.type;
    }

    public final Variant_NullType_String getDisplayName() {
        return this.displayName;
    }

    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final Variant_NullType_Double getPrice() {
        return this.price;
    }

    public final IapPlatform getPlatform() {
        return this.platform;
    }

    public final Variant_NullType_String getTypeIOS() {
        return this.typeIOS;
    }

    public final Variant_NullType_Boolean isFamilyShareableIOS() {
        return this.isFamilyShareableIOS;
    }

    public final Variant_NullType_String getJsonRepresentationIOS() {
        return this.jsonRepresentationIOS;
    }

    public final Variant_NullType_String getPricingTermsIOS() {
        return this.pricingTermsIOS;
    }

    public final Variant_NullType_String getSubscriptionInfoIOS() {
        return this.subscriptionInfoIOS;
    }

    public final Variant_NullType_String getDiscountsIOS() {
        return this.discountsIOS;
    }

    public final Variant_NullType_String getIntroductoryPriceIOS() {
        return this.introductoryPriceIOS;
    }

    public final Variant_NullType_Double getIntroductoryPriceAsAmountIOS() {
        return this.introductoryPriceAsAmountIOS;
    }

    public final Variant_NullType_Double getIntroductoryPriceNumberOfPeriodsIOS() {
        return this.introductoryPriceNumberOfPeriodsIOS;
    }

    public final PaymentModeIOS getIntroductoryPricePaymentModeIOS() {
        return this.introductoryPricePaymentModeIOS;
    }

    public final Variant_NullType_String getIntroductoryPriceSubscriptionPeriodIOS() {
        return this.introductoryPriceSubscriptionPeriodIOS;
    }

    public final Variant_NullType_String getSubscriptionGroupIdIOS() {
        return this.subscriptionGroupIdIOS;
    }

    public final Variant_NullType_Double getSubscriptionPeriodNumberIOS() {
        return this.subscriptionPeriodNumberIOS;
    }

    public final Variant_NullType_String getSubscriptionPeriodUnitIOS() {
        return this.subscriptionPeriodUnitIOS;
    }

    public final Variant_NullType_String getSubscriptionOffers() {
        return this.subscriptionOffers;
    }

    public final Variant_NullType_String getDiscountOffers() {
        return this.discountOffers;
    }

    public final Variant_NullType_String getNameAndroid() {
        return this.nameAndroid;
    }

    public final Variant_NullType_String getOriginalPriceAndroid() {
        return this.originalPriceAndroid;
    }

    public final Variant_NullType_Double getOriginalPriceAmountMicrosAndroid() {
        return this.originalPriceAmountMicrosAndroid;
    }

    public final Variant_NullType_Double getIntroductoryPriceCyclesAndroid() {
        return this.introductoryPriceCyclesAndroid;
    }

    public final Variant_NullType_String getIntroductoryPricePeriodAndroid() {
        return this.introductoryPricePeriodAndroid;
    }

    public final Variant_NullType_Double getIntroductoryPriceValueAndroid() {
        return this.introductoryPriceValueAndroid;
    }

    public final Variant_NullType_String getSubscriptionPeriodAndroid() {
        return this.subscriptionPeriodAndroid;
    }

    public final Variant_NullType_String getFreeTrialPeriodAndroid() {
        return this.freeTrialPeriodAndroid;
    }

    public final Variant_NullType_String getSubscriptionOfferDetailsAndroid() {
        return this.subscriptionOfferDetailsAndroid;
    }

    public final Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_ getOneTimePurchaseOfferDetailsAndroid() {
        return this.oneTimePurchaseOfferDetailsAndroid;
    }

    public final Variant_NullType_String getProductStatusAndroid() {
        return this.productStatusAndroid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroProduct)) {
            return false;
        }
        NitroProduct nitroProduct = (NitroProduct) other;
        return Objects.deepEquals(this.id, nitroProduct.id) && Objects.deepEquals(this.title, nitroProduct.title) && Objects.deepEquals(this.description, nitroProduct.description) && Objects.deepEquals(this.debugDescription, nitroProduct.debugDescription) && Objects.deepEquals(this.type, nitroProduct.type) && Objects.deepEquals(this.displayName, nitroProduct.displayName) && Objects.deepEquals(this.displayPrice, nitroProduct.displayPrice) && Objects.deepEquals(this.currency, nitroProduct.currency) && Objects.deepEquals(this.price, nitroProduct.price) && Objects.deepEquals(this.platform, nitroProduct.platform) && Objects.deepEquals(this.typeIOS, nitroProduct.typeIOS) && Objects.deepEquals(this.isFamilyShareableIOS, nitroProduct.isFamilyShareableIOS) && Objects.deepEquals(this.jsonRepresentationIOS, nitroProduct.jsonRepresentationIOS) && Objects.deepEquals(this.pricingTermsIOS, nitroProduct.pricingTermsIOS) && Objects.deepEquals(this.subscriptionInfoIOS, nitroProduct.subscriptionInfoIOS) && Objects.deepEquals(this.discountsIOS, nitroProduct.discountsIOS) && Objects.deepEquals(this.introductoryPriceIOS, nitroProduct.introductoryPriceIOS) && Objects.deepEquals(this.introductoryPriceAsAmountIOS, nitroProduct.introductoryPriceAsAmountIOS) && Objects.deepEquals(this.introductoryPriceNumberOfPeriodsIOS, nitroProduct.introductoryPriceNumberOfPeriodsIOS) && Objects.deepEquals(this.introductoryPricePaymentModeIOS, nitroProduct.introductoryPricePaymentModeIOS) && Objects.deepEquals(this.introductoryPriceSubscriptionPeriodIOS, nitroProduct.introductoryPriceSubscriptionPeriodIOS) && Objects.deepEquals(this.subscriptionGroupIdIOS, nitroProduct.subscriptionGroupIdIOS) && Objects.deepEquals(this.subscriptionPeriodNumberIOS, nitroProduct.subscriptionPeriodNumberIOS) && Objects.deepEquals(this.subscriptionPeriodUnitIOS, nitroProduct.subscriptionPeriodUnitIOS) && Objects.deepEquals(this.subscriptionOffers, nitroProduct.subscriptionOffers) && Objects.deepEquals(this.discountOffers, nitroProduct.discountOffers) && Objects.deepEquals(this.nameAndroid, nitroProduct.nameAndroid) && Objects.deepEquals(this.originalPriceAndroid, nitroProduct.originalPriceAndroid) && Objects.deepEquals(this.originalPriceAmountMicrosAndroid, nitroProduct.originalPriceAmountMicrosAndroid) && Objects.deepEquals(this.introductoryPriceCyclesAndroid, nitroProduct.introductoryPriceCyclesAndroid) && Objects.deepEquals(this.introductoryPricePeriodAndroid, nitroProduct.introductoryPricePeriodAndroid) && Objects.deepEquals(this.introductoryPriceValueAndroid, nitroProduct.introductoryPriceValueAndroid) && Objects.deepEquals(this.subscriptionPeriodAndroid, nitroProduct.subscriptionPeriodAndroid) && Objects.deepEquals(this.freeTrialPeriodAndroid, nitroProduct.freeTrialPeriodAndroid) && Objects.deepEquals(this.subscriptionOfferDetailsAndroid, nitroProduct.subscriptionOfferDetailsAndroid) && Objects.deepEquals(this.oneTimePurchaseOfferDetailsAndroid, nitroProduct.oneTimePurchaseOfferDetailsAndroid) && Objects.deepEquals(this.productStatusAndroid, nitroProduct.productStatusAndroid);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.id, this.title, this.description, this.debugDescription, this.type, this.displayName, this.displayPrice, this.currency, this.price, this.platform, this.typeIOS, this.isFamilyShareableIOS, this.jsonRepresentationIOS, this.pricingTermsIOS, this.subscriptionInfoIOS, this.discountsIOS, this.introductoryPriceIOS, this.introductoryPriceAsAmountIOS, this.introductoryPriceNumberOfPeriodsIOS, this.introductoryPricePaymentModeIOS, this.introductoryPriceSubscriptionPeriodIOS, this.subscriptionGroupIdIOS, this.subscriptionPeriodNumberIOS, this.subscriptionPeriodUnitIOS, this.subscriptionOffers, this.discountOffers, this.nameAndroid, this.originalPriceAndroid, this.originalPriceAmountMicrosAndroid, this.introductoryPriceCyclesAndroid, this.introductoryPricePeriodAndroid, this.introductoryPriceValueAndroid, this.subscriptionPeriodAndroid, this.freeTrialPeriodAndroid, this.subscriptionOfferDetailsAndroid, this.oneTimePurchaseOfferDetailsAndroid, this.productStatusAndroid});
    }

    /* JADX INFO: compiled from: NitroProduct.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jî\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u00112\b\u0010#\u001a\u0004\u0018\u00010\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u00112\b\u0010)\u001a\u0004\u0018\u00010\u00112\b\u0010*\u001a\u0004\u0018\u00010\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u00112\b\u0010,\u001a\u0004\u0018\u00010\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u000b2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u00010\u000bH\u0003¨\u00062"}, d2 = {"Lcom/margelo/nitro/iap/NitroProduct$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroProduct;", "id", "", "title", "description", "debugDescription", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "type", "displayName", "displayPrice", FirebaseAnalytics.Param.CURRENCY, FirebaseAnalytics.Param.PRICE, "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "platform", "Lcom/margelo/nitro/iap/IapPlatform;", "typeIOS", "isFamilyShareableIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "jsonRepresentationIOS", "pricingTermsIOS", "subscriptionInfoIOS", "discountsIOS", "introductoryPriceIOS", "introductoryPriceAsAmountIOS", "introductoryPriceNumberOfPeriodsIOS", "introductoryPricePaymentModeIOS", "Lcom/margelo/nitro/iap/PaymentModeIOS;", "introductoryPriceSubscriptionPeriodIOS", "subscriptionGroupIdIOS", "subscriptionPeriodNumberIOS", "subscriptionPeriodUnitIOS", "subscriptionOffers", "discountOffers", "nameAndroid", "originalPriceAndroid", "originalPriceAmountMicrosAndroid", "introductoryPriceCyclesAndroid", "introductoryPricePeriodAndroid", "introductoryPriceValueAndroid", "subscriptionPeriodAndroid", "freeTrialPeriodAndroid", "subscriptionOfferDetailsAndroid", "oneTimePurchaseOfferDetailsAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_;", "productStatusAndroid", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroProduct fromCpp(String id, String title, String description, Variant_NullType_String debugDescription, String type, Variant_NullType_String displayName, String displayPrice, String currency, Variant_NullType_Double price, IapPlatform platform, Variant_NullType_String typeIOS, Variant_NullType_Boolean isFamilyShareableIOS, Variant_NullType_String jsonRepresentationIOS, Variant_NullType_String pricingTermsIOS, Variant_NullType_String subscriptionInfoIOS, Variant_NullType_String discountsIOS, Variant_NullType_String introductoryPriceIOS, Variant_NullType_Double introductoryPriceAsAmountIOS, Variant_NullType_Double introductoryPriceNumberOfPeriodsIOS, PaymentModeIOS introductoryPricePaymentModeIOS, Variant_NullType_String introductoryPriceSubscriptionPeriodIOS, Variant_NullType_String subscriptionGroupIdIOS, Variant_NullType_Double subscriptionPeriodNumberIOS, Variant_NullType_String subscriptionPeriodUnitIOS, Variant_NullType_String subscriptionOffers, Variant_NullType_String discountOffers, Variant_NullType_String nameAndroid, Variant_NullType_String originalPriceAndroid, Variant_NullType_Double originalPriceAmountMicrosAndroid, Variant_NullType_Double introductoryPriceCyclesAndroid, Variant_NullType_String introductoryPricePeriodAndroid, Variant_NullType_Double introductoryPriceValueAndroid, Variant_NullType_String subscriptionPeriodAndroid, Variant_NullType_String freeTrialPeriodAndroid, Variant_NullType_String subscriptionOfferDetailsAndroid, Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_ oneTimePurchaseOfferDetailsAndroid, Variant_NullType_String productStatusAndroid) {
            return new NitroProduct(id, title, description, debugDescription, type, displayName, displayPrice, currency, price, platform, typeIOS, isFamilyShareableIOS, jsonRepresentationIOS, pricingTermsIOS, subscriptionInfoIOS, discountsIOS, introductoryPriceIOS, introductoryPriceAsAmountIOS, introductoryPriceNumberOfPeriodsIOS, introductoryPricePaymentModeIOS, introductoryPriceSubscriptionPeriodIOS, subscriptionGroupIdIOS, subscriptionPeriodNumberIOS, subscriptionPeriodUnitIOS, subscriptionOffers, discountOffers, nameAndroid, originalPriceAndroid, originalPriceAmountMicrosAndroid, introductoryPriceCyclesAndroid, introductoryPricePeriodAndroid, introductoryPriceValueAndroid, subscriptionPeriodAndroid, freeTrialPeriodAndroid, subscriptionOfferDetailsAndroid, oneTimePurchaseOfferDetailsAndroid, productStatusAndroid);
        }
    }
}
