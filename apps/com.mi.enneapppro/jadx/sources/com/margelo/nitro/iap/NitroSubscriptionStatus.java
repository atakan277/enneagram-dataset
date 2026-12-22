package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.ServerProtocol;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroSubscriptionStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/margelo/nitro/iap/NitroSubscriptionStatus;", "", ServerProtocol.DIALOG_PARAM_STATE, "", "platform", "", "renewalInfo", "Lcom/margelo/nitro/iap/Variant_NullType_NitroRenewalInfoIOS;", "<init>", "(DLjava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_NitroRenewalInfoIOS;)V", "getState", "()D", "getPlatform", "()Ljava/lang/String;", "getRenewalInfo", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroRenewalInfoIOS;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroSubscriptionStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String platform;
    private final Variant_NullType_NitroRenewalInfoIOS renewalInfo;
    private final double state;

    public static /* synthetic */ NitroSubscriptionStatus copy$default(NitroSubscriptionStatus nitroSubscriptionStatus, double d, String str, Variant_NullType_NitroRenewalInfoIOS variant_NullType_NitroRenewalInfoIOS, int i, Object obj) {
        if ((i & 1) != 0) {
            d = nitroSubscriptionStatus.state;
        }
        if ((i & 2) != 0) {
            str = nitroSubscriptionStatus.platform;
        }
        if ((i & 4) != 0) {
            variant_NullType_NitroRenewalInfoIOS = nitroSubscriptionStatus.renewalInfo;
        }
        return nitroSubscriptionStatus.copy(d, str, variant_NullType_NitroRenewalInfoIOS);
    }

    @JvmStatic
    private static final NitroSubscriptionStatus fromCpp(double d, String str, Variant_NullType_NitroRenewalInfoIOS variant_NullType_NitroRenewalInfoIOS) {
        return INSTANCE.fromCpp(d, str, variant_NullType_NitroRenewalInfoIOS);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_NitroRenewalInfoIOS getRenewalInfo() {
        return this.renewalInfo;
    }

    public final NitroSubscriptionStatus copy(double state, String platform, Variant_NullType_NitroRenewalInfoIOS renewalInfo) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new NitroSubscriptionStatus(state, platform, renewalInfo);
    }

    public String toString() {
        return "NitroSubscriptionStatus(state=" + this.state + ", platform=" + this.platform + ", renewalInfo=" + this.renewalInfo + ")";
    }

    public NitroSubscriptionStatus(double d, String platform, Variant_NullType_NitroRenewalInfoIOS variant_NullType_NitroRenewalInfoIOS) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.state = d;
        this.platform = platform;
        this.renewalInfo = variant_NullType_NitroRenewalInfoIOS;
    }

    public final double getState() {
        return this.state;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final Variant_NullType_NitroRenewalInfoIOS getRenewalInfo() {
        return this.renewalInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroSubscriptionStatus)) {
            return false;
        }
        NitroSubscriptionStatus nitroSubscriptionStatus = (NitroSubscriptionStatus) other;
        return Objects.deepEquals(Double.valueOf(this.state), Double.valueOf(nitroSubscriptionStatus.state)) && Objects.deepEquals(this.platform, nitroSubscriptionStatus.platform) && Objects.deepEquals(this.renewalInfo, nitroSubscriptionStatus.renewalInfo);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{Double.valueOf(this.state), this.platform, this.renewalInfo});
    }

    /* JADX INFO: compiled from: NitroSubscriptionStatus.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0003¨\u0006\f"}, d2 = {"Lcom/margelo/nitro/iap/NitroSubscriptionStatus$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroSubscriptionStatus;", ServerProtocol.DIALOG_PARAM_STATE, "", "platform", "", "renewalInfo", "Lcom/margelo/nitro/iap/Variant_NullType_NitroRenewalInfoIOS;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroSubscriptionStatus fromCpp(double state, String platform, Variant_NullType_NitroRenewalInfoIOS renewalInfo) {
            return new NitroSubscriptionStatus(state, platform, renewalInfo);
        }
    }
}
