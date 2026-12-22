package coil3.intercept;

import coil3.ComponentRegistry;
import coil3.EventListener;
import coil3.Image;
import coil3.ImageLoader;
import coil3.decode.DataSource;
import coil3.decode.ImageSource;
import coil3.fetch.FetchResult;
import coil3.fetch.ImageFetchResult;
import coil3.fetch.SourceFetchResult;
import coil3.memory.MemoryCache;
import coil3.memory.MemoryCacheService;
import coil3.request.ImageRequest;
import coil3.request.ImageResult;
import coil3.request.Options;
import coil3.request.RequestService;
import coil3.request.SuccessResult;
import coil3.size.Scale;
import coil3.size.Size;
import coil3.util.Logger;
import coil3.util.SystemCallbacks;
import coil3.util.UtilsKt;
import coil3.util.Utils_androidKt;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.imageutils.JfifUtil;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: EngineInterceptor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 (2\u00020\u0001:\u0002'(B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J.\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\u001dJ6\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\"J>\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcoil3/intercept/EngineInterceptor;", "Lcoil3/intercept/Interceptor;", "imageLoader", "Lcoil3/ImageLoader;", "systemCallbacks", "Lcoil3/util/SystemCallbacks;", "requestService", "Lcoil3/request/RequestService;", "logger", "Lcoil3/util/Logger;", "<init>", "(Lcoil3/ImageLoader;Lcoil3/util/SystemCallbacks;Lcoil3/request/RequestService;Lcoil3/util/Logger;)V", "memoryCacheService", "Lcoil3/memory/MemoryCacheService;", "intercept", "Lcoil3/request/ImageResult;", "chain", "Lcoil3/intercept/Interceptor$Chain;", "(Lcoil3/intercept/Interceptor$Chain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "Lcoil3/intercept/EngineInterceptor$ExecuteResult;", "request", "Lcoil3/request/ImageRequest;", "mappedData", "", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcoil3/request/Options;", "eventListener", "Lcoil3/EventListener;", "(Lcoil3/request/ImageRequest;Ljava/lang/Object;Lcoil3/request/Options;Lcoil3/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetch", "Lcoil3/fetch/FetchResult;", "components", "Lcoil3/ComponentRegistry;", "(Lcoil3/ComponentRegistry;Lcoil3/request/ImageRequest;Ljava/lang/Object;Lcoil3/request/Options;Lcoil3/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decode", "fetchResult", "Lcoil3/fetch/SourceFetchResult;", "(Lcoil3/fetch/SourceFetchResult;Lcoil3/ComponentRegistry;Lcoil3/request/ImageRequest;Ljava/lang/Object;Lcoil3/request/Options;Lcoil3/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExecuteResult", "Companion", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EngineInterceptor implements Interceptor {
    public static final String TAG = "EngineInterceptor";
    private final ImageLoader imageLoader;
    private final Logger logger;
    private final MemoryCacheService memoryCacheService;
    private final RequestService requestService;
    private final SystemCallbacks systemCallbacks;

    /* JADX INFO: renamed from: coil3.intercept.EngineInterceptor$decode$1, reason: invalid class name */
    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {JfifUtil.MARKER_SOFn}, m = "decode", n = {"this", "fetchResult", "components", "request", "mappedData", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "eventListener", "decoder", "searchIndex"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EngineInterceptor.this.decode(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: coil3.intercept.EngineInterceptor$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {115, 119, 137}, m = "execute", n = {"this", "request", "mappedData", "eventListener", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "components", "fetchResult", "this", "request", "eventListener", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "fetchResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C01631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C01631(Continuation<? super C01631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EngineInterceptor.this.execute(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: coil3.intercept.EngineInterceptor$fetch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {158}, m = "fetch", n = {"this", "components", "request", "mappedData", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "eventListener", "fetcher", "searchIndex"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
    static final class C01641 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C01641(Continuation<? super C01641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EngineInterceptor.this.fetch(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: coil3.intercept.EngineInterceptor$intercept$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0}, l = {64}, m = "intercept", n = {"chain"}, s = {"L$0"})
    static final class C01651 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01651(Continuation<? super C01651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EngineInterceptor.this.intercept(null, this);
        }
    }

    public EngineInterceptor(ImageLoader imageLoader, SystemCallbacks systemCallbacks, RequestService requestService, Logger logger) {
        this.imageLoader = imageLoader;
        this.systemCallbacks = systemCallbacks;
        this.requestService = requestService;
        this.logger = logger;
        this.memoryCacheService = new MemoryCacheService(imageLoader, requestService, logger);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // coil3.intercept.Interceptor
    public Object intercept(Interceptor.Chain chain, Continuation<? super ImageResult> continuation) {
        C01651 c01651;
        if (continuation instanceof C01651) {
            c01651 = (C01651) continuation;
            if ((c01651.label & Integer.MIN_VALUE) != 0) {
                c01651.label -= Integer.MIN_VALUE;
            } else {
                c01651 = new C01651(continuation);
            }
        } else {
            c01651 = new C01651(continuation);
        }
        Object objWithContext = c01651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c01651.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                ImageRequest request = chain.getRequest();
                Object data = request.getData();
                Size size = chain.getSize();
                EventListener eventListener = UtilsKt.getEventListener(chain);
                Options options = this.requestService.options(request, size);
                Scale scale = options.getScale();
                eventListener.mapStart(request, data);
                Object map = this.imageLoader.getComponents().map(data, options);
                eventListener.mapEnd(request, map);
                MemoryCache.Key keyNewCacheKey = this.memoryCacheService.newCacheKey(request, map, options, eventListener);
                MemoryCache.Value cacheValue = keyNewCacheKey != null ? this.memoryCacheService.getCacheValue(request, keyNewCacheKey, size, scale) : null;
                if (cacheValue != null) {
                    return this.memoryCacheService.newResult(chain, request, keyNewCacheKey, cacheValue);
                }
                CoroutineContext fetcherCoroutineContext = request.getFetcherCoroutineContext();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(request, map, options, eventListener, keyNewCacheKey, chain, null);
                c01651.L$0 = chain;
                c01651.label = 1;
                objWithContext = BuildersKt.withContext(fetcherCoroutineContext, anonymousClass2, c01651);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
            return objWithContext;
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                throw th;
            }
            return UtilsKt.ErrorResult(chain.getRequest(), th);
        }
    }

    /* JADX INFO: renamed from: coil3.intercept.EngineInterceptor$intercept$2, reason: invalid class name */
    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcoil3/request/SuccessResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SuccessResult>, Object> {
        final /* synthetic */ MemoryCache.Key $cacheKey;
        final /* synthetic */ Interceptor.Chain $chain;
        final /* synthetic */ EventListener $eventListener;
        final /* synthetic */ Object $mappedData;
        final /* synthetic */ Options $options;
        final /* synthetic */ ImageRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ImageRequest imageRequest, Object obj, Options options, EventListener eventListener, MemoryCache.Key key, Interceptor.Chain chain, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = imageRequest;
            this.$mappedData = obj;
            this.$options = options;
            this.$eventListener = eventListener;
            this.$cacheKey = key;
            this.$chain = chain;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EngineInterceptor.this.new AnonymousClass2(this.$request, this.$mappedData, this.$options, this.$eventListener, this.$cacheKey, this.$chain, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SuccessResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = EngineInterceptor.this.execute(this.$request, this.$mappedData, this.$options, this.$eventListener, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ExecuteResult executeResult = (ExecuteResult) obj;
            EngineInterceptor.this.systemCallbacks.registerMemoryPressureCallbacks();
            return new SuccessResult(executeResult.getImage(), this.$request, executeResult.getDataSource(), EngineInterceptor.this.memoryCacheService.setCacheValue(this.$cacheKey, this.$request, executeResult) ? this.$cacheKey : null, executeResult.getDiskCacheKey(), executeResult.isSampled(), UtilsKt.isPlaceholderCached(this.$chain));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x0123 A[Catch: all -> 0x01cf, TRY_LEAVE, TryCatch #2 {all -> 0x01cf, blocks: (B:36:0x0119, B:38:0x0123, B:44:0x0162, B:46:0x0166, B:61:0x01c9, B:62:0x01ce, B:27:0x00a6, B:29:0x00b8, B:32:0x00dc, B:31:0x00be), top: B:77:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0155  */
    /* JADX WARN: Code duplicated, block: B:44:0x0162 A[Catch: all -> 0x01cf, TRY_ENTER, TryCatch #2 {all -> 0x01cf, blocks: (B:36:0x0119, B:38:0x0123, B:44:0x0162, B:46:0x0166, B:61:0x01c9, B:62:0x01ce, B:27:0x00a6, B:29:0x00b8, B:32:0x00dc, B:31:0x00be), top: B:77:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0166 A[Catch: all -> 0x01cf, TRY_LEAVE, TryCatch #2 {all -> 0x01cf, blocks: (B:36:0x0119, B:38:0x0123, B:44:0x0162, B:46:0x0166, B:61:0x01c9, B:62:0x01ce, B:27:0x00a6, B:29:0x00b8, B:32:0x00dc, B:31:0x00be), top: B:77:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x018d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0190  */
    /* JADX WARN: Code duplicated, block: B:53:0x0193  */
    /* JADX WARN: Code duplicated, block: B:58:0x01be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x01c9 A[Catch: all -> 0x01cf, TRY_ENTER, TryCatch #2 {all -> 0x01cf, blocks: (B:36:0x0119, B:38:0x0123, B:44:0x0162, B:46:0x0166, B:61:0x01c9, B:62:0x01ce, B:27:0x00a6, B:29:0x00b8, B:32:0x00dc, B:31:0x00be), top: B:77:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, coil3.ComponentRegistry] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, coil3.ComponentRegistry] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, coil3.request.Options] */
    public final Object execute(ImageRequest imageRequest, Object obj, Options options, EventListener eventListener, Continuation<? super ExecuteResult> continuation) throws Throwable {
        C01631 c01631;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Object obj2;
        EventListener eventListener2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        ImageRequest imageRequest2;
        EngineInterceptor engineInterceptor;
        T t;
        FetchResult fetchResult;
        ExecuteResult executeResult;
        Ref.ObjectRef objectRef6;
        EventListener eventListener3;
        ImageRequest imageRequest3;
        Object objWithContext;
        EventListener eventListener4;
        ImageRequest imageRequest4;
        EngineInterceptor engineInterceptor2;
        SourceFetchResult sourceFetchResult;
        ImageSource source;
        T t2;
        SourceFetchResult sourceFetchResult2;
        Object objTransform;
        ImageSource source2;
        Object obj3;
        Object obj4;
        if (continuation instanceof C01631) {
            c01631 = (C01631) continuation;
            if ((c01631.label & Integer.MIN_VALUE) != 0) {
                c01631.label -= Integer.MIN_VALUE;
            } else {
                c01631 = new C01631(continuation);
            }
        } else {
            c01631 = new C01631(continuation);
        }
        C01631 c01632 = c01631;
        Object obj5 = c01632.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c01632.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj5);
            Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
            objectRef7.element = options;
            Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
            objectRef8.element = this.imageLoader.getComponents();
            objectRef = new Ref.ObjectRef();
            try {
                objectRef7.element = this.requestService.updateOptions((Options) objectRef7.element);
                if (imageRequest.getFetcherFactory() != null || imageRequest.getDecoderFactory() != null) {
                    objectRef8.element = UtilsKt.addFirst(UtilsKt.addFirst(((ComponentRegistry) objectRef8.element).newBuilder(), imageRequest.getFetcherFactory()), imageRequest.getDecoderFactory()).build();
                }
                ComponentRegistry componentRegistry = (ComponentRegistry) objectRef8.element;
                Options options2 = (Options) objectRef7.element;
                c01632.L$0 = this;
                c01632.L$1 = imageRequest;
                c01632.L$2 = obj;
                c01632.L$3 = eventListener;
                c01632.L$4 = objectRef7;
                c01632.L$5 = objectRef8;
                c01632.L$6 = objectRef;
                c01632.L$7 = objectRef;
                c01632.label = 1;
                Object objFetch = fetch(componentRegistry, imageRequest, obj, options2, eventListener, c01632);
                if (objFetch == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj2 = obj;
                eventListener2 = eventListener;
                objectRef3 = objectRef7;
                objectRef4 = objectRef8;
                objectRef5 = objectRef;
                imageRequest2 = imageRequest;
                engineInterceptor = this;
                t = objFetch;
                objectRef5.element = t;
                fetchResult = (FetchResult) objectRef.element;
                if (fetchResult instanceof SourceFetchResult) {
                    CoroutineContext decoderCoroutineContext = imageRequest2.getDecoderCoroutineContext();
                    EngineInterceptor$execute$executeResult$1 engineInterceptor$execute$executeResult$1 = new EngineInterceptor$execute$executeResult$1(engineInterceptor, objectRef, objectRef4, imageRequest2, obj2, objectRef3, eventListener2, null);
                    c01632.L$0 = engineInterceptor;
                    c01632.L$1 = imageRequest2;
                    c01632.L$2 = eventListener2;
                    c01632.L$3 = objectRef3;
                    c01632.L$4 = objectRef;
                    c01632.L$5 = null;
                    c01632.L$6 = null;
                    c01632.L$7 = null;
                    c01632.label = 2;
                    objWithContext = BuildersKt.withContext(decoderCoroutineContext, engineInterceptor$execute$executeResult$1, c01632);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    eventListener4 = eventListener2;
                    imageRequest4 = imageRequest2;
                    engineInterceptor2 = engineInterceptor;
                    objectRef2 = objectRef;
                    obj3 = objWithContext;
                    objectRef = objectRef2;
                    engineInterceptor = engineInterceptor2;
                    executeResult = (ExecuteResult) obj3;
                    objectRef6 = objectRef3;
                    imageRequest3 = imageRequest4;
                    eventListener3 = eventListener4;
                } else {
                    if (fetchResult instanceof ImageFetchResult) {
                        throw new NoWhenBranchMatchedException();
                    }
                    executeResult = new ExecuteResult(((ImageFetchResult) objectRef.element).getImage(), ((ImageFetchResult) objectRef.element).getIsSampled(), ((ImageFetchResult) objectRef.element).getDataSource(), null);
                    objectRef6 = objectRef3;
                    eventListener3 = eventListener2;
                    imageRequest3 = imageRequest2;
                }
                t2 = objectRef.element;
                if (t2 instanceof SourceFetchResult) {
                    sourceFetchResult2 = (SourceFetchResult) t2;
                } else {
                    sourceFetchResult2 = null;
                }
                if (sourceFetchResult2 != null) {
                    UtilsKt.closeQuietly(source2);
                }
                Options options3 = (Options) objectRef6.element;
                Logger logger = engineInterceptor.logger;
                c01632.L$0 = null;
                c01632.L$1 = null;
                c01632.L$2 = null;
                c01632.L$3 = null;
                c01632.L$4 = null;
                c01632.L$5 = null;
                c01632.L$6 = null;
                c01632.L$7 = null;
                c01632.label = 3;
                objTransform = EngineInterceptorKt.transform(executeResult, imageRequest3, options3, eventListener3, logger, c01632);
                obj4 = objTransform;
                if (objTransform == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th) {
                th = th;
                objectRef2 = objectRef;
                T t3 = objectRef2.element;
                if (t3 instanceof SourceFetchResult) {
                }
                if (sourceFetchResult != null) {
                    UtilsKt.closeQuietly(source);
                }
                throw th;
            }
        } else if (i == 1) {
            objectRef5 = (Ref.ObjectRef) c01632.L$7;
            Ref.ObjectRef objectRef9 = (Ref.ObjectRef) c01632.L$6;
            Ref.ObjectRef objectRef10 = (Ref.ObjectRef) c01632.L$5;
            Ref.ObjectRef objectRef11 = (Ref.ObjectRef) c01632.L$4;
            eventListener2 = (EventListener) c01632.L$3;
            Object obj6 = c01632.L$2;
            imageRequest2 = (ImageRequest) c01632.L$1;
            engineInterceptor = (EngineInterceptor) c01632.L$0;
            try {
                ResultKt.throwOnFailure(obj5);
                objectRef = objectRef9;
                objectRef4 = objectRef10;
                objectRef3 = objectRef11;
                obj2 = obj6;
                t = obj5;
                objectRef5.element = t;
                fetchResult = (FetchResult) objectRef.element;
                if (fetchResult instanceof SourceFetchResult) {
                    CoroutineContext decoderCoroutineContext2 = imageRequest2.getDecoderCoroutineContext();
                    EngineInterceptor$execute$executeResult$1 engineInterceptor$execute$executeResult$2 = new EngineInterceptor$execute$executeResult$1(engineInterceptor, objectRef, objectRef4, imageRequest2, obj2, objectRef3, eventListener2, null);
                    c01632.L$0 = engineInterceptor;
                    c01632.L$1 = imageRequest2;
                    c01632.L$2 = eventListener2;
                    c01632.L$3 = objectRef3;
                    c01632.L$4 = objectRef;
                    c01632.L$5 = null;
                    c01632.L$6 = null;
                    c01632.L$7 = null;
                    c01632.label = 2;
                    objWithContext = BuildersKt.withContext(decoderCoroutineContext2, engineInterceptor$execute$executeResult$2, c01632);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    eventListener4 = eventListener2;
                    imageRequest4 = imageRequest2;
                    engineInterceptor2 = engineInterceptor;
                    objectRef2 = objectRef;
                    obj3 = objWithContext;
                    objectRef = objectRef2;
                    engineInterceptor = engineInterceptor2;
                    executeResult = (ExecuteResult) obj3;
                    objectRef6 = objectRef3;
                    imageRequest3 = imageRequest4;
                    eventListener3 = eventListener4;
                } else {
                    if (fetchResult instanceof ImageFetchResult) {
                        throw new NoWhenBranchMatchedException();
                    }
                    executeResult = new ExecuteResult(((ImageFetchResult) objectRef.element).getImage(), ((ImageFetchResult) objectRef.element).getIsSampled(), ((ImageFetchResult) objectRef.element).getDataSource(), null);
                    objectRef6 = objectRef3;
                    eventListener3 = eventListener2;
                    imageRequest3 = imageRequest2;
                }
                t2 = objectRef.element;
                if (t2 instanceof SourceFetchResult) {
                    sourceFetchResult2 = (SourceFetchResult) t2;
                } else {
                    sourceFetchResult2 = null;
                }
                if (sourceFetchResult2 != null) {
                    UtilsKt.closeQuietly(source2);
                }
                Options options4 = (Options) objectRef6.element;
                Logger logger2 = engineInterceptor.logger;
                c01632.L$0 = null;
                c01632.L$1 = null;
                c01632.L$2 = null;
                c01632.L$3 = null;
                c01632.L$4 = null;
                c01632.L$5 = null;
                c01632.L$6 = null;
                c01632.L$7 = null;
                c01632.label = 3;
                objTransform = EngineInterceptorKt.transform(executeResult, imageRequest3, options4, eventListener3, logger2, c01632);
                obj4 = objTransform;
                if (objTransform == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                th = th2;
                objectRef2 = objectRef9;
                T t4 = objectRef2.element;
                if (t4 instanceof SourceFetchResult) {
                }
                if (sourceFetchResult != null && (source = sourceFetchResult.getSource()) != null) {
                    UtilsKt.closeQuietly(source);
                }
                throw th;
            }
        } else if (i == 2) {
            objectRef2 = (Ref.ObjectRef) c01632.L$4;
            objectRef3 = (Ref.ObjectRef) c01632.L$3;
            eventListener4 = (EventListener) c01632.L$2;
            imageRequest4 = (ImageRequest) c01632.L$1;
            engineInterceptor2 = (EngineInterceptor) c01632.L$0;
            try {
                ResultKt.throwOnFailure(obj5);
                obj3 = obj5;
                objectRef = objectRef2;
                engineInterceptor = engineInterceptor2;
                executeResult = (ExecuteResult) obj3;
                objectRef6 = objectRef3;
                imageRequest3 = imageRequest4;
                eventListener3 = eventListener4;
                t2 = objectRef.element;
                if (t2 instanceof SourceFetchResult) {
                    sourceFetchResult2 = (SourceFetchResult) t2;
                } else {
                    sourceFetchResult2 = null;
                }
                if (sourceFetchResult2 != null && (source2 = sourceFetchResult2.getSource()) != null) {
                    UtilsKt.closeQuietly(source2);
                }
                Options options5 = (Options) objectRef6.element;
                Logger logger3 = engineInterceptor.logger;
                c01632.L$0 = null;
                c01632.L$1 = null;
                c01632.L$2 = null;
                c01632.L$3 = null;
                c01632.L$4 = null;
                c01632.L$5 = null;
                c01632.L$6 = null;
                c01632.L$7 = null;
                c01632.label = 3;
                objTransform = EngineInterceptorKt.transform(executeResult, imageRequest3, options5, eventListener3, logger3, c01632);
                obj4 = objTransform;
                if (objTransform == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th3) {
                th = th3;
                T t5 = objectRef2.element;
                sourceFetchResult = t5 instanceof SourceFetchResult ? (SourceFetchResult) t5 : null;
                if (sourceFetchResult != null) {
                    UtilsKt.closeQuietly(source);
                }
                throw th;
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj5);
            obj4 = obj5;
        }
        ExecuteResult executeResult2 = (ExecuteResult) obj4;
        Utils_androidKt.prepareToDraw(executeResult2.getImage());
        return executeResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    /* JADX WARN: Code duplicated, block: B:19:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:24:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0092 -> B:21:0x0096). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object fetch(coil3.ComponentRegistry r10, coil3.request.ImageRequest r11, java.lang.Object r12, coil3.request.Options r13, coil3.EventListener r14, kotlin.coroutines.Continuation<? super coil3.fetch.FetchResult> r15) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.intercept.EngineInterceptor.fetch(coil3.ComponentRegistry, coil3.request.ImageRequest, java.lang.Object, coil3.request.Options, coil3.EventListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00ad -> B:21:0x00b5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object decode(coil3.fetch.SourceFetchResult r18, coil3.ComponentRegistry r19, coil3.request.ImageRequest r20, java.lang.Object r21, coil3.request.Options r22, coil3.EventListener r23, kotlin.coroutines.Continuation<? super coil3.intercept.EngineInterceptor.ExecuteResult> r24) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.intercept.EngineInterceptor.decode(coil3.fetch.SourceFetchResult, coil3.ComponentRegistry, coil3.request.ImageRequest, java.lang.Object, coil3.request.Options, coil3.EventListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcoil3/intercept/EngineInterceptor$ExecuteResult;", "", "image", "Lcoil3/Image;", "isSampled", "", "dataSource", "Lcoil3/decode/DataSource;", "diskCacheKey", "", "<init>", "(Lcoil3/Image;ZLcoil3/decode/DataSource;Ljava/lang/String;)V", "getImage", "()Lcoil3/Image;", "()Z", "getDataSource", "()Lcoil3/decode/DataSource;", "getDiskCacheKey", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ExecuteResult {
        private final DataSource dataSource;
        private final String diskCacheKey;
        private final Image image;
        private final boolean isSampled;

        public static /* synthetic */ ExecuteResult copy$default(ExecuteResult executeResult, Image image, boolean z, DataSource dataSource, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                image = executeResult.image;
            }
            if ((i & 2) != 0) {
                z = executeResult.isSampled;
            }
            if ((i & 4) != 0) {
                dataSource = executeResult.dataSource;
            }
            if ((i & 8) != 0) {
                str = executeResult.diskCacheKey;
            }
            return executeResult.copy(image, z, dataSource, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsSampled() {
            return this.isSampled;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final DataSource getDataSource() {
            return this.dataSource;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDiskCacheKey() {
            return this.diskCacheKey;
        }

        public final ExecuteResult copy(Image image, boolean isSampled, DataSource dataSource, String diskCacheKey) {
            return new ExecuteResult(image, isSampled, dataSource, diskCacheKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExecuteResult)) {
                return false;
            }
            ExecuteResult executeResult = (ExecuteResult) other;
            return Intrinsics.areEqual(this.image, executeResult.image) && this.isSampled == executeResult.isSampled && this.dataSource == executeResult.dataSource && Intrinsics.areEqual(this.diskCacheKey, executeResult.diskCacheKey);
        }

        public int hashCode() {
            int iHashCode = ((((this.image.hashCode() * 31) + Boolean.hashCode(this.isSampled)) * 31) + this.dataSource.hashCode()) * 31;
            String str = this.diskCacheKey;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ExecuteResult(image=" + this.image + ", isSampled=" + this.isSampled + ", dataSource=" + this.dataSource + ", diskCacheKey=" + this.diskCacheKey + ')';
        }

        public ExecuteResult(Image image, boolean z, DataSource dataSource, String str) {
            this.image = image;
            this.isSampled = z;
            this.dataSource = dataSource;
            this.diskCacheKey = str;
        }

        public final Image getImage() {
            return this.image;
        }

        public final boolean isSampled() {
            return this.isSampled;
        }

        public final DataSource getDataSource() {
            return this.dataSource;
        }

        public final String getDiskCacheKey() {
            return this.diskCacheKey;
        }
    }
}
