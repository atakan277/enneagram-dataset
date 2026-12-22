package com.facebook.appevents.iap;

import android.content.Context;
import android.util.Log;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: InAppPurchaseBillingClientWrapperV8Plus.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 R2\u00020\u0001:\u0005RSTUVB«\u0002\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0013\u0012\u0006\u0010\u001b\u001a\u00020\u0013\u0012\u0006\u0010\u001c\u001a\u00020\u0013\u0012\u0006\u0010\u001d\u001a\u00020\u0013\u0012\u0006\u0010\u001e\u001a\u00020\u0013\u0012\u0006\u0010\u001f\u001a\u00020\u0013\u0012\u0006\u0010 \u001a\u00020\u0013\u0012\u0006\u0010!\u001a\u00020\u0013\u0012\u0006\u0010\"\u001a\u00020\u0013¢\u0006\u0002\u0010#J\u0018\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002J\u0010\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020,J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020,0/2\u0006\u00100\u001a\u000201H\u0002J \u00102\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u00020,0/H\u0002J\u0012\u00106\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u000204H\u0002J%\u00107\u001a\u0002082\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010:2\u0006\u0010;\u001a\u00020,H\u0002¢\u0006\u0002\u0010<J\b\u0010=\u001a\u00020'H\u0002J-\u0010>\u001a\u00020'2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010:2\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010:H\u0002¢\u0006\u0002\u0010@J-\u0010A\u001a\u00020'2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010:2\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010:H\u0002¢\u0006\u0002\u0010@J-\u0010B\u001a\u00020'2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010:2\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010:H\u0002¢\u0006\u0002\u0010@JS\u0010C\u001a\u00020'2\u0006\u00103\u001a\u0002042\f\u0010D\u001a\b\u0012\u0004\u0012\u0002010/2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u0002010F2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u0002010F2\u0006\u0010H\u001a\u00020IH\u0000¢\u0006\u0002\bJJ:\u0010K\u001a\u00020'2\u0006\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u00020,0/2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u0002010F2\u0006\u0010H\u001a\u00020IH\u0002J\u0018\u0010L\u001a\u00020'2\u0006\u00103\u001a\u0002042\u0006\u0010H\u001a\u00020)H\u0016J\u0018\u0010M\u001a\u00020'2\u0006\u00103\u001a\u0002042\u0006\u0010H\u001a\u00020)H\u0016J\u001d\u0010N\u001a\u00020'2\u0006\u00103\u001a\u0002042\u0006\u0010H\u001a\u00020OH\u0000¢\u0006\u0002\bPJ\u0018\u0010Q\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0012\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;", "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapper;", "billingClient", "", "billingClientClazz", "Ljava/lang/Class;", "purchaseClazz", "productDetailsClazz", "queryProductDetailsParamsProductClazz", "billingResultClazz", "queryProductDetailsParamsClazz", "queryPurchasesParamsClazz", "queryProductDetailsParamsBuilderClazz", "queryPurchasesParamsBuilderClazz", "queryProductDetailsParamsProductBuilderClazz", "billingClientStateListenerClazz", "productDetailsResponseListenerClazz", "purchasesResponseListenerClazz", "queryPurchasesAsyncMethod", "Ljava/lang/reflect/Method;", "queryPurchasesParamsNewBuilderMethod", "queryPurchasesParamsBuilderBuildMethod", "queryPurchasesParamsBuilderSetProductTypeMethod", "purchaseGetOriginalJsonMethod", "queryProductDetailsAsyncMethod", "queryProductDetailsParamsNewBuilderMethod", "queryProductDetailsParamsBuilderBuildMethod", "queryProductDetailsParamsBuilderSetProductListMethod", "queryProductDetailsParamsProductNewBuilderMethod", "queryProductDetailsParamsProductBuilderBuildMethod", "queryProductDetailsParamsProductBuilderSetProductIdMethod", "queryProductDetailsParamsProductBuilderSetProductTypeMethod", "productDetailsToStringMethod", "billingClientStartConnectionMethod", "billingResultGetResponseCodeMethod", "(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "getBillingClient", "()Ljava/lang/Object;", "executeServiceRequest", "", "runnable", "Ljava/lang/Runnable;", "failureHandler", InAppPurchaseConstants.METHOD_GET_ORIGINAL_JSON, "", "productDetailsString", "getProductIds", "", "purchaseJson", "Lorg/json/JSONObject;", "getQueryProductDetailsParams", "productType", "Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;", InAppPurchaseConstants.PRODUCT_IDS, "getQueryPurchasesParams", "hasSuccessfulBillingResult", "", "listenerArgs", "", "operation", "([Ljava/lang/Object;Ljava/lang/String;)Z", InAppPurchaseConstants.METHOD_ON_BILLING_SERVICE_DISCONNECTED, InAppPurchaseConstants.METHOD_ON_BILLING_SETUP_FINISHED, "wrapperArgs", "([Ljava/lang/Object;[Ljava/lang/Object;)V", InAppPurchaseConstants.METHOD_ON_PRODUCT_DETAILS_RESPONSE, InAppPurchaseConstants.METHOD_ON_QUERY_PURCHASES_RESPONSE, "processPurchaseJsons", "purchaseJsons", "purchaseDetailsTarget", "", "productDetailsTarget", "completionHandler", "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;", "processPurchaseJsons$facebook_core_release", InAppPurchaseConstants.METHOD_QUERY_PRODUCT_DETAILS_ASYNC, "queryPurchaseHistory", InAppPurchaseConstants.METHOD_QUERY_PURCHASES, "queryPurchasesWithResult", "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResultCallback;", "queryPurchasesWithResult$facebook_core_release", InAppPurchaseConstants.METHOD_START_CONNECTION, "Companion", "ListenerWrapper", "PurchaseQueryResult", "PurchaseQueryResultCallback", "QueryResultCallback", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InAppPurchaseBillingClientWrapperV8Plus implements InAppPurchaseBillingClientWrapper {
    private static final int BILLING_RESPONSE_OK = 0;
    private static final String METHOD_GET_PRODUCT_DETAILS_LIST = "getProductDetailsList";
    private static final String PRODUCT_DETAILS_JSON_PREFIX = "jsonString='";
    private static final String PRODUCT_DETAILS_JSON_SUFFIX = "', parsedJson=";
    private static final String WRAPPER_BUILD_ERROR = "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging";
    private static final String WRAPPER_CREATION_ERROR = "Failed to create Google Play billing library wrapper for in-app purchase auto-logging";
    private static volatile InAppPurchaseBillingClientWrapperV8Plus instance;
    private static volatile Function2<? super Integer, ? super List<? extends JSONObject>, Unit> purchasesUpdatedHandler;
    private final Object billingClient;
    private final Class<?> billingClientClazz;
    private final Method billingClientStartConnectionMethod;
    private final Class<?> billingClientStateListenerClazz;
    private final Class<?> billingResultClazz;
    private final Method billingResultGetResponseCodeMethod;
    private final Class<?> productDetailsClazz;
    private final Class<?> productDetailsResponseListenerClazz;
    private final Method productDetailsToStringMethod;
    private final Class<?> purchaseClazz;
    private final Method purchaseGetOriginalJsonMethod;
    private final Class<?> purchasesResponseListenerClazz;
    private final Method queryProductDetailsAsyncMethod;
    private final Method queryProductDetailsParamsBuilderBuildMethod;
    private final Class<?> queryProductDetailsParamsBuilderClazz;
    private final Method queryProductDetailsParamsBuilderSetProductListMethod;
    private final Class<?> queryProductDetailsParamsClazz;
    private final Method queryProductDetailsParamsNewBuilderMethod;
    private final Method queryProductDetailsParamsProductBuilderBuildMethod;
    private final Class<?> queryProductDetailsParamsProductBuilderClazz;
    private final Method queryProductDetailsParamsProductBuilderSetProductIdMethod;
    private final Method queryProductDetailsParamsProductBuilderSetProductTypeMethod;
    private final Class<?> queryProductDetailsParamsProductClazz;
    private final Method queryProductDetailsParamsProductNewBuilderMethod;
    private final Method queryPurchasesAsyncMethod;
    private final Method queryPurchasesParamsBuilderBuildMethod;
    private final Class<?> queryPurchasesParamsBuilderClazz;
    private final Method queryPurchasesParamsBuilderSetProductTypeMethod;
    private final Class<?> queryPurchasesParamsClazz;
    private final Method queryPurchasesParamsNewBuilderMethod;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = InAppPurchaseBillingClientWrapperV8Plus.class.getCanonicalName();
    private static final AtomicBoolean isServiceConnected = new AtomicBoolean(false);
    private static final Object lock = new Object();
    private static final Map<String, JSONObject> iapPurchaseDetailsMap = new ConcurrentHashMap();
    private static final Map<String, JSONObject> subsPurchaseDetailsMap = new ConcurrentHashMap();
    private static final Map<String, JSONObject> productDetailsMap = new ConcurrentHashMap();

    /* JADX INFO: compiled from: InAppPurchaseBillingClientWrapperV8Plus.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResultCallback;", "", "onComplete", "", "result", "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface PurchaseQueryResultCallback {
        void onComplete(PurchaseQueryResult result);
    }

    /* JADX INFO: compiled from: InAppPurchaseBillingClientWrapperV8Plus.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;", "", "onComplete", "", "success", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface QueryResultCallback {
        void onComplete(boolean success);
    }

    public /* synthetic */ InAppPurchaseBillingClientWrapperV8Plus(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, cls8, cls9, cls10, cls11, cls12, cls13, method, method2, method3, method4, method5, method6, method7, method8, method9, method10, method11, method12, method13, method14, method15, method16);
    }

    @JvmStatic
    public static final InAppPurchaseBillingClientWrapperV8Plus getOrCreateInstance(Context context) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return INSTANCE.getOrCreateInstance(context);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    private InAppPurchaseBillingClientWrapperV8Plus(Object obj, Class<?> cls, Class<?> cls2, Class<?> cls3, Class<?> cls4, Class<?> cls5, Class<?> cls6, Class<?> cls7, Class<?> cls8, Class<?> cls9, Class<?> cls10, Class<?> cls11, Class<?> cls12, Class<?> cls13, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16) {
        this.billingClient = obj;
        this.billingClientClazz = cls;
        this.purchaseClazz = cls2;
        this.productDetailsClazz = cls3;
        this.queryProductDetailsParamsProductClazz = cls4;
        this.billingResultClazz = cls5;
        this.queryProductDetailsParamsClazz = cls6;
        this.queryPurchasesParamsClazz = cls7;
        this.queryProductDetailsParamsBuilderClazz = cls8;
        this.queryPurchasesParamsBuilderClazz = cls9;
        this.queryProductDetailsParamsProductBuilderClazz = cls10;
        this.billingClientStateListenerClazz = cls11;
        this.productDetailsResponseListenerClazz = cls12;
        this.purchasesResponseListenerClazz = cls13;
        this.queryPurchasesAsyncMethod = method;
        this.queryPurchasesParamsNewBuilderMethod = method2;
        this.queryPurchasesParamsBuilderBuildMethod = method3;
        this.queryPurchasesParamsBuilderSetProductTypeMethod = method4;
        this.purchaseGetOriginalJsonMethod = method5;
        this.queryProductDetailsAsyncMethod = method6;
        this.queryProductDetailsParamsNewBuilderMethod = method7;
        this.queryProductDetailsParamsBuilderBuildMethod = method8;
        this.queryProductDetailsParamsBuilderSetProductListMethod = method9;
        this.queryProductDetailsParamsProductNewBuilderMethod = method10;
        this.queryProductDetailsParamsProductBuilderBuildMethod = method11;
        this.queryProductDetailsParamsProductBuilderSetProductIdMethod = method12;
        this.queryProductDetailsParamsProductBuilderSetProductTypeMethod = method13;
        this.productDetailsToStringMethod = method14;
        this.billingClientStartConnectionMethod = method15;
        this.billingResultGetResponseCodeMethod = method16;
    }

    public static final /* synthetic */ Class access$getBillingResultClazz$p(InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return inAppPurchaseBillingClientWrapperV8Plus.billingResultClazz;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ Method access$getBillingResultGetResponseCodeMethod$p(InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return inAppPurchaseBillingClientWrapperV8Plus.billingResultGetResponseCodeMethod;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ Map access$getIapPurchaseDetailsMap$cp() {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return iapPurchaseDetailsMap;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ InAppPurchaseBillingClientWrapperV8Plus access$getInstance$cp() {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return instance;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ Object access$getLock$cp() {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return lock;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ Map access$getProductDetailsMap$cp() {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return productDetailsMap;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ Class access$getPurchaseClazz$p(InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return inAppPurchaseBillingClientWrapperV8Plus.purchaseClazz;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ Method access$getPurchaseGetOriginalJsonMethod$p(InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return inAppPurchaseBillingClientWrapperV8Plus.purchaseGetOriginalJsonMethod;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ Function2 access$getPurchasesUpdatedHandler$cp() {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return purchasesUpdatedHandler;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ Map access$getSubsPurchaseDetailsMap$cp() {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return subsPurchaseDetailsMap;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ AtomicBoolean access$isServiceConnected$cp() {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return null;
        }
        try {
            return isServiceConnected;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
            return null;
        }
    }

    public static final /* synthetic */ void access$onBillingServiceDisconnected(InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            inAppPurchaseBillingClientWrapperV8Plus.onBillingServiceDisconnected();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    public static final /* synthetic */ void access$onBillingSetupFinished(InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus, Object[] objArr, Object[] objArr2) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            inAppPurchaseBillingClientWrapperV8Plus.onBillingSetupFinished(objArr, objArr2);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    public static final /* synthetic */ void access$onProductDetailsResponse(InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus, Object[] objArr, Object[] objArr2) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            inAppPurchaseBillingClientWrapperV8Plus.onProductDetailsResponse(objArr, objArr2);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    public static final /* synthetic */ void access$onQueryPurchasesResponse(InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus, Object[] objArr, Object[] objArr2) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            inAppPurchaseBillingClientWrapperV8Plus.onQueryPurchasesResponse(objArr, objArr2);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    public static final /* synthetic */ void access$setInstance$cp(InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            instance = inAppPurchaseBillingClientWrapperV8Plus;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    public static final /* synthetic */ void access$setPurchasesUpdatedHandler$cp(Function2 function2) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            purchasesUpdatedHandler = function2;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    @Override // com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper
    public Object getBillingClient() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return this.billingClient;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    /* JADX INFO: compiled from: InAppPurchaseBillingClientWrapperV8Plus.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003JI\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;", "", "productType", "Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;", AnalyticsEvents.PARAMETER_SHARE_OUTCOME_SUCCEEDED, "", "purchaseDetails", "", "", "Lorg/json/JSONObject;", "productDetails", "(Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;ZLjava/util/Map;Ljava/util/Map;)V", "getProductDetails", "()Ljava/util/Map;", "getProductType", "()Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;", "getPurchaseDetails", "getSucceeded", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class PurchaseQueryResult {
        private final Map<String, JSONObject> productDetails;
        private final InAppPurchaseUtils.IAPProductType productType;
        private final Map<String, JSONObject> purchaseDetails;
        private final boolean succeeded;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PurchaseQueryResult copy$default(PurchaseQueryResult purchaseQueryResult, InAppPurchaseUtils.IAPProductType iAPProductType, boolean z, Map map, Map map2, int i, Object obj) {
            if ((i & 1) != 0) {
                iAPProductType = purchaseQueryResult.productType;
            }
            if ((i & 2) != 0) {
                z = purchaseQueryResult.succeeded;
            }
            if ((i & 4) != 0) {
                map = purchaseQueryResult.purchaseDetails;
            }
            if ((i & 8) != 0) {
                map2 = purchaseQueryResult.productDetails;
            }
            return purchaseQueryResult.copy(iAPProductType, z, map, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InAppPurchaseUtils.IAPProductType getProductType() {
            return this.productType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSucceeded() {
            return this.succeeded;
        }

        public final Map<String, JSONObject> component3() {
            return this.purchaseDetails;
        }

        public final Map<String, JSONObject> component4() {
            return this.productDetails;
        }

        public final PurchaseQueryResult copy(InAppPurchaseUtils.IAPProductType productType, boolean succeeded, Map<String, ? extends JSONObject> purchaseDetails, Map<String, ? extends JSONObject> productDetails) {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(purchaseDetails, "purchaseDetails");
            Intrinsics.checkNotNullParameter(productDetails, "productDetails");
            return new PurchaseQueryResult(productType, succeeded, purchaseDetails, productDetails);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PurchaseQueryResult)) {
                return false;
            }
            PurchaseQueryResult purchaseQueryResult = (PurchaseQueryResult) other;
            return this.productType == purchaseQueryResult.productType && this.succeeded == purchaseQueryResult.succeeded && Intrinsics.areEqual(this.purchaseDetails, purchaseQueryResult.purchaseDetails) && Intrinsics.areEqual(this.productDetails, purchaseQueryResult.productDetails);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public int hashCode() {
            int iHashCode = this.productType.hashCode() * 31;
            boolean z = this.succeeded;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return ((((iHashCode + r1) * 31) + this.purchaseDetails.hashCode()) * 31) + this.productDetails.hashCode();
        }

        public String toString() {
            return "PurchaseQueryResult(productType=" + this.productType + ", succeeded=" + this.succeeded + ", purchaseDetails=" + this.purchaseDetails + ", productDetails=" + this.productDetails + ')';
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PurchaseQueryResult(InAppPurchaseUtils.IAPProductType productType, boolean z, Map<String, ? extends JSONObject> purchaseDetails, Map<String, ? extends JSONObject> productDetails) {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(purchaseDetails, "purchaseDetails");
            Intrinsics.checkNotNullParameter(productDetails, "productDetails");
            this.productType = productType;
            this.succeeded = z;
            this.purchaseDetails = purchaseDetails;
            this.productDetails = productDetails;
        }

        public final InAppPurchaseUtils.IAPProductType getProductType() {
            return this.productType;
        }

        public final boolean getSucceeded() {
            return this.succeeded;
        }

        public /* synthetic */ PurchaseQueryResult(InAppPurchaseUtils.IAPProductType iAPProductType, boolean z, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(iAPProductType, z, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? MapsKt.emptyMap() : map2);
        }

        public final Map<String, JSONObject> getPurchaseDetails() {
            return this.purchaseDetails;
        }

        public final Map<String, JSONObject> getProductDetails() {
            return this.productDetails;
        }
    }

    /* JADX INFO: compiled from: InAppPurchaseBillingClientWrapperV8Plus.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J0\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0002\u0010\fR\u0018\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$ListenerWrapper;", "Ljava/lang/reflect/InvocationHandler;", "wrapperArgs", "", "", "(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;[Ljava/lang/Object;)V", "[Ljava/lang/Object;", "invoke", "proxy", FirebaseAnalytics.Param.METHOD, "Ljava/lang/reflect/Method;", "listenerArgs", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ListenerWrapper implements InvocationHandler {
        private final Object[] wrapperArgs;

        public ListenerWrapper(Object[] objArr) {
            this.wrapperArgs = objArr;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] listenerArgs) {
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            Intrinsics.checkNotNullParameter(method, "method");
            String name = method.getName();
            if (name == null) {
                return null;
            }
            switch (name.hashCode()) {
                case -1599362358:
                    if (name.equals(InAppPurchaseConstants.METHOD_ON_QUERY_PURCHASES_RESPONSE)) {
                        InAppPurchaseBillingClientWrapperV8Plus.access$onQueryPurchasesResponse(InAppPurchaseBillingClientWrapperV8Plus.this, this.wrapperArgs, listenerArgs);
                        break;
                    }
                    break;
                case -79406125:
                    if (name.equals(InAppPurchaseConstants.METHOD_ON_BILLING_SETUP_FINISHED)) {
                        InAppPurchaseBillingClientWrapperV8Plus.access$onBillingSetupFinished(InAppPurchaseBillingClientWrapperV8Plus.this, this.wrapperArgs, listenerArgs);
                        break;
                    }
                    break;
                case 1227540564:
                    if (name.equals(InAppPurchaseConstants.METHOD_ON_BILLING_SERVICE_DISCONNECTED)) {
                        InAppPurchaseBillingClientWrapperV8Plus.access$onBillingServiceDisconnected(InAppPurchaseBillingClientWrapperV8Plus.this);
                        break;
                    }
                    break;
                case 1940131955:
                    if (name.equals(InAppPurchaseConstants.METHOD_ON_PRODUCT_DETAILS_RESPONSE)) {
                        InAppPurchaseBillingClientWrapperV8Plus.access$onProductDetailsResponse(InAppPurchaseBillingClientWrapperV8Plus.this, this.wrapperArgs, listenerArgs);
                        break;
                    }
                    break;
            }
            return null;
        }
    }

    private final Object getQueryPurchasesParams(InAppPurchaseUtils.IAPProductType productType) {
        Object objInvokeMethod;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            Object objInvokeMethod2 = InAppPurchaseUtils.invokeMethod(this.queryPurchasesParamsClazz, this.queryPurchasesParamsNewBuilderMethod, null, new Object[0]);
            if (objInvokeMethod2 == null || (objInvokeMethod = InAppPurchaseUtils.invokeMethod(this.queryPurchasesParamsBuilderClazz, this.queryPurchasesParamsBuilderSetProductTypeMethod, objInvokeMethod2, productType.getType())) == null) {
                return null;
            }
            return InAppPurchaseUtils.invokeMethod(this.queryPurchasesParamsBuilderClazz, this.queryPurchasesParamsBuilderBuildMethod, objInvokeMethod, new Object[0]);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    private final Object getQueryProductDetailsParams(InAppPurchaseUtils.IAPProductType productType, List<String> productIds) {
        Object objInvokeMethod;
        Object objInvokeMethod2;
        Object objInvokeMethod3;
        Object objInvokeMethod4;
        Object objInvokeMethod5;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            if (productIds.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : productIds) {
                Object objInvokeMethod6 = InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsProductClazz, this.queryProductDetailsParamsProductNewBuilderMethod, null, new Object[0]);
                if (objInvokeMethod6 != null && (objInvokeMethod3 = InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsProductBuilderClazz, this.queryProductDetailsParamsProductBuilderSetProductIdMethod, objInvokeMethod6, str)) != null && (objInvokeMethod4 = InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsProductBuilderClazz, this.queryProductDetailsParamsProductBuilderSetProductTypeMethod, objInvokeMethod3, productType.getType())) != null && (objInvokeMethod5 = InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsProductBuilderClazz, this.queryProductDetailsParamsProductBuilderBuildMethod, objInvokeMethod4, new Object[0])) != null) {
                    arrayList.add(objInvokeMethod5);
                }
            }
            if (arrayList.isEmpty() || (objInvokeMethod = InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsClazz, this.queryProductDetailsParamsNewBuilderMethod, null, new Object[0])) == null || (objInvokeMethod2 = InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsBuilderClazz, this.queryProductDetailsParamsBuilderSetProductListMethod, objInvokeMethod, arrayList)) == null) {
                return null;
            }
            return InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsBuilderClazz, this.queryProductDetailsParamsBuilderBuildMethod, objInvokeMethod2, new Object[0]);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    @Override // com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper
    public void queryPurchases(InAppPurchaseUtils.IAPProductType productType, final Runnable completionHandler) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
            queryPurchasesWithResult$facebook_core_release(productType, new PurchaseQueryResultCallback() { // from class: com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus$$ExternalSyntheticLambda0
                @Override // com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResultCallback
                public final void onComplete(InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult purchaseQueryResult) {
                    InAppPurchaseBillingClientWrapperV8Plus.queryPurchases$lambda$0(completionHandler, purchaseQueryResult);
                }
            });
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryPurchases$lambda$0(Runnable completionHandler, PurchaseQueryResult result) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            Intrinsics.checkNotNullParameter(result, "result");
            INSTANCE.publishQueryResult$facebook_core_release(result);
            completionHandler.run();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    public final void queryPurchasesWithResult$facebook_core_release(final InAppPurchaseUtils.IAPProductType productType, final PurchaseQueryResultCallback completionHandler) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
            executeServiceRequest(new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseBillingClientWrapperV8Plus.queryPurchasesWithResult$lambda$1(this.f$0, productType, completionHandler);
                }
            }, new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseBillingClientWrapperV8Plus.queryPurchasesWithResult$lambda$2(completionHandler, productType);
                }
            });
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryPurchasesWithResult$lambda$1(InAppPurchaseBillingClientWrapperV8Plus this$0, InAppPurchaseUtils.IAPProductType productType, PurchaseQueryResultCallback completionHandler) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(productType, "$productType");
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            Object queryPurchasesParams = this$0.getQueryPurchasesParams(productType);
            if (queryPurchasesParams == null) {
                Log.w(TAG, "Failed to build GPBL 8 query purchases parameters");
                completionHandler.onComplete(new PurchaseQueryResult(productType, false, null, null, 12, null));
            } else {
                InAppPurchaseUtils.invokeMethod(this$0.billingClientClazz, this$0.queryPurchasesAsyncMethod, this$0.getBillingClient(), queryPurchasesParams, Proxy.newProxyInstance(this$0.purchasesResponseListenerClazz.getClassLoader(), new Class[]{this$0.purchasesResponseListenerClazz}, this$0.new ListenerWrapper(new Object[]{productType, completionHandler})));
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryPurchasesWithResult$lambda$2(PurchaseQueryResultCallback completionHandler, InAppPurchaseUtils.IAPProductType productType) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            Intrinsics.checkNotNullParameter(productType, "$productType");
            completionHandler.onComplete(new PurchaseQueryResult(productType, false, null, null, 12, null));
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    @Override // com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper
    public void queryPurchaseHistory(InAppPurchaseUtils.IAPProductType productType, Runnable completionHandler) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
            completionHandler.run();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    private final void queryProductDetailsAsync(final InAppPurchaseUtils.IAPProductType productType, final List<String> productIds, final Map<String, JSONObject> productDetailsTarget, final QueryResultCallback completionHandler) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            executeServiceRequest(new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseBillingClientWrapperV8Plus.queryProductDetailsAsync$lambda$3(this.f$0, productType, productIds, completionHandler, productDetailsTarget);
                }
            }, new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseBillingClientWrapperV8Plus.queryProductDetailsAsync$lambda$4(completionHandler);
                }
            });
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryProductDetailsAsync$lambda$3(InAppPurchaseBillingClientWrapperV8Plus this$0, InAppPurchaseUtils.IAPProductType productType, List productIds, QueryResultCallback completionHandler, Map productDetailsTarget) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(productType, "$productType");
            Intrinsics.checkNotNullParameter(productIds, "$productIds");
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            Intrinsics.checkNotNullParameter(productDetailsTarget, "$productDetailsTarget");
            Object queryProductDetailsParams = this$0.getQueryProductDetailsParams(productType, productIds);
            if (queryProductDetailsParams == null) {
                Log.w(TAG, "Failed to build GPBL 8 query product details parameters");
                completionHandler.onComplete(false);
            } else {
                InAppPurchaseUtils.invokeMethod(this$0.billingClientClazz, this$0.queryProductDetailsAsyncMethod, this$0.getBillingClient(), queryProductDetailsParams, Proxy.newProxyInstance(this$0.productDetailsResponseListenerClazz.getClassLoader(), new Class[]{this$0.productDetailsResponseListenerClazz}, this$0.new ListenerWrapper(new Object[]{productIds, productDetailsTarget, completionHandler})));
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryProductDetailsAsync$lambda$4(QueryResultCallback completionHandler) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            completionHandler.onComplete(false);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    private final void executeServiceRequest(Runnable runnable, Runnable failureHandler) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            if (isServiceConnected.get()) {
                runnable.run();
            } else {
                startConnection(runnable, failureHandler);
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    private final void startConnection(Runnable runnable, Runnable failureHandler) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            InAppPurchaseUtils.invokeMethod(this.billingClientClazz, this.billingClientStartConnectionMethod, getBillingClient(), Proxy.newProxyInstance(this.billingClientStateListenerClazz.getClassLoader(), new Class[]{this.billingClientStateListenerClazz}, new ListenerWrapper(new Object[]{runnable, failureHandler})));
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    public final String getOriginalJson(String productDetailsString) {
        int i;
        int iLastIndexOf$default;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(productDetailsString, "productDetailsString");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) productDetailsString, PRODUCT_DETAILS_JSON_PREFIX, 0, false, 6, (Object) null);
            if (iIndexOf$default < 0 || (iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) productDetailsString, PRODUCT_DETAILS_JSON_SUFFIX, 0, false, 6, (Object) null)) < (i = iIndexOf$default + 12)) {
                return null;
            }
            String strSubstring = productDetailsString.substring(i, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    private final void onQueryPurchasesResponse(Object[] wrapperArgs, Object[] listenerArgs) {
        Object orNull;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        if (wrapperArgs != null) {
            try {
                orNull = ArraysKt.getOrNull(wrapperArgs, 1);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return;
            }
        } else {
            orNull = null;
        }
        final PurchaseQueryResultCallback purchaseQueryResultCallback = orNull instanceof PurchaseQueryResultCallback ? (PurchaseQueryResultCallback) orNull : null;
        if (purchaseQueryResultCallback == null) {
            return;
        }
        Object orNull2 = ArraysKt.getOrNull(wrapperArgs, 0);
        final InAppPurchaseUtils.IAPProductType iAPProductType = orNull2 instanceof InAppPurchaseUtils.IAPProductType ? (InAppPurchaseUtils.IAPProductType) orNull2 : null;
        if (iAPProductType == null) {
            Log.w(TAG, "Failed to read GPBL 8 purchases product type");
            return;
        }
        Object orNull3 = listenerArgs != null ? ArraysKt.getOrNull(listenerArgs, 1) : null;
        List list = orNull3 instanceof List ? (List) orNull3 : null;
        if (!hasSuccessfulBillingResult(listenerArgs, "purchases query")) {
            purchaseQueryResultCallback.onComplete(new PurchaseQueryResult(iAPProductType, false, null, null, 12, null));
            return;
        }
        if (list == null) {
            Log.w(TAG, "Failed to read GPBL 8 purchases response");
            purchaseQueryResultCallback.onComplete(new PurchaseQueryResult(iAPProductType, false, null, null, 12, null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                Object objInvokeMethod = InAppPurchaseUtils.invokeMethod(this.purchaseClazz, this.purchaseGetOriginalJsonMethod, it.next(), new Object[0]);
                String str = objInvokeMethod instanceof String ? (String) objInvokeMethod : null;
                if (str != null) {
                    arrayList.add(new JSONObject(str));
                }
            } catch (Exception e) {
                Log.w(TAG, "Failed to parse a GPBL 8 purchase", e);
            }
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        processPurchaseJsons$facebook_core_release(iAPProductType, arrayList, linkedHashMap, linkedHashMap2, new QueryResultCallback() { // from class: com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus$$ExternalSyntheticLambda1
            @Override // com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus.QueryResultCallback
            public final void onComplete(boolean z) {
                InAppPurchaseBillingClientWrapperV8Plus.onQueryPurchasesResponse$lambda$5(purchaseQueryResultCallback, iAPProductType, linkedHashMap, linkedHashMap2, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onQueryPurchasesResponse$lambda$5(PurchaseQueryResultCallback completionHandler, InAppPurchaseUtils.IAPProductType iAPProductType, Map purchaseDetails, Map queryProductDetails, boolean z) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            Intrinsics.checkNotNullParameter(purchaseDetails, "$purchaseDetails");
            Intrinsics.checkNotNullParameter(queryProductDetails, "$queryProductDetails");
            completionHandler.onComplete(new PurchaseQueryResult(iAPProductType, true, MapsKt.toMap(purchaseDetails), MapsKt.toMap(queryProductDetails)));
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    public final void processPurchaseJsons$facebook_core_release(InAppPurchaseUtils.IAPProductType productType, List<? extends JSONObject> purchaseJsons, Map<String, JSONObject> purchaseDetailsTarget, Map<String, JSONObject> productDetailsTarget, final QueryResultCallback completionHandler) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(purchaseJsons, "purchaseJsons");
            Intrinsics.checkNotNullParameter(purchaseDetailsTarget, "purchaseDetailsTarget");
            Intrinsics.checkNotNullParameter(productDetailsTarget, "productDetailsTarget");
            Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            for (JSONObject jSONObject : purchaseJsons) {
                List<String> productIds = getProductIds(jSONObject);
                if (productIds.isEmpty()) {
                    booleanRef.element = false;
                    Log.w(TAG, "GPBL 8 purchase is missing product identifiers");
                } else {
                    for (String str : productIds) {
                        JSONObject normalizedPurchase = new JSONObject(jSONObject.toString()).put("productId", str);
                        JSONObject jSONObject2 = productDetailsMap.get(str);
                        if (jSONObject2 == null) {
                            linkedHashSet.add(str);
                        } else {
                            productDetailsTarget.put(str, jSONObject2);
                        }
                        Intrinsics.checkNotNullExpressionValue(normalizedPurchase, "normalizedPurchase");
                        purchaseDetailsTarget.put(str, normalizedPurchase);
                    }
                }
            }
            if (!linkedHashSet.isEmpty()) {
                queryProductDetailsAsync(productType, CollectionsKt.toList(linkedHashSet), productDetailsTarget, new QueryResultCallback() { // from class: com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus$$ExternalSyntheticLambda6
                    @Override // com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus.QueryResultCallback
                    public final void onComplete(boolean z) {
                        InAppPurchaseBillingClientWrapperV8Plus.processPurchaseJsons$lambda$6(completionHandler, booleanRef, z);
                    }
                });
            } else {
                completionHandler.onComplete(booleanRef.element);
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processPurchaseJsons$lambda$6(QueryResultCallback completionHandler, Ref.BooleanRef mappedEveryPurchase, boolean z) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV8Plus.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            Intrinsics.checkNotNullParameter(mappedEveryPurchase, "$mappedEveryPurchase");
            completionHandler.onComplete(mappedEveryPurchase.element && z);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV8Plus.class);
        }
    }

    private final List<String> getProductIds(JSONObject purchaseJson) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = purchaseJson.optJSONArray(InAppPurchaseConstants.PRODUCT_IDS);
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String it = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    if (it.length() <= 0) {
                        it = null;
                    }
                    if (it != null) {
                        arrayList.add(it);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                String it2 = purchaseJson.optString("productId");
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                if (it2.length() <= 0) {
                    it2 = null;
                }
                if (it2 != null) {
                    arrayList.add(it2);
                }
            }
            return CollectionsKt.distinct(arrayList);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    private final void onProductDetailsResponse(Object[] wrapperArgs, Object[] listenerArgs) {
        Object orNull;
        Object orNull2;
        List list;
        String originalJson;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        boolean z = false;
        if (wrapperArgs != null) {
            try {
                orNull = ArraysKt.getOrNull(wrapperArgs, 0);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return;
            }
        } else {
            orNull = null;
        }
        List list2 = orNull instanceof List ? (List) orNull : null;
        if (list2 == null) {
            return;
        }
        Object orNull3 = ArraysKt.getOrNull(wrapperArgs, 1);
        Map map = TypeIntrinsics.isMutableMap(orNull3) ? (Map) orNull3 : null;
        if (map == null) {
            return;
        }
        Object orNull4 = ArraysKt.getOrNull(wrapperArgs, 2);
        QueryResultCallback queryResultCallback = orNull4 instanceof QueryResultCallback ? (QueryResultCallback) orNull4 : null;
        if (queryResultCallback == null) {
            return;
        }
        if (!hasSuccessfulBillingResult(listenerArgs, "product details query")) {
            queryResultCallback.onComplete(false);
            return;
        }
        if (listenerArgs != null && (orNull2 = ArraysKt.getOrNull(listenerArgs, 1)) != null) {
            if (orNull2 instanceof List) {
                list = (List) orNull2;
            } else {
                try {
                    Object objInvoke = orNull2.getClass().getMethod(METHOD_GET_PRODUCT_DETAILS_LIST, new Class[0]).invoke(orNull2, new Object[0]);
                    list = objInvoke instanceof List ? (List) objInvoke : null;
                } catch (Exception e) {
                    Log.w(TAG, "Failed to read GPBL 8 product details response", e);
                }
            }
            if (list == null) {
                queryResultCallback.onComplete(false);
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    Object objInvokeMethod = InAppPurchaseUtils.invokeMethod(this.productDetailsClazz, this.productDetailsToStringMethod, it.next(), new Object[0]);
                    String str = objInvokeMethod instanceof String ? (String) objInvokeMethod : null;
                    if (str != null && (originalJson = getOriginalJson(str)) != null) {
                        JSONObject jSONObject = new JSONObject(originalJson);
                        if (jSONObject.has("productId")) {
                            String string = jSONObject.getString("productId");
                            Intrinsics.checkNotNullExpressionValue(string, "productDetailsJson.getString(PRODUCT_ID)");
                            map.put(string, jSONObject);
                        }
                    }
                } catch (Exception e2) {
                    Log.w(TAG, "Failed to parse GPBL 8 product details", e2);
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
                z = true;
            } else {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (!map.containsKey((String) it2.next())) {
                    }
                }
                z = true;
            }
            queryResultCallback.onComplete(z);
            return;
        }
        InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus = this;
        Log.w(TAG, "GPBL 8 product details response is missing");
        queryResultCallback.onComplete(false);
    }

    private final boolean hasSuccessfulBillingResult(Object[] listenerArgs, String operation) {
        Object orNull;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        Integer num = null;
        if (listenerArgs != null) {
            try {
                orNull = ArraysKt.getOrNull(listenerArgs, 0);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return false;
            }
        } else {
            orNull = null;
        }
        if (orNull != null) {
            Object objInvokeMethod = InAppPurchaseUtils.invokeMethod(this.billingResultClazz, this.billingResultGetResponseCodeMethod, orNull, new Object[0]);
            if (objInvokeMethod instanceof Integer) {
                num = (Integer) objInvokeMethod;
            }
        }
        if (num != null && num.intValue() == 0) {
            return true;
        }
        Log.w(TAG, "GPBL 8 " + operation + " failed with response code " + num);
        return false;
    }

    private final void onBillingSetupFinished(Object[] wrapperArgs, Object[] listenerArgs) {
        Object orNull;
        Object orNull2;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        if (wrapperArgs != null) {
            try {
                orNull = ArraysKt.getOrNull(wrapperArgs, 1);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return;
            }
        } else {
            orNull = null;
        }
        Runnable runnable = orNull instanceof Runnable ? (Runnable) orNull : null;
        if (listenerArgs != null && (orNull2 = ArraysKt.getOrNull(listenerArgs, 0)) != null) {
            Object objInvokeMethod = InAppPurchaseUtils.invokeMethod(this.billingResultClazz, this.billingResultGetResponseCodeMethod, orNull2, new Object[0]);
            if (Intrinsics.areEqual(objInvokeMethod, (Object) 0)) {
                isServiceConnected.set(true);
                Object orNull3 = wrapperArgs != null ? ArraysKt.getOrNull(wrapperArgs, 0) : null;
                Runnable runnable2 = orNull3 instanceof Runnable ? (Runnable) orNull3 : null;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            }
            Log.w(TAG, "GPBL 8 billing setup failed with response code " + objInvokeMethod);
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8Plus = this;
        Log.w(TAG, "GPBL 8 billing setup response is missing");
        if (runnable != null) {
            runnable.run();
        }
    }

    private final void onBillingServiceDisconnected() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            isServiceConnected.set(false);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    /* JADX INFO: compiled from: InAppPurchaseBillingClientWrapperV8Plus.kt */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JN\u0010%\u001a\u0004\u0018\u00010\u00182\u0006\u0010&\u001a\u00020'2\n\u0010(\u001a\u0006\u0012\u0002\b\u00030)2\n\u0010*\u001a\u0006\u0012\u0002\b\u00030)2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030)2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030)2\n\u0010-\u001a\u0006\u0012\u0002\b\u00030)H\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010\u00132\u0006\u0010&\u001a\u00020'H\u0002J\u0012\u0010/\u001a\u0004\u0018\u00010\u00132\u0006\u0010&\u001a\u00020'H\u0007J\u001d\u00100\u001a\u00020\u001e2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000102H\u0002¢\u0006\u0002\u00103J0\u00104\u001a\u0004\u0018\u00010\u00182\u0006\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u0002072\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000102H\u0096\u0002¢\u0006\u0002\u00108J\u0015\u00109\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;H\u0000¢\u0006\u0002\b<R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R4\u0010\u001b\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0011¨\u0006="}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;", "Ljava/lang/reflect/InvocationHandler;", "()V", "BILLING_RESPONSE_OK", "", "METHOD_GET_PRODUCT_DETAILS_LIST", "", "PRODUCT_DETAILS_JSON_PREFIX", "PRODUCT_DETAILS_JSON_SUFFIX", "TAG", "kotlin.jvm.PlatformType", "WRAPPER_BUILD_ERROR", "WRAPPER_CREATION_ERROR", "iapPurchaseDetailsMap", "", "Lorg/json/JSONObject;", "getIapPurchaseDetailsMap", "()Ljava/util/Map;", "instance", "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;", "isServiceConnected", "Ljava/util/concurrent/atomic/AtomicBoolean;", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "lock", "", "productDetailsMap", "getProductDetailsMap", "purchasesUpdatedHandler", "Lkotlin/Function2;", "", "", "getPurchasesUpdatedHandler$facebook_core_release", "()Lkotlin/jvm/functions/Function2;", "setPurchasesUpdatedHandler$facebook_core_release", "(Lkotlin/jvm/functions/Function2;)V", "subsPurchaseDetailsMap", "getSubsPurchaseDetailsMap", "createBillingClient", "context", "Landroid/content/Context;", "billingClientClazz", "Ljava/lang/Class;", "billingClientBuilderClazz", "purchasesUpdatedListenerClazz", "pendingPurchasesParamsClazz", "pendingPurchasesParamsBuilderClazz", "createInstance", "getOrCreateInstance", "handlePurchasesUpdated", "args", "", "([Ljava/lang/Object;)V", "invoke", "proxy", FirebaseAnalytics.Param.METHOD, "Ljava/lang/reflect/Method;", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "publishQueryResult", "result", "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;", "publishQueryResult$facebook_core_release", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion implements InvocationHandler {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AtomicBoolean isServiceConnected() {
            return InAppPurchaseBillingClientWrapperV8Plus.access$isServiceConnected$cp();
        }

        public final Function2<Integer, List<? extends JSONObject>, Unit> getPurchasesUpdatedHandler$facebook_core_release() {
            return InAppPurchaseBillingClientWrapperV8Plus.access$getPurchasesUpdatedHandler$cp();
        }

        public final void setPurchasesUpdatedHandler$facebook_core_release(Function2<? super Integer, ? super List<? extends JSONObject>, Unit> function2) {
            InAppPurchaseBillingClientWrapperV8Plus.access$setPurchasesUpdatedHandler$cp(function2);
        }

        public final Map<String, JSONObject> getIapPurchaseDetailsMap() {
            return InAppPurchaseBillingClientWrapperV8Plus.access$getIapPurchaseDetailsMap$cp();
        }

        public final Map<String, JSONObject> getSubsPurchaseDetailsMap() {
            return InAppPurchaseBillingClientWrapperV8Plus.access$getSubsPurchaseDetailsMap$cp();
        }

        public final Map<String, JSONObject> getProductDetailsMap() {
            return InAppPurchaseBillingClientWrapperV8Plus.access$getProductDetailsMap$cp();
        }

        public final void publishQueryResult$facebook_core_release(PurchaseQueryResult result) {
            Map<String, JSONObject> subsPurchaseDetailsMap;
            Intrinsics.checkNotNullParameter(result, "result");
            getProductDetailsMap().putAll(result.getProductDetails());
            if (result.getProductType() == InAppPurchaseUtils.IAPProductType.INAPP) {
                subsPurchaseDetailsMap = getIapPurchaseDetailsMap();
            } else {
                subsPurchaseDetailsMap = getSubsPurchaseDetailsMap();
            }
            subsPurchaseDetailsMap.putAll(result.getPurchaseDetails());
        }

        @JvmStatic
        public final InAppPurchaseBillingClientWrapperV8Plus getOrCreateInstance(Context context) {
            InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp;
            Intrinsics.checkNotNullParameter(context, "context");
            synchronized (InAppPurchaseBillingClientWrapperV8Plus.access$getLock$cp()) {
                inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp = InAppPurchaseBillingClientWrapperV8Plus.access$getInstance$cp();
                if (inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp == null) {
                    inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp = InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.createInstance(context);
                }
            }
            return inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp;
        }

        private final InAppPurchaseBillingClientWrapperV8Plus createInstance(Context context) {
            Class<?> cls = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_BILLING_CLIENT);
            Class<?> cls2 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_PURCHASE);
            Class<?> cls3 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_PRODUCT_DETAILS);
            Class<?> cls4 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS_PRODUCT);
            Class<?> cls5 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_BILLING_RESULT);
            Class<?> cls6 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS);
            Class<?> cls7 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_QUERY_PURCHASES_PARAMS);
            Class<?> cls8 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_PENDING_PURCHASES_PARAMS);
            Class<?> cls9 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS_BUILDER);
            Class<?> cls10 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_QUERY_PURCHASES_PARAMS_BUILDER);
            Class<?> cls11 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_QUERY_PRODUCT_DETAILS_PARAMS_PRODUCT_BUILDER);
            Class<?> cls12 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_BILLING_CLIENT_BUILDER);
            Class<?> cls13 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_PENDING_PURCHASES_PARAMS_BUILDER);
            Class<?> cls14 = InAppPurchaseUtils.getClass("com.android.billingclient.api.PurchasesUpdatedListener");
            Class<?> cls15 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_BILLING_CLIENT_STATE_LISTENER);
            Class<?> cls16 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_PRODUCT_DETAILS_RESPONSE_LISTENER);
            Class<?> cls17 = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_PURCHASES_RESPONSE_LISTENER);
            if (cls == null || cls2 == null || cls3 == null || cls4 == null || cls5 == null || cls6 == null || cls7 == null || cls8 == null || cls9 == null || cls10 == null || cls11 == null || cls12 == null || cls13 == null || cls14 == null || cls15 == null || cls16 == null || cls17 == null) {
                Log.w(InAppPurchaseBillingClientWrapperV8Plus.access$getTAG$cp(), InAppPurchaseBillingClientWrapperV8Plus.WRAPPER_CREATION_ERROR);
                return null;
            }
            Method method = InAppPurchaseUtils.getMethod(cls, InAppPurchaseConstants.METHOD_QUERY_PURCHASES_ASYNC, cls7, cls17);
            Method method2 = InAppPurchaseUtils.getMethod(cls7, InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]);
            Method method3 = InAppPurchaseUtils.getMethod(cls10, InAppPurchaseConstants.METHOD_BUILD, new Class[0]);
            Method method4 = InAppPurchaseUtils.getMethod(cls10, InAppPurchaseConstants.METHOD_SET_PRODUCT_TYPE, String.class);
            Method method5 = InAppPurchaseUtils.getMethod(cls2, InAppPurchaseConstants.METHOD_GET_ORIGINAL_JSON, new Class[0]);
            Method method6 = InAppPurchaseUtils.getMethod(cls, InAppPurchaseConstants.METHOD_QUERY_PRODUCT_DETAILS_ASYNC, cls6, cls16);
            Method method7 = InAppPurchaseUtils.getMethod(cls6, InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]);
            Method method8 = InAppPurchaseUtils.getMethod(cls9, InAppPurchaseConstants.METHOD_BUILD, new Class[0]);
            Method method9 = InAppPurchaseUtils.getMethod(cls9, InAppPurchaseConstants.METHOD_SET_PRODUCT_LIST, List.class);
            Method method10 = InAppPurchaseUtils.getMethod(cls4, InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]);
            Method method11 = InAppPurchaseUtils.getMethod(cls11, InAppPurchaseConstants.METHOD_BUILD, new Class[0]);
            Method method12 = InAppPurchaseUtils.getMethod(cls11, InAppPurchaseConstants.METHOD_SET_PRODUCT_ID, String.class);
            Method method13 = InAppPurchaseUtils.getMethod(cls11, InAppPurchaseConstants.METHOD_SET_PRODUCT_TYPE, String.class);
            Method method14 = InAppPurchaseUtils.getMethod(cls3, InAppPurchaseConstants.METHOD_TO_STRING, new Class[0]);
            Method method15 = InAppPurchaseUtils.getMethod(cls, InAppPurchaseConstants.METHOD_START_CONNECTION, cls15);
            Method method16 = InAppPurchaseUtils.getMethod(cls5, InAppPurchaseConstants.METHOD_GET_RESPONSE_CODE, new Class[0]);
            if (method == null || method2 == null || method3 == null || method4 == null || method5 == null || method6 == null || method7 == null || method8 == null || method9 == null || method10 == null || method11 == null || method12 == null || method13 == null || method14 == null || method15 == null || method16 == null) {
                Log.w(InAppPurchaseBillingClientWrapperV8Plus.access$getTAG$cp(), InAppPurchaseBillingClientWrapperV8Plus.WRAPPER_CREATION_ERROR);
                return null;
            }
            Object objCreateBillingClient = createBillingClient(context, cls, cls12, cls14, cls8, cls13);
            if (objCreateBillingClient == null) {
                Log.w(InAppPurchaseBillingClientWrapperV8Plus.access$getTAG$cp(), InAppPurchaseBillingClientWrapperV8Plus.WRAPPER_BUILD_ERROR);
                return null;
            }
            InAppPurchaseBillingClientWrapperV8Plus.access$setInstance$cp(new InAppPurchaseBillingClientWrapperV8Plus(objCreateBillingClient, cls, cls2, cls3, cls4, cls5, cls6, cls7, cls9, cls10, cls11, cls15, cls16, cls17, method, method2, method3, method4, method5, method6, method7, method8, method9, method10, method11, method12, method13, method14, method15, method16, null));
            return InAppPurchaseBillingClientWrapperV8Plus.access$getInstance$cp();
        }

        private final Object createBillingClient(Context context, Class<?> billingClientClazz, Class<?> billingClientBuilderClazz, Class<?> purchasesUpdatedListenerClazz, Class<?> pendingPurchasesParamsClazz, Class<?> pendingPurchasesParamsBuilderClazz) {
            Object objInvokeMethod;
            Object objInvokeMethod2;
            Object objInvokeMethod3;
            Object objInvokeMethod4;
            Object objInvokeMethod5;
            Object objInvokeMethod6;
            Method method = InAppPurchaseUtils.getMethod(billingClientClazz, InAppPurchaseConstants.METHOD_NEW_BUILDER, Context.class);
            Method method2 = InAppPurchaseUtils.getMethod(billingClientBuilderClazz, InAppPurchaseConstants.METHOD_SET_LISTENER, purchasesUpdatedListenerClazz);
            Method method3 = InAppPurchaseUtils.getMethod(billingClientBuilderClazz, InAppPurchaseConstants.METHOD_ENABLE_PENDING_PURCHASES, pendingPurchasesParamsClazz);
            Method method4 = InAppPurchaseUtils.getMethod(billingClientBuilderClazz, InAppPurchaseConstants.METHOD_BUILD, new Class[0]);
            Method method5 = InAppPurchaseUtils.getMethod(pendingPurchasesParamsClazz, InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]);
            Method method6 = InAppPurchaseUtils.getMethod(pendingPurchasesParamsBuilderClazz, InAppPurchaseConstants.METHOD_ENABLE_ONE_TIME_PRODUCTS, new Class[0]);
            Method method7 = InAppPurchaseUtils.getMethod(pendingPurchasesParamsBuilderClazz, InAppPurchaseConstants.METHOD_BUILD, new Class[0]);
            if (method == null || method2 == null || method3 == null || method4 == null || method5 == null || method6 == null || method7 == null || (objInvokeMethod = InAppPurchaseUtils.invokeMethod(billingClientClazz, method, null, context)) == null || (objInvokeMethod2 = InAppPurchaseUtils.invokeMethod(billingClientBuilderClazz, method2, objInvokeMethod, Proxy.newProxyInstance(purchasesUpdatedListenerClazz.getClassLoader(), new Class[]{purchasesUpdatedListenerClazz}, this))) == null || (objInvokeMethod3 = InAppPurchaseUtils.invokeMethod(pendingPurchasesParamsClazz, method5, null, new Object[0])) == null || (objInvokeMethod4 = InAppPurchaseUtils.invokeMethod(pendingPurchasesParamsBuilderClazz, method6, objInvokeMethod3, new Object[0])) == null || (objInvokeMethod5 = InAppPurchaseUtils.invokeMethod(pendingPurchasesParamsBuilderClazz, method7, objInvokeMethod4, new Object[0])) == null || (objInvokeMethod6 = InAppPurchaseUtils.invokeMethod(billingClientBuilderClazz, method3, objInvokeMethod2, objInvokeMethod5)) == null) {
                return null;
            }
            return InAppPurchaseUtils.invokeMethod(billingClientBuilderClazz, method4, objInvokeMethod6, new Object[0]);
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] args) {
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            Intrinsics.checkNotNullParameter(method, "method");
            if (!Intrinsics.areEqual(method.getName(), InAppPurchaseConstants.METHOD_ON_PURCHASES_UPDATED)) {
                return null;
            }
            handlePurchasesUpdated(args);
            return null;
        }

        private final void handlePurchasesUpdated(Object[] args) {
            Object orNull;
            InAppPurchaseBillingClientWrapperV8Plus inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp = InAppPurchaseBillingClientWrapperV8Plus.access$getInstance$cp();
            if (inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp == null || args == null || (orNull = ArraysKt.getOrNull(args, 0)) == null) {
                return;
            }
            Object orNull2 = ArraysKt.getOrNull(args, 1);
            List list = orNull2 instanceof List ? (List) orNull2 : null;
            if (list == null) {
                return;
            }
            Object objInvokeMethod = InAppPurchaseUtils.invokeMethod(InAppPurchaseBillingClientWrapperV8Plus.access$getBillingResultClazz$p(inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp), InAppPurchaseBillingClientWrapperV8Plus.access$getBillingResultGetResponseCodeMethod$p(inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp), orNull, new Object[0]);
            Integer num = objInvokeMethod instanceof Integer ? (Integer) objInvokeMethod : null;
            if (num != null) {
                int iIntValue = num.intValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        Object objInvokeMethod2 = InAppPurchaseUtils.invokeMethod(InAppPurchaseBillingClientWrapperV8Plus.access$getPurchaseClazz$p(inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp), InAppPurchaseBillingClientWrapperV8Plus.access$getPurchaseGetOriginalJsonMethod$p(inAppPurchaseBillingClientWrapperV8PlusAccess$getInstance$cp), it.next(), new Object[0]);
                        String str = objInvokeMethod2 instanceof String ? (String) objInvokeMethod2 : null;
                        if (str != null) {
                            arrayList.add(new JSONObject(str));
                        }
                    } catch (Exception e) {
                        Log.w(InAppPurchaseBillingClientWrapperV8Plus.access$getTAG$cp(), "Failed to parse a GPBL 8 realtime purchase update", e);
                    }
                }
                Function2<Integer, List<? extends JSONObject>, Unit> purchasesUpdatedHandler$facebook_core_release = getPurchasesUpdatedHandler$facebook_core_release();
                if (purchasesUpdatedHandler$facebook_core_release != null) {
                    purchasesUpdatedHandler$facebook_core_release.invoke(Integer.valueOf(iIntValue), arrayList);
                }
            }
        }
    }
}
