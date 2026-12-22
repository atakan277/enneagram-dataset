package dev.hyo.openiap;

import com.android.billingclient.api.BillingResult;
import dev.hyo.openiap.utils.BillingResultConvertersKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenIapErrorExtensions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0000\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\nH\u0000¨\u0006\u000b"}, d2 = {"fromBillingResponseCode", "Ldev/hyo/openiap/OpenIapError;", "Ldev/hyo/openiap/OpenIapError$Companion;", "responseCode", "", "debugMessage", "", "subResponseCode", "Ldev/hyo/openiap/SubResponseCodeAndroid;", "toOpenIapError", "Lcom/android/billingclient/api/BillingResult;", "openiap_playRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OpenIapErrorExtensionsKt {
    public static /* synthetic */ OpenIapError fromBillingResponseCode$default(OpenIapError.Companion companion, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return fromBillingResponseCode(companion, i, str);
    }

    public static final OpenIapError fromBillingResponseCode(OpenIapError.Companion companion, int i, String str) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return fromBillingResponseCode(companion, i, str, null);
    }

    public static final OpenIapError fromBillingResponseCode(OpenIapError.Companion companion, int i, String str, SubResponseCodeAndroid subResponseCodeAndroid) {
        OpenIapError.ServiceTimeout serviceTimeout;
        Intrinsics.checkNotNullParameter(companion, "<this>");
        if (i == -3) {
            serviceTimeout = new OpenIapError.ServiceTimeout(str);
        } else if (i == -2) {
            serviceTimeout = new OpenIapError.FeatureNotSupported(str);
        } else if (i == -1) {
            serviceTimeout = new OpenIapError.ServiceDisconnected(str);
        } else if (i == 12) {
            serviceTimeout = new OpenIapError.NetworkFailure(str);
        } else {
            switch (i) {
                case 1:
                    serviceTimeout = new OpenIapError.UserCancelled(str);
                    break;
                case 2:
                    serviceTimeout = new OpenIapError.ServiceUnavailable(str);
                    break;
                case 3:
                    serviceTimeout = new OpenIapError.BillingUnavailable(str);
                    break;
                case 4:
                    serviceTimeout = new OpenIapError.ItemUnavailable(str);
                    break;
                case 5:
                    serviceTimeout = new OpenIapError.DeveloperError(str);
                    break;
                case 6:
                    serviceTimeout = new OpenIapError.BillingError(str);
                    break;
                case 7:
                    serviceTimeout = new OpenIapError.ItemAlreadyOwned(str);
                    break;
                case 8:
                    serviceTimeout = new OpenIapError.ItemNotOwned(str);
                    break;
                default:
                    serviceTimeout = new OpenIapError.UnknownError(str);
                    break;
            }
        }
        return serviceTimeout.withSubResponseCode$openiap_playRelease(subResponseCodeAndroid);
    }

    public static final OpenIapError toOpenIapError(BillingResult billingResult) {
        Intrinsics.checkNotNullParameter(billingResult, "<this>");
        return fromBillingResponseCode(OpenIapError.INSTANCE, billingResult.getResponseCode(), billingResult.getDebugMessage(), BillingResultConvertersKt.toOpenIapSubResponseCode(billingResult.getOnPurchasesUpdatedSubResponseCode()));
    }
}
