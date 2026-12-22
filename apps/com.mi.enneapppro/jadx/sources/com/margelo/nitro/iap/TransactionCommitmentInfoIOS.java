package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransactionCommitmentInfoIOS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/margelo/nitro/iap/TransactionCommitmentInfoIOS;", "", "billingPeriodNumber", "", "commitmentExpiresDate", "commitmentPrice", "totalBillingPeriods", "<init>", "(DDDD)V", "getBillingPeriodNumber", "()D", "getCommitmentExpiresDate", "getCommitmentPrice", "getTotalBillingPeriods", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TransactionCommitmentInfoIOS {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double billingPeriodNumber;
    private final double commitmentExpiresDate;
    private final double commitmentPrice;
    private final double totalBillingPeriods;

    @JvmStatic
    private static final TransactionCommitmentInfoIOS fromCpp(double d, double d2, double d3, double d4) {
        return INSTANCE.fromCpp(d, d2, d3, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getBillingPeriodNumber() {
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
    public final double getTotalBillingPeriods() {
        return this.totalBillingPeriods;
    }

    public final TransactionCommitmentInfoIOS copy(double billingPeriodNumber, double commitmentExpiresDate, double commitmentPrice, double totalBillingPeriods) {
        return new TransactionCommitmentInfoIOS(billingPeriodNumber, commitmentExpiresDate, commitmentPrice, totalBillingPeriods);
    }

    public String toString() {
        return "TransactionCommitmentInfoIOS(billingPeriodNumber=" + this.billingPeriodNumber + ", commitmentExpiresDate=" + this.commitmentExpiresDate + ", commitmentPrice=" + this.commitmentPrice + ", totalBillingPeriods=" + this.totalBillingPeriods + ")";
    }

    public TransactionCommitmentInfoIOS(double d, double d2, double d3, double d4) {
        this.billingPeriodNumber = d;
        this.commitmentExpiresDate = d2;
        this.commitmentPrice = d3;
        this.totalBillingPeriods = d4;
    }

    public final double getBillingPeriodNumber() {
        return this.billingPeriodNumber;
    }

    public final double getCommitmentExpiresDate() {
        return this.commitmentExpiresDate;
    }

    public final double getCommitmentPrice() {
        return this.commitmentPrice;
    }

    public final double getTotalBillingPeriods() {
        return this.totalBillingPeriods;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionCommitmentInfoIOS)) {
            return false;
        }
        TransactionCommitmentInfoIOS transactionCommitmentInfoIOS = (TransactionCommitmentInfoIOS) other;
        return Objects.deepEquals(Double.valueOf(this.billingPeriodNumber), Double.valueOf(transactionCommitmentInfoIOS.billingPeriodNumber)) && Objects.deepEquals(Double.valueOf(this.commitmentExpiresDate), Double.valueOf(transactionCommitmentInfoIOS.commitmentExpiresDate)) && Objects.deepEquals(Double.valueOf(this.commitmentPrice), Double.valueOf(transactionCommitmentInfoIOS.commitmentPrice)) && Objects.deepEquals(Double.valueOf(this.totalBillingPeriods), Double.valueOf(transactionCommitmentInfoIOS.totalBillingPeriods));
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{Double.valueOf(this.billingPeriodNumber), Double.valueOf(this.commitmentExpiresDate), Double.valueOf(this.commitmentPrice), Double.valueOf(this.totalBillingPeriods)});
    }

    /* JADX INFO: compiled from: TransactionCommitmentInfoIOS.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0003¨\u0006\u000b"}, d2 = {"Lcom/margelo/nitro/iap/TransactionCommitmentInfoIOS$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/TransactionCommitmentInfoIOS;", "billingPeriodNumber", "", "commitmentExpiresDate", "commitmentPrice", "totalBillingPeriods", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final TransactionCommitmentInfoIOS fromCpp(double billingPeriodNumber, double commitmentExpiresDate, double commitmentPrice, double totalBillingPeriods) {
            return new TransactionCommitmentInfoIOS(billingPeriodNumber, commitmentExpiresDate, commitmentPrice, totalBillingPeriods);
        }
    }
}
