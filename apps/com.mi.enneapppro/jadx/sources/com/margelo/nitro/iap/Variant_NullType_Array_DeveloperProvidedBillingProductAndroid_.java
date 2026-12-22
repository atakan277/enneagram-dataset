package com.margelo.nitro.iap;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.margelo.nitro.core.NullType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u001a2\u00020\u0001:\u0003\u0018\u0019\u001aB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u0006\b\u0000\u0010\u0005\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\b\"\u0006\b\u0000\u0010\u0005\u0018\u0001H\u0086\bJE\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\n0\f2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u0002H\n0\fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011J\b\u0010\u0015\u001a\u0004\u0018\u00010\rJ\u0013\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0002\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013\u0082\u0001\u0002\u001b\u001c\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001d"}, d2 = {"Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;", "", "<init>", "()V", "asType", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/Object;", "isType", "", "match", "R", "first", "Lkotlin/Function1;", "Lcom/margelo/nitro/core/NullType;", "second", "", "Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "isFirst", "()Z", "isSecond", "asFirstOrNull", "asSecondOrNull", "()[Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;", "First", "Second", "Companion", "Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_$First;", "Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_$Second;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    public static final Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ create(NullType nullType) {
        return INSTANCE.create(nullType);
    }

    @JvmStatic
    public static final Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ create(DeveloperProvidedBillingProductAndroid[] developerProvidedBillingProductAndroidArr) {
        return INSTANCE.create(developerProvidedBillingProductAndroidArr);
    }

    private Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_() {
    }

    /* JADX INFO: compiled from: Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_$First;", "Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;", "value", "Lcom/margelo/nitro/core/NullType;", "<init>", "(Lcom/margelo/nitro/core/NullType;)V", "getValue", "()Lcom/margelo/nitro/core/NullType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class First extends Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ {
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

    /* JADX INFO: compiled from: Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_$Second;", "Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;", "value", "", "Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;", "<init>", "([Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;)V", "getValue", "()[Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;", "[Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;", "component1", "copy", "([Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;)Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_$Second;", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Second extends Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ {
        private final DeveloperProvidedBillingProductAndroid[] value;

        public static /* synthetic */ Second copy$default(Second second, DeveloperProvidedBillingProductAndroid[] developerProvidedBillingProductAndroidArr, int i, Object obj) {
            if ((i & 1) != 0) {
                developerProvidedBillingProductAndroidArr = second.value;
            }
            return second.copy(developerProvidedBillingProductAndroidArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DeveloperProvidedBillingProductAndroid[] getValue() {
            return this.value;
        }

        public final Second copy(DeveloperProvidedBillingProductAndroid[] value) {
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
            return Arrays.hashCode(this.value);
        }

        public String toString() {
            return "Second(value=" + Arrays.toString(this.value) + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Second(DeveloperProvidedBillingProductAndroid[] value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final DeveloperProvidedBillingProductAndroid[] getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T> T asType() {
        if (this instanceof First) {
            Object value = ((First) this).getValue();
            Intrinsics.reifiedOperationMarker(2, ExifInterface.GPS_DIRECTION_TRUE);
            return (T) value;
        }
        if (!(this instanceof Second)) {
            throw new NoWhenBranchMatchedException();
        }
        DeveloperProvidedBillingProductAndroid[] value2 = ((Second) this).getValue();
        Intrinsics.reifiedOperationMarker(2, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) value2;
    }

    public final <R> R match(Function1<? super NullType, ? extends R> first, Function1<? super DeveloperProvidedBillingProductAndroid[], ? extends R> second) {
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

    public final DeveloperProvidedBillingProductAndroid[] asSecondOrNull() {
        DeveloperProvidedBillingProductAndroid[] value;
        Second second = this instanceof Second ? (Second) this : null;
        if (second == null || (value = second.getValue()) == null) {
            return null;
        }
        return value;
    }

    /* JADX INFO: compiled from: Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_$Companion;", "", "<init>", "()V", "create", "Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;", "value", "Lcom/margelo/nitro/core/NullType;", "", "Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;", "([Lcom/margelo/nitro/iap/DeveloperProvidedBillingProductAndroid;)Lcom/margelo/nitro/iap/Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ create(NullType value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new First(value);
        }

        @JvmStatic
        public final Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_ create(DeveloperProvidedBillingProductAndroid[] value) {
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
