package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006$"}, d2 = {"Ldev/hyo/openiap/RenewalCommitmentInfoIOS;", "", "commitmentAutoRenewProductId", "", "commitmentAutoRenewStatus", "", "commitmentRenewalBillingPlanType", "Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;", "commitmentRenewalDate", "", "commitmentRenewalPrice", "<init>", "(Ljava/lang/String;ZLdev/hyo/openiap/SubscriptionBillingPlanTypeIOS;DD)V", "getCommitmentAutoRenewProductId", "()Ljava/lang/String;", "getCommitmentAutoRenewStatus", "()Z", "getCommitmentRenewalBillingPlanType", "()Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;", "getCommitmentRenewalDate", "()D", "getCommitmentRenewalPrice", "toJson", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RenewalCommitmentInfoIOS {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String commitmentAutoRenewProductId;
    private final boolean commitmentAutoRenewStatus;
    private final SubscriptionBillingPlanTypeIOS commitmentRenewalBillingPlanType;
    private final double commitmentRenewalDate;
    private final double commitmentRenewalPrice;

    public static /* synthetic */ RenewalCommitmentInfoIOS copy$default(RenewalCommitmentInfoIOS renewalCommitmentInfoIOS, String str, boolean z, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = renewalCommitmentInfoIOS.commitmentAutoRenewProductId;
        }
        if ((i & 2) != 0) {
            z = renewalCommitmentInfoIOS.commitmentAutoRenewStatus;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            subscriptionBillingPlanTypeIOS = renewalCommitmentInfoIOS.commitmentRenewalBillingPlanType;
        }
        SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS2 = subscriptionBillingPlanTypeIOS;
        if ((i & 8) != 0) {
            d = renewalCommitmentInfoIOS.commitmentRenewalDate;
        }
        double d3 = d;
        if ((i & 16) != 0) {
            d2 = renewalCommitmentInfoIOS.commitmentRenewalPrice;
        }
        return renewalCommitmentInfoIOS.copy(str, z2, subscriptionBillingPlanTypeIOS2, d3, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCommitmentAutoRenewProductId() {
        return this.commitmentAutoRenewProductId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getCommitmentAutoRenewStatus() {
        return this.commitmentAutoRenewStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SubscriptionBillingPlanTypeIOS getCommitmentRenewalBillingPlanType() {
        return this.commitmentRenewalBillingPlanType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getCommitmentRenewalDate() {
        return this.commitmentRenewalDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getCommitmentRenewalPrice() {
        return this.commitmentRenewalPrice;
    }

    public final RenewalCommitmentInfoIOS copy(String commitmentAutoRenewProductId, boolean commitmentAutoRenewStatus, SubscriptionBillingPlanTypeIOS commitmentRenewalBillingPlanType, double commitmentRenewalDate, double commitmentRenewalPrice) {
        Intrinsics.checkNotNullParameter(commitmentAutoRenewProductId, "commitmentAutoRenewProductId");
        Intrinsics.checkNotNullParameter(commitmentRenewalBillingPlanType, "commitmentRenewalBillingPlanType");
        return new RenewalCommitmentInfoIOS(commitmentAutoRenewProductId, commitmentAutoRenewStatus, commitmentRenewalBillingPlanType, commitmentRenewalDate, commitmentRenewalPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenewalCommitmentInfoIOS)) {
            return false;
        }
        RenewalCommitmentInfoIOS renewalCommitmentInfoIOS = (RenewalCommitmentInfoIOS) other;
        return Intrinsics.areEqual(this.commitmentAutoRenewProductId, renewalCommitmentInfoIOS.commitmentAutoRenewProductId) && this.commitmentAutoRenewStatus == renewalCommitmentInfoIOS.commitmentAutoRenewStatus && this.commitmentRenewalBillingPlanType == renewalCommitmentInfoIOS.commitmentRenewalBillingPlanType && Double.compare(this.commitmentRenewalDate, renewalCommitmentInfoIOS.commitmentRenewalDate) == 0 && Double.compare(this.commitmentRenewalPrice, renewalCommitmentInfoIOS.commitmentRenewalPrice) == 0;
    }

    public int hashCode() {
        return (((((((this.commitmentAutoRenewProductId.hashCode() * 31) + Boolean.hashCode(this.commitmentAutoRenewStatus)) * 31) + this.commitmentRenewalBillingPlanType.hashCode()) * 31) + Double.hashCode(this.commitmentRenewalDate)) * 31) + Double.hashCode(this.commitmentRenewalPrice);
    }

    public String toString() {
        return "RenewalCommitmentInfoIOS(commitmentAutoRenewProductId=" + this.commitmentAutoRenewProductId + ", commitmentAutoRenewStatus=" + this.commitmentAutoRenewStatus + ", commitmentRenewalBillingPlanType=" + this.commitmentRenewalBillingPlanType + ", commitmentRenewalDate=" + this.commitmentRenewalDate + ", commitmentRenewalPrice=" + this.commitmentRenewalPrice + ")";
    }

    public RenewalCommitmentInfoIOS(String commitmentAutoRenewProductId, boolean z, SubscriptionBillingPlanTypeIOS commitmentRenewalBillingPlanType, double d, double d2) {
        Intrinsics.checkNotNullParameter(commitmentAutoRenewProductId, "commitmentAutoRenewProductId");
        Intrinsics.checkNotNullParameter(commitmentRenewalBillingPlanType, "commitmentRenewalBillingPlanType");
        this.commitmentAutoRenewProductId = commitmentAutoRenewProductId;
        this.commitmentAutoRenewStatus = z;
        this.commitmentRenewalBillingPlanType = commitmentRenewalBillingPlanType;
        this.commitmentRenewalDate = d;
        this.commitmentRenewalPrice = d2;
    }

    public final String getCommitmentAutoRenewProductId() {
        return this.commitmentAutoRenewProductId;
    }

    public final boolean getCommitmentAutoRenewStatus() {
        return this.commitmentAutoRenewStatus;
    }

    public final SubscriptionBillingPlanTypeIOS getCommitmentRenewalBillingPlanType() {
        return this.commitmentRenewalBillingPlanType;
    }

    public final double getCommitmentRenewalDate() {
        return this.commitmentRenewalDate;
    }

    public final double getCommitmentRenewalPrice() {
        return this.commitmentRenewalPrice;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/RenewalCommitmentInfoIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/RenewalCommitmentInfoIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RenewalCommitmentInfoIOS fromJson(Map<String, ? extends Object> json) {
            Object objM4249constructorimpl;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("commitmentAutoRenewProductId");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            Object obj2 = json.get("commitmentAutoRenewStatus");
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Object obj3 = json.get("commitmentRenewalBillingPlanType");
                String str3 = obj3 instanceof String ? (String) obj3 : null;
                objM4249constructorimpl = Result.m4249constructorimpl(str3 != null ? SubscriptionBillingPlanTypeIOS.INSTANCE.fromJson(str3) : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                objM4249constructorimpl = null;
            }
            SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS = (SubscriptionBillingPlanTypeIOS) objM4249constructorimpl;
            if (subscriptionBillingPlanTypeIOS == null) {
                subscriptionBillingPlanTypeIOS = SubscriptionBillingPlanTypeIOS.Unknown;
            }
            SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS2 = subscriptionBillingPlanTypeIOS;
            Object obj4 = json.get("commitmentRenewalDate");
            Number number = obj4 instanceof Number ? (Number) obj4 : null;
            double dDoubleValue = number != null ? number.doubleValue() : 0.0d;
            Object obj5 = json.get("commitmentRenewalPrice");
            Number number2 = obj5 instanceof Number ? (Number) obj5 : null;
            return new RenewalCommitmentInfoIOS(str2, zBooleanValue, subscriptionBillingPlanTypeIOS2, dDoubleValue, number2 != null ? number2.doubleValue() : 0.0d);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("__typename", "RenewalCommitmentInfoIOS"), TuplesKt.to("commitmentAutoRenewProductId", this.commitmentAutoRenewProductId), TuplesKt.to("commitmentAutoRenewStatus", Boolean.valueOf(this.commitmentAutoRenewStatus)), TuplesKt.to("commitmentRenewalBillingPlanType", this.commitmentRenewalBillingPlanType.toJson()), TuplesKt.to("commitmentRenewalDate", Double.valueOf(this.commitmentRenewalDate)), TuplesKt.to("commitmentRenewalPrice", Double.valueOf(this.commitmentRenewalPrice)));
    }
}
