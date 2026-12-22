package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated(message = "Use the standardized SubscriptionOffer type instead for cross-platform compatibility. Scheduled for removal in OpenIAP 3.0.")
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001-B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003JO\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\nHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006."}, d2 = {"Ldev/hyo/openiap/SubscriptionOfferIOS;", "", "displayPrice", "", "id", "paymentMode", "Ldev/hyo/openiap/PaymentModeIOS;", "period", "Ldev/hyo/openiap/SubscriptionPeriodValueIOS;", "periodCount", "", FirebaseAnalytics.Param.PRICE, "", "type", "Ldev/hyo/openiap/SubscriptionOfferTypeIOS;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/PaymentModeIOS;Ldev/hyo/openiap/SubscriptionPeriodValueIOS;IDLdev/hyo/openiap/SubscriptionOfferTypeIOS;)V", "getDisplayPrice", "()Ljava/lang/String;", "getId", "getPaymentMode", "()Ldev/hyo/openiap/PaymentModeIOS;", "getPeriod", "()Ldev/hyo/openiap/SubscriptionPeriodValueIOS;", "getPeriodCount", "()I", "getPrice", "()D", "getType", "()Ldev/hyo/openiap/SubscriptionOfferTypeIOS;", "toJson", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SubscriptionOfferIOS {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String displayPrice;
    private final String id;
    private final PaymentModeIOS paymentMode;
    private final SubscriptionPeriodValueIOS period;
    private final int periodCount;
    private final double price;
    private final SubscriptionOfferTypeIOS type;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaymentModeIOS getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SubscriptionPeriodValueIOS getPeriod() {
        return this.period;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPeriodCount() {
        return this.periodCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SubscriptionOfferTypeIOS getType() {
        return this.type;
    }

    public final SubscriptionOfferIOS copy(String displayPrice, String id, PaymentModeIOS paymentMode, SubscriptionPeriodValueIOS period, int periodCount, double price, SubscriptionOfferTypeIOS type) {
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(type, "type");
        return new SubscriptionOfferIOS(displayPrice, id, paymentMode, period, periodCount, price, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionOfferIOS)) {
            return false;
        }
        SubscriptionOfferIOS subscriptionOfferIOS = (SubscriptionOfferIOS) other;
        return Intrinsics.areEqual(this.displayPrice, subscriptionOfferIOS.displayPrice) && Intrinsics.areEqual(this.id, subscriptionOfferIOS.id) && this.paymentMode == subscriptionOfferIOS.paymentMode && Intrinsics.areEqual(this.period, subscriptionOfferIOS.period) && this.periodCount == subscriptionOfferIOS.periodCount && Double.compare(this.price, subscriptionOfferIOS.price) == 0 && this.type == subscriptionOfferIOS.type;
    }

    public int hashCode() {
        return (((((((((((this.displayPrice.hashCode() * 31) + this.id.hashCode()) * 31) + this.paymentMode.hashCode()) * 31) + this.period.hashCode()) * 31) + Integer.hashCode(this.periodCount)) * 31) + Double.hashCode(this.price)) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "SubscriptionOfferIOS(displayPrice=" + this.displayPrice + ", id=" + this.id + ", paymentMode=" + this.paymentMode + ", period=" + this.period + ", periodCount=" + this.periodCount + ", price=" + this.price + ", type=" + this.type + ")";
    }

    public SubscriptionOfferIOS(String displayPrice, String id, PaymentModeIOS paymentMode, SubscriptionPeriodValueIOS period, int i, double d, SubscriptionOfferTypeIOS type) {
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(type, "type");
        this.displayPrice = displayPrice;
        this.id = id;
        this.paymentMode = paymentMode;
        this.period = period;
        this.periodCount = i;
        this.price = d;
        this.type = type;
    }

    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    public final String getId() {
        return this.id;
    }

    public final PaymentModeIOS getPaymentMode() {
        return this.paymentMode;
    }

    public final SubscriptionPeriodValueIOS getPeriod() {
        return this.period;
    }

    public final int getPeriodCount() {
        return this.periodCount;
    }

    public final double getPrice() {
        return this.price;
    }

    public final SubscriptionOfferTypeIOS getType() {
        return this.type;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/SubscriptionOfferIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/SubscriptionOfferIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SubscriptionOfferIOS fromJson(Map<String, ? extends Object> json) {
            PaymentModeIOS paymentModeIOSFromJson;
            SubscriptionPeriodValueIOS subscriptionPeriodValueIOSFromJson;
            SubscriptionOfferTypeIOS subscriptionOfferTypeIOSFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("displayPrice");
            String str = obj instanceof String ? (String) obj : null;
            String str2 = str == null ? "" : str;
            Object obj2 = json.get("id");
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            String str4 = str3 == null ? "" : str3;
            Object obj3 = json.get("paymentMode");
            String str5 = obj3 instanceof String ? (String) obj3 : null;
            if (str5 == null || (paymentModeIOSFromJson = PaymentModeIOS.INSTANCE.fromJson(str5)) == null) {
                paymentModeIOSFromJson = PaymentModeIOS.Empty;
            }
            PaymentModeIOS paymentModeIOS = paymentModeIOSFromJson;
            Object obj4 = json.get("period");
            Map<String, ? extends Object> map = obj4 instanceof Map ? (Map) obj4 : null;
            if (map == null || (subscriptionPeriodValueIOSFromJson = SubscriptionPeriodValueIOS.INSTANCE.fromJson(map)) == null) {
                throw new IllegalArgumentException("Missing required object for SubscriptionPeriodValueIOS");
            }
            Object obj5 = json.get("periodCount");
            Number number = obj5 instanceof Number ? (Number) obj5 : null;
            int iIntValue = number != null ? number.intValue() : 0;
            Object obj6 = json.get(FirebaseAnalytics.Param.PRICE);
            Number number2 = obj6 instanceof Number ? (Number) obj6 : null;
            double dDoubleValue = number2 != null ? number2.doubleValue() : 0.0d;
            Object obj7 = json.get("type");
            String str6 = obj7 instanceof String ? (String) obj7 : null;
            if (str6 == null || (subscriptionOfferTypeIOSFromJson = SubscriptionOfferTypeIOS.INSTANCE.fromJson(str6)) == null) {
                subscriptionOfferTypeIOSFromJson = SubscriptionOfferTypeIOS.Introductory;
            }
            return new SubscriptionOfferIOS(str2, str4, paymentModeIOS, subscriptionPeriodValueIOSFromJson, iIntValue, dDoubleValue, subscriptionOfferTypeIOSFromJson);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("__typename", "SubscriptionOfferIOS"), TuplesKt.to("displayPrice", this.displayPrice), TuplesKt.to("id", this.id), TuplesKt.to("paymentMode", this.paymentMode.toJson()), TuplesKt.to("period", this.period.toJson()), TuplesKt.to("periodCount", Integer.valueOf(this.periodCount)), TuplesKt.to(FirebaseAnalytics.Param.PRICE, Double.valueOf(this.price)), TuplesKt.to("type", this.type.toJson()));
    }
}
