package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010$\n\u0002\b\u0012\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0001:B{\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010)J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010!J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0084\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\rHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006;"}, d2 = {"Ldev/hyo/openiap/RequestSubscriptionIosProps;", "", "advancedCommerceData", "", "andDangerouslyFinishTransactionAutomatically", "", "appAccountToken", "billingPlanType", "Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;", "compactJWS", "promotionalOfferJWS", "Ldev/hyo/openiap/PromotionalOfferJWSInputIOS;", FirebaseAnalytics.Param.QUANTITY, "", "sku", "winBackOffer", "Ldev/hyo/openiap/WinBackOfferInputIOS;", "withOffer", "Ldev/hyo/openiap/DiscountOfferInputIOS;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;Ljava/lang/String;Ldev/hyo/openiap/PromotionalOfferJWSInputIOS;Ljava/lang/Integer;Ljava/lang/String;Ldev/hyo/openiap/WinBackOfferInputIOS;Ldev/hyo/openiap/DiscountOfferInputIOS;)V", "getAdvancedCommerceData", "()Ljava/lang/String;", "getAndDangerouslyFinishTransactionAutomatically", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAppAccountToken", "getBillingPlanType", "()Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;", "getCompactJWS", "getPromotionalOfferJWS", "()Ldev/hyo/openiap/PromotionalOfferJWSInputIOS;", "getQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSku", "getWinBackOffer", "()Ldev/hyo/openiap/WinBackOfferInputIOS;", "getWithOffer", "()Ldev/hyo/openiap/DiscountOfferInputIOS;", "toJson", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;Ljava/lang/String;Ldev/hyo/openiap/PromotionalOfferJWSInputIOS;Ljava/lang/Integer;Ljava/lang/String;Ldev/hyo/openiap/WinBackOfferInputIOS;Ldev/hyo/openiap/DiscountOfferInputIOS;)Ldev/hyo/openiap/RequestSubscriptionIosProps;", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RequestSubscriptionIosProps {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String advancedCommerceData;
    private final Boolean andDangerouslyFinishTransactionAutomatically;
    private final String appAccountToken;
    private final SubscriptionBillingPlanTypeIOS billingPlanType;
    private final String compactJWS;
    private final PromotionalOfferJWSInputIOS promotionalOfferJWS;
    private final Integer quantity;
    private final String sku;
    private final WinBackOfferInputIOS winBackOffer;
    private final DiscountOfferInputIOS withOffer;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdvancedCommerceData() {
        return this.advancedCommerceData;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DiscountOfferInputIOS getWithOffer() {
        return this.withOffer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAndDangerouslyFinishTransactionAutomatically() {
        return this.andDangerouslyFinishTransactionAutomatically;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppAccountToken() {
        return this.appAccountToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SubscriptionBillingPlanTypeIOS getBillingPlanType() {
        return this.billingPlanType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCompactJWS() {
        return this.compactJWS;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PromotionalOfferJWSInputIOS getPromotionalOfferJWS() {
        return this.promotionalOfferJWS;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final WinBackOfferInputIOS getWinBackOffer() {
        return this.winBackOffer;
    }

    public final RequestSubscriptionIosProps copy(String advancedCommerceData, Boolean andDangerouslyFinishTransactionAutomatically, String appAccountToken, SubscriptionBillingPlanTypeIOS billingPlanType, String compactJWS, PromotionalOfferJWSInputIOS promotionalOfferJWS, Integer quantity, String sku, WinBackOfferInputIOS winBackOffer, DiscountOfferInputIOS withOffer) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return new RequestSubscriptionIosProps(advancedCommerceData, andDangerouslyFinishTransactionAutomatically, appAccountToken, billingPlanType, compactJWS, promotionalOfferJWS, quantity, sku, winBackOffer, withOffer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestSubscriptionIosProps)) {
            return false;
        }
        RequestSubscriptionIosProps requestSubscriptionIosProps = (RequestSubscriptionIosProps) other;
        return Intrinsics.areEqual(this.advancedCommerceData, requestSubscriptionIosProps.advancedCommerceData) && Intrinsics.areEqual(this.andDangerouslyFinishTransactionAutomatically, requestSubscriptionIosProps.andDangerouslyFinishTransactionAutomatically) && Intrinsics.areEqual(this.appAccountToken, requestSubscriptionIosProps.appAccountToken) && this.billingPlanType == requestSubscriptionIosProps.billingPlanType && Intrinsics.areEqual(this.compactJWS, requestSubscriptionIosProps.compactJWS) && Intrinsics.areEqual(this.promotionalOfferJWS, requestSubscriptionIosProps.promotionalOfferJWS) && Intrinsics.areEqual(this.quantity, requestSubscriptionIosProps.quantity) && Intrinsics.areEqual(this.sku, requestSubscriptionIosProps.sku) && Intrinsics.areEqual(this.winBackOffer, requestSubscriptionIosProps.winBackOffer) && Intrinsics.areEqual(this.withOffer, requestSubscriptionIosProps.withOffer);
    }

    public int hashCode() {
        String str = this.advancedCommerceData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.andDangerouslyFinishTransactionAutomatically;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.appAccountToken;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS = this.billingPlanType;
        int iHashCode4 = (iHashCode3 + (subscriptionBillingPlanTypeIOS == null ? 0 : subscriptionBillingPlanTypeIOS.hashCode())) * 31;
        String str3 = this.compactJWS;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PromotionalOfferJWSInputIOS promotionalOfferJWSInputIOS = this.promotionalOfferJWS;
        int iHashCode6 = (iHashCode5 + (promotionalOfferJWSInputIOS == null ? 0 : promotionalOfferJWSInputIOS.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode7 = (((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31) + this.sku.hashCode()) * 31;
        WinBackOfferInputIOS winBackOfferInputIOS = this.winBackOffer;
        int iHashCode8 = (iHashCode7 + (winBackOfferInputIOS == null ? 0 : winBackOfferInputIOS.hashCode())) * 31;
        DiscountOfferInputIOS discountOfferInputIOS = this.withOffer;
        return iHashCode8 + (discountOfferInputIOS != null ? discountOfferInputIOS.hashCode() : 0);
    }

    public String toString() {
        return "RequestSubscriptionIosProps(advancedCommerceData=" + this.advancedCommerceData + ", andDangerouslyFinishTransactionAutomatically=" + this.andDangerouslyFinishTransactionAutomatically + ", appAccountToken=" + this.appAccountToken + ", billingPlanType=" + this.billingPlanType + ", compactJWS=" + this.compactJWS + ", promotionalOfferJWS=" + this.promotionalOfferJWS + ", quantity=" + this.quantity + ", sku=" + this.sku + ", winBackOffer=" + this.winBackOffer + ", withOffer=" + this.withOffer + ")";
    }

    public RequestSubscriptionIosProps(String str, Boolean bool, String str2, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, String str3, PromotionalOfferJWSInputIOS promotionalOfferJWSInputIOS, Integer num, String sku, WinBackOfferInputIOS winBackOfferInputIOS, DiscountOfferInputIOS discountOfferInputIOS) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.advancedCommerceData = str;
        this.andDangerouslyFinishTransactionAutomatically = bool;
        this.appAccountToken = str2;
        this.billingPlanType = subscriptionBillingPlanTypeIOS;
        this.compactJWS = str3;
        this.promotionalOfferJWS = promotionalOfferJWSInputIOS;
        this.quantity = num;
        this.sku = sku;
        this.winBackOffer = winBackOfferInputIOS;
        this.withOffer = discountOfferInputIOS;
    }

    public /* synthetic */ RequestSubscriptionIosProps(String str, Boolean bool, String str2, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, String str3, PromotionalOfferJWSInputIOS promotionalOfferJWSInputIOS, Integer num, String str4, WinBackOfferInputIOS winBackOfferInputIOS, DiscountOfferInputIOS discountOfferInputIOS, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : subscriptionBillingPlanTypeIOS, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : promotionalOfferJWSInputIOS, (i & 64) != 0 ? null : num, str4, (i & 256) != 0 ? null : winBackOfferInputIOS, (i & 512) != 0 ? null : discountOfferInputIOS);
    }

    public final String getAdvancedCommerceData() {
        return this.advancedCommerceData;
    }

    public final Boolean getAndDangerouslyFinishTransactionAutomatically() {
        return this.andDangerouslyFinishTransactionAutomatically;
    }

    public final String getAppAccountToken() {
        return this.appAccountToken;
    }

    public final SubscriptionBillingPlanTypeIOS getBillingPlanType() {
        return this.billingPlanType;
    }

    public final String getCompactJWS() {
        return this.compactJWS;
    }

    public final PromotionalOfferJWSInputIOS getPromotionalOfferJWS() {
        return this.promotionalOfferJWS;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final String getSku() {
        return this.sku;
    }

    public final WinBackOfferInputIOS getWinBackOffer() {
        return this.winBackOffer;
    }

    public final DiscountOfferInputIOS getWithOffer() {
        return this.withOffer;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/RequestSubscriptionIosProps$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/RequestSubscriptionIosProps;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RequestSubscriptionIosProps fromJson(Map<String, ? extends Object> json) {
            SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS;
            Object objM4249constructorimpl;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("advancedCommerceData");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = json.get("andDangerouslyFinishTransactionAutomatically");
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            Object obj3 = json.get("appAccountToken");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = json.get("billingPlanType");
            String str3 = obj4 instanceof String ? (String) obj4 : null;
            if (str3 != null) {
                Companion companion = RequestSubscriptionIosProps.INSTANCE;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4249constructorimpl = Result.m4249constructorimpl(SubscriptionBillingPlanTypeIOS.INSTANCE.fromJson(str3));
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
            Object obj5 = json.get("compactJWS");
            String str4 = obj5 instanceof String ? (String) obj5 : null;
            Object obj6 = json.get("promotionalOfferJWS");
            Map<String, ? extends Object> map = obj6 instanceof Map ? (Map) obj6 : null;
            PromotionalOfferJWSInputIOS promotionalOfferJWSInputIOSFromJson = map != null ? PromotionalOfferJWSInputIOS.INSTANCE.fromJson(map) : null;
            Object obj7 = json.get(FirebaseAnalytics.Param.QUANTITY);
            Number number = obj7 instanceof Number ? (Number) obj7 : null;
            Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
            Object obj8 = json.get("sku");
            String str5 = obj8 instanceof String ? (String) obj8 : null;
            Object obj9 = json.get("winBackOffer");
            Map<String, ? extends Object> map2 = obj9 instanceof Map ? (Map) obj9 : null;
            WinBackOfferInputIOS winBackOfferInputIOSFromJson = map2 != null ? WinBackOfferInputIOS.INSTANCE.fromJson(map2) : null;
            Object obj10 = json.get("withOffer");
            Map<String, ? extends Object> map3 = obj10 instanceof Map ? (Map) obj10 : null;
            DiscountOfferInputIOS discountOfferInputIOSFromJson = map3 != null ? DiscountOfferInputIOS.INSTANCE.fromJson(map3) : null;
            if (str5 == null) {
                return null;
            }
            return new RequestSubscriptionIosProps(str, bool, str2, subscriptionBillingPlanTypeIOS, str4, promotionalOfferJWSInputIOSFromJson, numValueOf, str5, winBackOfferInputIOSFromJson, discountOfferInputIOSFromJson);
        }
    }

    public final Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("advancedCommerceData", this.advancedCommerceData);
        pairArr[1] = TuplesKt.to("andDangerouslyFinishTransactionAutomatically", this.andDangerouslyFinishTransactionAutomatically);
        pairArr[2] = TuplesKt.to("appAccountToken", this.appAccountToken);
        SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS = this.billingPlanType;
        pairArr[3] = TuplesKt.to("billingPlanType", subscriptionBillingPlanTypeIOS != null ? subscriptionBillingPlanTypeIOS.toJson() : null);
        pairArr[4] = TuplesKt.to("compactJWS", this.compactJWS);
        PromotionalOfferJWSInputIOS promotionalOfferJWSInputIOS = this.promotionalOfferJWS;
        pairArr[5] = TuplesKt.to("promotionalOfferJWS", promotionalOfferJWSInputIOS != null ? promotionalOfferJWSInputIOS.toJson() : null);
        pairArr[6] = TuplesKt.to(FirebaseAnalytics.Param.QUANTITY, this.quantity);
        pairArr[7] = TuplesKt.to("sku", this.sku);
        WinBackOfferInputIOS winBackOfferInputIOS = this.winBackOffer;
        pairArr[8] = TuplesKt.to("winBackOffer", winBackOfferInputIOS != null ? winBackOfferInputIOS.toJson() : null);
        DiscountOfferInputIOS discountOfferInputIOS = this.withOffer;
        pairArr[9] = TuplesKt.to("withOffer", discountOfferInputIOS != null ? discountOfferInputIOS.toJson() : null);
        return MapsKt.mapOf(pairArr);
    }
}
