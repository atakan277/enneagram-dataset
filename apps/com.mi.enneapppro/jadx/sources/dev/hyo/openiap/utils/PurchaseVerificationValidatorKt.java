package dev.hyo.openiap.utils;

import coil3.network.internal.UtilsKt;
import com.android.billingclient.api.BillingClient;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.google.common.net.HttpHeaders;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import dev.hyo.openiap.IapStore;
import dev.hyo.openiap.IapkitClientPayloadFormat;
import dev.hyo.openiap.IapkitProductClientPayload;
import dev.hyo.openiap.IapkitPurchaseState;
import dev.hyo.openiap.OpenIapError;
import dev.hyo.openiap.OpenIapLog;
import dev.hyo.openiap.RequestVerifyPurchaseWithIapkitAmazonProps;
import dev.hyo.openiap.RequestVerifyPurchaseWithIapkitGoogleProps;
import dev.hyo.openiap.RequestVerifyPurchaseWithIapkitProps;
import dev.hyo.openiap.RequestVerifyPurchaseWithIapkitResult;
import dev.hyo.openiap.VerifyPurchaseGoogleOptions;
import dev.hyo.openiap.VerifyPurchaseHorizonOptions;
import dev.hyo.openiap.VerifyPurchaseProps;
import dev.hyo.openiap.VerifyPurchaseResultAndroid;
import dev.hyo.openiap.VerifyPurchaseResultHorizon;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.lang3.CharEncoding;

