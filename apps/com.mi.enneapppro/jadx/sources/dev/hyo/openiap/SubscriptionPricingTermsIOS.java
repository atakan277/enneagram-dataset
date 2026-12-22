package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001,BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003JM\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Ldev/hyo/openiap/SubscriptionPricingTermsIOS;", "", "billingDisplayPrice", "", Constants.GP_IAP_BILLING_PERIOD, "Ldev/hyo/openiap/SubscriptionPeriodValueIOS;", "billingPlanType", "Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;", "billingPrice", "", "commitmentInfo", "Ldev/hyo/openiap/SubscriptionCommitmentInfoIOS;", "subscriptionOffers", "", "Ldev/hyo/openiap/SubscriptionOffer;", "<init>", "(Ljava/lang/String;Ldev/hyo/openiap/SubscriptionPeriodValueIOS;Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;DLdev/hyo/openiap/SubscriptionCommitmentInfoIOS;Ljava/util/List;)V", "getBillingDisplayPrice", "()Ljava/lang/String;", "getBillingPeriod", "()Ldev/hyo/openiap/SubscriptionPeriodValueIOS;", "getBillingPlanType", "()Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;", "getBillingPrice", "()D", "getCommitmentInfo", "()Ldev/hyo/openiap/SubscriptionCommitmentInfoIOS;", "getSubscriptionOffers", "()Ljava/util/List;", "toJson", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SubscriptionPricingTermsIOS {
    private final String billingDisplayPrice;
    private final SubscriptionPeriodValueIOS billingPeriod;
    private final SubscriptionBillingPlanTypeIOS billingPlanType;
    private final double billingPrice;
    private final SubscriptionCommitmentInfoIOS commitmentInfo;
    private final List<SubscriptionOffer> subscriptionOffers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriptionPricingTermsIOS copy$default(SubscriptionPricingTermsIOS subscriptionPricingTermsIOS, String str, SubscriptionPeriodValueIOS subscriptionPeriodValueIOS, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, double d, SubscriptionCommitmentInfoIOS subscriptionCommitmentInfoIOS, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subscriptionPricingTermsIOS.billingDisplayPrice;
        }
        if ((i & 2) != 0) {
            subscriptionPeriodValueIOS = subscriptionPricingTermsIOS.billingPeriod;
        }
        SubscriptionPeriodValueIOS subscriptionPeriodValueIOS2 = subscriptionPeriodValueIOS;
        if ((i & 4) != 0) {
            subscriptionBillingPlanTypeIOS = subscriptionPricingTermsIOS.billingPlanType;
        }
        SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS2 = subscriptionBillingPlanTypeIOS;
        if ((i & 8) != 0) {
            d = subscriptionPricingTermsIOS.billingPrice;
        }
        double d2 = d;
        if ((i & 16) != 0) {
            subscriptionCommitmentInfoIOS = subscriptionPricingTermsIOS.commitmentInfo;
        }
        SubscriptionCommitmentInfoIOS subscriptionCommitmentInfoIOS2 = subscriptionCommitmentInfoIOS;
        if ((i & 32) != 0) {
            list = subscriptionPricingTermsIOS.subscriptionOffers;
        }
        return subscriptionPricingTermsIOS.copy(str, subscriptionPeriodValueIOS2, subscriptionBillingPlanTypeIOS2, d2, subscriptionCommitmentInfoIOS2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBillingDisplayPrice() {
        return this.billingDisplayPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SubscriptionPeriodValueIOS getBillingPeriod() {
        return this.billingPeriod;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SubscriptionBillingPlanTypeIOS getBillingPlanType() {
        return this.billingPlanType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getBillingPrice() {
        return this.billingPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SubscriptionCommitmentInfoIOS getCommitmentInfo() {
        return this.commitmentInfo;
    }

    public final List<SubscriptionOffer> component6() {
        return this.subscriptionOffers;
    }

    public final SubscriptionPricingTermsIOS copy(String billingDisplayPrice, SubscriptionPeriodValueIOS billingPeriod, SubscriptionBillingPlanTypeIOS billingPlanType, double billingPrice, SubscriptionCommitmentInfoIOS commitmentInfo, List<SubscriptionOffer> subscriptionOffers) {
        Intrinsics.checkNotNullParameter(billingDisplayPrice, "billingDisplayPrice");
        Intrinsics.checkNotNullParameter(billingPeriod, "billingPeriod");
        Intrinsics.checkNotNullParameter(billingPlanType, "billingPlanType");
        Intrinsics.checkNotNullParameter(commitmentInfo, "commitmentInfo");
        return new SubscriptionPricingTermsIOS(billingDisplayPrice, billingPeriod, billingPlanType, billingPrice, commitmentInfo, subscriptionOffers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionPricingTermsIOS)) {
            return false;
        }
        SubscriptionPricingTermsIOS subscriptionPricingTermsIOS = (SubscriptionPricingTermsIOS) other;
        return Intrinsics.areEqual(this.billingDisplayPrice, subscriptionPricingTermsIOS.billingDisplayPrice) && Intrinsics.areEqual(this.billingPeriod, subscriptionPricingTermsIOS.billingPeriod) && this.billingPlanType == subscriptionPricingTermsIOS.billingPlanType && Double.compare(this.billingPrice, subscriptionPricingTermsIOS.billingPrice) == 0 && Intrinsics.areEqual(this.commitmentInfo, subscriptionPricingTermsIOS.commitmentInfo) && Intrinsics.areEqual(this.subscriptionOffers, subscriptionPricingTermsIOS.subscriptionOffers);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.billingDisplayPrice.hashCode() * 31) + this.billingPeriod.hashCode()) * 31) + this.billingPlanType.hashCode()) * 31) + Double.hashCode(this.billingPrice)) * 31) + this.commitmentInfo.hashCode()) * 31;
        List<SubscriptionOffer> list = this.subscriptionOffers;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "SubscriptionPricingTermsIOS(billingDisplayPrice=" + this.billingDisplayPrice + ", billingPeriod=" + this.billingPeriod + ", billingPlanType=" + this.billingPlanType + ", billingPrice=" + this.billingPrice + ", commitmentInfo=" + this.commitmentInfo + ", subscriptionOffers=" + this.subscriptionOffers + ")";
    }

    public SubscriptionPricingTermsIOS(String billingDisplayPrice, SubscriptionPeriodValueIOS billingPeriod, SubscriptionBillingPlanTypeIOS billingPlanType, double d, SubscriptionCommitmentInfoIOS commitmentInfo, List<SubscriptionOffer> list) {
        Intrinsics.checkNotNullParameter(billingDisplayPrice, "billingDisplayPrice");
        Intrinsics.checkNotNullParameter(billingPeriod, "billingPeriod");
        Intrinsics.checkNotNullParameter(billingPlanType, "billingPlanType");
        Intrinsics.checkNotNullParameter(commitmentInfo, "commitmentInfo");
        this.billingDisplayPrice = billingDisplayPrice;
        this.billingPeriod = billingPeriod;
        this.billingPlanType = billingPlanType;
        this.billingPrice = d;
        this.commitmentInfo = commitmentInfo;
        this.subscriptionOffers = list;
    }

    public /* synthetic */ SubscriptionPricingTermsIOS(String str, SubscriptionPeriodValueIOS subscriptionPeriodValueIOS, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, double d, SubscriptionCommitmentInfoIOS subscriptionCommitmentInfoIOS, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, subscriptionPeriodValueIOS, subscriptionBillingPlanTypeIOS, d, subscriptionCommitmentInfoIOS, (i & 32) != 0 ? null : list);
    }

    public final String getBillingDisplayPrice() {
        return this.billingDisplayPrice;
    }

    public final SubscriptionPeriodValueIOS getBillingPeriod() {
        return this.billingPeriod;
    }

    public final SubscriptionBillingPlanTypeIOS getBillingPlanType() {
        return this.billingPlanType;
    }

    public final double getBillingPrice() {
        return this.billingPrice;
    }

    public final SubscriptionCommitmentInfoIOS getCommitmentInfo() {
        return this.commitmentInfo;
    }

    public final List<SubscriptionOffer> getSubscriptionOffers() {
        return this.subscriptionOffers;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/SubscriptionPricingTermsIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/SubscriptionPricingTermsIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SubscriptionPricingTermsIOS fromJson(Map<String, ? extends Object> json) {
            SubscriptionPeriodValueIOS subscriptionPeriodValueIOSFromJson;
            Object objM4249constructorimpl;
            SubscriptionCommitmentInfoIOS subscriptionCommitmentInfoIOSFromJson;
            SubscriptionOffer subscriptionOfferFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("billingDisplayPrice");
            ArrayList arrayList = null;
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            Object obj2 = json.get(Constants.GP_IAP_BILLING_PERIOD);
            Map<String, ? extends Object> map = obj2 instanceof Map ? (Map) obj2 : null;
            if (map == null || (subscriptionPeriodValueIOSFromJson = SubscriptionPeriodValueIOS.INSTANCE.fromJson(map)) == null) {
                throw new IllegalArgumentException("Missing required object for SubscriptionPeriodValueIOS");
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Object obj3 = json.get("billingPlanType");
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
            Object obj4 = json.get("billingPrice");
            Number number = obj4 instanceof Number ? (Number) obj4 : null;
            double dDoubleValue = number != null ? number.doubleValue() : 0.0d;
            Object obj5 = json.get("commitmentInfo");
            Map<String, ? extends Object> map2 = obj5 instanceof Map ? (Map) obj5 : null;
            if (map2 == null || (subscriptionCommitmentInfoIOSFromJson = SubscriptionCommitmentInfoIOS.INSTANCE.fromJson(map2)) == null) {
                throw new IllegalArgumentException("Missing required object for SubscriptionCommitmentInfoIOS");
            }
            Object obj6 = json.get("subscriptionOffers");
            List list = obj6 instanceof List ? (List) obj6 : null;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj7 : list) {
                    Map<String, ? extends Object> map3 = obj7 instanceof Map ? (Map) obj7 : null;
                    if (map3 == null || (subscriptionOfferFromJson = SubscriptionOffer.INSTANCE.fromJson(map3)) == null) {
                        throw new IllegalArgumentException("Missing required object for SubscriptionOffer");
                    }
                    if (subscriptionOfferFromJson != null) {
                        arrayList2.add(subscriptionOfferFromJson);
                    }
                }
                arrayList = arrayList2;
            }
            return new SubscriptionPricingTermsIOS(str2, subscriptionPeriodValueIOSFromJson, subscriptionBillingPlanTypeIOS2, dDoubleValue, subscriptionCommitmentInfoIOSFromJson, arrayList);
        }
    }

    public final Map<String, Object> toJson() {
        ArrayList arrayList;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("__typename", "SubscriptionPricingTermsIOS");
        pairArr[1] = TuplesKt.to("billingDisplayPrice", this.billingDisplayPrice);
        pairArr[2] = TuplesKt.to(Constants.GP_IAP_BILLING_PERIOD, this.billingPeriod.toJson());
        pairArr[3] = TuplesKt.to("billingPlanType", this.billingPlanType.toJson());
        pairArr[4] = TuplesKt.to("billingPrice", Double.valueOf(this.billingPrice));
        pairArr[5] = TuplesKt.to("commitmentInfo", this.commitmentInfo.toJson());
        List<SubscriptionOffer> list = this.subscriptionOffers;
        if (list != null) {
            List<SubscriptionOffer> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((SubscriptionOffer) it.next()).toJson());
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        pairArr[6] = TuplesKt.to("subscriptionOffers", arrayList);
        return MapsKt.mapOf(pairArr);
    }
}
