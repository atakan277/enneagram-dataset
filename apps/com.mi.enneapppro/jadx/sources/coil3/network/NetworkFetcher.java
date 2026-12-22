package coil3.network;

import android.content.Context;
import androidx.compose.runtime.ComposerKt;
import androidx.exifinterface.media.ExifInterface;
import coil3.ImageLoader;
import coil3.Uri;
import coil3.decode.DataSource;
import coil3.decode.ImageSource;
import coil3.decode.ImageSourceKt;
import coil3.disk.DiskCache;
import coil3.fetch.FetchResult;
import coil3.fetch.Fetcher;
import coil3.fetch.SourceFetchResult;
import coil3.network.internal.SingleParameterLazy;
import coil3.network.internal.SingleParameterLazyKt;
import coil3.network.internal.UtilsKt;
import coil3.network.internal.Utils_androidKt;
import coil3.request.Options;
import coil3.util.MimeTypeMap;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: compiled from: NetworkFetcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00016BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J4\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u001bH\u0002J@\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00020\u001b2\"\u0010\"\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H 0$\u0012\u0006\u0012\u0004\u0018\u00010%0#H\u0082@¢\u0006\u0002\u0010&J\u001c\u0010'\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0003H\u0007J\u000e\u0010)\u001a\u0004\u0018\u00010\u0019*\u00020\u0015H\u0002J\f\u0010*\u001a\u00020+*\u00020\u0015H\u0002J\u0012\u0010*\u001a\u00020+*\u00020,H\u0082@¢\u0006\u0002\u0010-J\f\u0010*\u001a\u00020+*\u00020.H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lcoil3/network/NetworkFetcher;", "Lcoil3/fetch/Fetcher;", "url", "", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcoil3/request/Options;", "networkClient", "Lkotlin/Lazy;", "Lcoil3/network/NetworkClient;", "diskCache", "Lcoil3/disk/DiskCache;", "cacheStrategy", "Lcoil3/network/CacheStrategy;", "connectivityChecker", "Lcoil3/network/ConnectivityChecker;", "<init>", "(Ljava/lang/String;Lcoil3/request/Options;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lcoil3/network/ConnectivityChecker;)V", "fetch", "Lcoil3/fetch/FetchResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readFromDiskCache", "Lcoil3/disk/DiskCache$Snapshot;", "writeToDiskCache", "snapshot", "cacheResponse", "Lcoil3/network/NetworkResponse;", "networkRequest", "Lcoil3/network/NetworkRequest;", "networkResponse", "(Lcoil3/disk/DiskCache$Snapshot;Lcoil3/network/NetworkResponse;Lcoil3/network/NetworkRequest;Lcoil3/network/NetworkResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newRequest", "executeNetworkRequest", ExifInterface.GPS_DIRECTION_TRUE, "request", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcoil3/network/NetworkRequest;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMimeType", "contentType", "toNetworkResponseOrNull", "toImageSource", "Lcoil3/decode/ImageSource;", "Lcoil3/network/NetworkResponseBody;", "(Lcoil3/network/NetworkResponseBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokio/Buffer;", "diskCacheKey", "getDiskCacheKey", "()Ljava/lang/String;", "fileSystem", "Lokio/FileSystem;", "getFileSystem", "()Lokio/FileSystem;", "Factory", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkFetcher implements Fetcher {
    private final Lazy<CacheStrategy> cacheStrategy;
    private final ConnectivityChecker connectivityChecker;
    private final Lazy<DiskCache> diskCache;
    private final Lazy<NetworkClient> networkClient;
    private final Options options;
    private final String url;

    /* JADX INFO: renamed from: coil3.network.NetworkFetcher$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {0, 0, 0, 1, 1, 2}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT, 74, 102}, m = "fetch", n = {"this", "snapshot", "cacheResponse", "this", "snapshot", "snapshot"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkFetcher.this.fetch(this);
        }
    }

    /* JADX INFO: renamed from: coil3.network.NetworkFetcher$toImageSource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {0, 0}, l = {244}, m = "toImageSource", n = {"this", "buffer"}, s = {"L$0", "L$1"})
    static final class C01671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01671(Continuation<? super C01671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkFetcher.this.toImageSource(null, this);
        }
    }

    /* JADX INFO: renamed from: coil3.network.NetworkFetcher$writeToDiskCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {0, 0, 0, 1, 1, 1}, l = {138, 153}, m = "writeToDiskCache", n = {"this", "snapshot", "networkResponse", "networkResponse", "modifiedNetworkResponse", "editor"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C01681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01681(Continuation<? super C01681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkFetcher.this.writeToDiskCache(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkFetcher(String str, Options options, Lazy<? extends NetworkClient> lazy, Lazy<? extends DiskCache> lazy2, Lazy<? extends CacheStrategy> lazy3, ConnectivityChecker connectivityChecker) {
        this.url = str;
        this.options = options;
        this.networkClient = lazy;
        this.diskCache = lazy2;
        this.cacheStrategy = lazy3;
        this.connectivityChecker = connectivityChecker;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0123 A[Catch: Exception -> 0x0169, TryCatch #1 {Exception -> 0x0169, blocks: (B:21:0x004d, B:58:0x0149, B:60:0x014d, B:44:0x00ef, B:46:0x00f7, B:51:0x0123, B:54:0x012d, B:53:0x0129, B:29:0x007a, B:31:0x0083, B:38:0x00ba, B:40:0x00c8, B:34:0x009a, B:36:0x00a4), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0129 A[Catch: Exception -> 0x0169, TryCatch #1 {Exception -> 0x0169, blocks: (B:21:0x004d, B:58:0x0149, B:60:0x014d, B:44:0x00ef, B:46:0x00f7, B:51:0x0123, B:54:0x012d, B:53:0x0129, B:29:0x007a, B:31:0x0083, B:38:0x00ba, B:40:0x00c8, B:34:0x009a, B:36:0x00a4), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0147 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0148  */
    /* JADX WARN: Code duplicated, block: B:60:0x014d A[Catch: Exception -> 0x0169, TRY_LEAVE, TryCatch #1 {Exception -> 0x0169, blocks: (B:21:0x004d, B:58:0x0149, B:60:0x014d, B:44:0x00ef, B:46:0x00f7, B:51:0x0123, B:54:0x012d, B:53:0x0129, B:29:0x007a, B:31:0x0083, B:38:0x00ba, B:40:0x00c8, B:34:0x009a, B:36:0x00a4), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0164 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0165  */
    /* JADX WARN: Code duplicated, block: B:70:0x0171  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, coil3.disk.DiskCache$Snapshot] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v18, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, coil3.network.NetworkResponse] */
    @Override // coil3.fetch.Fetcher
    public Object fetch(Continuation<? super FetchResult> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        ?? r2;
        DiskCache.Snapshot snapshot;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        NetworkFetcher networkFetcher;
        CacheStrategy.ReadResult readResult;
        NetworkFetcher networkFetcher2;
        Ref.ObjectRef objectRef3;
        NetworkRequest networkRequestNewRequest;
        NetworkFetcher networkFetcher3;
        SourceFetchResult sourceFetchResult;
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
        Object objExecuteNetworkRequest = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r4 = anonymousClass1.label;
        try {
            if (r4 == 0) {
                ResultKt.throwOnFailure(objExecuteNetworkRequest);
                objectRef = new Ref.ObjectRef();
                objectRef.element = readFromDiskCache();
                Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                if (objectRef.element != null) {
                    Long size = getFileSystem().metadata(((DiskCache.Snapshot) objectRef.element).getMetadata()).getSize();
                    if (size != null && size.longValue() == 0) {
                        return new SourceFetchResult(toImageSource((DiskCache.Snapshot) objectRef.element), getMimeType(this.url, null), DataSource.DISK);
                    }
                    objectRef4.element = toNetworkResponseOrNull((DiskCache.Snapshot) objectRef.element);
                    if (objectRef4.element != null) {
                        CacheStrategy value = this.cacheStrategy.getValue();
                        NetworkResponse networkResponse = (NetworkResponse) objectRef4.element;
                        NetworkRequest networkRequestNewRequest2 = newRequest();
                        Options options = this.options;
                        anonymousClass1.L$0 = this;
                        anonymousClass1.L$1 = objectRef;
                        anonymousClass1.L$2 = objectRef4;
                        anonymousClass1.label = 1;
                        Object obj = value.read(networkResponse, networkRequestNewRequest2, options, anonymousClass1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        networkFetcher2 = this;
                        objectRef3 = objectRef4;
                        objExecuteNetworkRequest = obj;
                    }
                    if (readResult != null || (networkRequestNewRequest = readResult.getRequest()) == null) {
                        networkRequestNewRequest = networkFetcher.newRequest();
                    }
                    NetworkFetcher$fetch$fetchResult$1 networkFetcher$fetch$fetchResult$1 = new NetworkFetcher$fetch$fetchResult$1(objectRef, networkFetcher, objectRef2, networkRequestNewRequest, null);
                    anonymousClass1.L$0 = networkFetcher;
                    anonymousClass1.L$1 = objectRef;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    objExecuteNetworkRequest = networkFetcher.executeNetworkRequest(networkRequestNewRequest, networkFetcher$fetch$fetchResult$1, anonymousClass1);
                    if (objExecuteNetworkRequest == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    networkFetcher3 = networkFetcher;
                    sourceFetchResult = (SourceFetchResult) objExecuteNetworkRequest;
                    if (sourceFetchResult == null) {
                        return sourceFetchResult;
                    }
                    NetworkRequest networkRequestNewRequest3 = networkFetcher3.newRequest();
                    C01662 c01662 = networkFetcher3.new C01662(null);
                    anonymousClass1.L$0 = objectRef;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    objExecuteNetworkRequest = networkFetcher3.executeNetworkRequest(networkRequestNewRequest3, c01662, anonymousClass1);
                    if (objExecuteNetworkRequest == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = objectRef;
                    return (SourceFetchResult) objExecuteNetworkRequest;
                }
                objectRef2 = objectRef4;
                networkFetcher = this;
                readResult = null;
                if (readResult != null) {
                    networkRequestNewRequest = networkFetcher.newRequest();
                } else {
                    networkRequestNewRequest = networkFetcher.newRequest();
                }
                NetworkFetcher$fetch$fetchResult$1 networkFetcher$fetch$fetchResult$2 = new NetworkFetcher$fetch$fetchResult$1(objectRef, networkFetcher, objectRef2, networkRequestNewRequest, null);
                anonymousClass1.L$0 = networkFetcher;
                anonymousClass1.L$1 = objectRef;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                objExecuteNetworkRequest = networkFetcher.executeNetworkRequest(networkRequestNewRequest, networkFetcher$fetch$fetchResult$2, anonymousClass1);
                if (objExecuteNetworkRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                networkFetcher3 = networkFetcher;
                sourceFetchResult = (SourceFetchResult) objExecuteNetworkRequest;
                if (sourceFetchResult == null) {
                    return sourceFetchResult;
                }
                NetworkRequest networkRequestNewRequest4 = networkFetcher3.newRequest();
                C01662 c01663 = networkFetcher3.new C01662(null);
                anonymousClass1.L$0 = objectRef;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                objExecuteNetworkRequest = networkFetcher3.executeNetworkRequest(networkRequestNewRequest4, c01663, anonymousClass1);
                if (objExecuteNetworkRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r2 = objectRef;
                return (SourceFetchResult) objExecuteNetworkRequest;
            }
            if (r4 != 1) {
                if (r4 != 2) {
                    if (r4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r2 = (Ref.ObjectRef) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objExecuteNetworkRequest);
                        r2 = r2;
                        return (SourceFetchResult) objExecuteNetworkRequest;
                    } catch (Exception e) {
                        e = e;
                        snapshot = (DiskCache.Snapshot) r2.element;
                        if (snapshot != null) {
                            UtilsKt.closeQuietly(snapshot);
                        }
                        throw e;
                    }
                }
                objectRef = (Ref.ObjectRef) anonymousClass1.L$1;
                networkFetcher3 = (NetworkFetcher) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objExecuteNetworkRequest);
                sourceFetchResult = (SourceFetchResult) objExecuteNetworkRequest;
                if (sourceFetchResult == null) {
                    return sourceFetchResult;
                }
                NetworkRequest networkRequestNewRequest5 = networkFetcher3.newRequest();
                C01662 c01664 = networkFetcher3.new C01662(null);
                anonymousClass1.L$0 = objectRef;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                objExecuteNetworkRequest = networkFetcher3.executeNetworkRequest(networkRequestNewRequest5, c01664, anonymousClass1);
                if (objExecuteNetworkRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r2 = objectRef;
                return (SourceFetchResult) objExecuteNetworkRequest;
            }
            Ref.ObjectRef objectRef5 = (Ref.ObjectRef) anonymousClass1.L$2;
            Ref.ObjectRef objectRef6 = (Ref.ObjectRef) anonymousClass1.L$1;
            networkFetcher2 = (NetworkFetcher) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objExecuteNetworkRequest);
                objectRef3 = objectRef5;
                objectRef = objectRef6;
            } catch (Exception e2) {
                e = e2;
                r2 = objectRef6;
                snapshot = (DiskCache.Snapshot) r2.element;
                if (snapshot != null) {
                    UtilsKt.closeQuietly(snapshot);
                }
                throw e;
            }
            readResult = (CacheStrategy.ReadResult) objExecuteNetworkRequest;
            if (readResult.getResponse() != null) {
                return new SourceFetchResult(networkFetcher2.toImageSource((DiskCache.Snapshot) objectRef.element), networkFetcher2.getMimeType(networkFetcher2.url, readResult.getResponse().getHeaders().get("Content-Type")), DataSource.DISK);
            }
            objectRef2 = objectRef3;
            networkFetcher = networkFetcher2;
            if (readResult != null) {
                networkRequestNewRequest = networkFetcher.newRequest();
            } else {
                networkRequestNewRequest = networkFetcher.newRequest();
            }
            NetworkFetcher$fetch$fetchResult$1 networkFetcher$fetch$fetchResult$3 = new NetworkFetcher$fetch$fetchResult$1(objectRef, networkFetcher, objectRef2, networkRequestNewRequest, null);
            anonymousClass1.L$0 = networkFetcher;
            anonymousClass1.L$1 = objectRef;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 2;
            objExecuteNetworkRequest = networkFetcher.executeNetworkRequest(networkRequestNewRequest, networkFetcher$fetch$fetchResult$3, anonymousClass1);
            if (objExecuteNetworkRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
            networkFetcher3 = networkFetcher;
            sourceFetchResult = (SourceFetchResult) objExecuteNetworkRequest;
            if (sourceFetchResult == null) {
                return sourceFetchResult;
            }
            NetworkRequest networkRequestNewRequest6 = networkFetcher3.newRequest();
            C01662 c01665 = networkFetcher3.new C01662(null);
            anonymousClass1.L$0 = objectRef;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 3;
            objExecuteNetworkRequest = networkFetcher3.executeNetworkRequest(networkRequestNewRequest6, c01665, anonymousClass1);
            if (objExecuteNetworkRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
            r2 = objectRef;
            return (SourceFetchResult) objExecuteNetworkRequest;
        } catch (Exception e3) {
            e = e3;
            r2 = r4;
        }
    }

    /* JADX INFO: renamed from: coil3.network.NetworkFetcher$fetch$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcoil3/fetch/SourceFetchResult;", "response", "Lcoil3/network/NetworkResponse;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher$fetch$2", f = "NetworkFetcher.kt", i = {0}, l = {104}, m = "invokeSuspend", n = {"response"}, s = {"L$0"})
    static final class C01662 extends SuspendLambda implements Function2<NetworkResponse, Continuation<? super SourceFetchResult>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C01662(Continuation<? super C01662> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01662 c01662 = NetworkFetcher.this.new C01662(continuation);
            c01662.L$0 = obj;
            return c01662;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NetworkResponse networkResponse, Continuation<? super SourceFetchResult> continuation) {
            return ((C01662) create(networkResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NetworkResponse networkResponse;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NetworkResponse networkResponse2 = (NetworkResponse) this.L$0;
                this.L$0 = networkResponse2;
                this.label = 1;
                Object imageSource = NetworkFetcher.this.toImageSource(UtilsKt.requireBody(networkResponse2), this);
                if (imageSource == coroutine_suspended) {
                    return coroutine_suspended;
                }
                networkResponse = networkResponse2;
                obj = imageSource;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                networkResponse = (NetworkResponse) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            NetworkFetcher networkFetcher = NetworkFetcher.this;
            return new SourceFetchResult((ImageSource) obj, networkFetcher.getMimeType(networkFetcher.url, networkResponse.getHeaders().get("Content-Type")), DataSource.NETWORK);
        }
    }

    private final DiskCache.Snapshot readFromDiskCache() {
        DiskCache value;
        if (!this.options.getDiskCachePolicy().getReadEnabled() || (value = this.diskCache.getValue()) == null) {
            return null;
        }
        return value.openSnapshot(getDiskCacheKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa A[Catch: Exception -> 0x0120, TryCatch #0 {Exception -> 0x0120, blocks: (B:41:0x00c4, B:57:0x00fa, B:59:0x0100, B:65:0x011f, B:55:0x00f5, B:51:0x00ef, B:42:0x00d8), top: B:75:0x00c4, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0100 A[Catch: Exception -> 0x0120, TRY_LEAVE, TryCatch #0 {Exception -> 0x0120, blocks: (B:41:0x00c4, B:57:0x00fa, B:59:0x0100, B:65:0x011f, B:55:0x00f5, B:51:0x00ef, B:42:0x00d8), top: B:75:0x00c4, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x011f A[Catch: Exception -> 0x0120, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0120, blocks: (B:41:0x00c4, B:57:0x00fa, B:59:0x0100, B:65:0x011f, B:55:0x00f5, B:51:0x00ef, B:42:0x00d8), top: B:75:0x00c4, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0138  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object writeToDiskCache(DiskCache.Snapshot snapshot, NetworkResponse networkResponse, NetworkRequest networkRequest, NetworkResponse networkResponse2, Continuation<? super DiskCache.Snapshot> continuation) throws Exception {
        C01681 c01681;
        NetworkResponse networkResponse3;
        Object objWrite;
        NetworkFetcher networkFetcher;
        DiskCache.Editor editor;
        DiskCache.Editor editorOpenEditor;
        NetworkResponse networkResponse4;
        NetworkResponse networkResponse5;
        DiskCache.Editor editor2;
        BufferedSink bufferedSinkBuffer;
        NetworkResponseBody body;
        FileSystem fileSystem;
        Path data;
        NetworkResponseBody body2;
        NetworkResponseBody body3;
        DiskCache.Snapshot snapshot2 = snapshot;
        if (continuation instanceof C01681) {
            c01681 = (C01681) continuation;
            if ((c01681.label & Integer.MIN_VALUE) != 0) {
                c01681.label -= Integer.MIN_VALUE;
            } else {
                c01681 = new C01681(continuation);
            }
        } else {
            c01681 = new C01681(continuation);
        }
        Object obj = c01681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c01681.label;
        Throwable th = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.options.getDiskCachePolicy().getWriteEnabled()) {
                if (snapshot2 != null) {
                    UtilsKt.closeQuietly(snapshot2);
                }
                return null;
            }
            CacheStrategy value = this.cacheStrategy.getValue();
            Options options = this.options;
            c01681.L$0 = this;
            c01681.L$1 = snapshot2;
            networkResponse3 = networkResponse2;
            c01681.L$2 = networkResponse3;
            c01681.label = 1;
            objWrite = value.write(networkResponse, networkRequest, networkResponse2, options, c01681);
            if (objWrite == coroutine_suspended) {
                return coroutine_suspended;
            }
            networkFetcher = this;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                editor2 = (DiskCache.Editor) c01681.L$2;
                networkResponse5 = (NetworkResponse) c01681.L$1;
                networkResponse4 = (NetworkResponse) c01681.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    return editor2.commitAndOpenSnapshot();
                } catch (Exception e) {
                    e = e;
                    UtilsKt.abortQuietly(editor2);
                    body2 = networkResponse4.getBody();
                    if (body2 != null) {
                        UtilsKt.closeQuietly(body2);
                    }
                    body3 = networkResponse5.getBody();
                    if (body3 != null) {
                        UtilsKt.closeQuietly(body3);
                    }
                    throw e;
                }
            }
            NetworkResponse networkResponse6 = (NetworkResponse) c01681.L$2;
            DiskCache.Snapshot snapshot3 = (DiskCache.Snapshot) c01681.L$1;
            networkFetcher = (NetworkFetcher) c01681.L$0;
            ResultKt.throwOnFailure(obj);
            networkResponse3 = networkResponse6;
            snapshot2 = snapshot3;
            objWrite = obj;
        }
        NetworkResponse response = ((CacheStrategy.WriteResult) objWrite).getResponse();
        if (response == null) {
            return null;
        }
        if (snapshot2 != null) {
            editorOpenEditor = snapshot2.closeAndOpenEditor();
        } else {
            DiskCache value2 = networkFetcher.diskCache.getValue();
            if (value2 != null) {
                editorOpenEditor = value2.openEditor(networkFetcher.getDiskCacheKey());
            } else {
                editor = null;
            }
            if (editor == null) {
                return null;
            }
            try {
                bufferedSinkBuffer = Okio.buffer(networkFetcher.getFileSystem().sink(editor.getMetadata(), false));
                try {
                    CacheNetworkResponse.INSTANCE.writeTo(response, bufferedSinkBuffer);
                    Unit unit = Unit.INSTANCE;
                    if (bufferedSinkBuffer != null) {
                        try {
                            bufferedSinkBuffer.close();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (bufferedSinkBuffer != null) {
                        try {
                            bufferedSinkBuffer.close();
                        } catch (Throwable th4) {
                            ExceptionsKt.addSuppressed(th, th4);
                        }
                    }
                }
                if (th == null) {
                    body = response.getBody();
                    if (body != null) {
                        fileSystem = networkFetcher.getFileSystem();
                        data = editor.getData();
                        c01681.L$0 = networkResponse3;
                        c01681.L$1 = response;
                        c01681.L$2 = editor;
                        c01681.label = 2;
                        if (body.writeTo(fileSystem, data, c01681) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    networkResponse4 = networkResponse3;
                    networkResponse5 = response;
                    editor2 = editor;
                    return editor2.commitAndOpenSnapshot();
                }
                throw th;
            } catch (Exception e2) {
                e = e2;
                networkResponse4 = networkResponse3;
                networkResponse5 = response;
                editor2 = editor;
                UtilsKt.abortQuietly(editor2);
                body2 = networkResponse4.getBody();
                if (body2 != null) {
                    UtilsKt.closeQuietly(body2);
                }
                body3 = networkResponse5.getBody();
                if (body3 != null) {
                    UtilsKt.closeQuietly(body3);
                }
                throw e;
            }
        }
        editor = editorOpenEditor;
        if (editor == null) {
            return null;
        }
        bufferedSinkBuffer = Okio.buffer(networkFetcher.getFileSystem().sink(editor.getMetadata(), false));
        CacheNetworkResponse.INSTANCE.writeTo(response, bufferedSinkBuffer);
        Unit unit2 = Unit.INSTANCE;
        if (bufferedSinkBuffer != null) {
            bufferedSinkBuffer.close();
        }
        if (th == null) {
            body = response.getBody();
            if (body != null) {
                fileSystem = networkFetcher.getFileSystem();
                data = editor.getData();
                c01681.L$0 = networkResponse3;
                c01681.L$1 = response;
                c01681.L$2 = editor;
                c01681.label = 2;
                if (body.writeTo(fileSystem, data, c01681) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            networkResponse4 = networkResponse3;
            networkResponse5 = response;
            editor2 = editor;
            return editor2.commitAndOpenSnapshot();
        }
        throw th;
    }

    private final NetworkRequest newRequest() {
        NetworkHeaders.Builder builderNewBuilder = ImageRequestsKt.getHttpHeaders(this.options).newBuilder();
        boolean readEnabled = this.options.getDiskCachePolicy().getReadEnabled();
        boolean z = this.options.getNetworkCachePolicy().getReadEnabled() && this.connectivityChecker.isOnline();
        if (!z && readEnabled) {
            builderNewBuilder.set("Cache-Control", "only-if-cached, max-stale=2147483647");
        } else if (!z || readEnabled) {
            if (!z && !readEnabled) {
                builderNewBuilder.set("Cache-Control", "no-cache, only-if-cached");
            }
        } else if (this.options.getDiskCachePolicy().getWriteEnabled()) {
            builderNewBuilder.set("Cache-Control", "no-cache");
        } else {
            builderNewBuilder.set("Cache-Control", "no-cache, no-store");
        }
        return new NetworkRequest(this.url, ImageRequestsKt.getHttpMethod(this.options), builderNewBuilder.build(), ImageRequestsKt.getHttpBody(this.options));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object executeNetworkRequest(NetworkRequest networkRequest, Function2<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        if (this.options.getNetworkCachePolicy().getReadEnabled()) {
            Utils_androidKt.assertNotOnMainThread();
        }
        return this.networkClient.getValue().executeRequest(networkRequest, new AnonymousClass2(function2, null), continuation);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: coil3.network.NetworkFetcher$executeNetworkRequest$2, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "response", "Lcoil3/network/NetworkResponse;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher$executeNetworkRequest$2", f = "NetworkFetcher.kt", i = {}, l = {ComposerKt.providerMapsKey}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<NetworkResponse, Continuation<? super T>, Object> {
        final /* synthetic */ Function2<NetworkResponse, Continuation<? super T>, Object> $block;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function2<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NetworkResponse networkResponse, Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(networkResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NetworkResponse networkResponse = (NetworkResponse) this.L$0;
                int code = networkResponse.getCode();
                if ((200 > code || code >= 300) && networkResponse.getCode() != 304) {
                    throw new HttpException(networkResponse);
                }
                Function2<NetworkResponse, Continuation<? super T>, Object> function2 = this.$block;
                this.label = 1;
                obj = function2.invoke(networkResponse, this);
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

    public final String getMimeType(String url, String contentType) {
        String mimeTypeFromUrl;
        if ((contentType == null || StringsKt.startsWith$default(contentType, "text/plain", false, 2, (Object) null)) && (mimeTypeFromUrl = MimeTypeMap.INSTANCE.getMimeTypeFromUrl(url)) != null) {
            return mimeTypeFromUrl;
        }
        if (contentType != null) {
            return StringsKt.substringBefore$default(contentType, ';', (String) null, 2, (Object) null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NetworkResponse toNetworkResponseOrNull(DiskCache.Snapshot snapshot) throws Throwable {
        Throwable th;
        NetworkResponse from;
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(getFileSystem().source(snapshot.getMetadata()));
            try {
                from = CacheNetworkResponse.INSTANCE.readFrom(bufferedSourceBuffer);
                if (bufferedSourceBuffer != null) {
                    try {
                        bufferedSourceBuffer.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                th = null;
            } catch (Throwable th3) {
                if (bufferedSourceBuffer != null) {
                    try {
                        bufferedSourceBuffer.close();
                    } catch (Throwable th4) {
                        ExceptionsKt.addSuppressed(th3, th4);
                    }
                }
                th = th3;
                from = null;
            }
            if (th == null) {
                return from;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageSource toImageSource(DiskCache.Snapshot snapshot) {
        return ImageSourceKt.ImageSource$default(snapshot.getData(), getFileSystem(), getDiskCacheKey(), snapshot, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object toImageSource(NetworkResponseBody networkResponseBody, Continuation<? super ImageSource> continuation) {
        C01671 c01671;
        NetworkFetcher networkFetcher;
        Buffer buffer;
        if (continuation instanceof C01671) {
            c01671 = (C01671) continuation;
            if ((c01671.label & Integer.MIN_VALUE) != 0) {
                c01671.label -= Integer.MIN_VALUE;
            } else {
                c01671 = new C01671(continuation);
            }
        } else {
            c01671 = new C01671(continuation);
        }
        Object obj = c01671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c01671.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Buffer buffer2 = new Buffer();
            c01671.L$0 = this;
            c01671.L$1 = buffer2;
            c01671.label = 1;
            if (networkResponseBody.writeTo(buffer2, c01671) == coroutine_suspended) {
                return coroutine_suspended;
            }
            networkFetcher = this;
            buffer = buffer2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            buffer = (Buffer) c01671.L$1;
            networkFetcher = (NetworkFetcher) c01671.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return networkFetcher.toImageSource(buffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageSource toImageSource(Buffer buffer) {
        return ImageSourceKt.ImageSource$default(buffer, getFileSystem(), null, 4, null);
    }

    private final String getDiskCacheKey() {
        String diskCacheKey = this.options.getDiskCacheKey();
        return diskCacheKey == null ? this.url : diskCacheKey;
    }

    private final FileSystem getFileSystem() {
        FileSystem fileSystem;
        DiskCache value = this.diskCache.getValue();
        return (value == null || (fileSystem = value.getFileSystem()) == null) ? this.options.getFileSystem() : fileSystem;
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\f0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcoil3/network/NetworkFetcher$Factory;", "Lcoil3/fetch/Fetcher$Factory;", "Lcoil3/Uri;", "networkClient", "Lkotlin/Function0;", "Lcoil3/network/NetworkClient;", "cacheStrategy", "Lcoil3/network/CacheStrategy;", "connectivityChecker", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "Lcoil3/network/ConnectivityChecker;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "networkClientLazy", "Lkotlin/Lazy;", "cacheStrategyLazy", "connectivityCheckerLazy", "Lcoil3/network/internal/SingleParameterLazy;", "create", "Lcoil3/fetch/Fetcher;", "data", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcoil3/request/Options;", "imageLoader", "Lcoil3/ImageLoader;", "isApplicable", "", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Factory implements Fetcher.Factory<Uri> {
        private final Lazy<CacheStrategy> cacheStrategyLazy;
        private final SingleParameterLazy<Context, ConnectivityChecker> connectivityCheckerLazy;
        private final Lazy<NetworkClient> networkClientLazy;

        public Factory(Function0<? extends NetworkClient> function0, Function0<? extends CacheStrategy> function1, Function1<? super Context, ? extends ConnectivityChecker> function2) {
            this.networkClientLazy = LazyKt.lazy(function0);
            this.cacheStrategyLazy = LazyKt.lazy(function1);
            this.connectivityCheckerLazy = SingleParameterLazyKt.singleParameterLazy(function2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: coil3.network.NetworkFetcher$Factory$2, reason: invalid class name */
        /* JADX INFO: compiled from: NetworkFetcher.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Context, ConnectivityChecker> {
            public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

            AnonymousClass2() {
                super(1, ConnectivityCheckerKt.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final ConnectivityChecker invoke(Context context) {
                return ConnectivityCheckerKt.ConnectivityChecker(context);
            }
        }

        public /* synthetic */ Factory(Function0 function0, Function0 function1, AnonymousClass2 anonymousClass2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(function0, (i & 2) != 0 ? new Function0() { // from class: coil3.network.NetworkFetcher$Factory$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CacheStrategy.DEFAULT;
                }
            } : function1, (i & 4) != 0 ? AnonymousClass2.INSTANCE : anonymousClass2);
        }

        @Override // coil3.fetch.Fetcher.Factory
        public Fetcher create(Uri data, Options options, final ImageLoader imageLoader) {
            if (isApplicable(data)) {
                return new NetworkFetcher(data.getData(), options, this.networkClientLazy, LazyKt.lazy(new Function0() { // from class: coil3.network.NetworkFetcher$Factory$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return imageLoader.getDiskCache();
                    }
                }), this.cacheStrategyLazy, this.connectivityCheckerLazy.get(options.getContext()));
            }
            return null;
        }

        private final boolean isApplicable(Uri data) {
            return Intrinsics.areEqual(data.getScheme(), "http") || Intrinsics.areEqual(data.getScheme(), "https");
        }
    }
}
