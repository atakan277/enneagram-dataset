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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 V2\u00020\u00012\u00020\u0002:\u0001VB·\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010=0<H\u0016J\t\u0010>\u001a\u00020\u0004HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010@\u001a\u00020\u0004HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010B\u001a\u00020\u0004HÆ\u0003J\t\u0010C\u001a\u00020\u0004HÆ\u0003J\t\u0010D\u001a\u00020\u0004HÆ\u0003J\t\u0010E\u001a\u00020\fHÆ\u0003J\t\u0010F\u001a\u00020\u0004HÆ\u0003J\t\u0010G\u001a\u00020\u000fHÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010-J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0011\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013HÆ\u0003J\t\u0010L\u001a\u00020\u0004HÆ\u0003J\t\u0010M\u001a\u00020\u001bHÆ\u0003J\t\u0010N\u001a\u00020\u001dHÆ\u0003JÐ\u0001\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dHÆ\u0001¢\u0006\u0002\u0010PJ\u0013\u0010Q\u001a\u00020\f2\b\u0010R\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010S\u001a\u00020THÖ\u0001J\t\u0010U\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0014\u0010\t\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0014\u0010\n\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010(R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u00100R\u0014\u0010\u0019\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:¨\u0006W"}, d2 = {"Ldev/hyo/openiap/ProductIOS;", "Ldev/hyo/openiap/ProductCommon;", "Ldev/hyo/openiap/Product;", FirebaseAnalytics.Param.CURRENCY, "", "debugDescription", "description", "displayName", "displayNameIOS", "displayPrice", "id", "isFamilyShareableIOS", "", "jsonRepresentationIOS", "platform", "Ldev/hyo/openiap/IapPlatform;", FirebaseAnalytics.Param.PRICE, "", "pricingTermsIOS", "", "Ldev/hyo/openiap/SubscriptionPricingTermsIOS;", "subscriptionInfoIOS", "Ldev/hyo/openiap/SubscriptionInfoIOS;", "subscriptionOffers", "Ldev/hyo/openiap/SubscriptionOffer;", "title", "type", "Ldev/hyo/openiap/ProductType;", "typeIOS", "Ldev/hyo/openiap/ProductTypeIOS;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ldev/hyo/openiap/IapPlatform;Ljava/lang/Double;Ljava/util/List;Ldev/hyo/openiap/SubscriptionInfoIOS;Ljava/util/List;Ljava/lang/String;Ldev/hyo/openiap/ProductType;Ldev/hyo/openiap/ProductTypeIOS;)V", "getCurrency", "()Ljava/lang/String;", "getDebugDescription", "getDescription", "getDisplayName", "getDisplayNameIOS", "getDisplayPrice", "getId", "()Z", "getJsonRepresentationIOS", "getPlatform", "()Ldev/hyo/openiap/IapPlatform;", "getPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPricingTermsIOS", "()Ljava/util/List;", "getSubscriptionInfoIOS$annotations", "()V", "getSubscriptionInfoIOS", "()Ldev/hyo/openiap/SubscriptionInfoIOS;", "getSubscriptionOffers", "getTitle", "getType", "()Ldev/hyo/openiap/ProductType;", "getTypeIOS", "()Ldev/hyo/openiap/ProductTypeIOS;", "toJson", "", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ldev/hyo/openiap/IapPlatform;Ljava/lang/Double;Ljava/util/List;Ldev/hyo/openiap/SubscriptionInfoIOS;Ljava/util/List;Ljava/lang/String;Ldev/hyo/openiap/ProductType;Ldev/hyo/openiap/ProductTypeIOS;)Ldev/hyo/openiap/ProductIOS;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductIOS implements ProductCommon, Product {
    private final String currency;
    private final String debugDescription;
    private final String description;
    private final String displayName;
    private final String displayNameIOS;
    private final String displayPrice;
    private final String id;
    private final boolean isFamilyShareableIOS;
    private final String jsonRepresentationIOS;
    private final IapPlatform platform;
    private final Double price;
    private final List<SubscriptionPricingTermsIOS> pricingTermsIOS;
    private final SubscriptionInfoIOS subscriptionInfoIOS;
    private final List<SubscriptionOffer> subscriptionOffers;
    private final String title;
    private final ProductType type;
    private final ProductTypeIOS typeIOS;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Deprecated(message = "Use subscriptionOffers instead for cross-platform compatibility. Scheduled for removal in OpenIAP 3.0.")
    public static /* synthetic */ void getSubscriptionInfoIOS$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final IapPlatform getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getPrice() {
        return this.price;
    }

    public final List<SubscriptionPricingTermsIOS> component12() {
        return this.pricingTermsIOS;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final SubscriptionInfoIOS getSubscriptionInfoIOS() {
        return this.subscriptionInfoIOS;
    }

    public final List<SubscriptionOffer> component14() {
        return this.subscriptionOffers;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final ProductType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ProductTypeIOS getTypeIOS() {
        return this.typeIOS;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDebugDescription() {
        return this.debugDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayNameIOS() {
        return this.displayNameIOS;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsFamilyShareableIOS() {
        return this.isFamilyShareableIOS;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getJsonRepresentationIOS() {
        return this.jsonRepresentationIOS;
    }

    public final ProductIOS copy(String currency, String debugDescription, String description, String displayName, String displayNameIOS, String displayPrice, String id, boolean isFamilyShareableIOS, String jsonRepresentationIOS, IapPlatform platform, Double price, List<SubscriptionPricingTermsIOS> pricingTermsIOS, SubscriptionInfoIOS subscriptionInfoIOS, List<SubscriptionOffer> subscriptionOffers, String title, ProductType type, ProductTypeIOS typeIOS) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(displayNameIOS, "displayNameIOS");
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(jsonRepresentationIOS, "jsonRepresentationIOS");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(typeIOS, "typeIOS");
        return new ProductIOS(currency, debugDescription, description, displayName, displayNameIOS, displayPrice, id, isFamilyShareableIOS, jsonRepresentationIOS, platform, price, pricingTermsIOS, subscriptionInfoIOS, subscriptionOffers, title, type, typeIOS);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductIOS)) {
            return false;
        }
        ProductIOS productIOS = (ProductIOS) other;
        return Intrinsics.areEqual(this.currency, productIOS.currency) && Intrinsics.areEqual(this.debugDescription, productIOS.debugDescription) && Intrinsics.areEqual(this.description, productIOS.description) && Intrinsics.areEqual(this.displayName, productIOS.displayName) && Intrinsics.areEqual(this.displayNameIOS, productIOS.displayNameIOS) && Intrinsics.areEqual(this.displayPrice, productIOS.displayPrice) && Intrinsics.areEqual(this.id, productIOS.id) && this.isFamilyShareableIOS == productIOS.isFamilyShareableIOS && Intrinsics.areEqual(this.jsonRepresentationIOS, productIOS.jsonRepresentationIOS) && this.platform == productIOS.platform && Intrinsics.areEqual((Object) this.price, (Object) productIOS.price) && Intrinsics.areEqual(this.pricingTermsIOS, productIOS.pricingTermsIOS) && Intrinsics.areEqual(this.subscriptionInfoIOS, productIOS.subscriptionInfoIOS) && Intrinsics.areEqual(this.subscriptionOffers, productIOS.subscriptionOffers) && Intrinsics.areEqual(this.title, productIOS.title) && this.type == productIOS.type && this.typeIOS == productIOS.typeIOS;
    }

    public int hashCode() {
        int iHashCode = this.currency.hashCode() * 31;
        String str = this.debugDescription;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.description.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode3 = (((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.displayNameIOS.hashCode()) * 31) + this.displayPrice.hashCode()) * 31) + this.id.hashCode()) * 31) + Boolean.hashCode(this.isFamilyShareableIOS)) * 31) + this.jsonRepresentationIOS.hashCode()) * 31) + this.platform.hashCode()) * 31;
        Double d = this.price;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        List<SubscriptionPricingTermsIOS> list = this.pricingTermsIOS;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        SubscriptionInfoIOS subscriptionInfoIOS = this.subscriptionInfoIOS;
        int iHashCode6 = (iHashCode5 + (subscriptionInfoIOS == null ? 0 : subscriptionInfoIOS.hashCode())) * 31;
        List<SubscriptionOffer> list2 = this.subscriptionOffers;
        return ((((((iHashCode6 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.title.hashCode()) * 31) + this.type.hashCode()) * 31) + this.typeIOS.hashCode();
    }

    public String toString() {
        return "ProductIOS(currency=" + this.currency + ", debugDescription=" + this.debugDescription + ", description=" + this.description + ", displayName=" + this.displayName + ", displayNameIOS=" + this.displayNameIOS + ", displayPrice=" + this.displayPrice + ", id=" + this.id + ", isFamilyShareableIOS=" + this.isFamilyShareableIOS + ", jsonRepresentationIOS=" + this.jsonRepresentationIOS + ", platform=" + this.platform + ", price=" + this.price + ", pricingTermsIOS=" + this.pricingTermsIOS + ", subscriptionInfoIOS=" + this.subscriptionInfoIOS + ", subscriptionOffers=" + this.subscriptionOffers + ", title=" + this.title + ", type=" + this.type + ", typeIOS=" + this.typeIOS + ")";
    }

    public ProductIOS(String currency, String str, String description, String str2, String displayNameIOS, String displayPrice, String id, boolean z, String jsonRepresentationIOS, IapPlatform platform, Double d, List<SubscriptionPricingTermsIOS> list, SubscriptionInfoIOS subscriptionInfoIOS, List<SubscriptionOffer> list2, String title, ProductType type, ProductTypeIOS typeIOS) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(displayNameIOS, "displayNameIOS");
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(jsonRepresentationIOS, "jsonRepresentationIOS");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(typeIOS, "typeIOS");
        this.currency = currency;
        this.debugDescription = str;
        this.description = description;
        this.displayName = str2;
        this.displayNameIOS = displayNameIOS;
        this.displayPrice = displayPrice;
        this.id = id;
        this.isFamilyShareableIOS = z;
        this.jsonRepresentationIOS = jsonRepresentationIOS;
        this.platform = platform;
        this.price = d;
        this.pricingTermsIOS = list;
        this.subscriptionInfoIOS = subscriptionInfoIOS;
        this.subscriptionOffers = list2;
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

    public final boolean isFamilyShareableIOS() {
        return this.isFamilyShareableIOS;
    }

    public final String getJsonRepresentationIOS() {
        return this.jsonRepresentationIOS;
    }

    public /* synthetic */ ProductIOS(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, IapPlatform iapPlatform, Double d, List list, SubscriptionInfoIOS subscriptionInfoIOS, List list2, String str9, ProductType productType, ProductTypeIOS productTypeIOS, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? null : str4, str5, str6, str7, z, str8, (i & 512) != 0 ? IapPlatform.Ios : iapPlatform, (i & 1024) != 0 ? null : d, (i & 2048) != 0 ? null : list, (i & 4096) != 0 ? null : subscriptionInfoIOS, (i & 8192) != 0 ? null : list2, str9, (i & 32768) != 0 ? ProductType.InApp : productType, productTypeIOS);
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

    public final SubscriptionInfoIOS getSubscriptionInfoIOS() {
        return this.subscriptionInfoIOS;
    }

    public final List<SubscriptionOffer> getSubscriptionOffers() {
        return this.subscriptionOffers;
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
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/ProductIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/ProductIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductIOS fromJson(Map<String, ? extends Object> json) {
            IapPlatform iapPlatformFromJson;
            ArrayList arrayList;
            String str;
            ArrayList arrayList2;
            ProductType productTypeFromJson;
            ProductTypeIOS productTypeIOSFromJson;
            SubscriptionOffer subscriptionOfferFromJson;
            SubscriptionPricingTermsIOS subscriptionPricingTermsIOSFromJson;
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
            Object obj4 = json.get("displayName");
            String str8 = obj4 instanceof String ? (String) obj4 : null;
            Object obj5 = json.get("displayNameIOS");
            String str9 = obj5 instanceof String ? (String) obj5 : null;
            String str10 = str9 == null ? "" : str9;
            Object obj6 = json.get("displayPrice");
            String str11 = obj6 instanceof String ? (String) obj6 : null;
            String str12 = str11 == null ? "" : str11;
            Object obj7 = json.get("id");
            String str13 = obj7 instanceof String ? (String) obj7 : null;
            String str14 = str13 == null ? "" : str13;
            Object obj8 = json.get("isFamilyShareableIOS");
            Boolean bool = obj8 instanceof Boolean ? (Boolean) obj8 : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Object obj9 = json.get("jsonRepresentationIOS");
            String str15 = obj9 instanceof String ? (String) obj9 : null;
            String str16 = str15 == null ? "" : str15;
            Object obj10 = json.get("platform");
            String str17 = obj10 instanceof String ? (String) obj10 : null;
            if (str17 == null || (iapPlatformFromJson = IapPlatform.INSTANCE.fromJson(str17)) == null) {
                iapPlatformFromJson = IapPlatform.Ios;
            }
            IapPlatform iapPlatform = iapPlatformFromJson;
            Object obj11 = json.get(FirebaseAnalytics.Param.PRICE);
            Number number = obj11 instanceof Number ? (Number) obj11 : null;
            Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
            Object obj12 = json.get("pricingTermsIOS");
            List list = obj12 instanceof List ? (List) obj12 : null;
            if (list != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Iterator it2 = it;
                    Map<String, ? extends Object> map = next instanceof Map ? (Map) next : null;
                    if (map == null || (subscriptionPricingTermsIOSFromJson = SubscriptionPricingTermsIOS.INSTANCE.fromJson(map)) == null) {
                        throw new IllegalArgumentException("Missing required object for SubscriptionPricingTermsIOS");
                    }
                    if (subscriptionPricingTermsIOSFromJson != null) {
                        arrayList3.add(subscriptionPricingTermsIOSFromJson);
                    }
                    it = it2;
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            Object obj13 = json.get("subscriptionInfoIOS");
            Map<String, ? extends Object> map2 = obj13 instanceof Map ? (Map) obj13 : null;
            SubscriptionInfoIOS subscriptionInfoIOSFromJson = map2 != null ? SubscriptionInfoIOS.INSTANCE.fromJson(map2) : null;
            Object obj14 = json.get("subscriptionOffers");
            List list2 = obj14 instanceof List ? (List) obj14 : null;
            if (list2 != null) {
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    String str18 = str3;
                    Object next2 = it3.next();
                    Iterator it4 = it3;
                    Map<String, ? extends Object> map3 = next2 instanceof Map ? (Map) next2 : null;
                    if (map3 == null || (subscriptionOfferFromJson = SubscriptionOffer.INSTANCE.fromJson(map3)) == null) {
                        throw new IllegalArgumentException("Missing required object for SubscriptionOffer");
                    }
                    if (subscriptionOfferFromJson != null) {
                        arrayList4.add(subscriptionOfferFromJson);
                    }
                    str3 = str18;
                    it3 = it4;
                }
                str = str3;
                arrayList2 = arrayList4;
            } else {
                str = "";
                arrayList2 = null;
            }
            Object obj15 = json.get("title");
            String str19 = obj15 instanceof String ? (String) obj15 : null;
            String str20 = str19 == null ? str : str19;
            Object obj16 = json.get("type");
            String str21 = obj16 instanceof String ? (String) obj16 : null;
            if (str21 == null || (productTypeFromJson = ProductType.INSTANCE.fromJson(str21)) == null) {
                productTypeFromJson = ProductType.InApp;
            }
            ProductType productType = productTypeFromJson;
            Object obj17 = json.get("typeIOS");
            String str22 = obj17 instanceof String ? (String) obj17 : null;
            if (str22 == null || (productTypeIOSFromJson = ProductTypeIOS.INSTANCE.fromJson(str22)) == null) {
                productTypeIOSFromJson = ProductTypeIOS.Consumable;
            }
            return new ProductIOS(str4, str5, str7, str8, str10, str12, str14, zBooleanValue, str16, iapPlatform, dValueOf, arrayList, subscriptionInfoIOSFromJson, arrayList2, str20, productType, productTypeIOSFromJson);
        }
    }

    @Override // dev.hyo.openiap.Product
    public Map<String, Object> toJson() {
        ArrayList arrayList;
        Pair[] pairArr = new Pair[18];
        pairArr[0] = TuplesKt.to("__typename", "ProductIOS");
        pairArr[1] = TuplesKt.to(FirebaseAnalytics.Param.CURRENCY, getCurrency());
        pairArr[2] = TuplesKt.to("debugDescription", getDebugDescription());
        pairArr[3] = TuplesKt.to("description", getDescription());
        pairArr[4] = TuplesKt.to("displayName", getDisplayName());
        pairArr[5] = TuplesKt.to("displayNameIOS", this.displayNameIOS);
        pairArr[6] = TuplesKt.to("displayPrice", getDisplayPrice());
        pairArr[7] = TuplesKt.to("id", getId());
        pairArr[8] = TuplesKt.to("isFamilyShareableIOS", Boolean.valueOf(this.isFamilyShareableIOS));
        pairArr[9] = TuplesKt.to("jsonRepresentationIOS", this.jsonRepresentationIOS);
        pairArr[10] = TuplesKt.to("platform", getPlatform().toJson());
        pairArr[11] = TuplesKt.to(FirebaseAnalytics.Param.PRICE, getPrice());
        List<SubscriptionPricingTermsIOS> list = this.pricingTermsIOS;
        ArrayList arrayList2 = null;
        if (list != null) {
            List<SubscriptionPricingTermsIOS> list2 = list;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((SubscriptionPricingTermsIOS) it.next()).toJson());
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        pairArr[12] = TuplesKt.to("pricingTermsIOS", arrayList);
        SubscriptionInfoIOS subscriptionInfoIOS = this.subscriptionInfoIOS;
        pairArr[13] = TuplesKt.to("subscriptionInfoIOS", subscriptionInfoIOS != null ? subscriptionInfoIOS.toJson() : null);
        List<SubscriptionOffer> list3 = this.subscriptionOffers;
        if (list3 != null) {
            List<SubscriptionOffer> list4 = list3;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((SubscriptionOffer) it2.next()).toJson());
            }
            arrayList2 = arrayList4;
        }
        pairArr[14] = TuplesKt.to("subscriptionOffers", arrayList2);
        pairArr[15] = TuplesKt.to("title", getTitle());
        pairArr[16] = TuplesKt.to("type", getType().toJson());
        pairArr[17] = TuplesKt.to("typeIOS", this.typeIOS.toJson());
        return MapsKt.mapOf(pairArr);
    }
}
