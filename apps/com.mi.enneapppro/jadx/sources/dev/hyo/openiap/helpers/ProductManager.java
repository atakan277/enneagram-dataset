package dev.hyo.openiap.helpers;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.UnfetchedProduct;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.soloader.Elf64;
import dev.hyo.openiap.OpenIapError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ProductManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fJ\u0006\u0010\u0010\u001a\u00020\rJ@\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017H\u0086@¢\u0006\u0002\u0010\u0018J:\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017H\u0086@¢\u0006\u0002\u0010\u0018R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Ldev/hyo/openiap/helpers/ProductManager;", "", "<init>", "()V", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ldev/hyo/openiap/helpers/ProductManager$CacheKey;", "Lcom/android/billingclient/api/ProductDetails;", "get", "productId", "", "productType", "putAll", "", "details", "", "clear", "getOrQuery", "", "client", "Lcom/android/billingclient/api/BillingClient;", InAppPurchaseConstants.PRODUCT_IDS, "operations", "Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry;", "(Lcom/android/billingclient/api/BillingClient;Ljava/util/List;Ljava/lang/String;Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrQueryWithStatus", "Ldev/hyo/openiap/helpers/ProductQueryResult;", "CacheKey", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProductManager {
    public static final int $stable = 8;
    private final ConcurrentHashMap<CacheKey, ProductDetails> cache = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: dev.hyo.openiap.helpers.ProductManager$getOrQuery$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProductManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.helpers.ProductManager", f = "ProductManager.kt", i = {0, 0, 0, 0}, l = {Elf64.Ehdr.E_EHSIZE}, m = "getOrQuery", n = {"client", InAppPurchaseConstants.PRODUCT_IDS, "productType", "operations"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProductManager.this.getOrQuery(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: ProductManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Ldev/hyo/openiap/helpers/ProductManager$CacheKey;", "", "productId", "", "productType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getProductType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class CacheKey {
        private final String productId;
        private final String productType;

        public static /* synthetic */ CacheKey copy$default(CacheKey cacheKey, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cacheKey.productId;
            }
            if ((i & 2) != 0) {
                str2 = cacheKey.productType;
            }
            return cacheKey.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductType() {
            return this.productType;
        }

        public final CacheKey copy(String productId, String productType) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(productType, "productType");
            return new CacheKey(productId, productType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheKey)) {
                return false;
            }
            CacheKey cacheKey = (CacheKey) other;
            return Intrinsics.areEqual(this.productId, cacheKey.productId) && Intrinsics.areEqual(this.productType, cacheKey.productType);
        }

        public int hashCode() {
            return (this.productId.hashCode() * 31) + this.productType.hashCode();
        }

        public String toString() {
            return "CacheKey(productId=" + this.productId + ", productType=" + this.productType + ")";
        }

        public CacheKey(String productId, String productType) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(productType, "productType");
            this.productId = productId;
            this.productType = productType;
        }

        public final String getProductId() {
            return this.productId;
        }

        public final String getProductType() {
            return this.productType;
        }
    }

    public final ProductDetails get(String productId, String productType) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productType, "productType");
        return this.cache.get(new CacheKey(productId, productType));
    }

    public final ProductDetails get(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        ProductDetails productDetails = get(productId, BillingClient.ProductType.SUBS);
        return productDetails == null ? get(productId, BillingClient.ProductType.INAPP) : productDetails;
    }

    public final void putAll(Collection<ProductDetails> details) {
        Intrinsics.checkNotNullParameter(details, "details");
        for (ProductDetails productDetails : details) {
            ConcurrentHashMap<CacheKey, ProductDetails> concurrentHashMap = this.cache;
            String productId = productDetails.getProductId();
            Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
            String productType = productDetails.getProductType();
            Intrinsics.checkNotNullExpressionValue(productType, "getProductType(...)");
            concurrentHashMap.put(new CacheKey(productId, productType), productDetails);
        }
    }

    public final void clear() {
        this.cache.clear();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getOrQuery(BillingClient billingClient, List<String> list, String str, ActiveStoreOperationRegistry<BillingClient> activeStoreOperationRegistry, Continuation<? super List<ProductDetails>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object orQueryWithStatus = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(orQueryWithStatus);
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(list);
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(activeStoreOperationRegistry);
            anonymousClass2.label = 1;
            orQueryWithStatus = getOrQueryWithStatus(billingClient, list, str, activeStoreOperationRegistry, anonymousClass2);
            if (orQueryWithStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orQueryWithStatus);
        }
        return ((ProductQueryResult) orQueryWithStatus).getProductDetails();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object getOrQueryWithStatus(final BillingClient billingClient, final List<String> list, final String str, ActiveStoreOperationRegistry<BillingClient> activeStoreOperationRegistry, Continuation<? super ProductQueryResult> continuation) {
        if (list.isEmpty()) {
            return new ProductQueryResult(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        final List listDistinct = CollectionsKt.distinct(list);
        List list2 = listDistinct;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(str).build());
        }
        final QueryProductDetailsParams queryProductDetailsParamsBuild = QueryProductDetailsParams.newBuilder().setProductList(arrayList).build();
        Intrinsics.checkNotNullExpressionValue(queryProductDetailsParamsBuild, "build(...)");
        return activeStoreOperationRegistry.await(billingClient, new Function1() { // from class: dev.hyo.openiap.helpers.ProductManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProductManager.getOrQueryWithStatus$lambda$5(billingClient, queryProductDetailsParamsBuild, listDistinct, str, list, this, (ActiveStoreOperationCompletion) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrQueryWithStatus$lambda$5(BillingClient billingClient, QueryProductDetailsParams queryProductDetailsParams, final List list, final String str, final List list2, final ProductManager productManager, final ActiveStoreOperationCompletion operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        billingClient.queryProductDetailsAsync(queryProductDetailsParams, new ProductDetailsResponseListener() { // from class: dev.hyo.openiap.helpers.ProductManager$$ExternalSyntheticLambda2
            @Override // com.android.billingclient.api.ProductDetailsResponseListener
            public final void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
                ProductManager.getOrQueryWithStatus$lambda$5$lambda$4(operation, list, str, list2, productManager, billingResult, queryProductDetailsResult);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getOrQueryWithStatus$lambda$5$lambda$4(ActiveStoreOperationCompletion activeStoreOperationCompletion, final List list, final String str, List list2, final ProductManager productManager, BillingResult billingResult, QueryProductDetailsResult result) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        Intrinsics.checkNotNullParameter(result, "result");
        if (billingResult.getResponseCode() != 0) {
            OpenIapError.QueryProduct.Companion companion = OpenIapError.QueryProduct.INSTANCE;
            Integer numValueOf = Integer.valueOf(billingResult.getResponseCode());
            String debugMessage = billingResult.getDebugMessage();
            List<ProductDetails> productDetailsList = result.getProductDetailsList();
            ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, companion.withDiagnostics(numValueOf, debugMessage, list, str, Boolean.valueOf(productDetailsList == null || productDetailsList.isEmpty())), null, 2, null);
            return;
        }
        final List<ProductDetails> productDetailsList2 = result.getProductDetailsList();
        if (productDetailsList2 == null) {
            productDetailsList2 = CollectionsKt.emptyList();
        }
        List<ProductDetails> list3 = productDetailsList2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
        for (Object obj : list3) {
            linkedHashMap.put(((ProductDetails) obj).getProductId(), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ProductDetails productDetails = (ProductDetails) linkedHashMap.get((String) it.next());
            if (productDetails != null) {
                arrayList.add(productDetails);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<UnfetchedProduct> unfetchedProductList = result.getUnfetchedProductList();
        if (unfetchedProductList == null) {
            unfetchedProductList = CollectionsKt.emptyList();
        }
        activeStoreOperationCompletion.succeed(new ProductQueryResult(arrayList2, unfetchedProductList), new Function0() { // from class: dev.hyo.openiap.helpers.ProductManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProductManager.getOrQueryWithStatus$lambda$5$lambda$4$lambda$3(list, productManager, productDetailsList2, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrQueryWithStatus$lambda$5$lambda$4$lambda$3(List list, ProductManager productManager, List list2, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            productManager.cache.remove(new CacheKey((String) it.next(), str));
        }
        productManager.putAll(list2);
        return Unit.INSTANCE;
    }
}
