package dev.hyo.openiap;

import androidx.exifinterface.media.ExifInterface;
import com.android.billingclient.api.BillingClient;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\bJ,\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/AllProductQueryResults;", ExifInterface.GPS_DIRECTION_TRUE, "", "inApp", BillingClient.FeatureType.SUBSCRIPTIONS, "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getInApp", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getSubscriptions", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Object;)Ldev/hyo/openiap/AllProductQueryResults;", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AllProductQueryResults<T> {
    public static final int $stable = 0;
    private final T inApp;
    private final T subscriptions;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AllProductQueryResults copy$default(AllProductQueryResults allProductQueryResults, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = allProductQueryResults.inApp;
        }
        if ((i & 2) != 0) {
            obj2 = allProductQueryResults.subscriptions;
        }
        return allProductQueryResults.copy(obj, obj2);
    }

    public final T component1() {
        return this.inApp;
    }

    public final T component2() {
        return this.subscriptions;
    }

    public final AllProductQueryResults<T> copy(T inApp, T subscriptions) {
        return new AllProductQueryResults<>(inApp, subscriptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllProductQueryResults)) {
            return false;
        }
        AllProductQueryResults allProductQueryResults = (AllProductQueryResults) other;
        return Intrinsics.areEqual(this.inApp, allProductQueryResults.inApp) && Intrinsics.areEqual(this.subscriptions, allProductQueryResults.subscriptions);
    }

    public int hashCode() {
        T t = this.inApp;
        int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
        T t2 = this.subscriptions;
        return iHashCode + (t2 != null ? t2.hashCode() : 0);
    }

    public String toString() {
        return "AllProductQueryResults(inApp=" + this.inApp + ", subscriptions=" + this.subscriptions + ")";
    }

    public AllProductQueryResults(T t, T t2) {
        this.inApp = t;
        this.subscriptions = t2;
    }

    public final T getInApp() {
        return this.inApp;
    }

    public final T getSubscriptions() {
        return this.subscriptions;
    }
}
