package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Ldev/hyo/openiap/ExternalPurchaseLinkResultIOS;", "", "error", "", "success", "", "<init>", "(Ljava/lang/String;Z)V", "getError", "()Ljava/lang/String;", "getSuccess", "()Z", "toJson", "", "component1", "component2", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExternalPurchaseLinkResultIOS {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String error;
    private final boolean success;

    public static /* synthetic */ ExternalPurchaseLinkResultIOS copy$default(ExternalPurchaseLinkResultIOS externalPurchaseLinkResultIOS, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = externalPurchaseLinkResultIOS.error;
        }
        if ((i & 2) != 0) {
            z = externalPurchaseLinkResultIOS.success;
        }
        return externalPurchaseLinkResultIOS.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final ExternalPurchaseLinkResultIOS copy(String error, boolean success) {
        return new ExternalPurchaseLinkResultIOS(error, success);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExternalPurchaseLinkResultIOS)) {
            return false;
        }
        ExternalPurchaseLinkResultIOS externalPurchaseLinkResultIOS = (ExternalPurchaseLinkResultIOS) other;
        return Intrinsics.areEqual(this.error, externalPurchaseLinkResultIOS.error) && this.success == externalPurchaseLinkResultIOS.success;
    }

    public int hashCode() {
        String str = this.error;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.success);
    }

    public String toString() {
        return "ExternalPurchaseLinkResultIOS(error=" + this.error + ", success=" + this.success + ")";
    }

    public ExternalPurchaseLinkResultIOS(String str, boolean z) {
        this.error = str;
        this.success = z;
    }

    public /* synthetic */ ExternalPurchaseLinkResultIOS(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, z);
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/ExternalPurchaseLinkResultIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/ExternalPurchaseLinkResultIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ExternalPurchaseLinkResultIOS fromJson(Map<String, ? extends Object> json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("error");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = json.get("success");
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            return new ExternalPurchaseLinkResultIOS(str, bool != null ? bool.booleanValue() : false);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("__typename", "ExternalPurchaseLinkResultIOS"), TuplesKt.to("error", this.error), TuplesKt.to("success", Boolean.valueOf(this.success)));
    }
}
