package dev.hyo.openiap.helpers;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.QueryPurchasesParams;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import dev.hyo.openiap.OpenIapError;
import dev.hyo.openiap.OpenIapErrorExtensionsKt;
import dev.hyo.openiap.Purchase;
import dev.hyo.openiap.PurchaseAndroid;
import dev.hyo.openiap.utils.BillingConverters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Helpers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a6\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010\f\u001a>\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u000b\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010\u0010\u001a¡\u0001\u0010\u0011\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2 \b\u0002\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001d\u0012\u0004\u0012\u00020\u00010\u001c2\u0018\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00120\u001fH\u0000¢\u0006\u0002\u0010 \u001a\"\u0010!\u001a\u0004\u0018\u00010\u000f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00052\b\u0010$\u001a\u0004\u0018\u00010\u000fH\u0000\u001aJ\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020(2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0080@¢\u0006\u0002\u0010)\u001aD\u0010*\u001a\u00020+2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020(2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0080@¢\u0006\u0002\u0010)¨\u0006,"}, d2 = {"isRetriablePurchaseQueryResponse", "", "responseCode", "", "restorePurchases", "", "Ldev/hyo/openiap/Purchase;", "client", "Lcom/android/billingclient/api/BillingClient;", "operations", "Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry;", "includeSuspended", "(Lcom/android/billingclient/api/BillingClient;Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", InAppPurchaseConstants.METHOD_QUERY_PURCHASES, "productType", "", "(Lcom/android/billingclient/api/BillingClient;Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAlreadyOwnedPurchases", "", "skus", "basePlanIdsBySku", "", "purchasedSinceMillis", "", "maxAttempts", "retryDelayMillis", "", "scheduleRetry", "Lkotlin/Function2;", "Lkotlin/Function0;", "onResult", "Lkotlin/Function1;", "(Lcom/android/billingclient/api/BillingClient;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Double;IJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "resolveBasePlanIdForOfferToken", "offers", "Ldev/hyo/openiap/helpers/SubscriptionBasePlanOffer;", "requestedOfferToken", "queryProductDetails", "Lcom/android/billingclient/api/ProductDetails;", "productManager", "Ldev/hyo/openiap/helpers/ProductManager;", "(Lcom/android/billingclient/api/BillingClient;Ldev/hyo/openiap/helpers/ProductManager;Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryProductDetailsWithStatus", "Ldev/hyo/openiap/helpers/ProductQueryResult;", "openiap_playRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class HelpersKt {

    /* JADX INFO: renamed from: dev.hyo.openiap.helpers.HelpersKt$restorePurchases$1, reason: invalid class name */
    /* JADX INFO: compiled from: Helpers.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.helpers.HelpersKt", f = "Helpers.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {30, 31}, m = "restorePurchases", n = {"client", "operations", "purchases", "includeSuspended", "client", "operations", "purchases", "includeSuspended"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HelpersKt.restorePurchases(null, null, false, this);
        }
    }

    private static final boolean isRetriablePurchaseQueryResponse(int i) {
        return i == -1 || i == 2 || i == 6 || i == 12;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object restorePurchases(BillingClient billingClient, ActiveStoreOperationRegistry<BillingClient> activeStoreOperationRegistry, boolean z, Continuation<? super List<? extends Purchase>> continuation) throws OpenIapError.NotPrepared {
        AnonymousClass1 anonymousClass1;
        BillingClient billingClient2;
        Collection collection;
        ActiveStoreOperationRegistry<BillingClient> activeStoreOperationRegistry2;
        List list;
        List list2;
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
        Object objQueryPurchases = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                z = anonymousClass1.Z$0;
                collection = (Collection) anonymousClass1.L$3;
                list = (List) anonymousClass1.L$2;
                activeStoreOperationRegistry2 = (ActiveStoreOperationRegistry) anonymousClass1.L$1;
                billingClient2 = (BillingClient) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objQueryPurchases);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = anonymousClass1.Z$0;
                list2 = (Collection) anonymousClass1.L$3;
                list = (List) anonymousClass1.L$2;
                ResultKt.throwOnFailure(objQueryPurchases);
            }
            CollectionsKt.addAll(list2, (Iterable) objQueryPurchases);
            return list;
        }
        ResultKt.throwOnFailure(objQueryPurchases);
        if (billingClient == null || !billingClient.isReady()) {
            throw OpenIapError.NotPrepared.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = arrayList;
        anonymousClass1.L$0 = billingClient;
        anonymousClass1.L$1 = activeStoreOperationRegistry;
        anonymousClass1.L$2 = arrayList;
        anonymousClass1.L$3 = arrayList2;
        anonymousClass1.Z$0 = z;
        anonymousClass1.label = 1;
        Object objQueryPurchases$default = queryPurchases$default(billingClient, activeStoreOperationRegistry, BillingClient.ProductType.INAPP, false, anonymousClass1, 8, null);
        if (objQueryPurchases$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        billingClient2 = billingClient;
        collection = arrayList2;
        activeStoreOperationRegistry2 = activeStoreOperationRegistry;
        list = arrayList;
        objQueryPurchases = objQueryPurchases$default;
        CollectionsKt.addAll(collection, (Iterable) objQueryPurchases);
        list2 = list;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(billingClient2);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(activeStoreOperationRegistry2);
        anonymousClass1.L$2 = list;
        anonymousClass1.L$3 = list2;
        anonymousClass1.Z$0 = z;
        anonymousClass1.label = 2;
        objQueryPurchases = queryPurchases(billingClient2, activeStoreOperationRegistry2, BillingClient.ProductType.SUBS, z, anonymousClass1);
        if (objQueryPurchases == coroutine_suspended) {
            return coroutine_suspended;
        }
        CollectionsKt.addAll(list2, (Iterable) objQueryPurchases);
        return list;
    }

    public static /* synthetic */ Object restorePurchases$default(BillingClient billingClient, ActiveStoreOperationRegistry activeStoreOperationRegistry, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return restorePurchases(billingClient, activeStoreOperationRegistry, z, continuation);
    }

    public static /* synthetic */ Object queryPurchases$default(BillingClient billingClient, ActiveStoreOperationRegistry activeStoreOperationRegistry, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return queryPurchases(billingClient, activeStoreOperationRegistry, str, z, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object queryPurchases(final BillingClient billingClient, ActiveStoreOperationRegistry<BillingClient> activeStoreOperationRegistry, final String str, boolean z, Continuation<? super List<? extends Purchase>> continuation) throws OpenIapError.NotPrepared {
        if (billingClient == null) {
            throw OpenIapError.NotPrepared.INSTANCE;
        }
        if (!billingClient.isReady()) {
            throw OpenIapError.NotPrepared.INSTANCE;
        }
        QueryPurchasesParams.Builder productType = QueryPurchasesParams.newBuilder().setProductType(str);
        Intrinsics.checkNotNullExpressionValue(productType, "setProductType(...)");
        if (Intrinsics.areEqual(str, BillingClient.ProductType.SUBS) && z) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m4249constructorimpl(productType.getClass().getMethod("setIncludeSuspended", Boolean.TYPE).invoke(productType, Boxing.boxBoolean(true)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
        }
        final QueryPurchasesParams queryPurchasesParamsBuild = productType.build();
        Intrinsics.checkNotNullExpressionValue(queryPurchasesParamsBuild, "build(...)");
        return activeStoreOperationRegistry.await(billingClient, new Function1() { // from class: dev.hyo.openiap.helpers.HelpersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HelpersKt.queryPurchases$lambda$3(billingClient, queryPurchasesParamsBuild, str, (ActiveStoreOperationCompletion) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit queryPurchases$lambda$3(BillingClient billingClient, QueryPurchasesParams queryPurchasesParams, final String str, final ActiveStoreOperationCompletion operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        billingClient.queryPurchasesAsync(queryPurchasesParams, new PurchasesResponseListener() { // from class: dev.hyo.openiap.helpers.HelpersKt$$ExternalSyntheticLambda1
            @Override // com.android.billingclient.api.PurchasesResponseListener
            public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                HelpersKt.queryPurchases$lambda$3$lambda$2(operation, str, billingResult, list);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryPurchases$lambda$3$lambda$2(ActiveStoreOperationCompletion activeStoreOperationCompletion, String str, BillingResult result, List purchaseList) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(purchaseList, "purchaseList");
        if (result.getResponseCode() == 0) {
            List<com.android.billingclient.api.Purchase> list = purchaseList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (com.android.billingclient.api.Purchase purchase : list) {
                BillingConverters billingConverters = BillingConverters.INSTANCE;
                Intrinsics.checkNotNull(purchase);
                arrayList.add(billingConverters.toPurchase(purchase, str, null));
            }
            ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, arrayList, null, 2, null);
            return;
        }
        ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, OpenIapErrorExtensionsKt.toOpenIapError(result), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean queryAlreadyOwnedPurchases$lambda$4(long j, Function0 retry) {
        Intrinsics.checkNotNullParameter(retry, "retry");
        retry.invoke();
        return true;
    }

    public static final void queryAlreadyOwnedPurchases(BillingClient billingClient, String productType, List<String> skus, Map<String, String> basePlanIdsBySku, Double d, int i, long j, Function2<? super Long, ? super Function0<Unit>, Boolean> scheduleRetry, Function1<? super List<? extends Purchase>, Unit> onResult) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(skus, "skus");
        Intrinsics.checkNotNullParameter(basePlanIdsBySku, "basePlanIdsBySku");
        Intrinsics.checkNotNullParameter(scheduleRetry, "scheduleRetry");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Set set = CollectionsKt.toSet(skus);
        if (billingClient == null || set.isEmpty() || i < 1) {
            onResult.invoke(CollectionsKt.emptyList());
            return;
        }
        QueryPurchasesParams queryPurchasesParamsBuild = QueryPurchasesParams.newBuilder().setProductType(productType).build();
        Intrinsics.checkNotNullExpressionValue(queryPurchasesParamsBuild, "build(...)");
        queryAlreadyOwnedPurchases$query(billingClient, queryPurchasesParamsBuild, onResult, i, scheduleRetry, j, d, set, productType, basePlanIdsBySku, 1);
    }

    private static final void queryAlreadyOwnedPurchases$query(final BillingClient billingClient, final QueryPurchasesParams queryPurchasesParams, final Function1<? super List<? extends Purchase>, Unit> function1, final int i, final Function2<? super Long, ? super Function0<Unit>, Boolean> function2, final long j, final Double d, final Set<String> set, final String str, final Map<String, String> map, final int i2) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            billingClient.queryPurchasesAsync(queryPurchasesParams, new PurchasesResponseListener() { // from class: dev.hyo.openiap.helpers.HelpersKt$$ExternalSyntheticLambda3
                @Override // com.android.billingclient.api.PurchasesResponseListener
                public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                    HelpersKt.queryAlreadyOwnedPurchases$query$lambda$10(atomicBoolean, i2, i, function1, function2, j, d, set, str, map, billingClient, queryPurchasesParams, billingResult, list);
                }
            });
        } catch (Exception unused) {
            if (atomicBoolean.compareAndSet(false, true)) {
                function1.invoke(CollectionsKt.emptyList());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5 A[SYNTHETIC] */
    public static final void queryAlreadyOwnedPurchases$query$lambda$10(AtomicBoolean atomicBoolean, final int i, final int i2, final Function1 function1, final Function2 function2, final long j, final Double d, final Set set, final String str, final Map map, final BillingClient billingClient, final QueryPurchasesParams queryPurchasesParams, BillingResult result, List purchaseList) {
        Object next;
        Object objM4249constructorimpl;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(purchaseList, "purchaseList");
        if (atomicBoolean.compareAndSet(false, true)) {
            if (result.getResponseCode() != 0) {
                if (i < i2 && isRetriablePurchaseQueryResponse(result.getResponseCode())) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4249constructorimpl = Result.m4249constructorimpl(Boolean.valueOf(((Boolean) function2.invoke(Long.valueOf(j), new Function0() { // from class: dev.hyo.openiap.helpers.HelpersKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HelpersKt.queryAlreadyOwnedPurchases$query$lambda$10$lambda$6$lambda$5(i, billingClient, queryPurchasesParams, function1, i2, function2, j, d, set, str, map);
                            }
                        })).booleanValue()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                        objM4249constructorimpl = false;
                    }
                    if (((Boolean) objM4249constructorimpl).booleanValue()) {
                        return;
                    }
                    function1.invoke(CollectionsKt.emptyList());
                    return;
                }
                function1.invoke(CollectionsKt.emptyList());
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = purchaseList.iterator();
            while (it.hasNext()) {
                com.android.billingclient.api.Purchase purchase = (com.android.billingclient.api.Purchase) it.next();
                PurchaseAndroid purchase2 = null;
                if (d == null || purchase.getPurchaseTime() >= d.doubleValue()) {
                    List<String> products = purchase.getProducts();
                    Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
                    Iterator<T> it2 = products.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!set.contains((String) next));
                    String str2 = (String) next;
                    if (str2 != null) {
                        BillingConverters billingConverters = BillingConverters.INSTANCE;
                        Intrinsics.checkNotNull(purchase);
                        purchase2 = billingConverters.toPurchase(purchase, str, (String) map.get(str2));
                    }
                    if (purchase2 != null) {
                        arrayList.add(purchase2);
                    }
                }
                if (purchase2 != null) {
                    arrayList.add(purchase2);
                }
            }
            function1.invoke(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit queryAlreadyOwnedPurchases$query$lambda$10$lambda$6$lambda$5(int i, BillingClient billingClient, QueryPurchasesParams queryPurchasesParams, Function1 function1, int i2, Function2 function2, long j, Double d, Set set, String str, Map map) {
        queryAlreadyOwnedPurchases$query(billingClient, queryPurchasesParams, function1, i2, function2, j, d, set, str, map, i + 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    public static final String resolveBasePlanIdForOfferToken(List<SubscriptionBasePlanOffer> offers, String str) {
        String basePlanId;
        Object next;
        Intrinsics.checkNotNullParameter(offers, "offers");
        if (str != null) {
            Iterator<T> it = offers.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((SubscriptionBasePlanOffer) next).getOfferToken(), str));
            SubscriptionBasePlanOffer subscriptionBasePlanOffer = (SubscriptionBasePlanOffer) next;
            if (subscriptionBasePlanOffer != null) {
                basePlanId = subscriptionBasePlanOffer.getBasePlanId();
            } else {
                basePlanId = null;
            }
        } else {
            basePlanId = null;
        }
        if (basePlanId != null) {
            return basePlanId;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = offers.iterator();
        while (it2.hasNext()) {
            String basePlanId2 = ((SubscriptionBasePlanOffer) it2.next()).getBasePlanId();
            if (basePlanId2 == null || StringsKt.isBlank(basePlanId2)) {
                basePlanId2 = null;
            }
            if (basePlanId2 != null) {
                arrayList.add(basePlanId2);
            }
        }
        return (String) CollectionsKt.singleOrNull(CollectionsKt.distinct(arrayList));
    }

    public static final Object queryProductDetails(BillingClient billingClient, ProductManager productManager, ActiveStoreOperationRegistry<BillingClient> activeStoreOperationRegistry, List<String> list, String str, Continuation<? super List<ProductDetails>> continuation) throws OpenIapError.NotPrepared {
        if (billingClient == null) {
            throw OpenIapError.NotPrepared.INSTANCE;
        }
        if (!billingClient.isReady()) {
            throw OpenIapError.NotPrepared.INSTANCE;
        }
        return productManager.getOrQuery(billingClient, list, str, activeStoreOperationRegistry, continuation);
    }

    public static final Object queryProductDetailsWithStatus(BillingClient billingClient, ProductManager productManager, ActiveStoreOperationRegistry<BillingClient> activeStoreOperationRegistry, List<String> list, String str, Continuation<? super ProductQueryResult> continuation) throws OpenIapError.NotPrepared {
        if (billingClient == null) {
            throw OpenIapError.NotPrepared.INSTANCE;
        }
        if (!billingClient.isReady()) {
            throw OpenIapError.NotPrepared.INSTANCE;
        }
        return productManager.getOrQueryWithStatus(billingClient, list, str, activeStoreOperationRegistry, continuation);
    }
}
