package dev.hyo.openiap.helpers;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import dev.hyo.openiap.AlternativeBillingModeAndroid;
import dev.hyo.openiap.BillingProgramAndroid;
import dev.hyo.openiap.DeveloperProvidedBillingDetailsAndroid;
import dev.hyo.openiap.ErrorCode;
import dev.hyo.openiap.OpenIapError;
import dev.hyo.openiap.Purchase;
import dev.hyo.openiap.PurchaseError;
import dev.hyo.openiap.RequestPurchaseAndroidProps;
import dev.hyo.openiap.RequestPurchaseProps;
import dev.hyo.openiap.RequestSubscriptionAndroidProps;
import dev.hyo.openiap.UserChoiceBillingDetails;
import dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener;
import dev.hyo.openiap.listener.OpenIapPurchaseErrorListener;
import dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener;
import dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener;
import dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: CommonHelpers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a6\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0080@¢\u0006\u0002\u0010\u0007\u001a6\u0010\b\u001a\u00020\t2\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003H\u0080@¢\u0006\u0002\u0010\u0007\u001a6\u0010\u000b\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0003H\u0080@¢\u0006\u0002\u0010\u0007\u001a6\u0010\r\u001a\u00020\u000e2\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u0003H\u0080@¢\u0006\u0002\u0010\u0007\u001a6\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0003H\u0080@¢\u0006\u0002\u0010\u0007\u001a7\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\u0010\u001b\u001a\u0018\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0000\u001a\u001c\u0010\u001e\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0000\u001a\u0012\u0010\u001f\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\u0016H\u0000\u001a$\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00050\u0003H\u0000\u001a\u008e\u0001\u0010&\u001a\u00020\u00162\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00050\u00032\u0018\b\u0002\u0010'\u001a\u0012\u0012\b\u0012\u00060(j\u0002`)\u0012\u0004\u0012\u00020\u00050\u00032P\u0010*\u001aL\u0012!\u0012\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00050+H\u0080@¢\u0006\u0002\u00100\u001a(\u00101\u001a\u00020\u001a2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u001aH\u0000\u001aA\u00107\u001a\u0004\u0018\u0001H8\"\u0004\b\u0000\u001082\u0006\u00105\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u001a2\b\u0010:\u001a\u0004\u0018\u0001H82\b\u0010;\u001a\u0004\u0018\u0001H82\u0006\u0010<\u001a\u00020\u001aH\u0000¢\u0006\u0002\u0010=\u001a4\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020@2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00160B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00160D2\u0006\u0010E\u001a\u00020@H\u0000\u001a&\u0010F\u001a\b\u0012\u0004\u0012\u00020G0D2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0D2\b\u0010I\u001a\u0004\u0018\u00010GH\u0000\u001a \u0010J\u001a\u00020\u001a2\b\u0010K\u001a\u0004\u0018\u00010L2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020G0DH\u0000\u001a\f\u0010N\u001a\u00020O*\u00020PH\u0000\u001a\f\u0010Q\u001a\u00020\t*\u00020$H\u0000¨\u0006R"}, d2 = {"onPurchaseUpdated", "Ldev/hyo/openiap/Purchase;", "addListener", "Lkotlin/Function1;", "Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;", "", "removeListener", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPurchaseError", "Ldev/hyo/openiap/PurchaseError;", "Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;", "onSubscriptionBillingIssue", "Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;", "onUserChoiceBilling", "Ldev/hyo/openiap/UserChoiceBillingDetails;", "Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;", "onDeveloperProvidedBilling", "Ldev/hyo/openiap/DeveloperProvidedBillingDetailsAndroid;", "Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;", "resolveLegacySubscriptionReplacementMode", "", "purchaseToken", "", "originalExternalTransactionId", "replacementMode", "hasProductLevelReplacementParams", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)Ljava/lang/Integer;", "isSubscriptionReplacementTargetCountValid", "targetSkuCount", "subscriptionUpdateSourceCount", "requireAuthoritativeStorefrontCountry", "countryCode", "emitFailureAndThrow", "", "error", "Ldev/hyo/openiap/OpenIapError;", "emitError", "awaitAuthoritativeStorefrontCountry", "onRequestFailure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "request", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "onCountryCode", "onFailure", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isConnectionAttemptCurrent", "currentGeneration", "", "attemptGeneration", "ownsAttempt", "ownsClient", "connectionClientToClose", ExifInterface.GPS_DIRECTION_TRUE, "connected", "currentClient", "expectedClient", "expectedClientIsStale", "(ZZLjava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;", "isPurchaseForPendingRequest", "transactionDateMillis", "", InAppPurchaseConstants.PRODUCT_IDS, "", "requestedSkus", "", "launchStartedAtMillis", "resolveBillingProgramsForConnection", "Ldev/hyo/openiap/BillingProgramAndroid;", "pendingPrograms", "configuredProgram", "hasLegacyBillingProgramConflict", "deprecatedMode", "Ldev/hyo/openiap/AlternativeBillingModeAndroid;", "billingPrograms", "toAndroidPurchaseArgs", "Ldev/hyo/openiap/helpers/AndroidPurchaseArgs;", "Ldev/hyo/openiap/RequestPurchaseProps;", "toPurchaseError", "openiap_playRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CommonHelpersKt {
    public static final <T> T connectionClientToClose(boolean z, boolean z2, T t, T t2, boolean z3) {
        if (!z || z2) {
            if (z || !z3) {
                return null;
            }
        } else if (t2 == null) {
            return t;
        }
        return t2;
    }

    public static final boolean isConnectionAttemptCurrent(long j, long j2, boolean z, boolean z2) {
        return j == j2 && z && z2;
    }

    public static final boolean isSubscriptionReplacementTargetCountValid(int i, boolean z) {
        return !z || i == 1;
    }

    public static /* synthetic */ Integer resolveLegacySubscriptionReplacementMode$default(String str, String str2, Integer num, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return resolveLegacySubscriptionReplacementMode(str, str2, num, z);
    }

    public static final Integer resolveLegacySubscriptionReplacementMode(String str, String str2, Integer num, boolean z) {
        String str3;
        if (!z) {
            if (num != null) {
                return num;
            }
            ((Number) 5).intValue();
            String str4 = str;
            if (str4 != null && !StringsKt.isBlank(str4) && ((str3 = str2) == null || StringsKt.isBlank(str3))) {
                return 5;
            }
        }
        return null;
    }

    public static final int subscriptionUpdateSourceCount(String str, String str2) {
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{str, str2});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return 0;
        }
        int i = 0;
        for (String str3 : listListOf) {
            if (!(str3 == null || StringsKt.isBlank(str3)) && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public static final String requireAuthoritativeStorefrontCountry(String str) throws OpenIapError.UnknownError {
        String string;
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        throw new OpenIapError.UnknownError("Store returned no authoritative storefront country code");
    }

    public static final Void emitFailureAndThrow(OpenIapError error, Function1<? super OpenIapError, Unit> emitError) throws OpenIapError {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(emitError, "emitError");
        emitError.invoke(error);
        throw error;
    }

    public static /* synthetic */ Object awaitAuthoritativeStorefrontCountry$default(Function1 function1, Function1 function2, Function2 function3, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = new Function1() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CommonHelpersKt.awaitAuthoritativeStorefrontCountry$lambda$8((Exception) obj2);
                }
            };
        }
        return awaitAuthoritativeStorefrontCountry(function1, function2, function3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit awaitAuthoritativeStorefrontCountry$lambda$8(Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void awaitAuthoritativeStorefrontCountry$lambda$9$fail(ContinuationResumeGuard<String> continuationResumeGuard, final Function1<? super OpenIapError, Unit> function1, final OpenIapError openIapError) {
        continuationResumeGuard.resumeWithException(openIapError, new Function0<Unit>() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$awaitAuthoritativeStorefrontCountry$3$fail$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                function1.invoke(openIapError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void awaitAuthoritativeStorefrontCountry$lambda$9$succeed(ContinuationResumeGuard<String> continuationResumeGuard, Function1<? super OpenIapError, Unit> function1, String str) {
        try {
            continuationResumeGuard.resume(requireAuthoritativeStorefrontCountry(str));
        } catch (OpenIapError e) {
            awaitAuthoritativeStorefrontCountry$lambda$9$fail(continuationResumeGuard, function1, e);
        }
    }

    public static final boolean isPurchaseForPendingRequest(double d, Collection<String> productIds, Set<String> requestedSkus, double d2) {
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        Intrinsics.checkNotNullParameter(requestedSkus, "requestedSkus");
        if (d >= d2) {
            Collection<String> collection = productIds;
            if (!collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    if (requestedSkus.contains((String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final Set<BillingProgramAndroid> resolveBillingProgramsForConnection(Set<? extends BillingProgramAndroid> pendingPrograms, BillingProgramAndroid billingProgramAndroid) {
        Intrinsics.checkNotNullParameter(pendingPrograms, "pendingPrograms");
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        ArrayList arrayList = new ArrayList();
        for (Object obj : pendingPrograms) {
            if (((BillingProgramAndroid) obj) != BillingProgramAndroid.Unspecified) {
                arrayList.add(obj);
            }
        }
        setCreateSetBuilder.addAll(arrayList);
        if (billingProgramAndroid != null) {
            if (billingProgramAndroid == BillingProgramAndroid.Unspecified) {
                billingProgramAndroid = null;
            }
            if (billingProgramAndroid != null) {
                setCreateSetBuilder.add(billingProgramAndroid);
            }
        }
        return SetsKt.build(setCreateSetBuilder);
    }

    public static final boolean hasLegacyBillingProgramConflict(AlternativeBillingModeAndroid alternativeBillingModeAndroid, Set<? extends BillingProgramAndroid> billingPrograms) {
        Intrinsics.checkNotNullParameter(billingPrograms, "billingPrograms");
        if (alternativeBillingModeAndroid == null) {
            alternativeBillingModeAndroid = AlternativeBillingModeAndroid.None;
        }
        if (alternativeBillingModeAndroid == AlternativeBillingModeAndroid.None) {
            return false;
        }
        Set<? extends BillingProgramAndroid> set = billingPrograms;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        for (BillingProgramAndroid billingProgramAndroid : set) {
            if (alternativeBillingModeAndroid != AlternativeBillingModeAndroid.UserChoice || billingProgramAndroid != BillingProgramAndroid.UserChoiceBilling) {
                return true;
            }
        }
        return false;
    }

    public static final AndroidPurchaseArgs toAndroidPurchaseArgs(RequestPurchaseProps requestPurchaseProps) {
        Intrinsics.checkNotNullParameter(requestPurchaseProps, "<this>");
        RequestPurchaseProps.Request request = requestPurchaseProps.getRequest();
        if (request instanceof RequestPurchaseProps.Request.Purchase) {
            RequestPurchaseProps.Request.Purchase purchase = (RequestPurchaseProps.Request.Purchase) request;
            RequestPurchaseAndroidProps google = purchase.getValue().getGoogle();
            if (google == null && (google = purchase.getValue().getAndroid()) == null) {
                throw new IllegalArgumentException("Google purchase parameters are required (use 'google' field)");
            }
            return new AndroidPurchaseArgs(google.getSkus(), google.isOfferPersonalized(), google.getObfuscatedAccountId(), google.getObfuscatedProfileId(), google.getOfferToken(), null, null, null, null, null, google.getDeveloperBillingOption(), requestPurchaseProps.getType(), requestPurchaseProps.getUseAlternativeBilling());
        }
        if (!(request instanceof RequestPurchaseProps.Request.Subscription)) {
            throw new NoWhenBranchMatchedException();
        }
        RequestPurchaseProps.Request.Subscription subscription = (RequestPurchaseProps.Request.Subscription) request;
        RequestSubscriptionAndroidProps google2 = subscription.getValue().getGoogle();
        if (google2 == null && (google2 = subscription.getValue().getAndroid()) == null) {
            throw new IllegalArgumentException("Google subscription parameters are required (use 'google' field)");
        }
        return new AndroidPurchaseArgs(google2.getSkus(), google2.isOfferPersonalized(), google2.getObfuscatedAccountId(), google2.getObfuscatedProfileId(), null, google2.getPurchaseToken(), google2.getOriginalExternalTransactionId(), google2.getReplacementMode(), google2.getSubscriptionOffers(), google2.getSubscriptionProductReplacementParams(), google2.getDeveloperBillingOption(), requestPurchaseProps.getType(), requestPurchaseProps.getUseAlternativeBilling());
    }

    public static final PurchaseError toPurchaseError(OpenIapError openIapError) {
        Object objM4249constructorimpl;
        String sku;
        Intrinsics.checkNotNullParameter(openIapError, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ErrorCode.INSTANCE.fromJson(openIapError.getCode()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4252exceptionOrNullimpl(objM4249constructorimpl) != null) {
            objM4249constructorimpl = ErrorCode.Unknown;
        }
        ErrorCode errorCode = (ErrorCode) objM4249constructorimpl;
        OpenIapError.QueryProduct queryProduct = openIapError instanceof OpenIapError.QueryProduct ? (OpenIapError.QueryProduct) openIapError : null;
        if (openIapError instanceof OpenIapError.ProductNotFound) {
            sku = ((OpenIapError.ProductNotFound) openIapError).getProductId();
        } else {
            sku = openIapError instanceof OpenIapError.SkuNotFound ? ((OpenIapError.SkuNotFound) openIapError).getSku() : openIapError.getRequestProductId();
        }
        String str = sku;
        String debugMessage = openIapError.getDebugMessage();
        String message = openIapError.getMessage();
        Integer responseCode = queryProduct != null ? queryProduct.getResponseCode() : null;
        return new PurchaseError(errorCode, debugMessage, queryProduct != null ? queryProduct.getIsEmptyProductList() : null, message, str, queryProduct != null ? queryProduct.getProductIds() : null, queryProduct != null ? queryProduct.getProductType() : null, responseCode, openIapError.getSubResponseCode());
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [dev.hyo.openiap.helpers.CommonHelpersKt$onPurchaseUpdated$2$listener$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, dev.hyo.openiap.helpers.ContinuationResumeGuard] */
    public static final Object onPurchaseUpdated(Function1<? super OpenIapPurchaseUpdateListener, Unit> function1, final Function1<? super OpenIapPurchaseUpdateListener, Unit> function2, Continuation<? super Purchase> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ?? r3 = new OpenIapPurchaseUpdateListener() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$onPurchaseUpdated$2$listener$1
            @Override // dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener
            public void onPurchaseUpdated(Purchase purchase) {
                ContinuationResumeGuard<Purchase> continuationResumeGuard;
                Intrinsics.checkNotNullParameter(purchase, "purchase");
                function2.invoke(this);
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resumer");
                    continuationResumeGuard = null;
                } else {
                    continuationResumeGuard = objectRef.element;
                }
                continuationResumeGuard.resume(purchase);
            }
        };
        objectRef.element = ContinuationResumeGuardKt.resumeGuard(cancellableContinuationImpl2, new Function0<Unit>() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$onPurchaseUpdated$2$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                function2.invoke(r3);
            }
        });
        function1.invoke(r3);
        if (!cancellableContinuationImpl2.isActive()) {
            function2.invoke(r3);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [dev.hyo.openiap.helpers.CommonHelpersKt$onPurchaseError$2$listener$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, dev.hyo.openiap.helpers.ContinuationResumeGuard] */
    public static final Object onPurchaseError(Function1<? super OpenIapPurchaseErrorListener, Unit> function1, final Function1<? super OpenIapPurchaseErrorListener, Unit> function2, Continuation<? super PurchaseError> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ?? r3 = new OpenIapPurchaseErrorListener() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$onPurchaseError$2$listener$1
            @Override // dev.hyo.openiap.listener.OpenIapPurchaseErrorListener
            public void onPurchaseError(OpenIapError error) {
                ContinuationResumeGuard<PurchaseError> continuationResumeGuard;
                Intrinsics.checkNotNullParameter(error, "error");
                function2.invoke(this);
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resumer");
                    continuationResumeGuard = null;
                } else {
                    continuationResumeGuard = objectRef.element;
                }
                continuationResumeGuard.resume(CommonHelpersKt.toPurchaseError(error));
            }
        };
        objectRef.element = ContinuationResumeGuardKt.resumeGuard(cancellableContinuationImpl2, new Function0<Unit>() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$onPurchaseError$2$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                function2.invoke(r3);
            }
        });
        function1.invoke(r3);
        if (!cancellableContinuationImpl2.isActive()) {
            function2.invoke(r3);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [dev.hyo.openiap.helpers.CommonHelpersKt$onSubscriptionBillingIssue$2$listener$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, dev.hyo.openiap.helpers.ContinuationResumeGuard] */
    public static final Object onSubscriptionBillingIssue(Function1<? super OpenIapSubscriptionBillingIssueListener, Unit> function1, final Function1<? super OpenIapSubscriptionBillingIssueListener, Unit> function2, Continuation<? super Purchase> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ?? r3 = new OpenIapSubscriptionBillingIssueListener() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$onSubscriptionBillingIssue$2$listener$1
            @Override // dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener
            public void onSubscriptionBillingIssue(Purchase purchase) {
                ContinuationResumeGuard<Purchase> continuationResumeGuard;
                Intrinsics.checkNotNullParameter(purchase, "purchase");
                function2.invoke(this);
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resumer");
                    continuationResumeGuard = null;
                } else {
                    continuationResumeGuard = objectRef.element;
                }
                continuationResumeGuard.resume(purchase);
            }
        };
        objectRef.element = ContinuationResumeGuardKt.resumeGuard(cancellableContinuationImpl2, new Function0<Unit>() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$onSubscriptionBillingIssue$2$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                function2.invoke(r3);
            }
        });
        function1.invoke(r3);
        if (!cancellableContinuationImpl2.isActive()) {
            function2.invoke(r3);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, dev.hyo.openiap.helpers.CommonHelpersKt$onUserChoiceBilling$2$1] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, dev.hyo.openiap.helpers.ContinuationResumeGuard] */
    public static final Object onUserChoiceBilling(Function1<? super OpenIapUserChoiceBillingListener, Unit> function1, final Function1<? super OpenIapUserChoiceBillingListener, Unit> function2, Continuation<? super UserChoiceBillingDetails> continuation) {
        OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new OpenIapUserChoiceBillingListener() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$onUserChoiceBilling$2$1
            @Override // dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener
            public final void onUserChoiceBilling(UserChoiceBillingDetails details) {
                OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener2;
                Intrinsics.checkNotNullParameter(details, "details");
                Function1<OpenIapUserChoiceBillingListener, Unit> function3 = function2;
                ContinuationResumeGuard<UserChoiceBillingDetails> continuationResumeGuard = null;
                if (objectRef2.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    openIapUserChoiceBillingListener2 = null;
                } else {
                    openIapUserChoiceBillingListener2 = objectRef2.element;
                }
                function3.invoke(openIapUserChoiceBillingListener2);
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resumer");
                } else {
                    continuationResumeGuard = objectRef.element;
                }
                continuationResumeGuard.resume(details);
            }
        };
        objectRef.element = ContinuationResumeGuardKt.resumeGuard(cancellableContinuationImpl2, new Function0<Unit>() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$onUserChoiceBilling$2$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener2;
                Function1<OpenIapUserChoiceBillingListener, Unit> function3 = function2;
                if (objectRef2.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    openIapUserChoiceBillingListener2 = null;
                } else {
                    openIapUserChoiceBillingListener2 = objectRef2.element;
                }
                function3.invoke(openIapUserChoiceBillingListener2);
            }
        });
        OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener2 = null;
        if (objectRef2.element == 0) {
            Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            openIapUserChoiceBillingListener = null;
        } else {
            openIapUserChoiceBillingListener = (OpenIapUserChoiceBillingListener) objectRef2.element;
        }
        function1.invoke(openIapUserChoiceBillingListener);
        if (!cancellableContinuationImpl2.isActive()) {
            if (objectRef2.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            } else {
                openIapUserChoiceBillingListener2 = (OpenIapUserChoiceBillingListener) objectRef2.element;
            }
            function2.invoke(openIapUserChoiceBillingListener2);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, dev.hyo.openiap.helpers.CommonHelpersKt$onDeveloperProvidedBilling$2$1] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, dev.hyo.openiap.helpers.ContinuationResumeGuard] */
    public static final Object onDeveloperProvidedBilling(Function1<? super OpenIapDeveloperProvidedBillingListener, Unit> function1, final Function1<? super OpenIapDeveloperProvidedBillingListener, Unit> function2, Continuation<? super DeveloperProvidedBillingDetailsAndroid> continuation) {
        OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new OpenIapDeveloperProvidedBillingListener() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$onDeveloperProvidedBilling$2$1
            @Override // dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener
            public final void onDeveloperProvidedBilling(DeveloperProvidedBillingDetailsAndroid details) {
                OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener2;
                Intrinsics.checkNotNullParameter(details, "details");
                Function1<OpenIapDeveloperProvidedBillingListener, Unit> function3 = function2;
                ContinuationResumeGuard<DeveloperProvidedBillingDetailsAndroid> continuationResumeGuard = null;
                if (objectRef2.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    openIapDeveloperProvidedBillingListener2 = null;
                } else {
                    openIapDeveloperProvidedBillingListener2 = objectRef2.element;
                }
                function3.invoke(openIapDeveloperProvidedBillingListener2);
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resumer");
                } else {
                    continuationResumeGuard = objectRef.element;
                }
                continuationResumeGuard.resume(details);
            }
        };
        objectRef.element = ContinuationResumeGuardKt.resumeGuard(cancellableContinuationImpl2, new Function0<Unit>() { // from class: dev.hyo.openiap.helpers.CommonHelpersKt$onDeveloperProvidedBilling$2$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener2;
                Function1<OpenIapDeveloperProvidedBillingListener, Unit> function3 = function2;
                if (objectRef2.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    openIapDeveloperProvidedBillingListener2 = null;
                } else {
                    openIapDeveloperProvidedBillingListener2 = objectRef2.element;
                }
                function3.invoke(openIapDeveloperProvidedBillingListener2);
            }
        });
        OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener2 = null;
        if (objectRef2.element == 0) {
            Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            openIapDeveloperProvidedBillingListener = null;
        } else {
            openIapDeveloperProvidedBillingListener = (OpenIapDeveloperProvidedBillingListener) objectRef2.element;
        }
        function1.invoke(openIapDeveloperProvidedBillingListener);
        if (!cancellableContinuationImpl2.isActive()) {
            if (objectRef2.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            } else {
                openIapDeveloperProvidedBillingListener2 = (OpenIapDeveloperProvidedBillingListener) objectRef2.element;
            }
            function2.invoke(openIapDeveloperProvidedBillingListener2);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final Object awaitAuthoritativeStorefrontCountry(Function1<? super OpenIapError, Unit> function1, Function1<? super Exception, Unit> function2, Function2<? super Function1<? super String, Unit>, ? super Function1<? super OpenIapError, Unit>, Unit> function3, Continuation<? super String> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ContinuationResumeGuard continuationResumeGuardResumeGuard$default = ContinuationResumeGuardKt.resumeGuard$default(cancellableContinuationImpl, null, 1, null);
        try {
            function3.invoke(new CommonHelpersKt$awaitAuthoritativeStorefrontCountry$3$1(continuationResumeGuardResumeGuard$default, function1), new CommonHelpersKt$awaitAuthoritativeStorefrontCountry$3$2(continuationResumeGuardResumeGuard$default, function1));
        } catch (Exception e) {
            function2.invoke(e);
            OpenIapError.ServiceUnavailable serviceUnavailable = e instanceof OpenIapError ? (OpenIapError) e : null;
            if (serviceUnavailable == null) {
                serviceUnavailable = new OpenIapError.ServiceUnavailable(e.getMessage());
            }
            awaitAuthoritativeStorefrontCountry$lambda$9$fail(continuationResumeGuardResumeGuard$default, function1, serviceUnavailable);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
