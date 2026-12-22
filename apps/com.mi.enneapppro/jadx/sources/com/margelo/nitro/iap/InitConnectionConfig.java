package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: InitConnectionConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/margelo/nitro/iap/InitConnectionConfig;", "", "alternativeBillingModeAndroid", "Lcom/margelo/nitro/iap/AlternativeBillingModeAndroid;", "billingChoiceScreenTypeAndroid", "Lcom/margelo/nitro/iap/BillingChoiceScreenTypeAndroid;", "enableBillingProgramAndroid", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "<init>", "(Lcom/margelo/nitro/iap/AlternativeBillingModeAndroid;Lcom/margelo/nitro/iap/BillingChoiceScreenTypeAndroid;Lcom/margelo/nitro/iap/BillingProgramAndroid;)V", "getAlternativeBillingModeAndroid", "()Lcom/margelo/nitro/iap/AlternativeBillingModeAndroid;", "getBillingChoiceScreenTypeAndroid", "()Lcom/margelo/nitro/iap/BillingChoiceScreenTypeAndroid;", "getEnableBillingProgramAndroid", "()Lcom/margelo/nitro/iap/BillingProgramAndroid;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InitConnectionConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AlternativeBillingModeAndroid alternativeBillingModeAndroid;
    private final BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid;
    private final BillingProgramAndroid enableBillingProgramAndroid;

    public static /* synthetic */ InitConnectionConfig copy$default(InitConnectionConfig initConnectionConfig, AlternativeBillingModeAndroid alternativeBillingModeAndroid, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, BillingProgramAndroid billingProgramAndroid, int i, Object obj) {
        if ((i & 1) != 0) {
            alternativeBillingModeAndroid = initConnectionConfig.alternativeBillingModeAndroid;
        }
        if ((i & 2) != 0) {
            billingChoiceScreenTypeAndroid = initConnectionConfig.billingChoiceScreenTypeAndroid;
        }
        if ((i & 4) != 0) {
            billingProgramAndroid = initConnectionConfig.enableBillingProgramAndroid;
        }
        return initConnectionConfig.copy(alternativeBillingModeAndroid, billingChoiceScreenTypeAndroid, billingProgramAndroid);
    }

    @JvmStatic
    private static final InitConnectionConfig fromCpp(AlternativeBillingModeAndroid alternativeBillingModeAndroid, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, BillingProgramAndroid billingProgramAndroid) {
        return INSTANCE.fromCpp(alternativeBillingModeAndroid, billingChoiceScreenTypeAndroid, billingProgramAndroid);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AlternativeBillingModeAndroid getAlternativeBillingModeAndroid() {
        return this.alternativeBillingModeAndroid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BillingChoiceScreenTypeAndroid getBillingChoiceScreenTypeAndroid() {
        return this.billingChoiceScreenTypeAndroid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BillingProgramAndroid getEnableBillingProgramAndroid() {
        return this.enableBillingProgramAndroid;
    }

    public final InitConnectionConfig copy(AlternativeBillingModeAndroid alternativeBillingModeAndroid, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, BillingProgramAndroid enableBillingProgramAndroid) {
        return new InitConnectionConfig(alternativeBillingModeAndroid, billingChoiceScreenTypeAndroid, enableBillingProgramAndroid);
    }

    public String toString() {
        return "InitConnectionConfig(alternativeBillingModeAndroid=" + this.alternativeBillingModeAndroid + ", billingChoiceScreenTypeAndroid=" + this.billingChoiceScreenTypeAndroid + ", enableBillingProgramAndroid=" + this.enableBillingProgramAndroid + ")";
    }

    public InitConnectionConfig(AlternativeBillingModeAndroid alternativeBillingModeAndroid, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, BillingProgramAndroid billingProgramAndroid) {
        this.alternativeBillingModeAndroid = alternativeBillingModeAndroid;
        this.billingChoiceScreenTypeAndroid = billingChoiceScreenTypeAndroid;
        this.enableBillingProgramAndroid = billingProgramAndroid;
    }

    public final AlternativeBillingModeAndroid getAlternativeBillingModeAndroid() {
        return this.alternativeBillingModeAndroid;
    }

    public final BillingChoiceScreenTypeAndroid getBillingChoiceScreenTypeAndroid() {
        return this.billingChoiceScreenTypeAndroid;
    }

    public final BillingProgramAndroid getEnableBillingProgramAndroid() {
        return this.enableBillingProgramAndroid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitConnectionConfig)) {
            return false;
        }
        InitConnectionConfig initConnectionConfig = (InitConnectionConfig) other;
        return Objects.deepEquals(this.alternativeBillingModeAndroid, initConnectionConfig.alternativeBillingModeAndroid) && Objects.deepEquals(this.billingChoiceScreenTypeAndroid, initConnectionConfig.billingChoiceScreenTypeAndroid) && Objects.deepEquals(this.enableBillingProgramAndroid, initConnectionConfig.enableBillingProgramAndroid);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.alternativeBillingModeAndroid, this.billingChoiceScreenTypeAndroid, this.enableBillingProgramAndroid});
    }

    /* JADX INFO: compiled from: InitConnectionConfig.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0003¨\u0006\f"}, d2 = {"Lcom/margelo/nitro/iap/InitConnectionConfig$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/InitConnectionConfig;", "alternativeBillingModeAndroid", "Lcom/margelo/nitro/iap/AlternativeBillingModeAndroid;", "billingChoiceScreenTypeAndroid", "Lcom/margelo/nitro/iap/BillingChoiceScreenTypeAndroid;", "enableBillingProgramAndroid", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final InitConnectionConfig fromCpp(AlternativeBillingModeAndroid alternativeBillingModeAndroid, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, BillingProgramAndroid enableBillingProgramAndroid) {
            return new InitConnectionConfig(alternativeBillingModeAndroid, billingChoiceScreenTypeAndroid, enableBillingProgramAndroid);
        }
    }
}
