package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroLaunchExternalLinkParamsAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J=\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\t\u0010#\u001a\u00020\u000bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/margelo/nitro/iap/NitroLaunchExternalLinkParamsAndroid;", "", "billingProgram", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "externalTransactionToken", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "launchMode", "Lcom/margelo/nitro/iap/ExternalLinkLaunchModeAndroid;", "linkType", "Lcom/margelo/nitro/iap/ExternalLinkTypeAndroid;", "linkUri", "", "<init>", "(Lcom/margelo/nitro/iap/BillingProgramAndroid;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/ExternalLinkLaunchModeAndroid;Lcom/margelo/nitro/iap/ExternalLinkTypeAndroid;Ljava/lang/String;)V", "getBillingProgram", "()Lcom/margelo/nitro/iap/BillingProgramAndroid;", "getExternalTransactionToken", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getLaunchMode", "()Lcom/margelo/nitro/iap/ExternalLinkLaunchModeAndroid;", "getLinkType", "()Lcom/margelo/nitro/iap/ExternalLinkTypeAndroid;", "getLinkUri", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroLaunchExternalLinkParamsAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BillingProgramAndroid billingProgram;
    private final Variant_NullType_String externalTransactionToken;
    private final ExternalLinkLaunchModeAndroid launchMode;
    private final ExternalLinkTypeAndroid linkType;
    private final String linkUri;

    public static /* synthetic */ NitroLaunchExternalLinkParamsAndroid copy$default(NitroLaunchExternalLinkParamsAndroid nitroLaunchExternalLinkParamsAndroid, BillingProgramAndroid billingProgramAndroid, Variant_NullType_String variant_NullType_String, ExternalLinkLaunchModeAndroid externalLinkLaunchModeAndroid, ExternalLinkTypeAndroid externalLinkTypeAndroid, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            billingProgramAndroid = nitroLaunchExternalLinkParamsAndroid.billingProgram;
        }
        if ((i & 2) != 0) {
            variant_NullType_String = nitroLaunchExternalLinkParamsAndroid.externalTransactionToken;
        }
        Variant_NullType_String variant_NullType_String2 = variant_NullType_String;
        if ((i & 4) != 0) {
            externalLinkLaunchModeAndroid = nitroLaunchExternalLinkParamsAndroid.launchMode;
        }
        ExternalLinkLaunchModeAndroid externalLinkLaunchModeAndroid2 = externalLinkLaunchModeAndroid;
        if ((i & 8) != 0) {
            externalLinkTypeAndroid = nitroLaunchExternalLinkParamsAndroid.linkType;
        }
        ExternalLinkTypeAndroid externalLinkTypeAndroid2 = externalLinkTypeAndroid;
        if ((i & 16) != 0) {
            str = nitroLaunchExternalLinkParamsAndroid.linkUri;
        }
        return nitroLaunchExternalLinkParamsAndroid.copy(billingProgramAndroid, variant_NullType_String2, externalLinkLaunchModeAndroid2, externalLinkTypeAndroid2, str);
    }

    @JvmStatic
    private static final NitroLaunchExternalLinkParamsAndroid fromCpp(BillingProgramAndroid billingProgramAndroid, Variant_NullType_String variant_NullType_String, ExternalLinkLaunchModeAndroid externalLinkLaunchModeAndroid, ExternalLinkTypeAndroid externalLinkTypeAndroid, String str) {
        return INSTANCE.fromCpp(billingProgramAndroid, variant_NullType_String, externalLinkLaunchModeAndroid, externalLinkTypeAndroid, str);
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
    public final ExternalLinkLaunchModeAndroid getLaunchMode() {
        return this.launchMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ExternalLinkTypeAndroid getLinkType() {
        return this.linkType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLinkUri() {
        return this.linkUri;
    }

    public final NitroLaunchExternalLinkParamsAndroid copy(BillingProgramAndroid billingProgram, Variant_NullType_String externalTransactionToken, ExternalLinkLaunchModeAndroid launchMode, ExternalLinkTypeAndroid linkType, String linkUri) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        Intrinsics.checkNotNullParameter(linkUri, "linkUri");
        return new NitroLaunchExternalLinkParamsAndroid(billingProgram, externalTransactionToken, launchMode, linkType, linkUri);
    }

    public String toString() {
        return "NitroLaunchExternalLinkParamsAndroid(billingProgram=" + this.billingProgram + ", externalTransactionToken=" + this.externalTransactionToken + ", launchMode=" + this.launchMode + ", linkType=" + this.linkType + ", linkUri=" + this.linkUri + ")";
    }

    public NitroLaunchExternalLinkParamsAndroid(BillingProgramAndroid billingProgram, Variant_NullType_String variant_NullType_String, ExternalLinkLaunchModeAndroid launchMode, ExternalLinkTypeAndroid linkType, String linkUri) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        Intrinsics.checkNotNullParameter(linkUri, "linkUri");
        this.billingProgram = billingProgram;
        this.externalTransactionToken = variant_NullType_String;
        this.launchMode = launchMode;
        this.linkType = linkType;
        this.linkUri = linkUri;
    }

    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    public final Variant_NullType_String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final ExternalLinkLaunchModeAndroid getLaunchMode() {
        return this.launchMode;
    }

    public final ExternalLinkTypeAndroid getLinkType() {
        return this.linkType;
    }

    public final String getLinkUri() {
        return this.linkUri;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroLaunchExternalLinkParamsAndroid)) {
            return false;
        }
        NitroLaunchExternalLinkParamsAndroid nitroLaunchExternalLinkParamsAndroid = (NitroLaunchExternalLinkParamsAndroid) other;
        return Objects.deepEquals(this.billingProgram, nitroLaunchExternalLinkParamsAndroid.billingProgram) && Objects.deepEquals(this.externalTransactionToken, nitroLaunchExternalLinkParamsAndroid.externalTransactionToken) && Objects.deepEquals(this.launchMode, nitroLaunchExternalLinkParamsAndroid.launchMode) && Objects.deepEquals(this.linkType, nitroLaunchExternalLinkParamsAndroid.linkType) && Objects.deepEquals(this.linkUri, nitroLaunchExternalLinkParamsAndroid.linkUri);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.billingProgram, this.externalTransactionToken, this.launchMode, this.linkType, this.linkUri});
    }

    /* JADX INFO: compiled from: NitroLaunchExternalLinkParamsAndroid.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¨\u0006\u0010"}, d2 = {"Lcom/margelo/nitro/iap/NitroLaunchExternalLinkParamsAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroLaunchExternalLinkParamsAndroid;", "billingProgram", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "externalTransactionToken", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "launchMode", "Lcom/margelo/nitro/iap/ExternalLinkLaunchModeAndroid;", "linkType", "Lcom/margelo/nitro/iap/ExternalLinkTypeAndroid;", "linkUri", "", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroLaunchExternalLinkParamsAndroid fromCpp(BillingProgramAndroid billingProgram, Variant_NullType_String externalTransactionToken, ExternalLinkLaunchModeAndroid launchMode, ExternalLinkTypeAndroid linkType, String linkUri) {
            return new NitroLaunchExternalLinkParamsAndroid(billingProgram, externalTransactionToken, launchMode, linkType, linkUri);
        }
    }
}
