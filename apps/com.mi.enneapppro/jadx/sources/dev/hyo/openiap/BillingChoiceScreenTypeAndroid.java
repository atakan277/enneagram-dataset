package dev.hyo.openiap;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "Unspecified", "DeveloperRendered", "GoogleRendered", "toJson", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum BillingChoiceScreenTypeAndroid {
    Unspecified("unspecified"),
    DeveloperRendered("developer-rendered"),
    GoogleRendered("google-rendered");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<BillingChoiceScreenTypeAndroid> getEntries() {
        return $ENTRIES;
    }

    BillingChoiceScreenTypeAndroid(String str) {
        this.rawValue = str;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;", "value", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final BillingChoiceScreenTypeAndroid fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1805713576:
                    if (value.equals("developer-rendered")) {
                        return BillingChoiceScreenTypeAndroid.DeveloperRendered;
                    }
                    break;
                case -1626174665:
                    if (value.equals("unspecified")) {
                        return BillingChoiceScreenTypeAndroid.Unspecified;
                    }
                    break;
                case -1111927351:
                    if (value.equals("google-rendered")) {
                        return BillingChoiceScreenTypeAndroid.GoogleRendered;
                    }
                    break;
                case -1045133778:
                    if (value.equals("GoogleRendered")) {
                        return BillingChoiceScreenTypeAndroid.GoogleRendered;
                    }
                    break;
                case 41693975:
                    if (value.equals("Unspecified")) {
                        return BillingChoiceScreenTypeAndroid.Unspecified;
                    }
                    break;
                case 526786327:
                    if (value.equals("UNSPECIFIED")) {
                        return BillingChoiceScreenTypeAndroid.Unspecified;
                    }
                    break;
                case 1517904511:
                    if (value.equals("DeveloperRendered")) {
                        return BillingChoiceScreenTypeAndroid.DeveloperRendered;
                    }
                    break;
                case 2066639274:
                    if (value.equals("DEVELOPER_RENDERED")) {
                        return BillingChoiceScreenTypeAndroid.DeveloperRendered;
                    }
                    break;
                case 2117894139:
                    if (value.equals("GOOGLE_RENDERED")) {
                        return BillingChoiceScreenTypeAndroid.GoogleRendered;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown BillingChoiceScreenTypeAndroid value: " + value);
        }
    }

    public final String toJson() {
        return this.rawValue;
    }
}
