package com.margelo.nitro.iap;

import dev.hyo.openiap.DiscountAmountAndroid;
import dev.hyo.openiap.DiscountDisplayInfoAndroid;
import dev.hyo.openiap.DiscountOffer;
import dev.hyo.openiap.LimitedQuantityInfoAndroid;
import dev.hyo.openiap.PreorderDetailsAndroid;
import dev.hyo.openiap.ProductAndroidOneTimePurchaseOfferDetail;
import dev.hyo.openiap.ProductCommon;
import dev.hyo.openiap.ProductSubscriptionAndroidOfferDetails;
import dev.hyo.openiap.RentalDetailsAndroid;
import dev.hyo.openiap.SubscriptionOffer;
import dev.hyo.openiap.ValidTimeWindowAndroid;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ProductSerialization.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0000\u001a*\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\b0\u0001H\u0000\u001a*\u0010\t\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\u0001H\u0000\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0000\u001a\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u0010H\u0000\u001a(\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0002\u001a\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0004H\u0002¨\u0006\u0012"}, d2 = {"legacySubscriptionOfferMaps", "", "", "", "", "offers", "Ldev/hyo/openiap/ProductSubscriptionAndroidOfferDetails;", "subscriptionOfferMaps", "Ldev/hyo/openiap/SubscriptionOffer;", "discountOfferMaps", "Ldev/hyo/openiap/DiscountOffer;", "toNitroOneTimePurchaseOfferDetail", "Lcom/margelo/nitro/iap/NitroOneTimePurchaseOfferDetail;", "Ldev/hyo/openiap/ProductAndroidOneTimePurchaseOfferDetail;", "nitroDebugDescription", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "Ldev/hyo/openiap/ProductCommon;", "withoutTypeNames", "react-native-iap_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ProductSerializationKt {
    public static final List<Map<String, Object>> legacySubscriptionOfferMaps(List<ProductSubscriptionAndroidOfferDetails> offers) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        List<ProductSubscriptionAndroidOfferDetails> list = offers;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(withoutTypeNames((Map<String, ? extends Object>) ((ProductSubscriptionAndroidOfferDetails) it.next()).toJson()));
        }
        return arrayList;
    }

    public static final List<Map<String, Object>> subscriptionOfferMaps(List<SubscriptionOffer> offers) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        List<SubscriptionOffer> list = offers;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(withoutTypeNames((Map<String, ? extends Object>) ((SubscriptionOffer) it.next()).toJson()));
        }
        return arrayList;
    }

    public static final List<Map<String, Object>> discountOfferMaps(List<DiscountOffer> offers) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        List<DiscountOffer> list = offers;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(withoutTypeNames((Map<String, ? extends Object>) ((DiscountOffer) it.next()).toJson()));
        }
        return arrayList;
    }

    public static final NitroOneTimePurchaseOfferDetail toNitroOneTimePurchaseOfferDetail(ProductAndroidOneTimePurchaseOfferDetail productAndroidOneTimePurchaseOfferDetail) {
        Variant_NullType_NitroDiscountDisplayInfoAndroid.Second second;
        Variant_NullType_NitroValidTimeWindowAndroid.Second second2;
        Variant_NullType_NitroRentalDetailsAndroid.Second second3;
        Intrinsics.checkNotNullParameter(productAndroidOneTimePurchaseOfferDetail, "<this>");
        String formattedPrice = productAndroidOneTimePurchaseOfferDetail.getFormattedPrice();
        String priceAmountMicros = productAndroidOneTimePurchaseOfferDetail.getPriceAmountMicros();
        String priceCurrencyCode = productAndroidOneTimePurchaseOfferDetail.getPriceCurrencyCode();
        String offerId = productAndroidOneTimePurchaseOfferDetail.getOfferId();
        Variant_NullType_String.Second second4 = offerId != null ? new Variant_NullType_String.Second(offerId) : null;
        String offerToken = productAndroidOneTimePurchaseOfferDetail.getOfferToken();
        String[] strArr = (String[]) productAndroidOneTimePurchaseOfferDetail.getOfferTags().toArray(new String[0]);
        String fullPriceMicros = productAndroidOneTimePurchaseOfferDetail.getFullPriceMicros();
        Variant_NullType_String.Second second5 = fullPriceMicros != null ? new Variant_NullType_String.Second(fullPriceMicros) : null;
        String purchaseOptionId = productAndroidOneTimePurchaseOfferDetail.getPurchaseOptionId();
        Variant_NullType_String.Second second6 = purchaseOptionId != null ? new Variant_NullType_String.Second(purchaseOptionId) : null;
        DiscountDisplayInfoAndroid discountDisplayInfo = productAndroidOneTimePurchaseOfferDetail.getDiscountDisplayInfo();
        if (discountDisplayInfo != null) {
            Integer percentageDiscount = discountDisplayInfo.getPercentageDiscount();
            Variant_NullType_Double.Second second7 = percentageDiscount != null ? new Variant_NullType_Double.Second(percentageDiscount.intValue()) : null;
            DiscountAmountAndroid discountAmount = discountDisplayInfo.getDiscountAmount();
            second = new Variant_NullType_NitroDiscountDisplayInfoAndroid.Second(new NitroDiscountDisplayInfoAndroid(discountAmount != null ? new Variant_NullType_NitroDiscountAmountAndroid.Second(new NitroDiscountAmountAndroid(discountAmount.getDiscountAmountMicros(), discountAmount.getFormattedDiscountAmount())) : null, second7));
        } else {
            second = null;
        }
        ValidTimeWindowAndroid validTimeWindow = productAndroidOneTimePurchaseOfferDetail.getValidTimeWindow();
        if (validTimeWindow != null) {
            second2 = new Variant_NullType_NitroValidTimeWindowAndroid.Second(new NitroValidTimeWindowAndroid(validTimeWindow.getEndTimeMillis(), validTimeWindow.getStartTimeMillis()));
        } else {
            second2 = null;
        }
        LimitedQuantityInfoAndroid limitedQuantityInfo = productAndroidOneTimePurchaseOfferDetail.getLimitedQuantityInfo();
        Variant_NullType_NitroLimitedQuantityInfoAndroid.Second second8 = limitedQuantityInfo != null ? new Variant_NullType_NitroLimitedQuantityInfoAndroid.Second(new NitroLimitedQuantityInfoAndroid(limitedQuantityInfo.getMaximumQuantity(), limitedQuantityInfo.getRemainingQuantity())) : null;
        PreorderDetailsAndroid preorderDetailsAndroid = productAndroidOneTimePurchaseOfferDetail.getPreorderDetailsAndroid();
        Variant_NullType_NitroPreorderDetailsAndroid.Second second9 = preorderDetailsAndroid != null ? new Variant_NullType_NitroPreorderDetailsAndroid.Second(new NitroPreorderDetailsAndroid(preorderDetailsAndroid.getPreorderPresaleEndTimeMillis(), preorderDetailsAndroid.getPreorderReleaseTimeMillis())) : null;
        RentalDetailsAndroid rentalDetailsAndroid = productAndroidOneTimePurchaseOfferDetail.getRentalDetailsAndroid();
        if (rentalDetailsAndroid != null) {
            String rentalExpirationPeriod = rentalDetailsAndroid.getRentalExpirationPeriod();
            second3 = new Variant_NullType_NitroRentalDetailsAndroid.Second(new NitroRentalDetailsAndroid(rentalExpirationPeriod != null ? new Variant_NullType_String.Second(rentalExpirationPeriod) : null, rentalDetailsAndroid.getRentalPeriod()));
        } else {
            second3 = null;
        }
        return new NitroOneTimePurchaseOfferDetail(second, formattedPrice, second5, second8, second4, strArr, offerToken, second9, priceAmountMicros, priceCurrencyCode, second6, second3, second2);
    }

    public static final Variant_NullType_String nitroDebugDescription(ProductCommon productCommon) {
        Intrinsics.checkNotNullParameter(productCommon, "<this>");
        String debugDescription = productCommon.getDebugDescription();
        return debugDescription != null ? new Variant_NullType_String.Second(debugDescription) : null;
    }

    private static final Map<String, Object> withoutTypeNames(Map<String, ? extends Object> map) {
        Set<Map.Entry<String, ? extends Object>> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (!Intrinsics.areEqual(((Map.Entry) obj).getKey(), "__typename")) {
                arrayList.add(obj);
            }
        }
        ArrayList<Map.Entry> arrayList2 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Map.Entry entry : arrayList2) {
            Pair pair = TuplesKt.to((String) entry.getKey(), withoutTypeNames(entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    private static final Object withoutTypeNames(Object obj) {
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                return obj;
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(withoutTypeNames(it.next()));
            }
            return arrayList;
        }
        Set setEntrySet = ((Map) obj).entrySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setEntrySet) {
            if (!Intrinsics.areEqual(((Map.Entry) obj2).getKey(), "__typename")) {
                arrayList2.add(obj2);
            }
        }
        ArrayList<Map.Entry> arrayList3 = arrayList2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
        for (Map.Entry entry : arrayList3) {
            Pair pair = TuplesKt.to(String.valueOf(entry.getKey()), withoutTypeNames(entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
