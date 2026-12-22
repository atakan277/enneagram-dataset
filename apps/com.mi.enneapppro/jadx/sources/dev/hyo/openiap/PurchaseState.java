package dev.hyo.openiap;

import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/PurchaseState;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "Pending", "Purchased", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, "toJson", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PurchaseState {
    Pending("pending"),
    Purchased("purchased"),
    Unknown("unknown");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<PurchaseState> getEntries() {
        return $ENTRIES;
    }

    PurchaseState(String str) {
        this.rawValue = str;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Ldev/hyo/openiap/PurchaseState$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/PurchaseState;", "value", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final PurchaseState fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1791517821:
                    if (value.equals("purchased")) {
                        return PurchaseState.Purchased;
                    }
                    break;
                case -682587753:
                    if (value.equals("pending")) {
                        return PurchaseState.Pending;
                    }
                    break;
                case -284840886:
                    if (value.equals("unknown")) {
                        return PurchaseState.Unknown;
                    }
                    break;
                case 35394935:
                    if (value.equals("PENDING")) {
                        return PurchaseState.Pending;
                    }
                    break;
                case 212450147:
                    if (value.equals("Purchased")) {
                        return PurchaseState.Purchased;
                    }
                    break;
                case 433141802:
                    if (value.equals("UNKNOWN")) {
                        return PurchaseState.Unknown;
                    }
                    break;
                case 982065527:
                    if (value.equals("Pending")) {
                        return PurchaseState.Pending;
                    }
                    break;
                case 995076963:
                    if (value.equals("PURCHASED")) {
                        return PurchaseState.Purchased;
                    }
                    break;
                case 1379812394:
                    if (value.equals(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN)) {
                        return PurchaseState.Unknown;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown PurchaseState value: " + value);
        }
    }

    public final String toJson() {
        return this.rawValue;
    }
}
