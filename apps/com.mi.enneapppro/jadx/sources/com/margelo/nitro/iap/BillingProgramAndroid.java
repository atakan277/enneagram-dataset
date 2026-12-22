package com.margelo.nitro.iap;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: BillingProgramAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/margelo/nitro/iap/BillingProgramAndroid;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UNSPECIFIED", "USER_CHOICE_BILLING", "EXTERNAL_CONTENT_LINK", "EXTERNAL_OFFER", "EXTERNAL_PAYMENTS", "BILLING_CHOICE", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum BillingProgramAndroid {
    UNSPECIFIED(0),
    USER_CHOICE_BILLING(1),
    EXTERNAL_CONTENT_LINK(2),
    EXTERNAL_OFFER(3),
    EXTERNAL_PAYMENTS(4),
    BILLING_CHOICE(5);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<BillingProgramAndroid> getEntries() {
        return $ENTRIES;
    }

    BillingProgramAndroid(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
