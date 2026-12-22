package dev.hyo.openiap.helpers;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Helpers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Ldev/hyo/openiap/helpers/SubscriptionBasePlanOffer;", "", "offerToken", "", Constants.GP_IAP_BASE_PLAN_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOfferToken", "()Ljava/lang/String;", "getBasePlanId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SubscriptionBasePlanOffer {
    public static final int $stable = 0;
    private final String basePlanId;
    private final String offerToken;

    public static /* synthetic */ SubscriptionBasePlanOffer copy$default(SubscriptionBasePlanOffer subscriptionBasePlanOffer, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subscriptionBasePlanOffer.offerToken;
        }
        if ((i & 2) != 0) {
            str2 = subscriptionBasePlanOffer.basePlanId;
        }
        return subscriptionBasePlanOffer.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferToken() {
        return this.offerToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBasePlanId() {
        return this.basePlanId;
    }

    public final SubscriptionBasePlanOffer copy(String offerToken, String basePlanId) {
        return new SubscriptionBasePlanOffer(offerToken, basePlanId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionBasePlanOffer)) {
            return false;
        }
        SubscriptionBasePlanOffer subscriptionBasePlanOffer = (SubscriptionBasePlanOffer) other;
        return Intrinsics.areEqual(this.offerToken, subscriptionBasePlanOffer.offerToken) && Intrinsics.areEqual(this.basePlanId, subscriptionBasePlanOffer.basePlanId);
    }

    public int hashCode() {
        String str = this.offerToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.basePlanId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SubscriptionBasePlanOffer(offerToken=" + this.offerToken + ", basePlanId=" + this.basePlanId + ")";
    }

    public SubscriptionBasePlanOffer(String str, String str2) {
        this.offerToken = str;
        this.basePlanId = str2;
    }

    public final String getOfferToken() {
        return this.offerToken;
    }

    public final String getBasePlanId() {
        return this.basePlanId;
    }
}
