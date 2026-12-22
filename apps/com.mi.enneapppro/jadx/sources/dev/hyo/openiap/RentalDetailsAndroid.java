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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/RentalDetailsAndroid;", "", "rentalExpirationPeriod", "", "rentalPeriod", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRentalExpirationPeriod", "()Ljava/lang/String;", "getRentalPeriod", "toJson", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RentalDetailsAndroid {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String rentalExpirationPeriod;
    private final String rentalPeriod;

    public static /* synthetic */ RentalDetailsAndroid copy$default(RentalDetailsAndroid rentalDetailsAndroid, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rentalDetailsAndroid.rentalExpirationPeriod;
        }
        if ((i & 2) != 0) {
            str2 = rentalDetailsAndroid.rentalPeriod;
        }
        return rentalDetailsAndroid.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRentalExpirationPeriod() {
        return this.rentalExpirationPeriod;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRentalPeriod() {
        return this.rentalPeriod;
    }

    public final RentalDetailsAndroid copy(String rentalExpirationPeriod, String rentalPeriod) {
        Intrinsics.checkNotNullParameter(rentalPeriod, "rentalPeriod");
        return new RentalDetailsAndroid(rentalExpirationPeriod, rentalPeriod);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RentalDetailsAndroid)) {
            return false;
        }
        RentalDetailsAndroid rentalDetailsAndroid = (RentalDetailsAndroid) other;
        return Intrinsics.areEqual(this.rentalExpirationPeriod, rentalDetailsAndroid.rentalExpirationPeriod) && Intrinsics.areEqual(this.rentalPeriod, rentalDetailsAndroid.rentalPeriod);
    }

    public int hashCode() {
        String str = this.rentalExpirationPeriod;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.rentalPeriod.hashCode();
    }

    public String toString() {
        return "RentalDetailsAndroid(rentalExpirationPeriod=" + this.rentalExpirationPeriod + ", rentalPeriod=" + this.rentalPeriod + ")";
    }

    public RentalDetailsAndroid(String str, String rentalPeriod) {
        Intrinsics.checkNotNullParameter(rentalPeriod, "rentalPeriod");
        this.rentalExpirationPeriod = str;
        this.rentalPeriod = rentalPeriod;
    }

    public /* synthetic */ RentalDetailsAndroid(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2);
    }

    public final String getRentalExpirationPeriod() {
        return this.rentalExpirationPeriod;
    }

    public final String getRentalPeriod() {
        return this.rentalPeriod;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/RentalDetailsAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/RentalDetailsAndroid;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RentalDetailsAndroid fromJson(Map<String, ? extends Object> json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("rentalExpirationPeriod");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = json.get("rentalPeriod");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null) {
                str2 = "";
            }
            return new RentalDetailsAndroid(str, str2);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("__typename", "RentalDetailsAndroid"), TuplesKt.to("rentalExpirationPeriod", this.rentalExpirationPeriod), TuplesKt.to("rentalPeriod", this.rentalPeriod));
    }
}
