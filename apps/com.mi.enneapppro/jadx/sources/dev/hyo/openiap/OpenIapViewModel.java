package dev.hyo.openiap;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import dev.hyo.openiap.store.IapStatus;
import dev.hyo.openiap.store.OpenIapStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: OpenIapViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0006\u0010\u001a\u001a\u00020\u0017J\u001e\u0010\u001b\u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\r2\b\b\u0002\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u0017J\u001e\u0010!\u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\r2\b\b\u0002\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\r0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000b¨\u0006\""}, d2 = {"Ldev/hyo/openiap/OpenIapViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "app", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "store", "Ldev/hyo/openiap/store/OpenIapStore;", "isConnected", "Lkotlinx/coroutines/flow/StateFlow;", "", "()Lkotlinx/coroutines/flow/StateFlow;", "products", "", "Ldev/hyo/openiap/Product;", "getProducts", "availablePurchases", "Ldev/hyo/openiap/Purchase;", "getAvailablePurchases", "status", "Ldev/hyo/openiap/store/IapStatus;", "getStatus", "initConnection", "", "config", "Ldev/hyo/openiap/InitConnectionConfig;", "endConnection", "fetchProducts", "skus", "", "type", "Ldev/hyo/openiap/ProductQueryType;", "restorePurchases", "requestPurchase", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OpenIapViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final StateFlow<List<Purchase>> availablePurchases;
    private final StateFlow<Boolean> isConnected;
    private final StateFlow<List<Product>> products;
    private final StateFlow<IapStatus> status;
    private final OpenIapStore store;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenIapViewModel(Application app) {
        super(app);
        Intrinsics.checkNotNullParameter(app, "app");
        Context applicationContext = app.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        OpenIapStore openIapStore = new OpenIapStore(applicationContext);
        this.store = openIapStore;
        this.isConnected = openIapStore.isConnected();
        this.products = openIapStore.getProducts();
        this.availablePurchases = openIapStore.getAvailablePurchases();
        this.status = openIapStore.getStatus();
    }

    public final StateFlow<Boolean> isConnected() {
        return this.isConnected;
    }

    public final StateFlow<List<Product>> getProducts() {
        return this.products;
    }

    public final StateFlow<List<Purchase>> getAvailablePurchases() {
        return this.availablePurchases;
    }

    public final StateFlow<IapStatus> getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapViewModel$initConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapViewModel$initConnection$1", f = "OpenIapViewModel.kt", i = {0, 0, 0}, l = {22}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-OpenIapViewModel$initConnection$1$1"}, s = {"L$0", "L$1", "I$0"})
    static final class C04121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ InitConnectionConfig $config;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04121(InitConnectionConfig initConnectionConfig, Continuation<? super C04121> continuation) {
            super(2, continuation);
            this.$config = initConnectionConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04121 c04121 = OpenIapViewModel.this.new C04121(this.$config, continuation);
            c04121.L$0 = obj;
            return c04121;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OpenIapViewModel openIapViewModel = OpenIapViewModel.this;
                    InitConnectionConfig initConnectionConfig = this.$config;
                    Result.Companion companion = Result.INSTANCE;
                    Function2<InitConnectionConfig, Continuation<? super Boolean>, Object> initConnection = openIapViewModel.store.getInitConnection();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = initConnection.invoke(initConnectionConfig, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.m4249constructorimpl(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void initConnection$default(OpenIapViewModel openIapViewModel, InitConnectionConfig initConnectionConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            initConnectionConfig = null;
        }
        openIapViewModel.initConnection(initConnectionConfig);
    }

    public final void initConnection(InitConnectionConfig config) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04121(config, null), 3, null);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapViewModel$endConnection$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapViewModel$endConnection$1", f = "OpenIapViewModel.kt", i = {0, 0, 0}, l = {24}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-OpenIapViewModel$endConnection$1$1"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OpenIapViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OpenIapViewModel openIapViewModel = OpenIapViewModel.this;
                    Result.Companion companion = Result.INSTANCE;
                    Function1<Continuation<? super Boolean>, Object> endConnection = openIapViewModel.store.getEndConnection();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = endConnection.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.m4249constructorimpl(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    public final void endConnection() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapViewModel$fetchProducts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapViewModel$fetchProducts$1", f = "OpenIapViewModel.kt", i = {0, 0, 0, 0}, l = {30}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "request", "$i$a$-runCatching-OpenIapViewModel$fetchProducts$1$1"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class C04111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $skus;
        final /* synthetic */ ProductQueryType $type;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ OpenIapViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04111(List<String> list, ProductQueryType productQueryType, OpenIapViewModel openIapViewModel, Continuation<? super C04111> continuation) {
            super(2, continuation);
            this.$skus = list;
            this.$type = productQueryType;
            this.this$0 = openIapViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04111 c04111 = new C04111(this.$skus, this.$type, this.this$0, continuation);
            c04111.L$0 = obj;
            return c04111;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<String> list = this.$skus;
                    ProductQueryType productQueryType = this.$type;
                    OpenIapViewModel openIapViewModel = this.this$0;
                    Result.Companion companion = Result.INSTANCE;
                    ProductRequest productRequest = new ProductRequest(list, productQueryType);
                    Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> fetchProducts = openIapViewModel.store.getFetchProducts();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(productRequest);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = fetchProducts.invoke(productRequest, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.m4249constructorimpl((FetchProductsResult) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void fetchProducts$default(OpenIapViewModel openIapViewModel, List list, ProductQueryType productQueryType, int i, Object obj) {
        if ((i & 2) != 0) {
            productQueryType = ProductQueryType.All;
        }
        openIapViewModel.fetchProducts(list, productQueryType);
    }

    public final void fetchProducts(List<String> skus, ProductQueryType type) {
        Intrinsics.checkNotNullParameter(skus, "skus");
        Intrinsics.checkNotNullParameter(type, "type");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04111(skus, type, this, null), 3, null);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapViewModel$restorePurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapViewModel$restorePurchases$1", f = "OpenIapViewModel.kt", i = {0, 0, 0}, l = {38}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-OpenIapViewModel$restorePurchases$1$1"}, s = {"L$0", "L$1", "I$0"})
    static final class C04141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C04141(Continuation<? super C04141> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04141 c04141 = OpenIapViewModel.this.new C04141(continuation);
            c04141.L$0 = obj;
            return c04141;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OpenIapViewModel openIapViewModel = OpenIapViewModel.this;
                    Result.Companion companion = Result.INSTANCE;
                    Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> getAvailablePurchases = openIapViewModel.store.getGetAvailablePurchases();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = getAvailablePurchases.invoke(null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.m4249constructorimpl((List) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    public final void restorePurchases() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04141(null), 3, null);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapViewModel$requestPurchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapViewModel$requestPurchase$1", f = "OpenIapViewModel.kt", i = {0, 0, 0, 0}, l = {80}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "props", "$i$a$-runCatching-OpenIapViewModel$requestPurchase$1$1"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class C04131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $skus;
        final /* synthetic */ ProductQueryType $type;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ OpenIapViewModel this$0;

        /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapViewModel$requestPurchase$1$WhenMappings */
        /* JADX INFO: compiled from: OpenIapViewModel.kt */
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
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04131(ProductQueryType productQueryType, List<String> list, OpenIapViewModel openIapViewModel, Continuation<? super C04131> continuation) {
            super(2, continuation);
            this.$type = productQueryType;
            this.$skus = list;
            this.this$0 = openIapViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04131 c04131 = new C04131(this.$type, this.$skus, this.this$0, continuation);
            c04131.L$0 = obj;
            return c04131;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RequestPurchaseProps requestPurchaseProps;
            Object objInvoke;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProductQueryType productQueryType = this.$type;
                    List<String> list = this.$skus;
                    OpenIapViewModel openIapViewModel = this.this$0;
                    Result.Companion companion = Result.INSTANCE;
                    int i2 = WhenMappings.$EnumSwitchMapping$0[productQueryType.ordinal()];
                    if (i2 == 1) {
                        requestPurchaseProps = new RequestPurchaseProps(new RequestPurchaseProps.Request.Purchase(new RequestPurchasePropsByPlatforms(null, null, new RequestPurchaseAndroidProps(null, null, null, null, null, list, 17, null), null, 11, null)), productQueryType, null, 4, null);
                    } else if (i2 == 2) {
                        requestPurchaseProps = new RequestPurchaseProps(new RequestPurchaseProps.Request.Subscription(new RequestSubscriptionPropsByPlatforms(null, null, new RequestSubscriptionAndroidProps(null, null, null, null, null, null, null, list, null, null, 529, null), null, 11, null)), productQueryType, null, 4, null);
                    } else {
                        throw new IllegalArgumentException("type must be InApp or Subs");
                    }
                    Function2<RequestPurchaseProps, Continuation<? super RequestPurchaseResult>, Object> requestPurchase = openIapViewModel.store.getRequestPurchase();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(requestPurchaseProps);
                    this.I$0 = 0;
                    this.label = 1;
                    objInvoke = requestPurchase.invoke(requestPurchaseProps, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objInvoke = obj;
                }
                Result.m4249constructorimpl((RequestPurchaseResult) objInvoke);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void requestPurchase$default(OpenIapViewModel openIapViewModel, List list, ProductQueryType productQueryType, int i, Object obj) {
        if ((i & 2) != 0) {
            productQueryType = ProductQueryType.InApp;
        }
        openIapViewModel.requestPurchase(list, productQueryType);
    }

    public final void requestPurchase(List<String> skus, ProductQueryType type) {
        Intrinsics.checkNotNullParameter(skus, "skus");
        Intrinsics.checkNotNullParameter(type, "type");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04131(type, skus, this, null), 3, null);
    }
}
