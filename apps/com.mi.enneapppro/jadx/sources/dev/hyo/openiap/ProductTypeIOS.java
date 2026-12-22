package dev.hyo.openiap;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, d2 = {"Ldev/hyo/openiap/ProductTypeIOS;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "Consumable", "NonConsumable", "AutoRenewableSubscription", "NonRenewingSubscription", "toJson", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ProductTypeIOS {
    Consumable("consumable"),
    NonConsumable("non-consumable"),
    AutoRenewableSubscription("auto-renewable-subscription"),
    NonRenewingSubscription("non-renewing-subscription");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ProductTypeIOS> getEntries() {
        return $ENTRIES;
    }

    ProductTypeIOS(String str) {
        this.rawValue = str;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Ldev/hyo/openiap/ProductTypeIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/ProductTypeIOS;", "value", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final ProductTypeIOS fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1853009195:
                    if (value.equals("NON_RENEWING_SUBSCRIPTION")) {
                        return ProductTypeIOS.NonRenewingSubscription;
                    }
                    break;
                case -1586574943:
                    if (value.equals("auto-renewable-subscription")) {
                        return ProductTypeIOS.AutoRenewableSubscription;
                    }
                    break;
                case -796411329:
                    if (value.equals("NonRenewingSubscription")) {
                        return ProductTypeIOS.NonRenewingSubscription;
                    }
                    break;
                case -425074283:
                    if (value.equals("AutoRenewableSubscription")) {
                        return ProductTypeIOS.AutoRenewableSubscription;
                    }
                    break;
                case -390443677:
                    if (value.equals("non-consumable")) {
                        return ProductTypeIOS.NonConsumable;
                    }
                    break;
                case -166371741:
                    if (value.equals("consumable")) {
                        return ProductTypeIOS.Consumable;
                    }
                    break;
                case 94848693:
                    if (value.equals("non-renewing-subscription")) {
                        return ProductTypeIOS.NonRenewingSubscription;
                    }
                    break;
                case 318720611:
                    if (value.equals("CONSUMABLE")) {
                        return ProductTypeIOS.Consumable;
                    }
                    break;
                case 402682677:
                    if (value.equals("NON_CONSUMABLE")) {
                        return ProductTypeIOS.NonConsumable;
                    }
                    break;
                case 1763621104:
                    if (value.equals("NonConsumable")) {
                        return ProductTypeIOS.NonConsumable;
                    }
                    break;
                case 1827093123:
                    if (value.equals("Consumable")) {
                        return ProductTypeIOS.Consumable;
                    }
                    break;
                case 1964353957:
                    if (value.equals("AUTO_RENEWABLE_SUBSCRIPTION")) {
                        return ProductTypeIOS.AutoRenewableSubscription;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown ProductTypeIOS value: " + value);
        }
    }

    public final String toJson() {
        return this.rawValue;
    }
}
