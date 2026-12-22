package dev.hyo.openiap;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.ProductDetails;
import dev.hyo.openiap.helpers.HelpersKt;
import dev.hyo.openiap.helpers.ProductQueryResult;
import dev.hyo.openiap.utils.BillingConverters;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/FetchProductsResult;", "params", "Ldev/hyo/openiap/ProductRequest;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$fetchProducts$1", f = "OpenIapModule.kt", i = {0}, l = {879}, m = "invokeSuspend", n = {"params"}, s = {"L$0"})
final class OpenIapModule$fetchProducts$1 extends SuspendLambda implements Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$fetchProducts$1(OpenIapModule openIapModule, Continuation<? super OpenIapModule$fetchProducts$1> continuation) {
        super(2, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenIapModule$fetchProducts$1 openIapModule$fetchProducts$1 = new OpenIapModule$fetchProducts$1(this.this$0, continuation);
        openIapModule$fetchProducts$1.L$0 = obj;
        return openIapModule$fetchProducts$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProductRequest productRequest, Continuation<? super FetchProductsResult> continuation) {
        return ((OpenIapModule$fetchProducts$1) create(productRequest, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$fetchProducts$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/FetchProductsResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$fetchProducts$1$1", f = "OpenIapModule.kt", i = {0, 0, 1, 1, 2, 2}, l = {888, 898, 908}, m = "invokeSuspend", n = {"client", "queryType", "client", "queryType", "client", "queryType"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FetchProductsResult>, Object> {
        final /* synthetic */ ProductRequest $params;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ OpenIapModule this$0;

        /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$fetchProducts$1$1$WhenMappings */
        /* JADX INFO: compiled from: OpenIapModule.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProductQueryType.values().length];
                try {
                    iArr[ProductQueryType.InApp.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProductQueryType.Subs.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ProductQueryType.All.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OpenIapModule openIapModule, ProductRequest productRequest, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = openIapModule;
            this.$params = productRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FetchProductsResult> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:37:0x00e3 A[LOOP:0: B:35:0x00dd->B:37:0x00e3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:39:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:41:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:45:0x011d A[LOOP:1: B:43:0x0117->B:45:0x011d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:49:0x014b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0159  */
        /* JADX WARN: Code duplicated, block: B:52:0x0169  */
        /* JADX WARN: Code duplicated, block: B:54:0x0171  */
        /* JADX WARN: Code duplicated, block: B:55:0x0181  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ProductQueryResult productQueryResult;
            ProductQueryResult productQueryResult2;
            List<ProductDetails> listEmptyList;
            LinkedHashMap linkedHashMap;
            List<ProductDetails> productDetails;
            LinkedHashMap linkedHashMap2;
            OpenIapModule openIapModule;
            ArrayList arrayList;
            ProductDetails productDetails2;
            ProductDetails productDetails3;
            ProductOrSubscription.ProductSubscriptionItem productSubscriptionItemUnavailableAllProduct;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return new FetchProductsResultProducts(this.this$0.toInAppProducts((ProductQueryResult) obj, this.$params.getSkus()));
                }
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return new FetchProductsResultSubscriptions(this.this$0.toSubscriptionProducts((ProductQueryResult) obj, this.$params.getSkus()));
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AllProductQueryResults allProductQueryResults = (AllProductQueryResults) obj;
                productQueryResult = (ProductQueryResult) allProductQueryResults.getInApp();
                productQueryResult2 = (ProductQueryResult) allProductQueryResults.getSubscriptions();
                if (productQueryResult != null) {
                    listEmptyList = productQueryResult.getProductDetails();
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<ProductDetails> list = listEmptyList;
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                for (Object obj2 : list) {
                    linkedHashMap.put(((ProductDetails) obj2).getProductId(), obj2);
                }
                productDetails = productQueryResult2 != null ? productQueryResult2.getProductDetails() : null;
                if (productDetails == null) {
                    productDetails = CollectionsKt.emptyList();
                }
                List<ProductDetails> list2 = productDetails;
                linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                for (Object obj3 : list2) {
                    linkedHashMap2.put(((ProductDetails) obj3).getProductId(), obj3);
                }
                List<String> skus = this.$params.getSkus();
                openIapModule = this.this$0;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(skus, 10));
                for (String str : skus) {
                    productDetails2 = (ProductDetails) linkedHashMap.get(str);
                    if (productDetails2 != null) {
                        productSubscriptionItemUnavailableAllProduct = new ProductOrSubscription.ProductItem(BillingConverters.INSTANCE.toInAppProduct(productDetails2));
                    } else {
                        productDetails3 = (ProductDetails) linkedHashMap2.get(str);
                        if (productDetails3 != null) {
                            productSubscriptionItemUnavailableAllProduct = new ProductOrSubscription.ProductSubscriptionItem(BillingConverters.INSTANCE.toSubscriptionProduct(productDetails3));
                        } else {
                            productSubscriptionItemUnavailableAllProduct = openIapModule.unavailableAllProduct(str, productQueryResult, productQueryResult2);
                        }
                    }
                    arrayList.add(productSubscriptionItemUnavailableAllProduct);
                }
                return new FetchProductsResultAll(arrayList);
            }
            ResultKt.throwOnFailure(obj);
            BillingClient billingClient = this.this$0.billingClient;
            if (billingClient == null) {
                throw OpenIapError.NotPrepared.INSTANCE;
            }
            if (!billingClient.isReady()) {
                throw OpenIapError.NotPrepared.INSTANCE;
            }
            if (this.$params.getSkus().isEmpty()) {
                throw OpenIapError.EmptySkuList.INSTANCE;
            }
            ProductQueryType type = this.$params.getType();
            if (type == null) {
                type = ProductQueryType.InApp;
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i2 == 1) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                this.L$1 = SpillingKt.nullOutSpilledVariable(type);
                this.label = 1;
                obj = HelpersKt.queryProductDetailsWithStatus(billingClient, this.this$0.productManager, this.this$0.activeOperations, this.$params.getSkus(), BillingClient.ProductType.INAPP, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return new FetchProductsResultProducts(this.this$0.toInAppProducts((ProductQueryResult) obj, this.$params.getSkus()));
            }
            if (i2 == 2) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                this.L$1 = SpillingKt.nullOutSpilledVariable(type);
                this.label = 2;
                obj = HelpersKt.queryProductDetailsWithStatus(billingClient, this.this$0.productManager, this.this$0.activeOperations, this.$params.getSkus(), BillingClient.ProductType.SUBS, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return new FetchProductsResultSubscriptions(this.this$0.toSubscriptionProducts((ProductQueryResult) obj, this.$params.getSkus()));
            }
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
            this.L$1 = SpillingKt.nullOutSpilledVariable(type);
            this.label = 3;
            obj = OpenIapModuleKt.collectAllProductQueryResults(new OpenIapModule$fetchProducts$1$1$results$1(billingClient, this.this$0, this.$params, null), new OpenIapModule$fetchProducts$1$1$results$2(billingClient, this.this$0, this.$params, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            AllProductQueryResults allProductQueryResults2 = (AllProductQueryResults) obj;
            productQueryResult = (ProductQueryResult) allProductQueryResults2.getInApp();
            productQueryResult2 = (ProductQueryResult) allProductQueryResults2.getSubscriptions();
            if (productQueryResult != null) {
                listEmptyList = productQueryResult.getProductDetails();
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<ProductDetails> list3 = listEmptyList;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
            while (r1.hasNext()) {
                linkedHashMap.put(((ProductDetails) obj2).getProductId(), obj2);
            }
            if (productQueryResult2 != null) {
            }
            if (productDetails == null) {
                productDetails = CollectionsKt.emptyList();
            }
            List<ProductDetails> list4 = productDetails;
            linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list4, 10)), 16));
            while (r1.hasNext()) {
                linkedHashMap2.put(((ProductDetails) obj3).getProductId(), obj3);
            }
            List<String> skus2 = this.$params.getSkus();
            openIapModule = this.this$0;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(skus2, 10));
            while (r1.hasNext()) {
                productDetails2 = (ProductDetails) linkedHashMap.get(str);
                if (productDetails2 != null) {
                    productSubscriptionItemUnavailableAllProduct = new ProductOrSubscription.ProductItem(BillingConverters.INSTANCE.toInAppProduct(productDetails2));
                } else {
                    productDetails3 = (ProductDetails) linkedHashMap2.get(str);
                    if (productDetails3 != null) {
                        productSubscriptionItemUnavailableAllProduct = new ProductOrSubscription.ProductSubscriptionItem(BillingConverters.INSTANCE.toSubscriptionProduct(productDetails3));
                    } else {
                        productSubscriptionItemUnavailableAllProduct = openIapModule.unavailableAllProduct(str, productQueryResult, productQueryResult2);
                    }
                }
                arrayList.add(productSubscriptionItemUnavailableAllProduct);
            }
            return new FetchProductsResultAll(arrayList);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductRequest productRequest = (ProductRequest) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(productRequest);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, productRequest, null), this);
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
