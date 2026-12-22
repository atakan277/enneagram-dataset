package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroBillingProgramAvailabilityResultAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/margelo/nitro/iap/NitroBillingProgramAvailabilityResultAndroid;", "", "billingProgram", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "choiceScreenType", "Lcom/margelo/nitro/iap/BillingChoiceScreenTypeAndroid;", "isAvailable", "", "isExternalLinkAvailable", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "<init>", "(Lcom/margelo/nitro/iap/BillingProgramAndroid;Lcom/margelo/nitro/iap/BillingChoiceScreenTypeAndroid;ZLcom/margelo/nitro/iap/Variant_NullType_Boolean;)V", "getBillingProgram", "()Lcom/margelo/nitro/iap/BillingProgramAndroid;", "getChoiceScreenType", "()Lcom/margelo/nitro/iap/BillingChoiceScreenTypeAndroid;", "()Z", "()Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroBillingProgramAvailabilityResultAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BillingProgramAndroid billingProgram;
    private final BillingChoiceScreenTypeAndroid choiceScreenType;
    private final boolean isAvailable;
    private final Variant_NullType_Boolean isExternalLinkAvailable;

    public static /* synthetic */ NitroBillingProgramAvailabilityResultAndroid copy$default(NitroBillingProgramAvailabilityResultAndroid nitroBillingProgramAvailabilityResultAndroid, BillingProgramAndroid billingProgramAndroid, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, boolean z, Variant_NullType_Boolean variant_NullType_Boolean, int i, Object obj) {
        if ((i & 1) != 0) {
            billingProgramAndroid = nitroBillingProgramAvailabilityResultAndroid.billingProgram;
        }
        if ((i & 2) != 0) {
            billingChoiceScreenTypeAndroid = nitroBillingProgramAvailabilityResultAndroid.choiceScreenType;
        }
        if ((i & 4) != 0) {
            z = nitroBillingProgramAvailabilityResultAndroid.isAvailable;
        }
        if ((i & 8) != 0) {
            variant_NullType_Boolean = nitroBillingProgramAvailabilityResultAndroid.isExternalLinkAvailable;
        }
        return nitroBillingProgramAvailabilityResultAndroid.copy(billingProgramAndroid, billingChoiceScreenTypeAndroid, z, variant_NullType_Boolean);
    }

    @JvmStatic
    private static final NitroBillingProgramAvailabilityResultAndroid fromCpp(BillingProgramAndroid billingProgramAndroid, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, boolean z, Variant_NullType_Boolean variant_NullType_Boolean) {
        return INSTANCE.fromCpp(billingProgramAndroid, billingChoiceScreenTypeAndroid, z, variant_NullType_Boolean);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BillingChoiceScreenTypeAndroid getChoiceScreenType() {
        return this.choiceScreenType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Variant_NullType_Boolean getIsExternalLinkAvailable() {
        return this.isExternalLinkAvailable;
    }

    public final NitroBillingProgramAvailabilityResultAndroid copy(BillingProgramAndroid billingProgram, BillingChoiceScreenTypeAndroid choiceScreenType, boolean isAvailable, Variant_NullType_Boolean isExternalLinkAvailable) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        return new NitroBillingProgramAvailabilityResultAndroid(billingProgram, choiceScreenType, isAvailable, isExternalLinkAvailable);
    }

    public String toString() {
        return "NitroBillingProgramAvailabilityResultAndroid(billingProgram=" + this.billingProgram + ", choiceScreenType=" + this.choiceScreenType + ", isAvailable=" + this.isAvailable + ", isExternalLinkAvailable=" + this.isExternalLinkAvailable + ")";
    }

    public NitroBillingProgramAvailabilityResultAndroid(BillingProgramAndroid billingProgram, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, boolean z, Variant_NullType_Boolean variant_NullType_Boolean) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        this.billingProgram = billingProgram;
        this.choiceScreenType = billingChoiceScreenTypeAndroid;
        this.isAvailable = z;
        this.isExternalLinkAvailable = variant_NullType_Boolean;
    }

    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    public final BillingChoiceScreenTypeAndroid getChoiceScreenType() {
        return this.choiceScreenType;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final Variant_NullType_Boolean isExternalLinkAvailable() {
        return this.isExternalLinkAvailable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroBillingProgramAvailabilityResultAndroid)) {
            return false;
        }
        NitroBillingProgramAvailabilityResultAndroid nitroBillingProgramAvailabilityResultAndroid = (NitroBillingProgramAvailabilityResultAndroid) other;
        return Objects.deepEquals(this.billingProgram, nitroBillingProgramAvailabilityResultAndroid.billingProgram) && Objects.deepEquals(this.choiceScreenType, nitroBillingProgramAvailabilityResultAndroid.choiceScreenType) && Objects.deepEquals(Boolean.valueOf(this.isAvailable), Boolean.valueOf(nitroBillingProgramAvailabilityResultAndroid.isAvailable)) && Objects.deepEquals(this.isExternalLinkAvailable, nitroBillingProgramAvailabilityResultAndroid.isExternalLinkAvailable);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.billingProgram, this.choiceScreenType, Boolean.valueOf(this.isAvailable), this.isExternalLinkAvailable});
    }

    /* JADX INFO: compiled from: NitroBillingProgramAvailabilityResultAndroid.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0003¨\u0006\u000e"}, d2 = {"Lcom/margelo/nitro/iap/NitroBillingProgramAvailabilityResultAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroBillingProgramAvailabilityResultAndroid;", "billingProgram", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "choiceScreenType", "Lcom/margelo/nitro/iap/BillingChoiceScreenTypeAndroid;", "isAvailable", "", "isExternalLinkAvailable", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroBillingProgramAvailabilityResultAndroid fromCpp(BillingProgramAndroid billingProgram, BillingChoiceScreenTypeAndroid choiceScreenType, boolean isAvailable, Variant_NullType_Boolean isExternalLinkAvailable) {
            return new NitroBillingProgramAvailabilityResultAndroid(billingProgram, choiceScreenType, isAvailable, isExternalLinkAvailable);
        }
    }
}
