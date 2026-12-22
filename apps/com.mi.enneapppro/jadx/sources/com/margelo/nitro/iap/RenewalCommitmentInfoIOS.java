package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RenewalCommitmentInfoIOS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J;\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/margelo/nitro/iap/RenewalCommitmentInfoIOS;", "", "commitmentAutoRenewProductId", "", "commitmentAutoRenewStatus", "", "commitmentRenewalBillingPlanType", "Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "commitmentRenewalDate", "", "commitmentRenewalPrice", "<init>", "(Ljava/lang/String;ZLcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;DD)V", "getCommitmentAutoRenewProductId", "()Ljava/lang/String;", "getCommitmentAutoRenewStatus", "()Z", "getCommitmentRenewalBillingPlanType", "()Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "getCommitmentRenewalDate", "()D", "getCommitmentRenewalPrice", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RenewalCommitmentInfoIOS {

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

    @JvmStatic
    private static final RenewalCommitmentInfoIOS fromCpp(String str, boolean z, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, double d, double d2) {
        return INSTANCE.fromCpp(str, z, subscriptionBillingPlanTypeIOS, d, d2);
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenewalCommitmentInfoIOS)) {
            return false;
        }
        RenewalCommitmentInfoIOS renewalCommitmentInfoIOS = (RenewalCommitmentInfoIOS) other;
        return Objects.deepEquals(this.commitmentAutoRenewProductId, renewalCommitmentInfoIOS.commitmentAutoRenewProductId) && Objects.deepEquals(Boolean.valueOf(this.commitmentAutoRenewStatus), Boolean.valueOf(renewalCommitmentInfoIOS.commitmentAutoRenewStatus)) && Objects.deepEquals(this.commitmentRenewalBillingPlanType, renewalCommitmentInfoIOS.commitmentRenewalBillingPlanType) && Objects.deepEquals(Double.valueOf(this.commitmentRenewalDate), Double.valueOf(renewalCommitmentInfoIOS.commitmentRenewalDate)) && Objects.deepEquals(Double.valueOf(this.commitmentRenewalPrice), Double.valueOf(renewalCommitmentInfoIOS.commitmentRenewalPrice));
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.commitmentAutoRenewProductId, Boolean.valueOf(this.commitmentAutoRenewStatus), this.commitmentRenewalBillingPlanType, Double.valueOf(this.commitmentRenewalDate), Double.valueOf(this.commitmentRenewalPrice)});
    }

    /* JADX INFO: compiled from: RenewalCommitmentInfoIOS.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0003¨\u0006\u000f"}, d2 = {"Lcom/margelo/nitro/iap/RenewalCommitmentInfoIOS$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/RenewalCommitmentInfoIOS;", "commitmentAutoRenewProductId", "", "commitmentAutoRenewStatus", "", "commitmentRenewalBillingPlanType", "Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "commitmentRenewalDate", "", "commitmentRenewalPrice", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final RenewalCommitmentInfoIOS fromCpp(String commitmentAutoRenewProductId, boolean commitmentAutoRenewStatus, SubscriptionBillingPlanTypeIOS commitmentRenewalBillingPlanType, double commitmentRenewalDate, double commitmentRenewalPrice) {
            return new RenewalCommitmentInfoIOS(commitmentAutoRenewProductId, commitmentAutoRenewStatus, commitmentRenewalBillingPlanType, commitmentRenewalDate, commitmentRenewalPrice);
        }
    }
}
