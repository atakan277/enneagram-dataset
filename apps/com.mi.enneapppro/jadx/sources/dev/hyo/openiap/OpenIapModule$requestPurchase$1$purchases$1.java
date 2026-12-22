package dev.hyo.openiap;

import android.app.Activity;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import dev.hyo.openiap.helpers.ActiveStoreListenerOwner;
import dev.hyo.openiap.helpers.AndroidPurchaseArgs;
import dev.hyo.openiap.helpers.CommonHelpersKt;
import dev.hyo.openiap.helpers.ContinuationResumeGuard;
import dev.hyo.openiap.helpers.ContinuationResumeGuardKt;
import dev.hyo.openiap.helpers.HelpersKt;
import dev.hyo.openiap.helpers.SubscriptionBasePlanOffer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Ldev/hyo/openiap/Purchase;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$requestPurchase$1$purchases$1", f = "OpenIapModule.kt", i = {0, 0, 0, 0, 0, 0}, l = {3425}, m = "invokeSuspend", n = {"androidArgs", "activity", "client", "desiredType", "updateSourceCount", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
final class OpenIapModule$requestPurchase$1$purchases$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Purchase>>, Object> {
    final /* synthetic */ RequestPurchaseProps $props;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$requestPurchase$1$purchases$1(OpenIapModule openIapModule, RequestPurchaseProps requestPurchaseProps, Continuation<? super OpenIapModule$requestPurchase$1$purchases$1> continuation) {
        super(2, continuation);
        this.this$0 = openIapModule;
        this.$props = requestPurchaseProps;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenIapModule$requestPurchase$1$purchases$1(this.this$0, this.$props, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Purchase>> continuation) {
        return ((OpenIapModule$requestPurchase$1$purchases$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [T, kotlin.jvm.functions.Function1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws OpenIapError.FeatureNotSupported {
        Activity activity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.activeAlternativeBillingMode == AlternativeBillingMode.ALTERNATIVE_ONLY) {
            OpenIapError.FeatureNotSupported featureNotSupported = new OpenIapError.FeatureNotSupported("requestPurchase cannot run Alternative Billing Only automatically. Use the explicit deprecated sequence: check availability, show the information dialog, complete developer payment, create a reporting token, then report it from your backend.");
            this.this$0.emitPurchaseError(featureNotSupported);
            throw featureNotSupported;
        }
        final AndroidPurchaseArgs androidPurchaseArgs = CommonHelpersKt.toAndroidPurchaseArgs(this.$props);
        WeakReference weakReference = this.this$0.currentActivityRef;
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null) {
            activity = this.this$0.fallbackActivity;
        }
        final Activity activity2 = activity;
        if (activity2 == null) {
            this.this$0.emitPurchaseError(OpenIapError.MissingCurrentActivity.INSTANCE);
            return CollectionsKt.emptyList();
        }
        final BillingClient billingClient = this.this$0.billingClient;
        if (billingClient == null || !billingClient.isReady()) {
            this.this$0.emitPurchaseError(OpenIapError.NotPrepared.INSTANCE);
            return CollectionsKt.emptyList();
        }
        if (androidPurchaseArgs.getSkus().isEmpty()) {
            this.this$0.emitPurchaseError(OpenIapError.EmptySkuList.INSTANCE);
            return CollectionsKt.emptyList();
        }
        if (!CommonHelpersKt.isSubscriptionReplacementTargetCountValid(androidPurchaseArgs.getSkus().size(), androidPurchaseArgs.getSubscriptionProductReplacementParams() != null)) {
            this.this$0.emitPurchaseError(new OpenIapError.DeveloperError("subscriptionProductReplacementParams requires exactly one target SKU"));
            return CollectionsKt.emptyList();
        }
        int iSubscriptionUpdateSourceCount = CommonHelpersKt.subscriptionUpdateSourceCount(androidPurchaseArgs.getPurchaseToken(), androidPurchaseArgs.getOriginalExternalTransactionId());
        if (iSubscriptionUpdateSourceCount > 1) {
            this.this$0.emitPurchaseError(new OpenIapError.DeveloperError("purchaseToken and originalExternalTransactionId are mutually exclusive"));
            return CollectionsKt.emptyList();
        }
        if (androidPurchaseArgs.getSubscriptionProductReplacementParams() != null && iSubscriptionUpdateSourceCount != 1) {
            this.this$0.emitPurchaseError(new OpenIapError.DeveloperError("subscriptionProductReplacementParams requires exactly one update source"));
            return CollectionsKt.emptyList();
        }
        final String str = androidPurchaseArgs.getType() == ProductQueryType.Subs ? BillingClient.ProductType.SUBS : BillingClient.ProductType.INAPP;
        final OpenIapModule openIapModule = this.this$0;
        this.L$0 = androidPurchaseArgs;
        this.L$1 = activity2;
        this.L$2 = billingClient;
        this.L$3 = str;
        this.L$4 = openIapModule;
        this.I$0 = iSubscriptionUpdateSourceCount;
        this.I$1 = 0;
        this.label = 1;
        OpenIapModule$requestPurchase$1$purchases$1 openIapModule$requestPurchase$1$purchases$1 = this;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(openIapModule$requestPurchase$1$purchases$1), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ContinuationResumeGuard continuationResumeGuardResumeGuard = ContinuationResumeGuardKt.resumeGuard(cancellableContinuationImpl2, new Function0<Unit>() { // from class: dev.hyo.openiap.OpenIapModule$requestPurchase$1$purchases$1$1$resumer$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Function1<Result<? extends List<? extends Purchase>>, Unit> function1 = objectRef.element;
                if (function1 != null) {
                    openIapModule.clearPurchaseCallback(billingClient, function1);
                }
            }
        });
        final ?? r12 = (Function1) new Function1<Result<? extends List<? extends Purchase>>, Unit>() { // from class: dev.hyo.openiap.OpenIapModule$requestPurchase$1$purchases$1$1$callback$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Result<? extends List<? extends Purchase>> result) {
                m4215invoke(result.getValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4215invoke(Object obj2) {
                ContinuationResumeGuard<List<Purchase>> continuationResumeGuard = continuationResumeGuardResumeGuard;
                Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(obj2);
                if (thM4252exceptionOrNullimpl == null) {
                    continuationResumeGuard.resume((List) obj2);
                } else {
                    continuationResumeGuard.resumeWithException(thM4252exceptionOrNullimpl);
                }
            }
        };
        objectRef.element = r12;
        OpenIapError openIapErrorInstallPurchaseCallback = openIapModule.installPurchaseCallback(billingClient, CollectionsKt.toSet(androidPurchaseArgs.getSkus()), str, r12);
        if (openIapErrorInstallPurchaseCallback != null) {
            OpenIapLog.INSTANCE.warn("requestPurchase rejected: " + openIapErrorInstallPurchaseCallback.getMessage(), "OpenIapModule");
            if (openIapErrorInstallPurchaseCallback instanceof OpenIapError.ServiceDisconnected) {
                openIapModule.emitPurchaseError(openIapErrorInstallPurchaseCallback);
            }
            continuationResumeGuardResumeGuard.resumeWithException(openIapErrorInstallPurchaseCallback);
        } else if (!cancellableContinuationImpl2.isActive()) {
            openIapModule.clearPurchaseCallback(billingClient, r12);
        } else {
            final List listDistinct = CollectionsKt.distinct(androidPurchaseArgs.getSkus());
            List list = listDistinct;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(str).build());
            }
            QueryProductDetailsParams queryProductDetailsParamsBuild = QueryProductDetailsParams.newBuilder().setProductList(arrayList).build();
            Intrinsics.checkNotNullExpressionValue(queryProductDetailsParamsBuild, "build(...)");
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            billingClient.queryProductDetailsAsync(queryProductDetailsParamsBuild, new ProductDetailsResponseListener() { // from class: dev.hyo.openiap.OpenIapModule$requestPurchase$1$purchases$1$1$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r8v2, types: [dev.hyo.openiap.OpenIapError] */
                @Override // com.android.billingclient.api.ProductDetailsResponseListener
                public final void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult result) {
                    OpenIapModule.PendingPurchaseSnapshot pendingPurchaseSnapshot;
                    Intrinsics.checkNotNullParameter(billingResult, "billingResult");
                    Intrinsics.checkNotNullParameter(result, "result");
                    boolean z = false;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        List<ProductDetails> productDetailsList = result.getProductDetailsList();
                        Intrinsics.checkNotNullExpressionValue(productDetailsList, "getProductDetailsList(...)");
                        Object obj2 = openIapModule.connectionLifecycleLock;
                        OpenIapModule openIapModule2 = openIapModule;
                        BillingClient billingClient2 = billingClient;
                        Function1<Result<? extends List<? extends Purchase>>, Unit> function1 = r12;
                        synchronized (obj2) {
                            if (openIapModule2.billingClient == billingClient2 && (pendingPurchaseSnapshot = openIapModule2.pendingPurchase) != null && pendingPurchaseSnapshot.getClient() == billingClient2 && pendingPurchaseSnapshot.getCallback() == function1) {
                                z = true;
                            }
                            if (z && billingResult.getResponseCode() == 0 && !productDetailsList.isEmpty()) {
                                openIapModule2.productManager.putAll(productDetailsList);
                            }
                        }
                        if (cancellableContinuationImpl2.isActive() && z) {
                            if (billingResult.getResponseCode() == 0 && !productDetailsList.isEmpty()) {
                                List<ProductDetails> list2 = productDetailsList;
                                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                                for (Object obj3 : list2) {
                                    linkedHashMap.put(((ProductDetails) obj3).getProductId(), obj3);
                                }
                                List<String> skus = androidPurchaseArgs.getSkus();
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = skus.iterator();
                                while (it2.hasNext()) {
                                    ProductDetails productDetails = (ProductDetails) linkedHashMap.get((String) it2.next());
                                    if (productDetails != null) {
                                        arrayList2.add(productDetails);
                                    }
                                }
                                ArrayList arrayList3 = arrayList2;
                                OpenIapError.DeveloperError developerError = null;
                                if (arrayList3.size() == androidPurchaseArgs.getSkus().size()) {
                                    try {
                                        OpenIapModule$requestPurchase$1$purchases$1.invokeSuspend$lambda$17$buildAndLaunch(cancellableContinuationImpl2, openIapModule, billingClient, r12, androidPurchaseArgs, activity2, str, arrayList3);
                                        return;
                                    } catch (Throwable th) {
                                        developerError = th instanceof OpenIapError ? (OpenIapError) th : null;
                                        if (developerError == null) {
                                            String message = th.getMessage();
                                            if (message == null) {
                                                message = "Invalid billing flow parameters";
                                            }
                                            developerError = new OpenIapError.DeveloperError(message);
                                        }
                                        OpenIapLog.INSTANCE.error("Failed to build billing flow: " + th.getMessage(), th, "OpenIapModule");
                                        OpenIapModule$requestPurchase$1$purchases$1.invokeSuspend$lambda$17$finishWithError$default(openIapModule, billingClient, r12, developerError, false, 16, null);
                                        return;
                                    }
                                }
                                for (Object obj4 : androidPurchaseArgs.getSkus()) {
                                    if (!linkedHashMap.containsKey((String) obj4)) {
                                        developerError = obj4;
                                        break;
                                    }
                                }
                                String str2 = (String) developerError;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                OpenIapModule$requestPurchase$1$purchases$1.invokeSuspend$lambda$17$finishWithError$default(openIapModule, billingClient, r12, new OpenIapError.SkuNotFound(str2), false, 16, null);
                                return;
                            }
                            OpenIapModule$requestPurchase$1$purchases$1.invokeSuspend$lambda$17$finishWithError$default(openIapModule, billingClient, r12, OpenIapError.QueryProduct.INSTANCE.withDiagnostics(Integer.valueOf(billingResult.getResponseCode()), billingResult.getDebugMessage(), listDistinct, str, Boolean.valueOf(productDetailsList.isEmpty())), false, 16, null);
                        }
                    }
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(openIapModule$requestPurchase$1$purchases$1);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    static /* synthetic */ void invokeSuspend$lambda$17$finishWithError$default(OpenIapModule openIapModule, BillingClient billingClient, Function1 function1, OpenIapError openIapError, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        invokeSuspend$lambda$17$finishWithError(openIapModule, billingClient, function1, openIapError, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$17$finishWithError(OpenIapModule openIapModule, BillingClient billingClient, Function1<? super Result<? extends List<? extends Purchase>>, Unit> function1, OpenIapError openIapError, boolean z) {
        Result.Companion companion = Result.INSTANCE;
        openIapModule.finishPurchaseCallback(billingClient, function1, Result.m4249constructorimpl(CollectionsKt.emptyList()), openIapError, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:108:0x027b  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d7  */
    public static final void invokeSuspend$lambda$17$buildAndLaunch(final CancellableContinuation<? super List<? extends Purchase>> cancellableContinuation, final OpenIapModule openIapModule, final BillingClient billingClient, final Function1<? super Result<? extends List<? extends Purchase>>, Unit> function1, final AndroidPurchaseArgs androidPurchaseArgs, final Activity activity, final String str, final List<ProductDetails> list) throws Exception {
        String originalExternalTransactionId;
        LinkedHashMap linkedHashMap;
        Iterator it;
        String offerToken;
        ArrayList arrayListEmptyList;
        ArrayList arrayListEmptyList2;
        ArrayList arrayListEmptyList3;
        boolean z;
        String offerToken2;
        String offerToken3;
        String basePlanId;
        Object next;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails;
        AndroidSubscriptionOfferInput androidSubscriptionOfferInput;
        String offerToken4;
        if (cancellableContinuation.isActive() && openIapModule.ownsPurchaseCallback(billingClient, function1)) {
            ArrayList<BillingFlowParams.ProductDetailsParams> arrayList = new ArrayList();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            final LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (androidPurchaseArgs.getType() == ProductQueryType.InApp && (offerToken4 = androidPurchaseArgs.getOfferToken()) != null && offerToken4.length() != 0 && androidPurchaseArgs.getSkus().size() > 1) {
                OpenIapLog.INSTANCE.warn("offerToken requires a single SKU. Provided SKUs: " + androidPurchaseArgs.getSkus(), "OpenIapModule");
                invokeSuspend$lambda$17$finishWithError$default(openIapModule, billingClient, function1, new OpenIapError.SkuOfferMismatchFailure(), false, 16, null);
                return;
            }
            if (androidPurchaseArgs.getType() == ProductQueryType.Subs) {
                List<AndroidSubscriptionOfferInput> subscriptionOffers = androidPurchaseArgs.getSubscriptionOffers();
                if (subscriptionOffers == null) {
                    subscriptionOffers = CollectionsKt.emptyList();
                }
                for (AndroidSubscriptionOfferInput androidSubscriptionOfferInput2 : subscriptionOffers) {
                    if (androidSubscriptionOfferInput2.getOfferToken().length() > 0) {
                        OpenIapLog.INSTANCE.debug("Adding offer token for SKU " + androidSubscriptionOfferInput2.getSku(), "OpenIapModule");
                        String sku = androidSubscriptionOfferInput2.getSku();
                        Object obj = linkedHashMap2.get(sku);
                        if (obj == null) {
                            obj = (List) new ArrayList();
                            linkedHashMap2.put(sku, obj);
                        }
                        ((List) obj).add(androidSubscriptionOfferInput2.getOfferToken());
                    }
                }
            }
            Iterator it2 = list.iterator();
            int i = 0;
            while (it2.hasNext()) {
                int i2 = i + 1;
                ProductDetails productDetails = (ProductDetails) it2.next();
                BillingFlowParams.ProductDetailsParams.Builder productDetails2 = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails);
                Intrinsics.checkNotNullExpressionValue(productDetails2, "setProductDetails(...)");
                if (androidPurchaseArgs.getType() == ProductQueryType.Subs) {
                    List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails2 = productDetails.getSubscriptionOfferDetails();
                    if (subscriptionOfferDetails2 == null) {
                        arrayListEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        List<ProductDetails.SubscriptionOfferDetails> list2 = subscriptionOfferDetails2;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it3 = list2.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((ProductDetails.SubscriptionOfferDetails) it3.next()).getBasePlanId());
                        }
                        arrayListEmptyList2 = arrayList2;
                    }
                    OpenIapLog.INSTANCE.debug("Available offer base plans for " + productDetails.getProductId() + ": " + arrayListEmptyList2, "OpenIapModule");
                    List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails3 = productDetails.getSubscriptionOfferDetails();
                    if (subscriptionOfferDetails3 == null) {
                        arrayListEmptyList3 = CollectionsKt.emptyList();
                    } else {
                        List<ProductDetails.SubscriptionOfferDetails> list3 = subscriptionOfferDetails3;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        Iterator<T> it4 = list3.iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(((ProductDetails.SubscriptionOfferDetails) it4.next()).getOfferToken());
                        }
                        arrayListEmptyList3 = arrayList3;
                    }
                    List list4 = (List) linkedHashMap2.get(productDetails.getProductId());
                    if (list4 == null || list4.isEmpty()) {
                        z = false;
                        offerToken2 = null;
                    } else {
                        z = false;
                        offerToken2 = (String) list4.remove(0);
                    }
                    List<AndroidSubscriptionOfferInput> subscriptionOffers2 = androidPurchaseArgs.getSubscriptionOffers();
                    if (subscriptionOffers2 == null || (androidSubscriptionOfferInput = (AndroidSubscriptionOfferInput) CollectionsKt.getOrNull(subscriptionOffers2, i)) == null) {
                        offerToken3 = null;
                    } else {
                        if (!Intrinsics.areEqual(androidSubscriptionOfferInput.getSku(), productDetails.getProductId())) {
                            androidSubscriptionOfferInput = null;
                        }
                        if (androidSubscriptionOfferInput != null) {
                            offerToken3 = androidSubscriptionOfferInput.getOfferToken();
                        } else {
                            offerToken3 = null;
                        }
                    }
                    if (offerToken2 == null) {
                        if (offerToken3 == null) {
                            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails4 = productDetails.getSubscriptionOfferDetails();
                            offerToken2 = (subscriptionOfferDetails4 == null || (subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) CollectionsKt.firstOrNull((List) subscriptionOfferDetails4)) == null) ? null : subscriptionOfferDetails.getOfferToken();
                        } else {
                            offerToken2 = offerToken3;
                        }
                    }
                    String str2 = offerToken2;
                    linkedHashMap = linkedHashMap2;
                    it = it2;
                    OpenIapLog.INSTANCE.debug("Resolved offer token for " + productDetails.getProductId() + ": present=" + (!((str2 == null || str2.length() == 0) ? true : z)), "OpenIapModule");
                    if (str2 == null || str2.length() == 0 || (!arrayListEmptyList3.isEmpty() && !arrayListEmptyList3.contains(offerToken2))) {
                        OpenIapLog.INSTANCE.warn("Invalid offer token for " + productDetails.getProductId(), "OpenIapModule");
                        invokeSuspend$lambda$17$finishWithError$default(openIapModule, billingClient, function1, new OpenIapError.SkuOfferMismatchFailure(), false, 16, null);
                        return;
                    }
                    productDetails2.setOfferToken(offerToken2);
                    String productId = productDetails.getProductId();
                    List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails5 = productDetails.getSubscriptionOfferDetails();
                    if (subscriptionOfferDetails5 != null) {
                        Iterator<T> it5 = subscriptionOfferDetails5.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it5.next();
                        } while (!Intrinsics.areEqual(((ProductDetails.SubscriptionOfferDetails) next).getOfferToken(), offerToken2));
                        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails6 = (ProductDetails.SubscriptionOfferDetails) next;
                        if (subscriptionOfferDetails6 != null) {
                            basePlanId = subscriptionOfferDetails6.getBasePlanId();
                        } else {
                            basePlanId = null;
                        }
                    } else {
                        basePlanId = null;
                    }
                    linkedHashMap3.put(productId, basePlanId);
                    SubscriptionProductReplacementParamsAndroid subscriptionProductReplacementParams = androidPurchaseArgs.getSubscriptionProductReplacementParams();
                    if (subscriptionProductReplacementParams != null) {
                        openIapModule.applySubscriptionProductReplacementParams(productDetails2, subscriptionProductReplacementParams);
                    }
                } else {
                    linkedHashMap = linkedHashMap2;
                    it = it2;
                    if (androidPurchaseArgs.getType() == ProductQueryType.InApp && (offerToken = androidPurchaseArgs.getOfferToken()) != null && offerToken.length() != 0) {
                        OpenIapLog.INSTANCE.debug("Setting offer token for one-time product " + productDetails.getProductId(), "OpenIapModule");
                        List<ProductDetails.OneTimePurchaseOfferDetails> oneTimePurchaseOfferDetailsList = productDetails.getOneTimePurchaseOfferDetailsList();
                        if (oneTimePurchaseOfferDetailsList != null) {
                            List<ProductDetails.OneTimePurchaseOfferDetails> list5 = oneTimePurchaseOfferDetailsList;
                            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                            Iterator<T> it6 = list5.iterator();
                            while (it6.hasNext()) {
                                arrayList4.add(((ProductDetails.OneTimePurchaseOfferDetails) it6.next()).getOfferToken());
                            }
                            arrayListEmptyList = arrayList4;
                        } else {
                            arrayListEmptyList = CollectionsKt.emptyList();
                        }
                        if (arrayListEmptyList.isEmpty()) {
                            OpenIapLog.INSTANCE.warn("No one-time purchase offers available for " + productDetails.getProductId() + ", but offerToken was provided", "OpenIapModule");
                            invokeSuspend$lambda$17$finishWithError$default(openIapModule, billingClient, function1, new OpenIapError.SkuOfferMismatchFailure(), false, 16, null);
                            return;
                        } else {
                            if (!arrayListEmptyList.contains(androidPurchaseArgs.getOfferToken())) {
                                OpenIapLog.INSTANCE.warn("Invalid one-time offer token for " + productDetails.getProductId(), "OpenIapModule");
                                invokeSuspend$lambda$17$finishWithError$default(openIapModule, billingClient, function1, new OpenIapError.SkuOfferMismatchFailure(), false, 16, null);
                                return;
                            }
                            productDetails2.setOfferToken(androidPurchaseArgs.getOfferToken());
                        }
                    }
                }
                arrayList.add(productDetails2.build());
                i = i2;
                linkedHashMap2 = linkedHashMap;
                it2 = it;
            }
            BillingFlowParams.Builder isOfferPersonalized = BillingFlowParams.newBuilder().setProductDetailsParamsList(arrayList).setIsOfferPersonalized(Intrinsics.areEqual((Object) androidPurchaseArgs.isOfferPersonalized(), (Object) true));
            Intrinsics.checkNotNullExpressionValue(isOfferPersonalized, "setIsOfferPersonalized(...)");
            String obfuscatedAccountId = androidPurchaseArgs.getObfuscatedAccountId();
            if (obfuscatedAccountId != null) {
                isOfferPersonalized.setObfuscatedAccountId(obfuscatedAccountId);
            }
            if (Intrinsics.areEqual((Object) androidPurchaseArgs.getUseAlternativeBilling(), (Object) true)) {
                OpenIapLog.INSTANCE.debug("=== PURCHASE WITH ALTERNATIVE BILLING ===", "OpenIapModule");
                OpenIapLog.INSTANCE.debug("useAlternativeBilling flag: true", "OpenIapModule");
                OpenIapLog.INSTANCE.debug("Products: " + androidPurchaseArgs.getSkus(), "OpenIapModule");
                OpenIapLog.INSTANCE.debug("Note: Alternative billing was configured during BillingClient initialization", "OpenIapModule");
                OpenIapLog.INSTANCE.debug("If alternative billing is not working, check:", "OpenIapModule");
                OpenIapLog.INSTANCE.debug("1. Google Play Console alternative billing setup", "OpenIapModule");
                OpenIapLog.INSTANCE.debug("2. App enrollment in alternative billing program", "OpenIapModule");
                OpenIapLog.INSTANCE.debug("3. Billing Library version (6.2+ required)", "OpenIapModule");
                OpenIapLog.INSTANCE.debug("==========================================", "OpenIapModule");
            }
            String purchaseToken = androidPurchaseArgs.getPurchaseToken();
            boolean z2 = ((purchaseToken == null || StringsKt.isBlank(purchaseToken)) && ((originalExternalTransactionId = androidPurchaseArgs.getOriginalExternalTransactionId()) == null || StringsKt.isBlank(originalExternalTransactionId))) ? false : true;
            if (androidPurchaseArgs.getType() == ProductQueryType.Subs && z2) {
                OpenIapLog.INSTANCE.debug("=== Subscription Upgrade Flow ===", "OpenIapModule");
                OpenIapLog.INSTANCE.debug("  - Target SKUs: " + androidPurchaseArgs.getSkus(), "OpenIapModule");
                OpenIapLog.INSTANCE.debug("  - Replacement mode: " + androidPurchaseArgs.getReplacementMode(), "OpenIapModule");
                OpenIapLog.INSTANCE.debug("  - Product Details Count: " + arrayList.size(), "OpenIapModule");
                int i3 = 0;
                for (BillingFlowParams.ProductDetailsParams productDetailsParams : arrayList) {
                    OpenIapLog.INSTANCE.debug("  - Product[" + i3 + "]: SKU=" + list.get(i3).getProductId() + ", offerToken=...", "OpenIapModule");
                    i3++;
                }
                BillingFlowParams.SubscriptionUpdateParams.Builder builderNewBuilder = BillingFlowParams.SubscriptionUpdateParams.newBuilder();
                Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
                String purchaseToken2 = androidPurchaseArgs.getPurchaseToken();
                if (purchaseToken2 != null) {
                    if (StringsKt.isBlank(purchaseToken2)) {
                        purchaseToken2 = null;
                    }
                    if (purchaseToken2 != null) {
                        builderNewBuilder.setOldPurchaseToken(purchaseToken2);
                    }
                }
                String originalExternalTransactionId2 = androidPurchaseArgs.getOriginalExternalTransactionId();
                if (originalExternalTransactionId2 != null) {
                    String str3 = !StringsKt.isBlank(originalExternalTransactionId2) ? originalExternalTransactionId2 : null;
                    if (str3 != null) {
                        builderNewBuilder.setOriginalExternalTransactionId(str3);
                    }
                }
                Integer numResolveLegacySubscriptionReplacementMode = CommonHelpersKt.resolveLegacySubscriptionReplacementMode(androidPurchaseArgs.getPurchaseToken(), androidPurchaseArgs.getOriginalExternalTransactionId(), androidPurchaseArgs.getReplacementMode(), androidPurchaseArgs.getSubscriptionProductReplacementParams() != null);
                if (numResolveLegacySubscriptionReplacementMode != null) {
                    int iIntValue = numResolveLegacySubscriptionReplacementMode.intValue();
                    builderNewBuilder.setSubscriptionReplacementMode(iIntValue);
                    OpenIapLog.INSTANCE.debug("  - Final replacement mode: " + iIntValue, "OpenIapModule");
                }
                BillingFlowParams.SubscriptionUpdateParams subscriptionUpdateParamsBuild = builderNewBuilder.build();
                Intrinsics.checkNotNullExpressionValue(subscriptionUpdateParamsBuild, "build(...)");
                isOfferPersonalized.setSubscriptionUpdateParams(subscriptionUpdateParamsBuild);
                OpenIapLog.INSTANCE.debug("=== Subscription Update Params Set ===", "OpenIapModule");
            } else {
                String obfuscatedProfileId = androidPurchaseArgs.getObfuscatedProfileId();
                if (obfuscatedProfileId != null) {
                    OpenIapLog.INSTANCE.debug("Setting obfuscatedProfileId for new purchase", "OpenIapModule");
                    isOfferPersonalized.setObfuscatedProfileId(obfuscatedProfileId);
                }
            }
            DeveloperBillingOptionParamsAndroid developerBillingOption = androidPurchaseArgs.getDeveloperBillingOption();
            if (developerBillingOption != null) {
                openIapModule.applyDeveloperBillingOption(isOfferPersonalized, developerBillingOption);
            }
            final BillingFlowParams billingFlowParamsBuild = isOfferPersonalized.build();
            Intrinsics.checkNotNullExpressionValue(billingFlowParamsBuild, "build(...)");
            activity.runOnUiThread(new Runnable() { // from class: dev.hyo.openiap.OpenIapModule$requestPurchase$1$purchases$1$1$buildAndLaunch$11
                @Override // java.lang.Runnable
                public final void run() {
                    OpenIapError.PurchaseFailed purchaseFailedFromBillingResponseCode;
                    LinkedHashMap linkedHashMapEmptyMap;
                    Object next2;
                    if (cancellableContinuation.isActive()) {
                        double dCurrentTimeMillis = System.currentTimeMillis();
                        OpenIapModule openIapModule2 = openIapModule;
                        BillingClient billingClient2 = billingClient;
                        Function1<Result<? extends List<? extends Purchase>>, Unit> function2 = function1;
                        Map<String, String> map = linkedHashMap3;
                        final BillingClient billingClient3 = billingClient;
                        final Activity activity2 = activity;
                        final BillingFlowParams billingFlowParams = billingFlowParamsBuild;
                        Result resultM4207launchPurchaseFlowIfOwnedsCOTV0A = openIapModule2.m4207launchPurchaseFlowIfOwnedsCOTV0A(billingClient2, function2, dCurrentTimeMillis, map, new Function0<BillingResult>() { // from class: dev.hyo.openiap.OpenIapModule$requestPurchase$1$purchases$1$1$buildAndLaunch$11$launchResult$1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final BillingResult invoke() {
                                BillingResult billingResultLaunchBillingFlow = billingClient3.launchBillingFlow(activity2, billingFlowParams);
                                Intrinsics.checkNotNullExpressionValue(billingResultLaunchBillingFlow, "launchBillingFlow(...)");
                                return billingResultLaunchBillingFlow;
                            }
                        });
                        if (resultM4207launchPurchaseFlowIfOwnedsCOTV0A != null) {
                            Object value = resultM4207launchPurchaseFlowIfOwnedsCOTV0A.getValue();
                            Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(value);
                            if (thM4252exceptionOrNullimpl != null) {
                                OpenIapModule openIapModule3 = openIapModule;
                                BillingClient billingClient4 = billingClient;
                                Function1<Result<? extends List<? extends Purchase>>, Unit> function3 = function1;
                                String message = thM4252exceptionOrNullimpl.getMessage();
                                if (message == null) {
                                    message = "Failed to launch billing flow";
                                }
                                OpenIapModule$requestPurchase$1$purchases$1.invokeSuspend$lambda$17$finishWithError(openIapModule3, billingClient4, function3, new OpenIapError.PurchaseFailed(message), true);
                                return;
                            }
                            ResultKt.throwOnFailure(value);
                            BillingResult billingResult = (BillingResult) value;
                            OpenIapLog.INSTANCE.debug("launchBillingFlow result: " + billingResult.getResponseCode() + " - " + billingResult.getDebugMessage(), "OpenIapModule");
                            if (billingResult.getResponseCode() != 0) {
                                if (billingResult.getResponseCode() == 7) {
                                    final OpenIapError openIapErrorFromBillingResponseCode = OpenIapErrorExtensionsKt.fromBillingResponseCode(OpenIapError.INSTANCE, billingResult.getResponseCode(), billingResult.getDebugMessage());
                                    OpenIapLog.INSTANCE.debug("ITEM_ALREADY_OWNED received; querying owned purchases for " + androidPurchaseArgs.getSkus(), "OpenIapModule");
                                    if (Intrinsics.areEqual(str, BillingClient.ProductType.SUBS)) {
                                        List<ProductDetails> list6 = list;
                                        AndroidPurchaseArgs androidPurchaseArgs2 = androidPurchaseArgs;
                                        linkedHashMapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list6, 10)), 16));
                                        for (ProductDetails productDetails3 : list6) {
                                            List<AndroidSubscriptionOfferInput> subscriptionOffers3 = androidPurchaseArgs2.getSubscriptionOffers();
                                            String offerToken5 = null;
                                            if (subscriptionOffers3 != null) {
                                                Iterator<T> it7 = subscriptionOffers3.iterator();
                                                do {
                                                    if (!it7.hasNext()) {
                                                        next2 = null;
                                                        break;
                                                    }
                                                    next2 = it7.next();
                                                } while (!Intrinsics.areEqual(((AndroidSubscriptionOfferInput) next2).getSku(), productDetails3.getProductId()));
                                                AndroidSubscriptionOfferInput androidSubscriptionOfferInput3 = (AndroidSubscriptionOfferInput) next2;
                                                if (androidSubscriptionOfferInput3 != null) {
                                                    offerToken5 = androidSubscriptionOfferInput3.getOfferToken();
                                                }
                                            }
                                            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails7 = productDetails3.getSubscriptionOfferDetails();
                                            if (subscriptionOfferDetails7 == null) {
                                                subscriptionOfferDetails7 = CollectionsKt.emptyList();
                                            }
                                            List<ProductDetails.SubscriptionOfferDetails> list7 = subscriptionOfferDetails7;
                                            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                                            for (ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails8 : list7) {
                                                arrayList5.add(new SubscriptionBasePlanOffer(subscriptionOfferDetails8.getOfferToken(), subscriptionOfferDetails8.getBasePlanId()));
                                            }
                                            Pair pair = TuplesKt.to(productDetails3.getProductId(), HelpersKt.resolveBasePlanIdForOfferToken(arrayList5, offerToken5));
                                            linkedHashMapEmptyMap.put(pair.getFirst(), pair.getSecond());
                                        }
                                    } else {
                                        linkedHashMapEmptyMap = MapsKt.emptyMap();
                                    }
                                    final ActiveStoreListenerOwner activeStoreListenerOwnerListenerOwner = openIapModule.listenerOwner(billingClient);
                                    BillingClient billingClient5 = billingClient;
                                    String str4 = str;
                                    List<String> skus = androidPurchaseArgs.getSkus();
                                    final OpenIapModule openIapModule4 = openIapModule;
                                    final BillingClient billingClient6 = billingClient;
                                    final Function1<Result<? extends List<? extends Purchase>>, Unit> function4 = function1;
                                    HelpersKt.queryAlreadyOwnedPurchases(billingClient5, str4, skus, (240 & 8) != 0 ? MapsKt.emptyMap() : linkedHashMapEmptyMap, (240 & 16) != 0 ? null : null, (240 & 32) != 0 ? 1 : 0, (240 & 64) != 0 ? 0L : 0L, (240 & 128) != 0 ? 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01a1: INVOKE 
                                          (r12v0 'billingClient5' com.android.billingclient.api.BillingClient)
                                          (r13v0 'str4' java.lang.String)
                                          (r14v0 'skus' java.util.List<java.lang.String>)
                                          (wrap java.util.Map:?: TERNARY null = ((wrap int:0x0002: ARITH (240 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x000a: INVOKE  STATIC call: kotlin.collections.MapsKt.emptyMap():java.util.Map A[MD:<K, V>:():java.util.Map<K, V> (m), WRAPPED] (LINE:87)) : (r5v5 'linkedHashMapEmptyMap' java.util.Map))
                                          (wrap java.lang.Double:?: TERNARY null = ((wrap int:0x000d: ARITH (240 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Double) : (null java.lang.Double))
                                          (wrap int:?: TERNARY null = ((wrap int:0x0016: ARITH (240 int) & (32 int) A[WRAPPED]) != (0 int)) ? (1 int) : (0 int))
                                          (wrap long:?: TERNARY null = ((wrap int:0x001f: ARITH (240 int) & (64 int) A[WRAPPED]) != (0 int)) ? (0 long) : (0 long))
                                          (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x0029: ARITH (240 int) & (128 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0032: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:91) call: dev.hyo.openiap.helpers.HelpersKt$$ExternalSyntheticLambda2.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function2))
                                          (wrap kotlin.jvm.functions.Function1<java.util.List<? extends dev.hyo.openiap.Purchase>, kotlin.Unit>:0x0193: CONSTRUCTOR 
                                          (r7v1 'openIapModule4' dev.hyo.openiap.OpenIapModule A[DONT_INLINE])
                                          (r8v1 'billingClient6' com.android.billingclient.api.BillingClient A[DONT_INLINE])
                                          (r9v3 'function4' kotlin.jvm.functions.Function1<kotlin.Result<? extends java.util.List<? extends dev.hyo.openiap.Purchase>>, kotlin.Unit> A[DONT_INLINE])
                                          (r10v1 'activeStoreListenerOwnerListenerOwner' dev.hyo.openiap.helpers.ActiveStoreListenerOwner A[DONT_INLINE])
                                          (r11v0 'openIapErrorFromBillingResponseCode' dev.hyo.openiap.OpenIapError A[DONT_INLINE])
                                         A[MD:(dev.hyo.openiap.OpenIapModule, com.android.billingclient.api.BillingClient, kotlin.jvm.functions.Function1<? super kotlin.Result<? extends java.util.List<? extends dev.hyo.openiap.Purchase>>, kotlin.Unit>, dev.hyo.openiap.helpers.ActiveStoreListenerOwner<com.android.billingclient.api.BillingClient>, dev.hyo.openiap.OpenIapError):void (m), WRAPPED] call: dev.hyo.openiap.OpenIapModule$requestPurchase$1$purchases$1$1$buildAndLaunch$11.2.<init>(dev.hyo.openiap.OpenIapModule, com.android.billingclient.api.BillingClient, kotlin.jvm.functions.Function1, dev.hyo.openiap.helpers.ActiveStoreListenerOwner, dev.hyo.openiap.OpenIapError):void type: CONSTRUCTOR)
                                         STATIC call: dev.hyo.openiap.helpers.HelpersKt.queryAlreadyOwnedPurchases(com.android.billingclient.api.BillingClient, java.lang.String, java.util.List, java.util.Map, java.lang.Double, int, long, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1):void A[MD:(com.android.billingclient.api.BillingClient, java.lang.String, java.util.List<java.lang.String>, java.util.Map<java.lang.String, java.lang.String>, java.lang.Double, int, long, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.jvm.functions.Function0<kotlin.Unit>, java.lang.Boolean>, kotlin.jvm.functions.Function1<? super java.util.List<? extends dev.hyo.openiap.Purchase>, kotlin.Unit>):void (m)] (LINE:83) in method: dev.hyo.openiap.OpenIapModule$requestPurchase$1$purchases$1$1$buildAndLaunch$11.run():void, file: classes4.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: dev.hyo.openiap.helpers.HelpersKt$$ExternalSyntheticLambda2, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                        	at jadx.core.codegen.InsnGen.makeTernary(InsnGen.java:1187)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:536)
                                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 51 more
                                        */
                                    /*
                                        Method dump skipped, instruction units count: 478
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: dev.hyo.openiap.OpenIapModule$requestPurchase$1$purchases$1$1$buildAndLaunch$11.run():void");
                                }
                            });
                        }
                    }
                }
