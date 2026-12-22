package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 w2\u00020\u00012\u00020\u0002:\u0001wB¥\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\b\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010%\u001a\u00020\u0004\u0012\b\b\u0002\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u0016\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010U0TH\u0016J\t\u0010V\u001a\u00020\u0004HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010X\u001a\u00020\u0004HÆ\u0003J\u0011\u0010Y\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010[\u001a\u00020\u0004HÆ\u0003J\t\u0010\\\u001a\u00020\u0004HÆ\u0003J\t\u0010]\u001a\u00020\u0004HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010a\u001a\u00020\u0012HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010c\u001a\u00020\u0016HÆ\u0003J\t\u0010d\u001a\u00020\u0004HÆ\u0003J\t\u0010e\u001a\u00020\u0019HÆ\u0003J\u0010\u0010f\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010DJ\u0011\u0010g\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\bHÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010 HÆ\u0003J\u0011\u0010j\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\bHÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010m\u001a\u00020\u0004HÆ\u0003J\t\u0010n\u001a\u00020'HÆ\u0003J\t\u0010o\u001a\u00020)HÆ\u0003JÀ\u0002\u0010p\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)HÆ\u0001¢\u0006\u0002\u0010qJ\u0013\u0010r\u001a\u00020\u00162\b\u0010s\u001a\u0004\u0018\u00010UHÖ\u0003J\t\u0010t\u001a\u00020uHÖ\u0001J\t\u0010v\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010-R$\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010-R\u0014\u0010\f\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010-R\u0014\u0010\r\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010?R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010-R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0096\u0004¢\u0006\n\n\u0002\u0010E\u001a\u0004\bC\u0010DR\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bF\u00103R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010-R\u001e\u0010\u001f\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bH\u00101\u001a\u0004\bI\u0010JR\u0019\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bK\u00103R\u0013\u0010#\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010-R\u0013\u0010$\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\bM\u0010>R\u0014\u0010%\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010-R\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010R¨\u0006x"}, d2 = {"Ldev/hyo/openiap/ProductSubscriptionIOS;", "Ldev/hyo/openiap/ProductCommon;", "Ldev/hyo/openiap/ProductSubscription;", FirebaseAnalytics.Param.CURRENCY, "", "debugDescription", "description", "discountsIOS", "", "Ldev/hyo/openiap/DiscountIOS;", "displayName", "displayNameIOS", "displayPrice", "id", "introductoryPriceAsAmountIOS", "introductoryPriceIOS", "introductoryPriceNumberOfPeriodsIOS", "introductoryPricePaymentModeIOS", "Ldev/hyo/openiap/PaymentModeIOS;", "introductoryPriceSubscriptionPeriodIOS", "Ldev/hyo/openiap/SubscriptionPeriodIOS;", "isFamilyShareableIOS", "", "jsonRepresentationIOS", "platform", "Ldev/hyo/openiap/IapPlatform;", FirebaseAnalytics.Param.PRICE, "", "pricingTermsIOS", "Ldev/hyo/openiap/SubscriptionPricingTermsIOS;", "subscriptionGroupIdIOS", "subscriptionInfoIOS", "Ldev/hyo/openiap/SubscriptionInfoIOS;", "subscriptionOffers", "Ldev/hyo/openiap/SubscriptionOffer;", "subscriptionPeriodNumberIOS", "subscriptionPeriodUnitIOS", "title", "type", "Ldev/hyo/openiap/ProductType;", "typeIOS", "Ldev/hyo/openiap/ProductTypeIOS;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/PaymentModeIOS;Ldev/hyo/openiap/SubscriptionPeriodIOS;ZLjava/lang/String;Ldev/hyo/openiap/IapPlatform;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionInfoIOS;Ljava/util/List;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionPeriodIOS;Ljava/lang/String;Ldev/hyo/openiap/ProductType;Ldev/hyo/openiap/ProductTypeIOS;)V", "getCurrency", "()Ljava/lang/String;", "getDebugDescription", "getDescription", "getDiscountsIOS$annotations", "()V", "getDiscountsIOS", "()Ljava/util/List;", "getDisplayName", "getDisplayNameIOS", "getDisplayPrice", "getId", "getIntroductoryPriceAsAmountIOS", "getIntroductoryPriceIOS", "getIntroductoryPriceNumberOfPeriodsIOS", "getIntroductoryPricePaymentModeIOS", "()Ldev/hyo/openiap/PaymentModeIOS;", "getIntroductoryPriceSubscriptionPeriodIOS", "()Ldev/hyo/openiap/SubscriptionPeriodIOS;", "()Z", "getJsonRepresentationIOS", "getPlatform", "()Ldev/hyo/openiap/IapPlatform;", "getPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPricingTermsIOS", "getSubscriptionGroupIdIOS", "getSubscriptionInfoIOS$annotations", "getSubscriptionInfoIOS", "()Ldev/hyo/openiap/SubscriptionInfoIOS;", "getSubscriptionOffers", "getSubscriptionPeriodNumberIOS", "getSubscriptionPeriodUnitIOS", "getTitle", "getType", "()Ldev/hyo/openiap/ProductType;", "getTypeIOS", "()Ldev/hyo/openiap/ProductTypeIOS;", "toJson", "", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/PaymentModeIOS;Ldev/hyo/openiap/SubscriptionPeriodIOS;ZLjava/lang/String;Ldev/hyo/openiap/IapPlatform;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionInfoIOS;Ljava/util/List;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionPeriodIOS;Ljava/lang/String;Ldev/hyo/openiap/ProductType;Ldev/hyo/openiap/ProductTypeIOS;)Ldev/hyo/openiap/ProductSubscriptionIOS;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductSubscriptionIOS implements ProductCommon, ProductSubscription {
    private final String currency;
    private final String debugDescription;
    private final String description;
    private final List<DiscountIOS> discountsIOS;
    private final String displayName;
    private final String displayNameIOS;
    private final String displayPrice;
    private final String id;
    private final String introductoryPriceAsAmountIOS;
    private final String introductoryPriceIOS;
    private final String introductoryPriceNumberOfPeriodsIOS;
    private final PaymentModeIOS introductoryPricePaymentModeIOS;
    private final SubscriptionPeriodIOS introductoryPriceSubscriptionPeriodIOS;
    private final boolean isFamilyShareableIOS;
    private final String jsonRepresentationIOS;
    private final IapPlatform platform;
    private final Double price;
    private final List<SubscriptionPricingTermsIOS> pricingTermsIOS;
    private final String subscriptionGroupIdIOS;
    private final SubscriptionInfoIOS subscriptionInfoIOS;
    private final List<SubscriptionOffer> subscriptionOffers;
    private final String subscriptionPeriodNumberIOS;
    private final SubscriptionPeriodIOS subscriptionPeriodUnitIOS;
    private final String title;
    private final ProductType type;
    private final ProductTypeIOS typeIOS;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Deprecated(message = "Use subscriptionOffers instead for cross-platform compatibility. Scheduled for removal in OpenIAP 3.0.")
    public static /* synthetic */ void getDiscountsIOS$annotations() {
    }

    @Deprecated(message = "Use subscriptionOffers for offer metadata and subscriptionGroupIdIOS for the App Store subscription group identifier. Scheduled for removal in OpenIAP 3.0.")
    public static /* synthetic */ void getSubscriptionInfoIOS$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIntroductoryPriceIOS() {
        return this.introductoryPriceIOS;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getIntroductoryPriceNumberOfPeriodsIOS() {
        return this.introductoryPriceNumberOfPeriodsIOS;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PaymentModeIOS getIntroductoryPricePaymentModeIOS() {
        return this.introductoryPricePaymentModeIOS;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final SubscriptionPeriodIOS getIntroductoryPriceSubscriptionPeriodIOS() {
        return this.introductoryPriceSubscriptionPeriodIOS;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsFamilyShareableIOS() {
        return this.isFamilyShareableIOS;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getJsonRepresentationIOS() {
        return this.jsonRepresentationIOS;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final IapPlatform getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Double getPrice() {
        return this.price;
    }

    public final List<SubscriptionPricingTermsIOS> component18() {
        return this.pricingTermsIOS;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSubscriptionGroupIdIOS() {
        return this.subscriptionGroupIdIOS;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDebugDescription() {
        return this.debugDescription;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final SubscriptionInfoIOS getSubscriptionInfoIOS() {
        return this.subscriptionInfoIOS;
    }

    public final List<SubscriptionOffer> component21() {
        return this.subscriptionOffers;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getSubscriptionPeriodNumberIOS() {
        return this.subscriptionPeriodNumberIOS;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final SubscriptionPeriodIOS getSubscriptionPeriodUnitIOS() {
        return this.subscriptionPeriodUnitIOS;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final ProductType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final ProductTypeIOS getTypeIOS() {
        return this.typeIOS;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<DiscountIOS> component4() {
        return this.discountsIOS;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayNameIOS() {
        return this.displayNameIOS;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIntroductoryPriceAsAmountIOS() {
        return this.introductoryPriceAsAmountIOS;
    }

    public final ProductSubscriptionIOS copy(String currency, String debugDescription, String description, List<DiscountIOS> discountsIOS, String displayName, String displayNameIOS, String displayPrice, String id, String introductoryPriceAsAmountIOS, String introductoryPriceIOS, String introductoryPriceNumberOfPeriodsIOS, PaymentModeIOS introductoryPricePaymentModeIOS, SubscriptionPeriodIOS introductoryPriceSubscriptionPeriodIOS, boolean isFamilyShareableIOS, String jsonRepresentationIOS, IapPlatform platform, Double price, List<SubscriptionPricingTermsIOS> pricingTermsIOS, String subscriptionGroupIdIOS, SubscriptionInfoIOS subscriptionInfoIOS, List<SubscriptionOffer> subscriptionOffers, String subscriptionPeriodNumberIOS, SubscriptionPeriodIOS subscriptionPeriodUnitIOS, String title, ProductType type, ProductTypeIOS typeIOS) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(displayNameIOS, "displayNameIOS");
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(introductoryPricePaymentModeIOS, "introductoryPricePaymentModeIOS");
        Intrinsics.checkNotNullParameter(jsonRepresentationIOS, "jsonRepresentationIOS");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(typeIOS, "typeIOS");
        return new ProductSubscriptionIOS(currency, debugDescription, description, discountsIOS, displayName, displayNameIOS, displayPrice, id, introductoryPriceAsAmountIOS, introductoryPriceIOS, introductoryPriceNumberOfPeriodsIOS, introductoryPricePaymentModeIOS, introductoryPriceSubscriptionPeriodIOS, isFamilyShareableIOS, jsonRepresentationIOS, platform, price, pricingTermsIOS, subscriptionGroupIdIOS, subscriptionInfoIOS, subscriptionOffers, subscriptionPeriodNumberIOS, subscriptionPeriodUnitIOS, title, type, typeIOS);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductSubscriptionIOS)) {
            return false;
        }
        ProductSubscriptionIOS productSubscriptionIOS = (ProductSubscriptionIOS) other;
        return Intrinsics.areEqual(this.currency, productSubscriptionIOS.currency) && Intrinsics.areEqual(this.debugDescription, productSubscriptionIOS.debugDescription) && Intrinsics.areEqual(this.description, productSubscriptionIOS.description) && Intrinsics.areEqual(this.discountsIOS, productSubscriptionIOS.discountsIOS) && Intrinsics.areEqual(this.displayName, productSubscriptionIOS.displayName) && Intrinsics.areEqual(this.displayNameIOS, productSubscriptionIOS.displayNameIOS) && Intrinsics.areEqual(this.displayPrice, productSubscriptionIOS.displayPrice) && Intrinsics.areEqual(this.id, productSubscriptionIOS.id) && Intrinsics.areEqual(this.introductoryPriceAsAmountIOS, productSubscriptionIOS.introductoryPriceAsAmountIOS) && Intrinsics.areEqual(this.introductoryPriceIOS, productSubscriptionIOS.introductoryPriceIOS) && Intrinsics.areEqual(this.introductoryPriceNumberOfPeriodsIOS, productSubscriptionIOS.introductoryPriceNumberOfPeriodsIOS) && this.introductoryPricePaymentModeIOS == productSubscriptionIOS.introductoryPricePaymentModeIOS && this.introductoryPriceSubscriptionPeriodIOS == productSubscriptionIOS.introductoryPriceSubscriptionPeriodIOS && this.isFamilyShareableIOS == productSubscriptionIOS.isFamilyShareableIOS && Intrinsics.areEqual(this.jsonRepresentationIOS, productSubscriptionIOS.jsonRepresentationIOS) && this.platform == productSubscriptionIOS.platform && Intrinsics.areEqual((Object) this.price, (Object) productSubscriptionIOS.price) && Intrinsics.areEqual(this.pricingTermsIOS, productSubscriptionIOS.pricingTermsIOS) && Intrinsics.areEqual(this.subscriptionGroupIdIOS, productSubscriptionIOS.subscriptionGroupIdIOS) && Intrinsics.areEqual(this.subscriptionInfoIOS, productSubscriptionIOS.subscriptionInfoIOS) && Intrinsics.areEqual(this.subscriptionOffers, productSubscriptionIOS.subscriptionOffers) && Intrinsics.areEqual(this.subscriptionPeriodNumberIOS, productSubscriptionIOS.subscriptionPeriodNumberIOS) && this.subscriptionPeriodUnitIOS == productSubscriptionIOS.subscriptionPeriodUnitIOS && Intrinsics.areEqual(this.title, productSubscriptionIOS.title) && this.type == productSubscriptionIOS.type && this.typeIOS == productSubscriptionIOS.typeIOS;
    }

    public int hashCode() {
        int iHashCode = this.currency.hashCode() * 31;
        String str = this.debugDescription;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.description.hashCode()) * 31;
        List<DiscountIOS> list = this.discountsIOS;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.displayName;
        int iHashCode4 = (((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.displayNameIOS.hashCode()) * 31) + this.displayPrice.hashCode()) * 31) + this.id.hashCode()) * 31;
        String str3 = this.introductoryPriceAsAmountIOS;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.introductoryPriceIOS;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.introductoryPriceNumberOfPeriodsIOS;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.introductoryPricePaymentModeIOS.hashCode()) * 31;
        SubscriptionPeriodIOS subscriptionPeriodIOS = this.introductoryPriceSubscriptionPeriodIOS;
        int iHashCode8 = (((((((iHashCode7 + (subscriptionPeriodIOS == null ? 0 : subscriptionPeriodIOS.hashCode())) * 31) + Boolean.hashCode(this.isFamilyShareableIOS)) * 31) + this.jsonRepresentationIOS.hashCode()) * 31) + this.platform.hashCode()) * 31;
        Double d = this.price;
        int iHashCode9 = (iHashCode8 + (d == null ? 0 : d.hashCode())) * 31;
        List<SubscriptionPricingTermsIOS> list2 = this.pricingTermsIOS;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str6 = this.subscriptionGroupIdIOS;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        SubscriptionInfoIOS subscriptionInfoIOS = this.subscriptionInfoIOS;
        int iHashCode12 = (iHashCode11 + (subscriptionInfoIOS == null ? 0 : subscriptionInfoIOS.hashCode())) * 31;
        List<SubscriptionOffer> list3 = this.subscriptionOffers;
        int iHashCode13 = (iHashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str7 = this.subscriptionPeriodNumberIOS;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        SubscriptionPeriodIOS subscriptionPeriodIOS2 = this.subscriptionPeriodUnitIOS;
        return ((((((iHashCode14 + (subscriptionPeriodIOS2 != null ? subscriptionPeriodIOS2.hashCode() : 0)) * 31) + this.title.hashCode()) * 31) + this.type.hashCode()) * 31) + this.typeIOS.hashCode();
    }

    public String toString() {
        return "ProductSubscriptionIOS(currency=" + this.currency + ", debugDescription=" + this.debugDescription + ", description=" + this.description + ", discountsIOS=" + this.discountsIOS + ", displayName=" + this.displayName + ", displayNameIOS=" + this.displayNameIOS + ", displayPrice=" + this.displayPrice + ", id=" + this.id + ", introductoryPriceAsAmountIOS=" + this.introductoryPriceAsAmountIOS + ", introductoryPriceIOS=" + this.introductoryPriceIOS + ", introductoryPriceNumberOfPeriodsIOS=" + this.introductoryPriceNumberOfPeriodsIOS + ", introductoryPricePaymentModeIOS=" + this.introductoryPricePaymentModeIOS + ", introductoryPriceSubscriptionPeriodIOS=" + this.introductoryPriceSubscriptionPeriodIOS + ", isFamilyShareableIOS=" + this.isFamilyShareableIOS + ", jsonRepresentationIOS=" + this.jsonRepresentationIOS + ", platform=" + this.platform + ", price=" + this.price + ", pricingTermsIOS=" + this.pricingTermsIOS + ", subscriptionGroupIdIOS=" + this.subscriptionGroupIdIOS + ", subscriptionInfoIOS=" + this.subscriptionInfoIOS + ", subscriptionOffers=" + this.subscriptionOffers + ", subscriptionPeriodNumberIOS=" + this.subscriptionPeriodNumberIOS + ", subscriptionPeriodUnitIOS=" + this.subscriptionPeriodUnitIOS + ", title=" + this.title + ", type=" + this.type + ", typeIOS=" + this.typeIOS + ")";
    }

    public ProductSubscriptionIOS(String currency, String str, String description, List<DiscountIOS> list, String str2, String displayNameIOS, String displayPrice, String id, String str3, String str4, String str5, PaymentModeIOS introductoryPricePaymentModeIOS, SubscriptionPeriodIOS subscriptionPeriodIOS, boolean z, String jsonRepresentationIOS, IapPlatform platform, Double d, List<SubscriptionPricingTermsIOS> list2, String str6, SubscriptionInfoIOS subscriptionInfoIOS, List<SubscriptionOffer> list3, String str7, SubscriptionPeriodIOS subscriptionPeriodIOS2, String title, ProductType type, ProductTypeIOS typeIOS) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(displayNameIOS, "displayNameIOS");
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(introductoryPricePaymentModeIOS, "introductoryPricePaymentModeIOS");
        Intrinsics.checkNotNullParameter(jsonRepresentationIOS, "jsonRepresentationIOS");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(typeIOS, "typeIOS");
        this.currency = currency;
        this.debugDescription = str;
        this.description = description;
        this.discountsIOS = list;
        this.displayName = str2;
        this.displayNameIOS = displayNameIOS;
        this.displayPrice = displayPrice;
        this.id = id;
        this.introductoryPriceAsAmountIOS = str3;
        this.introductoryPriceIOS = str4;
        this.introductoryPriceNumberOfPeriodsIOS = str5;
        this.introductoryPricePaymentModeIOS = introductoryPricePaymentModeIOS;
        this.introductoryPriceSubscriptionPeriodIOS = subscriptionPeriodIOS;
        this.isFamilyShareableIOS = z;
        this.jsonRepresentationIOS = jsonRepresentationIOS;
        this.platform = platform;
        this.price = d;
        this.pricingTermsIOS = list2;
        this.subscriptionGroupIdIOS = str6;
        this.subscriptionInfoIOS = subscriptionInfoIOS;
        this.subscriptionOffers = list3;
        this.subscriptionPeriodNumberIOS = str7;
        this.subscriptionPeriodUnitIOS = subscriptionPeriodIOS2;
        this.title = title;
        this.type = type;
        this.typeIOS = typeIOS;
    }

    @Override // dev.hyo.openiap.ProductCommon
    public String getCurrency() {
        return this.currency;
    }

    @Override // dev.hyo.openiap.ProductCommon
    public String getDebugDescription() {
        return this.debugDescription;
    }

    @Override // dev.hyo.openiap.ProductCommon
    public String getDescription() {
        return this.description;
    }

    public final List<DiscountIOS> getDiscountsIOS() {
        return this.discountsIOS;
    }

    @Override // dev.hyo.openiap.ProductCommon
    public String getDisplayName() {
        return this.displayName;
    }

    public final String getDisplayNameIOS() {
        return this.displayNameIOS;
    }

    @Override // dev.hyo.openiap.ProductCommon
    public String getDisplayPrice() {
        return this.displayPrice;
    }

    @Override // dev.hyo.openiap.ProductCommon
    public String getId() {
        return this.id;
    }

    public final String getIntroductoryPriceAsAmountIOS() {
        return this.introductoryPriceAsAmountIOS;
    }

    public final String getIntroductoryPriceIOS() {
        return this.introductoryPriceIOS;
    }

    public final String getIntroductoryPriceNumberOfPeriodsIOS() {
        return this.introductoryPriceNumberOfPeriodsIOS;
    }

    public final PaymentModeIOS getIntroductoryPricePaymentModeIOS() {
        return this.introductoryPricePaymentModeIOS;
    }

    public final SubscriptionPeriodIOS getIntroductoryPriceSubscriptionPeriodIOS() {
        return this.introductoryPriceSubscriptionPeriodIOS;
    }

    public final boolean isFamilyShareableIOS() {
        return this.isFamilyShareableIOS;
    }

    public final String getJsonRepresentationIOS() {
        return this.jsonRepresentationIOS;
    }

    public /* synthetic */ ProductSubscriptionIOS(String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, String str8, String str9, String str10, PaymentModeIOS paymentModeIOS, SubscriptionPeriodIOS subscriptionPeriodIOS, boolean z, String str11, IapPlatform iapPlatform, Double d, List list2, String str12, SubscriptionInfoIOS subscriptionInfoIOS, List list3, String str13, SubscriptionPeriodIOS subscriptionPeriodIOS2, String str14, ProductType productType, ProductTypeIOS productTypeIOS, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : str4, str5, str6, str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, paymentModeIOS, (i & 4096) != 0 ? null : subscriptionPeriodIOS, z, str11, (32768 & i) != 0 ? IapPlatform.Ios : iapPlatform, (65536 & i) != 0 ? null : d, (131072 & i) != 0 ? null : list2, (262144 & i) != 0 ? null : str12, (524288 & i) != 0 ? null : subscriptionInfoIOS, (1048576 & i) != 0 ? null : list3, (2097152 & i) != 0 ? null : str13, (4194304 & i) != 0 ? null : subscriptionPeriodIOS2, str14, (i & 16777216) != 0 ? ProductType.Subs : productType, productTypeIOS);
    }

    @Override // dev.hyo.openiap.ProductCommon
    public IapPlatform getPlatform() {
        return this.platform;
    }

    @Override // dev.hyo.openiap.ProductCommon
    public Double getPrice() {
        return this.price;
    }

    public final List<SubscriptionPricingTermsIOS> getPricingTermsIOS() {
        return this.pricingTermsIOS;
    }

    public final String getSubscriptionGroupIdIOS() {
        return this.subscriptionGroupIdIOS;
    }

    public final SubscriptionInfoIOS getSubscriptionInfoIOS() {
        return this.subscriptionInfoIOS;
    }

    public final List<SubscriptionOffer> getSubscriptionOffers() {
        return this.subscriptionOffers;
    }

    public final String getSubscriptionPeriodNumberIOS() {
        return this.subscriptionPeriodNumberIOS;
    }

    public final SubscriptionPeriodIOS getSubscriptionPeriodUnitIOS() {
        return this.subscriptionPeriodUnitIOS;
    }

    @Override // dev.hyo.openiap.ProductCommon
    public String getTitle() {
        return this.title;
    }

    @Override // dev.hyo.openiap.ProductCommon
    public ProductType getType() {
        return this.type;
    }

    public final ProductTypeIOS getTypeIOS() {
        return this.typeIOS;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/ProductSubscriptionIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/ProductSubscriptionIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductSubscriptionIOS fromJson(Map<String, ? extends Object> json) {
            ArrayList arrayList;
            PaymentModeIOS paymentModeIOSFromJson;
            IapPlatform iapPlatformFromJson;
            ArrayList arrayList2;
            String str;
            ArrayList arrayList3;
            ProductType productTypeFromJson;
            ProductTypeIOS productTypeIOSFromJson;
            SubscriptionOffer subscriptionOfferFromJson;
            SubscriptionPricingTermsIOS subscriptionPricingTermsIOSFromJson;
            DiscountIOS discountIOSFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get(FirebaseAnalytics.Param.CURRENCY);
            String str2 = obj instanceof String ? (String) obj : null;
            String str3 = "";
            String str4 = str2 == null ? "" : str2;
            Object obj2 = json.get("debugDescription");
            String str5 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = json.get("description");
            String str6 = obj3 instanceof String ? (String) obj3 : null;
            String str7 = str6 == null ? "" : str6;
            Object obj4 = json.get("discountsIOS");
            List list = obj4 instanceof List ? (List) obj4 : null;
            if (list != null) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj5 : list) {
                    Map<String, ? extends Object> map = obj5 instanceof Map ? (Map) obj5 : null;
                    if (map == null || (discountIOSFromJson = DiscountIOS.INSTANCE.fromJson(map)) == null) {
                        throw new IllegalArgumentException("Missing required object for DiscountIOS");
                    }
                    if (discountIOSFromJson != null) {
                        arrayList4.add(discountIOSFromJson);
                    }
                }
                arrayList = arrayList4;
            } else {
                arrayList = null;
            }
            Object obj6 = json.get("displayName");
            String str8 = obj6 instanceof String ? (String) obj6 : null;
            Object obj7 = json.get("displayNameIOS");
            String str9 = obj7 instanceof String ? (String) obj7 : null;
            String str10 = str9 == null ? "" : str9;
            Object obj8 = json.get("displayPrice");
            String str11 = obj8 instanceof String ? (String) obj8 : null;
            String str12 = str11 == null ? "" : str11;
            Object obj9 = json.get("id");
            String str13 = obj9 instanceof String ? (String) obj9 : null;
            String str14 = str13 == null ? "" : str13;
            Object obj10 = json.get("introductoryPriceAsAmountIOS");
            String str15 = obj10 instanceof String ? (String) obj10 : null;
            Object obj11 = json.get("introductoryPriceIOS");
            String str16 = obj11 instanceof String ? (String) obj11 : null;
            Object obj12 = json.get("introductoryPriceNumberOfPeriodsIOS");
            String str17 = obj12 instanceof String ? (String) obj12 : null;
            Object obj13 = json.get("introductoryPricePaymentModeIOS");
            String str18 = obj13 instanceof String ? (String) obj13 : null;
            if (str18 == null || (paymentModeIOSFromJson = PaymentModeIOS.INSTANCE.fromJson(str18)) == null) {
                paymentModeIOSFromJson = PaymentModeIOS.Empty;
            }
            PaymentModeIOS paymentModeIOS = paymentModeIOSFromJson;
            Object obj14 = json.get("introductoryPriceSubscriptionPeriodIOS");
            String str19 = obj14 instanceof String ? (String) obj14 : null;
            SubscriptionPeriodIOS subscriptionPeriodIOSFromJson = str19 != null ? SubscriptionPeriodIOS.INSTANCE.fromJson(str19) : null;
            Object obj15 = json.get("isFamilyShareableIOS");
            Boolean bool = obj15 instanceof Boolean ? (Boolean) obj15 : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Object obj16 = json.get("jsonRepresentationIOS");
            String str20 = obj16 instanceof String ? (String) obj16 : null;
            String str21 = str20 == null ? "" : str20;
            Object obj17 = json.get("platform");
            String str22 = obj17 instanceof String ? (String) obj17 : null;
            if (str22 == null || (iapPlatformFromJson = IapPlatform.INSTANCE.fromJson(str22)) == null) {
                iapPlatformFromJson = IapPlatform.Ios;
            }
            IapPlatform iapPlatform = iapPlatformFromJson;
            Object obj18 = json.get(FirebaseAnalytics.Param.PRICE);
            Number number = obj18 instanceof Number ? (Number) obj18 : null;
            Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
            Object obj19 = json.get("pricingTermsIOS");
            List list2 = obj19 instanceof List ? (List) obj19 : null;
            if (list2 != null) {
                ArrayList arrayList5 = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Iterator it2 = it;
                    Map<String, ? extends Object> map2 = next instanceof Map ? (Map) next : null;
                    if (map2 == null || (subscriptionPricingTermsIOSFromJson = SubscriptionPricingTermsIOS.INSTANCE.fromJson(map2)) == null) {
                        throw new IllegalArgumentException("Missing required object for SubscriptionPricingTermsIOS");
                    }
                    if (subscriptionPricingTermsIOSFromJson != null) {
                        arrayList5.add(subscriptionPricingTermsIOSFromJson);
                    }
                    it = it2;
                }
                arrayList2 = arrayList5;
            } else {
                arrayList2 = null;
            }
            Object obj20 = json.get("subscriptionGroupIdIOS");
            String str23 = obj20 instanceof String ? (String) obj20 : null;
            Object obj21 = json.get("subscriptionInfoIOS");
            Map<String, ? extends Object> map3 = obj21 instanceof Map ? (Map) obj21 : null;
            SubscriptionInfoIOS subscriptionInfoIOSFromJson = map3 != null ? SubscriptionInfoIOS.INSTANCE.fromJson(map3) : null;
            Object obj22 = json.get("subscriptionOffers");
            List list3 = obj22 instanceof List ? (List) obj22 : null;
            if (list3 != null) {
                ArrayList arrayList6 = new ArrayList();
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    String str24 = str3;
                    Object next2 = it3.next();
                    Iterator it4 = it3;
                    Map<String, ? extends Object> map4 = next2 instanceof Map ? (Map) next2 : null;
                    if (map4 == null || (subscriptionOfferFromJson = SubscriptionOffer.INSTANCE.fromJson(map4)) == null) {
                        throw new IllegalArgumentException("Missing required object for SubscriptionOffer");
                    }
                    if (subscriptionOfferFromJson != null) {
                        arrayList6.add(subscriptionOfferFromJson);
                    }
                    str3 = str24;
                    it3 = it4;
                }
                str = str3;
                arrayList3 = arrayList6;
            } else {
                str = "";
                arrayList3 = null;
            }
            Object obj23 = json.get("subscriptionPeriodNumberIOS");
            String str25 = obj23 instanceof String ? (String) obj23 : null;
            Object obj24 = json.get("subscriptionPeriodUnitIOS");
            String str26 = obj24 instanceof String ? (String) obj24 : null;
            SubscriptionPeriodIOS subscriptionPeriodIOSFromJson2 = str26 != null ? SubscriptionPeriodIOS.INSTANCE.fromJson(str26) : null;
            Object obj25 = json.get("title");
            String str27 = obj25 instanceof String ? (String) obj25 : null;
            String str28 = str27 == null ? str : str27;
            Object obj26 = json.get("type");
            String str29 = obj26 instanceof String ? (String) obj26 : null;
            if (str29 == null || (productTypeFromJson = ProductType.INSTANCE.fromJson(str29)) == null) {
                productTypeFromJson = ProductType.InApp;
            }
            ProductType productType = productTypeFromJson;
            Object obj27 = json.get("typeIOS");
            String str30 = obj27 instanceof String ? (String) obj27 : null;
            if (str30 == null || (productTypeIOSFromJson = ProductTypeIOS.INSTANCE.fromJson(str30)) == null) {
                productTypeIOSFromJson = ProductTypeIOS.Consumable;
            }
            return new ProductSubscriptionIOS(str4, str5, str7, arrayList, str8, str10, str12, str14, str15, str16, str17, paymentModeIOS, subscriptionPeriodIOSFromJson, zBooleanValue, str21, iapPlatform, dValueOf, arrayList2, str23, subscriptionInfoIOSFromJson, arrayList3, str25, subscriptionPeriodIOSFromJson2, str28, productType, productTypeIOSFromJson);
        }
    }

    @Override // dev.hyo.openiap.ProductSubscription
    public Map<String, Object> toJson() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Pair[] pairArr = new Pair[27];
        pairArr[0] = TuplesKt.to("__typename", "ProductSubscriptionIOS");
        pairArr[1] = TuplesKt.to(FirebaseAnalytics.Param.CURRENCY, getCurrency());
        pairArr[2] = TuplesKt.to("debugDescription", getDebugDescription());
        pairArr[3] = TuplesKt.to("description", getDescription());
        List<DiscountIOS> list = this.discountsIOS;
        if (list != null) {
            List<DiscountIOS> list2 = list;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList4.add(((DiscountIOS) it.next()).toJson());
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        pairArr[4] = TuplesKt.to("discountsIOS", arrayList);
        pairArr[5] = TuplesKt.to("displayName", getDisplayName());
        pairArr[6] = TuplesKt.to("displayNameIOS", this.displayNameIOS);
        pairArr[7] = TuplesKt.to("displayPrice", getDisplayPrice());
        pairArr[8] = TuplesKt.to("id", getId());
        pairArr[9] = TuplesKt.to("introductoryPriceAsAmountIOS", this.introductoryPriceAsAmountIOS);
        pairArr[10] = TuplesKt.to("introductoryPriceIOS", this.introductoryPriceIOS);
        pairArr[11] = TuplesKt.to("introductoryPriceNumberOfPeriodsIOS", this.introductoryPriceNumberOfPeriodsIOS);
        pairArr[12] = TuplesKt.to("introductoryPricePaymentModeIOS", this.introductoryPricePaymentModeIOS.toJson());
        SubscriptionPeriodIOS subscriptionPeriodIOS = this.introductoryPriceSubscriptionPeriodIOS;
        pairArr[13] = TuplesKt.to("introductoryPriceSubscriptionPeriodIOS", subscriptionPeriodIOS != null ? subscriptionPeriodIOS.toJson() : null);
        pairArr[14] = TuplesKt.to("isFamilyShareableIOS", Boolean.valueOf(this.isFamilyShareableIOS));
        pairArr[15] = TuplesKt.to("jsonRepresentationIOS", this.jsonRepresentationIOS);
        pairArr[16] = TuplesKt.to("platform", getPlatform().toJson());
        pairArr[17] = TuplesKt.to(FirebaseAnalytics.Param.PRICE, getPrice());
        List<SubscriptionPricingTermsIOS> list3 = this.pricingTermsIOS;
        if (list3 != null) {
            List<SubscriptionPricingTermsIOS> list4 = list3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(((SubscriptionPricingTermsIOS) it2.next()).toJson());
            }
            arrayList2 = arrayList5;
        } else {
            arrayList2 = null;
        }
        pairArr[18] = TuplesKt.to("pricingTermsIOS", arrayList2);
        pairArr[19] = TuplesKt.to("subscriptionGroupIdIOS", this.subscriptionGroupIdIOS);
        SubscriptionInfoIOS subscriptionInfoIOS = this.subscriptionInfoIOS;
        pairArr[20] = TuplesKt.to("subscriptionInfoIOS", subscriptionInfoIOS != null ? subscriptionInfoIOS.toJson() : null);
        List<SubscriptionOffer> list5 = this.subscriptionOffers;
        if (list5 != null) {
            List<SubscriptionOffer> list6 = list5;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            Iterator<T> it3 = list6.iterator();
            while (it3.hasNext()) {
                arrayList6.add(((SubscriptionOffer) it3.next()).toJson());
            }
            arrayList3 = arrayList6;
        } else {
            arrayList3 = null;
        }
        pairArr[21] = TuplesKt.to("subscriptionOffers", arrayList3);
        pairArr[22] = TuplesKt.to("subscriptionPeriodNumberIOS", this.subscriptionPeriodNumberIOS);
        SubscriptionPeriodIOS subscriptionPeriodIOS2 = this.subscriptionPeriodUnitIOS;
        pairArr[23] = TuplesKt.to("subscriptionPeriodUnitIOS", subscriptionPeriodIOS2 != null ? subscriptionPeriodIOS2.toJson() : null);
        pairArr[24] = TuplesKt.to("title", getTitle());
        pairArr[25] = TuplesKt.to("type", getType().toJson());
        pairArr[26] = TuplesKt.to("typeIOS", this.typeIOS.toJson());
        return MapsKt.mapOf(pairArr);
    }
}
