package dev.hyo.openiap.utils;

import com.android.billingclient.api.BillingResult;
import dev.hyo.openiap.BillingResultAndroid;
import dev.hyo.openiap.SubResponseCodeAndroid;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BillingResultConverters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"toOpenIapSubResponseCode", "Ldev/hyo/openiap/SubResponseCodeAndroid;", "", "toOpenIapBillingResult", "Ldev/hyo/openiap/BillingResultAndroid;", "Lcom/android/billingclient/api/BillingResult;", "openiap_playRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BillingResultConvertersKt {
    public static final SubResponseCodeAndroid toOpenIapSubResponseCode(int i) {
        if (i == 0) {
            return SubResponseCodeAndroid.NoApplicableSubResponseCode;
        }
        if (i == 1) {
            return SubResponseCodeAndroid.PaymentDeclinedDueToInsufficientFunds;
        }
        if (i != 2) {
            return null;
        }
        return SubResponseCodeAndroid.UserIneligible;
    }

    public static final BillingResultAndroid toOpenIapBillingResult(BillingResult billingResult) {
        Intrinsics.checkNotNullParameter(billingResult, "<this>");
        return new BillingResultAndroid(billingResult.getDebugMessage(), billingResult.getResponseCode(), toOpenIapSubResponseCode(billingResult.getOnPurchasesUpdatedSubResponseCode()));
    }
}
