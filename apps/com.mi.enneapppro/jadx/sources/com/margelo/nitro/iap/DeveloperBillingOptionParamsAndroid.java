package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeveloperBillingOptionParamsAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/margelo/nitro/iap/DeveloperBillingOptionParamsAndroid;", "", "billingProgram", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "externalTransactionToken", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "launchMode", "Lcom/margelo/nitro/iap/DeveloperBillingLaunchModeAndroid;", "linkUri", "<init>", "(Lcom/margelo/nitro/iap/BillingProgramAndroid;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/DeveloperBillingLaunchModeAndroid;Lcom/margelo/nitro/iap/Variant_NullType_String;)V", "getBillingProgram", "()Lcom/margelo/nitro/iap/BillingProgramAndroid;", "getExternalTransactionToken", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getLaunchMode", "()Lcom/margelo/nitro/iap/DeveloperBillingLaunchModeAndroid;", "getLinkUri", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeveloperBillingOptionParamsAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BillingProgramAndroid billingProgram;
    private final Variant_NullType_String externalTransactionToken;
    private final DeveloperBillingLaunchModeAndroid launchMode;
    private final Variant_NullType_String linkUri;

    public static /* synthetic */ DeveloperBillingOptionParamsAndroid copy$default(DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroid, BillingProgramAndroid billingProgramAndroid, Variant_NullType_String variant_NullType_String, DeveloperBillingLaunchModeAndroid developerBillingLaunchModeAndroid, Variant_NullType_String variant_NullType_String2, int i, Object obj) {
        if ((i & 1) != 0) {
            billingProgramAndroid = developerBillingOptionParamsAndroid.billingProgram;
        }
        if ((i & 2) != 0) {
            variant_NullType_String = developerBillingOptionParamsAndroid.externalTransactionToken;
        }
        if ((i & 4) != 0) {
            developerBillingLaunchModeAndroid = developerBillingOptionParamsAndroid.launchMode;
        }
        if ((i & 8) != 0) {
            variant_NullType_String2 = developerBillingOptionParamsAndroid.linkUri;
        }
        return developerBillingOptionParamsAndroid.copy(billingProgramAndroid, variant_NullType_String, developerBillingLaunchModeAndroid, variant_NullType_String2);
    }

    @JvmStatic
    private static final DeveloperBillingOptionParamsAndroid fromCpp(BillingProgramAndroid billingProgramAndroid, Variant_NullType_String variant_NullType_String, DeveloperBillingLaunchModeAndroid developerBillingLaunchModeAndroid, Variant_NullType_String variant_NullType_String2) {
        return INSTANCE.fromCpp(billingProgramAndroid, variant_NullType_String, developerBillingLaunchModeAndroid, variant_NullType_String2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeveloperBillingLaunchModeAndroid getLaunchMode() {
        return this.launchMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Variant_NullType_String getLinkUri() {
        return this.linkUri;
    }

    public final DeveloperBillingOptionParamsAndroid copy(BillingProgramAndroid billingProgram, Variant_NullType_String externalTransactionToken, DeveloperBillingLaunchModeAndroid launchMode, Variant_NullType_String linkUri) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        return new DeveloperBillingOptionParamsAndroid(billingProgram, externalTransactionToken, launchMode, linkUri);
    }

    public String toString() {
        return "DeveloperBillingOptionParamsAndroid(billingProgram=" + this.billingProgram + ", externalTransactionToken=" + this.externalTransactionToken + ", launchMode=" + this.launchMode + ", linkUri=" + this.linkUri + ")";
    }

    public DeveloperBillingOptionParamsAndroid(BillingProgramAndroid billingProgram, Variant_NullType_String variant_NullType_String, DeveloperBillingLaunchModeAndroid developerBillingLaunchModeAndroid, Variant_NullType_String variant_NullType_String2) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        this.billingProgram = billingProgram;
        this.externalTransactionToken = variant_NullType_String;
        this.launchMode = developerBillingLaunchModeAndroid;
        this.linkUri = variant_NullType_String2;
    }

    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    public final Variant_NullType_String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final DeveloperBillingLaunchModeAndroid getLaunchMode() {
        return this.launchMode;
    }

    public final Variant_NullType_String getLinkUri() {
        return this.linkUri;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeveloperBillingOptionParamsAndroid)) {
            return false;
        }
        DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroid = (DeveloperBillingOptionParamsAndroid) other;
        return Objects.deepEquals(this.billingProgram, developerBillingOptionParamsAndroid.billingProgram) && Objects.deepEquals(this.externalTransactionToken, developerBillingOptionParamsAndroid.externalTransactionToken) && Objects.deepEquals(this.launchMode, developerBillingOptionParamsAndroid.launchMode) && Objects.deepEquals(this.linkUri, developerBillingOptionParamsAndroid.linkUri);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.billingProgram, this.externalTransactionToken, this.launchMode, this.linkUri});
    }

    /* JADX INFO: compiled from: DeveloperBillingOptionParamsAndroid.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0003¨\u0006\r"}, d2 = {"Lcom/margelo/nitro/iap/DeveloperBillingOptionParamsAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/DeveloperBillingOptionParamsAndroid;", "billingProgram", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "externalTransactionToken", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "launchMode", "Lcom/margelo/nitro/iap/DeveloperBillingLaunchModeAndroid;", "linkUri", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final DeveloperBillingOptionParamsAndroid fromCpp(BillingProgramAndroid billingProgram, Variant_NullType_String externalTransactionToken, DeveloperBillingLaunchModeAndroid launchMode, Variant_NullType_String linkUri) {
            return new DeveloperBillingOptionParamsAndroid(billingProgram, externalTransactionToken, launchMode, linkUri);
        }
    }
}
