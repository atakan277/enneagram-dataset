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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/BillingChoiceInfoAndroid;", "", "playBillingChoiceImageUrl", "", "playBillingLoyaltyInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPlayBillingChoiceImageUrl", "()Ljava/lang/String;", "getPlayBillingLoyaltyInfo", "toJson", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BillingChoiceInfoAndroid {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String playBillingChoiceImageUrl;
    private final String playBillingLoyaltyInfo;

    public static /* synthetic */ BillingChoiceInfoAndroid copy$default(BillingChoiceInfoAndroid billingChoiceInfoAndroid, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = billingChoiceInfoAndroid.playBillingChoiceImageUrl;
        }
        if ((i & 2) != 0) {
            str2 = billingChoiceInfoAndroid.playBillingLoyaltyInfo;
        }
        return billingChoiceInfoAndroid.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlayBillingChoiceImageUrl() {
        return this.playBillingChoiceImageUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlayBillingLoyaltyInfo() {
        return this.playBillingLoyaltyInfo;
    }

    public final BillingChoiceInfoAndroid copy(String playBillingChoiceImageUrl, String playBillingLoyaltyInfo) {
        Intrinsics.checkNotNullParameter(playBillingChoiceImageUrl, "playBillingChoiceImageUrl");
        return new BillingChoiceInfoAndroid(playBillingChoiceImageUrl, playBillingLoyaltyInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillingChoiceInfoAndroid)) {
            return false;
        }
        BillingChoiceInfoAndroid billingChoiceInfoAndroid = (BillingChoiceInfoAndroid) other;
        return Intrinsics.areEqual(this.playBillingChoiceImageUrl, billingChoiceInfoAndroid.playBillingChoiceImageUrl) && Intrinsics.areEqual(this.playBillingLoyaltyInfo, billingChoiceInfoAndroid.playBillingLoyaltyInfo);
    }

    public int hashCode() {
        int iHashCode = this.playBillingChoiceImageUrl.hashCode() * 31;
        String str = this.playBillingLoyaltyInfo;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BillingChoiceInfoAndroid(playBillingChoiceImageUrl=" + this.playBillingChoiceImageUrl + ", playBillingLoyaltyInfo=" + this.playBillingLoyaltyInfo + ")";
    }

    public BillingChoiceInfoAndroid(String playBillingChoiceImageUrl, String str) {
        Intrinsics.checkNotNullParameter(playBillingChoiceImageUrl, "playBillingChoiceImageUrl");
        this.playBillingChoiceImageUrl = playBillingChoiceImageUrl;
        this.playBillingLoyaltyInfo = str;
    }

    public /* synthetic */ BillingChoiceInfoAndroid(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }

    public final String getPlayBillingChoiceImageUrl() {
        return this.playBillingChoiceImageUrl;
    }

    public final String getPlayBillingLoyaltyInfo() {
        return this.playBillingLoyaltyInfo;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/BillingChoiceInfoAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/BillingChoiceInfoAndroid;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BillingChoiceInfoAndroid fromJson(Map<String, ? extends Object> json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("playBillingChoiceImageUrl");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "";
            }
            Object obj2 = json.get("playBillingLoyaltyInfo");
            return new BillingChoiceInfoAndroid(str, obj2 instanceof String ? (String) obj2 : null);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("__typename", "BillingChoiceInfoAndroid"), TuplesKt.to("playBillingChoiceImageUrl", this.playBillingChoiceImageUrl), TuplesKt.to("playBillingLoyaltyInfo", this.playBillingLoyaltyInfo));
    }
}
