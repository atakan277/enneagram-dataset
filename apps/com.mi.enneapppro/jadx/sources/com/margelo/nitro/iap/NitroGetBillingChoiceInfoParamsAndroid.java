package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroGetBillingChoiceInfoParamsAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/margelo/nitro/iap/NitroGetBillingChoiceInfoParamsAndroid;", "", "billingProgram", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "playBillingChoiceImageLayout", "Lcom/margelo/nitro/iap/BillingChoiceImageLayoutAndroid;", "userLocale", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "<init>", "(Lcom/margelo/nitro/iap/BillingProgramAndroid;Lcom/margelo/nitro/iap/BillingChoiceImageLayoutAndroid;Lcom/margelo/nitro/iap/Variant_NullType_String;)V", "getBillingProgram", "()Lcom/margelo/nitro/iap/BillingProgramAndroid;", "getPlayBillingChoiceImageLayout", "()Lcom/margelo/nitro/iap/BillingChoiceImageLayoutAndroid;", "getUserLocale", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroGetBillingChoiceInfoParamsAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BillingProgramAndroid billingProgram;
    private final BillingChoiceImageLayoutAndroid playBillingChoiceImageLayout;
    private final Variant_NullType_String userLocale;

    public static /* synthetic */ NitroGetBillingChoiceInfoParamsAndroid copy$default(NitroGetBillingChoiceInfoParamsAndroid nitroGetBillingChoiceInfoParamsAndroid, BillingProgramAndroid billingProgramAndroid, BillingChoiceImageLayoutAndroid billingChoiceImageLayoutAndroid, Variant_NullType_String variant_NullType_String, int i, Object obj) {
        if ((i & 1) != 0) {
            billingProgramAndroid = nitroGetBillingChoiceInfoParamsAndroid.billingProgram;
        }
        if ((i & 2) != 0) {
            billingChoiceImageLayoutAndroid = nitroGetBillingChoiceInfoParamsAndroid.playBillingChoiceImageLayout;
        }
        if ((i & 4) != 0) {
            variant_NullType_String = nitroGetBillingChoiceInfoParamsAndroid.userLocale;
        }
        return nitroGetBillingChoiceInfoParamsAndroid.copy(billingProgramAndroid, billingChoiceImageLayoutAndroid, variant_NullType_String);
    }

    @JvmStatic
    private static final NitroGetBillingChoiceInfoParamsAndroid fromCpp(BillingProgramAndroid billingProgramAndroid, BillingChoiceImageLayoutAndroid billingChoiceImageLayoutAndroid, Variant_NullType_String variant_NullType_String) {
        return INSTANCE.fromCpp(billingProgramAndroid, billingChoiceImageLayoutAndroid, variant_NullType_String);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BillingChoiceImageLayoutAndroid getPlayBillingChoiceImageLayout() {
        return this.playBillingChoiceImageLayout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_String getUserLocale() {
        return this.userLocale;
    }

    public final NitroGetBillingChoiceInfoParamsAndroid copy(BillingProgramAndroid billingProgram, BillingChoiceImageLayoutAndroid playBillingChoiceImageLayout, Variant_NullType_String userLocale) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        Intrinsics.checkNotNullParameter(playBillingChoiceImageLayout, "playBillingChoiceImageLayout");
        return new NitroGetBillingChoiceInfoParamsAndroid(billingProgram, playBillingChoiceImageLayout, userLocale);
    }

    public String toString() {
        return "NitroGetBillingChoiceInfoParamsAndroid(billingProgram=" + this.billingProgram + ", playBillingChoiceImageLayout=" + this.playBillingChoiceImageLayout + ", userLocale=" + this.userLocale + ")";
    }

    public NitroGetBillingChoiceInfoParamsAndroid(BillingProgramAndroid billingProgram, BillingChoiceImageLayoutAndroid playBillingChoiceImageLayout, Variant_NullType_String variant_NullType_String) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        Intrinsics.checkNotNullParameter(playBillingChoiceImageLayout, "playBillingChoiceImageLayout");
        this.billingProgram = billingProgram;
        this.playBillingChoiceImageLayout = playBillingChoiceImageLayout;
        this.userLocale = variant_NullType_String;
    }

    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    public final BillingChoiceImageLayoutAndroid getPlayBillingChoiceImageLayout() {
        return this.playBillingChoiceImageLayout;
    }

    public final Variant_NullType_String getUserLocale() {
        return this.userLocale;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroGetBillingChoiceInfoParamsAndroid)) {
            return false;
        }
        NitroGetBillingChoiceInfoParamsAndroid nitroGetBillingChoiceInfoParamsAndroid = (NitroGetBillingChoiceInfoParamsAndroid) other;
        return Objects.deepEquals(this.billingProgram, nitroGetBillingChoiceInfoParamsAndroid.billingProgram) && Objects.deepEquals(this.playBillingChoiceImageLayout, nitroGetBillingChoiceInfoParamsAndroid.playBillingChoiceImageLayout) && Objects.deepEquals(this.userLocale, nitroGetBillingChoiceInfoParamsAndroid.userLocale);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.billingProgram, this.playBillingChoiceImageLayout, this.userLocale});
    }

    /* JADX INFO: compiled from: NitroGetBillingChoiceInfoParamsAndroid.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0003¨\u0006\f"}, d2 = {"Lcom/margelo/nitro/iap/NitroGetBillingChoiceInfoParamsAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroGetBillingChoiceInfoParamsAndroid;", "billingProgram", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "playBillingChoiceImageLayout", "Lcom/margelo/nitro/iap/BillingChoiceImageLayoutAndroid;", "userLocale", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroGetBillingChoiceInfoParamsAndroid fromCpp(BillingProgramAndroid billingProgram, BillingChoiceImageLayoutAndroid playBillingChoiceImageLayout, Variant_NullType_String userLocale) {
            return new NitroGetBillingChoiceInfoParamsAndroid(billingProgram, playBillingChoiceImageLayout, userLocale);
        }
    }
}
