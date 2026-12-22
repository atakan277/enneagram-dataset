package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0001@B\u009f\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010+J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\nHÆ\u0003J¨\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\t\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b%\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006A"}, d2 = {"Ldev/hyo/openiap/RenewalInfoIOS;", "", "autoRenewPreference", "", "commitmentInfo", "Ldev/hyo/openiap/RenewalCommitmentInfoIOS;", "expirationReason", "gracePeriodExpirationDate", "", "isInBillingRetry", "", "jsonRepresentation", "pendingUpgradeProductId", "priceIncreaseStatus", "renewalBillingPlanType", "Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;", "renewalDate", "renewalOfferId", "renewalOfferType", "willAutoRenew", "<init>", "(Ljava/lang/String;Ldev/hyo/openiap/RenewalCommitmentInfoIOS;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Z)V", "getAutoRenewPreference", "()Ljava/lang/String;", "getCommitmentInfo", "()Ldev/hyo/openiap/RenewalCommitmentInfoIOS;", "getExpirationReason", "getGracePeriodExpirationDate", "()Ljava/lang/Double;", "Ljava/lang/Double;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getJsonRepresentation", "getPendingUpgradeProductId", "getPriceIncreaseStatus", "getRenewalBillingPlanType", "()Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;", "getRenewalDate", "getRenewalOfferId", "getRenewalOfferType", "getWillAutoRenew", "()Z", "toJson", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ldev/hyo/openiap/RenewalCommitmentInfoIOS;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Z)Ldev/hyo/openiap/RenewalInfoIOS;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RenewalInfoIOS {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String autoRenewPreference;
    private final RenewalCommitmentInfoIOS commitmentInfo;
    private final String expirationReason;
    private final Double gracePeriodExpirationDate;
    private final Boolean isInBillingRetry;
    private final String jsonRepresentation;
    private final String pendingUpgradeProductId;
    private final String priceIncreaseStatus;
    private final SubscriptionBillingPlanTypeIOS renewalBillingPlanType;
    private final Double renewalDate;
    private final String renewalOfferId;
    private final String renewalOfferType;
    private final boolean willAutoRenew;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAutoRenewPreference() {
        return this.autoRenewPreference;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getRenewalDate() {
        return this.renewalDate;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRenewalOfferId() {
        return this.renewalOfferId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRenewalOfferType() {
        return this.renewalOfferType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getWillAutoRenew() {
        return this.willAutoRenew;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RenewalCommitmentInfoIOS getCommitmentInfo() {
        return this.commitmentInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExpirationReason() {
        return this.expirationReason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getGracePeriodExpirationDate() {
        return this.gracePeriodExpirationDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsInBillingRetry() {
        return this.isInBillingRetry;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getJsonRepresentation() {
        return this.jsonRepresentation;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPendingUpgradeProductId() {
        return this.pendingUpgradeProductId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPriceIncreaseStatus() {
        return this.priceIncreaseStatus;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final SubscriptionBillingPlanTypeIOS getRenewalBillingPlanType() {
        return this.renewalBillingPlanType;
    }

    public final RenewalInfoIOS copy(String autoRenewPreference, RenewalCommitmentInfoIOS commitmentInfo, String expirationReason, Double gracePeriodExpirationDate, Boolean isInBillingRetry, String jsonRepresentation, String pendingUpgradeProductId, String priceIncreaseStatus, SubscriptionBillingPlanTypeIOS renewalBillingPlanType, Double renewalDate, String renewalOfferId, String renewalOfferType, boolean willAutoRenew) {
        return new RenewalInfoIOS(autoRenewPreference, commitmentInfo, expirationReason, gracePeriodExpirationDate, isInBillingRetry, jsonRepresentation, pendingUpgradeProductId, priceIncreaseStatus, renewalBillingPlanType, renewalDate, renewalOfferId, renewalOfferType, willAutoRenew);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenewalInfoIOS)) {
            return false;
        }
        RenewalInfoIOS renewalInfoIOS = (RenewalInfoIOS) other;
        return Intrinsics.areEqual(this.autoRenewPreference, renewalInfoIOS.autoRenewPreference) && Intrinsics.areEqual(this.commitmentInfo, renewalInfoIOS.commitmentInfo) && Intrinsics.areEqual(this.expirationReason, renewalInfoIOS.expirationReason) && Intrinsics.areEqual((Object) this.gracePeriodExpirationDate, (Object) renewalInfoIOS.gracePeriodExpirationDate) && Intrinsics.areEqual(this.isInBillingRetry, renewalInfoIOS.isInBillingRetry) && Intrinsics.areEqual(this.jsonRepresentation, renewalInfoIOS.jsonRepresentation) && Intrinsics.areEqual(this.pendingUpgradeProductId, renewalInfoIOS.pendingUpgradeProductId) && Intrinsics.areEqual(this.priceIncreaseStatus, renewalInfoIOS.priceIncreaseStatus) && this.renewalBillingPlanType == renewalInfoIOS.renewalBillingPlanType && Intrinsics.areEqual((Object) this.renewalDate, (Object) renewalInfoIOS.renewalDate) && Intrinsics.areEqual(this.renewalOfferId, renewalInfoIOS.renewalOfferId) && Intrinsics.areEqual(this.renewalOfferType, renewalInfoIOS.renewalOfferType) && this.willAutoRenew == renewalInfoIOS.willAutoRenew;
    }

    public int hashCode() {
        String str = this.autoRenewPreference;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        RenewalCommitmentInfoIOS renewalCommitmentInfoIOS = this.commitmentInfo;
        int iHashCode2 = (iHashCode + (renewalCommitmentInfoIOS == null ? 0 : renewalCommitmentInfoIOS.hashCode())) * 31;
        String str2 = this.expirationReason;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.gracePeriodExpirationDate;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Boolean bool = this.isInBillingRetry;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.jsonRepresentation;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pendingUpgradeProductId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.priceIncreaseStatus;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS = this.renewalBillingPlanType;
        int iHashCode9 = (iHashCode8 + (subscriptionBillingPlanTypeIOS == null ? 0 : subscriptionBillingPlanTypeIOS.hashCode())) * 31;
        Double d2 = this.renewalDate;
        int iHashCode10 = (iHashCode9 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str6 = this.renewalOfferId;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.renewalOfferType;
        return ((iHashCode11 + (str7 != null ? str7.hashCode() : 0)) * 31) + Boolean.hashCode(this.willAutoRenew);
    }

    public String toString() {
        return "RenewalInfoIOS(autoRenewPreference=" + this.autoRenewPreference + ", commitmentInfo=" + this.commitmentInfo + ", expirationReason=" + this.expirationReason + ", gracePeriodExpirationDate=" + this.gracePeriodExpirationDate + ", isInBillingRetry=" + this.isInBillingRetry + ", jsonRepresentation=" + this.jsonRepresentation + ", pendingUpgradeProductId=" + this.pendingUpgradeProductId + ", priceIncreaseStatus=" + this.priceIncreaseStatus + ", renewalBillingPlanType=" + this.renewalBillingPlanType + ", renewalDate=" + this.renewalDate + ", renewalOfferId=" + this.renewalOfferId + ", renewalOfferType=" + this.renewalOfferType + ", willAutoRenew=" + this.willAutoRenew + ")";
    }

    public RenewalInfoIOS(String str, RenewalCommitmentInfoIOS renewalCommitmentInfoIOS, String str2, Double d, Boolean bool, String str3, String str4, String str5, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Double d2, String str6, String str7, boolean z) {
        this.autoRenewPreference = str;
        this.commitmentInfo = renewalCommitmentInfoIOS;
        this.expirationReason = str2;
        this.gracePeriodExpirationDate = d;
        this.isInBillingRetry = bool;
        this.jsonRepresentation = str3;
        this.pendingUpgradeProductId = str4;
        this.priceIncreaseStatus = str5;
        this.renewalBillingPlanType = subscriptionBillingPlanTypeIOS;
        this.renewalDate = d2;
        this.renewalOfferId = str6;
        this.renewalOfferType = str7;
        this.willAutoRenew = z;
    }

    public /* synthetic */ RenewalInfoIOS(String str, RenewalCommitmentInfoIOS renewalCommitmentInfoIOS, String str2, Double d, Boolean bool, String str3, String str4, String str5, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Double d2, String str6, String str7, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : renewalCommitmentInfoIOS, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : d, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : subscriptionBillingPlanTypeIOS, (i & 512) != 0 ? null : d2, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? null : str7, z);
    }

    public final String getAutoRenewPreference() {
        return this.autoRenewPreference;
    }

    public final RenewalCommitmentInfoIOS getCommitmentInfo() {
        return this.commitmentInfo;
    }

    public final String getExpirationReason() {
        return this.expirationReason;
    }

    public final Double getGracePeriodExpirationDate() {
        return this.gracePeriodExpirationDate;
    }

    public final Boolean isInBillingRetry() {
        return this.isInBillingRetry;
    }

    public final String getJsonRepresentation() {
        return this.jsonRepresentation;
    }

    public final String getPendingUpgradeProductId() {
        return this.pendingUpgradeProductId;
    }

    public final String getPriceIncreaseStatus() {
        return this.priceIncreaseStatus;
    }

    public final SubscriptionBillingPlanTypeIOS getRenewalBillingPlanType() {
        return this.renewalBillingPlanType;
    }

    public final Double getRenewalDate() {
        return this.renewalDate;
    }

    public final String getRenewalOfferId() {
        return this.renewalOfferId;
    }

    public final String getRenewalOfferType() {
        return this.renewalOfferType;
    }

    public final boolean getWillAutoRenew() {
        return this.willAutoRenew;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/RenewalInfoIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/RenewalInfoIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RenewalInfoIOS fromJson(Map<String, ? extends Object> json) {
            SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS;
            Object objM4249constructorimpl;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("autoRenewPreference");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = json.get("commitmentInfo");
            Map<String, ? extends Object> map = obj2 instanceof Map ? (Map) obj2 : null;
            RenewalCommitmentInfoIOS renewalCommitmentInfoIOSFromJson = map != null ? RenewalCommitmentInfoIOS.INSTANCE.fromJson(map) : null;
            Object obj3 = json.get("expirationReason");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = json.get("gracePeriodExpirationDate");
            Number number = obj4 instanceof Number ? (Number) obj4 : null;
            Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
            Object obj5 = json.get("isInBillingRetry");
            Boolean bool = obj5 instanceof Boolean ? (Boolean) obj5 : null;
            Object obj6 = json.get("jsonRepresentation");
            String str3 = obj6 instanceof String ? (String) obj6 : null;
            Object obj7 = json.get("pendingUpgradeProductId");
            String str4 = obj7 instanceof String ? (String) obj7 : null;
            Object obj8 = json.get("priceIncreaseStatus");
            String str5 = obj8 instanceof String ? (String) obj8 : null;
            Object obj9 = json.get("renewalBillingPlanType");
            String str6 = obj9 instanceof String ? (String) obj9 : null;
            if (str6 != null) {
                Companion companion = RenewalInfoIOS.INSTANCE;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4249constructorimpl = Result.m4249constructorimpl(SubscriptionBillingPlanTypeIOS.INSTANCE.fromJson(str6));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                    objM4249constructorimpl = null;
                }
                SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS2 = (SubscriptionBillingPlanTypeIOS) objM4249constructorimpl;
                if (subscriptionBillingPlanTypeIOS2 == null) {
                    subscriptionBillingPlanTypeIOS2 = SubscriptionBillingPlanTypeIOS.Unknown;
                }
                subscriptionBillingPlanTypeIOS = subscriptionBillingPlanTypeIOS2;
            } else {
                subscriptionBillingPlanTypeIOS = null;
            }
            Object obj10 = json.get("renewalDate");
            Number number2 = obj10 instanceof Number ? (Number) obj10 : null;
            Double dValueOf2 = number2 != null ? Double.valueOf(number2.doubleValue()) : null;
            Object obj11 = json.get("renewalOfferId");
            String str7 = obj11 instanceof String ? (String) obj11 : null;
            Object obj12 = json.get("renewalOfferType");
            String str8 = obj12 instanceof String ? (String) obj12 : null;
            Object obj13 = json.get("willAutoRenew");
            Boolean bool2 = obj13 instanceof Boolean ? (Boolean) obj13 : null;
            return new RenewalInfoIOS(str, renewalCommitmentInfoIOSFromJson, str2, dValueOf, bool, str3, str4, str5, subscriptionBillingPlanTypeIOS, dValueOf2, str7, str8, bool2 != null ? bool2.booleanValue() : false);
        }
    }

    public final Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[14];
        pairArr[0] = TuplesKt.to("__typename", "RenewalInfoIOS");
        pairArr[1] = TuplesKt.to("autoRenewPreference", this.autoRenewPreference);
        RenewalCommitmentInfoIOS renewalCommitmentInfoIOS = this.commitmentInfo;
        pairArr[2] = TuplesKt.to("commitmentInfo", renewalCommitmentInfoIOS != null ? renewalCommitmentInfoIOS.toJson() : null);
        pairArr[3] = TuplesKt.to("expirationReason", this.expirationReason);
        pairArr[4] = TuplesKt.to("gracePeriodExpirationDate", this.gracePeriodExpirationDate);
        pairArr[5] = TuplesKt.to("isInBillingRetry", this.isInBillingRetry);
        pairArr[6] = TuplesKt.to("jsonRepresentation", this.jsonRepresentation);
        pairArr[7] = TuplesKt.to("pendingUpgradeProductId", this.pendingUpgradeProductId);
        pairArr[8] = TuplesKt.to("priceIncreaseStatus", this.priceIncreaseStatus);
        SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS = this.renewalBillingPlanType;
        pairArr[9] = TuplesKt.to("renewalBillingPlanType", subscriptionBillingPlanTypeIOS != null ? subscriptionBillingPlanTypeIOS.toJson() : null);
        pairArr[10] = TuplesKt.to("renewalDate", this.renewalDate);
        pairArr[11] = TuplesKt.to("renewalOfferId", this.renewalOfferId);
        pairArr[12] = TuplesKt.to("renewalOfferType", this.renewalOfferType);
        pairArr[13] = TuplesKt.to("willAutoRenew", Boolean.valueOf(this.willAutoRenew));
        return MapsKt.mapOf(pairArr);
    }
}
