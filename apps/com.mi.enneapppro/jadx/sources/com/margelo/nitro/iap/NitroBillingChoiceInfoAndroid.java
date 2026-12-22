package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroBillingChoiceInfoAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/margelo/nitro/iap/NitroBillingChoiceInfoAndroid;", "", "playBillingChoiceImageUrl", "", "playBillingLoyaltyInfo", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "<init>", "(Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;)V", "getPlayBillingChoiceImageUrl", "()Ljava/lang/String;", "getPlayBillingLoyaltyInfo", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroBillingChoiceInfoAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String playBillingChoiceImageUrl;
    private final Variant_NullType_String playBillingLoyaltyInfo;

    public static /* synthetic */ NitroBillingChoiceInfoAndroid copy$default(NitroBillingChoiceInfoAndroid nitroBillingChoiceInfoAndroid, String str, Variant_NullType_String variant_NullType_String, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nitroBillingChoiceInfoAndroid.playBillingChoiceImageUrl;
        }
        if ((i & 2) != 0) {
            variant_NullType_String = nitroBillingChoiceInfoAndroid.playBillingLoyaltyInfo;
        }
        return nitroBillingChoiceInfoAndroid.copy(str, variant_NullType_String);
    }

    @JvmStatic
    private static final NitroBillingChoiceInfoAndroid fromCpp(String str, Variant_NullType_String variant_NullType_String) {
        return INSTANCE.fromCpp(str, variant_NullType_String);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlayBillingChoiceImageUrl() {
        return this.playBillingChoiceImageUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getPlayBillingLoyaltyInfo() {
        return this.playBillingLoyaltyInfo;
    }

    public final NitroBillingChoiceInfoAndroid copy(String playBillingChoiceImageUrl, Variant_NullType_String playBillingLoyaltyInfo) {
        Intrinsics.checkNotNullParameter(playBillingChoiceImageUrl, "playBillingChoiceImageUrl");
        return new NitroBillingChoiceInfoAndroid(playBillingChoiceImageUrl, playBillingLoyaltyInfo);
    }

    public String toString() {
        return "NitroBillingChoiceInfoAndroid(playBillingChoiceImageUrl=" + this.playBillingChoiceImageUrl + ", playBillingLoyaltyInfo=" + this.playBillingLoyaltyInfo + ")";
    }

    public NitroBillingChoiceInfoAndroid(String playBillingChoiceImageUrl, Variant_NullType_String variant_NullType_String) {
        Intrinsics.checkNotNullParameter(playBillingChoiceImageUrl, "playBillingChoiceImageUrl");
        this.playBillingChoiceImageUrl = playBillingChoiceImageUrl;
        this.playBillingLoyaltyInfo = variant_NullType_String;
    }

    public final String getPlayBillingChoiceImageUrl() {
        return this.playBillingChoiceImageUrl;
    }

    public final Variant_NullType_String getPlayBillingLoyaltyInfo() {
        return this.playBillingLoyaltyInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroBillingChoiceInfoAndroid)) {
            return false;
        }
        NitroBillingChoiceInfoAndroid nitroBillingChoiceInfoAndroid = (NitroBillingChoiceInfoAndroid) other;
        return Objects.deepEquals(this.playBillingChoiceImageUrl, nitroBillingChoiceInfoAndroid.playBillingChoiceImageUrl) && Objects.deepEquals(this.playBillingLoyaltyInfo, nitroBillingChoiceInfoAndroid.playBillingLoyaltyInfo);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.playBillingChoiceImageUrl, this.playBillingLoyaltyInfo});
    }

    /* JADX INFO: compiled from: NitroBillingChoiceInfoAndroid.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0003¨\u0006\n"}, d2 = {"Lcom/margelo/nitro/iap/NitroBillingChoiceInfoAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroBillingChoiceInfoAndroid;", "playBillingChoiceImageUrl", "", "playBillingLoyaltyInfo", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroBillingChoiceInfoAndroid fromCpp(String playBillingChoiceImageUrl, Variant_NullType_String playBillingLoyaltyInfo) {
            return new NitroBillingChoiceInfoAndroid(playBillingChoiceImageUrl, playBillingLoyaltyInfo);
        }
    }
}
