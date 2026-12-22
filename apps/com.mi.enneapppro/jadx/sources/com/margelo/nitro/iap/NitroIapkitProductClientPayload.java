package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroIapkitProductClientPayload.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J1\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/margelo/nitro/iap/NitroIapkitProductClientPayload;", "", SDKConstants.PARAM_A2U_BODY, "", "format", "Lcom/margelo/nitro/iap/IapkitClientPayloadFormat;", "updatedAt", "", ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "<init>", "(Ljava/lang/String;Lcom/margelo/nitro/iap/IapkitClientPayloadFormat;DD)V", "getBody", "()Ljava/lang/String;", "getFormat", "()Lcom/margelo/nitro/iap/IapkitClientPayloadFormat;", "getUpdatedAt", "()D", "getVersion", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroIapkitProductClientPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String body;
    private final IapkitClientPayloadFormat format;
    private final double updatedAt;
    private final double version;

    public static /* synthetic */ NitroIapkitProductClientPayload copy$default(NitroIapkitProductClientPayload nitroIapkitProductClientPayload, String str, IapkitClientPayloadFormat iapkitClientPayloadFormat, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nitroIapkitProductClientPayload.body;
        }
        if ((i & 2) != 0) {
            iapkitClientPayloadFormat = nitroIapkitProductClientPayload.format;
        }
        IapkitClientPayloadFormat iapkitClientPayloadFormat2 = iapkitClientPayloadFormat;
        if ((i & 4) != 0) {
            d = nitroIapkitProductClientPayload.updatedAt;
        }
        double d3 = d;
        if ((i & 8) != 0) {
            d2 = nitroIapkitProductClientPayload.version;
        }
        return nitroIapkitProductClientPayload.copy(str, iapkitClientPayloadFormat2, d3, d2);
    }

    @JvmStatic
    private static final NitroIapkitProductClientPayload fromCpp(String str, IapkitClientPayloadFormat iapkitClientPayloadFormat, double d, double d2) {
        return INSTANCE.fromCpp(str, iapkitClientPayloadFormat, d, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IapkitClientPayloadFormat getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getVersion() {
        return this.version;
    }

    public final NitroIapkitProductClientPayload copy(String body, IapkitClientPayloadFormat format, double updatedAt, double version) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(format, "format");
        return new NitroIapkitProductClientPayload(body, format, updatedAt, version);
    }

    public String toString() {
        return "NitroIapkitProductClientPayload(body=" + this.body + ", format=" + this.format + ", updatedAt=" + this.updatedAt + ", version=" + this.version + ")";
    }

    public NitroIapkitProductClientPayload(String body, IapkitClientPayloadFormat format, double d, double d2) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(format, "format");
        this.body = body;
        this.format = format;
        this.updatedAt = d;
        this.version = d2;
    }

    public final String getBody() {
        return this.body;
    }

    public final IapkitClientPayloadFormat getFormat() {
        return this.format;
    }

    public final double getUpdatedAt() {
        return this.updatedAt;
    }

    public final double getVersion() {
        return this.version;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroIapkitProductClientPayload)) {
            return false;
        }
        NitroIapkitProductClientPayload nitroIapkitProductClientPayload = (NitroIapkitProductClientPayload) other;
        return Objects.deepEquals(this.body, nitroIapkitProductClientPayload.body) && Objects.deepEquals(this.format, nitroIapkitProductClientPayload.format) && Objects.deepEquals(Double.valueOf(this.updatedAt), Double.valueOf(nitroIapkitProductClientPayload.updatedAt)) && Objects.deepEquals(Double.valueOf(this.version), Double.valueOf(nitroIapkitProductClientPayload.version));
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.body, this.format, Double.valueOf(this.updatedAt), Double.valueOf(this.version)});
    }

    /* JADX INFO: compiled from: NitroIapkitProductClientPayload.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0003¨\u0006\r"}, d2 = {"Lcom/margelo/nitro/iap/NitroIapkitProductClientPayload$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroIapkitProductClientPayload;", SDKConstants.PARAM_A2U_BODY, "", "format", "Lcom/margelo/nitro/iap/IapkitClientPayloadFormat;", "updatedAt", "", ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroIapkitProductClientPayload fromCpp(String body, IapkitClientPayloadFormat format, double updatedAt, double version) {
            return new NitroIapkitProductClientPayload(body, format, updatedAt, version);
        }
    }
}
