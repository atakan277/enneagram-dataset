package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NitroRenewalInfoIOS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0001=B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010+\u001a\u00020,H\u0016J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J£\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010;\u001a\u00020<HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010!R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001a¨\u0006>"}, d2 = {"Lcom/margelo/nitro/iap/NitroRenewalInfoIOS;", "", "willAutoRenew", "", "autoRenewPreference", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "commitmentInfo", "Lcom/margelo/nitro/iap/Variant_NullType_RenewalCommitmentInfoIOS;", "pendingUpgradeProductId", "renewalDate", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "expirationReason", "isInBillingRetry", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "gracePeriodExpirationDate", "priceIncreaseStatus", "renewalBillingPlanType", "Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "renewalOfferType", "renewalOfferId", "jsonRepresentation", "<init>", "(ZLcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_RenewalCommitmentInfoIOS;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;)V", "getWillAutoRenew", "()Z", "getAutoRenewPreference", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getCommitmentInfo", "()Lcom/margelo/nitro/iap/Variant_NullType_RenewalCommitmentInfoIOS;", "getPendingUpgradeProductId", "getRenewalDate", "()Lcom/margelo/nitro/iap/Variant_NullType_Double;", "getExpirationReason", "()Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "getGracePeriodExpirationDate", "getPriceIncreaseStatus", "getRenewalBillingPlanType", "()Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "getRenewalOfferType", "getRenewalOfferId", "getJsonRepresentation", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroRenewalInfoIOS {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_String autoRenewPreference;
    private final Variant_NullType_RenewalCommitmentInfoIOS commitmentInfo;
    private final Variant_NullType_String expirationReason;
    private final Variant_NullType_Double gracePeriodExpirationDate;
    private final Variant_NullType_Boolean isInBillingRetry;
    private final Variant_NullType_String jsonRepresentation;
    private final Variant_NullType_String pendingUpgradeProductId;
    private final Variant_NullType_String priceIncreaseStatus;
    private final SubscriptionBillingPlanTypeIOS renewalBillingPlanType;
    private final Variant_NullType_Double renewalDate;
    private final Variant_NullType_String renewalOfferId;
    private final Variant_NullType_String renewalOfferType;
    private final boolean willAutoRenew;

    @JvmStatic
    private static final NitroRenewalInfoIOS fromCpp(boolean z, Variant_NullType_String variant_NullType_String, Variant_NullType_RenewalCommitmentInfoIOS variant_NullType_RenewalCommitmentInfoIOS, Variant_NullType_String variant_NullType_String2, Variant_NullType_Double variant_NullType_Double, Variant_NullType_String variant_NullType_String3, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_Double variant_NullType_Double2, Variant_NullType_String variant_NullType_String4, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7) {
        return INSTANCE.fromCpp(z, variant_NullType_String, variant_NullType_RenewalCommitmentInfoIOS, variant_NullType_String2, variant_NullType_Double, variant_NullType_String3, variant_NullType_Boolean, variant_NullType_Double2, variant_NullType_String4, subscriptionBillingPlanTypeIOS, variant_NullType_String5, variant_NullType_String6, variant_NullType_String7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getWillAutoRenew() {
        return this.willAutoRenew;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final SubscriptionBillingPlanTypeIOS getRenewalBillingPlanType() {
        return this.renewalBillingPlanType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Variant_NullType_String getRenewalOfferType() {
        return this.renewalOfferType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Variant_NullType_String getRenewalOfferId() {
        return this.renewalOfferId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Variant_NullType_String getJsonRepresentation() {
        return this.jsonRepresentation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getAutoRenewPreference() {
        return this.autoRenewPreference;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_RenewalCommitmentInfoIOS getCommitmentInfo() {
        return this.commitmentInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Variant_NullType_String getPendingUpgradeProductId() {
        return this.pendingUpgradeProductId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Variant_NullType_Double getRenewalDate() {
        return this.renewalDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Variant_NullType_String getExpirationReason() {
        return this.expirationReason;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Variant_NullType_Boolean getIsInBillingRetry() {
        return this.isInBillingRetry;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Variant_NullType_Double getGracePeriodExpirationDate() {
        return this.gracePeriodExpirationDate;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Variant_NullType_String getPriceIncreaseStatus() {
        return this.priceIncreaseStatus;
    }

    public final NitroRenewalInfoIOS copy(boolean willAutoRenew, Variant_NullType_String autoRenewPreference, Variant_NullType_RenewalCommitmentInfoIOS commitmentInfo, Variant_NullType_String pendingUpgradeProductId, Variant_NullType_Double renewalDate, Variant_NullType_String expirationReason, Variant_NullType_Boolean isInBillingRetry, Variant_NullType_Double gracePeriodExpirationDate, Variant_NullType_String priceIncreaseStatus, SubscriptionBillingPlanTypeIOS renewalBillingPlanType, Variant_NullType_String renewalOfferType, Variant_NullType_String renewalOfferId, Variant_NullType_String jsonRepresentation) {
        return new NitroRenewalInfoIOS(willAutoRenew, autoRenewPreference, commitmentInfo, pendingUpgradeProductId, renewalDate, expirationReason, isInBillingRetry, gracePeriodExpirationDate, priceIncreaseStatus, renewalBillingPlanType, renewalOfferType, renewalOfferId, jsonRepresentation);
    }

    public String toString() {
        return "NitroRenewalInfoIOS(willAutoRenew=" + this.willAutoRenew + ", autoRenewPreference=" + this.autoRenewPreference + ", commitmentInfo=" + this.commitmentInfo + ", pendingUpgradeProductId=" + this.pendingUpgradeProductId + ", renewalDate=" + this.renewalDate + ", expirationReason=" + this.expirationReason + ", isInBillingRetry=" + this.isInBillingRetry + ", gracePeriodExpirationDate=" + this.gracePeriodExpirationDate + ", priceIncreaseStatus=" + this.priceIncreaseStatus + ", renewalBillingPlanType=" + this.renewalBillingPlanType + ", renewalOfferType=" + this.renewalOfferType + ", renewalOfferId=" + this.renewalOfferId + ", jsonRepresentation=" + this.jsonRepresentation + ")";
    }

    public NitroRenewalInfoIOS(boolean z, Variant_NullType_String variant_NullType_String, Variant_NullType_RenewalCommitmentInfoIOS variant_NullType_RenewalCommitmentInfoIOS, Variant_NullType_String variant_NullType_String2, Variant_NullType_Double variant_NullType_Double, Variant_NullType_String variant_NullType_String3, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_Double variant_NullType_Double2, Variant_NullType_String variant_NullType_String4, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7) {
        this.willAutoRenew = z;
        this.autoRenewPreference = variant_NullType_String;
        this.commitmentInfo = variant_NullType_RenewalCommitmentInfoIOS;
        this.pendingUpgradeProductId = variant_NullType_String2;
        this.renewalDate = variant_NullType_Double;
        this.expirationReason = variant_NullType_String3;
        this.isInBillingRetry = variant_NullType_Boolean;
        this.gracePeriodExpirationDate = variant_NullType_Double2;
        this.priceIncreaseStatus = variant_NullType_String4;
        this.renewalBillingPlanType = subscriptionBillingPlanTypeIOS;
        this.renewalOfferType = variant_NullType_String5;
        this.renewalOfferId = variant_NullType_String6;
        this.jsonRepresentation = variant_NullType_String7;
    }

    public final boolean getWillAutoRenew() {
        return this.willAutoRenew;
    }

    public final Variant_NullType_String getAutoRenewPreference() {
        return this.autoRenewPreference;
    }

    public final Variant_NullType_RenewalCommitmentInfoIOS getCommitmentInfo() {
        return this.commitmentInfo;
    }

    public final Variant_NullType_String getPendingUpgradeProductId() {
        return this.pendingUpgradeProductId;
    }

    public final Variant_NullType_Double getRenewalDate() {
        return this.renewalDate;
    }

    public final Variant_NullType_String getExpirationReason() {
        return this.expirationReason;
    }

    public final Variant_NullType_Boolean isInBillingRetry() {
        return this.isInBillingRetry;
    }

    public final Variant_NullType_Double getGracePeriodExpirationDate() {
        return this.gracePeriodExpirationDate;
    }

    public final Variant_NullType_String getPriceIncreaseStatus() {
        return this.priceIncreaseStatus;
    }

    public final SubscriptionBillingPlanTypeIOS getRenewalBillingPlanType() {
        return this.renewalBillingPlanType;
    }

    public final Variant_NullType_String getRenewalOfferType() {
        return this.renewalOfferType;
    }

    public final Variant_NullType_String getRenewalOfferId() {
        return this.renewalOfferId;
    }

    public final Variant_NullType_String getJsonRepresentation() {
        return this.jsonRepresentation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroRenewalInfoIOS)) {
            return false;
        }
        NitroRenewalInfoIOS nitroRenewalInfoIOS = (NitroRenewalInfoIOS) other;
        return Objects.deepEquals(Boolean.valueOf(this.willAutoRenew), Boolean.valueOf(nitroRenewalInfoIOS.willAutoRenew)) && Objects.deepEquals(this.autoRenewPreference, nitroRenewalInfoIOS.autoRenewPreference) && Objects.deepEquals(this.commitmentInfo, nitroRenewalInfoIOS.commitmentInfo) && Objects.deepEquals(this.pendingUpgradeProductId, nitroRenewalInfoIOS.pendingUpgradeProductId) && Objects.deepEquals(this.renewalDate, nitroRenewalInfoIOS.renewalDate) && Objects.deepEquals(this.expirationReason, nitroRenewalInfoIOS.expirationReason) && Objects.deepEquals(this.isInBillingRetry, nitroRenewalInfoIOS.isInBillingRetry) && Objects.deepEquals(this.gracePeriodExpirationDate, nitroRenewalInfoIOS.gracePeriodExpirationDate) && Objects.deepEquals(this.priceIncreaseStatus, nitroRenewalInfoIOS.priceIncreaseStatus) && Objects.deepEquals(this.renewalBillingPlanType, nitroRenewalInfoIOS.renewalBillingPlanType) && Objects.deepEquals(this.renewalOfferType, nitroRenewalInfoIOS.renewalOfferType) && Objects.deepEquals(this.renewalOfferId, nitroRenewalInfoIOS.renewalOfferId) && Objects.deepEquals(this.jsonRepresentation, nitroRenewalInfoIOS.jsonRepresentation);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{Boolean.valueOf(this.willAutoRenew), this.autoRenewPreference, this.commitmentInfo, this.pendingUpgradeProductId, this.renewalDate, this.expirationReason, this.isInBillingRetry, this.gracePeriodExpirationDate, this.priceIncreaseStatus, this.renewalBillingPlanType, this.renewalOfferType, this.renewalOfferId, this.jsonRepresentation});
    }

    /* JADX INFO: compiled from: NitroRenewalInfoIOS.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0088\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0003¨\u0006\u0019"}, d2 = {"Lcom/margelo/nitro/iap/NitroRenewalInfoIOS$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroRenewalInfoIOS;", "willAutoRenew", "", "autoRenewPreference", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "commitmentInfo", "Lcom/margelo/nitro/iap/Variant_NullType_RenewalCommitmentInfoIOS;", "pendingUpgradeProductId", "renewalDate", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "expirationReason", "isInBillingRetry", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "gracePeriodExpirationDate", "priceIncreaseStatus", "renewalBillingPlanType", "Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "renewalOfferType", "renewalOfferId", "jsonRepresentation", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroRenewalInfoIOS fromCpp(boolean willAutoRenew, Variant_NullType_String autoRenewPreference, Variant_NullType_RenewalCommitmentInfoIOS commitmentInfo, Variant_NullType_String pendingUpgradeProductId, Variant_NullType_Double renewalDate, Variant_NullType_String expirationReason, Variant_NullType_Boolean isInBillingRetry, Variant_NullType_Double gracePeriodExpirationDate, Variant_NullType_String priceIncreaseStatus, SubscriptionBillingPlanTypeIOS renewalBillingPlanType, Variant_NullType_String renewalOfferType, Variant_NullType_String renewalOfferId, Variant_NullType_String jsonRepresentation) {
            return new NitroRenewalInfoIOS(willAutoRenew, autoRenewPreference, commitmentInfo, pendingUpgradeProductId, renewalDate, expirationReason, isInBillingRetry, gracePeriodExpirationDate, priceIncreaseStatus, renewalBillingPlanType, renewalOfferType, renewalOfferId, jsonRepresentation);
        }
    }
}
