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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Ldev/hyo/openiap/BillingProgramInformationDialogParamsAndroid;", "", "billingProgram", "Ldev/hyo/openiap/BillingProgramAndroid;", "externalTransactionToken", "", "<init>", "(Ldev/hyo/openiap/BillingProgramAndroid;Ljava/lang/String;)V", "getBillingProgram", "()Ldev/hyo/openiap/BillingProgramAndroid;", "getExternalTransactionToken", "()Ljava/lang/String;", "toJson", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BillingProgramInformationDialogParamsAndroid {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BillingProgramAndroid billingProgram;
    private final String externalTransactionToken;

    public static /* synthetic */ BillingProgramInformationDialogParamsAndroid copy$default(BillingProgramInformationDialogParamsAndroid billingProgramInformationDialogParamsAndroid, BillingProgramAndroid billingProgramAndroid, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            billingProgramAndroid = billingProgramInformationDialogParamsAndroid.billingProgram;
        }
        if ((i & 2) != 0) {
            str = billingProgramInformationDialogParamsAndroid.externalTransactionToken;
        }
        return billingProgramInformationDialogParamsAndroid.copy(billingProgramAndroid, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final BillingProgramInformationDialogParamsAndroid copy(BillingProgramAndroid billingProgram, String externalTransactionToken) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        Intrinsics.checkNotNullParameter(externalTransactionToken, "externalTransactionToken");
        return new BillingProgramInformationDialogParamsAndroid(billingProgram, externalTransactionToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillingProgramInformationDialogParamsAndroid)) {
            return false;
        }
        BillingProgramInformationDialogParamsAndroid billingProgramInformationDialogParamsAndroid = (BillingProgramInformationDialogParamsAndroid) other;
        return this.billingProgram == billingProgramInformationDialogParamsAndroid.billingProgram && Intrinsics.areEqual(this.externalTransactionToken, billingProgramInformationDialogParamsAndroid.externalTransactionToken);
    }

    public int hashCode() {
        return (this.billingProgram.hashCode() * 31) + this.externalTransactionToken.hashCode();
    }

    public String toString() {
        return "BillingProgramInformationDialogParamsAndroid(billingProgram=" + this.billingProgram + ", externalTransactionToken=" + this.externalTransactionToken + ")";
    }

    public BillingProgramInformationDialogParamsAndroid(BillingProgramAndroid billingProgram, String externalTransactionToken) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        Intrinsics.checkNotNullParameter(externalTransactionToken, "externalTransactionToken");
        this.billingProgram = billingProgram;
        this.externalTransactionToken = externalTransactionToken;
    }

    public /* synthetic */ BillingProgramInformationDialogParamsAndroid(BillingProgramAndroid billingProgramAndroid, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? BillingProgramAndroid.BillingChoice : billingProgramAndroid, str);
    }

    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/BillingProgramInformationDialogParamsAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/BillingProgramInformationDialogParamsAndroid;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BillingProgramInformationDialogParamsAndroid fromJson(Map<String, ? extends Object> json) {
            BillingProgramAndroid billingProgramAndroidFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("billingProgram");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || (billingProgramAndroidFromJson = BillingProgramAndroid.INSTANCE.fromJson(str)) == null) {
                billingProgramAndroidFromJson = BillingProgramAndroid.BillingChoice;
            }
            Object obj2 = json.get("externalTransactionToken");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null) {
                return null;
            }
            return new BillingProgramInformationDialogParamsAndroid(billingProgramAndroidFromJson, str2);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("billingProgram", this.billingProgram.toJson()), TuplesKt.to("externalTransactionToken", this.externalTransactionToken));
    }
}