/* JADX INFO: compiled from: PurchaseVerificationValidator.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0002\u001a4\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0010H\u0086@¢\u0006\u0002\u0010\u0011\u001a<\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0010H\u0086@¢\u0006\u0002\u0010\u0015\u001a4\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0010H\u0086@¢\u0006\u0002\u0010\u0019\u001a\u0016\u0010\u001a\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"DEFAULT_IAPKIT_ENDPOINT", "", "IAPKIT_VERIFY_PATH", "gson", "Lcom/google/gson/Gson;", "openConnection", "Ljava/net/HttpURLConnection;", "url", "encodePathSegment", "value", "verifyPurchaseWithGooglePlay", "Ldev/hyo/openiap/VerifyPurchaseResultAndroid;", "props", "Ldev/hyo/openiap/VerifyPurchaseProps;", "tag", "connectionFactory", "Lkotlin/Function1;", "(Ldev/hyo/openiap/VerifyPurchaseProps;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyPurchaseWithHorizon", "Ldev/hyo/openiap/VerifyPurchaseResultHorizon;", "appId", "(Ldev/hyo/openiap/VerifyPurchaseProps;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyPurchaseWithIapkit", "Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitResult;", "Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitProps;", "(Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitProps;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orElse", "fallback", "openiap_playRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PurchaseVerificationValidatorKt {
    private static final String DEFAULT_IAPKIT_ENDPOINT = "https://kit.openiap.dev/v1/purchase/verify";
    private static final String IAPKIT_VERIFY_PATH = "/v1/purchase/verify";
    private static final Gson gson = new Gson();

    /* JADX INFO: Access modifiers changed from: private */
    public static final String orElse(String str, String str2) {
        return str == null ? str2 : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpURLConnection openConnection(String str) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodePathSegment(String str) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(str, Charsets.UTF_8.name());
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithGooglePlay$2, reason: invalid class name */
    /* JADX INFO: compiled from: PurchaseVerificationValidator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, HttpURLConnection> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(1, PurchaseVerificationValidatorKt.class, "openConnection", "openConnection(Ljava/lang/String;)Ljava/net/HttpURLConnection;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final HttpURLConnection invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return PurchaseVerificationValidatorKt.openConnection(p0);
        }
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithGooglePlay$3, reason: invalid class name */
    /* JADX INFO: compiled from: PurchaseVerificationValidator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/VerifyPurchaseResultAndroid;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithGooglePlay$3", f = "PurchaseVerificationValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VerifyPurchaseResultAndroid>, Object> {
        final /* synthetic */ Function1<String, HttpURLConnection> $connectionFactory;
        final /* synthetic */ VerifyPurchaseProps $props;
        final /* synthetic */ String $tag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(VerifyPurchaseProps verifyPurchaseProps, Function1<? super String, ? extends HttpURLConnection> function1, String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$props = verifyPurchaseProps;
            this.$connectionFactory = function1;
            this.$tag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$props, this.$connectionFactory, this.$tag, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VerifyPurchaseResultAndroid> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ProtocolException, UnsupportedEncodingException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VerifyPurchaseGoogleOptions google = this.$props.getGoogle();
            if (google == null) {
                throw new IllegalArgumentException("Google Play validation requires google options (packageName, purchaseToken, accessToken)");
            }
            String packageName = google.getPackageName();
            String purchaseToken = google.getPurchaseToken();
            String accessToken = google.getAccessToken();
            Boolean boolIsSub = google.isSub();
            if (StringsKt.isBlank(packageName) || StringsKt.isBlank(purchaseToken) || StringsKt.isBlank(accessToken)) {
                throw new IllegalArgumentException("Google Play validation requires packageName, purchaseToken, and accessToken");
            }
            String sku = google.getSku();
            String str = Intrinsics.areEqual(boolIsSub, Boxing.boxBoolean(true)) ? BillingClient.FeatureType.SUBSCRIPTIONS : "products";
            HttpURLConnection httpURLConnectionInvoke = this.$connectionFactory.invoke("https://androidpublisher.googleapis.com/androidpublisher/v3/applications/" + PurchaseVerificationValidatorKt.encodePathSegment(packageName) + "/purchases/" + str + "/" + PurchaseVerificationValidatorKt.encodePathSegment(sku) + "/tokens/" + PurchaseVerificationValidatorKt.encodePathSegment(purchaseToken));
            httpURLConnectionInvoke.setRequestMethod(UtilsKt.HTTP_METHOD_GET);
            httpURLConnectionInvoke.setRequestProperty("Content-Type", "application/json");
            httpURLConnectionInvoke.setRequestProperty(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken);
            try {
                try {
                    int responseCode = httpURLConnectionInvoke.getResponseCode();
                    InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnectionInvoke.getErrorStream() : httpURLConnectionInvoke.getInputStream();
                    String str2 = null;
                    if (errorStream != null) {
                        Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
                        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                        try {
                            String text = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                            str2 = text;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th2;
                            }
                        }
                    }
                    String strOrElse = PurchaseVerificationValidatorKt.orElse(str2, "");
                    if (200 <= responseCode && responseCode < 300) {
                        try {
                            VerifyPurchaseResultAndroid verifyPurchaseResultAndroid = (VerifyPurchaseResultAndroid) PurchaseVerificationValidatorKt.gson.fromJson(strOrElse, VerifyPurchaseResultAndroid.class);
                            if (verifyPurchaseResultAndroid == null) {
                                throw OpenIapError.InvalidPurchaseVerification.INSTANCE;
                            }
                            httpURLConnectionInvoke.disconnect();
                            return verifyPurchaseResultAndroid;
                        } catch (JsonSyntaxException e) {
                            OpenIapLog.INSTANCE.warn("Failed to parse purchase verification response: " + e.getMessage(), this.$tag);
                            throw OpenIapError.InvalidPurchaseVerification.INSTANCE;
                        }
                    }
                    OpenIapLog.INSTANCE.warn("verifyPurchase failed (HTTP " + responseCode + "): " + strOrElse, this.$tag);
                    throw OpenIapError.InvalidPurchaseVerification.INSTANCE;
                } catch (IOException e2) {
                    OpenIapLog.INSTANCE.warn("Network error during purchase verification: " + e2.getMessage(), this.$tag);
                    throw OpenIapError.NetworkError.INSTANCE;
                }
            } catch (Throwable th3) {
                httpURLConnectionInvoke.disconnect();
                throw th3;
            }
        }
    }

    public static /* synthetic */ Object verifyPurchaseWithGooglePlay$default(VerifyPurchaseProps verifyPurchaseProps, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = AnonymousClass2.INSTANCE;
        }
        return verifyPurchaseWithGooglePlay(verifyPurchaseProps, str, function1, continuation);
    }

    public static final Object verifyPurchaseWithGooglePlay(VerifyPurchaseProps verifyPurchaseProps, String str, Function1<? super String, ? extends HttpURLConnection> function1, Continuation<? super VerifyPurchaseResultAndroid> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(verifyPurchaseProps, function1, str, null), continuation);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithHorizon$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PurchaseVerificationValidator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C04182 extends FunctionReferenceImpl implements Function1<String, HttpURLConnection> {
        public static final C04182 INSTANCE = new C04182();

        C04182() {
            super(1, PurchaseVerificationValidatorKt.class, "openConnection", "openConnection(Ljava/lang/String;)Ljava/net/HttpURLConnection;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final HttpURLConnection invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return PurchaseVerificationValidatorKt.openConnection(p0);
        }
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithHorizon$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PurchaseVerificationValidator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/VerifyPurchaseResultHorizon;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithHorizon$3", f = "PurchaseVerificationValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04193 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VerifyPurchaseResultHorizon>, Object> {
        final /* synthetic */ String $appId;
        final /* synthetic */ Function1<String, HttpURLConnection> $connectionFactory;
        final /* synthetic */ VerifyPurchaseProps $props;
        final /* synthetic */ String $tag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C04193(VerifyPurchaseProps verifyPurchaseProps, String str, Function1<? super String, ? extends HttpURLConnection> function1, String str2, Continuation<? super C04193> continuation) {
            super(2, continuation);
            this.$props = verifyPurchaseProps;
            this.$appId = str;
            this.$connectionFactory = function1;
            this.$tag = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04193(this.$props, this.$appId, this.$connectionFactory, this.$tag, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VerifyPurchaseResultHorizon> continuation) {
            return ((C04193) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ProtocolException {
            String text;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VerifyPurchaseHorizonOptions horizon = this.$props.getHorizon();
            if (horizon == null) {
                throw new IllegalArgumentException("Horizon validation requires horizon options (sku, userId, accessToken)");
            }
            if (StringsKt.isBlank(horizon.getSku()) || StringsKt.isBlank(horizon.getUserId()) || StringsKt.isBlank(horizon.getAccessToken())) {
                throw new IllegalArgumentException("Horizon validation requires sku, userId, and accessToken");
            }
            HttpURLConnection httpURLConnectionInvoke = this.$connectionFactory.invoke("https://graph.oculus.com/" + this.$appId + "/verify_entitlement");
            httpURLConnectionInvoke.setRequestMethod("POST");
            httpURLConnectionInvoke.setDoOutput(true);
            httpURLConnectionInvoke.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("access_token=" + URLEncoder.encode(horizon.getAccessToken(), CharEncoding.UTF_8));
                    sb.append("&user_id=" + URLEncoder.encode(horizon.getUserId(), CharEncoding.UTF_8));
                    sb.append("&sku=" + URLEncoder.encode(horizon.getSku(), CharEncoding.UTF_8));
                    String string = sb.toString();
                    OutputStream outputStream = httpURLConnectionInvoke.getOutputStream();
                    try {
                        byte[] bytes = string.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        outputStream.write(bytes);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStream, null);
                        int responseCode = httpURLConnectionInvoke.getResponseCode();
                        InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnectionInvoke.getErrorStream() : httpURLConnectionInvoke.getInputStream();
                        if (errorStream != null) {
                            Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
                            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                            try {
                                text = TextStreamsKt.readText(bufferedReader);
                                CloseableKt.closeFinally(bufferedReader, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        } else {
                            text = null;
                        }
                        String strOrElse = PurchaseVerificationValidatorKt.orElse(text, "");
                        if (200 <= responseCode && responseCode < 300) {
                            try {
                                Map map = (Map) PurchaseVerificationValidatorKt.gson.fromJson(strOrElse, new TypeToken<Map<String, ? extends Object>>() { // from class: dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithHorizon$3$mapType$1
                                }.getType());
                                Object obj2 = map.get("success");
                                Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                                Object obj3 = map.get("grant_time");
                                Number number = obj3 instanceof Number ? (Number) obj3 : null;
                                VerifyPurchaseResultHorizon verifyPurchaseResultHorizon = new VerifyPurchaseResultHorizon(number != null ? Boxing.boxDouble(number.doubleValue()) : null, zBooleanValue);
                                httpURLConnectionInvoke.disconnect();
                                return verifyPurchaseResultHorizon;
                            } catch (JsonSyntaxException e) {
                                OpenIapLog.INSTANCE.warn("Failed to parse Horizon verification response: " + e.getMessage(), this.$tag);
                                throw OpenIapError.InvalidPurchaseVerification.INSTANCE;
                            }
                        }
                        OpenIapLog.INSTANCE.warn("Horizon verifyPurchase failed (HTTP " + responseCode + ")", this.$tag);
                        throw OpenIapError.InvalidPurchaseVerification.INSTANCE;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(outputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    httpURLConnectionInvoke.disconnect();
                    throw th5;
                }
            } catch (IOException e2) {
                OpenIapLog.INSTANCE.warn("Network error during Horizon verification: " + e2.getMessage(), this.$tag);
                throw OpenIapError.NetworkError.INSTANCE;
            }
        }
    }

    public static /* synthetic */ Object verifyPurchaseWithHorizon$default(VerifyPurchaseProps verifyPurchaseProps, String str, String str2, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = C04182.INSTANCE;
        }
        return verifyPurchaseWithHorizon(verifyPurchaseProps, str, str2, function1, continuation);
    }

    public static final Object verifyPurchaseWithHorizon(VerifyPurchaseProps verifyPurchaseProps, String str, String str2, Function1<? super String, ? extends HttpURLConnection> function1, Continuation<? super VerifyPurchaseResultHorizon> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04193(verifyPurchaseProps, str, function1, str2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithIapkit$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PurchaseVerificationValidator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C04202 extends FunctionReferenceImpl implements Function1<String, HttpURLConnection> {
        public static final C04202 INSTANCE = new C04202();

        C04202() {
            super(1, PurchaseVerificationValidatorKt.class, "openConnection", "openConnection(Ljava/lang/String;)Ljava/net/HttpURLConnection;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final HttpURLConnection invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return PurchaseVerificationValidatorKt.openConnection(p0);
        }
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithIapkit$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PurchaseVerificationValidator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithIapkit$3", f = "PurchaseVerificationValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04213 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RequestVerifyPurchaseWithIapkitResult>, Object> {
        final /* synthetic */ Function1<String, HttpURLConnection> $connectionFactory;
        final /* synthetic */ RequestVerifyPurchaseWithIapkitProps $props;
        final /* synthetic */ String $tag;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithIapkit$3$WhenMappings */
        /* JADX INFO: compiled from: PurchaseVerificationValidator.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[IapStore.values().length];
                try {
                    iArr[IapStore.Amazon.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[IapStore.Google.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C04213(RequestVerifyPurchaseWithIapkitProps requestVerifyPurchaseWithIapkitProps, Function1<? super String, ? extends HttpURLConnection> function1, String str, Continuation<? super C04213> continuation) {
            super(2, continuation);
            this.$props = requestVerifyPurchaseWithIapkitProps;
            this.$connectionFactory = function1;
            this.$tag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04213 c04213 = new C04213(this.$props, this.$connectionFactory, this.$tag, continuation);
            c04213.L$0 = obj;
            return c04213;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RequestVerifyPurchaseWithIapkitResult> continuation) {
            return ((C04213) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ProtocolException {
            int i;
            Map<String, Object> mapInvokeSuspend$buildAmazonPayload;
            String strInvokeSuspend$extractIapkitErrorMessage;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            boolean z2 = this.$props.getApple() != null;
            boolean z3 = this.$props.getGoogle() != null;
            boolean z4 = this.$props.getAmazon() != null;
            List listListOf = CollectionsKt.listOf((Object[]) new Boolean[]{Boxing.boxBoolean(z2), Boxing.boxBoolean(z3), Boxing.boxBoolean(z4)});
            if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
                i = 0;
            } else {
                Iterator it = listListOf.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i != 1 || z2) {
                throw new IllegalArgumentException("IAPKit verification on Android requires exactly one google or amazon payload");
            }
            IapStore iapStore = z4 ? IapStore.Amazon : IapStore.Google;
            int i2 = WhenMappings.$EnumSwitchMapping$0[iapStore.ordinal()];
            if (i2 == 1) {
                mapInvokeSuspend$buildAmazonPayload = invokeSuspend$buildAmazonPayload(this.$props);
            } else if (i2 == 2) {
                mapInvokeSuspend$buildAmazonPayload = invokeSuspend$buildGooglePayload(this.$props);
            } else {
                throw new IllegalArgumentException("IAPKit verification on Android does not support " + iapStore.getRawValue());
            }
            Map mutableMap = MapsKt.toMutableMap(mapInvokeSuspend$buildAmazonPayload);
            if (Intrinsics.areEqual(this.$props.getIncludeClientPayload(), Boxing.boxBoolean(true))) {
                mutableMap.put("includeClientPayload", Boxing.boxBoolean(true));
            }
            HttpURLConnection httpURLConnectionInvoke = this.$connectionFactory.invoke(invokeSuspend$resolveIapkitEndpoint(this.$props));
            RequestVerifyPurchaseWithIapkitProps requestVerifyPurchaseWithIapkitProps = this.$props;
            HttpURLConnection httpURLConnection = httpURLConnectionInvoke;
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            String apiKey = requestVerifyPurchaseWithIapkitProps.getApiKey();
            String str = null;
            if (apiKey != null) {
                if (StringsKt.isBlank(apiKey)) {
                    apiKey = null;
                }
                if (apiKey != null) {
                    httpURLConnection.setRequestProperty(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
                }
            }
            try {
                try {
                    String json = PurchaseVerificationValidatorKt.gson.toJson(mutableMap);
                    Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: dev.hyo.openiap.utils.PurchaseVerificationValidatorKt$verifyPurchaseWithIapkit$3$mapType$1
                    }.getType();
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        Intrinsics.checkNotNull(json);
                        byte[] bytes = json.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        outputStream.write(bytes);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStream, null);
                        int responseCode = httpURLConnection.getResponseCode();
                        InputStream inputStream = 200 <= responseCode && responseCode < 300 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                        if (inputStream != null) {
                            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                            try {
                                String text = TextStreamsKt.readText(bufferedReader);
                                CloseableKt.closeFinally(bufferedReader, null);
                                str = text;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        }
                        String strOrElse = PurchaseVerificationValidatorKt.orElse(str, "");
                        if (200 <= responseCode && responseCode < 300) {
                            z = true;
                        }
                        if (!z) {
                            OpenIapLog.INSTANCE.warn("verifyPurchaseWithProvider failed (HTTP " + responseCode + ") [" + iapStore + "]", this.$tag);
                            try {
                                Map map = (Map) PurchaseVerificationValidatorKt.gson.fromJson(strOrElse, type);
                                Intrinsics.checkNotNull(map);
                                strInvokeSuspend$extractIapkitErrorMessage = invokeSuspend$extractIapkitErrorMessage(map);
                                if (strInvokeSuspend$extractIapkitErrorMessage == null) {
                                    strInvokeSuspend$extractIapkitErrorMessage = "HTTP " + responseCode;
                                }
                            } catch (Exception unused) {
                                strInvokeSuspend$extractIapkitErrorMessage = "HTTP " + responseCode;
                            }
                            throw new OpenIapError.PurchaseVerificationFailed(strInvokeSuspend$extractIapkitErrorMessage);
                        }
                        RequestVerifyPurchaseWithIapkitResult requestVerifyPurchaseWithIapkitResultInvokeSuspend$readIapkitResult = invokeSuspend$readIapkitResult(iapStore, coroutineScope, invokeSuspend$parseIapkitObject(type, this.$tag, strOrElse));
                        httpURLConnection.disconnect();
                        return requestVerifyPurchaseWithIapkitResultInvokeSuspend$readIapkitResult;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(outputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    httpURLConnection.disconnect();
                    throw th5;
                }
            } catch (IOException e) {
                OpenIapLog.INSTANCE.warn("Network error during IAPKit verification: " + e.getMessage(), this.$tag);
                throw OpenIapError.NetworkError.INSTANCE;
            }
        }

        private static final OpenIapError.PurchaseVerificationFailed invokeSuspend$malformedIapkitResponse() {
            return new OpenIapError.PurchaseVerificationFailed("IAPKit returned malformed response");
        }

        private static final String invokeSuspend$resolveIapkitEndpoint(RequestVerifyPurchaseWithIapkitProps requestVerifyPurchaseWithIapkitProps) throws OpenIapError.DeveloperError {
            String host;
            String path;
            int port;
            String baseUrl = requestVerifyPurchaseWithIapkitProps.getBaseUrl();
            String lowerCase = null;
            String string = baseUrl != null ? StringsKt.trim((CharSequence) baseUrl).toString() : null;
            String str = string;
            if (str == null || str.length() == 0) {
                return PurchaseVerificationValidatorKt.DEFAULT_IAPKIT_ENDPOINT;
            }
            boolean z = true;
            String strTrimEnd = StringsKt.trimEnd(string, '/');
            try {
                URI uri = new URI(strTrimEnd);
                String scheme = uri.getScheme();
                if (scheme != null) {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    lowerCase = scheme.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                if (uri.getPort() != -1 && (1 > (port = uri.getPort()) || port >= 65536)) {
                    z = false;
                }
                if ((!Intrinsics.areEqual(lowerCase, "http") && !Intrinsics.areEqual(lowerCase, "https")) || (host = uri.getHost()) == null || StringsKt.isBlank(host) || uri.getRawUserInfo() != null || uri.getRawQuery() != null || uri.getRawFragment() != null || (((path = uri.getPath()) != null && path.length() != 0) || !z)) {
                    throw new OpenIapError.DeveloperError("IAPKit baseUrl must be a valid HTTP(S) origin");
                }
                return strTrimEnd + PurchaseVerificationValidatorKt.IAPKIT_VERIFY_PATH;
            } catch (URISyntaxException unused) {
                throw new OpenIapError.DeveloperError("IAPKit baseUrl must be a valid HTTP(S) origin");
            }
        }

        private static final Map<String, Object> invokeSuspend$buildGooglePayload(RequestVerifyPurchaseWithIapkitProps requestVerifyPurchaseWithIapkitProps) {
            RequestVerifyPurchaseWithIapkitGoogleProps google = requestVerifyPurchaseWithIapkitProps.getGoogle();
            if (google == null) {
                throw new IllegalArgumentException("IAPKit Google verification requires google options");
            }
            if (StringsKt.isBlank(google.getPurchaseToken())) {
                throw new IllegalArgumentException("IAPKit Google verification requires purchaseToken");
            }
            return MapsKt.mutableMapOf(TuplesKt.to("store", IapStore.Google.getRawValue()), TuplesKt.to("purchaseToken", google.getPurchaseToken()));
        }

        private static final Map<String, Object> invokeSuspend$buildAmazonPayload(RequestVerifyPurchaseWithIapkitProps requestVerifyPurchaseWithIapkitProps) {
            RequestVerifyPurchaseWithIapkitAmazonProps amazon = requestVerifyPurchaseWithIapkitProps.getAmazon();
            if (amazon == null) {
                throw new IllegalArgumentException("IAPKit Amazon verification requires amazon options");
            }
            String userId = amazon.getUserId();
            String string = userId != null ? StringsKt.trim((CharSequence) userId).toString() : null;
            if (string == null) {
                string = "";
            }
            String string2 = StringsKt.trim((CharSequence) amazon.getReceiptId()).toString();
            if (StringsKt.isBlank(string) || StringsKt.isBlank(string2)) {
                throw new IllegalArgumentException("IAPKit Amazon verification requires userId and receiptId");
            }
            Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("store", IapStore.Amazon.getRawValue()), TuplesKt.to("userId", string), TuplesKt.to("receiptId", string2));
            Boolean sandbox = amazon.getSandbox();
            if (sandbox != null) {
                mapMutableMapOf.put("sandbox", Boolean.valueOf(sandbox.booleanValue()));
            }
            return mapMutableMapOf;
        }

        private static final String invokeSuspend$extractIapkitErrorMessage$extractStringMessage(String str) {
            String strInvokeSuspend$extractIapkitErrorMessage;
            try {
                Object objFromJson = PurchaseVerificationValidatorKt.gson.fromJson(str, (Class<Object>) Map.class);
                Map map = objFromJson instanceof Map ? (Map) objFromJson : null;
                return (map == null || (strInvokeSuspend$extractIapkitErrorMessage = invokeSuspend$extractIapkitErrorMessage(map)) == null) ? str : strInvokeSuspend$extractIapkitErrorMessage;
            } catch (Exception unused) {
                return str;
            }
        }

        private static final String invokeSuspend$extractIapkitErrorMessage(Map<String, ? extends Object> map) {
            Object obj = map.get("errors");
            if (obj instanceof List) {
                Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) obj);
                if (objFirstOrNull instanceof Map) {
                    return invokeSuspend$extractIapkitErrorMessage((Map) objFirstOrNull);
                }
            }
            Object obj2 = map.get("details");
            if (obj2 instanceof Map) {
                Object obj3 = ((Map) obj2).get("originalError");
                if (obj3 instanceof String) {
                    return invokeSuspend$extractIapkitErrorMessage$extractStringMessage((String) obj3);
                }
            }
            Object obj4 = map.get("message");
            String str = obj4 instanceof String ? (String) obj4 : null;
            if (str != null) {
                return invokeSuspend$extractIapkitErrorMessage$extractStringMessage(str);
            }
            Object obj5 = map.get("error");
            String str2 = obj5 instanceof String ? (String) obj5 : null;
            if (str2 != null) {
                return invokeSuspend$extractIapkitErrorMessage$extractStringMessage(str2);
            }
            return null;
        }

        private static final Map<String, Object> invokeSuspend$parseIapkitObject(Type type, String str, String str2) throws OpenIapError.PurchaseVerificationFailed {
            try {
                Map<String, Object> map = (Map) PurchaseVerificationValidatorKt.gson.fromJson(str2, type);
                if (map != null) {
                    return map;
                }
                throw invokeSuspend$malformedIapkitResponse();
            } catch (JsonSyntaxException e) {
                OpenIapLog.INSTANCE.warn("Failed to parse IAPKit verification response: " + e.getMessage(), str);
                throw new OpenIapError.PurchaseVerificationFailed("Failed to parse response");
            }
        }

        private static final RequestVerifyPurchaseWithIapkitResult invokeSuspend$readIapkitResult(IapStore iapStore, CoroutineScope coroutineScope, Map<String, ? extends Object> map) throws OpenIapError.PurchaseVerificationFailed {
            Object objM4249constructorimpl;
            Object objM4249constructorimpl2;
            IapkitProductClientPayload iapkitProductClientPayload;
            Object obj = map.get("errors");
            if ((obj instanceof List) && !((Collection) obj).isEmpty()) {
                String strInvokeSuspend$extractIapkitErrorMessage = invokeSuspend$extractIapkitErrorMessage(map);
                if (strInvokeSuspend$extractIapkitErrorMessage == null) {
                    strInvokeSuspend$extractIapkitErrorMessage = "IAPKit verification failed";
                }
                throw new OpenIapError.PurchaseVerificationFailed(strInvokeSuspend$extractIapkitErrorMessage);
            }
            Object obj2 = map.get("isValid");
            String str = null;
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            if (bool == null) {
                throw invokeSuspend$malformedIapkitResponse();
            }
            boolean zBooleanValue = bool.booleanValue();
            Object obj3 = map.get(ServerProtocol.DIALOG_PARAM_STATE);
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            if (str2 == null) {
                throw invokeSuspend$malformedIapkitResponse();
            }
            Object obj4 = map.get("store");
            String str3 = obj4 instanceof String ? (String) obj4 : null;
            if (str3 != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM4249constructorimpl = Result.m4249constructorimpl(IapStore.INSTANCE.fromJson(str3));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                    objM4249constructorimpl = null;
                }
                IapStore iapStore2 = (IapStore) objM4249constructorimpl;
                if (iapStore2 != null) {
                    if (iapStore2 != iapStore) {
                        throw invokeSuspend$malformedIapkitResponse();
                    }
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = str2.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String strReplace$default = StringsKt.replace$default(lowerCase, "_", "-", false, 4, (Object) null);
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM4249constructorimpl2 = Result.m4249constructorimpl(IapkitPurchaseState.INSTANCE.fromJson(strReplace$default));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th2));
                    }
                    IapkitPurchaseState iapkitPurchaseState = IapkitPurchaseState.Unknown;
                    if (Result.m4255isFailureimpl(objM4249constructorimpl2)) {
                        objM4249constructorimpl2 = iapkitPurchaseState;
                    }
                    IapkitPurchaseState iapkitPurchaseState2 = (IapkitPurchaseState) objM4249constructorimpl2;
                    Object obj5 = map.get("clientPayload");
                    if (obj5 == null) {
                        iapkitProductClientPayload = null;
                    } else if (obj5 instanceof Map) {
                        Map map2 = (Map) obj5;
                        Object obj6 = map2.get("format");
                        String str4 = obj6 instanceof String ? (String) obj6 : null;
                        if (str4 == null) {
                            throw invokeSuspend$malformedIapkitResponse();
                        }
                        if (!SetsKt.setOf((Object[]) new String[]{"toml", "json", "text"}).contains(str4)) {
                            throw invokeSuspend$malformedIapkitResponse();
                        }
                        IapkitClientPayloadFormat iapkitClientPayloadFormatFromJson = IapkitClientPayloadFormat.INSTANCE.fromJson(str4);
                        Object obj7 = map2.get(SDKConstants.PARAM_A2U_BODY);
                        String str5 = obj7 instanceof String ? (String) obj7 : null;
                        if (str5 == null) {
                            throw invokeSuspend$malformedIapkitResponse();
                        }
                        Object obj8 = map2.get(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
                        Number number = obj8 instanceof Number ? (Number) obj8 : null;
                        if (number == null) {
                            throw invokeSuspend$malformedIapkitResponse();
                        }
                        double dDoubleValue = number.doubleValue();
                        Object obj9 = map2.get("updatedAt");
                        Number number2 = obj9 instanceof Number ? (Number) obj9 : null;
                        if (number2 == null) {
                            throw invokeSuspend$malformedIapkitResponse();
                        }
                        double dDoubleValue2 = number2.doubleValue();
                        if (Math.abs(dDoubleValue) > Double.MAX_VALUE || dDoubleValue <= 0.0d || dDoubleValue % 1.0d != 0.0d || Math.abs(dDoubleValue2) > Double.MAX_VALUE || dDoubleValue2 < 0.0d) {
                            throw invokeSuspend$malformedIapkitResponse();
                        }
                        iapkitProductClientPayload = new IapkitProductClientPayload(str5, iapkitClientPayloadFormatFromJson, dDoubleValue2, dDoubleValue);
                    } else {
                        throw invokeSuspend$malformedIapkitResponse();
                    }
                    Object obj10 = map.get("productId");
                    if (obj10 != null) {
                        if (!(obj10 instanceof String)) {
                            throw invokeSuspend$malformedIapkitResponse();
                        }
                        str = (String) obj10;
                    }
                    return new RequestVerifyPurchaseWithIapkitResult(zBooleanValue, iapkitPurchaseState2, iapStore2, iapkitProductClientPayload, str);
                }
            }
            throw invokeSuspend$malformedIapkitResponse();
        }
    }

    public static /* synthetic */ Object verifyPurchaseWithIapkit$default(RequestVerifyPurchaseWithIapkitProps requestVerifyPurchaseWithIapkitProps, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = C04202.INSTANCE;
        }
        return verifyPurchaseWithIapkit(requestVerifyPurchaseWithIapkitProps, str, function1, continuation);
    }

    public static final Object verifyPurchaseWithIapkit(RequestVerifyPurchaseWithIapkitProps requestVerifyPurchaseWithIapkitProps, String str, Function1<? super String, ? extends HttpURLConnection> function1, Continuation<? super RequestVerifyPurchaseWithIapkitResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04213(requestVerifyPurchaseWithIapkitProps, function1, str, null), continuation);
    }
}
