package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Ldev/hyo/openiap/SubscriptionCommitmentInfoIOS;", "", "displayPrice", "", "period", "Ldev/hyo/openiap/SubscriptionPeriodValueIOS;", FirebaseAnalytics.Param.PRICE, "", "<init>", "(Ljava/lang/String;Ldev/hyo/openiap/SubscriptionPeriodValueIOS;D)V", "getDisplayPrice", "()Ljava/lang/String;", "getPeriod", "()Ldev/hyo/openiap/SubscriptionPeriodValueIOS;", "getPrice", "()D", "toJson", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SubscriptionCommitmentInfoIOS {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String displayPrice;
    private final SubscriptionPeriodValueIOS period;
    private final double price;

    public static /* synthetic */ SubscriptionCommitmentInfoIOS copy$default(SubscriptionCommitmentInfoIOS subscriptionCommitmentInfoIOS, String str, SubscriptionPeriodValueIOS subscriptionPeriodValueIOS, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subscriptionCommitmentInfoIOS.displayPrice;
        }
        if ((i & 2) != 0) {
            subscriptionPeriodValueIOS = subscriptionCommitmentInfoIOS.period;
        }
        if ((i & 4) != 0) {
            d = subscriptionCommitmentInfoIOS.price;
        }
        return subscriptionCommitmentInfoIOS.copy(str, subscriptionPeriodValueIOS, d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SubscriptionPeriodValueIOS getPeriod() {
        return this.period;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    public final SubscriptionCommitmentInfoIOS copy(String displayPrice, SubscriptionPeriodValueIOS period, double price) {
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        Intrinsics.checkNotNullParameter(period, "period");
        return new SubscriptionCommitmentInfoIOS(displayPrice, period, price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionCommitmentInfoIOS)) {
            return false;
        }
        SubscriptionCommitmentInfoIOS subscriptionCommitmentInfoIOS = (SubscriptionCommitmentInfoIOS) other;
        return Intrinsics.areEqual(this.displayPrice, subscriptionCommitmentInfoIOS.displayPrice) && Intrinsics.areEqual(this.period, subscriptionCommitmentInfoIOS.period) && Double.compare(this.price, subscriptionCommitmentInfoIOS.price) == 0;
    }

    public int hashCode() {
        return (((this.displayPrice.hashCode() * 31) + this.period.hashCode()) * 31) + Double.hashCode(this.price);
    }

    public String toString() {
        return "SubscriptionCommitmentInfoIOS(displayPrice=" + this.displayPrice + ", period=" + this.period + ", price=" + this.price + ")";
    }

    public SubscriptionCommitmentInfoIOS(String displayPrice, SubscriptionPeriodValueIOS period, double d) {
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        Intrinsics.checkNotNullParameter(period, "period");
        this.displayPrice = displayPrice;
        this.period = period;
        this.price = d;
    }

    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    public final SubscriptionPeriodValueIOS getPeriod() {
        return this.period;
    }

    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/SubscriptionCommitmentInfoIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/SubscriptionCommitmentInfoIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SubscriptionCommitmentInfoIOS fromJson(Map<String, ? extends Object> json) {
            SubscriptionPeriodValueIOS subscriptionPeriodValueIOSFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("displayPrice");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "";
            }
            Object obj2 = json.get("period");
            Map<String, ? extends Object> map = obj2 instanceof Map ? (Map) obj2 : null;
            if (map == null || (subscriptionPeriodValueIOSFromJson = SubscriptionPeriodValueIOS.INSTANCE.fromJson(map)) == null) {
                throw new IllegalArgumentException("Missing required object for SubscriptionPeriodValueIOS");
            }
            Object obj3 = json.get(FirebaseAnalytics.Param.PRICE);
            Number number = obj3 instanceof Number ? (Number) obj3 : null;
            return new SubscriptionCommitmentInfoIOS(str, subscriptionPeriodValueIOSFromJson, number != null ? number.doubleValue() : 0.0d);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("__typename", "SubscriptionCommitmentInfoIOS"), TuplesKt.to("displayPrice", this.displayPrice), TuplesKt.to("period", this.period.toJson()), TuplesKt.to(FirebaseAnalytics.Param.PRICE, Double.valueOf(this.price)));
    }
}
