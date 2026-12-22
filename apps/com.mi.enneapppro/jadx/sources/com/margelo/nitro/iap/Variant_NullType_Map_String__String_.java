package com.margelo.nitro.iap;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.margelo.nitro.core.NullType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Variant_NullType_Map_String__String_.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00192\u00020\u0001:\u0003\u0017\u0018\u0019B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u0006\b\u0000\u0010\u0005\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\b\"\u0006\b\u0000\u0010\u0005\u0018\u0001H\u0086\bJK\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\n0\f2\u001e\u0010\u000e\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u0002H\n0\fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011J\b\u0010\u0015\u001a\u0004\u0018\u00010\rJ\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fR\u0011\u0010\u0012\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013\u0082\u0001\u0002\u001a\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001c"}, d2 = {"Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_;", "", "<init>", "()V", "asType", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/Object;", "isType", "", "match", "R", "first", "Lkotlin/Function1;", "Lcom/margelo/nitro/core/NullType;", "second", "", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "isFirst", "()Z", "isSecond", "asFirstOrNull", "asSecondOrNull", "First", "Second", "Companion", "Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_$First;", "Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_$Second;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Variant_NullType_Map_String__String_ {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ Variant_NullType_Map_String__String_(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    public static final Variant_NullType_Map_String__String_ create(NullType nullType) {
        return INSTANCE.create(nullType);
    }

    @JvmStatic
    public static final Variant_NullType_Map_String__String_ create(Map<String, String> map) {
        return INSTANCE.create(map);
    }

    private Variant_NullType_Map_String__String_() {
    }

    /* JADX INFO: compiled from: Variant_NullType_Map_String__String_.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_$First;", "Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_;", "value", "Lcom/margelo/nitro/core/NullType;", "<init>", "(Lcom/margelo/nitro/core/NullType;)V", "getValue", "()Lcom/margelo/nitro/core/NullType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class First extends Variant_NullType_Map_String__String_ {
        private final NullType value;

        public static /* synthetic */ First copy$default(First first, NullType nullType, int i, Object obj) {
            if ((i & 1) != 0) {
                nullType = first.value;
            }
            return first.copy(nullType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NullType getValue() {
            return this.value;
        }

        public final First copy(NullType value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new First(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof First) && Intrinsics.areEqual(this.value, ((First) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "First(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public First(NullType value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final NullType getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Variant_NullType_Map_String__String_.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_$Second;", "Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_;", "value", "", "", "<init>", "(Ljava/util/Map;)V", "getValue", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Second extends Variant_NullType_Map_String__String_ {
        private final Map<String, String> value;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Second copy$default(Second second, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = second.value;
            }
            return second.copy(map);
        }

        public final Map<String, String> component1() {
            return this.value;
        }

        public final Second copy(Map<String, String> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Second(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Second) && Intrinsics.areEqual(this.value, ((Second) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "Second(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Second(Map<String, String> value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final Map<String, String> getValue() {
            return this.value;
        }
    }

    public final /* synthetic */ <T> T asType() {
        if (this instanceof First) {
            Object value = ((First) this).getValue();
            Intrinsics.reifiedOperationMarker(2, ExifInterface.GPS_DIRECTION_TRUE);
            return (T) value;
        }
        if (!(this instanceof Second)) {
            throw new NoWhenBranchMatchedException();
        }
        Map<String, String> value2 = ((Second) this).getValue();
        Intrinsics.reifiedOperationMarker(2, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) value2;
    }

    public final <R> R match(Function1<? super NullType, ? extends R> first, Function1<? super Map<String, String>, ? extends R> second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (this instanceof First) {
            return first.invoke(((First) this).getValue());
        }
        if (this instanceof Second) {
            return second.invoke(((Second) this).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean isFirst() {
        return this instanceof First;
    }

    public final boolean isSecond() {
        return this instanceof Second;
    }

    public final NullType asFirstOrNull() {
        NullType value;
        First first = this instanceof First ? (First) this : null;
        if (first == null || (value = first.getValue()) == null) {
            return null;
        }
        return value;
    }

    public final Map<String, String> asSecondOrNull() {
        Map<String, String> value;
        Second second = this instanceof Second ? (Second) this : null;
        if (second == null || (value = second.getValue()) == null) {
            return null;
        }
        return value;
    }

    /* JADX INFO: compiled from: Variant_NullType_Map_String__String_.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u001c\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0007¨\u0006\n"}, d2 = {"Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_$Companion;", "", "<init>", "()V", "create", "Lcom/margelo/nitro/iap/Variant_NullType_Map_String__String_;", "value", "Lcom/margelo/nitro/core/NullType;", "", "", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Variant_NullType_Map_String__String_ create(NullType value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new First(value);
        }

        @JvmStatic
        public final Variant_NullType_Map_String__String_ create(Map<String, String> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Second(value);
        }
    }

    public final /* synthetic */ <T> boolean isType() {
        Object obj;
        if (this instanceof First) {
            Object value = ((First) this).getValue();
            Intrinsics.reifiedOperationMarker(2, ExifInterface.GPS_DIRECTION_TRUE);
            obj = value;
        } else {
            if (!(this instanceof Second)) {
                throw new NoWhenBranchMatchedException();
            }
            Object value2 = ((Second) this).getValue();
            Intrinsics.reifiedOperationMarker(2, ExifInterface.GPS_DIRECTION_TRUE);
            obj = value2;
        }
        return obj != null;
    }
}
