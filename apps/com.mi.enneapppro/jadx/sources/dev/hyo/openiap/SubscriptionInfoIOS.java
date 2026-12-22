package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0001%BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JM\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006&"}, d2 = {"Ldev/hyo/openiap/SubscriptionInfoIOS;", "", "introductoryOffer", "Ldev/hyo/openiap/SubscriptionOfferIOS;", "pricingTerms", "", "Ldev/hyo/openiap/SubscriptionPricingTermsIOS;", "promotionalOffers", "subscriptionGroupId", "", Constants.GP_IAP_SUBSCRIPTION_PERIOD, "Ldev/hyo/openiap/SubscriptionPeriodValueIOS;", "<init>", "(Ldev/hyo/openiap/SubscriptionOfferIOS;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionPeriodValueIOS;)V", "getIntroductoryOffer", "()Ldev/hyo/openiap/SubscriptionOfferIOS;", "getPricingTerms", "()Ljava/util/List;", "getPromotionalOffers", "getSubscriptionGroupId", "()Ljava/lang/String;", "getSubscriptionPeriod", "()Ldev/hyo/openiap/SubscriptionPeriodValueIOS;", "toJson", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SubscriptionInfoIOS {
    private final SubscriptionOfferIOS introductoryOffer;
    private final List<SubscriptionPricingTermsIOS> pricingTerms;
    private final List<SubscriptionOfferIOS> promotionalOffers;
    private final String subscriptionGroupId;
    private final SubscriptionPeriodValueIOS subscriptionPeriod;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriptionInfoIOS copy$default(SubscriptionInfoIOS subscriptionInfoIOS, SubscriptionOfferIOS subscriptionOfferIOS, List list, List list2, String str, SubscriptionPeriodValueIOS subscriptionPeriodValueIOS, int i, Object obj) {
        if ((i & 1) != 0) {
            subscriptionOfferIOS = subscriptionInfoIOS.introductoryOffer;
        }
        if ((i & 2) != 0) {
            list = subscriptionInfoIOS.pricingTerms;
        }
        List list3 = list;
        if ((i & 4) != 0) {
            list2 = subscriptionInfoIOS.promotionalOffers;
        }
        List list4 = list2;
        if ((i & 8) != 0) {
            str = subscriptionInfoIOS.subscriptionGroupId;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            subscriptionPeriodValueIOS = subscriptionInfoIOS.subscriptionPeriod;
        }
        return subscriptionInfoIOS.copy(subscriptionOfferIOS, list3, list4, str2, subscriptionPeriodValueIOS);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SubscriptionOfferIOS getIntroductoryOffer() {
        return this.introductoryOffer;
    }

    public final List<SubscriptionPricingTermsIOS> component2() {
        return this.pricingTerms;
    }

    public final List<SubscriptionOfferIOS> component3() {
        return this.promotionalOffers;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubscriptionGroupId() {
        return this.subscriptionGroupId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SubscriptionPeriodValueIOS getSubscriptionPeriod() {
        return this.subscriptionPeriod;
    }

    public final SubscriptionInfoIOS copy(SubscriptionOfferIOS introductoryOffer, List<SubscriptionPricingTermsIOS> pricingTerms, List<SubscriptionOfferIOS> promotionalOffers, String subscriptionGroupId, SubscriptionPeriodValueIOS subscriptionPeriod) {
        Intrinsics.checkNotNullParameter(subscriptionGroupId, "subscriptionGroupId");
        Intrinsics.checkNotNullParameter(subscriptionPeriod, "subscriptionPeriod");
        return new SubscriptionInfoIOS(introductoryOffer, pricingTerms, promotionalOffers, subscriptionGroupId, subscriptionPeriod);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionInfoIOS)) {
            return false;
        }
        SubscriptionInfoIOS subscriptionInfoIOS = (SubscriptionInfoIOS) other;
        return Intrinsics.areEqual(this.introductoryOffer, subscriptionInfoIOS.introductoryOffer) && Intrinsics.areEqual(this.pricingTerms, subscriptionInfoIOS.pricingTerms) && Intrinsics.areEqual(this.promotionalOffers, subscriptionInfoIOS.promotionalOffers) && Intrinsics.areEqual(this.subscriptionGroupId, subscriptionInfoIOS.subscriptionGroupId) && Intrinsics.areEqual(this.subscriptionPeriod, subscriptionInfoIOS.subscriptionPeriod);
    }

    public int hashCode() {
        SubscriptionOfferIOS subscriptionOfferIOS = this.introductoryOffer;
        int iHashCode = (subscriptionOfferIOS == null ? 0 : subscriptionOfferIOS.hashCode()) * 31;
        List<SubscriptionPricingTermsIOS> list = this.pricingTerms;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<SubscriptionOfferIOS> list2 = this.promotionalOffers;
        return ((((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.subscriptionGroupId.hashCode()) * 31) + this.subscriptionPeriod.hashCode();
    }

    public String toString() {
        return "SubscriptionInfoIOS(introductoryOffer=" + this.introductoryOffer + ", pricingTerms=" + this.pricingTerms + ", promotionalOffers=" + this.promotionalOffers + ", subscriptionGroupId=" + this.subscriptionGroupId + ", subscriptionPeriod=" + this.subscriptionPeriod + ")";
    }

    public SubscriptionInfoIOS(SubscriptionOfferIOS subscriptionOfferIOS, List<SubscriptionPricingTermsIOS> list, List<SubscriptionOfferIOS> list2, String subscriptionGroupId, SubscriptionPeriodValueIOS subscriptionPeriod) {
        Intrinsics.checkNotNullParameter(subscriptionGroupId, "subscriptionGroupId");
        Intrinsics.checkNotNullParameter(subscriptionPeriod, "subscriptionPeriod");
        this.introductoryOffer = subscriptionOfferIOS;
        this.pricingTerms = list;
        this.promotionalOffers = list2;
        this.subscriptionGroupId = subscriptionGroupId;
        this.subscriptionPeriod = subscriptionPeriod;
    }

    public /* synthetic */ SubscriptionInfoIOS(SubscriptionOfferIOS subscriptionOfferIOS, List list, List list2, String str, SubscriptionPeriodValueIOS subscriptionPeriodValueIOS, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : subscriptionOfferIOS, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, str, subscriptionPeriodValueIOS);
    }

    public final SubscriptionOfferIOS getIntroductoryOffer() {
        return this.introductoryOffer;
    }

    public final List<SubscriptionPricingTermsIOS> getPricingTerms() {
        return this.pricingTerms;
    }

    public final List<SubscriptionOfferIOS> getPromotionalOffers() {
        return this.promotionalOffers;
    }

    public final String getSubscriptionGroupId() {
        return this.subscriptionGroupId;
    }

    public final SubscriptionPeriodValueIOS getSubscriptionPeriod() {
        return this.subscriptionPeriod;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/SubscriptionInfoIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/SubscriptionInfoIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SubscriptionInfoIOS fromJson(Map<String, ? extends Object> json) {
            ArrayList arrayList;
            ArrayList arrayList2;
            SubscriptionPeriodValueIOS subscriptionPeriodValueIOSFromJson;
            SubscriptionOfferIOS subscriptionOfferIOSFromJson;
            SubscriptionPricingTermsIOS subscriptionPricingTermsIOSFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("introductoryOffer");
            Map<String, ? extends Object> map = obj instanceof Map ? (Map) obj : null;
            SubscriptionOfferIOS subscriptionOfferIOSFromJson2 = map != null ? SubscriptionOfferIOS.INSTANCE.fromJson(map) : null;
            Object obj2 = json.get("pricingTerms");
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list) {
                    Map<String, ? extends Object> map2 = obj3 instanceof Map ? (Map) obj3 : null;
                    if (map2 == null || (subscriptionPricingTermsIOSFromJson = SubscriptionPricingTermsIOS.INSTANCE.fromJson(map2)) == null) {
                        throw new IllegalArgumentException("Missing required object for SubscriptionPricingTermsIOS");
                    }
                    if (subscriptionPricingTermsIOSFromJson != null) {
                        arrayList3.add(subscriptionPricingTermsIOSFromJson);
                    }
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            Object obj4 = json.get("promotionalOffers");
            List list2 = obj4 instanceof List ? (List) obj4 : null;
            if (list2 != null) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj5 : list2) {
                    Map<String, ? extends Object> map3 = obj5 instanceof Map ? (Map) obj5 : null;
                    if (map3 == null || (subscriptionOfferIOSFromJson = SubscriptionOfferIOS.INSTANCE.fromJson(map3)) == null) {
                        throw new IllegalArgumentException("Missing required object for SubscriptionOfferIOS");
                    }
                    if (subscriptionOfferIOSFromJson != null) {
                        arrayList4.add(subscriptionOfferIOSFromJson);
                    }
                }
                arrayList2 = arrayList4;
            } else {
                arrayList2 = null;
            }
            Object obj6 = json.get("subscriptionGroupId");
            String str = obj6 instanceof String ? (String) obj6 : null;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            Object obj7 = json.get(Constants.GP_IAP_SUBSCRIPTION_PERIOD);
            Map<String, ? extends Object> map4 = obj7 instanceof Map ? (Map) obj7 : null;
            if (map4 != null && (subscriptionPeriodValueIOSFromJson = SubscriptionPeriodValueIOS.INSTANCE.fromJson(map4)) != null) {
                return new SubscriptionInfoIOS(subscriptionOfferIOSFromJson2, arrayList, arrayList2, str2, subscriptionPeriodValueIOSFromJson);
            }
            throw new IllegalArgumentException("Missing required object for SubscriptionPeriodValueIOS");
        }
    }

    public final Map<String, Object> toJson() {
        ArrayList arrayList;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("__typename", "SubscriptionInfoIOS");
        SubscriptionOfferIOS subscriptionOfferIOS = this.introductoryOffer;
        ArrayList arrayList2 = null;
        pairArr[1] = TuplesKt.to("introductoryOffer", subscriptionOfferIOS != null ? subscriptionOfferIOS.toJson() : null);
        List<SubscriptionPricingTermsIOS> list = this.pricingTerms;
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
        pairArr[2] = TuplesKt.to("pricingTerms", arrayList);
        List<SubscriptionOfferIOS> list3 = this.promotionalOffers;
        if (list3 != null) {
            List<SubscriptionOfferIOS> list4 = list3;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((SubscriptionOfferIOS) it2.next()).toJson());
            }
            arrayList2 = arrayList4;
        }
        pairArr[3] = TuplesKt.to("promotionalOffers", arrayList2);
        pairArr[4] = TuplesKt.to("subscriptionGroupId", this.subscriptionGroupId);
        pairArr[5] = TuplesKt.to(Constants.GP_IAP_SUBSCRIPTION_PERIOD, this.subscriptionPeriod.toJson());
        return MapsKt.mapOf(pairArr);
    }
}
