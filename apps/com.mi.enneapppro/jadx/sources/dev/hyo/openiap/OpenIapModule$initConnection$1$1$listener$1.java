package dev.hyo.openiap;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"dev/hyo/openiap/OpenIapModule$initConnection$1$1$listener$1", "Lcom/android/billingclient/api/BillingClientStateListener;", InAppPurchaseConstants.METHOD_ON_BILLING_SETUP_FINISHED, "", "result", "Lcom/android/billingclient/api/BillingResult;", InAppPurchaseConstants.METHOD_ON_BILLING_SERVICE_DISCONNECTED, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OpenIapModule$initConnection$1$1$listener$1 implements BillingClientStateListener {
    final /* synthetic */ OpenIapModule.ConnectionAttempt $attempt;
    final /* synthetic */ BillingClient $client;
    final /* synthetic */ OpenIapModule this$0;

    OpenIapModule$initConnection$1$1$listener$1(OpenIapModule openIapModule, OpenIapModule.ConnectionAttempt connectionAttempt, BillingClient billingClient) {
        this.this$0 = openIapModule;
        this.$attempt = connectionAttempt;
        this.$client = billingClient;
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingSetupFinished(BillingResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        boolean z = result.getResponseCode() == 0;
        if (!z) {
            OpenIapLog openIapLog = OpenIapLog.INSTANCE;
            String debugMessage = result.getDebugMessage();
            Intrinsics.checkNotNull(debugMessage);
            if (StringsKt.isBlank(debugMessage)) {
                debugMessage = null;
            }
            if (debugMessage == null) {
                debugMessage = "Billing setup failed";
            }
            openIapLog.warn(debugMessage, "OpenIapModule");
        }
        this.this$0.finishConnectionAttempt(this.$attempt, this.$client, z);
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingServiceDisconnected() {
        Pair pair;
        OpenIapLog.INSTANCE.info("Billing service disconnected", "OpenIapModule");
        Object obj = this.this$0.connectionLifecycleLock;
        OpenIapModule openIapModule = this.this$0;
        OpenIapModule.ConnectionAttempt connectionAttempt = this.$attempt;
        BillingClient billingClient = this.$client;
        synchronized (obj) {
            boolean z = openIapModule.connectionAttempt == connectionAttempt && openIapModule.billingClient == billingClient;
            if (!z && openIapModule.billingClient == billingClient) {
                openIapModule.connectionGeneration++;
                openIapModule.replaceBillingClientLocked(null);
            }
            pair = TuplesKt.to(Boolean.valueOf(z), openIapModule.activeOperations.invalidate(billingClient, new Function0() { // from class: dev.hyo.openiap.OpenIapModule$initConnection$1$1$listener$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OpenIapModule$initConnection$1$1$listener$1.onBillingServiceDisconnected$lambda$2$lambda$1();
                }
            }));
        }
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        Iterator it = ((List) pair.component2()).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        if (zBooleanValue) {
            this.this$0.finishConnectionAttempt(this.$attempt, this.$client, false);
        }
        this.this$0.failPurchaseCallbackForClient(this.$client, new OpenIapError.ServiceDisconnected("Billing service disconnected during purchase"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpenIapError onBillingServiceDisconnected$lambda$2$lambda$1() {
        return new OpenIapError.ServiceDisconnected("Billing service disconnected");
    }
}
