package dev.hyo.openiap;

import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000f"}, d2 = {"Ldev/hyo/openiap/IapStore;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, "Apple", "Google", "Horizon", "Amazon", "toJson", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum IapStore {
    Unknown("unknown"),
    Apple("apple"),
    Google("google"),
    Horizon("horizon"),
    Amazon("amazon");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<IapStore> getEntries() {
        return $ENTRIES;
    }

    IapStore(String str) {
        this.rawValue = str;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Ldev/hyo/openiap/IapStore$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/IapStore;", "value", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final IapStore fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1532845701:
                    if (value.equals("Horizon")) {
                        return IapStore.Horizon;
                    }
                    break;
                case -1414265340:
                    if (value.equals("amazon")) {
                        return IapStore.Amazon;
                    }
                    break;
                case -1240244679:
                    if (value.equals("google")) {
                        return IapStore.Google;
                    }
                    break;
                case -284840886:
                    if (value.equals("unknown")) {
                        return IapStore.Unknown;
                    }
                    break;
                case 62491450:
                    if (value.equals("APPLE")) {
                        return IapStore.Apple;
                    }
                    break;
                case 63476538:
                    if (value.equals("Apple")) {
                        return IapStore.Apple;
                    }
                    break;
                case 93029210:
                    if (value.equals("apple")) {
                        return IapStore.Apple;
                    }
                    break;
                case 433141802:
                    if (value.equals("UNKNOWN")) {
                        return IapStore.Unknown;
                    }
                    break;
                case 1097468315:
                    if (value.equals("horizon")) {
                        return IapStore.Horizon;
                    }
                    break;
                case 1379812394:
                    if (value.equals(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN)) {
                        return IapStore.Unknown;
                    }
                    break;
                case 1815451003:
                    if (value.equals("HORIZON")) {
                        return IapStore.Horizon;
                    }
                    break;
                case 1934031364:
                    if (value.equals("AMAZON")) {
                        return IapStore.Amazon;
                    }
                    break;
                case 1964569124:
                    if (value.equals("Amazon")) {
                        return IapStore.Amazon;
                    }
                    break;
                case 2108052025:
                    if (value.equals("GOOGLE")) {
                        return IapStore.Google;
                    }
                    break;
                case 2138589785:
                    if (value.equals("Google")) {
                        return IapStore.Google;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown IapStore value: " + value);
        }
    }

    public final String toJson() {
        return this.rawValue;
    }
}
