package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010$\n\u0002\b\u0012\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0001:B\u0087\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010)J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010!J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0090\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\fHÖ\u0001J\t\u00109\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0004\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\"\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006;"}, d2 = {"Ldev/hyo/openiap/RequestSubscriptionAndroidProps;", "", "developerBillingOption", "Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;", "isOfferPersonalized", "", "obfuscatedAccountId", "", "obfuscatedProfileId", "originalExternalTransactionId", "purchaseToken", "replacementMode", "", "skus", "", "subscriptionOffers", "Ldev/hyo/openiap/AndroidSubscriptionOfferInput;", "subscriptionProductReplacementParams", "Ldev/hyo/openiap/SubscriptionProductReplacementParamsAndroid;", "<init>", "(Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ldev/hyo/openiap/SubscriptionProductReplacementParamsAndroid;)V", "getDeveloperBillingOption", "()Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getObfuscatedAccountId", "()Ljava/lang/String;", "getObfuscatedProfileId", "getOriginalExternalTransactionId", "getPurchaseToken", "getReplacementMode$annotations", "()V", "getReplacementMode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSkus", "()Ljava/util/List;", "getSubscriptionOffers", "getSubscriptionProductReplacementParams", "()Ldev/hyo/openiap/SubscriptionProductReplacementParamsAndroid;", "toJson", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ldev/hyo/openiap/SubscriptionProductReplacementParamsAndroid;)Ldev/hyo/openiap/RequestSubscriptionAndroidProps;", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RequestSubscriptionAndroidProps {
    private final DeveloperBillingOptionParamsAndroid developerBillingOption;
    private final Boolean isOfferPersonalized;
    private final String obfuscatedAccountId;
    private final String obfuscatedProfileId;
    private final String originalExternalTransactionId;
    private final String purchaseToken;
    private final Integer replacementMode;
    private final List<String> skus;
    private final List<AndroidSubscriptionOfferInput> subscriptionOffers;
    private final SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParams;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Deprecated(message = "Use subscriptionProductReplacementParams instead for item-level replacement (8.1.0+). Scheduled for removal in OpenIAP 3.0.")
    public static /* synthetic */ void getReplacementMode$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeveloperBillingOptionParamsAndroid getDeveloperBillingOption() {
        return this.developerBillingOption;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final SubscriptionProductReplacementParamsAndroid getSubscriptionProductReplacementParams() {
        return this.subscriptionProductReplacementParams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsOfferPersonalized() {
        return this.isOfferPersonalized;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getObfuscatedAccountId() {
        return this.obfuscatedAccountId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getObfuscatedProfileId() {
        return this.obfuscatedProfileId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getReplacementMode() {
        return this.replacementMode;
    }

    public final List<String> component8() {
        return this.skus;
    }

    public final List<AndroidSubscriptionOfferInput> component9() {
        return this.subscriptionOffers;
    }

    public final RequestSubscriptionAndroidProps copy(DeveloperBillingOptionParamsAndroid developerBillingOption, Boolean isOfferPersonalized, String obfuscatedAccountId, String obfuscatedProfileId, String originalExternalTransactionId, String purchaseToken, Integer replacementMode, List<String> skus, List<AndroidSubscriptionOfferInput> subscriptionOffers, SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParams) {
        Intrinsics.checkNotNullParameter(skus, "skus");
        return new RequestSubscriptionAndroidProps(developerBillingOption, isOfferPersonalized, obfuscatedAccountId, obfuscatedProfileId, originalExternalTransactionId, purchaseToken, replacementMode, skus, subscriptionOffers, subscriptionProductReplacementParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestSubscriptionAndroidProps)) {
            return false;
        }
        RequestSubscriptionAndroidProps requestSubscriptionAndroidProps = (RequestSubscriptionAndroidProps) other;
        return Intrinsics.areEqual(this.developerBillingOption, requestSubscriptionAndroidProps.developerBillingOption) && Intrinsics.areEqual(this.isOfferPersonalized, requestSubscriptionAndroidProps.isOfferPersonalized) && Intrinsics.areEqual(this.obfuscatedAccountId, requestSubscriptionAndroidProps.obfuscatedAccountId) && Intrinsics.areEqual(this.obfuscatedProfileId, requestSubscriptionAndroidProps.obfuscatedProfileId) && Intrinsics.areEqual(this.originalExternalTransactionId, requestSubscriptionAndroidProps.originalExternalTransactionId) && Intrinsics.areEqual(this.purchaseToken, requestSubscriptionAndroidProps.purchaseToken) && Intrinsics.areEqual(this.replacementMode, requestSubscriptionAndroidProps.replacementMode) && Intrinsics.areEqual(this.skus, requestSubscriptionAndroidProps.skus) && Intrinsics.areEqual(this.subscriptionOffers, requestSubscriptionAndroidProps.subscriptionOffers) && Intrinsics.areEqual(this.subscriptionProductReplacementParams, requestSubscriptionAndroidProps.subscriptionProductReplacementParams);
    }

    public int hashCode() {
        DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroid = this.developerBillingOption;
        int iHashCode = (developerBillingOptionParamsAndroid == null ? 0 : developerBillingOptionParamsAndroid.hashCode()) * 31;
        Boolean bool = this.isOfferPersonalized;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.obfuscatedAccountId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.obfuscatedProfileId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originalExternalTransactionId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.purchaseToken;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.replacementMode;
        int iHashCode7 = (((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31) + this.skus.hashCode()) * 31;
        List<AndroidSubscriptionOfferInput> list = this.subscriptionOffers;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParamsAndroid = this.subscriptionProductReplacementParams;
        return iHashCode8 + (subscriptionProductReplacementParamsAndroid != null ? subscriptionProductReplacementParamsAndroid.hashCode() : 0);
    }

    public String toString() {
        return "RequestSubscriptionAndroidProps(developerBillingOption=" + this.developerBillingOption + ", isOfferPersonalized=" + this.isOfferPersonalized + ", obfuscatedAccountId=" + this.obfuscatedAccountId + ", obfuscatedProfileId=" + this.obfuscatedProfileId + ", originalExternalTransactionId=" + this.originalExternalTransactionId + ", purchaseToken=" + this.purchaseToken + ", replacementMode=" + this.replacementMode + ", skus=" + this.skus + ", subscriptionOffers=" + this.subscriptionOffers + ", subscriptionProductReplacementParams=" + this.subscriptionProductReplacementParams + ")";
    }

    public RequestSubscriptionAndroidProps(DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroid, Boolean bool, String str, String str2, String str3, String str4, Integer num, List<String> skus, List<AndroidSubscriptionOfferInput> list, SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParamsAndroid) {
        Intrinsics.checkNotNullParameter(skus, "skus");
        this.developerBillingOption = developerBillingOptionParamsAndroid;
        this.isOfferPersonalized = bool;
        this.obfuscatedAccountId = str;
        this.obfuscatedProfileId = str2;
        this.originalExternalTransactionId = str3;
        this.purchaseToken = str4;
        this.replacementMode = num;
        this.skus = skus;
        this.subscriptionOffers = list;
        this.subscriptionProductReplacementParams = subscriptionProductReplacementParamsAndroid;
    }

    public /* synthetic */ RequestSubscriptionAndroidProps(DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroid, Boolean bool, String str, String str2, String str3, String str4, Integer num, List list, List list2, SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParamsAndroid, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : developerBillingOptionParamsAndroid, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : num, list, (i & 256) != 0 ? null : list2, (i & 512) != 0 ? null : subscriptionProductReplacementParamsAndroid);
    }

    public final DeveloperBillingOptionParamsAndroid getDeveloperBillingOption() {
        return this.developerBillingOption;
    }

    public final Boolean isOfferPersonalized() {
        return this.isOfferPersonalized;
    }

    public final String getObfuscatedAccountId() {
        return this.obfuscatedAccountId;
    }

    public final String getObfuscatedProfileId() {
        return this.obfuscatedProfileId;
    }

    public final String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final Integer getReplacementMode() {
        return this.replacementMode;
    }

    public final List<String> getSkus() {
        return this.skus;
    }

    public final List<AndroidSubscriptionOfferInput> getSubscriptionOffers() {
        return this.subscriptionOffers;
    }

    public final SubscriptionProductReplacementParamsAndroid getSubscriptionProductReplacementParams() {
        return this.subscriptionProductReplacementParams;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/RequestSubscriptionAndroidProps$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/RequestSubscriptionAndroidProps;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RequestSubscriptionAndroidProps fromJson(Map<String, ? extends Object> json) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("developerBillingOption");
            Map<String, ? extends Object> map = obj instanceof Map ? (Map) obj : null;
            DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroidFromJson = map != null ? DeveloperBillingOptionParamsAndroid.INSTANCE.fromJson(map) : null;
            Object obj2 = json.get("isOfferPersonalized");
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            Object obj3 = json.get("obfuscatedAccountId");
            String str = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = json.get("obfuscatedProfileId");
            String str2 = obj4 instanceof String ? (String) obj4 : null;
            Object obj5 = json.get("originalExternalTransactionId");
            String str3 = obj5 instanceof String ? (String) obj5 : null;
            Object obj6 = json.get("purchaseToken");
            String str4 = obj6 instanceof String ? (String) obj6 : null;
            Object obj7 = json.get("replacementMode");
            Number number = obj7 instanceof Number ? (Number) obj7 : null;
            Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
            Object obj8 = json.get("skus");
            List list = obj8 instanceof List ? (List) obj8 : null;
            if (list != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj9 : list) {
                    String str5 = obj9 instanceof String ? (String) obj9 : null;
                    if (str5 != null) {
                        arrayList3.add(str5);
                    }
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            Object obj10 = json.get("subscriptionOffers");
            List list2 = obj10 instanceof List ? (List) obj10 : null;
            if (list2 != null) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj11 : list2) {
                    Map<String, ? extends Object> map2 = obj11 instanceof Map ? (Map) obj11 : null;
                    AndroidSubscriptionOfferInput androidSubscriptionOfferInputFromJson = map2 != null ? AndroidSubscriptionOfferInput.INSTANCE.fromJson(map2) : null;
                    if (androidSubscriptionOfferInputFromJson != null) {
                        arrayList4.add(androidSubscriptionOfferInputFromJson);
                    }
                }
                arrayList2 = arrayList4;
            } else {
                arrayList2 = null;
            }
            Object obj12 = json.get("subscriptionProductReplacementParams");
            Map<String, ? extends Object> map3 = obj12 instanceof Map ? (Map) obj12 : null;
            SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParamsAndroidFromJson = map3 != null ? SubscriptionProductReplacementParamsAndroid.INSTANCE.fromJson(map3) : null;
            if (arrayList == null) {
                return null;
            }
            return new RequestSubscriptionAndroidProps(developerBillingOptionParamsAndroidFromJson, bool, str, str2, str3, str4, numValueOf, arrayList, arrayList2, subscriptionProductReplacementParamsAndroidFromJson);
        }
    }

    public final Map<String, Object> toJson() {
        ArrayList arrayList;
        Pair[] pairArr = new Pair[10];
        DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroid = this.developerBillingOption;
        pairArr[0] = TuplesKt.to("developerBillingOption", developerBillingOptionParamsAndroid != null ? developerBillingOptionParamsAndroid.toJson() : null);
        pairArr[1] = TuplesKt.to("isOfferPersonalized", this.isOfferPersonalized);
        pairArr[2] = TuplesKt.to("obfuscatedAccountId", this.obfuscatedAccountId);
        pairArr[3] = TuplesKt.to("obfuscatedProfileId", this.obfuscatedProfileId);
        pairArr[4] = TuplesKt.to("originalExternalTransactionId", this.originalExternalTransactionId);
        pairArr[5] = TuplesKt.to("purchaseToken", this.purchaseToken);
        pairArr[6] = TuplesKt.to("replacementMode", this.replacementMode);
        pairArr[7] = TuplesKt.to("skus", this.skus);
        List<AndroidSubscriptionOfferInput> list = this.subscriptionOffers;
        if (list != null) {
            List<AndroidSubscriptionOfferInput> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((AndroidSubscriptionOfferInput) it.next()).toJson());
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        pairArr[8] = TuplesKt.to("subscriptionOffers", arrayList);
        SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParamsAndroid = this.subscriptionProductReplacementParams;
        pairArr[9] = TuplesKt.to("subscriptionProductReplacementParams", subscriptionProductReplacementParamsAndroid != null ? subscriptionProductReplacementParamsAndroid.toJson() : null);
        return MapsKt.mapOf(pairArr);
    }
}
