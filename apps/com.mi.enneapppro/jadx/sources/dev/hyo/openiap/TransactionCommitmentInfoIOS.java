package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001e"}, d2 = {"Ldev/hyo/openiap/TransactionCommitmentInfoIOS;", "", "billingPeriodNumber", "", "commitmentExpiresDate", "", "commitmentPrice", "totalBillingPeriods", "<init>", "(IDDI)V", "getBillingPeriodNumber", "()I", "getCommitmentExpiresDate", "()D", "getCommitmentPrice", "getTotalBillingPeriods", "toJson", "", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TransactionCommitmentInfoIOS {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int billingPeriodNumber;
    private final double commitmentExpiresDate;
    private final double commitmentPrice;
    private final int totalBillingPeriods;

    public static /* synthetic */ TransactionCommitmentInfoIOS copy$default(TransactionCommitmentInfoIOS transactionCommitmentInfoIOS, int i, double d, double d2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = transactionCommitmentInfoIOS.billingPeriodNumber;
        }
        if ((i3 & 2) != 0) {
            d = transactionCommitmentInfoIOS.commitmentExpiresDate;
        }
        double d3 = d;
        if ((i3 & 4) != 0) {
            d2 = transactionCommitmentInfoIOS.commitmentPrice;
        }
        double d4 = d2;
        if ((i3 & 8) != 0) {
            i2 = transactionCommitmentInfoIOS.totalBillingPeriods;
        }
        return transactionCommitmentInfoIOS.copy(i, d3, d4, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBillingPeriodNumber() {
        return this.billingPeriodNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getCommitmentExpiresDate() {
        return this.commitmentExpiresDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getCommitmentPrice() {
        return this.commitmentPrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotalBillingPeriods() {
        return this.totalBillingPeriods;
    }

    public final TransactionCommitmentInfoIOS copy(int billingPeriodNumber, double commitmentExpiresDate, double commitmentPrice, int totalBillingPeriods) {
        return new TransactionCommitmentInfoIOS(billingPeriodNumber, commitmentExpiresDate, commitmentPrice, totalBillingPeriods);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionCommitmentInfoIOS)) {
            return false;
        }
        TransactionCommitmentInfoIOS transactionCommitmentInfoIOS = (TransactionCommitmentInfoIOS) other;
        return this.billingPeriodNumber == transactionCommitmentInfoIOS.billingPeriodNumber && Double.compare(this.commitmentExpiresDate, transactionCommitmentInfoIOS.commitmentExpiresDate) == 0 && Double.compare(this.commitmentPrice, transactionCommitmentInfoIOS.commitmentPrice) == 0 && this.totalBillingPeriods == transactionCommitmentInfoIOS.totalBillingPeriods;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.billingPeriodNumber) * 31) + Double.hashCode(this.commitmentExpiresDate)) * 31) + Double.hashCode(this.commitmentPrice)) * 31) + Integer.hashCode(this.totalBillingPeriods);
    }

    public String toString() {
        return "TransactionCommitmentInfoIOS(billingPeriodNumber=" + this.billingPeriodNumber + ", commitmentExpiresDate=" + this.commitmentExpiresDate + ", commitmentPrice=" + this.commitmentPrice + ", totalBillingPeriods=" + this.totalBillingPeriods + ")";
    }

    public TransactionCommitmentInfoIOS(int i, double d, double d2, int i2) {
        this.billingPeriodNumber = i;
        this.commitmentExpiresDate = d;
        this.commitmentPrice = d2;
        this.totalBillingPeriods = i2;
    }

    public final int getBillingPeriodNumber() {
        return this.billingPeriodNumber;
    }

    public final double getCommitmentExpiresDate() {
        return this.commitmentExpiresDate;
    }

    public final double getCommitmentPrice() {
        return this.commitmentPrice;
    }

    public final int getTotalBillingPeriods() {
        return this.totalBillingPeriods;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/TransactionCommitmentInfoIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/TransactionCommitmentInfoIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TransactionCommitmentInfoIOS fromJson(Map<String, ? extends Object> json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("billingPeriodNumber");
            Number number = obj instanceof Number ? (Number) obj : null;
            int iIntValue = number != null ? number.intValue() : 0;
            Object obj2 = json.get("commitmentExpiresDate");
            Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
            double dDoubleValue = number2 != null ? number2.doubleValue() : 0.0d;
            Object obj3 = json.get("commitmentPrice");
            Number number3 = obj3 instanceof Number ? (Number) obj3 : null;
            double dDoubleValue2 = number3 != null ? number3.doubleValue() : 0.0d;
            Object obj4 = json.get("totalBillingPeriods");
            Number number4 = obj4 instanceof Number ? (Number) obj4 : null;
            return new TransactionCommitmentInfoIOS(iIntValue, dDoubleValue, dDoubleValue2, number4 != null ? number4.intValue() : 0);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("__typename", "TransactionCommitmentInfoIOS"), TuplesKt.to("billingPeriodNumber", Integer.valueOf(this.billingPeriodNumber)), TuplesKt.to("commitmentExpiresDate", Double.valueOf(this.commitmentExpiresDate)), TuplesKt.to("commitmentPrice", Double.valueOf(this.commitmentPrice)), TuplesKt.to("totalBillingPeriods", Integer.valueOf(this.totalBillingPeriods)));
    }
}
