package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006 "}, d2 = {"Ldev/hyo/openiap/IapkitProductClientPayload;", "", SDKConstants.PARAM_A2U_BODY, "", "format", "Ldev/hyo/openiap/IapkitClientPayloadFormat;", "updatedAt", "", ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "<init>", "(Ljava/lang/String;Ldev/hyo/openiap/IapkitClientPayloadFormat;DD)V", "getBody", "()Ljava/lang/String;", "getFormat", "()Ldev/hyo/openiap/IapkitClientPayloadFormat;", "getUpdatedAt", "()D", "getVersion", "toJson", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IapkitProductClientPayload {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String body;
    private final IapkitClientPayloadFormat format;
    private final double updatedAt;
    private final double version;

    public static /* synthetic */ IapkitProductClientPayload copy$default(IapkitProductClientPayload iapkitProductClientPayload, String str, IapkitClientPayloadFormat iapkitClientPayloadFormat, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = iapkitProductClientPayload.body;
        }
        if ((i & 2) != 0) {
            iapkitClientPayloadFormat = iapkitProductClientPayload.format;
        }
        IapkitClientPayloadFormat iapkitClientPayloadFormat2 = iapkitClientPayloadFormat;
        if ((i & 4) != 0) {
            d = iapkitProductClientPayload.updatedAt;
        }
        double d3 = d;
        if ((i & 8) != 0) {
            d2 = iapkitProductClientPayload.version;
        }
        return iapkitProductClientPayload.copy(str, iapkitClientPayloadFormat2, d3, d2);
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

    public final IapkitProductClientPayload copy(String body, IapkitClientPayloadFormat format, double updatedAt, double version) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(format, "format");
        return new IapkitProductClientPayload(body, format, updatedAt, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IapkitProductClientPayload)) {
            return false;
        }
        IapkitProductClientPayload iapkitProductClientPayload = (IapkitProductClientPayload) other;
        return Intrinsics.areEqual(this.body, iapkitProductClientPayload.body) && this.format == iapkitProductClientPayload.format && Double.compare(this.updatedAt, iapkitProductClientPayload.updatedAt) == 0 && Double.compare(this.version, iapkitProductClientPayload.version) == 0;
    }

    public int hashCode() {
        return (((((this.body.hashCode() * 31) + this.format.hashCode()) * 31) + Double.hashCode(this.updatedAt)) * 31) + Double.hashCode(this.version);
    }

    public String toString() {
        return "IapkitProductClientPayload(body=" + this.body + ", format=" + this.format + ", updatedAt=" + this.updatedAt + ", version=" + this.version + ")";
    }

    public IapkitProductClientPayload(String body, IapkitClientPayloadFormat format, double d, double d2) {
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

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/IapkitProductClientPayload$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/IapkitProductClientPayload;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IapkitProductClientPayload fromJson(Map<String, ? extends Object> json) {
            IapkitClientPayloadFormat iapkitClientPayloadFormatFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get(SDKConstants.PARAM_A2U_BODY);
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            Object obj2 = json.get("format");
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            if (str3 == null || (iapkitClientPayloadFormatFromJson = IapkitClientPayloadFormat.INSTANCE.fromJson(str3)) == null) {
                iapkitClientPayloadFormatFromJson = IapkitClientPayloadFormat.Toml;
            }
            IapkitClientPayloadFormat iapkitClientPayloadFormat = iapkitClientPayloadFormatFromJson;
            Object obj3 = json.get("updatedAt");
            Number number = obj3 instanceof Number ? (Number) obj3 : null;
            double dDoubleValue = number != null ? number.doubleValue() : 0.0d;
            Object obj4 = json.get(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
            Number number2 = obj4 instanceof Number ? (Number) obj4 : null;
            return new IapkitProductClientPayload(str2, iapkitClientPayloadFormat, dDoubleValue, number2 != null ? number2.doubleValue() : 0.0d);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("__typename", "IapkitProductClientPayload"), TuplesKt.to(SDKConstants.PARAM_A2U_BODY, this.body), TuplesKt.to("format", this.format.toJson()), TuplesKt.to("updatedAt", Double.valueOf(this.updatedAt)), TuplesKt.to(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, Double.valueOf(this.version)));
    }
}
