package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroBillingProgramInformationDialogParamsAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/margelo/nitro/iap/NitroBillingProgramInformationDialogParamsAndroid;", "", "billingProgram", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "externalTransactionToken", "", "<init>", "(Lcom/margelo/nitro/iap/BillingProgramAndroid;Ljava/lang/String;)V", "getBillingProgram", "()Lcom/margelo/nitro/iap/BillingProgramAndroid;", "getExternalTransactionToken", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroBillingProgramInformationDialogParamsAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BillingProgramAndroid billingProgram;
    private final String externalTransactionToken;

    public static /* synthetic */ NitroBillingProgramInformationDialogParamsAndroid copy$default(NitroBillingProgramInformationDialogParamsAndroid nitroBillingProgramInformationDialogParamsAndroid, BillingProgramAndroid billingProgramAndroid, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            billingProgramAndroid = nitroBillingProgramInformationDialogParamsAndroid.billingProgram;
        }
        if ((i & 2) != 0) {
            str = nitroBillingProgramInformationDialogParamsAndroid.externalTransactionToken;
        }
        return nitroBillingProgramInformationDialogParamsAndroid.copy(billingProgramAndroid, str);
    }

    @JvmStatic
    private static final NitroBillingProgramInformationDialogParamsAndroid fromCpp(BillingProgramAndroid billingProgramAndroid, String str) {
        return INSTANCE.fromCpp(billingProgramAndroid, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final NitroBillingProgramInformationDialogParamsAndroid copy(BillingProgramAndroid billingProgram, String externalTransactionToken) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        Intrinsics.checkNotNullParameter(externalTransactionToken, "externalTransactionToken");
        return new NitroBillingProgramInformationDialogParamsAndroid(billingProgram, externalTransactionToken);
    }

    public String toString() {
        return "NitroBillingProgramInformationDialogParamsAndroid(billingProgram=" + this.billingProgram + ", externalTransactionToken=" + this.externalTransactionToken + ")";
    }

    public NitroBillingProgramInformationDialogParamsAndroid(BillingProgramAndroid billingProgram, String externalTransactionToken) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        Intrinsics.checkNotNullParameter(externalTransactionToken, "externalTransactionToken");
        this.billingProgram = billingProgram;
        this.externalTransactionToken = externalTransactionToken;
    }

    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroBillingProgramInformationDialogParamsAndroid)) {
            return false;
        }
        NitroBillingProgramInformationDialogParamsAndroid nitroBillingProgramInformationDialogParamsAndroid = (NitroBillingProgramInformationDialogParamsAndroid) other;
        return Objects.deepEquals(this.billingProgram, nitroBillingProgramInformationDialogParamsAndroid.billingProgram) && Objects.deepEquals(this.externalTransactionToken, nitroBillingProgramInformationDialogParamsAndroid.externalTransactionToken);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.billingProgram, this.externalTransactionToken});
    }

    /* JADX INFO: compiled from: NitroBillingProgramInformationDialogParamsAndroid.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0003¨\u0006\n"}, d2 = {"Lcom/margelo/nitro/iap/NitroBillingProgramInformationDialogParamsAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroBillingProgramInformationDialogParamsAndroid;", "billingProgram", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "externalTransactionToken", "", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroBillingProgramInformationDialogParamsAndroid fromCpp(BillingProgramAndroid billingProgram, String externalTransactionToken) {
            return new NitroBillingProgramInformationDialogParamsAndroid(billingProgram, externalTransactionToken);
        }
    }
}
