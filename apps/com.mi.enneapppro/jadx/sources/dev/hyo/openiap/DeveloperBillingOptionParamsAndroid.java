package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006 "}, d2 = {"Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;", "", "billingProgram", "Ldev/hyo/openiap/BillingProgramAndroid;", "externalTransactionToken", "", "launchMode", "Ldev/hyo/openiap/DeveloperBillingLaunchModeAndroid;", "linkUri", "<init>", "(Ldev/hyo/openiap/BillingProgramAndroid;Ljava/lang/String;Ldev/hyo/openiap/DeveloperBillingLaunchModeAndroid;Ljava/lang/String;)V", "getBillingProgram", "()Ldev/hyo/openiap/BillingProgramAndroid;", "getExternalTransactionToken", "()Ljava/lang/String;", "getLaunchMode", "()Ldev/hyo/openiap/DeveloperBillingLaunchModeAndroid;", "getLinkUri", "toJson", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeveloperBillingOptionParamsAndroid {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BillingProgramAndroid billingProgram;
    private final String externalTransactionToken;
    private final DeveloperBillingLaunchModeAndroid launchMode;
    private final String linkUri;

    public static /* synthetic */ DeveloperBillingOptionParamsAndroid copy$default(DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroid, BillingProgramAndroid billingProgramAndroid, String str, DeveloperBillingLaunchModeAndroid developerBillingLaunchModeAndroid, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            billingProgramAndroid = developerBillingOptionParamsAndroid.billingProgram;
        }
        if ((i & 2) != 0) {
            str = developerBillingOptionParamsAndroid.externalTransactionToken;
        }
        if ((i & 4) != 0) {
            developerBillingLaunchModeAndroid = developerBillingOptionParamsAndroid.launchMode;
        }
        if ((i & 8) != 0) {
            str2 = developerBillingOptionParamsAndroid.linkUri;
        }
        return developerBillingOptionParamsAndroid.copy(billingProgramAndroid, str, developerBillingLaunchModeAndroid, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeveloperBillingLaunchModeAndroid getLaunchMode() {
        return this.launchMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLinkUri() {
        return this.linkUri;
    }

    public final DeveloperBillingOptionParamsAndroid copy(BillingProgramAndroid billingProgram, String externalTransactionToken, DeveloperBillingLaunchModeAndroid launchMode, String linkUri) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        return new DeveloperBillingOptionParamsAndroid(billingProgram, externalTransactionToken, launchMode, linkUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeveloperBillingOptionParamsAndroid)) {
            return false;
        }
        DeveloperBillingOptionParamsAndroid developerBillingOptionParamsAndroid = (DeveloperBillingOptionParamsAndroid) other;
        return this.billingProgram == developerBillingOptionParamsAndroid.billingProgram && Intrinsics.areEqual(this.externalTransactionToken, developerBillingOptionParamsAndroid.externalTransactionToken) && this.launchMode == developerBillingOptionParamsAndroid.launchMode && Intrinsics.areEqual(this.linkUri, developerBillingOptionParamsAndroid.linkUri);
    }

    public int hashCode() {
        int iHashCode = this.billingProgram.hashCode() * 31;
        String str = this.externalTransactionToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        DeveloperBillingLaunchModeAndroid developerBillingLaunchModeAndroid = this.launchMode;
        int iHashCode3 = (iHashCode2 + (developerBillingLaunchModeAndroid == null ? 0 : developerBillingLaunchModeAndroid.hashCode())) * 31;
        String str2 = this.linkUri;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DeveloperBillingOptionParamsAndroid(billingProgram=" + this.billingProgram + ", externalTransactionToken=" + this.externalTransactionToken + ", launchMode=" + this.launchMode + ", linkUri=" + this.linkUri + ")";
    }

    public DeveloperBillingOptionParamsAndroid(BillingProgramAndroid billingProgram, String str, DeveloperBillingLaunchModeAndroid developerBillingLaunchModeAndroid, String str2) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        this.billingProgram = billingProgram;
        this.externalTransactionToken = str;
        this.launchMode = developerBillingLaunchModeAndroid;
        this.linkUri = str2;
    }

    public /* synthetic */ DeveloperBillingOptionParamsAndroid(BillingProgramAndroid billingProgramAndroid, String str, DeveloperBillingLaunchModeAndroid developerBillingLaunchModeAndroid, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(billingProgramAndroid, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : developerBillingLaunchModeAndroid, (i & 8) != 0 ? null : str2);
    }

    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final DeveloperBillingLaunchModeAndroid getLaunchMode() {
        return this.launchMode;
    }

    public final String getLinkUri() {
        return this.linkUri;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DeveloperBillingOptionParamsAndroid fromJson(Map<String, ? extends Object> json) {
            BillingProgramAndroid billingProgramAndroidFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("billingProgram");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || (billingProgramAndroidFromJson = BillingProgramAndroid.INSTANCE.fromJson(str)) == null) {
                billingProgramAndroidFromJson = BillingProgramAndroid.Unspecified;
            }
            Object obj2 = json.get("externalTransactionToken");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = json.get("launchMode");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            DeveloperBillingLaunchModeAndroid developerBillingLaunchModeAndroidFromJson = str3 != null ? DeveloperBillingLaunchModeAndroid.INSTANCE.fromJson(str3) : null;
            Object obj4 = json.get("linkUri");
            return new DeveloperBillingOptionParamsAndroid(billingProgramAndroidFromJson, str2, developerBillingLaunchModeAndroidFromJson, obj4 instanceof String ? (String) obj4 : null);
        }
    }

    public final Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("billingProgram", this.billingProgram.toJson());
        pairArr[1] = TuplesKt.to("externalTransactionToken", this.externalTransactionToken);
        DeveloperBillingLaunchModeAndroid developerBillingLaunchModeAndroid = this.launchMode;
        pairArr[2] = TuplesKt.to("launchMode", developerBillingLaunchModeAndroid != null ? developerBillingLaunchModeAndroid.toJson() : null);
        pairArr[3] = TuplesKt.to("linkUri", this.linkUri);
        return MapsKt.mapOf(pairArr);
    }
}
