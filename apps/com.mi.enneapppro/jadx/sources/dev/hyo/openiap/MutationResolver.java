package dev.hyo.openiap;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\t\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0002\u0010\nJ\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H¦@¢\u0006\u0002\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H¦@¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\nJ&\u0010\u001b\u001a\u00020\u00162\n\u0010\u001c\u001a\u00060\u001dj\u0002`\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010 J\u001a\u0010!\u001a\u00020\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#H¦@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020&2\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*H¦@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\nJ\u000e\u0010-\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\nJ\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u000e\u00101\u001a\u000202H¦@¢\u0006\u0002\u0010\nJ\u0018\u00103\u001a\u0004\u0018\u0001042\u0006\u0010)\u001a\u000205H¦@¢\u0006\u0002\u00106J\u000e\u00107\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\nJ\u000e\u00108\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\nJ\u000e\u00109\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\nJ\u0016\u0010:\u001a\u00020;2\u0006\u0010)\u001a\u00020<H¦@¢\u0006\u0002\u0010=J\u0016\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH¦@¢\u0006\u0002\u0010BJ\u001a\u0010C\u001a\u00020D2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010EH¦@¢\u0006\u0002\u0010FJ\u0014\u0010G\u001a\b\u0012\u0004\u0012\u00020I0HH¦@¢\u0006\u0002\u0010\nJ\u000e\u0010J\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\nJ\u0016\u0010K\u001a\u00020L2\u0006\u0010\u0017\u001a\u00020MH§@¢\u0006\u0002\u0010NJ\u0016\u0010O\u001a\u00020L2\u0006\u0010\u0017\u001a\u00020MH¦@¢\u0006\u0002\u0010NJ\u0016\u0010P\u001a\u00020Q2\u0006\u0010\u0017\u001a\u00020RH¦@¢\u0006\u0002\u0010S¨\u0006TÀ\u0006\u0003"}, d2 = {"Ldev/hyo/openiap/MutationResolver;", "", "acknowledgePurchaseAndroid", "", "purchaseToken", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "beginRefundRequestIOS", "sku", "checkAlternativeBillingAvailabilityAndroid", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearTransactionIOS", "consumePurchaseAndroid", "createAlternativeBillingTokenAndroid", "createBillingProgramReportingDetailsAndroid", "Ldev/hyo/openiap/BillingProgramReportingDetailsAndroid;", "program", "Ldev/hyo/openiap/BillingProgramAndroid;", "developerBillingType", "Ldev/hyo/openiap/DeveloperBillingTypeAndroid;", "(Ldev/hyo/openiap/BillingProgramAndroid;Ldev/hyo/openiap/DeveloperBillingTypeAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deepLinkToSubscriptions", "", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Ldev/hyo/openiap/DeepLinkOptions;", "(Ldev/hyo/openiap/DeepLinkOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endConnection", "finishTransaction", FirebaseAnalytics.Event.PURCHASE, "Ldev/hyo/openiap/Purchase;", "Ldev/hyo/openiap/PurchaseInput;", "isConsumable", "(Ldev/hyo/openiap/Purchase;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initConnection", "config", "Ldev/hyo/openiap/InitConnectionConfig;", "(Ldev/hyo/openiap/InitConnectionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBillingProgramAvailableAndroid", "Ldev/hyo/openiap/BillingProgramAvailabilityResultAndroid;", "(Ldev/hyo/openiap/BillingProgramAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchExternalLinkAndroid", "params", "Ldev/hyo/openiap/LaunchExternalLinkParamsAndroid;", "(Ldev/hyo/openiap/LaunchExternalLinkParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openRedeemOfferCodeAndroid", "presentCodeRedemptionSheetIOS", "presentExternalPurchaseLinkIOS", "Ldev/hyo/openiap/ExternalPurchaseLinkResultIOS;", "url", "presentExternalPurchaseNoticeSheetIOS", "Ldev/hyo/openiap/ExternalPurchaseNoticeResultIOS;", "requestPurchase", "Ldev/hyo/openiap/RequestPurchaseResult;", "Ldev/hyo/openiap/RequestPurchaseProps;", "(Ldev/hyo/openiap/RequestPurchaseProps;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestPurchaseOnPromotedProductIOS", "restorePurchases", "showAlternativeBillingDialogAndroid", "showBillingProgramInformationDialogAndroid", "Ldev/hyo/openiap/BillingResultAndroid;", "Ldev/hyo/openiap/BillingProgramInformationDialogParamsAndroid;", "(Ldev/hyo/openiap/BillingProgramInformationDialogParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showExternalPurchaseCustomLinkNoticeIOS", "Ldev/hyo/openiap/ExternalPurchaseCustomLinkNoticeResultIOS;", "noticeType", "Ldev/hyo/openiap/ExternalPurchaseCustomLinkNoticeTypeIOS;", "(Ldev/hyo/openiap/ExternalPurchaseCustomLinkNoticeTypeIOS;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showInAppMessagesAndroid", "Ldev/hyo/openiap/InAppMessageResultAndroid;", "Ldev/hyo/openiap/InAppMessageParamsAndroid;", "(Ldev/hyo/openiap/InAppMessageParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showManageSubscriptionsIOS", "", "Ldev/hyo/openiap/PurchaseIOS;", "syncIOS", "validateReceipt", "Ldev/hyo/openiap/VerifyPurchaseResult;", "Ldev/hyo/openiap/VerifyPurchaseProps;", "(Ldev/hyo/openiap/VerifyPurchaseProps;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyPurchase", "verifyPurchaseWithProvider", "Ldev/hyo/openiap/VerifyPurchaseWithProviderResult;", "Ldev/hyo/openiap/VerifyPurchaseWithProviderProps;", "(Ldev/hyo/openiap/VerifyPurchaseWithProviderProps;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MutationResolver {
    Object acknowledgePurchaseAndroid(String str, Continuation<? super Boolean> continuation);

    Object beginRefundRequestIOS(String str, Continuation<? super String> continuation);

    @Deprecated(message = "Use isBillingProgramAvailableAndroid with the external-offer BillingProgramAndroid value instead. Scheduled for removal in OpenIAP 3.0.")
    Object checkAlternativeBillingAvailabilityAndroid(Continuation<? super Boolean> continuation);

    Object clearTransactionIOS(Continuation<? super Boolean> continuation);

    Object consumePurchaseAndroid(String str, Continuation<? super Boolean> continuation);

    @Deprecated(message = "Use createBillingProgramReportingDetailsAndroid with the external-offer BillingProgramAndroid value instead. Scheduled for removal in OpenIAP 3.0.")
    Object createAlternativeBillingTokenAndroid(Continuation<? super String> continuation);

    Object createBillingProgramReportingDetailsAndroid(BillingProgramAndroid billingProgramAndroid, DeveloperBillingTypeAndroid developerBillingTypeAndroid, Continuation<? super BillingProgramReportingDetailsAndroid> continuation);

    Object deepLinkToSubscriptions(DeepLinkOptions deepLinkOptions, Continuation<? super Unit> continuation);

    Object endConnection(Continuation<? super Boolean> continuation);

    Object finishTransaction(Purchase purchase, Boolean bool, Continuation<? super Unit> continuation);

    Object initConnection(InitConnectionConfig initConnectionConfig, Continuation<? super Boolean> continuation);

    Object isBillingProgramAvailableAndroid(BillingProgramAndroid billingProgramAndroid, Continuation<? super BillingProgramAvailabilityResultAndroid> continuation);

    Object launchExternalLinkAndroid(LaunchExternalLinkParamsAndroid launchExternalLinkParamsAndroid, Continuation<? super Boolean> continuation);

    Object openRedeemOfferCodeAndroid(Continuation<? super Boolean> continuation);

    Object presentCodeRedemptionSheetIOS(Continuation<? super Boolean> continuation);

    Object presentExternalPurchaseLinkIOS(String str, Continuation<? super ExternalPurchaseLinkResultIOS> continuation);

    Object presentExternalPurchaseNoticeSheetIOS(Continuation<? super ExternalPurchaseNoticeResultIOS> continuation);

    Object requestPurchase(RequestPurchaseProps requestPurchaseProps, Continuation<? super RequestPurchaseResult> continuation);

    @Deprecated(message = "Use the promoted-product listener or callback exposed by your SDK to receive the productId, then call requestPurchase with that SKU instead. In StoreKit 2, promoted products can be purchased directly via the standard purchase flow. Scheduled for removal in OpenIAP 3.0.")
    Object requestPurchaseOnPromotedProductIOS(Continuation<? super Boolean> continuation);

    Object restorePurchases(Continuation<? super Unit> continuation);

    @Deprecated(message = "Use launchExternalLinkAndroid instead. Scheduled for removal in OpenIAP 3.0.")
    Object showAlternativeBillingDialogAndroid(Continuation<? super Boolean> continuation);

    Object showBillingProgramInformationDialogAndroid(BillingProgramInformationDialogParamsAndroid billingProgramInformationDialogParamsAndroid, Continuation<? super BillingResultAndroid> continuation);

    Object showExternalPurchaseCustomLinkNoticeIOS(ExternalPurchaseCustomLinkNoticeTypeIOS externalPurchaseCustomLinkNoticeTypeIOS, Continuation<? super ExternalPurchaseCustomLinkNoticeResultIOS> continuation);

    Object showInAppMessagesAndroid(InAppMessageParamsAndroid inAppMessageParamsAndroid, Continuation<? super InAppMessageResultAndroid> continuation);

    Object showManageSubscriptionsIOS(Continuation<? super List<PurchaseIOS>> continuation);

    Object syncIOS(Continuation<? super Boolean> continuation);

    @Deprecated(message = "Use verifyPurchase. Scheduled for removal in OpenIAP 3.0.")
    Object validateReceipt(VerifyPurchaseProps verifyPurchaseProps, Continuation<? super VerifyPurchaseResult> continuation);

    Object verifyPurchase(VerifyPurchaseProps verifyPurchaseProps, Continuation<? super VerifyPurchaseResult> continuation);

    Object verifyPurchaseWithProvider(VerifyPurchaseWithProviderProps verifyPurchaseWithProviderProps, Continuation<? super VerifyPurchaseWithProviderResult> continuation);

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object createBillingProgramReportingDetailsAndroid$default(MutationResolver mutationResolver, BillingProgramAndroid billingProgramAndroid, DeveloperBillingTypeAndroid developerBillingTypeAndroid, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBillingProgramReportingDetailsAndroid");
        }
        if ((i & 2) != 0) {
            developerBillingTypeAndroid = null;
        }
        return mutationResolver.createBillingProgramReportingDetailsAndroid(billingProgramAndroid, developerBillingTypeAndroid, continuation);
    }

    static /* synthetic */ Object deepLinkToSubscriptions$default(MutationResolver mutationResolver, DeepLinkOptions deepLinkOptions, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deepLinkToSubscriptions");
        }
        if ((i & 1) != 0) {
            deepLinkOptions = null;
        }
        return mutationResolver.deepLinkToSubscriptions(deepLinkOptions, continuation);
    }

    static /* synthetic */ Object finishTransaction$default(MutationResolver mutationResolver, Purchase purchase, Boolean bool, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishTransaction");
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        return mutationResolver.finishTransaction(purchase, bool, continuation);
    }

    static /* synthetic */ Object initConnection$default(MutationResolver mutationResolver, InitConnectionConfig initConnectionConfig, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initConnection");
        }
        if ((i & 1) != 0) {
            initConnectionConfig = null;
        }
        return mutationResolver.initConnection(initConnectionConfig, continuation);
    }

    static /* synthetic */ Object showInAppMessagesAndroid$default(MutationResolver mutationResolver, InAppMessageParamsAndroid inAppMessageParamsAndroid, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showInAppMessagesAndroid");
        }
        if ((i & 1) != 0) {
            inAppMessageParamsAndroid = null;
        }
        return mutationResolver.showInAppMessagesAndroid(inAppMessageParamsAndroid, continuation);
    }
}
