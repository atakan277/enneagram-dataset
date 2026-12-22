package dev.hyo.openiap;

import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000f"}, d2 = {"Ldev/hyo/openiap/SubscriptionPeriodUnit;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "Day", "Week", "Month", "Year", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, "toJson", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum SubscriptionPeriodUnit {
    Day("day"),
    Week("week"),
    Month("month"),
    Year("year"),
    Unknown("unknown");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<SubscriptionPeriodUnit> getEntries() {
        return $ENTRIES;
    }

    SubscriptionPeriodUnit(String str) {
        this.rawValue = str;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Ldev/hyo/openiap/SubscriptionPeriodUnit$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/SubscriptionPeriodUnit;", "value", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final SubscriptionPeriodUnit fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -284840886:
                    if (value.equals("unknown")) {
                        return SubscriptionPeriodUnit.Unknown;
                    }
                    break;
                case 67452:
                    if (value.equals("DAY")) {
                        return SubscriptionPeriodUnit.Day;
                    }
                    break;
                case 68476:
                    if (value.equals("Day")) {
                        return SubscriptionPeriodUnit.Day;
                    }
                    break;
                case 99228:
                    if (value.equals("day")) {
                        return SubscriptionPeriodUnit.Day;
                    }
                    break;
                case 2660340:
                    if (value.equals("WEEK")) {
                        return SubscriptionPeriodUnit.Week;
                    }
                    break;
                case 2692116:
                    if (value.equals("Week")) {
                        return SubscriptionPeriodUnit.Week;
                    }
                    break;
                case 2719805:
                    if (value.equals("YEAR")) {
                        return SubscriptionPeriodUnit.Year;
                    }
                    break;
                case 2751581:
                    if (value.equals("Year")) {
                        return SubscriptionPeriodUnit.Year;
                    }
                    break;
                case 3645428:
                    if (value.equals("week")) {
                        return SubscriptionPeriodUnit.Week;
                    }
                    break;
                case 3704893:
                    if (value.equals("year")) {
                        return SubscriptionPeriodUnit.Year;
                    }
                    break;
                case 73542240:
                    if (value.equals("MONTH")) {
                        return SubscriptionPeriodUnit.Month;
                    }
                    break;
                case 74527328:
                    if (value.equals("Month")) {
                        return SubscriptionPeriodUnit.Month;
                    }
                    break;
                case 104080000:
                    if (value.equals("month")) {
                        return SubscriptionPeriodUnit.Month;
                    }
                    break;
                case 433141802:
                    if (value.equals("UNKNOWN")) {
                        return SubscriptionPeriodUnit.Unknown;
                    }
                    break;
                case 1379812394:
                    if (value.equals(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN)) {
                        return SubscriptionPeriodUnit.Unknown;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown SubscriptionPeriodUnit value: " + value);
        }
    }

    public final String toJson() {
        return this.rawValue;
    }
}
