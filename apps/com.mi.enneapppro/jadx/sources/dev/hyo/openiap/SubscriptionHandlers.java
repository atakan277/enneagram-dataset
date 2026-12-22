package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008e\u0002\u0012&\b\u0002\u0010\u0002\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006\u0012&\b\u0002\u0010\u0007\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\t\u0012&\b\u0002\u0010\n\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\f\u0012=\b\u0002\u0010\r\u001a7\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000ej\u0004\u0018\u0001`\u0014\u0012&\b\u0002\u0010\u0015\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0016\u0012&\b\u0002\u0010\u0017\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ,\u0010&\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ,\u0010'\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\tHÆ\u0003¢\u0006\u0002\u0010\u001dJ,\u0010(\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\fHÆ\u0003¢\u0006\u0002\u0010\u001dJC\u0010)\u001a7\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000ej\u0004\u0018\u0001`\u0014HÆ\u0003¢\u0006\u0002\u0010\"J,\u0010*\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0016HÆ\u0003¢\u0006\u0002\u0010\u001dJ,\u0010+\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0019HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0095\u0002\u0010,\u001a\u00020\u00002&\b\u0002\u0010\u0002\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u00062&\b\u0002\u0010\u0007\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\t2&\b\u0002\u0010\n\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\f2=\b\u0002\u0010\r\u001a7\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000ej\u0004\u0018\u0001`\u00142&\b\u0002\u0010\u0015\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u00162&\b\u0002\u0010\u0017\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0019HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\bHÖ\u0001R1\u0010\u0002\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR1\u0010\u0007\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\t¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR1\u0010\n\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b \u0010\u001dRH\u0010\r\u001a7\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000ej\u0004\u0018\u0001`\u0014¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R1\u0010\u0015\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0016¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b$\u0010\u001dR1\u0010\u0017\u001a \b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0019¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b%\u0010\u001d¨\u00064"}, d2 = {"Ldev/hyo/openiap/SubscriptionHandlers;", "", "developerProvidedBillingAndroid", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Ldev/hyo/openiap/DeveloperProvidedBillingDetailsAndroid;", "Ldev/hyo/openiap/SubscriptionDeveloperProvidedBillingAndroidHandler;", "promotedProductIOS", "", "Ldev/hyo/openiap/SubscriptionPromotedProductIOSHandler;", "purchaseError", "Ldev/hyo/openiap/PurchaseError;", "Ldev/hyo/openiap/SubscriptionPurchaseErrorHandler;", "purchaseUpdated", "Lkotlin/Function2;", "Ldev/hyo/openiap/PurchaseUpdatedListenerOptions;", "Lkotlin/ParameterName;", "name", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Ldev/hyo/openiap/Purchase;", "Ldev/hyo/openiap/SubscriptionPurchaseUpdatedHandler;", "subscriptionBillingIssue", "Ldev/hyo/openiap/SubscriptionSubscriptionBillingIssueHandler;", "userChoiceBillingAndroid", "Ldev/hyo/openiap/UserChoiceBillingDetails;", "Ldev/hyo/openiap/SubscriptionUserChoiceBillingAndroidHandler;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getDeveloperProvidedBillingAndroid", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "getPromotedProductIOS", "getPurchaseError", "getPurchaseUpdated", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getSubscriptionBillingIssue", "getUserChoiceBillingAndroid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ldev/hyo/openiap/SubscriptionHandlers;", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SubscriptionHandlers {
    public static final int $stable = 8;
    private final Function1<Continuation<? super DeveloperProvidedBillingDetailsAndroid>, Object> developerProvidedBillingAndroid;
    private final Function1<Continuation<? super String>, Object> promotedProductIOS;
    private final Function1<Continuation<? super PurchaseError>, Object> purchaseError;
    private final Function2<PurchaseUpdatedListenerOptions, Continuation<? super Purchase>, Object> purchaseUpdated;
    private final Function1<Continuation<? super Purchase>, Object> subscriptionBillingIssue;
    private final Function1<Continuation<? super UserChoiceBillingDetails>, Object> userChoiceBillingAndroid;

    public SubscriptionHandlers() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriptionHandlers copy$default(SubscriptionHandlers subscriptionHandlers, Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function1 function5, Function1 function6, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = subscriptionHandlers.developerProvidedBillingAndroid;
        }
        if ((i & 2) != 0) {
            function2 = subscriptionHandlers.promotedProductIOS;
        }
        Function1 function7 = function2;
        if ((i & 4) != 0) {
            function3 = subscriptionHandlers.purchaseError;
        }
        Function1 function8 = function3;
        if ((i & 8) != 0) {
            function4 = subscriptionHandlers.purchaseUpdated;
        }
        Function2 function9 = function4;
        if ((i & 16) != 0) {
            function5 = subscriptionHandlers.subscriptionBillingIssue;
        }
        Function1 function10 = function5;
        if ((i & 32) != 0) {
            function6 = subscriptionHandlers.userChoiceBillingAndroid;
        }
        return subscriptionHandlers.copy(function1, function7, function8, function9, function10, function6);
    }

    public final Function1<Continuation<? super DeveloperProvidedBillingDetailsAndroid>, Object> component1() {
        return this.developerProvidedBillingAndroid;
    }

    public final Function1<Continuation<? super String>, Object> component2() {
        return this.promotedProductIOS;
    }

    public final Function1<Continuation<? super PurchaseError>, Object> component3() {
        return this.purchaseError;
    }

    public final Function2<PurchaseUpdatedListenerOptions, Continuation<? super Purchase>, Object> component4() {
        return this.purchaseUpdated;
    }

    public final Function1<Continuation<? super Purchase>, Object> component5() {
        return this.subscriptionBillingIssue;
    }

    public final Function1<Continuation<? super UserChoiceBillingDetails>, Object> component6() {
        return this.userChoiceBillingAndroid;
    }

    public final SubscriptionHandlers copy(Function1<? super Continuation<? super DeveloperProvidedBillingDetailsAndroid>, ? extends Object> developerProvidedBillingAndroid, Function1<? super Continuation<? super String>, ? extends Object> promotedProductIOS, Function1<? super Continuation<? super PurchaseError>, ? extends Object> purchaseError, Function2<? super PurchaseUpdatedListenerOptions, ? super Continuation<? super Purchase>, ? extends Object> purchaseUpdated, Function1<? super Continuation<? super Purchase>, ? extends Object> subscriptionBillingIssue, Function1<? super Continuation<? super UserChoiceBillingDetails>, ? extends Object> userChoiceBillingAndroid) {
        return new SubscriptionHandlers(developerProvidedBillingAndroid, promotedProductIOS, purchaseError, purchaseUpdated, subscriptionBillingIssue, userChoiceBillingAndroid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionHandlers)) {
            return false;
        }
        SubscriptionHandlers subscriptionHandlers = (SubscriptionHandlers) other;
        return Intrinsics.areEqual(this.developerProvidedBillingAndroid, subscriptionHandlers.developerProvidedBillingAndroid) && Intrinsics.areEqual(this.promotedProductIOS, subscriptionHandlers.promotedProductIOS) && Intrinsics.areEqual(this.purchaseError, subscriptionHandlers.purchaseError) && Intrinsics.areEqual(this.purchaseUpdated, subscriptionHandlers.purchaseUpdated) && Intrinsics.areEqual(this.subscriptionBillingIssue, subscriptionHandlers.subscriptionBillingIssue) && Intrinsics.areEqual(this.userChoiceBillingAndroid, subscriptionHandlers.userChoiceBillingAndroid);
    }

    public int hashCode() {
        Function1<Continuation<? super DeveloperProvidedBillingDetailsAndroid>, Object> function1 = this.developerProvidedBillingAndroid;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<Continuation<? super String>, Object> function2 = this.promotedProductIOS;
        int iHashCode2 = (iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1<Continuation<? super PurchaseError>, Object> function3 = this.purchaseError;
        int iHashCode3 = (iHashCode2 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function2<PurchaseUpdatedListenerOptions, Continuation<? super Purchase>, Object> function4 = this.purchaseUpdated;
        int iHashCode4 = (iHashCode3 + (function4 == null ? 0 : function4.hashCode())) * 31;
        Function1<Continuation<? super Purchase>, Object> function5 = this.subscriptionBillingIssue;
        int iHashCode5 = (iHashCode4 + (function5 == null ? 0 : function5.hashCode())) * 31;
        Function1<Continuation<? super UserChoiceBillingDetails>, Object> function6 = this.userChoiceBillingAndroid;
        return iHashCode5 + (function6 != null ? function6.hashCode() : 0);
    }

    public String toString() {
        return "SubscriptionHandlers(developerProvidedBillingAndroid=" + this.developerProvidedBillingAndroid + ", promotedProductIOS=" + this.promotedProductIOS + ", purchaseError=" + this.purchaseError + ", purchaseUpdated=" + this.purchaseUpdated + ", subscriptionBillingIssue=" + this.subscriptionBillingIssue + ", userChoiceBillingAndroid=" + this.userChoiceBillingAndroid + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubscriptionHandlers(Function1<? super Continuation<? super DeveloperProvidedBillingDetailsAndroid>, ? extends Object> function1, Function1<? super Continuation<? super String>, ? extends Object> function2, Function1<? super Continuation<? super PurchaseError>, ? extends Object> function3, Function2<? super PurchaseUpdatedListenerOptions, ? super Continuation<? super Purchase>, ? extends Object> function4, Function1<? super Continuation<? super Purchase>, ? extends Object> function5, Function1<? super Continuation<? super UserChoiceBillingDetails>, ? extends Object> function6) {
        this.developerProvidedBillingAndroid = function1;
        this.promotedProductIOS = function2;
        this.purchaseError = function3;
        this.purchaseUpdated = function4;
        this.subscriptionBillingIssue = function5;
        this.userChoiceBillingAndroid = function6;
    }

    public /* synthetic */ SubscriptionHandlers(Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function1 function5, Function1 function6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1, (i & 2) != 0 ? null : function2, (i & 4) != 0 ? null : function3, (i & 8) != 0 ? null : function4, (i & 16) != 0 ? null : function5, (i & 32) != 0 ? null : function6);
    }

    public final Function1<Continuation<? super DeveloperProvidedBillingDetailsAndroid>, Object> getDeveloperProvidedBillingAndroid() {
        return this.developerProvidedBillingAndroid;
    }

    public final Function1<Continuation<? super String>, Object> getPromotedProductIOS() {
        return this.promotedProductIOS;
    }

    public final Function1<Continuation<? super PurchaseError>, Object> getPurchaseError() {
        return this.purchaseError;
    }

    public final Function2<PurchaseUpdatedListenerOptions, Continuation<? super Purchase>, Object> getPurchaseUpdated() {
        return this.purchaseUpdated;
    }

    public final Function1<Continuation<? super Purchase>, Object> getSubscriptionBillingIssue() {
        return this.subscriptionBillingIssue;
    }

    public final Function1<Continuation<? super UserChoiceBillingDetails>, Object> getUserChoiceBillingAndroid() {
        return this.userChoiceBillingAndroid;
    }
}
