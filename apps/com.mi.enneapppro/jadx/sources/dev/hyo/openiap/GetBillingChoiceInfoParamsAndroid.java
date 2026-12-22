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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Ldev/hyo/openiap/GetBillingChoiceInfoParamsAndroid;", "", "billingProgram", "Ldev/hyo/openiap/BillingProgramAndroid;", "playBillingChoiceImageLayout", "Ldev/hyo/openiap/BillingChoiceImageLayoutAndroid;", "userLocale", "", "<init>", "(Ldev/hyo/openiap/BillingProgramAndroid;Ldev/hyo/openiap/BillingChoiceImageLayoutAndroid;Ljava/lang/String;)V", "getBillingProgram", "()Ldev/hyo/openiap/BillingProgramAndroid;", "getPlayBillingChoiceImageLayout", "()Ldev/hyo/openiap/BillingChoiceImageLayoutAndroid;", "getUserLocale", "()Ljava/lang/String;", "toJson", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetBillingChoiceInfoParamsAndroid {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BillingProgramAndroid billingProgram;
    private final BillingChoiceImageLayoutAndroid playBillingChoiceImageLayout;
    private final String userLocale;

    public GetBillingChoiceInfoParamsAndroid() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GetBillingChoiceInfoParamsAndroid copy$default(GetBillingChoiceInfoParamsAndroid getBillingChoiceInfoParamsAndroid, BillingProgramAndroid billingProgramAndroid, BillingChoiceImageLayoutAndroid billingChoiceImageLayoutAndroid, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            billingProgramAndroid = getBillingChoiceInfoParamsAndroid.billingProgram;
        }
        if ((i & 2) != 0) {
            billingChoiceImageLayoutAndroid = getBillingChoiceInfoParamsAndroid.playBillingChoiceImageLayout;
        }
        if ((i & 4) != 0) {
            str = getBillingChoiceInfoParamsAndroid.userLocale;
        }
        return getBillingChoiceInfoParamsAndroid.copy(billingProgramAndroid, billingChoiceImageLayoutAndroid, str);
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
    public final String getUserLocale() {
        return this.userLocale;
    }

    public final GetBillingChoiceInfoParamsAndroid copy(BillingProgramAndroid billingProgram, BillingChoiceImageLayoutAndroid playBillingChoiceImageLayout, String userLocale) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        Intrinsics.checkNotNullParameter(playBillingChoiceImageLayout, "playBillingChoiceImageLayout");
        return new GetBillingChoiceInfoParamsAndroid(billingProgram, playBillingChoiceImageLayout, userLocale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetBillingChoiceInfoParamsAndroid)) {
            return false;
        }
        GetBillingChoiceInfoParamsAndroid getBillingChoiceInfoParamsAndroid = (GetBillingChoiceInfoParamsAndroid) other;
        return this.billingProgram == getBillingChoiceInfoParamsAndroid.billingProgram && this.playBillingChoiceImageLayout == getBillingChoiceInfoParamsAndroid.playBillingChoiceImageLayout && Intrinsics.areEqual(this.userLocale, getBillingChoiceInfoParamsAndroid.userLocale);
    }

    public int hashCode() {
        int iHashCode = ((this.billingProgram.hashCode() * 31) + this.playBillingChoiceImageLayout.hashCode()) * 31;
        String str = this.userLocale;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "GetBillingChoiceInfoParamsAndroid(billingProgram=" + this.billingProgram + ", playBillingChoiceImageLayout=" + this.playBillingChoiceImageLayout + ", userLocale=" + this.userLocale + ")";
    }

    public GetBillingChoiceInfoParamsAndroid(BillingProgramAndroid billingProgram, BillingChoiceImageLayoutAndroid playBillingChoiceImageLayout, String str) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        Intrinsics.checkNotNullParameter(playBillingChoiceImageLayout, "playBillingChoiceImageLayout");
        this.billingProgram = billingProgram;
        this.playBillingChoiceImageLayout = playBillingChoiceImageLayout;
        this.userLocale = str;
    }

    public /* synthetic */ GetBillingChoiceInfoParamsAndroid(BillingProgramAndroid billingProgramAndroid, BillingChoiceImageLayoutAndroid billingChoiceImageLayoutAndroid, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? BillingProgramAndroid.BillingChoice : billingProgramAndroid, (i & 2) != 0 ? BillingChoiceImageLayoutAndroid.RectangularFourByOne : billingChoiceImageLayoutAndroid, (i & 4) != 0 ? null : str);
    }

    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    public final BillingChoiceImageLayoutAndroid getPlayBillingChoiceImageLayout() {
        return this.playBillingChoiceImageLayout;
    }

    public final String getUserLocale() {
        return this.userLocale;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/GetBillingChoiceInfoParamsAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/GetBillingChoiceInfoParamsAndroid;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final GetBillingChoiceInfoParamsAndroid fromJson(Map<String, ? extends Object> json) {
            BillingProgramAndroid billingProgramAndroidFromJson;
            BillingChoiceImageLayoutAndroid billingChoiceImageLayoutAndroidFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("billingProgram");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || (billingProgramAndroidFromJson = BillingProgramAndroid.INSTANCE.fromJson(str)) == null) {
                billingProgramAndroidFromJson = BillingProgramAndroid.BillingChoice;
            }
            Object obj2 = json.get("playBillingChoiceImageLayout");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null || (billingChoiceImageLayoutAndroidFromJson = BillingChoiceImageLayoutAndroid.INSTANCE.fromJson(str2)) == null) {
                billingChoiceImageLayoutAndroidFromJson = BillingChoiceImageLayoutAndroid.RectangularFourByOne;
            }
            Object obj3 = json.get("userLocale");
            return new GetBillingChoiceInfoParamsAndroid(billingProgramAndroidFromJson, billingChoiceImageLayoutAndroidFromJson, obj3 instanceof String ? (String) obj3 : null);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("billingProgram", this.billingProgram.toJson()), TuplesKt.to("playBillingChoiceImageLayout", this.playBillingChoiceImageLayout.toJson()), TuplesKt.to("userLocale", this.userLocale));
    }
}
