package dev.hyo.openiap;

import com.android.billingclient.api.BillingClient;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OpenIapModule$buildBillingClient$eventOwner$1 extends FunctionReferenceImpl implements Function0<BillingClient> {
    OpenIapModule$buildBillingClient$eventOwner$1(Object obj) {
        super(0, obj, AtomicReference.class, "get", "get()Ljava/lang/Object;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final BillingClient invoke() {
        return (BillingClient) ((AtomicReference) this.receiver).get();
    }
}
