package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WinBackOfferInputIOS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/margelo/nitro/iap/WinBackOfferInputIOS;", "", Constants.GP_IAP_OFFER_ID, "", "<init>", "(Ljava/lang/String;)V", "getOfferId", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "component1", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WinBackOfferInputIOS {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String offerId;

    public static /* synthetic */ WinBackOfferInputIOS copy$default(WinBackOfferInputIOS winBackOfferInputIOS, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = winBackOfferInputIOS.offerId;
        }
        return winBackOfferInputIOS.copy(str);
    }

    @JvmStatic
    private static final WinBackOfferInputIOS fromCpp(String str) {
        return INSTANCE.fromCpp(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    public final WinBackOfferInputIOS copy(String offerId) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        return new WinBackOfferInputIOS(offerId);
    }

    public String toString() {
        return "WinBackOfferInputIOS(offerId=" + this.offerId + ")";
    }

    public WinBackOfferInputIOS(String offerId) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        this.offerId = offerId;
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof WinBackOfferInputIOS) {
            return Objects.deepEquals(this.offerId, ((WinBackOfferInputIOS) other).offerId);
        }
        return false;
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.offerId});
    }

    /* JADX INFO: compiled from: WinBackOfferInputIOS.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¨\u0006\b"}, d2 = {"Lcom/margelo/nitro/iap/WinBackOfferInputIOS$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/WinBackOfferInputIOS;", Constants.GP_IAP_OFFER_ID, "", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final WinBackOfferInputIOS fromCpp(String offerId) {
            return new WinBackOfferInputIOS(offerId);
        }
    }
}
