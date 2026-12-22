package com.facebook.appevents.iap;

import android.content.Context;
import android.util.Log;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* JADX INFO: compiled from: InAppPurchaseAutoLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001AB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\b\b\u0002\u0010+\u001a\u00020,H\u0002J,\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\t2\b\b\u0002\u00101\u001a\u00020,2\b\b\u0002\u00102\u001a\u00020,H\u0002J \u00103\u001a\u00020\"2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u00020\"H\u0002J\r\u0010;\u001a\u00020\"H\u0001¢\u0006\u0002\b<J\u0018\u0010=\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010.\u001a\u00020/H\u0007J \u0010>\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u00104\u001a\u00020?2\u0006\u0010@\u001a\u00020,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u00020\u00068\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u000e\u0010\u0017\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0018\u001a\u00020\u00198\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001a\u0010\u0002\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseAutoLogger;", "", "()V", "BILLING_RESPONSE_OK", "", "FINISHING_V8_QUERY", "", "NO_ACTIVE_V8_QUERY", "TAG", "", "kotlin.jvm.PlatformType", "V8_QUERY_TIMEOUT_MILLISECONDS", "getV8_QUERY_TIMEOUT_MILLISECONDS$facebook_core_release$annotations", "activeV8QueryGeneration", "Ljava/util/concurrent/atomic/AtomicLong;", "failedToCreateWrapper", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getFailedToCreateWrapper", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isV8QueryInProgress", "isV8QueryInProgress$facebook_core_release", "isV8QueryPending", "isV8QueryPending$facebook_core_release", "nextV8QueryGeneration", "v8QueryTimeoutExecutor", "Ljava/util/concurrent/ScheduledExecutorService;", "getV8QueryTimeoutExecutor$facebook_core_release$annotations", "getV8QueryTimeoutExecutor$facebook_core_release", "()Ljava/util/concurrent/ScheduledExecutorService;", "setV8QueryTimeoutExecutor$facebook_core_release", "(Ljava/util/concurrent/ScheduledExecutorService;)V", "v8QueryTimeoutFuture", "Ljava/util/concurrent/ScheduledFuture;", "finishV8Query", "", "context", "Landroid/content/Context;", "generation", "queryState", "Lcom/facebook/appevents/iap/InAppPurchaseAutoLogger$V8QueryState;", "queryResults", "", "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;", "timedOut", "", "logPurchase", "billingClientVersion", "Lcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;", "packageName", "querySucceeded", "isFullScan", "queryPurchaseOrderIds", "billingClientWrapper", "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapper;", "productType", "Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;", "completionHandler", "Ljava/lang/Runnable;", "registerV8PurchasesUpdatedHandler", "resetV8QueryStateForTesting", "resetV8QueryStateForTesting$facebook_core_release", "startIapLogging", "startV8IapLogging", "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;", "shouldQuerySubscriptions", "V8QueryState", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InAppPurchaseAutoLogger {
    private static final int BILLING_RESPONSE_OK = 0;
    private static final long FINISHING_V8_QUERY = -1;
    private static final long NO_ACTIVE_V8_QUERY = 0;
    private static final String TAG;
    public static final long V8_QUERY_TIMEOUT_MILLISECONDS = 30000;
    private static ScheduledExecutorService v8QueryTimeoutExecutor;
    private static volatile ScheduledFuture<?> v8QueryTimeoutFuture;
    public static final InAppPurchaseAutoLogger INSTANCE = new InAppPurchaseAutoLogger();
    private static final AtomicBoolean failedToCreateWrapper = new AtomicBoolean(false);
    private static final AtomicBoolean isV8QueryInProgress = new AtomicBoolean(false);
    private static final AtomicBoolean isV8QueryPending = new AtomicBoolean(false);
    private static final AtomicLong nextV8QueryGeneration = new AtomicLong(0);
    private static final AtomicLong activeV8QueryGeneration = new AtomicLong(0);

    private InAppPurchaseAutoLogger() {
    }

    public static final /* synthetic */ AtomicLong access$getActiveV8QueryGeneration$p() {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return null;
        }
        try {
            return activeV8QueryGeneration;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
            return null;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor()");
        v8QueryTimeoutExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        TAG = InAppPurchaseAutoLogger.class.getCanonicalName();
    }

    public final AtomicBoolean getFailedToCreateWrapper() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return failedToCreateWrapper;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final AtomicBoolean isV8QueryInProgress$facebook_core_release() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return isV8QueryInProgress;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final AtomicBoolean isV8QueryPending$facebook_core_release() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return isV8QueryPending;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final ScheduledExecutorService getV8QueryTimeoutExecutor$facebook_core_release() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return v8QueryTimeoutExecutor;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final void setV8QueryTimeoutExecutor$facebook_core_release(ScheduledExecutorService scheduledExecutorService) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(scheduledExecutorService, "<set-?>");
            v8QueryTimeoutExecutor = scheduledExecutorService;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [T, com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4] */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus] */
    /* JADX WARN: Type inference failed for: r4v6, types: [T, com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7] */
    @JvmStatic
    public static final synchronized void startIapLogging(final Context context, final InAppPurchaseUtils.BillingClientVersion billingClientVersion) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(billingClientVersion, "billingClientVersion");
            InAppPurchaseAutoLogger inAppPurchaseAutoLogger = INSTANCE;
            AtomicBoolean atomicBoolean = failedToCreateWrapper;
            if (atomicBoolean.get()) {
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V2_V4) {
                objectRef.element = InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getOrCreateInstance(context);
            } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V5_V7) {
                objectRef.element = InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getOrCreateInstance(context);
            } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V8_PLUS) {
                objectRef.element = InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getOrCreateInstance(context);
            }
            boolean z = true;
            if (objectRef.element == 0) {
                atomicBoolean.set(true);
                return;
            }
            if (!FeatureManager.isEnabled(FeatureManager.Feature.AndroidIAPSubscriptionAutoLogging) || (ProtectedModeManager.isEnabled() && billingClientVersion != InAppPurchaseUtils.BillingClientVersion.V2_V4)) {
                z = false;
            }
            if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V8_PLUS) {
                T t = objectRef.element;
                Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus");
                inAppPurchaseAutoLogger.startV8IapLogging(context, (InAppPurchaseBillingClientWrapperV8Plus) t, z);
            } else if (z) {
                inAppPurchaseAutoLogger.queryPurchaseOrderIds((InAppPurchaseBillingClientWrapper) objectRef.element, InAppPurchaseUtils.IAPProductType.INAPP, new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        InAppPurchaseAutoLogger.startIapLogging$lambda$3(objectRef, billingClientVersion, context);
                    }
                });
            } else {
                inAppPurchaseAutoLogger.queryPurchaseOrderIds((InAppPurchaseBillingClientWrapper) objectRef.element, InAppPurchaseUtils.IAPProductType.INAPP, new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        InAppPurchaseAutoLogger.startIapLogging$lambda$5(objectRef, billingClientVersion, context);
                    }
                });
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startIapLogging$lambda$3(final Ref.ObjectRef billingClientWrapper, final InAppPurchaseUtils.BillingClientVersion billingClientVersion, final Context context) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(billingClientWrapper, "$billingClientWrapper");
            Intrinsics.checkNotNullParameter(billingClientVersion, "$billingClientVersion");
            Intrinsics.checkNotNullParameter(context, "$context");
            ((InAppPurchaseBillingClientWrapper) billingClientWrapper.element).queryPurchaseHistory(InAppPurchaseUtils.IAPProductType.INAPP, new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseAutoLogger.startIapLogging$lambda$3$lambda$2(billingClientWrapper, billingClientVersion, context);
                }
            });
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startIapLogging$lambda$3$lambda$2(final Ref.ObjectRef billingClientWrapper, final InAppPurchaseUtils.BillingClientVersion billingClientVersion, final Context context) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(billingClientWrapper, "$billingClientWrapper");
            Intrinsics.checkNotNullParameter(billingClientVersion, "$billingClientVersion");
            Intrinsics.checkNotNullParameter(context, "$context");
            INSTANCE.queryPurchaseOrderIds((InAppPurchaseBillingClientWrapper) billingClientWrapper.element, InAppPurchaseUtils.IAPProductType.SUBS, new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseAutoLogger.startIapLogging$lambda$3$lambda$2$lambda$1(billingClientWrapper, billingClientVersion, context);
                }
            });
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startIapLogging$lambda$3$lambda$2$lambda$1(Ref.ObjectRef billingClientWrapper, final InAppPurchaseUtils.BillingClientVersion billingClientVersion, final Context context) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(billingClientWrapper, "$billingClientWrapper");
            Intrinsics.checkNotNullParameter(billingClientVersion, "$billingClientVersion");
            Intrinsics.checkNotNullParameter(context, "$context");
            ((InAppPurchaseBillingClientWrapper) billingClientWrapper.element).queryPurchaseHistory(InAppPurchaseUtils.IAPProductType.SUBS, new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseAutoLogger.startIapLogging$lambda$3$lambda$2$lambda$1$lambda$0(billingClientVersion, context);
                }
            });
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startIapLogging$lambda$3$lambda$2$lambda$1$lambda$0(InAppPurchaseUtils.BillingClientVersion billingClientVersion, Context context) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(billingClientVersion, "$billingClientVersion");
            Intrinsics.checkNotNullParameter(context, "$context");
            InAppPurchaseAutoLogger inAppPurchaseAutoLogger = INSTANCE;
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            logPurchase$default(inAppPurchaseAutoLogger, billingClientVersion, packageName, false, false, 12, null);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startIapLogging$lambda$5(Ref.ObjectRef billingClientWrapper, final InAppPurchaseUtils.BillingClientVersion billingClientVersion, final Context context) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(billingClientWrapper, "$billingClientWrapper");
            Intrinsics.checkNotNullParameter(billingClientVersion, "$billingClientVersion");
            Intrinsics.checkNotNullParameter(context, "$context");
            ((InAppPurchaseBillingClientWrapper) billingClientWrapper.element).queryPurchaseHistory(InAppPurchaseUtils.IAPProductType.INAPP, new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    InAppPurchaseAutoLogger.startIapLogging$lambda$5$lambda$4(billingClientVersion, context);
                }
            });
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startIapLogging$lambda$5$lambda$4(InAppPurchaseUtils.BillingClientVersion billingClientVersion, Context context) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(billingClientVersion, "$billingClientVersion");
            Intrinsics.checkNotNullParameter(context, "$context");
            InAppPurchaseAutoLogger inAppPurchaseAutoLogger = INSTANCE;
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            logPurchase$default(inAppPurchaseAutoLogger, billingClientVersion, packageName, false, false, 12, null);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    private final void queryPurchaseOrderIds(InAppPurchaseBillingClientWrapper billingClientWrapper, InAppPurchaseUtils.IAPProductType productType, Runnable completionHandler) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            if (billingClientWrapper instanceof InAppPurchaseBillingClientWrapperV5V7) {
                ((InAppPurchaseBillingClientWrapperV5V7) billingClientWrapper).queryPurchaseOrderIds(productType, completionHandler);
            } else {
                completionHandler.run();
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    private final void startV8IapLogging(final Context context, final InAppPurchaseBillingClientWrapperV8Plus billingClientWrapper, final boolean shouldQuerySubscriptions) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            registerV8PurchasesUpdatedHandler();
            if (!isV8QueryInProgress.compareAndSet(false, true)) {
                isV8QueryPending.set(true);
                return;
            }
            final long jIncrementAndGet = nextV8QueryGeneration.incrementAndGet();
            activeV8QueryGeneration.set(jIncrementAndGet);
            final V8QueryState v8QueryState = new V8QueryState();
            try {
                v8QueryTimeoutFuture = v8QueryTimeoutExecutor.schedule(new Runnable() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        InAppPurchaseAutoLogger.startV8IapLogging$lambda$6(context, jIncrementAndGet, v8QueryState);
                    }
                }, 30000L, TimeUnit.MILLISECONDS);
                billingClientWrapper.queryPurchasesWithResult$facebook_core_release(InAppPurchaseUtils.IAPProductType.INAPP, new InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResultCallback() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger$$ExternalSyntheticLambda4
                    @Override // com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResultCallback
                    public final void onComplete(InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult purchaseQueryResult) {
                        InAppPurchaseAutoLogger.startV8IapLogging$lambda$8(v8QueryState, jIncrementAndGet, shouldQuerySubscriptions, billingClientWrapper, context, purchaseQueryResult);
                    }
                });
            } catch (Exception e) {
                Log.w(TAG, "Failed to start GPBL 8 purchase query", e);
                finishV8Query$default(this, context, jIncrementAndGet, v8QueryState, null, false, 24, null);
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startV8IapLogging$lambda$6(Context context, long j, V8QueryState queryState) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(queryState, "$queryState");
            finishV8Query$default(INSTANCE, context, j, queryState, null, true, 8, null);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startV8IapLogging$lambda$8(final V8QueryState queryState, final long j, boolean z, InAppPurchaseBillingClientWrapperV8Plus billingClientWrapper, final Context context, final InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult inAppQueryResult) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(queryState, "$queryState");
            Intrinsics.checkNotNullParameter(billingClientWrapper, "$billingClientWrapper");
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(inAppQueryResult, "inAppQueryResult");
            if (!queryState.retainInAppResult(j, inAppQueryResult)) {
                Log.w(TAG, "Ignoring a late GPBL 8 in-app purchase query result");
                return;
            }
            if (z) {
                try {
                    billingClientWrapper.queryPurchasesWithResult$facebook_core_release(InAppPurchaseUtils.IAPProductType.SUBS, new InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResultCallback() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger$$ExternalSyntheticLambda1
                        @Override // com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResultCallback
                        public final void onComplete(InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult purchaseQueryResult) {
                            InAppPurchaseAutoLogger.startV8IapLogging$lambda$8$lambda$7(context, j, queryState, inAppQueryResult, purchaseQueryResult);
                        }
                    });
                    return;
                } catch (Exception e) {
                    Log.w(TAG, "Failed to start GPBL 8 subscription query", e);
                    finishV8Query$default(INSTANCE, context, j, queryState, null, false, 24, null);
                    return;
                }
            }
            finishV8Query$default(INSTANCE, context, j, queryState, CollectionsKt.listOf(inAppQueryResult), false, 16, null);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startV8IapLogging$lambda$8$lambda$7(Context context, long j, V8QueryState queryState, InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult inAppQueryResult, InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult subsQueryResult) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(queryState, "$queryState");
            Intrinsics.checkNotNullParameter(inAppQueryResult, "$inAppQueryResult");
            Intrinsics.checkNotNullParameter(subsQueryResult, "subsQueryResult");
            finishV8Query$default(INSTANCE, context, j, queryState, CollectionsKt.listOf((Object[]) new InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult[]{inAppQueryResult, subsQueryResult}), false, 16, null);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void finishV8Query$default(InAppPurchaseAutoLogger inAppPurchaseAutoLogger, Context context, long j, V8QueryState v8QueryState, List list, boolean z, int i, Object obj) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        if ((i & 8) != 0) {
            try {
                list = CollectionsKt.emptyList();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
                return;
            }
        }
        List list2 = list;
        if ((i & 16) != 0) {
            z = false;
        }
        inAppPurchaseAutoLogger.finishV8Query(context, j, v8QueryState, list2, z);
    }

    private final void finishV8Query(Context context, long generation, V8QueryState queryState, List<InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult> queryResults, boolean timedOut) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            List<InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult> listFinishIfActive = queryState.finishIfActive(generation);
            if (listFinishIfActive == null) {
                if (timedOut) {
                    return;
                }
                Log.w(TAG, "Ignoring a late GPBL 8 query result");
                return;
            }
            ScheduledFuture<?> scheduledFuture = v8QueryTimeoutFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            v8QueryTimeoutFuture = null;
            if (timedOut) {
                Log.w(TAG, "GPBL 8 purchase query timed out");
            }
            try {
                if (!queryResults.isEmpty()) {
                    listFinishIfActive = queryResults;
                }
                InAppPurchaseBillingClientWrapperV8Plus.Companion companion = InAppPurchaseBillingClientWrapperV8Plus.INSTANCE;
                Iterator<T> it = listFinishIfActive.iterator();
                while (it.hasNext()) {
                    companion.publishQueryResult$facebook_core_release((InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult) it.next());
                }
                if (!queryResults.isEmpty()) {
                    List<InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult> list = queryResults;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (((InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult) it2.next()).getSucceeded());
                    }
                    InAppPurchaseUtils.BillingClientVersion billingClientVersion = InAppPurchaseUtils.BillingClientVersion.V8_PLUS;
                    String packageName = context.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
                    logPurchase(billingClientVersion, packageName, true, true);
                    break;
                }
            } finally {
                activeV8QueryGeneration.set(0L);
                isV8QueryInProgress.set(false);
                if (isV8QueryPending.getAndSet(false)) {
                    startIapLogging(context, InAppPurchaseUtils.BillingClientVersion.V8_PLUS);
                }
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    private final void registerV8PurchasesUpdatedHandler() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.setPurchasesUpdatedHandler$facebook_core_release(new Function2<Integer, List<? extends JSONObject>, Unit>() { // from class: com.facebook.appevents.iap.InAppPurchaseAutoLogger.registerV8PurchasesUpdatedHandler.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, List<? extends JSONObject> list) {
                    invoke(num.intValue(), list);
                    return Unit.INSTANCE;
                }

                public final void invoke(int i, List<? extends JSONObject> purchases) {
                    Intrinsics.checkNotNullParameter(purchases, "purchases");
                    if (i != 0 || purchases.isEmpty()) {
                        return;
                    }
                    InAppPurchaseManager.startTracking();
                }
            });
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    public final void resetV8QueryStateForTesting$facebook_core_release() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            ScheduledFuture<?> scheduledFuture = v8QueryTimeoutFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            v8QueryTimeoutFuture = null;
            nextV8QueryGeneration.set(0L);
            activeV8QueryGeneration.set(0L);
            isV8QueryInProgress.set(false);
            isV8QueryPending.set(false);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    static /* synthetic */ void logPurchase$default(InAppPurchaseAutoLogger inAppPurchaseAutoLogger, InAppPurchaseUtils.BillingClientVersion billingClientVersion, String str, boolean z, boolean z2, int i, Object obj) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseAutoLogger.class)) {
            return;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        try {
            inAppPurchaseAutoLogger.logPurchase(billingClientVersion, str, z, z2);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, InAppPurchaseAutoLogger.class);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    /* JADX WARN: Code duplicated, block: B:15:0x0019 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:8:0x000b, B:15:0x0019, B:16:0x001c, B:18:0x0020, B:34:0x0108, B:19:0x005a, B:21:0x005e, B:22:0x00a0, B:24:0x00a4, B:25:0x00d8, B:27:0x00de, B:28:0x00e8, B:29:0x00f4, B:31:0x00fa), top: B:44:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0020 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:8:0x000b, B:15:0x0019, B:16:0x001c, B:18:0x0020, B:34:0x0108, B:19:0x005a, B:21:0x005e, B:22:0x00a0, B:24:0x00a4, B:25:0x00d8, B:27:0x00de, B:28:0x00e8, B:29:0x00f4, B:31:0x00fa), top: B:44:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x005a A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:8:0x000b, B:15:0x0019, B:16:0x001c, B:18:0x0020, B:34:0x0108, B:19:0x005a, B:21:0x005e, B:22:0x00a0, B:24:0x00a4, B:25:0x00d8, B:27:0x00de, B:28:0x00e8, B:29:0x00f4, B:31:0x00fa), top: B:44:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005e A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:8:0x000b, B:15:0x0019, B:16:0x001c, B:18:0x0020, B:34:0x0108, B:19:0x005a, B:21:0x005e, B:22:0x00a0, B:24:0x00a4, B:25:0x00d8, B:27:0x00de, B:28:0x00e8, B:29:0x00f4, B:31:0x00fa), top: B:44:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a0 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:8:0x000b, B:15:0x0019, B:16:0x001c, B:18:0x0020, B:34:0x0108, B:19:0x005a, B:21:0x005e, B:22:0x00a0, B:24:0x00a4, B:25:0x00d8, B:27:0x00de, B:28:0x00e8, B:29:0x00f4, B:31:0x00fa), top: B:44:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a4 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:8:0x000b, B:15:0x0019, B:16:0x001c, B:18:0x0020, B:34:0x0108, B:19:0x005a, B:21:0x005e, B:22:0x00a0, B:24:0x00a4, B:25:0x00d8, B:27:0x00de, B:28:0x00e8, B:29:0x00f4, B:31:0x00fa), top: B:44:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00de A[Catch: all -> 0x0013, LOOP:0: B:25:0x00d8->B:27:0x00de, LOOP_END, TryCatch #1 {all -> 0x0013, blocks: (B:8:0x000b, B:15:0x0019, B:16:0x001c, B:18:0x0020, B:34:0x0108, B:19:0x005a, B:21:0x005e, B:22:0x00a0, B:24:0x00a4, B:25:0x00d8, B:27:0x00de, B:28:0x00e8, B:29:0x00f4, B:31:0x00fa), top: B:44:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00fa A[Catch: all -> 0x0013, LOOP:1: B:29:0x00f4->B:31:0x00fa, LOOP_END, TryCatch #1 {all -> 0x0013, blocks: (B:8:0x000b, B:15:0x0019, B:16:0x001c, B:18:0x0020, B:34:0x0108, B:19:0x005a, B:21:0x005e, B:22:0x00a0, B:24:0x00a4, B:25:0x00d8, B:27:0x00de, B:28:0x00e8, B:29:0x00f4, B:31:0x00fa), top: B:44:0x000b, outer: #0 }] */
    private final synchronized void logPurchase(InAppPurchaseUtils.BillingClientVersion billingClientVersion, String packageName, boolean querySucceeded, boolean isFullScan) {
        boolean z;
        Map<String, JSONObject> iapPurchaseDetailsMap;
        Iterator<T> it;
        Map<String, JSONObject> subsPurchaseDetailsMap;
        Iterator<T> it2;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        if (isFullScan) {
            try {
                if (InAppPurchaseLoggerManager.getIsFirstAppLaunchWithNewIAP()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    InAppPurchaseLoggerManager.migrateOldCacheHistory();
                }
                if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V2_V4) {
                    InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getIapPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getSkuDetailsMap(), false, packageName, billingClientVersion, z);
                    InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getSubsPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getSkuDetailsMap(), true, packageName, billingClientVersion, z);
                    InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getIapPurchaseDetailsMap().clear();
                    InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getSubsPurchaseDetailsMap().clear();
                } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V5_V7) {
                    InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getIapPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getProductDetailsMap(), false, packageName, billingClientVersion, z);
                    InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getSubsPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getProductDetailsMap(), true, packageName, billingClientVersion, z);
                    InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getIapPurchaseDetailsMap().clear();
                    InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getSubsPurchaseDetailsMap().clear();
                    InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getPurchaseTokenToOrderIdMap().clear();
                } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V8_PLUS) {
                    Set<String> setFilterPurchaseLogging = InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getIapPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getProductDetailsMap(), false, packageName, billingClientVersion, z);
                    Set<String> setFilterPurchaseLogging2 = InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getSubsPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getProductDetailsMap(), true, packageName, billingClientVersion, z);
                    iapPurchaseDetailsMap = InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getIapPurchaseDetailsMap();
                    it = setFilterPurchaseLogging.iterator();
                    while (it.hasNext()) {
                        iapPurchaseDetailsMap.remove((String) it.next());
                    }
                    subsPurchaseDetailsMap = InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getSubsPurchaseDetailsMap();
                    it2 = setFilterPurchaseLogging2.iterator();
                    while (it2.hasNext()) {
                        subsPurchaseDetailsMap.remove((String) it2.next());
                    }
                }
                if (z && querySucceeded) {
                    InAppPurchaseLoggerManager.setAppHasBeenLaunchedWithNewIAP();
                }
                return;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return;
            }
        }
        z = false;
        if (z) {
            InAppPurchaseLoggerManager.migrateOldCacheHistory();
        }
        if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V2_V4) {
            InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getIapPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getSkuDetailsMap(), false, packageName, billingClientVersion, z);
            InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getSubsPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getSkuDetailsMap(), true, packageName, billingClientVersion, z);
            InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getIapPurchaseDetailsMap().clear();
            InAppPurchaseBillingClientWrapperV2V4.INSTANCE.getSubsPurchaseDetailsMap().clear();
        } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V5_V7) {
            InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getIapPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getProductDetailsMap(), false, packageName, billingClientVersion, z);
            InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getSubsPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getProductDetailsMap(), true, packageName, billingClientVersion, z);
            InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getIapPurchaseDetailsMap().clear();
            InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getSubsPurchaseDetailsMap().clear();
            InAppPurchaseBillingClientWrapperV5V7.INSTANCE.getPurchaseTokenToOrderIdMap().clear();
        } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V8_PLUS) {
            Set<String> setFilterPurchaseLogging3 = InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getIapPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getProductDetailsMap(), false, packageName, billingClientVersion, z);
            Set<String> setFilterPurchaseLogging4 = InAppPurchaseLoggerManager.filterPurchaseLogging(InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getSubsPurchaseDetailsMap(), InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getProductDetailsMap(), true, packageName, billingClientVersion, z);
            iapPurchaseDetailsMap = InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getIapPurchaseDetailsMap();
            it = setFilterPurchaseLogging3.iterator();
            while (it.hasNext()) {
                iapPurchaseDetailsMap.remove((String) it.next());
            }
            subsPurchaseDetailsMap = InAppPurchaseBillingClientWrapperV8Plus.INSTANCE.getSubsPurchaseDetailsMap();
            it2 = setFilterPurchaseLogging4.iterator();
            while (it2.hasNext()) {
                subsPurchaseDetailsMap.remove((String) it2.next());
            }
        }
        if (z) {
            InAppPurchaseLoggerManager.setAppHasBeenLaunchedWithNewIAP();
        }
        return;
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: InAppPurchaseAutoLogger.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseAutoLogger$V8QueryState;", "", "()V", "inAppQueryResult", "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;", "isFinished", "", "finishIfActive", "", "generation", "", "retainInAppResult", "result", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class V8QueryState {
        private InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult inAppQueryResult;
        private boolean isFinished;

        public final synchronized boolean retainInAppResult(long generation, InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (!this.isFinished && InAppPurchaseAutoLogger.access$getActiveV8QueryGeneration$p().get() == generation) {
                this.inAppQueryResult = result;
                return true;
            }
            return false;
        }

        public final synchronized List<InAppPurchaseBillingClientWrapperV8Plus.PurchaseQueryResult> finishIfActive(long generation) {
            if (!this.isFinished && InAppPurchaseAutoLogger.access$getActiveV8QueryGeneration$p().compareAndSet(generation, -1L)) {
                this.isFinished = true;
                return CollectionsKt.listOfNotNull(this.inAppQueryResult);
            }
            return null;
        }
    }
}
