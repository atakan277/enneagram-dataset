package dev.hyo.openiap;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u0004J\u001a\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0011À\u0006\u0003"}, d2 = {"Ldev/hyo/openiap/SubscriptionResolver;", "", "developerProvidedBillingAndroid", "Ldev/hyo/openiap/DeveloperProvidedBillingDetailsAndroid;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "promotedProductIOS", "", "purchaseError", "Ldev/hyo/openiap/PurchaseError;", "purchaseUpdated", "Ldev/hyo/openiap/Purchase;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Ldev/hyo/openiap/PurchaseUpdatedListenerOptions;", "(Ldev/hyo/openiap/PurchaseUpdatedListenerOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscriptionBillingIssue", "userChoiceBillingAndroid", "Ldev/hyo/openiap/UserChoiceBillingDetails;", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SubscriptionResolver {
    Object developerProvidedBillingAndroid(Continuation<? super DeveloperProvidedBillingDetailsAndroid> continuation);

    Object promotedProductIOS(Continuation<? super String> continuation);

    Object purchaseError(Continuation<? super PurchaseError> continuation);

    Object purchaseUpdated(PurchaseUpdatedListenerOptions purchaseUpdatedListenerOptions, Continuation<? super Purchase> continuation);

    Object subscriptionBillingIssue(Continuation<? super Purchase> continuation);

    Object userChoiceBillingAndroid(Continuation<? super UserChoiceBillingDetails> continuation);

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object purchaseUpdated$default(SubscriptionResolver subscriptionResolver, PurchaseUpdatedListenerOptions purchaseUpdatedListenerOptions, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: purchaseUpdated");
        }
        if ((i & 1) != 0) {
            purchaseUpdatedListenerOptions = null;
        }
        return subscriptionResolver.purchaseUpdated(purchaseUpdatedListenerOptions, continuation);
    }
}
