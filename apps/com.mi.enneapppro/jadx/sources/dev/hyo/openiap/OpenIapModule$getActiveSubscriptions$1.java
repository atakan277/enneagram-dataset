package dev.hyo.openiap;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.ProductDetails;
import dev.hyo.openiap.helpers.HelpersKt;
import dev.hyo.openiap.helpers.SubscriptionBasePlanOffer;
import dev.hyo.openiap.utils.BillingConvertersKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "Ldev/hyo/openiap/ActiveSubscription;", "subscriptionIds", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$getActiveSubscriptions$1", f = "OpenIapModule.kt", i = {0}, l = {970}, m = "invokeSuspend", n = {"subscriptionIds"}, s = {"L$0"})
final class OpenIapModule$getActiveSubscriptions$1 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super List<? extends ActiveSubscription>>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$getActiveSubscriptions$1(OpenIapModule openIapModule, Continuation<? super OpenIapModule$getActiveSubscriptions$1> continuation) {
        super(2, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenIapModule$getActiveSubscriptions$1 openIapModule$getActiveSubscriptions$1 = new OpenIapModule$getActiveSubscriptions$1(this.this$0, continuation);
        openIapModule$getActiveSubscriptions$1.L$0 = obj;
        return openIapModule$getActiveSubscriptions$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super List<? extends ActiveSubscription>> continuation) {
        return invoke2((List<String>) list, (Continuation<? super List<ActiveSubscription>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<String> list, Continuation<? super List<ActiveSubscription>> continuation) {
        return ((OpenIapModule$getActiveSubscriptions$1) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$getActiveSubscriptions$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Ldev/hyo/openiap/ActiveSubscription;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$getActiveSubscriptions$1$1", f = "OpenIapModule.kt", i = {0, 1, 1, 1, 1, 1}, l = {972, 999}, m = "invokeSuspend", n = {"client", "client", "androidPurchases", "ids", "filtered", "productIdsNeedingDetails"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ActiveSubscription>>, Object> {
        final /* synthetic */ List<String> $subscriptionIds;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ OpenIapModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OpenIapModule openIapModule, List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = openIapModule;
            this.$subscriptionIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$subscriptionIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ActiveSubscription>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<ActiveSubscription>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ActiveSubscription>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:82:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:84:0x020f  */
        /* JADX WARN: Code duplicated, block: B:85:0x0214  */
        /* JADX WARN: Code duplicated, block: B:87:0x0217  */
        /* JADX WARN: Code duplicated, block: B:91:0x0232 A[LOOP:1: B:89:0x022c->B:91:0x0232, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:97:0x0288  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared, OpenIapError.ServiceDisconnected {
            BillingClient billingClient;
            Object objQueryPurchases$default;
            List list;
            List list2;
            OpenIapModule openIapModule;
            ArrayList arrayList;
            ProductDetails productDetails;
            List<ProductDetails.SubscriptionOfferDetails> listEmptyList;
            ArrayList arrayList2;
            String strResolveBasePlanIdForOfferToken;
            ActiveSubscription activeSubscription;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    billingClient = this.this$0.billingClient;
                    if (billingClient == null) {
                        throw OpenIapError.NotPrepared.INSTANCE;
                    }
                    this.L$0 = billingClient;
                    this.label = 1;
                    objQueryPurchases$default = HelpersKt.queryPurchases$default(billingClient, this.this$0.activeOperations, BillingClient.ProductType.SUBS, false, this, 8, null);
                    if (objQueryPurchases$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list2 = (List) this.L$3;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Exception e) {
                            e = e;
                            OpenIapLog.INSTANCE.warn("Failed to query ProductDetails for missing products: " + e.getMessage(), "OpenIapModule");
                        }
                        list = list2;
                        List<PurchaseAndroid> list3 = list;
                        openIapModule = this.this$0;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        for (PurchaseAndroid purchaseAndroid : list3) {
                            productDetails = openIapModule.productManager.get(purchaseAndroid.getProductId(), BillingClient.ProductType.SUBS);
                            if (productDetails != null) {
                                listEmptyList = productDetails.getSubscriptionOfferDetails();
                            } else {
                                listEmptyList = null;
                            }
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            List<ProductDetails.SubscriptionOfferDetails> list4 = listEmptyList;
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                            for (ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails : list4) {
                                arrayList2.add(new SubscriptionBasePlanOffer(subscriptionOfferDetails.getOfferToken(), subscriptionOfferDetails.getBasePlanId()));
                            }
                            strResolveBasePlanIdForOfferToken = HelpersKt.resolveBasePlanIdForOfferToken(arrayList2, null);
                            if (strResolveBasePlanIdForOfferToken == null && purchaseAndroid.getCurrentPlanId() == null) {
                                activeSubscription = BillingConvertersKt.toActiveSubscription(purchaseAndroid.copy((4194301 & 1) != 0 ? purchaseAndroid.autoRenewingAndroid : null, (4194301 & 2) != 0 ? purchaseAndroid.currentPlanId : strResolveBasePlanIdForOfferToken, (4194301 & 4) != 0 ? purchaseAndroid.dataAndroid : null, (4194301 & 8) != 0 ? purchaseAndroid.developerPayloadAndroid : null, (4194301 & 16) != 0 ? purchaseAndroid.id : null, (4194301 & 32) != 0 ? purchaseAndroid.ids : null, (4194301 & 64) != 0 ? purchaseAndroid.isAcknowledgedAndroid : null, (4194301 & 128) != 0 ? purchaseAndroid.isAutoRenewing : false, (4194301 & 256) != 0 ? purchaseAndroid.isSuspendedAndroid : null, (4194301 & 512) != 0 ? purchaseAndroid.obfuscatedAccountIdAndroid : null, (4194301 & 1024) != 0 ? purchaseAndroid.obfuscatedProfileIdAndroid : null, (4194301 & 2048) != 0 ? purchaseAndroid.packageNameAndroid : null, (4194301 & 4096) != 0 ? purchaseAndroid.pendingPurchaseUpdateAndroid : null, (4194301 & 8192) != 0 ? purchaseAndroid.platform : null, (4194301 & 16384) != 0 ? purchaseAndroid.productId : null, (4194301 & 32768) != 0 ? purchaseAndroid.purchaseState : null, (4194301 & 65536) != 0 ? purchaseAndroid.purchaseToken : null, (4194301 & 131072) != 0 ? purchaseAndroid.quantity : 0, (4194301 & 262144) != 0 ? purchaseAndroid.signatureAndroid : null, (4194301 & 524288) != 0 ? purchaseAndroid.store : null, (4194301 & 1048576) != 0 ? purchaseAndroid.transactionDate : 0.0d, (4194301 & 2097152) != 0 ? purchaseAndroid.transactionId : null));
                            } else {
                                activeSubscription = BillingConvertersKt.toActiveSubscription(purchaseAndroid);
                            }
                            arrayList.add(activeSubscription);
                        }
                        return arrayList;
                    }
                    billingClient = (BillingClient) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objQueryPurchases$default = obj;
                }
                BillingClient billingClient2 = billingClient;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : (Iterable) objQueryPurchases$default) {
                    if (obj2 instanceof PurchaseAndroid) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : arrayList3) {
                    if (((PurchaseAndroid) obj3).getPurchaseState() == PurchaseState.Purchased) {
                        arrayList4.add(obj3);
                    }
                }
                ArrayList arrayList5 = arrayList4;
                List<String> listEmptyList2 = this.$subscriptionIds;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                if (listEmptyList2.isEmpty()) {
                    list = arrayList5;
                } else {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj4 : arrayList5) {
                        PurchaseAndroid purchaseAndroid2 = (PurchaseAndroid) obj4;
                        List listListOf = CollectionsKt.listOf(purchaseAndroid2.getProductId());
                        List<String> ids = purchaseAndroid2.getIds();
                        if (ids == null) {
                            ids = CollectionsKt.emptyList();
                        }
                        List listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) ids);
                        if (!(listPlus instanceof Collection) || !listPlus.isEmpty()) {
                            Iterator it = listPlus.iterator();
                            while (it.hasNext()) {
                                if (listEmptyList2.contains((String) it.next())) {
                                    arrayList6.add(obj4);
                                    break;
                                }
                            }
                        }
                    }
                    list = arrayList6;
                }
                List list5 = list;
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                Iterator it2 = list5.iterator();
                while (it2.hasNext()) {
                    arrayList7.add(((PurchaseAndroid) it2.next()).getProductId());
                }
                List listDistinct = CollectionsKt.distinct(arrayList7);
                OpenIapModule openIapModule2 = this.this$0;
                ArrayList arrayList8 = new ArrayList();
                for (Object obj5 : listDistinct) {
                    if (openIapModule2.productManager.get((String) obj5, BillingClient.ProductType.SUBS) == null) {
                        arrayList8.add(obj5);
                    }
                }
                ArrayList arrayList9 = arrayList8;
                if (!arrayList9.isEmpty()) {
                    try {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList5);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(listEmptyList2);
                        this.L$3 = list;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList9);
                        this.label = 2;
                        if (HelpersKt.queryProductDetails(billingClient2, this.this$0.productManager, this.this$0.activeOperations, arrayList9, BillingClient.ProductType.SUBS, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list2 = list;
                        list = list2;
                    } catch (Exception e2) {
                        e = e2;
                        list2 = list;
                        OpenIapLog.INSTANCE.warn("Failed to query ProductDetails for missing products: " + e.getMessage(), "OpenIapModule");
                    }
                }
                List<PurchaseAndroid> list6 = list;
                openIapModule = this.this$0;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                while (r4.hasNext()) {
                    productDetails = openIapModule.productManager.get(purchaseAndroid.getProductId(), BillingClient.ProductType.SUBS);
                    if (productDetails != null) {
                        listEmptyList = productDetails.getSubscriptionOfferDetails();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List<ProductDetails.SubscriptionOfferDetails> list7 = listEmptyList;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                    while (r5.hasNext()) {
                        arrayList2.add(new SubscriptionBasePlanOffer(subscriptionOfferDetails.getOfferToken(), subscriptionOfferDetails.getBasePlanId()));
                    }
                    strResolveBasePlanIdForOfferToken = HelpersKt.resolveBasePlanIdForOfferToken(arrayList2, null);
                    if (strResolveBasePlanIdForOfferToken == null) {
                        activeSubscription = BillingConvertersKt.toActiveSubscription(purchaseAndroid);
                    } else {
                        activeSubscription = BillingConvertersKt.toActiveSubscription(purchaseAndroid);
                    }
                    arrayList.add(activeSubscription);
                }
                return arrayList;
            } catch (OpenIapError.ServiceDisconnected e3) {
                throw e3;
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, list, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
