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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J:\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\b\u0010\u0010¨\u0006!"}, d2 = {"Ldev/hyo/openiap/BillingProgramAvailabilityResultAndroid;", "", "billingProgram", "Ldev/hyo/openiap/BillingProgramAndroid;", "choiceScreenType", "Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;", "isAvailable", "", "isExternalLinkAvailable", "<init>", "(Ldev/hyo/openiap/BillingProgramAndroid;Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;ZLjava/lang/Boolean;)V", "getBillingProgram", "()Ldev/hyo/openiap/BillingProgramAndroid;", "getChoiceScreenType", "()Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;", "()Z", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "toJson", "", "", "component1", "component2", "component3", "component4", "copy", "(Ldev/hyo/openiap/BillingProgramAndroid;Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;ZLjava/lang/Boolean;)Ldev/hyo/openiap/BillingProgramAvailabilityResultAndroid;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BillingProgramAvailabilityResultAndroid {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BillingProgramAndroid billingProgram;
    private final BillingChoiceScreenTypeAndroid choiceScreenType;
    private final boolean isAvailable;
    private final Boolean isExternalLinkAvailable;

    public static /* synthetic */ BillingProgramAvailabilityResultAndroid copy$default(BillingProgramAvailabilityResultAndroid billingProgramAvailabilityResultAndroid, BillingProgramAndroid billingProgramAndroid, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, boolean z, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            billingProgramAndroid = billingProgramAvailabilityResultAndroid.billingProgram;
        }
        if ((i & 2) != 0) {
            billingChoiceScreenTypeAndroid = billingProgramAvailabilityResultAndroid.choiceScreenType;
        }
        if ((i & 4) != 0) {
            z = billingProgramAvailabilityResultAndroid.isAvailable;
        }
        if ((i & 8) != 0) {
            bool = billingProgramAvailabilityResultAndroid.isExternalLinkAvailable;
        }
        return billingProgramAvailabilityResultAndroid.copy(billingProgramAndroid, billingChoiceScreenTypeAndroid, z, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BillingChoiceScreenTypeAndroid getChoiceScreenType() {
        return this.choiceScreenType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsExternalLinkAvailable() {
        return this.isExternalLinkAvailable;
    }

    public final BillingProgramAvailabilityResultAndroid copy(BillingProgramAndroid billingProgram, BillingChoiceScreenTypeAndroid choiceScreenType, boolean isAvailable, Boolean isExternalLinkAvailable) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        return new BillingProgramAvailabilityResultAndroid(billingProgram, choiceScreenType, isAvailable, isExternalLinkAvailable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillingProgramAvailabilityResultAndroid)) {
            return false;
        }
        BillingProgramAvailabilityResultAndroid billingProgramAvailabilityResultAndroid = (BillingProgramAvailabilityResultAndroid) other;
        return this.billingProgram == billingProgramAvailabilityResultAndroid.billingProgram && this.choiceScreenType == billingProgramAvailabilityResultAndroid.choiceScreenType && this.isAvailable == billingProgramAvailabilityResultAndroid.isAvailable && Intrinsics.areEqual(this.isExternalLinkAvailable, billingProgramAvailabilityResultAndroid.isExternalLinkAvailable);
    }

    public int hashCode() {
        int iHashCode = this.billingProgram.hashCode() * 31;
        BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid = this.choiceScreenType;
        int iHashCode2 = (((iHashCode + (billingChoiceScreenTypeAndroid == null ? 0 : billingChoiceScreenTypeAndroid.hashCode())) * 31) + Boolean.hashCode(this.isAvailable)) * 31;
        Boolean bool = this.isExternalLinkAvailable;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "BillingProgramAvailabilityResultAndroid(billingProgram=" + this.billingProgram + ", choiceScreenType=" + this.choiceScreenType + ", isAvailable=" + this.isAvailable + ", isExternalLinkAvailable=" + this.isExternalLinkAvailable + ")";
    }

    public BillingProgramAvailabilityResultAndroid(BillingProgramAndroid billingProgram, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, boolean z, Boolean bool) {
        Intrinsics.checkNotNullParameter(billingProgram, "billingProgram");
        this.billingProgram = billingProgram;
        this.choiceScreenType = billingChoiceScreenTypeAndroid;
        this.isAvailable = z;
        this.isExternalLinkAvailable = bool;
    }

    public /* synthetic */ BillingProgramAvailabilityResultAndroid(BillingProgramAndroid billingProgramAndroid, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, boolean z, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(billingProgramAndroid, (i & 2) != 0 ? null : billingChoiceScreenTypeAndroid, z, (i & 8) != 0 ? null : bool);
    }

    public final BillingProgramAndroid getBillingProgram() {
        return this.billingProgram;
    }

    public final BillingChoiceScreenTypeAndroid getChoiceScreenType() {
        return this.choiceScreenType;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final Boolean isExternalLinkAvailable() {
        return this.isExternalLinkAvailable;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/BillingProgramAvailabilityResultAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/BillingProgramAvailabilityResultAndroid;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BillingProgramAvailabilityResultAndroid fromJson(Map<String, ? extends Object> json) {
            BillingProgramAndroid billingProgramAndroidFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("billingProgram");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || (billingProgramAndroidFromJson = BillingProgramAndroid.INSTANCE.fromJson(str)) == null) {
                billingProgramAndroidFromJson = BillingProgramAndroid.Unspecified;
            }
            Object obj2 = json.get("choiceScreenType");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroidFromJson = str2 != null ? BillingChoiceScreenTypeAndroid.INSTANCE.fromJson(str2) : null;
            Object obj3 = json.get("isAvailable");
            Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Object obj4 = json.get("isExternalLinkAvailable");
            return new BillingProgramAvailabilityResultAndroid(billingProgramAndroidFromJson, billingChoiceScreenTypeAndroidFromJson, zBooleanValue, obj4 instanceof Boolean ? (Boolean) obj4 : null);
        }
    }

    public final Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("__typename", "BillingProgramAvailabilityResultAndroid");
        pairArr[1] = TuplesKt.to("billingProgram", this.billingProgram.toJson());
        BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid = this.choiceScreenType;
        pairArr[2] = TuplesKt.to("choiceScreenType", billingChoiceScreenTypeAndroid != null ? billingChoiceScreenTypeAndroid.toJson() : null);
        pairArr[3] = TuplesKt.to("isAvailable", Boolean.valueOf(this.isAvailable));
        pairArr[4] = TuplesKt.to("isExternalLinkAvailable", this.isExternalLinkAvailable);
        return MapsKt.mapOf(pairArr);
    }
}
