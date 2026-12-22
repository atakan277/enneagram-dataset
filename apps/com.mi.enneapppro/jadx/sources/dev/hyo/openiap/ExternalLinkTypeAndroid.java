package dev.hyo.openiap;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/ExternalLinkTypeAndroid;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "Unspecified", "LinkToDigitalContentOffer", "LinkToAppDownload", "toJson", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ExternalLinkTypeAndroid {
    Unspecified("unspecified"),
    LinkToDigitalContentOffer("link-to-digital-content-offer"),
    LinkToAppDownload("link-to-app-download");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ExternalLinkTypeAndroid> getEntries() {
        return $ENTRIES;
    }

    ExternalLinkTypeAndroid(String str) {
        this.rawValue = str;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Ldev/hyo/openiap/ExternalLinkTypeAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/ExternalLinkTypeAndroid;", "value", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final ExternalLinkTypeAndroid fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1626174665:
                    if (value.equals("unspecified")) {
                        return ExternalLinkTypeAndroid.Unspecified;
                    }
                    break;
                case -1476112090:
                    if (value.equals("LinkToDigitalContentOffer")) {
                        return ExternalLinkTypeAndroid.LinkToDigitalContentOffer;
                    }
                    break;
                case -1296734715:
                    if (value.equals("LINK_TO_APP_DOWNLOAD")) {
                        return ExternalLinkTypeAndroid.LinkToAppDownload;
                    }
                    break;
                case -826550029:
                    if (value.equals("link-to-app-download")) {
                        return ExternalLinkTypeAndroid.LinkToAppDownload;
                    }
                    break;
                case -111523244:
                    if (value.equals("LinkToAppDownload")) {
                        return ExternalLinkTypeAndroid.LinkToAppDownload;
                    }
                    break;
                case 41693975:
                    if (value.equals("Unspecified")) {
                        return ExternalLinkTypeAndroid.Unspecified;
                    }
                    break;
                case 526786327:
                    if (value.equals("UNSPECIFIED")) {
                        return ExternalLinkTypeAndroid.Unspecified;
                    }
                    break;
                case 721206960:
                    if (value.equals("LINK_TO_DIGITAL_CONTENT_OFFER")) {
                        return ExternalLinkTypeAndroid.LinkToDigitalContentOffer;
                    }
                    break;
                case 1913134516:
                    if (value.equals("link-to-digital-content-offer")) {
                        return ExternalLinkTypeAndroid.LinkToDigitalContentOffer;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown ExternalLinkTypeAndroid value: " + value);
        }
    }

    public final String toJson() {
        return this.rawValue;
    }
}
