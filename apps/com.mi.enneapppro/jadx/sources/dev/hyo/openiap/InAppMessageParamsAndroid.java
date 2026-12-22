package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nJ\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u000bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Ldev/hyo/openiap/InAppMessageParamsAndroid;", "", "categories", "", "Ldev/hyo/openiap/InAppMessageCategoryAndroid;", "<init>", "(Ljava/util/List;)V", "getCategories", "()Ljava/util/List;", "toJson", "", "", "component1", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InAppMessageParamsAndroid {
    private final List<InAppMessageCategoryAndroid> categories;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public InAppMessageParamsAndroid() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InAppMessageParamsAndroid copy$default(InAppMessageParamsAndroid inAppMessageParamsAndroid, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = inAppMessageParamsAndroid.categories;
        }
        return inAppMessageParamsAndroid.copy(list);
    }

    public final List<InAppMessageCategoryAndroid> component1() {
        return this.categories;
    }

    public final InAppMessageParamsAndroid copy(List<? extends InAppMessageCategoryAndroid> categories) {
        return new InAppMessageParamsAndroid(categories);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InAppMessageParamsAndroid) && Intrinsics.areEqual(this.categories, ((InAppMessageParamsAndroid) other).categories);
    }

    public int hashCode() {
        List<InAppMessageCategoryAndroid> list = this.categories;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "InAppMessageParamsAndroid(categories=" + this.categories + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InAppMessageParamsAndroid(List<? extends InAppMessageCategoryAndroid> list) {
        this.categories = list;
    }

    public /* synthetic */ InAppMessageParamsAndroid(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.listOf(InAppMessageCategoryAndroid.Transactional) : list);
    }

    public final List<InAppMessageCategoryAndroid> getCategories() {
        return this.categories;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/InAppMessageParamsAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/InAppMessageParamsAndroid;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InAppMessageParamsAndroid fromJson(Map<String, ? extends Object> json) {
            ArrayList arrayListListOf;
            Object objM4249constructorimpl;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("categories");
            List list = obj instanceof List ? (List) obj : null;
            if (list == null) {
                arrayListListOf = CollectionsKt.listOf(InAppMessageCategoryAndroid.Transactional);
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    Companion companion = InAppMessageParamsAndroid.INSTANCE;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        String str = obj2 instanceof String ? (String) obj2 : null;
                        objM4249constructorimpl = Result.m4249constructorimpl(str != null ? InAppMessageCategoryAndroid.INSTANCE.fromJson(str) : null);
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                        objM4249constructorimpl = null;
                    }
                    InAppMessageCategoryAndroid inAppMessageCategoryAndroid = (InAppMessageCategoryAndroid) objM4249constructorimpl;
                    if (inAppMessageCategoryAndroid == null) {
                        inAppMessageCategoryAndroid = InAppMessageCategoryAndroid.UnknownInAppMessageCategoryId;
                    }
                    if (inAppMessageCategoryAndroid != null) {
                        arrayList.add(inAppMessageCategoryAndroid);
                    }
                }
                arrayListListOf = arrayList;
            }
            return new InAppMessageParamsAndroid(arrayListListOf);
        }
    }

    public final Map<String, Object> toJson() {
        ArrayList arrayList;
        List<InAppMessageCategoryAndroid> list = this.categories;
        if (list != null) {
            List<InAppMessageCategoryAndroid> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((InAppMessageCategoryAndroid) it.next()).toJson());
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return MapsKt.mapOf(TuplesKt.to("categories", arrayList));
    }
}
