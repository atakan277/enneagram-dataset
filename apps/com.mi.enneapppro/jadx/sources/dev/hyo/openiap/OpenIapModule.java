package dev.hyo.openiap;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.android.billingclient.api.AlternativeBillingOnlyAvailabilityListener;
import com.android.billingclient.api.AlternativeBillingOnlyInformationDialogListener;
import com.android.billingclient.api.AlternativeBillingOnlyReportingDetailsListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingConfig;
import com.android.billingclient.api.BillingConfigResponseListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.GetBillingChoiceInfoParams;
import com.android.billingclient.api.GetBillingConfigParams;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.UnfetchedProduct;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import dev.hyo.openiap.helpers.ActiveStoreConnection;
import dev.hyo.openiap.helpers.ActiveStoreListenerOwner;
import dev.hyo.openiap.helpers.ActiveStoreOperationCompletion;
import dev.hyo.openiap.helpers.ActiveStoreOperationRegistry;
import dev.hyo.openiap.helpers.CommonHelpersKt;
import dev.hyo.openiap.helpers.HelpersKt;
import dev.hyo.openiap.helpers.ProductManager;
import dev.hyo.openiap.helpers.ProductQueryResult;
import dev.hyo.openiap.listener.DeveloperProvidedBillingDetails;
import dev.hyo.openiap.listener.DeveloperProvidedBillingListener;
import dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener;
import dev.hyo.openiap.listener.OpenIapPurchaseErrorListener;
import dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener;
import dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener;
import dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener;
import dev.hyo.openiap.listener.UserChoiceBillingListener;
import dev.hyo.openiap.listener.UserChoiceDetails;
import dev.hyo.openiap.utils.BillingConverters;
import dev.hyo.openiap.utils.BillingResultConvertersKt;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ð\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 Ç\u00022\u00020\u00012\u00020\u0002:\u000eÇ\u0002È\u0002É\u0002Ê\u0002Ë\u0002Ì\u0002Í\u0002B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\rB\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018H\u0002J&\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001e2\u0006\u0010\u001f\u001a\u00020\u0016H\u0002J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001c2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0016H\u0002J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001c2\u0006\u0010 \u001a\u00020\u0012H\u0002J\b\u0010A\u001a\u00020BH\u0002J\u0014\u0010C\u001a\u0004\u0018\u00010\u00122\b\u0010D\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010G\u001a\u00020BH\u0002J@\u0010H\u001a\u0004\u0018\u00010F2\u0006\u0010I\u001a\u00020\u00122\"\b\u0002\u0010J\u001a\u001c\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0L\u0012\u0004\u0012\u00020B\u0018\u00010K2\b\b\u0002\u0010O\u001a\u00020\u000fH\u0002J_\u0010P\u001a\u00020B2\u0006\u0010I\u001a\u00020\u00122\u001e\u0010J\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0L\u0012\u0004\u0012\u00020B0K2\u0012\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0L2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010S2\b\b\u0002\u0010O\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010TJ\u0018\u0010U\u001a\u00020B2\u0006\u0010I\u001a\u00020\u00122\u0006\u0010R\u001a\u00020SH\u0002JH\u0010V\u001a\u0004\u0018\u00010S2\u0006\u0010I\u001a\u00020\u00122\f\u0010W\u001a\b\u0012\u0004\u0012\u00020@0X2\u0006\u0010Y\u001a\u00020@2\u001e\u0010Z\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0L\u0012\u0004\u0012\u00020B0KH\u0002J0\u0010[\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020\u00122\u001e\u0010Z\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0L\u0012\u0004\u0012\u00020B0KH\u0002J0\u0010\\\u001a\u00020B2\u0006\u0010I\u001a\u00020\u00122\u001e\u0010Z\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0L\u0012\u0004\u0012\u00020B0KH\u0002Ji\u0010]\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010L2\u0006\u0010I\u001a\u00020\u00122\u001e\u0010J\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0L\u0012\u0004\u0012\u00020B0K2\u0006\u0010_\u001a\u00020`2\u0014\u0010a\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0006\u0012\u0004\u0018\u00010@0b2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020^0\u001eH\u0002¢\u0006\u0002\bdJ\u0010\u0010e\u001a\u00020^2\u0006\u0010f\u001a\u00020@H\u0002J\u0010\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020jH\u0002J\u0010\u0010k\u001a\u00020j2\u0006\u0010i\u001a\u00020jH\u0002J\u0010\u0010l\u001a\u00020@2\u0006\u0010m\u001a\u00020nH\u0002J!\u0010o\u001a\u0004\u0018\u00010h2\u0006\u0010i\u001a\u00020j2\b\u0010p\u001a\u0004\u0018\u00010qH\u0002¢\u0006\u0002\u0010rJ\u0019\u0010s\u001a\u0004\u0018\u00010t2\b\u0010u\u001a\u0004\u0018\u00010hH\u0002¢\u0006\u0002\u0010vJ\u0010\u0010w\u001a\u00020h2\u0006\u0010x\u001a\u00020yH\u0002J\u0017\u0010z\u001a\u00020{2\b\u0010u\u001a\u0004\u0018\u00010hH\u0002¢\u0006\u0002\u0010|J%\u0010\u008e\u0001\u001a\u00020B2\u0007\u0010\u008f\u0001\u001a\u00020\"2\b\u0010I\u001a\u0004\u0018\u00010\u00122\u0007\u0010\u0090\u0001\u001a\u00020\u000fH\u0002J\u001a\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u0001*\u00030\u0093\u00012\u0007\u0010\u0094\u0001\u001a\u00020@H\u0002J$\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010M*\u00030\u0093\u00012\r\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020@0MH\u0002J$\u0010\u0098\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010M*\u00030\u0093\u00012\r\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020@0MH\u0002J+\u0010\u009a\u0001\u001a\u00030\u009b\u00012\u0007\u0010\u0094\u0001\u001a\u00020@2\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0002J\u0010\u0010±\u0001\u001a\u00020\u000fH\u0097@¢\u0006\u0003\u0010²\u0001J\u0019\u0010³\u0001\u001a\u00020\u000f2\u0007\u0010´\u0001\u001a\u00020'H\u0097@¢\u0006\u0003\u0010µ\u0001J\u0012\u0010¶\u0001\u001a\u0004\u0018\u00010@H\u0097@¢\u0006\u0003\u0010²\u0001J\u0019\u0010·\u0001\u001a\u00030¸\u00012\u0006\u0010i\u001a\u00020jH\u0096@¢\u0006\u0003\u0010¹\u0001J#\u0010º\u0001\u001a\u00030»\u00012\u0006\u0010i\u001a\u00020j2\b\u0010p\u001a\u0004\u0018\u00010qH\u0096@¢\u0006\u0003\u0010¼\u0001J#\u0010½\u0001\u001a\u00020\u000f2\u0007\u0010´\u0001\u001a\u00020'2\b\u0010 \u0001\u001a\u00030¾\u0001H\u0096@¢\u0006\u0003\u0010¿\u0001J\u0019\u0010À\u0001\u001a\u00020\u000f2\u0007\u0010´\u0001\u001a\u00020'H\u0096@¢\u0006\u0003\u0010µ\u0001J\u001b\u0010Á\u0001\u001a\u00030Â\u00012\b\u0010 \u0001\u001a\u00030Ã\u0001H\u0096@¢\u0006\u0003\u0010Ä\u0001J$\u0010Å\u0001\u001a\u00030Æ\u00012\u0007\u0010´\u0001\u001a\u00020'2\b\u0010 \u0001\u001a\u00030Ç\u0001H\u0096@¢\u0006\u0003\u0010È\u0001J&\u0010É\u0001\u001a\u00030Ê\u00012\u0007\u0010´\u0001\u001a\u00020'2\n\u0010 \u0001\u001a\u0005\u0018\u00010Ë\u0001H\u0096@¢\u0006\u0003\u0010Ì\u0001J\u000f\u0010Í\u0001\u001a\u00020B2\u0006\u0010i\u001a\u00020jJ \u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020N0M2\b\u0010Ô\u0001\u001a\u00030Õ\u0001H\u0086@¢\u0006\u0003\u0010Ö\u0001J\u0011\u0010\u0098\u0002\u001a\u00020B2\u0006\u0010R\u001a\u00020SH\u0002J\u0010\u0010\u0099\u0002\u001a\u00020@H\u0086@¢\u0006\u0003\u0010²\u0001J\u0012\u0010\u009a\u0002\u001a\u00020B2\u0007\u0010\u009b\u0002\u001a\u000205H\u0016J\u0012\u0010\u009c\u0002\u001a\u00020B2\u0007\u0010\u009b\u0002\u001a\u000205H\u0016J\u0012\u0010\u009d\u0002\u001a\u00020B2\u0007\u0010\u009b\u0002\u001a\u000207H\u0016J\u0012\u0010\u009e\u0002\u001a\u00020B2\u0007\u0010\u009b\u0002\u001a\u000207H\u0016J\u0012\u0010\u009f\u0002\u001a\u00020B2\u0007\u0010\u009b\u0002\u001a\u000209H\u0016J\u0012\u0010 \u0002\u001a\u00020B2\u0007\u0010\u009b\u0002\u001a\u000209H\u0016J\u0012\u0010¡\u0002\u001a\u00020B2\u0007\u0010\u009b\u0002\u001a\u00020;H\u0016J\u0012\u0010¢\u0002\u001a\u00020B2\u0007\u0010\u009b\u0002\u001a\u00020;H\u0016J\u0012\u0010£\u0002\u001a\u00020B2\u0007\u0010\u009b\u0002\u001a\u00020=H\u0016J\u0012\u0010¤\u0002\u001a\u00020B2\u0007\u0010\u009b\u0002\u001a\u00020=H\u0016J$\u0010¥\u0002\u001a\u00020B2\u0007\u0010¦\u0002\u001a\u00020^2\u0010\u0010§\u0002\u001a\u000b\u0012\u0005\u0012\u00030¨\u0002\u0018\u00010MH\u0016J'\u0010©\u0002\u001a\u00020B2\r\u0010§\u0002\u001a\b\u0012\u0004\u0012\u00020N0M2\r\u0010ª\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cH\u0002J'\u0010«\u0002\u001a\u00020\u000f2\r\u0010§\u0002\u001a\b\u0012\u0004\u0012\u00020N0M2\r\u0010ª\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cH\u0002JY\u0010¬\u0002\u001a\u00020B2\u0007\u0010\u00ad\u0002\u001a\u00020\u00122\r\u0010ª\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u001c2\u0007\u0010®\u0002\u001a\u00020F2\u0006\u0010R\u001a\u00020S2\u0007\u0010¯\u0002\u001a\u00020@2\u000b\b\u0002\u0010°\u0002\u001a\u0004\u0018\u00010`2\t\b\u0002\u0010±\u0002\u001a\u00020\u000fH\u0002¢\u0006\u0003\u0010²\u0002J<\u0010¥\u0002\u001a\u00020B2\u0007\u0010\u00ad\u0002\u001a\u00020\u00122\r\u0010ª\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u001c2\u0007\u0010¦\u0002\u001a\u00020^2\u0010\u0010§\u0002\u001a\u000b\u0012\u0005\u0012\u00030¨\u0002\u0018\u00010MH\u0002J\u001c\u0010³\u0002\u001a\u00020\u00122\b\u0010´\u0002\u001a\u00030µ\u00022\u0007\u0010¶\u0002\u001a\u00020\u0016H\u0002J\u0013\u0010·\u0002\u001a\u00020B2\b\u0010¸\u0002\u001a\u00030¹\u0002H\u0002J\u0014\u0010º\u0002\u001a\u00020B2\t\u0010´\u0001\u001a\u0004\u0018\u00010'H\u0016J\u0014\u0010»\u0002\u001a\u00020B2\t\u0010\u009b\u0002\u001a\u0004\u0018\u00010\bH\u0017J\u0014\u0010¼\u0002\u001a\u00020B2\t\u0010\u009b\u0002\u001a\u0004\u0018\u00010\nH\u0017J\u001d\u0010½\u0002\u001a\u00020B2\b\u0010¸\u0002\u001a\u00030¾\u00022\b\u0010 \u0001\u001a\u00030¿\u0002H\u0002J2\u0010À\u0002\u001a\u00020B2\b\u0010¸\u0002\u001a\u00030¹\u00022\u0006\u0010i\u001a\u00020j2\u0007\u0010Á\u0002\u001a\u00020h2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cH\u0002J$\u0010Â\u0002\u001a\u00020B2\b\u0010¸\u0002\u001a\u00030¹\u00022\u0006\u0010i\u001a\u00020j2\u0007\u0010Á\u0002\u001a\u00020hH\u0002J\u001d\u0010Ã\u0002\u001a\u00020B2\b\u0010Ä\u0002\u001a\u00030Å\u00022\b\u0010 \u0001\u001a\u00030Æ\u0002H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020504X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020704X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020904X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020;04X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020=04X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020@0?X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010}\u001a\b\u0012\u0004\u0012\u00020j0?X\u0082\u0004¢\u0006\u0002\n\u0000RP\u0010~\u001a9\b\u0001\u0012\u0019\u0012\u0017\u0018\u00010\u0080\u0001¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(\u0083\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000f0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`\u0085\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R6\u0010\u0089\u0001\u001a\u001e\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000f0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140Kj\u0003`\u008a\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001RP\u0010\u009e\u0001\u001a8\b\u0001\u0012\u0017\u0012\u00150\u009f\u0001¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b( \u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030¡\u00010\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`¢\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\b£\u0001\u0010\u0087\u0001RW\u0010¤\u0001\u001a?\b\u0001\u0012\u0019\u0012\u0017\u0018\u00010¥\u0001¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(¦\u0001\u0012\u0011\u0012\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`§\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\b¨\u0001\u0010\u0087\u0001R]\u0010©\u0001\u001aE\b\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020@\u0018\u00010M¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(ª\u0001\u0012\u0012\u0012\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030«\u00010M0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`¬\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\b\u00ad\u0001\u0010\u0087\u0001RV\u0010®\u0001\u001a>\b\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020@\u0018\u00010M¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(ª\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000f0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`¯\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\b°\u0001\u0010\u0087\u0001RR\u0010Î\u0001\u001a:\b\u0001\u0012\u0017\u0012\u00150Ï\u0001¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b( \u0001\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010Ð\u00010\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`Ñ\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\bÒ\u0001\u0010\u0087\u0001R\u0080\u0001\u0010×\u0001\u001ah\b\u0001\u0012-\u0012+0Nj\u0015`Ú\u0001¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(Ù\u0001¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(Ù\u0001\u0012\u0018\u0012\u0016\u0018\u00010\u000f¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(Û\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020B0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140Ø\u0001j\u0003`Ü\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010ß\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001RN\u0010à\u0001\u001a6\b\u0001\u0012\u0016\u0012\u00140@¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(á\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000f0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`â\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\bã\u0001\u0010\u0087\u0001RN\u0010ä\u0001\u001a6\b\u0001\u0012\u0016\u0012\u00140@¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(á\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000f0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`å\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\bæ\u0001\u0010\u0087\u0001RQ\u0010ç\u0001\u001a9\b\u0001\u0012\u0019\u0012\u0017\u0018\u00010è\u0001¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(¦\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020B0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`é\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\bê\u0001\u0010\u0087\u0001R6\u0010ë\u0001\u001a\u001e\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020B0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140Kj\u0003`ì\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u008d\u0001\u001a\u0006\bí\u0001\u0010\u008c\u0001RZ\u0010î\u0001\u001a8\b\u0001\u0012\u0017\u0012\u00150ï\u0001¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(¦\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030ð\u00010\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`ñ\u00018\u0016X\u0097\u0004¢\u0006\u0015\n\u0003\u0010\u0088\u0001\u0012\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010\u0087\u0001RP\u0010õ\u0001\u001a8\b\u0001\u0012\u0017\u0012\u00150ï\u0001¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(¦\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030ð\u00010\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`ö\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\b÷\u0001\u0010\u0087\u0001RP\u0010ø\u0001\u001a8\b\u0001\u0012\u0017\u0012\u00150ù\u0001¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(¦\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030ú\u00010\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`û\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010\u0088\u0001\u001a\u0006\bü\u0001\u0010\u0087\u0001R/\u0010ý\u0001\u001a\u001f\b\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030þ\u00010\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140Kj\u0003`ÿ\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u008d\u0001RI\u0010\u0080\u0002\u001a9\b\u0001\u0012\u0019\u0012\u0017\u0018\u00010\u0081\u0002¢\u0006\u000f\b\u0081\u0001\u0012\n\b\u0082\u0001\u0012\u0005\b\b(¦\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020N0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u007fj\u0003`\u0082\u0002X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0088\u0001R.\u0010\u0083\u0002\u001a\u001e\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020N0\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140Kj\u0003`\u0084\u0002X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u008d\u0001R/\u0010\u0085\u0002\u001a\u001f\b\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0086\u00020\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140Kj\u0003`\u0087\u0002X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u008d\u0001R/\u0010\u0088\u0002\u001a\u001f\b\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00020\u0084\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140Kj\u0003`\u008a\u0002X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u008d\u0001R\u0018\u0010\u008b\u0002\u001a\u00030\u008c\u0002X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002R \u0010\u008f\u0002\u001a\u00030\u0090\u0002X\u0096\u0004¢\u0006\u0012\n\u0000\u0012\u0006\b\u0091\u0002\u0010ó\u0001\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0018\u0010\u0094\u0002\u001a\u00030\u0095\u0002X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002¨\u0006Î\u0002"}, d2 = {"Ldev/hyo/openiap/OpenIapModule;", "Ldev/hyo/openiap/OpenIapProtocol;", "Lcom/android/billingclient/api/PurchasesUpdatedListener;", "context", "Landroid/content/Context;", "alternativeBillingMode", "Ldev/hyo/openiap/AlternativeBillingMode;", "userChoiceBillingListener", "Ldev/hyo/openiap/listener/UserChoiceBillingListener;", "developerProvidedBillingListener", "Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;", "<init>", "(Landroid/content/Context;Ldev/hyo/openiap/AlternativeBillingMode;Ldev/hyo/openiap/listener/UserChoiceBillingListener;Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;)V", "(Landroid/content/Context;)V", "enableAlternativeBilling", "", "(Landroid/content/Context;Z)V", "billingClient", "Lcom/android/billingclient/api/BillingClient;", "connectionLifecycleLock", "", "connectionGeneration", "", "currentStoreConnection", "Ldev/hyo/openiap/helpers/ActiveStoreConnection;", "activeOperations", "Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry;", "listenerOwner", "Ldev/hyo/openiap/helpers/ActiveStoreListenerOwner;", "source", "Lkotlin/Function0;", "generation", "client", "connectionAttempt", "Ldev/hyo/openiap/OpenIapModule$ConnectionAttempt;", "defaultAlternativeBillingMode", "activeAlternativeBillingMode", "currentActivityRef", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler$delegate", "Lkotlin/Lazy;", "productManager", "Ldev/hyo/openiap/helpers/ProductManager;", "gson", "Lcom/google/gson/Gson;", "fallbackActivity", "purchaseUpdateListeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;", "purchaseErrorListeners", "Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;", "userChoiceBillingListeners", "Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;", "developerProvidedBillingListeners", "Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;", "subscriptionBillingIssueListeners", "Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;", "emittedBillingIssueTokens", "", "", "resetConnectionStateLocked", "", "replaceBillingClientLocked", "next", "pendingPurchase", "Ldev/hyo/openiap/OpenIapModule$PendingPurchaseSnapshot;", "clearPurchaseStateLocked", "claimPurchaseCallback", "expectedClient", "expectedCallback", "Lkotlin/Function1;", "Lkotlin/Result;", "", "Ldev/hyo/openiap/Purchase;", "requireLaunched", "finishPurchaseCallback", "result", "error", "Ldev/hyo/openiap/OpenIapError;", "(Lcom/android/billingclient/api/BillingClient;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ldev/hyo/openiap/OpenIapError;Z)V", "failPurchaseCallbackForClient", "installPurchaseCallback", "requestedSkus", "", "requestedProductType", "callback", "ownsPurchaseCallback", "clearPurchaseCallback", "launchPurchaseFlowIfOwned", "Lcom/android/billingclient/api/BillingResult;", "launchStartedAtMillis", "", "selectedBasePlanIdsBySku", "", "launch", "launchPurchaseFlowIfOwned-sCOTV0A", "billingResultError", "message", "billingProgramToConstant", "", "program", "Ldev/hyo/openiap/BillingProgramAndroid;", "billingChoiceProgramOrDefault", "billingChoiceImageLayoutConstant", "layout", "Ldev/hyo/openiap/BillingChoiceImageLayoutAndroid;", "developerBillingTypeConstant", "developerBillingType", "Ldev/hyo/openiap/DeveloperBillingTypeAndroid;", "(Ldev/hyo/openiap/BillingProgramAndroid;Ldev/hyo/openiap/DeveloperBillingTypeAndroid;)Ljava/lang/Integer;", "billingChoiceScreenTypeFromConstant", "Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;", "value", "(Ljava/lang/Integer;)Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;", "inAppMessageCategoryToConstant", "category", "Ldev/hyo/openiap/InAppMessageCategoryAndroid;", "inAppMessageResponseCodeFromConstant", "Ldev/hyo/openiap/InAppMessageResponseCodeAndroid;", "(Ljava/lang/Integer;)Ldev/hyo/openiap/InAppMessageResponseCodeAndroid;", "pendingBillingPrograms", "initConnection", "Lkotlin/Function2;", "Ldev/hyo/openiap/InitConnectionConfig;", "Lkotlin/ParameterName;", "name", "config", "Lkotlin/coroutines/Continuation;", "Ldev/hyo/openiap/MutationInitConnectionHandler;", "getInitConnection", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "endConnection", "Ldev/hyo/openiap/MutationEndConnectionHandler;", "getEndConnection", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "finishConnectionAttempt", "attempt", "connected", "unfetchedStatus", "Ldev/hyo/openiap/OpenIapModule$UnfetchedStatus;", "Ldev/hyo/openiap/helpers/ProductQueryResult;", "productId", "toInAppProducts", "Ldev/hyo/openiap/ProductAndroid;", "skus", "toSubscriptionProducts", "Ldev/hyo/openiap/ProductSubscriptionAndroid;", "unavailableAllProduct", "Ldev/hyo/openiap/ProductOrSubscription;", "inAppResult", "subscriptionsResult", "fetchProducts", "Ldev/hyo/openiap/ProductRequest;", "params", "Ldev/hyo/openiap/FetchProductsResult;", "Ldev/hyo/openiap/QueryFetchProductsHandler;", "getFetchProducts", "getAvailablePurchases", "Ldev/hyo/openiap/PurchaseOptions;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Ldev/hyo/openiap/QueryGetAvailablePurchasesHandler;", "getGetAvailablePurchases", "getActiveSubscriptions", "subscriptionIds", "Ldev/hyo/openiap/ActiveSubscription;", "Ldev/hyo/openiap/QueryGetActiveSubscriptionsHandler;", "getGetActiveSubscriptions", "hasActiveSubscriptions", "Ldev/hyo/openiap/QueryHasActiveSubscriptionsHandler;", "getHasActiveSubscriptions", "checkAlternativeBillingAvailability", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showAlternativeBillingInformationDialog", "activity", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAlternativeBillingReportingToken", "isBillingProgramAvailable", "Ldev/hyo/openiap/BillingProgramAvailabilityResultAndroid;", "(Ldev/hyo/openiap/BillingProgramAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createBillingProgramReportingDetails", "Ldev/hyo/openiap/BillingProgramReportingDetailsAndroid;", "(Ldev/hyo/openiap/BillingProgramAndroid;Ldev/hyo/openiap/DeveloperBillingTypeAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchExternalLink", "Ldev/hyo/openiap/LaunchExternalLinkParamsAndroid;", "(Landroid/app/Activity;Ldev/hyo/openiap/LaunchExternalLinkParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openRedeemOfferCode", "getBillingChoiceInfo", "Ldev/hyo/openiap/BillingChoiceInfoAndroid;", "Ldev/hyo/openiap/GetBillingChoiceInfoParamsAndroid;", "(Ldev/hyo/openiap/GetBillingChoiceInfoParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showBillingProgramInformationDialog", "Ldev/hyo/openiap/BillingResultAndroid;", "Ldev/hyo/openiap/BillingProgramInformationDialogParamsAndroid;", "(Landroid/app/Activity;Ldev/hyo/openiap/BillingProgramInformationDialogParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showInAppMessages", "Ldev/hyo/openiap/InAppMessageResultAndroid;", "Ldev/hyo/openiap/InAppMessageParamsAndroid;", "(Landroid/app/Activity;Ldev/hyo/openiap/InAppMessageParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableBillingProgram", "requestPurchase", "Ldev/hyo/openiap/RequestPurchaseProps;", "Ldev/hyo/openiap/RequestPurchaseResult;", "Ldev/hyo/openiap/MutationRequestPurchaseHandler;", "getRequestPurchase", "getAvailableItems", "type", "Ldev/hyo/openiap/ProductQueryType;", "(Ldev/hyo/openiap/ProductQueryType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishTransaction", "Lkotlin/Function3;", FirebaseAnalytics.Event.PURCHASE, "Ldev/hyo/openiap/PurchaseInput;", "isConsumable", "Ldev/hyo/openiap/MutationFinishTransactionHandler;", "getFinishTransaction", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function3;", "acknowledgePurchaseAndroid", "purchaseToken", "Ldev/hyo/openiap/MutationAcknowledgePurchaseAndroidHandler;", "getAcknowledgePurchaseAndroid", "consumePurchaseAndroid", "Ldev/hyo/openiap/MutationConsumePurchaseAndroidHandler;", "getConsumePurchaseAndroid", "deepLinkToSubscriptions", "Ldev/hyo/openiap/DeepLinkOptions;", "Ldev/hyo/openiap/MutationDeepLinkToSubscriptionsHandler;", "getDeepLinkToSubscriptions", "restorePurchases", "Ldev/hyo/openiap/MutationRestorePurchasesHandler;", "getRestorePurchases", "validateReceipt", "Ldev/hyo/openiap/VerifyPurchaseProps;", "Ldev/hyo/openiap/VerifyPurchaseResult;", "Ldev/hyo/openiap/MutationValidateReceiptHandler;", "getValidateReceipt$annotations", "()V", "getValidateReceipt", "verifyPurchase", "Ldev/hyo/openiap/MutationVerifyPurchaseHandler;", "getVerifyPurchase", "verifyPurchaseWithProvider", "Ldev/hyo/openiap/VerifyPurchaseWithProviderProps;", "Ldev/hyo/openiap/VerifyPurchaseWithProviderResult;", "Ldev/hyo/openiap/MutationVerifyPurchaseWithProviderHandler;", "getVerifyPurchaseWithProvider", "purchaseError", "Ldev/hyo/openiap/PurchaseError;", "Ldev/hyo/openiap/SubscriptionPurchaseErrorHandler;", "purchaseUpdated", "Ldev/hyo/openiap/PurchaseUpdatedListenerOptions;", "Ldev/hyo/openiap/SubscriptionPurchaseUpdatedHandler;", "subscriptionBillingIssue", "Ldev/hyo/openiap/SubscriptionSubscriptionBillingIssueHandler;", "userChoiceBillingAndroid", "Ldev/hyo/openiap/UserChoiceBillingDetails;", "Ldev/hyo/openiap/SubscriptionUserChoiceBillingAndroidHandler;", "developerProvidedBillingAndroid", "Ldev/hyo/openiap/DeveloperProvidedBillingDetailsAndroid;", "Ldev/hyo/openiap/SubscriptionDeveloperProvidedBillingAndroidHandler;", "queryHandlers", "Ldev/hyo/openiap/QueryHandlers;", "getQueryHandlers", "()Ldev/hyo/openiap/QueryHandlers;", "mutationHandlers", "Ldev/hyo/openiap/MutationHandlers;", "getMutationHandlers$annotations", "getMutationHandlers", "()Ldev/hyo/openiap/MutationHandlers;", "subscriptionHandlers", "Ldev/hyo/openiap/SubscriptionHandlers;", "getSubscriptionHandlers", "()Ldev/hyo/openiap/SubscriptionHandlers;", "emitPurchaseError", "getStorefront", "addPurchaseUpdateListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "removePurchaseUpdateListener", "addPurchaseErrorListener", "removePurchaseErrorListener", "addUserChoiceBillingListener", "removeUserChoiceBillingListener", "addDeveloperProvidedBillingListener", "removeDeveloperProvidedBillingListener", "addSubscriptionBillingIssueListener", "removeSubscriptionBillingIssueListener", InAppPurchaseConstants.METHOD_ON_PURCHASES_UPDATED, "billingResult", "purchases", "Lcom/android/billingclient/api/Purchase;", "notifySuspendedSubscriptions", "owner", "deliverPurchasesIfActive", "reconcilePurchaseFlowError", "sourceClient", "pendingRequest", "reason", "purchasedSinceMillis", "deliverIfRequestCompletedElsewhere", "(Lcom/android/billingclient/api/BillingClient;Ldev/hyo/openiap/helpers/ActiveStoreListenerOwner;Ldev/hyo/openiap/OpenIapModule$PendingPurchaseSnapshot;Ldev/hyo/openiap/OpenIapError;Ljava/lang/String;Ljava/lang/Double;Z)V", "buildBillingClient", "configuration", "Ldev/hyo/openiap/OpenIapModule$BillingConnectionConfiguration;", "sourceGeneration", "enableAutoServiceReconnectionIfAvailable", "builder", "Lcom/android/billingclient/api/BillingClient$Builder;", "setActivity", "setUserChoiceBillingListener", "setDeveloperProvidedBillingListener", "applySubscriptionProductReplacementParams", "Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams$Builder;", "Ldev/hyo/openiap/SubscriptionProductReplacementParamsAndroid;", "enableBillingProgramWithDeveloperListener", "programConstant", "enableBillingProgramWithoutDeveloperListener", "applyDeveloperBillingOption", "flowBuilder", "Lcom/android/billingclient/api/BillingFlowParams$Builder;", "Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;", "Companion", "BillingConnectionConfiguration", "ConnectionAttempt", "ConnectionStart", "ConnectionEnd", "PendingPurchaseSnapshot", "UnfetchedStatus", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OpenIapModule implements OpenIapProtocol, PurchasesUpdatedListener {
    private static final int AMBIGUOUS_PURCHASE_QUERY_MAX_ATTEMPTS = 3;
    private static final long AMBIGUOUS_PURCHASE_QUERY_RETRY_DELAY_MILLIS = 500;
    private static final String TAG = "OpenIapModule";
    private final Function2<String, Continuation<? super Boolean>, Object> acknowledgePurchaseAndroid;
    private volatile AlternativeBillingMode activeAlternativeBillingMode;
    private final ActiveStoreOperationRegistry<BillingClient> activeOperations;
    private volatile BillingClient billingClient;
    private ConnectionAttempt connectionAttempt;
    private long connectionGeneration;
    private final Object connectionLifecycleLock;
    private final Function2<String, Continuation<? super Boolean>, Object> consumePurchaseAndroid;
    private final Context context;
    private WeakReference<Activity> currentActivityRef;
    private final Function2<DeepLinkOptions, Continuation<? super Unit>, Object> deepLinkToSubscriptions;
    private final AlternativeBillingMode defaultAlternativeBillingMode;
    private final Function1<Continuation<? super DeveloperProvidedBillingDetailsAndroid>, Object> developerProvidedBillingAndroid;
    private volatile DeveloperProvidedBillingListener developerProvidedBillingListener;
    private final CopyOnWriteArraySet<OpenIapDeveloperProvidedBillingListener> developerProvidedBillingListeners;
    private final Set<String> emittedBillingIssueTokens;
    private final Function1<Continuation<? super Boolean>, Object> endConnection;
    private final Activity fallbackActivity;
    private final Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> fetchProducts;
    private final Function3<Purchase, Boolean, Continuation<? super Unit>, Object> finishTransaction;
    private final Function2<List<String>, Continuation<? super List<ActiveSubscription>>, Object> getActiveSubscriptions;
    private final Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> getAvailablePurchases;
    private final Gson gson;
    private final Function2<List<String>, Continuation<? super Boolean>, Object> hasActiveSubscriptions;
    private final Function2<InitConnectionConfig, Continuation<? super Boolean>, Object> initConnection;

    /* JADX INFO: renamed from: mainHandler$delegate, reason: from kotlin metadata */
    private final Lazy mainHandler;
    private final MutationHandlers mutationHandlers;
    private final Set<BillingProgramAndroid> pendingBillingPrograms;
    private PendingPurchaseSnapshot pendingPurchase;
    private final ProductManager productManager;
    private final Function1<Continuation<? super PurchaseError>, Object> purchaseError;
    private final CopyOnWriteArraySet<OpenIapPurchaseErrorListener> purchaseErrorListeners;
    private final CopyOnWriteArraySet<OpenIapPurchaseUpdateListener> purchaseUpdateListeners;
    private final Function2<PurchaseUpdatedListenerOptions, Continuation<? super Purchase>, Object> purchaseUpdated;
    private final QueryHandlers queryHandlers;
    private final Function2<RequestPurchaseProps, Continuation<? super RequestPurchaseResult>, Object> requestPurchase;
    private final Function1<Continuation<? super Unit>, Object> restorePurchases;
    private final Function1<Continuation<? super Purchase>, Object> subscriptionBillingIssue;
    private final CopyOnWriteArraySet<OpenIapSubscriptionBillingIssueListener> subscriptionBillingIssueListeners;
    private final SubscriptionHandlers subscriptionHandlers;
    private final Function1<Continuation<? super UserChoiceBillingDetails>, Object> userChoiceBillingAndroid;
    private volatile UserChoiceBillingListener userChoiceBillingListener;
    private final CopyOnWriteArraySet<OpenIapUserChoiceBillingListener> userChoiceBillingListeners;
    private final Function2<VerifyPurchaseProps, Continuation<? super VerifyPurchaseResult>, Object> validateReceipt;
    private final Function2<VerifyPurchaseProps, Continuation<? super VerifyPurchaseResult>, Object> verifyPurchase;
    private final Function2<VerifyPurchaseWithProviderProps, Continuation<? super VerifyPurchaseWithProviderResult>, Object> verifyPurchaseWithProvider;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[BillingProgramAndroid.values().length];
            try {
                iArr[BillingProgramAndroid.ExternalContentLink.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BillingProgramAndroid.ExternalOffer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BillingProgramAndroid.ExternalPayments.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BillingProgramAndroid.BillingChoice.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BillingProgramAndroid.UserChoiceBilling.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BillingProgramAndroid.Unspecified.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BillingChoiceImageLayoutAndroid.values().length];
            try {
                iArr2[BillingChoiceImageLayoutAndroid.RectangularFourByOne.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[BillingChoiceImageLayoutAndroid.RectangularThreeByOne.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[BillingChoiceImageLayoutAndroid.RectangularTwoByTwo.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DeveloperBillingTypeAndroid.values().length];
            try {
                iArr3[DeveloperBillingTypeAndroid.InApp.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[DeveloperBillingTypeAndroid.ExternalLink.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[DeveloperBillingTypeAndroid.DeveloperBillingTypeUnspecified.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[InAppMessageCategoryAndroid.values().length];
            try {
                iArr4[InAppMessageCategoryAndroid.UnknownInAppMessageCategoryId.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[InAppMessageCategoryAndroid.Transactional.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[AlternativeBillingMode.values().length];
            try {
                iArr5[AlternativeBillingMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[AlternativeBillingMode.USER_CHOICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr5[AlternativeBillingMode.ALTERNATIVE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[DeveloperBillingLaunchModeAndroid.values().length];
            try {
                iArr6[DeveloperBillingLaunchModeAndroid.LaunchInExternalBrowserOrApp.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr6[DeveloperBillingLaunchModeAndroid.CallerWillLaunchLink.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr6[DeveloperBillingLaunchModeAndroid.Unspecified.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    public static /* synthetic */ void getMutationHandlers$annotations() {
    }

    @Deprecated(message = "Use verifyPurchase instead. Scheduled for removal in OpenIAP 3.0.")
    public static /* synthetic */ void getValidateReceipt$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BillingClient listenerOwner$lambda$1(BillingClient billingClient) {
        return billingClient;
    }

    @Deprecated(message = "Construct OpenIapModule(context), pass InitConnectionConfig(enableBillingProgramAndroid = ...) to initConnection, and register billing listeners with add/remove APIs. Scheduled for removal in OpenIAP 3.0.")
    public OpenIapModule(Context context, AlternativeBillingMode alternativeBillingMode, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(alternativeBillingMode, "alternativeBillingMode");
        this.context = context;
        this.userChoiceBillingListener = userChoiceBillingListener;
        this.developerProvidedBillingListener = developerProvidedBillingListener;
        Object obj = new Object();
        this.connectionLifecycleLock = obj;
        this.activeOperations = new ActiveStoreOperationRegistry<>(obj, new Function0() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.currentStoreConnection();
            }
        });
        this.defaultAlternativeBillingMode = alternativeBillingMode;
        this.activeAlternativeBillingMode = AlternativeBillingMode.NONE;
        this.mainHandler = LazyKt.lazy(new Function0() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenIapModule.mainHandler_delegate$lambda$3();
            }
        });
        this.productManager = new ProductManager();
        this.gson = new Gson();
        this.fallbackActivity = context instanceof Activity ? (Activity) context : null;
        this.purchaseUpdateListeners = new CopyOnWriteArraySet<>();
        this.purchaseErrorListeners = new CopyOnWriteArraySet<>();
        this.userChoiceBillingListeners = new CopyOnWriteArraySet<>();
        this.developerProvidedBillingListeners = new CopyOnWriteArraySet<>();
        this.subscriptionBillingIssueListeners = new CopyOnWriteArraySet<>();
        Set<String> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        this.emittedBillingIssueTokens = setNewSetFromMap;
        this.pendingBillingPrograms = new LinkedHashSet();
        this.initConnection = new OpenIapModule$initConnection$1(this, null);
        this.endConnection = new OpenIapModule$endConnection$1(this, null);
        this.fetchProducts = new OpenIapModule$fetchProducts$1(this, null);
        this.getAvailablePurchases = new OpenIapModule$getAvailablePurchases$1(this, null);
        this.getActiveSubscriptions = new OpenIapModule$getActiveSubscriptions$1(this, null);
        this.hasActiveSubscriptions = new OpenIapModule$hasActiveSubscriptions$1(this, null);
        this.requestPurchase = new OpenIapModule$requestPurchase$1(this, null);
        this.finishTransaction = new OpenIapModule$finishTransaction$1(this, null);
        this.acknowledgePurchaseAndroid = new OpenIapModule$acknowledgePurchaseAndroid$1(this, null);
        this.consumePurchaseAndroid = new OpenIapModule$consumePurchaseAndroid$1(this, null);
        this.deepLinkToSubscriptions = new OpenIapModule$deepLinkToSubscriptions$1(this, null);
        this.restorePurchases = new OpenIapModule$restorePurchases$1(this, null);
        this.validateReceipt = new OpenIapModule$validateReceipt$1(this, null);
        this.verifyPurchase = new OpenIapModule$verifyPurchase$1(null);
        this.verifyPurchaseWithProvider = new OpenIapModule$verifyPurchaseWithProvider$1(null);
        OpenIapModule$purchaseError$1 openIapModule$purchaseError$1 = new OpenIapModule$purchaseError$1(this, null);
        this.purchaseError = openIapModule$purchaseError$1;
        OpenIapModule$purchaseUpdated$1 openIapModule$purchaseUpdated$1 = new OpenIapModule$purchaseUpdated$1(this, null);
        this.purchaseUpdated = openIapModule$purchaseUpdated$1;
        OpenIapModule$subscriptionBillingIssue$1 openIapModule$subscriptionBillingIssue$1 = new OpenIapModule$subscriptionBillingIssue$1(this, null);
        this.subscriptionBillingIssue = openIapModule$subscriptionBillingIssue$1;
        OpenIapModule$userChoiceBillingAndroid$1 openIapModule$userChoiceBillingAndroid$1 = new OpenIapModule$userChoiceBillingAndroid$1(this, null);
        this.userChoiceBillingAndroid = openIapModule$userChoiceBillingAndroid$1;
        OpenIapModule$developerProvidedBillingAndroid$1 openIapModule$developerProvidedBillingAndroid$1 = new OpenIapModule$developerProvidedBillingAndroid$1(this, null);
        this.developerProvidedBillingAndroid = openIapModule$developerProvidedBillingAndroid$1;
        this.queryHandlers = new QueryHandlers(null, null, getFetchProducts(), getGetActiveSubscriptions(), null, null, getGetAvailablePurchases(), new OpenIapModule$queryHandlers$1(this, null), null, null, null, null, new OpenIapModule$queryHandlers$2(this, null), null, null, getHasActiveSubscriptions(), null, null, null, null, null, null, 4157235, null);
        this.mutationHandlers = new MutationHandlers(getAcknowledgePurchaseAndroid(), null, new OpenIapModule$mutationHandlers$1(this, null), null, getConsumePurchaseAndroid(), new OpenIapModule$mutationHandlers$2(this, null), new OpenIapModule$mutationHandlers$3(this, null), getDeepLinkToSubscriptions(), getEndConnection(), getFinishTransaction(), getInitConnection(), new OpenIapModule$mutationHandlers$4(this, null), new OpenIapModule$mutationHandlers$5(this, null), new OpenIapModule$mutationHandlers$6(this, null), null, null, null, getRequestPurchase(), null, getRestorePurchases(), new OpenIapModule$mutationHandlers$7(this, null), new OpenIapModule$mutationHandlers$8(this, null), null, new OpenIapModule$mutationHandlers$9(this, null), null, null, getValidateReceipt(), getVerifyPurchase(), getVerifyPurchaseWithProvider(), 54902794, null);
        this.subscriptionHandlers = new SubscriptionHandlers(openIapModule$developerProvidedBillingAndroid$1, null, openIapModule$purchaseError$1, openIapModule$purchaseUpdated$1, openIapModule$subscriptionBillingIssue$1, openIapModule$userChoiceBillingAndroid$1, 2, null);
    }

    public /* synthetic */ OpenIapModule(Context context, AlternativeBillingMode alternativeBillingMode, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? AlternativeBillingMode.NONE : alternativeBillingMode, (i & 4) != 0 ? null : userChoiceBillingListener, (i & 8) != 0 ? null : developerProvidedBillingListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenIapModule(Context context) {
        this(context, AlternativeBillingMode.NONE, null, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Construct OpenIapModule(context), then pass InitConnectionConfig(enableBillingProgramAndroid = BillingProgramAndroid.ExternalOffer) to initConnection when enabled. Scheduled for removal in OpenIAP 3.0.")
    public OpenIapModule(Context context, boolean z) {
        this(context, z ? AlternativeBillingMode.ALTERNATIVE_ONLY : AlternativeBillingMode.NONE, null, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActiveStoreConnection<BillingClient> currentStoreConnection() {
        return new ActiveStoreConnection<>(this.billingClient, this.connectionGeneration);
    }

    private final ActiveStoreListenerOwner<BillingClient> listenerOwner(Function0<? extends BillingClient> source, long generation) {
        return new ActiveStoreListenerOwner<>(this.connectionLifecycleLock, new AnonymousClass1(this), source, generation);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$listenerOwner$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<ActiveStoreConnection<BillingClient>> {
        AnonymousClass1(Object obj) {
            super(0, obj, OpenIapModule.class, "currentStoreConnection", "currentStoreConnection()Ldev/hyo/openiap/helpers/ActiveStoreConnection;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ActiveStoreConnection<BillingClient> invoke() {
            return ((OpenIapModule) this.receiver).currentStoreConnection();
        }
    }

    private final ActiveStoreListenerOwner<BillingClient> listenerOwner(final BillingClient client, long generation) {
        return listenerOwner(new Function0() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenIapModule.listenerOwner$lambda$1(client);
            }
        }, generation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActiveStoreListenerOwner<BillingClient> listenerOwner(BillingClient client) {
        ActiveStoreListenerOwner<BillingClient> activeStoreListenerOwnerListenerOwner;
        synchronized (this.connectionLifecycleLock) {
            activeStoreListenerOwnerListenerOwner = listenerOwner(client, this.connectionGeneration);
        }
        return activeStoreListenerOwnerListenerOwner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Ldev/hyo/openiap/OpenIapModule$BillingConnectionConfiguration;", "", "alternativeBillingMode", "Ldev/hyo/openiap/AlternativeBillingMode;", "billingPrograms", "", "Ldev/hyo/openiap/BillingProgramAndroid;", "billingChoiceScreenType", "Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;", "<init>", "(Ldev/hyo/openiap/AlternativeBillingMode;Ljava/util/Set;Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;)V", "getAlternativeBillingMode", "()Ldev/hyo/openiap/AlternativeBillingMode;", "getBillingPrograms", "()Ljava/util/Set;", "getBillingChoiceScreenType", "()Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class BillingConnectionConfiguration {
        private final AlternativeBillingMode alternativeBillingMode;
        private final BillingChoiceScreenTypeAndroid billingChoiceScreenType;
        private final Set<BillingProgramAndroid> billingPrograms;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BillingConnectionConfiguration copy$default(BillingConnectionConfiguration billingConnectionConfiguration, AlternativeBillingMode alternativeBillingMode, Set set, BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid, int i, Object obj) {
            if ((i & 1) != 0) {
                alternativeBillingMode = billingConnectionConfiguration.alternativeBillingMode;
            }
            if ((i & 2) != 0) {
                set = billingConnectionConfiguration.billingPrograms;
            }
            if ((i & 4) != 0) {
                billingChoiceScreenTypeAndroid = billingConnectionConfiguration.billingChoiceScreenType;
            }
            return billingConnectionConfiguration.copy(alternativeBillingMode, set, billingChoiceScreenTypeAndroid);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AlternativeBillingMode getAlternativeBillingMode() {
            return this.alternativeBillingMode;
        }

        public final Set<BillingProgramAndroid> component2() {
            return this.billingPrograms;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final BillingChoiceScreenTypeAndroid getBillingChoiceScreenType() {
            return this.billingChoiceScreenType;
        }

        public final BillingConnectionConfiguration copy(AlternativeBillingMode alternativeBillingMode, Set<? extends BillingProgramAndroid> billingPrograms, BillingChoiceScreenTypeAndroid billingChoiceScreenType) {
            Intrinsics.checkNotNullParameter(alternativeBillingMode, "alternativeBillingMode");
            Intrinsics.checkNotNullParameter(billingPrograms, "billingPrograms");
            Intrinsics.checkNotNullParameter(billingChoiceScreenType, "billingChoiceScreenType");
            return new BillingConnectionConfiguration(alternativeBillingMode, billingPrograms, billingChoiceScreenType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BillingConnectionConfiguration)) {
                return false;
            }
            BillingConnectionConfiguration billingConnectionConfiguration = (BillingConnectionConfiguration) other;
            return this.alternativeBillingMode == billingConnectionConfiguration.alternativeBillingMode && Intrinsics.areEqual(this.billingPrograms, billingConnectionConfiguration.billingPrograms) && this.billingChoiceScreenType == billingConnectionConfiguration.billingChoiceScreenType;
        }

        public int hashCode() {
            return (((this.alternativeBillingMode.hashCode() * 31) + this.billingPrograms.hashCode()) * 31) + this.billingChoiceScreenType.hashCode();
        }

        public String toString() {
            return "BillingConnectionConfiguration(alternativeBillingMode=" + this.alternativeBillingMode + ", billingPrograms=" + this.billingPrograms + ", billingChoiceScreenType=" + this.billingChoiceScreenType + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public BillingConnectionConfiguration(AlternativeBillingMode alternativeBillingMode, Set<? extends BillingProgramAndroid> billingPrograms, BillingChoiceScreenTypeAndroid billingChoiceScreenType) {
            Intrinsics.checkNotNullParameter(alternativeBillingMode, "alternativeBillingMode");
            Intrinsics.checkNotNullParameter(billingPrograms, "billingPrograms");
            Intrinsics.checkNotNullParameter(billingChoiceScreenType, "billingChoiceScreenType");
            this.alternativeBillingMode = alternativeBillingMode;
            this.billingPrograms = billingPrograms;
            this.billingChoiceScreenType = billingChoiceScreenType;
        }

        public final AlternativeBillingMode getAlternativeBillingMode() {
            return this.alternativeBillingMode;
        }

        public final Set<BillingProgramAndroid> getBillingPrograms() {
            return this.billingPrograms;
        }

        public final BillingChoiceScreenTypeAndroid getBillingChoiceScreenType() {
            return this.billingChoiceScreenType;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Ldev/hyo/openiap/OpenIapModule$ConnectionAttempt;", "", "generation", "", "configuration", "Ldev/hyo/openiap/OpenIapModule$BillingConnectionConfiguration;", "pendingPrograms", "", "Ldev/hyo/openiap/BillingProgramAndroid;", "completion", "Lkotlinx/coroutines/CompletableDeferred;", "", "<init>", "(JLdev/hyo/openiap/OpenIapModule$BillingConnectionConfiguration;Ljava/util/Set;Lkotlinx/coroutines/CompletableDeferred;)V", "getGeneration", "()J", "getConfiguration", "()Ldev/hyo/openiap/OpenIapModule$BillingConnectionConfiguration;", "getPendingPrograms", "()Ljava/util/Set;", "getCompletion", "()Lkotlinx/coroutines/CompletableDeferred;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class ConnectionAttempt {
        private final CompletableDeferred<Boolean> completion;
        private final BillingConnectionConfiguration configuration;
        private final long generation;
        private final Set<BillingProgramAndroid> pendingPrograms;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ConnectionAttempt copy$default(ConnectionAttempt connectionAttempt, long j, BillingConnectionConfiguration billingConnectionConfiguration, Set set, CompletableDeferred completableDeferred, int i, Object obj) {
            if ((i & 1) != 0) {
                j = connectionAttempt.generation;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                billingConnectionConfiguration = connectionAttempt.configuration;
            }
            BillingConnectionConfiguration billingConnectionConfiguration2 = billingConnectionConfiguration;
            if ((i & 4) != 0) {
                set = connectionAttempt.pendingPrograms;
            }
            Set set2 = set;
            if ((i & 8) != 0) {
                completableDeferred = connectionAttempt.completion;
            }
            return connectionAttempt.copy(j2, billingConnectionConfiguration2, set2, completableDeferred);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BillingConnectionConfiguration getConfiguration() {
            return this.configuration;
        }

        public final Set<BillingProgramAndroid> component3() {
            return this.pendingPrograms;
        }

        public final CompletableDeferred<Boolean> component4() {
            return this.completion;
        }

        public final ConnectionAttempt copy(long generation, BillingConnectionConfiguration configuration, Set<? extends BillingProgramAndroid> pendingPrograms, CompletableDeferred<Boolean> completion) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(pendingPrograms, "pendingPrograms");
            Intrinsics.checkNotNullParameter(completion, "completion");
            return new ConnectionAttempt(generation, configuration, pendingPrograms, completion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConnectionAttempt)) {
                return false;
            }
            ConnectionAttempt connectionAttempt = (ConnectionAttempt) other;
            return this.generation == connectionAttempt.generation && Intrinsics.areEqual(this.configuration, connectionAttempt.configuration) && Intrinsics.areEqual(this.pendingPrograms, connectionAttempt.pendingPrograms) && Intrinsics.areEqual(this.completion, connectionAttempt.completion);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.generation) * 31) + this.configuration.hashCode()) * 31) + this.pendingPrograms.hashCode()) * 31) + this.completion.hashCode();
        }

        public String toString() {
            return "ConnectionAttempt(generation=" + this.generation + ", configuration=" + this.configuration + ", pendingPrograms=" + this.pendingPrograms + ", completion=" + this.completion + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ConnectionAttempt(long j, BillingConnectionConfiguration configuration, Set<? extends BillingProgramAndroid> pendingPrograms, CompletableDeferred<Boolean> completion) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(pendingPrograms, "pendingPrograms");
            Intrinsics.checkNotNullParameter(completion, "completion");
            this.generation = j;
            this.configuration = configuration;
            this.pendingPrograms = pendingPrograms;
            this.completion = completion;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final BillingConnectionConfiguration getConfiguration() {
            return this.configuration;
        }

        public final Set<BillingProgramAndroid> getPendingPrograms() {
            return this.pendingPrograms;
        }

        public /* synthetic */ ConnectionAttempt(long j, BillingConnectionConfiguration billingConnectionConfiguration, Set set, CompletableDeferred completableDeferred, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, billingConnectionConfiguration, set, (i & 8) != 0 ? CompletableDeferredKt.CompletableDeferred$default(null, 1, null) : completableDeferred);
        }

        public final CompletableDeferred<Boolean> getCompletion() {
            return this.completion;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Ldev/hyo/openiap/OpenIapModule$ConnectionStart;", "", "attempt", "Ldev/hyo/openiap/OpenIapModule$ConnectionAttempt;", "isOwner", "", "<init>", "(Ldev/hyo/openiap/OpenIapModule$ConnectionAttempt;Z)V", "getAttempt", "()Ldev/hyo/openiap/OpenIapModule$ConnectionAttempt;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class ConnectionStart {
        private final ConnectionAttempt attempt;
        private final boolean isOwner;

        public static /* synthetic */ ConnectionStart copy$default(ConnectionStart connectionStart, ConnectionAttempt connectionAttempt, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                connectionAttempt = connectionStart.attempt;
            }
            if ((i & 2) != 0) {
                z = connectionStart.isOwner;
            }
            return connectionStart.copy(connectionAttempt, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConnectionAttempt getAttempt() {
            return this.attempt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsOwner() {
            return this.isOwner;
        }

        public final ConnectionStart copy(ConnectionAttempt attempt, boolean isOwner) {
            Intrinsics.checkNotNullParameter(attempt, "attempt");
            return new ConnectionStart(attempt, isOwner);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConnectionStart)) {
                return false;
            }
            ConnectionStart connectionStart = (ConnectionStart) other;
            return Intrinsics.areEqual(this.attempt, connectionStart.attempt) && this.isOwner == connectionStart.isOwner;
        }

        public int hashCode() {
            return (this.attempt.hashCode() * 31) + Boolean.hashCode(this.isOwner);
        }

        public String toString() {
            return "ConnectionStart(attempt=" + this.attempt + ", isOwner=" + this.isOwner + ")";
        }

        public ConnectionStart(ConnectionAttempt attempt, boolean z) {
            Intrinsics.checkNotNullParameter(attempt, "attempt");
            this.attempt = attempt;
            this.isOwner = z;
        }

        public final ConnectionAttempt getAttempt() {
            return this.attempt;
        }

        public final boolean isOwner() {
            return this.isOwner;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Ldev/hyo/openiap/OpenIapModule$ConnectionEnd;", "", "client", "Lcom/android/billingclient/api/BillingClient;", "initAttempt", "Ldev/hyo/openiap/OpenIapModule$ConnectionAttempt;", "pendingPurchase", "Ldev/hyo/openiap/OpenIapModule$PendingPurchaseSnapshot;", "operationFailures", "", "Lkotlin/Function0;", "", "<init>", "(Lcom/android/billingclient/api/BillingClient;Ldev/hyo/openiap/OpenIapModule$ConnectionAttempt;Ldev/hyo/openiap/OpenIapModule$PendingPurchaseSnapshot;Ljava/util/List;)V", "getClient", "()Lcom/android/billingclient/api/BillingClient;", "getInitAttempt", "()Ldev/hyo/openiap/OpenIapModule$ConnectionAttempt;", "getPendingPurchase", "()Ldev/hyo/openiap/OpenIapModule$PendingPurchaseSnapshot;", "getOperationFailures", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class ConnectionEnd {
        private final BillingClient client;
        private final ConnectionAttempt initAttempt;
        private final List<Function0<Unit>> operationFailures;
        private final PendingPurchaseSnapshot pendingPurchase;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ConnectionEnd copy$default(ConnectionEnd connectionEnd, BillingClient billingClient, ConnectionAttempt connectionAttempt, PendingPurchaseSnapshot pendingPurchaseSnapshot, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                billingClient = connectionEnd.client;
            }
            if ((i & 2) != 0) {
                connectionAttempt = connectionEnd.initAttempt;
            }
            if ((i & 4) != 0) {
                pendingPurchaseSnapshot = connectionEnd.pendingPurchase;
            }
            if ((i & 8) != 0) {
                list = connectionEnd.operationFailures;
            }
            return connectionEnd.copy(billingClient, connectionAttempt, pendingPurchaseSnapshot, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BillingClient getClient() {
            return this.client;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ConnectionAttempt getInitAttempt() {
            return this.initAttempt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PendingPurchaseSnapshot getPendingPurchase() {
            return this.pendingPurchase;
        }

        public final List<Function0<Unit>> component4() {
            return this.operationFailures;
        }

        public final ConnectionEnd copy(BillingClient client, ConnectionAttempt initAttempt, PendingPurchaseSnapshot pendingPurchase, List<? extends Function0<Unit>> operationFailures) {
            Intrinsics.checkNotNullParameter(operationFailures, "operationFailures");
            return new ConnectionEnd(client, initAttempt, pendingPurchase, operationFailures);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConnectionEnd)) {
                return false;
            }
            ConnectionEnd connectionEnd = (ConnectionEnd) other;
            return Intrinsics.areEqual(this.client, connectionEnd.client) && Intrinsics.areEqual(this.initAttempt, connectionEnd.initAttempt) && Intrinsics.areEqual(this.pendingPurchase, connectionEnd.pendingPurchase) && Intrinsics.areEqual(this.operationFailures, connectionEnd.operationFailures);
        }

        public int hashCode() {
            BillingClient billingClient = this.client;
            int iHashCode = (billingClient == null ? 0 : billingClient.hashCode()) * 31;
            ConnectionAttempt connectionAttempt = this.initAttempt;
            int iHashCode2 = (iHashCode + (connectionAttempt == null ? 0 : connectionAttempt.hashCode())) * 31;
            PendingPurchaseSnapshot pendingPurchaseSnapshot = this.pendingPurchase;
            return ((iHashCode2 + (pendingPurchaseSnapshot != null ? pendingPurchaseSnapshot.hashCode() : 0)) * 31) + this.operationFailures.hashCode();
        }

        public String toString() {
            return "ConnectionEnd(client=" + this.client + ", initAttempt=" + this.initAttempt + ", pendingPurchase=" + this.pendingPurchase + ", operationFailures=" + this.operationFailures + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ConnectionEnd(BillingClient billingClient, ConnectionAttempt connectionAttempt, PendingPurchaseSnapshot pendingPurchaseSnapshot, List<? extends Function0<Unit>> operationFailures) {
            Intrinsics.checkNotNullParameter(operationFailures, "operationFailures");
            this.client = billingClient;
            this.initAttempt = connectionAttempt;
            this.pendingPurchase = pendingPurchaseSnapshot;
            this.operationFailures = operationFailures;
        }

        public final BillingClient getClient() {
            return this.client;
        }

        public final ConnectionAttempt getInitAttempt() {
            return this.initAttempt;
        }

        public final PendingPurchaseSnapshot getPendingPurchase() {
            return this.pendingPurchase;
        }

        public final List<Function0<Unit>> getOperationFailures() {
            return this.operationFailures;
        }
    }

    private final Handler getMainHandler() {
        return (Handler) this.mainHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler mainHandler_delegate$lambda$3() {
        return new Handler(Looper.getMainLooper());
    }

    private final void resetConnectionStateLocked() {
        this.productManager.clear();
        this.emittedBillingIssueTokens.clear();
        this.activeAlternativeBillingMode = AlternativeBillingMode.NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingClient replaceBillingClientLocked(BillingClient next) {
        BillingClient billingClient = this.billingClient;
        if (billingClient != next || next == null) {
            resetConnectionStateLocked();
        }
        this.billingClient = next;
        return billingClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J!\u0010'\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0017\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0011HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010#J\u0084\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u0012\u0004\u0012\u00020\u000b0\u00072\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R)\u0010\u0006\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0011¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#¨\u00064"}, d2 = {"Ldev/hyo/openiap/OpenIapModule$PendingPurchaseSnapshot;", "", "client", "Lcom/android/billingclient/api/BillingClient;", "generation", "", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "", "Ldev/hyo/openiap/Purchase;", "", "requestedSkus", "", "", "requestedProductType", "selectedBasePlanIdsBySku", "", "launchStartedAtMillis", "", "<init>", "(Lcom/android/billingclient/api/BillingClient;JLkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;)V", "getClient", "()Lcom/android/billingclient/api/BillingClient;", "getGeneration", "()J", "getCallback", "()Lkotlin/jvm/functions/Function1;", "getRequestedSkus", "()Ljava/util/Set;", "getRequestedProductType", "()Ljava/lang/String;", "getSelectedBasePlanIdsBySku", "()Ljava/util/Map;", "getLaunchStartedAtMillis", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/android/billingclient/api/BillingClient;JLkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;)Ldev/hyo/openiap/OpenIapModule$PendingPurchaseSnapshot;", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class PendingPurchaseSnapshot {
        private final Function1<Result<? extends List<? extends Purchase>>, Unit> callback;
        private final BillingClient client;
        private final long generation;
        private final Double launchStartedAtMillis;
        private final String requestedProductType;
        private final Set<String> requestedSkus;
        private final Map<String, String> selectedBasePlanIdsBySku;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PendingPurchaseSnapshot copy$default(PendingPurchaseSnapshot pendingPurchaseSnapshot, BillingClient billingClient, long j, Function1 function1, Set set, String str, Map map, Double d, int i, Object obj) {
            return pendingPurchaseSnapshot.copy((i & 1) != 0 ? pendingPurchaseSnapshot.client : billingClient, (i & 2) != 0 ? pendingPurchaseSnapshot.generation : j, (i & 4) != 0 ? pendingPurchaseSnapshot.callback : function1, (i & 8) != 0 ? pendingPurchaseSnapshot.requestedSkus : set, (i & 16) != 0 ? pendingPurchaseSnapshot.requestedProductType : str, (i & 32) != 0 ? pendingPurchaseSnapshot.selectedBasePlanIdsBySku : map, (i & 64) != 0 ? pendingPurchaseSnapshot.launchStartedAtMillis : d);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BillingClient getClient() {
            return this.client;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        public final Function1<Result<? extends List<? extends Purchase>>, Unit> component3() {
            return this.callback;
        }

        public final Set<String> component4() {
            return this.requestedSkus;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getRequestedProductType() {
            return this.requestedProductType;
        }

        public final Map<String, String> component6() {
            return this.selectedBasePlanIdsBySku;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Double getLaunchStartedAtMillis() {
            return this.launchStartedAtMillis;
        }

        public final PendingPurchaseSnapshot copy(BillingClient client, long generation, Function1<? super Result<? extends List<? extends Purchase>>, Unit> callback, Set<String> requestedSkus, String requestedProductType, Map<String, String> selectedBasePlanIdsBySku, Double launchStartedAtMillis) {
            Intrinsics.checkNotNullParameter(client, "client");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(requestedSkus, "requestedSkus");
            Intrinsics.checkNotNullParameter(selectedBasePlanIdsBySku, "selectedBasePlanIdsBySku");
            return new PendingPurchaseSnapshot(client, generation, callback, requestedSkus, requestedProductType, selectedBasePlanIdsBySku, launchStartedAtMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingPurchaseSnapshot)) {
                return false;
            }
            PendingPurchaseSnapshot pendingPurchaseSnapshot = (PendingPurchaseSnapshot) other;
            return Intrinsics.areEqual(this.client, pendingPurchaseSnapshot.client) && this.generation == pendingPurchaseSnapshot.generation && Intrinsics.areEqual(this.callback, pendingPurchaseSnapshot.callback) && Intrinsics.areEqual(this.requestedSkus, pendingPurchaseSnapshot.requestedSkus) && Intrinsics.areEqual(this.requestedProductType, pendingPurchaseSnapshot.requestedProductType) && Intrinsics.areEqual(this.selectedBasePlanIdsBySku, pendingPurchaseSnapshot.selectedBasePlanIdsBySku) && Intrinsics.areEqual((Object) this.launchStartedAtMillis, (Object) pendingPurchaseSnapshot.launchStartedAtMillis);
        }

        public int hashCode() {
            int iHashCode = ((((((this.client.hashCode() * 31) + Long.hashCode(this.generation)) * 31) + this.callback.hashCode()) * 31) + this.requestedSkus.hashCode()) * 31;
            String str = this.requestedProductType;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.selectedBasePlanIdsBySku.hashCode()) * 31;
            Double d = this.launchStartedAtMillis;
            return iHashCode2 + (d != null ? d.hashCode() : 0);
        }

        public String toString() {
            return "PendingPurchaseSnapshot(client=" + this.client + ", generation=" + this.generation + ", callback=" + this.callback + ", requestedSkus=" + this.requestedSkus + ", requestedProductType=" + this.requestedProductType + ", selectedBasePlanIdsBySku=" + this.selectedBasePlanIdsBySku + ", launchStartedAtMillis=" + this.launchStartedAtMillis + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PendingPurchaseSnapshot(BillingClient client, long j, Function1<? super Result<? extends List<? extends Purchase>>, Unit> callback, Set<String> requestedSkus, String str, Map<String, String> selectedBasePlanIdsBySku, Double d) {
            Intrinsics.checkNotNullParameter(client, "client");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(requestedSkus, "requestedSkus");
            Intrinsics.checkNotNullParameter(selectedBasePlanIdsBySku, "selectedBasePlanIdsBySku");
            this.client = client;
            this.generation = j;
            this.callback = callback;
            this.requestedSkus = requestedSkus;
            this.requestedProductType = str;
            this.selectedBasePlanIdsBySku = selectedBasePlanIdsBySku;
            this.launchStartedAtMillis = d;
        }

        public final BillingClient getClient() {
            return this.client;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final Function1<Result<? extends List<? extends Purchase>>, Unit> getCallback() {
            return this.callback;
        }

        public final Set<String> getRequestedSkus() {
            return this.requestedSkus;
        }

        public final String getRequestedProductType() {
            return this.requestedProductType;
        }

        public /* synthetic */ PendingPurchaseSnapshot(BillingClient billingClient, long j, Function1 function1, Set set, String str, Map map, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(billingClient, j, function1, set, str, (i & 32) != 0 ? MapsKt.emptyMap() : map, (i & 64) != 0 ? null : d);
        }

        public final Map<String, String> getSelectedBasePlanIdsBySku() {
            return this.selectedBasePlanIdsBySku;
        }

        public final Double getLaunchStartedAtMillis() {
            return this.launchStartedAtMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearPurchaseStateLocked() {
        this.pendingPurchase = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ PendingPurchaseSnapshot claimPurchaseCallback$default(OpenIapModule openIapModule, BillingClient billingClient, Function1 function1, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return openIapModule.claimPurchaseCallback(billingClient, function1, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PendingPurchaseSnapshot claimPurchaseCallback(final BillingClient expectedClient, final Function1<? super Result<? extends List<? extends Purchase>>, Unit> expectedCallback, final boolean requireLaunched) {
        return (PendingPurchaseSnapshot) OpenIapModuleKt.claimPendingPurchaseIfOwned(this.connectionLifecycleLock, new Function0() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.pendingPurchase;
            }
        }, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OpenIapModule.claimPurchaseCallback$lambda$6(expectedClient, expectedCallback, requireLaunched, (OpenIapModule.PendingPurchaseSnapshot) obj));
            }
        }, new AnonymousClass3(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean claimPurchaseCallback$lambda$6(BillingClient billingClient, Function1 function1, boolean z, PendingPurchaseSnapshot pending) {
        Intrinsics.checkNotNullParameter(pending, "pending");
        return pending.getClient() == billingClient && (function1 == null || pending.getCallback() == function1) && !(z && pending.getLaunchStartedAtMillis() == null);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$claimPurchaseCallback$3, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass3(Object obj) {
            super(0, obj, OpenIapModule.class, "clearPurchaseStateLocked", "clearPurchaseStateLocked()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((OpenIapModule) this.receiver).clearPurchaseStateLocked();
        }
    }

    static /* synthetic */ void finishPurchaseCallback$default(OpenIapModule openIapModule, BillingClient billingClient, Function1 function1, Object obj, OpenIapError openIapError, boolean z, int i, Object obj2) {
        if ((i & 8) != 0) {
            openIapError = null;
        }
        OpenIapError openIapError2 = openIapError;
        if ((i & 16) != 0) {
            z = false;
        }
        openIapModule.finishPurchaseCallback(billingClient, function1, obj, openIapError2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishPurchaseCallback(BillingClient expectedClient, Function1<? super Result<? extends List<? extends Purchase>>, Unit> expectedCallback, Object result, OpenIapError error, boolean requireLaunched) {
        OpenIapError openIapErrorWithProductId$openiap_playRelease;
        PendingPurchaseSnapshot pendingPurchaseSnapshotClaimPurchaseCallback = claimPurchaseCallback(expectedClient, expectedCallback, requireLaunched);
        if (pendingPurchaseSnapshotClaimPurchaseCallback == null) {
            return;
        }
        if (error != null && (openIapErrorWithProductId$openiap_playRelease = error.withProductId$openiap_playRelease((String) CollectionsKt.singleOrNull(pendingPurchaseSnapshotClaimPurchaseCallback.getRequestedSkus()))) != null) {
            emitPurchaseError(openIapErrorWithProductId$openiap_playRelease);
        }
        pendingPurchaseSnapshotClaimPurchaseCallback.getCallback().invoke(Result.m4248boximpl(result));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failPurchaseCallbackForClient(BillingClient expectedClient, OpenIapError error) {
        PendingPurchaseSnapshot pendingPurchaseSnapshotClaimPurchaseCallback$default = claimPurchaseCallback$default(this, expectedClient, null, false, 6, null);
        if (pendingPurchaseSnapshotClaimPurchaseCallback$default == null) {
            return;
        }
        error.withProductId$openiap_playRelease((String) CollectionsKt.singleOrNull(pendingPurchaseSnapshotClaimPurchaseCallback$default.getRequestedSkus()));
        emitPurchaseError(error);
        Function1<Result<? extends List<? extends Purchase>>, Unit> callback = pendingPurchaseSnapshotClaimPurchaseCallback$default.getCallback();
        Result.Companion companion = Result.INSTANCE;
        callback.invoke(Result.m4248boximpl(Result.m4249constructorimpl(ResultKt.createFailure(error))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OpenIapError installPurchaseCallback(BillingClient expectedClient, Set<String> requestedSkus, String requestedProductType, Function1<? super Result<? extends List<? extends Purchase>>, Unit> callback) {
        OpenIapError.ServiceDisconnected serviceDisconnected;
        synchronized (this.connectionLifecycleLock) {
            if (this.billingClient != expectedClient || !expectedClient.isReady()) {
                serviceDisconnected = new OpenIapError.ServiceDisconnected("Billing connection ended before the purchase request could start");
            } else if (this.pendingPurchase != null) {
                serviceDisconnected = new OpenIapError.DeveloperError("Another purchase is already in progress");
            } else {
                this.pendingPurchase = new PendingPurchaseSnapshot(expectedClient, this.connectionGeneration, callback, CollectionsKt.toSet(requestedSkus), requestedProductType, null, null, 96, null);
                serviceDisconnected = null;
            }
        }
        return serviceDisconnected;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ownsPurchaseCallback(BillingClient expectedClient, Function1<? super Result<? extends List<? extends Purchase>>, Unit> callback) {
        boolean z;
        PendingPurchaseSnapshot pendingPurchaseSnapshot;
        synchronized (this.connectionLifecycleLock) {
            z = this.billingClient == expectedClient && (pendingPurchaseSnapshot = this.pendingPurchase) != null && pendingPurchaseSnapshot.getClient() == expectedClient && pendingPurchaseSnapshot.getCallback() == callback;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearPurchaseCallback(BillingClient expectedClient, Function1<? super Result<? extends List<? extends Purchase>>, Unit> callback) {
        synchronized (this.connectionLifecycleLock) {
            PendingPurchaseSnapshot pendingPurchaseSnapshot = this.pendingPurchase;
            if ((pendingPurchaseSnapshot != null ? pendingPurchaseSnapshot.getClient() : null) == expectedClient && pendingPurchaseSnapshot.getCallback() == callback && pendingPurchaseSnapshot.getLaunchStartedAtMillis() == null) {
                clearPurchaseStateLocked();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: launchPurchaseFlowIfOwned-sCOTV0A, reason: not valid java name */
    public final Result<BillingResult> m4207launchPurchaseFlowIfOwnedsCOTV0A(BillingClient expectedClient, Function1<? super Result<? extends List<? extends Purchase>>, Unit> expectedCallback, double launchStartedAtMillis, Map<String, String> selectedBasePlanIdsBySku, Function0<BillingResult> launch) {
        Result<BillingResult> resultM4248boximpl;
        Object objM4249constructorimpl;
        synchronized (this.connectionLifecycleLock) {
            PendingPurchaseSnapshot pendingPurchaseSnapshot = this.pendingPurchase;
            resultM4248boximpl = null;
            if (this.billingClient == expectedClient && expectedClient.isReady()) {
                if ((pendingPurchaseSnapshot != null ? pendingPurchaseSnapshot.getClient() : null) == expectedClient && pendingPurchaseSnapshot.getCallback() == expectedCallback) {
                    this.pendingPurchase = PendingPurchaseSnapshot.copy$default(pendingPurchaseSnapshot, null, 0L, null, null, null, MapsKt.toMap(selectedBasePlanIdsBySku), Double.valueOf(launchStartedAtMillis), 31, null);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4249constructorimpl = Result.m4249constructorimpl(launch.invoke());
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
                    }
                    resultM4248boximpl = Result.m4248boximpl(objM4249constructorimpl);
                }
            }
        }
        return resultM4248boximpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingResult billingResultError(String message) {
        BillingResult billingResultBuild = BillingResult.newBuilder().setResponseCode(6).setDebugMessage(message).build();
        Intrinsics.checkNotNullExpressionValue(billingResultBuild, "build(...)");
        return billingResultBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int billingProgramToConstant(BillingProgramAndroid program) throws OpenIapError.DeveloperError {
        switch (WhenMappings.$EnumSwitchMapping$0[program.ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                throw new OpenIapError.DeveloperError("USER_CHOICE_BILLING uses AlternativeBillingMode, not BillingProgram API");
            case 6:
                throw new OpenIapError.DeveloperError("Cannot use UNSPECIFIED billing program");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingProgramAndroid billingChoiceProgramOrDefault(BillingProgramAndroid program) {
        return program == BillingProgramAndroid.Unspecified ? BillingProgramAndroid.BillingChoice : program;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String billingChoiceImageLayoutConstant(BillingChoiceImageLayoutAndroid layout) {
        int i = WhenMappings.$EnumSwitchMapping$1[layout.ordinal()];
        if (i == 1) {
            return GetBillingChoiceInfoParams.ImageLayout.RECTANGULAR_FOUR_BY_ONE;
        }
        if (i == 2) {
            return GetBillingChoiceInfoParams.ImageLayout.RECTANGULAR_THREE_BY_ONE;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return GetBillingChoiceInfoParams.ImageLayout.RECTANGULAR_TWO_BY_TWO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer developerBillingTypeConstant(BillingProgramAndroid program, DeveloperBillingTypeAndroid developerBillingType) {
        int i = developerBillingType == null ? -1 : WhenMappings.$EnumSwitchMapping$2[developerBillingType.ordinal()];
        if (i != -1) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return program == BillingProgramAndroid.BillingChoice ? 1 : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingChoiceScreenTypeAndroid billingChoiceScreenTypeFromConstant(Integer value) {
        if (value != null && value.intValue() == 0) {
            return BillingChoiceScreenTypeAndroid.Unspecified;
        }
        if (value != null && value.intValue() == 1) {
            return BillingChoiceScreenTypeAndroid.DeveloperRendered;
        }
        if (value != null && value.intValue() == 2) {
            return BillingChoiceScreenTypeAndroid.GoogleRendered;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int inAppMessageCategoryToConstant(InAppMessageCategoryAndroid category) {
        int i = WhenMappings.$EnumSwitchMapping$3[category.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InAppMessageResponseCodeAndroid inAppMessageResponseCodeFromConstant(Integer value) {
        if (value != null && value.intValue() == 1) {
            return InAppMessageResponseCodeAndroid.SubscriptionStatusUpdated;
        }
        return InAppMessageResponseCodeAndroid.NoActionNeeded;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<InitConnectionConfig, Continuation<? super Boolean>, Object> getInitConnection() {
        return this.initConnection;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function1<Continuation<? super Boolean>, Object> getEndConnection() {
        return this.endConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishConnectionAttempt(ConnectionAttempt attempt, BillingClient expectedClient, boolean connected) {
        Triple triple;
        synchronized (this.connectionLifecycleLock) {
            BillingClient billingClient = this.billingClient;
            boolean z = true;
            boolean zIsConnectionAttemptCurrent = CommonHelpersKt.isConnectionAttemptCurrent(this.connectionGeneration, attempt.getGeneration(), this.connectionAttempt == attempt, expectedClient == null || this.billingClient == expectedClient);
            if (zIsConnectionAttemptCurrent) {
                this.connectionAttempt = null;
                if (!connected) {
                    replaceBillingClientLocked(null);
                }
                this.activeAlternativeBillingMode = OpenIapModuleKt.commitPlayConnectionConfiguration(connected, this.pendingBillingPrograms, attempt.getPendingPrograms(), attempt.getConfiguration().getAlternativeBillingMode());
            }
            if (expectedClient == null || (this.connectionGeneration == attempt.getGeneration() && this.billingClient == expectedClient)) {
                z = false;
            }
            BillingClient billingClient2 = (BillingClient) CommonHelpersKt.connectionClientToClose(zIsConnectionAttemptCurrent, connected, billingClient, expectedClient, z);
            if (!zIsConnectionAttemptCurrent || connected) {
                billingClient = billingClient2 == null ? null : billingClient2;
            }
            List<Function0<Unit>> listInvalidate = billingClient != null ? this.activeOperations.invalidate(billingClient, new Function0() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OpenIapModule.finishConnectionAttempt$lambda$15$lambda$14$lambda$13();
                }
            }) : null;
            if (listInvalidate == null) {
                listInvalidate = CollectionsKt.emptyList();
            }
            triple = new Triple(Boolean.valueOf(zIsConnectionAttemptCurrent), billingClient2, listInvalidate);
        }
        boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
        BillingClient billingClient3 = (BillingClient) triple.component2();
        Iterator it = ((List) triple.component3()).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        if (billingClient3 != null) {
            failPurchaseCallbackForClient(billingClient3, new OpenIapError.ServiceDisconnected("Billing connection failed during purchase"));
            billingClient3.endConnection();
        }
        if (!zBooleanValue) {
            attempt.getCompletion().complete(false);
        } else {
            attempt.getCompletion().complete(Boolean.valueOf(connected));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpenIapError finishConnectionAttempt$lambda$15$lambda$14$lambda$13() {
        return new OpenIapError.ServiceDisconnected("Billing connection failed");
    }

    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Ldev/hyo/openiap/OpenIapModule$UnfetchedStatus;", "", "productType", "", "status", "Ldev/hyo/openiap/ProductStatusAndroid;", "<init>", "(Ljava/lang/String;Ldev/hyo/openiap/ProductStatusAndroid;)V", "getProductType", "()Ljava/lang/String;", "getStatus", "()Ldev/hyo/openiap/ProductStatusAndroid;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class UnfetchedStatus {
        private final String productType;
        private final ProductStatusAndroid status;

        public static /* synthetic */ UnfetchedStatus copy$default(UnfetchedStatus unfetchedStatus, String str, ProductStatusAndroid productStatusAndroid, int i, Object obj) {
            if ((i & 1) != 0) {
                str = unfetchedStatus.productType;
            }
            if ((i & 2) != 0) {
                productStatusAndroid = unfetchedStatus.status;
            }
            return unfetchedStatus.copy(str, productStatusAndroid);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductType() {
            return this.productType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProductStatusAndroid getStatus() {
            return this.status;
        }

        public final UnfetchedStatus copy(String productType, ProductStatusAndroid status) {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(status, "status");
            return new UnfetchedStatus(productType, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnfetchedStatus)) {
                return false;
            }
            UnfetchedStatus unfetchedStatus = (UnfetchedStatus) other;
            return Intrinsics.areEqual(this.productType, unfetchedStatus.productType) && this.status == unfetchedStatus.status;
        }

        public int hashCode() {
            return (this.productType.hashCode() * 31) + this.status.hashCode();
        }

        public String toString() {
            return "UnfetchedStatus(productType=" + this.productType + ", status=" + this.status + ")";
        }

        public UnfetchedStatus(String productType, ProductStatusAndroid status) {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(status, "status");
            this.productType = productType;
            this.status = status;
        }

        public final String getProductType() {
            return this.productType;
        }

        public final ProductStatusAndroid getStatus() {
            return this.status;
        }
    }

    private final UnfetchedStatus unfetchedStatus(ProductQueryResult productQueryResult, String str) {
        Object next;
        Iterator<T> it = productQueryResult.getUnfetchedProducts().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((UnfetchedProduct) next).getProductId(), str));
        UnfetchedProduct unfetchedProduct = (UnfetchedProduct) next;
        if (unfetchedProduct == null) {
            return null;
        }
        String productType = unfetchedProduct.getProductType();
        Intrinsics.checkNotNullExpressionValue(productType, "getProductType(...)");
        return new UnfetchedStatus(productType, BillingConverters.INSTANCE.productStatusFromUnfetchedStatus$openiap_playRelease(unfetchedProduct.getStatusCode()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ProductAndroid> toInAppProducts(ProductQueryResult productQueryResult, List<String> list) {
        ProductStatusAndroid status;
        ProductAndroid productAndroidUnavailableInAppProduct$openiap_playRelease;
        List<ProductDetails> productDetails = productQueryResult.getProductDetails();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(productDetails, 10)), 16));
        for (Object obj : productDetails) {
            linkedHashMap.put(((ProductDetails) obj).getProductId(), obj);
        }
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (String str : list2) {
            ProductDetails productDetails2 = (ProductDetails) linkedHashMap.get(str);
            if (productDetails2 == null || (productAndroidUnavailableInAppProduct$openiap_playRelease = BillingConverters.INSTANCE.toInAppProduct(productDetails2)) == null) {
                BillingConverters billingConverters = BillingConverters.INSTANCE;
                UnfetchedStatus unfetchedStatus = unfetchedStatus(productQueryResult, str);
                if (unfetchedStatus == null || (status = unfetchedStatus.getStatus()) == null) {
                    status = ProductStatusAndroid.Unknown;
                }
                productAndroidUnavailableInAppProduct$openiap_playRelease = billingConverters.unavailableInAppProduct$openiap_playRelease(str, status);
            }
            arrayList.add(productAndroidUnavailableInAppProduct$openiap_playRelease);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ProductSubscriptionAndroid> toSubscriptionProducts(ProductQueryResult productQueryResult, List<String> list) {
        ProductStatusAndroid status;
        ProductSubscriptionAndroid productSubscriptionAndroidUnavailableSubscriptionProduct$openiap_playRelease;
        List<ProductDetails> productDetails = productQueryResult.getProductDetails();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(productDetails, 10)), 16));
        for (Object obj : productDetails) {
            linkedHashMap.put(((ProductDetails) obj).getProductId(), obj);
        }
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (String str : list2) {
            ProductDetails productDetails2 = (ProductDetails) linkedHashMap.get(str);
            if (productDetails2 == null || (productSubscriptionAndroidUnavailableSubscriptionProduct$openiap_playRelease = BillingConverters.INSTANCE.toSubscriptionProduct(productDetails2)) == null) {
                BillingConverters billingConverters = BillingConverters.INSTANCE;
                UnfetchedStatus unfetchedStatus = unfetchedStatus(productQueryResult, str);
                if (unfetchedStatus == null || (status = unfetchedStatus.getStatus()) == null) {
                    status = ProductStatusAndroid.Unknown;
                }
                productSubscriptionAndroidUnavailableSubscriptionProduct$openiap_playRelease = billingConverters.unavailableSubscriptionProduct$openiap_playRelease(str, status);
            }
            arrayList.add(productSubscriptionAndroidUnavailableSubscriptionProduct$openiap_playRelease);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductOrSubscription unavailableAllProduct(String productId, ProductQueryResult inAppResult, ProductQueryResult subscriptionsResult) {
        Object next;
        ProductStatusAndroid productStatusAndroid;
        UnfetchedStatus[] unfetchedStatusArr = new UnfetchedStatus[2];
        unfetchedStatusArr[0] = inAppResult != null ? unfetchedStatus(inAppResult, productId) : null;
        unfetchedStatusArr[1] = subscriptionsResult != null ? unfetchedStatus(subscriptionsResult, productId) : null;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) unfetchedStatusArr);
        List list = listListOfNotNull;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((UnfetchedStatus) next).getStatus() != ProductStatusAndroid.NoOffersAvailable);
        UnfetchedStatus unfetchedStatus = (UnfetchedStatus) next;
        UnfetchedStatus unfetchedStatus2 = unfetchedStatus == null ? (UnfetchedStatus) CollectionsKt.firstOrNull(listListOfNotNull) : unfetchedStatus;
        if (unfetchedStatus != null) {
            productStatusAndroid = ProductStatusAndroid.NoOffersAvailable;
        } else if (inAppResult == null || subscriptionsResult == null || listListOfNotNull.size() != 2) {
            productStatusAndroid = ProductStatusAndroid.Unknown;
        } else {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((UnfetchedStatus) it2.next()).getStatus() != ProductStatusAndroid.NotFound) {
                            productStatusAndroid = ProductStatusAndroid.Unknown;
                        }
                    }
                }
            }
            productStatusAndroid = ProductStatusAndroid.NotFound;
        }
        if (Intrinsics.areEqual(unfetchedStatus2 != null ? unfetchedStatus2.getProductType() : null, BillingClient.ProductType.SUBS)) {
            return new ProductOrSubscription.ProductSubscriptionItem(BillingConverters.INSTANCE.unavailableSubscriptionProduct$openiap_playRelease(productId, productStatusAndroid));
        }
        return new ProductOrSubscription.ProductItem(BillingConverters.INSTANCE.unavailableInAppProduct$openiap_playRelease(productId, productStatusAndroid));
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> getFetchProducts() {
        return this.fetchProducts;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> getGetAvailablePurchases() {
        return this.getAvailablePurchases;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<List<String>, Continuation<? super List<ActiveSubscription>>, Object> getGetActiveSubscriptions() {
        return this.getActiveSubscriptions;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<List<String>, Continuation<? super Boolean>, Object> getHasActiveSubscriptions() {
        return this.hasActiveSubscriptions;
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$checkAlternativeBillingAvailability$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$checkAlternativeBillingAvailability$2", f = "OpenIapModule.kt", i = {0, 0}, l = {1058}, m = "invokeSuspend", n = {"client", "checkAvailabilityMethod"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenIapModule.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared, NoSuchMethodException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final BillingClient billingClient = OpenIapModule.this.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                if (!billingClient.isReady()) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                OpenIapLog.INSTANCE.debug("Checking alternative billing availability...", OpenIapModule.TAG);
                final Method method = billingClient.getClass().getMethod("isAlternativeBillingOnlyAvailableAsync", AlternativeBillingOnlyAvailabilityListener.class);
                this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                this.L$1 = SpillingKt.nullOutSpilledVariable(method);
                this.label = 1;
                obj = OpenIapModule.this.activeOperations.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$checkAlternativeBillingAvailability$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OpenIapModule.AnonymousClass2.invokeSuspend$lambda$1(method, billingClient, (ActiveStoreOperationCompletion) obj2);
                    }
                }, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(Method method, BillingClient billingClient, final ActiveStoreOperationCompletion activeStoreOperationCompletion) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
            Class<?> cls = Class.forName("com.android.billingclient.api.AlternativeBillingOnlyAvailabilityListener");
            method.invoke(billingClient, Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$checkAlternativeBillingAvailability$2$$ExternalSyntheticLambda1
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return OpenIapModule.AnonymousClass2.invokeSuspend$lambda$1$lambda$0(activeStoreOperationCompletion, obj, method2, objArr);
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invokeSuspend$lambda$1$lambda$0(ActiveStoreOperationCompletion activeStoreOperationCompletion, Object obj, Method method, Object[] objArr) {
            if (Intrinsics.areEqual(method.getName(), "onAlternativeBillingOnlyAvailabilityResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                BillingResult billingResult = obj2 instanceof BillingResult ? (BillingResult) obj2 : null;
                OpenIapLog.INSTANCE.debug("Availability check result: " + (billingResult != null ? Integer.valueOf(billingResult.getResponseCode()) : null) + " - " + (billingResult != null ? billingResult.getDebugMessage() : null), OpenIapModule.TAG);
                if (billingResult != null && billingResult.getResponseCode() == 0) {
                    OpenIapLog.INSTANCE.debug("✓ Alternative billing is available", OpenIapModule.TAG);
                    ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, true, null, 2, null);
                } else {
                    OpenIapLog.error$default(OpenIapLog.INSTANCE, "✗ Alternative billing not available: " + (billingResult != null ? billingResult.getDebugMessage() : null), null, OpenIapModule.TAG, 2, null);
                    ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, false, null, 2, null);
                }
            }
            return null;
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    @Deprecated(message = "Use isBillingProgramAvailable with BillingProgramAndroid.ExternalOffer instead. Scheduled for removal in OpenIAP 3.0.")
    public Object checkAlternativeBillingAvailability(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$showAlternativeBillingInformationDialog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$showAlternativeBillingInformationDialog$2", f = "OpenIapModule.kt", i = {0, 0}, l = {1100}, m = "invokeSuspend", n = {"client", "showDialogMethod"}, s = {"L$0", "L$1"})
    static final class C04082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Activity $activity;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04082(Activity activity, Continuation<? super C04082> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenIapModule.this.new C04082(this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C04082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared, NoSuchMethodException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final BillingClient billingClient = OpenIapModule.this.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                if (!billingClient.isReady()) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                OpenIapLog.INSTANCE.debug("Showing alternative billing information dialog...", OpenIapModule.TAG);
                final Method method = billingClient.getClass().getMethod("showAlternativeBillingOnlyInformationDialog", Activity.class, AlternativeBillingOnlyInformationDialogListener.class);
                ActiveStoreOperationRegistry activeStoreOperationRegistry = OpenIapModule.this.activeOperations;
                final Activity activity = this.$activity;
                final OpenIapModule openIapModule = OpenIapModule.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                this.L$1 = SpillingKt.nullOutSpilledVariable(method);
                this.label = 1;
                obj = activeStoreOperationRegistry.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$showAlternativeBillingInformationDialog$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OpenIapModule.C04082.invokeSuspend$lambda$1(method, billingClient, activity, openIapModule, (ActiveStoreOperationCompletion) obj2);
                    }
                }, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BillingResult billingResult = (BillingResult) obj;
            int responseCode = billingResult.getResponseCode();
            if (responseCode == 0) {
                z = true;
            } else if (responseCode == 1) {
                OpenIapLog.INSTANCE.debug("User canceled information dialog", OpenIapModule.TAG);
            } else {
                OpenIapLog.error$default(OpenIapLog.INSTANCE, "Information dialog failed: " + billingResult.getDebugMessage(), null, OpenIapModule.TAG, 2, null);
            }
            return Boxing.boxBoolean(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(Method method, BillingClient billingClient, Activity activity, final OpenIapModule openIapModule, final ActiveStoreOperationCompletion activeStoreOperationCompletion) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
            Class<?> cls = Class.forName("com.android.billingclient.api.AlternativeBillingOnlyInformationDialogListener");
            method.invoke(billingClient, activity, Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$showAlternativeBillingInformationDialog$2$$ExternalSyntheticLambda0
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return OpenIapModule.C04082.invokeSuspend$lambda$1$lambda$0(activeStoreOperationCompletion, openIapModule, obj, method2, objArr);
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invokeSuspend$lambda$1$lambda$0(ActiveStoreOperationCompletion activeStoreOperationCompletion, OpenIapModule openIapModule, Object obj, Method method, Object[] objArr) {
            if (Intrinsics.areEqual(method.getName(), "onAlternativeBillingOnlyInformationDialogResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                BillingResult billingResultBillingResultError = obj2 instanceof BillingResult ? (BillingResult) obj2 : null;
                OpenIapLog.INSTANCE.debug("Dialog result: " + (billingResultBillingResultError != null ? Integer.valueOf(billingResultBillingResultError.getResponseCode()) : null) + " - " + (billingResultBillingResultError != null ? billingResultBillingResultError.getDebugMessage() : null), OpenIapModule.TAG);
                if (billingResultBillingResultError == null) {
                    billingResultBillingResultError = openIapModule.billingResultError("Missing alternative billing dialog result");
                }
                ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, billingResultBillingResultError, null, 2, null);
            }
            return null;
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    @Deprecated(message = "Use launchExternalLink instead. Scheduled for removal in OpenIAP 3.0.")
    public Object showAlternativeBillingInformationDialog(Activity activity, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04082(activity, null), continuation);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$createAlternativeBillingReportingToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$createAlternativeBillingReportingToken$2", f = "OpenIapModule.kt", i = {0, 0}, l = {1152}, m = "invokeSuspend", n = {"client", "createTokenMethod"}, s = {"L$0", "L$1"})
    static final class C04012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C04012(Continuation<? super C04012> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenIapModule.this.new C04012(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C04012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared, NoSuchMethodException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final BillingClient billingClient = OpenIapModule.this.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                if (!billingClient.isReady()) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                OpenIapLog.INSTANCE.debug("Creating alternative billing reporting token...", OpenIapModule.TAG);
                final Method method = billingClient.getClass().getMethod("createAlternativeBillingOnlyReportingDetailsAsync", AlternativeBillingOnlyReportingDetailsListener.class);
                this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                this.L$1 = SpillingKt.nullOutSpilledVariable(method);
                this.label = 1;
                obj = OpenIapModule.this.activeOperations.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$createAlternativeBillingReportingToken$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OpenIapModule.C04012.invokeSuspend$lambda$1(method, billingClient, (ActiveStoreOperationCompletion) obj2);
                    }
                }, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(Method method, BillingClient billingClient, final ActiveStoreOperationCompletion activeStoreOperationCompletion) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
            Class<?> cls = Class.forName("com.android.billingclient.api.AlternativeBillingOnlyReportingDetailsListener");
            method.invoke(billingClient, Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$createAlternativeBillingReportingToken$2$$ExternalSyntheticLambda1
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return OpenIapModule.C04012.invokeSuspend$lambda$1$lambda$0(activeStoreOperationCompletion, obj, method2, objArr);
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invokeSuspend$lambda$1$lambda$0(ActiveStoreOperationCompletion activeStoreOperationCompletion, Object obj, Method method, Object[] objArr) {
            if (Intrinsics.areEqual(method.getName(), "onAlternativeBillingOnlyTokenResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                BillingResult billingResult = obj2 instanceof BillingResult ? (BillingResult) obj2 : null;
                Object orNull = objArr != null ? ArraysKt.getOrNull(objArr, 1) : null;
                if (billingResult != null && billingResult.getResponseCode() == 0 && orNull != null) {
                    try {
                        Object objInvoke = orNull.getClass().getMethod("getExternalTransactionToken", new Class[0]).invoke(orNull, new Object[0]);
                        String str = objInvoke instanceof String ? (String) objInvoke : null;
                        OpenIapLog.INSTANCE.debug("✓ External transaction token created", OpenIapModule.TAG);
                        ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, str, null, 2, null);
                    } catch (Exception e) {
                        OpenIapLog.INSTANCE.error("Failed to extract token: " + e.getMessage(), e, OpenIapModule.TAG);
                        ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, null, null, 2, null);
                    }
                } else {
                    OpenIapLog.error$default(OpenIapLog.INSTANCE, "Token creation failed: " + (billingResult != null ? billingResult.getDebugMessage() : null), null, OpenIapModule.TAG, 2, null);
                    ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, null, null, 2, null);
                }
            }
            return null;
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    @Deprecated(message = "Use createBillingProgramReportingDetails with BillingProgramAndroid.ExternalOffer instead. Scheduled for removal in OpenIAP 3.0.")
    public Object createAlternativeBillingReportingToken(Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04012(null), continuation);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$isBillingProgramAvailable$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/BillingProgramAvailabilityResultAndroid;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$isBillingProgramAvailable$2", f = "OpenIapModule.kt", i = {0, 0, 0}, l = {1198}, m = "invokeSuspend", n = {"$this$withContext", "client", "billingProgramConstant"}, s = {"L$0", "L$1", "I$0"})
    static final class C04062 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BillingProgramAvailabilityResultAndroid>, Object> {
        final /* synthetic */ BillingProgramAndroid $program;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04062(BillingProgramAndroid billingProgramAndroid, Continuation<? super C04062> continuation) {
            super(2, continuation);
            this.$program = billingProgramAndroid;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04062 c04062 = OpenIapModule.this.new C04062(this.$program, continuation);
            c04062.L$0 = obj;
            return c04062;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BillingProgramAvailabilityResultAndroid> continuation) {
            return ((C04062) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared, OpenIapError.DeveloperError {
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final BillingClient billingClient = OpenIapModule.this.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                if (!billingClient.isReady()) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                OpenIapLog.INSTANCE.debug("Checking billing program availability for: " + this.$program, OpenIapModule.TAG);
                final int iBillingProgramToConstant = OpenIapModule.this.billingProgramToConstant(this.$program);
                ActiveStoreOperationRegistry activeStoreOperationRegistry = OpenIapModule.this.activeOperations;
                final OpenIapModule openIapModule = OpenIapModule.this;
                final BillingProgramAndroid billingProgramAndroid = this.$program;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(billingClient);
                this.I$0 = iBillingProgramToConstant;
                this.label = 1;
                obj = activeStoreOperationRegistry.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$isBillingProgramAvailable$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OpenIapModule.C04062.invokeSuspend$lambda$4(billingClient, iBillingProgramToConstant, openIapModule, billingProgramAndroid, coroutineScope, (ActiveStoreOperationCompletion) obj2);
                    }
                }, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$4(BillingClient billingClient, int i, final OpenIapModule openIapModule, final BillingProgramAndroid billingProgramAndroid, final CoroutineScope coroutineScope, final ActiveStoreOperationCompletion activeStoreOperationCompletion) {
            try {
                Class<?> cls = Class.forName("com.android.billingclient.api.BillingProgramAvailabilityListener");
                billingClient.getClass().getMethod("isBillingProgramAvailableAsync", Integer.TYPE, cls).invoke(billingClient, Integer.valueOf(i), Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$isBillingProgramAvailable$2$$ExternalSyntheticLambda0
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return OpenIapModule.C04062.invokeSuspend$lambda$4$lambda$3(openIapModule, activeStoreOperationCompletion, billingProgramAndroid, coroutineScope, obj, method, objArr);
                    }
                }));
            } catch (ClassNotFoundException unused) {
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.FeatureNotSupported(null, 1, null), null, 2, null);
            } catch (NoSuchMethodException e) {
                OpenIapLog.INSTANCE.error("isBillingProgramAvailableAsync not found. Requires Billing Library 8.2.0+", e, OpenIapModule.TAG);
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.FeatureNotSupported(null, 1, null), null, 2, null);
            } catch (Exception e2) {
                OpenIapLog.INSTANCE.error("Failed to check billing program availability: " + e2.getMessage(), e2, OpenIapModule.TAG);
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.PurchaseFailed(message), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
        public static final Object invokeSuspend$lambda$4$lambda$3(OpenIapModule openIapModule, ActiveStoreOperationCompletion activeStoreOperationCompletion, BillingProgramAndroid billingProgramAndroid, CoroutineScope coroutineScope, Object obj, Method method, Object[] objArr) {
            boolean z;
            Object objM4249constructorimpl;
            Object objM4249constructorimpl2;
            Object objM4249constructorimpl3;
            Class<?> cls;
            Method method2;
            Class<?> cls2;
            Method method3;
            Class<?> cls3;
            Method method4;
            if (Intrinsics.areEqual(method.getName(), "onBillingProgramAvailabilityResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                BillingResult billingResultBillingResultError = obj2 instanceof BillingResult ? (BillingResult) obj2 : null;
                if (billingResultBillingResultError == null) {
                    billingResultBillingResultError = openIapModule.billingResultError("Missing Billing Program availability result");
                }
                OpenIapLog.INSTANCE.debug("Billing program availability result: " + (billingResultBillingResultError != null ? Integer.valueOf(billingResultBillingResultError.getResponseCode()) : null) + " - " + (billingResultBillingResultError != null ? billingResultBillingResultError.getDebugMessage() : null), OpenIapModule.TAG);
                int responseCode = billingResultBillingResultError.getResponseCode();
                if (responseCode == -2) {
                    z = false;
                } else {
                    if (responseCode != 0) {
                        ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, OpenIapErrorExtensionsKt.toOpenIapError(billingResultBillingResultError), null, 2, null);
                        return null;
                    }
                    z = true;
                }
                Object orNull = objArr != null ? ArraysKt.getOrNull(objArr, 1) : null;
                if (billingProgramAndroid == BillingProgramAndroid.BillingChoice && z) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4249constructorimpl = Result.m4249constructorimpl((orNull == null || (cls3 = orNull.getClass()) == null || (method4 = cls3.getMethod("getBillingChoiceAvailabilityDetails", new Class[0])) == null) ? null : method4.invoke(orNull, new Object[0]));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                        objM4249constructorimpl = null;
                    }
                } else {
                    objM4249constructorimpl = null;
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Object objInvoke = (objM4249constructorimpl == null || (cls2 = objM4249constructorimpl.getClass()) == null || (method3 = cls2.getMethod("getChoiceScreenType", new Class[0])) == null) ? null : method3.invoke(objM4249constructorimpl, new Object[0]);
                    objM4249constructorimpl2 = Result.m4249constructorimpl(openIapModule.billingChoiceScreenTypeFromConstant(objInvoke instanceof Integer ? (Integer) objInvoke : null));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m4255isFailureimpl(objM4249constructorimpl2)) {
                    objM4249constructorimpl2 = null;
                }
                BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid = (BillingChoiceScreenTypeAndroid) objM4249constructorimpl2;
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    Object objInvoke2 = (objM4249constructorimpl == null || (cls = objM4249constructorimpl.getClass()) == null || (method2 = cls.getMethod("isExternalLinkAvailable", new Class[0])) == null) ? null : method2.invoke(objM4249constructorimpl, new Object[0]);
                    objM4249constructorimpl3 = Result.m4249constructorimpl(objInvoke2 instanceof Boolean ? (Boolean) objInvoke2 : null);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM4249constructorimpl3 = Result.m4249constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m4255isFailureimpl(objM4249constructorimpl3)) {
                    objM4249constructorimpl3 = null;
                }
                ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, new BillingProgramAvailabilityResultAndroid(billingProgramAndroid, billingChoiceScreenTypeAndroid, z, (Boolean) objM4249constructorimpl3), null, 2, null);
            }
            return null;
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Object isBillingProgramAvailable(BillingProgramAndroid billingProgramAndroid, Continuation<? super BillingProgramAvailabilityResultAndroid> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04062(billingProgramAndroid, null), continuation);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$createBillingProgramReportingDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/BillingProgramReportingDetailsAndroid;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$createBillingProgramReportingDetails$2", f = "OpenIapModule.kt", i = {0, 0, 0}, l = {1296}, m = "invokeSuspend", n = {"client", "developerBillingTypeConstant", "billingProgramConstant"}, s = {"L$0", "L$1", "I$0"})
    static final class C04022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BillingProgramReportingDetailsAndroid>, Object> {
        final /* synthetic */ DeveloperBillingTypeAndroid $developerBillingType;
        final /* synthetic */ BillingProgramAndroid $program;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04022(BillingProgramAndroid billingProgramAndroid, DeveloperBillingTypeAndroid developerBillingTypeAndroid, Continuation<? super C04022> continuation) {
            super(2, continuation);
            this.$program = billingProgramAndroid;
            this.$developerBillingType = developerBillingTypeAndroid;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenIapModule.this.new C04022(this.$program, this.$developerBillingType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BillingProgramReportingDetailsAndroid> continuation) {
            return ((C04022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared, OpenIapError.DeveloperError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final BillingClient billingClient = OpenIapModule.this.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                if (!billingClient.isReady()) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                OpenIapLog.INSTANCE.debug("Creating billing program reporting details for: " + this.$program, OpenIapModule.TAG);
                final int iBillingProgramToConstant = OpenIapModule.this.billingProgramToConstant(this.$program);
                final Integer numDeveloperBillingTypeConstant = OpenIapModule.this.developerBillingTypeConstant(this.$program, this.$developerBillingType);
                ActiveStoreOperationRegistry activeStoreOperationRegistry = OpenIapModule.this.activeOperations;
                final BillingProgramAndroid billingProgramAndroid = this.$program;
                this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                this.L$1 = SpillingKt.nullOutSpilledVariable(numDeveloperBillingTypeConstant);
                this.I$0 = iBillingProgramToConstant;
                this.label = 1;
                obj = activeStoreOperationRegistry.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$createBillingProgramReportingDetails$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OpenIapModule.C04022.invokeSuspend$lambda$2(iBillingProgramToConstant, numDeveloperBillingTypeConstant, billingClient, billingProgramAndroid, (ActiveStoreOperationCompletion) obj2);
                    }
                }, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(int i, Integer num, BillingClient billingClient, final BillingProgramAndroid billingProgramAndroid, final ActiveStoreOperationCompletion activeStoreOperationCompletion) throws OpenIapError {
            try {
                try {
                    Class<?> cls = Class.forName("com.android.billingclient.api.BillingProgramReportingDetailsListener");
                    Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$createBillingProgramReportingDetails$2$$ExternalSyntheticLambda1
                        @Override // java.lang.reflect.InvocationHandler
                        public final Object invoke(Object obj, Method method, Object[] objArr) {
                            return OpenIapModule.C04022.invokeSuspend$lambda$2$lambda$0(activeStoreOperationCompletion, billingProgramAndroid, obj, method, objArr);
                        }
                    });
                    Class<?> cls2 = Class.forName("com.android.billingclient.api.BillingProgramReportingDetailsParams");
                    Class<?> cls3 = Class.forName("com.android.billingclient.api.BillingProgramReportingDetailsParams$Builder");
                    Object objInvoke = cls2.getMethod(InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]).invoke(null, new Object[0]);
                    cls3.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i));
                    if (num != null) {
                        try {
                            cls3.getMethod("setDeveloperBillingType", Integer.TYPE).invoke(objInvoke, Integer.valueOf(num.intValue()));
                        } catch (NoSuchMethodException e) {
                            OpenIapLog.INSTANCE.error("setDeveloperBillingType not found. Requires Billing Library 9.1.0+", e, OpenIapModule.TAG);
                            throw new OpenIapError.FeatureNotSupported(null, 1, null);
                        }
                    }
                    billingClient.getClass().getMethod("createBillingProgramReportingDetailsAsync", cls2, cls).invoke(billingClient, cls3.getMethod(InAppPurchaseConstants.METHOD_BUILD, new Class[0]).invoke(objInvoke, new Object[0]), objNewProxyInstance);
                    return Unit.INSTANCE;
                } catch (NoSuchMethodException e2) {
                    OpenIapLog.INSTANCE.error("createBillingProgramReportingDetailsAsync not found. Requires Billing Library 8.2.0+ (8.2.1+ for External Offer)", e2, OpenIapModule.TAG);
                    throw new OpenIapError.FeatureNotSupported("Billing program reporting details require Play Billing 8.2.0+ (8.2.1+ for External Offer)");
                }
            } catch (OpenIapError e3) {
                throw e3;
            } catch (ClassNotFoundException e4) {
                OpenIapLog.INSTANCE.error("BillingProgramReportingDetailsParams not found. Requires Billing Library 8.2.0+ (8.2.1+ for External Offer)", e4, OpenIapModule.TAG);
                throw new OpenIapError.FeatureNotSupported("Billing program reporting details require Play Billing 8.2.0+ (8.2.1+ for External Offer)");
            } catch (Exception e5) {
                OpenIapLog.INSTANCE.error("Failed to create billing program reporting details: " + e5.getMessage(), e5, OpenIapModule.TAG);
                String message = e5.getMessage();
                if (message == null) {
                    message = e5.getClass().getSimpleName();
                }
                throw new OpenIapError.PurchaseFailed(message);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invokeSuspend$lambda$2$lambda$0(ActiveStoreOperationCompletion activeStoreOperationCompletion, BillingProgramAndroid billingProgramAndroid, Object obj, Method method, Object[] objArr) {
            OpenIapError.UnknownError unknownError;
            if (Intrinsics.areEqual(method.getName(), "onCreateBillingProgramReportingDetailsResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                BillingResult billingResult = obj2 instanceof BillingResult ? (BillingResult) obj2 : null;
                Object orNull = objArr != null ? ArraysKt.getOrNull(objArr, 1) : null;
                if (billingResult != null && billingResult.getResponseCode() == 0 && orNull != null) {
                    try {
                        Object objInvoke = orNull.getClass().getMethod("getExternalTransactionToken", new Class[0]).invoke(orNull, new Object[0]);
                        String str = objInvoke instanceof String ? (String) objInvoke : null;
                        OpenIapLog.INSTANCE.debug("Billing program reporting token created", OpenIapModule.TAG);
                        if (str != null) {
                            ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, new BillingProgramReportingDetailsAndroid(billingProgramAndroid, str), null, 2, null);
                        } else {
                            ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.PurchaseFailed("Missing external transaction token"), null, 2, null);
                        }
                    } catch (Exception e) {
                        OpenIapLog.INSTANCE.error("Failed to extract token: " + e.getMessage(), e, OpenIapModule.TAG);
                        String message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.PurchaseFailed(message), null, 2, null);
                    }
                } else {
                    OpenIapLog.error$default(OpenIapLog.INSTANCE, "Reporting details creation failed: " + (billingResult != null ? billingResult.getDebugMessage() : null), null, OpenIapModule.TAG, 2, null);
                    if (billingResult == null || (unknownError = OpenIapErrorExtensionsKt.toOpenIapError(billingResult)) == null) {
                        unknownError = new OpenIapError.UnknownError("Missing Billing Program reporting result");
                    }
                    ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, unknownError, null, 2, null);
                }
            }
            return null;
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Object createBillingProgramReportingDetails(BillingProgramAndroid billingProgramAndroid, DeveloperBillingTypeAndroid developerBillingTypeAndroid, Continuation<? super BillingProgramReportingDetailsAndroid> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04022(billingProgramAndroid, developerBillingTypeAndroid, null), continuation);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$launchExternalLink$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$launchExternalLink$2", f = "OpenIapModule.kt", i = {0, 0, 0, 0}, l = {1432}, m = "invokeSuspend", n = {"client", "billingProgramConstant", "launchModeConstant", "linkTypeConstant"}, s = {"L$0", "I$0", "I$1", "I$2"})
    static final class C04072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ LaunchExternalLinkParamsAndroid $params;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$launchExternalLink$2$WhenMappings */
        /* JADX INFO: compiled from: OpenIapModule.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[ExternalLinkLaunchModeAndroid.values().length];
                try {
                    iArr[ExternalLinkLaunchModeAndroid.LaunchInExternalBrowserOrApp.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ExternalLinkLaunchModeAndroid.CallerWillLaunchLink.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ExternalLinkLaunchModeAndroid.Unspecified.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[ExternalLinkTypeAndroid.values().length];
                try {
                    iArr2[ExternalLinkTypeAndroid.LinkToDigitalContentOffer.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[ExternalLinkTypeAndroid.LinkToAppDownload.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[ExternalLinkTypeAndroid.Unspecified.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04072(LaunchExternalLinkParamsAndroid launchExternalLinkParamsAndroid, Activity activity, Continuation<? super C04072> continuation) {
            super(2, continuation);
            this.$params = launchExternalLinkParamsAndroid;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenIapModule.this.new C04072(this.$params, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C04072) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared, OpenIapError.DeveloperError {
            int i;
            int i2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            final BillingClient billingClient = OpenIapModule.this.billingClient;
            if (billingClient == null) {
                throw OpenIapError.NotPrepared.INSTANCE;
            }
            if (!billingClient.isReady()) {
                throw OpenIapError.NotPrepared.INSTANCE;
            }
            OpenIapLog.INSTANCE.debug("Launching external link: program=" + this.$params.getBillingProgram() + ", launchMode=" + this.$params.getLaunchMode() + ", linkType=" + this.$params.getLinkType(), OpenIapModule.TAG);
            final int iBillingProgramToConstant = OpenIapModule.this.billingProgramToConstant(this.$params.getBillingProgram());
            int i4 = WhenMappings.$EnumSwitchMapping$0[this.$params.getLaunchMode().ordinal()];
            if (i4 == 1) {
                i = 1;
            } else {
                if (i4 != 2) {
                    if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw new OpenIapError.DeveloperError("Cannot launch with UNSPECIFIED launch mode");
                }
                i = 2;
            }
            int i5 = WhenMappings.$EnumSwitchMapping$1[this.$params.getLinkType().ordinal()];
            if (i5 == 1) {
                i2 = 1;
            } else {
                if (i5 != 2) {
                    if (i5 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw new OpenIapError.DeveloperError("Cannot launch with UNSPECIFIED link type");
                }
                i2 = 2;
            }
            ActiveStoreOperationRegistry activeStoreOperationRegistry = OpenIapModule.this.activeOperations;
            final LaunchExternalLinkParamsAndroid launchExternalLinkParamsAndroid = this.$params;
            final Activity activity = this.$activity;
            final OpenIapModule openIapModule = OpenIapModule.this;
            final int i6 = i;
            final int i7 = i2;
            this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
            this.I$0 = iBillingProgramToConstant;
            this.I$1 = i;
            this.I$2 = i2;
            this.label = 1;
            Object objAwait = activeStoreOperationRegistry.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$launchExternalLink$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OpenIapModule.C04072.invokeSuspend$lambda$3(iBillingProgramToConstant, i6, i7, launchExternalLinkParamsAndroid, billingClient, activity, openIapModule, (ActiveStoreOperationCompletion) obj2);
                }
            }, this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(int i, int i2, int i3, LaunchExternalLinkParamsAndroid launchExternalLinkParamsAndroid, BillingClient billingClient, Activity activity, final OpenIapModule openIapModule, final ActiveStoreOperationCompletion activeStoreOperationCompletion) {
            try {
                Class<?> cls = Class.forName("com.android.billingclient.api.LaunchExternalLinkParams");
                Class<?> cls2 = Class.forName("com.android.billingclient.api.LaunchExternalLinkParams$Builder");
                Object objInvoke = cls.getMethod(InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]).invoke(null, new Object[0]);
                cls2.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i));
                cls2.getMethod("setLaunchMode", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i2));
                cls2.getMethod("setLinkType", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i3));
                cls2.getMethod("setLinkUri", Uri.class).invoke(objInvoke, Uri.parse(launchExternalLinkParamsAndroid.getLinkUri()));
                String externalTransactionToken = launchExternalLinkParamsAndroid.getExternalTransactionToken();
                if (externalTransactionToken != null) {
                    if (StringsKt.isBlank(externalTransactionToken)) {
                        externalTransactionToken = null;
                    }
                    if (externalTransactionToken != null) {
                        cls2.getMethod("setExternalTransactionToken", String.class).invoke(objInvoke, externalTransactionToken);
                    }
                }
                Object objInvoke2 = cls2.getMethod(InAppPurchaseConstants.METHOD_BUILD, new Class[0]).invoke(objInvoke, new Object[0]);
                Class<?> cls3 = Class.forName("com.android.billingclient.api.LaunchExternalLinkResponseListener");
                billingClient.getClass().getMethod("launchExternalLink", Activity.class, cls, cls3).invoke(billingClient, activity, objInvoke2, Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$launchExternalLink$2$$ExternalSyntheticLambda1
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return OpenIapModule.C04072.invokeSuspend$lambda$3$lambda$2(openIapModule, activeStoreOperationCompletion, obj, method, objArr);
                    }
                }));
            } catch (ClassNotFoundException unused) {
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.FeatureNotSupported(null, 1, null), null, 2, null);
            } catch (NoSuchMethodException e) {
                OpenIapLog.INSTANCE.error("launchExternalLink not found. Requires Billing Library 8.2.0+", e, OpenIapModule.TAG);
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.FeatureNotSupported(null, 1, null), null, 2, null);
            } catch (Exception e2) {
                OpenIapLog.INSTANCE.error("Failed to launch external link: " + e2.getMessage(), e2, OpenIapModule.TAG);
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.PurchaseFailed(message), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invokeSuspend$lambda$3$lambda$2(OpenIapModule openIapModule, ActiveStoreOperationCompletion activeStoreOperationCompletion, Object obj, Method method, Object[] objArr) {
            if (Intrinsics.areEqual(method.getName(), "onLaunchExternalLinkResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                BillingResult billingResultBillingResultError = obj2 instanceof BillingResult ? (BillingResult) obj2 : null;
                if (billingResultBillingResultError == null) {
                    billingResultBillingResultError = openIapModule.billingResultError("Missing external link launch result");
                }
                OpenIapLog.INSTANCE.debug("External link launch result: " + (billingResultBillingResultError != null ? Integer.valueOf(billingResultBillingResultError.getResponseCode()) : null) + " - " + (billingResultBillingResultError != null ? billingResultBillingResultError.getDebugMessage() : null), OpenIapModule.TAG);
                if (billingResultBillingResultError.getResponseCode() == 0) {
                    ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, true, null, 2, null);
                } else {
                    ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, OpenIapErrorExtensionsKt.toOpenIapError(billingResultBillingResultError), null, 2, null);
                }
            }
            return null;
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Object launchExternalLink(Activity activity, LaunchExternalLinkParamsAndroid launchExternalLinkParamsAndroid, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C04072(launchExternalLinkParamsAndroid, activity, null), continuation);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Object openRedeemOfferCode(Activity activity, Continuation<? super Boolean> continuation) {
        Object objM4249constructorimpl;
        OpenIapLog.INSTANCE.debug("Opening Google Play offer code redemption page", TAG);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/redeem"));
        intent.addFlags(268435456);
        try {
            Result.Companion companion = Result.INSTANCE;
            OpenIapModule openIapModule = this;
            activity.startActivity(intent);
            objM4249constructorimpl = Result.m4249constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(objM4249constructorimpl);
        if (thM4252exceptionOrNullimpl != null) {
            OpenIapLog.INSTANCE.warn("Failed to open offer code redemption page: " + thM4252exceptionOrNullimpl.getMessage(), TAG);
        }
        return Boxing.boxBoolean(Result.m4256isSuccessimpl(objM4249constructorimpl));
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$getBillingChoiceInfo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/BillingChoiceInfoAndroid;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$getBillingChoiceInfo$2", f = "OpenIapModule.kt", i = {0, 0, 0}, l = {1541}, m = "invokeSuspend", n = {"client", "program", "billingProgramConstant"}, s = {"L$0", "L$1", "I$0"})
    static final class C04042 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BillingChoiceInfoAndroid>, Object> {
        final /* synthetic */ GetBillingChoiceInfoParamsAndroid $params;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04042(GetBillingChoiceInfoParamsAndroid getBillingChoiceInfoParamsAndroid, Continuation<? super C04042> continuation) {
            super(2, continuation);
            this.$params = getBillingChoiceInfoParamsAndroid;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenIapModule.this.new C04042(this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BillingChoiceInfoAndroid> continuation) {
            return ((C04042) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared, OpenIapError.DeveloperError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final BillingClient billingClient = OpenIapModule.this.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                if (billingClient.isReady()) {
                    BillingProgramAndroid billingProgramAndroidBillingChoiceProgramOrDefault = OpenIapModule.this.billingChoiceProgramOrDefault(this.$params.getBillingProgram());
                    final int iBillingProgramToConstant = OpenIapModule.this.billingProgramToConstant(billingProgramAndroidBillingChoiceProgramOrDefault);
                    if (billingProgramAndroidBillingChoiceProgramOrDefault == BillingProgramAndroid.BillingChoice) {
                        ActiveStoreOperationRegistry activeStoreOperationRegistry = OpenIapModule.this.activeOperations;
                        final OpenIapModule openIapModule = OpenIapModule.this;
                        final GetBillingChoiceInfoParamsAndroid getBillingChoiceInfoParamsAndroid = this.$params;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(billingProgramAndroidBillingChoiceProgramOrDefault);
                        this.I$0 = iBillingProgramToConstant;
                        this.label = 1;
                        obj = activeStoreOperationRegistry.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$getBillingChoiceInfo$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return OpenIapModule.C04042.invokeSuspend$lambda$3(iBillingProgramToConstant, openIapModule, getBillingChoiceInfoParamsAndroid, billingClient, (ActiveStoreOperationCompletion) obj2);
                            }
                        }, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new OpenIapError.DeveloperError("getBillingChoiceInfo only supports BILLING_CHOICE");
                    }
                } else {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(int i, OpenIapModule openIapModule, GetBillingChoiceInfoParamsAndroid getBillingChoiceInfoParamsAndroid, BillingClient billingClient, final ActiveStoreOperationCompletion activeStoreOperationCompletion) {
            try {
                Class<?> cls = Class.forName("com.android.billingclient.api.GetBillingChoiceInfoParams");
                Class<?> cls2 = Class.forName("com.android.billingclient.api.GetBillingChoiceInfoParams$Builder");
                Object objInvoke = cls.getMethod(InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]).invoke(null, new Object[0]);
                cls2.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i));
                cls2.getMethod("setPlayBillingChoiceImageLayout", String.class).invoke(objInvoke, openIapModule.billingChoiceImageLayoutConstant(getBillingChoiceInfoParamsAndroid.getPlayBillingChoiceImageLayout()));
                String userLocale = getBillingChoiceInfoParamsAndroid.getUserLocale();
                if (userLocale != null) {
                    if (StringsKt.isBlank(userLocale)) {
                        userLocale = null;
                    }
                    if (userLocale != null) {
                        cls2.getMethod("setUserLocale", Locale.class).invoke(objInvoke, Locale.forLanguageTag(userLocale));
                    }
                }
                Object objInvoke2 = cls2.getMethod(InAppPurchaseConstants.METHOD_BUILD, new Class[0]).invoke(objInvoke, new Object[0]);
                Class<?> cls3 = Class.forName("com.android.billingclient.api.BillingChoiceInfoResponseListener");
                billingClient.getClass().getMethod("getBillingChoiceInfoAsync", cls, cls3).invoke(billingClient, objInvoke2, Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$getBillingChoiceInfo$2$$ExternalSyntheticLambda1
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return OpenIapModule.C04042.invokeSuspend$lambda$3$lambda$2(activeStoreOperationCompletion, obj, method, objArr);
                    }
                }));
            } catch (ClassNotFoundException e) {
                OpenIapLog.INSTANCE.error("GetBillingChoiceInfoParams not found. Requires Billing Library 9.1.0+", e, OpenIapModule.TAG);
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.FeatureNotSupported(null, 1, null), null, 2, null);
            } catch (NoSuchMethodException e2) {
                OpenIapLog.INSTANCE.error("getBillingChoiceInfoAsync not found. Requires Billing Library 9.1.0+", e2, OpenIapModule.TAG);
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.FeatureNotSupported(null, 1, null), null, 2, null);
            } catch (Exception e3) {
                OpenIapLog.INSTANCE.error("Failed to get Billing Choice info: " + e3.getMessage(), e3, OpenIapModule.TAG);
                String message = e3.getMessage();
                if (message == null) {
                    message = e3.getClass().getSimpleName();
                }
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.PurchaseFailed(message), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invokeSuspend$lambda$3$lambda$2(ActiveStoreOperationCompletion activeStoreOperationCompletion, Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
            OpenIapError.UnknownError unknownError;
            if (Intrinsics.areEqual(method.getName(), "onBillingChoiceInfoResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                BillingResult billingResult = obj2 instanceof BillingResult ? (BillingResult) obj2 : null;
                Object orNull = objArr != null ? ArraysKt.getOrNull(objArr, 1) : null;
                if (billingResult != null && billingResult.getResponseCode() == 0 && orNull != null) {
                    Object objInvoke = orNull.getClass().getMethod("getPlayBillingChoiceImageUrl", new Class[0]).invoke(orNull, new Object[0]);
                    String str = objInvoke instanceof String ? (String) objInvoke : null;
                    Object objInvoke2 = orNull.getClass().getMethod("getPlayBillingLoyaltyInfo", new Class[0]).invoke(orNull, new Object[0]);
                    String str2 = objInvoke2 instanceof String ? (String) objInvoke2 : null;
                    String str3 = str;
                    if (str3 == null || StringsKt.isBlank(str3)) {
                        ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.PurchaseFailed("Missing Play Billing choice image URL"), null, 2, null);
                    } else {
                        ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, new BillingChoiceInfoAndroid(str, str2), null, 2, null);
                    }
                } else {
                    if (billingResult == null || (unknownError = OpenIapErrorExtensionsKt.toOpenIapError(billingResult)) == null) {
                        unknownError = new OpenIapError.UnknownError("Missing Billing Choice info result");
                    }
                    ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, unknownError, null, 2, null);
                }
            }
            return null;
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Object getBillingChoiceInfo(GetBillingChoiceInfoParamsAndroid getBillingChoiceInfoParamsAndroid, Continuation<? super BillingChoiceInfoAndroid> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04042(getBillingChoiceInfoParamsAndroid, null), continuation);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$showBillingProgramInformationDialog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/BillingResultAndroid;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$showBillingProgramInformationDialog$2", f = "OpenIapModule.kt", i = {0, 0, 0}, l = {1629}, m = "invokeSuspend", n = {"client", "program", "billingProgramConstant"}, s = {"L$0", "L$1", "I$0"})
    static final class C04092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BillingResultAndroid>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ BillingProgramInformationDialogParamsAndroid $params;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04092(BillingProgramInformationDialogParamsAndroid billingProgramInformationDialogParamsAndroid, Activity activity, Continuation<? super C04092> continuation) {
            super(2, continuation);
            this.$params = billingProgramInformationDialogParamsAndroid;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenIapModule.this.new C04092(this.$params, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BillingResultAndroid> continuation) {
            return ((C04092) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared, OpenIapError.DeveloperError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final BillingClient billingClient = OpenIapModule.this.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                if (billingClient.isReady()) {
                    BillingProgramAndroid billingProgramAndroidBillingChoiceProgramOrDefault = OpenIapModule.this.billingChoiceProgramOrDefault(this.$params.getBillingProgram());
                    final int iBillingProgramToConstant = OpenIapModule.this.billingProgramToConstant(billingProgramAndroidBillingChoiceProgramOrDefault);
                    if (billingProgramAndroidBillingChoiceProgramOrDefault == BillingProgramAndroid.BillingChoice) {
                        ActiveStoreOperationRegistry activeStoreOperationRegistry = OpenIapModule.this.activeOperations;
                        final BillingProgramInformationDialogParamsAndroid billingProgramInformationDialogParamsAndroid = this.$params;
                        final Activity activity = this.$activity;
                        final OpenIapModule openIapModule = OpenIapModule.this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(billingProgramAndroidBillingChoiceProgramOrDefault);
                        this.I$0 = iBillingProgramToConstant;
                        this.label = 1;
                        obj = activeStoreOperationRegistry.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$showBillingProgramInformationDialog$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return OpenIapModule.C04092.invokeSuspend$lambda$1(iBillingProgramToConstant, billingProgramInformationDialogParamsAndroid, billingClient, activity, openIapModule, (ActiveStoreOperationCompletion) obj2);
                            }
                        }, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new OpenIapError.DeveloperError("showBillingProgramInformationDialog only supports BILLING_CHOICE");
                    }
                } else {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(int i, BillingProgramInformationDialogParamsAndroid billingProgramInformationDialogParamsAndroid, BillingClient billingClient, Activity activity, final OpenIapModule openIapModule, final ActiveStoreOperationCompletion activeStoreOperationCompletion) {
            try {
                Class<?> cls = Class.forName("com.android.billingclient.api.BillingProgramInformationDialogParams");
                Class<?> cls2 = Class.forName("com.android.billingclient.api.BillingProgramInformationDialogParams$Builder");
                Object objInvoke = cls.getMethod(InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]).invoke(null, new Object[0]);
                cls2.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i));
                cls2.getMethod("setExternalTransactionToken", String.class).invoke(objInvoke, billingProgramInformationDialogParamsAndroid.getExternalTransactionToken());
                Object objInvoke2 = cls2.getMethod(InAppPurchaseConstants.METHOD_BUILD, new Class[0]).invoke(objInvoke, new Object[0]);
                Class<?> cls3 = Class.forName("com.android.billingclient.api.BillingProgramInformationDialogListener");
                billingClient.getClass().getMethod("showBillingProgramInformationDialog", Activity.class, cls, cls3).invoke(billingClient, activity, objInvoke2, Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$showBillingProgramInformationDialog$2$$ExternalSyntheticLambda0
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return OpenIapModule.C04092.invokeSuspend$lambda$1$lambda$0(openIapModule, activeStoreOperationCompletion, obj, method, objArr);
                    }
                }));
            } catch (ClassNotFoundException e) {
                OpenIapLog.INSTANCE.error("BillingProgramInformationDialogParams not found. Requires Billing Library 9.1.0+", e, OpenIapModule.TAG);
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.FeatureNotSupported(null, 1, null), null, 2, null);
            } catch (NoSuchMethodException e2) {
                OpenIapLog.INSTANCE.error("showBillingProgramInformationDialog not found. Requires Billing Library 9.1.0+", e2, OpenIapModule.TAG);
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.FeatureNotSupported(null, 1, null), null, 2, null);
            } catch (Exception e3) {
                OpenIapLog.INSTANCE.error("Failed to show Billing Program information dialog: " + e3.getMessage(), e3, OpenIapModule.TAG);
                String message = e3.getMessage();
                if (message == null) {
                    message = e3.getClass().getSimpleName();
                }
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.PurchaseFailed(message), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invokeSuspend$lambda$1$lambda$0(OpenIapModule openIapModule, ActiveStoreOperationCompletion activeStoreOperationCompletion, Object obj, Method method, Object[] objArr) {
            if (Intrinsics.areEqual(method.getName(), "onBillingProgramInformationDialogResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                BillingResult billingResultBillingResultError = obj2 instanceof BillingResult ? (BillingResult) obj2 : null;
                if (billingResultBillingResultError == null) {
                    billingResultBillingResultError = openIapModule.billingResultError("Missing Billing Program information dialog result");
                }
                ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, BillingResultConvertersKt.toOpenIapBillingResult(billingResultBillingResultError), null, 2, null);
            }
            return null;
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Object showBillingProgramInformationDialog(Activity activity, BillingProgramInformationDialogParamsAndroid billingProgramInformationDialogParamsAndroid, Continuation<? super BillingResultAndroid> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C04092(billingProgramInformationDialogParamsAndroid, activity, null), continuation);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$showInAppMessages$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/InAppMessageResultAndroid;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$showInAppMessages$2", f = "OpenIapModule.kt", i = {0, 0}, l = {1683}, m = "invokeSuspend", n = {"$this$withContext", "client"}, s = {"L$0", "L$1"})
    static final class C04102 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InAppMessageResultAndroid>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ InAppMessageParamsAndroid $params;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04102(InAppMessageParamsAndroid inAppMessageParamsAndroid, Activity activity, Continuation<? super C04102> continuation) {
            super(2, continuation);
            this.$params = inAppMessageParamsAndroid;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04102 c04102 = OpenIapModule.this.new C04102(this.$params, this.$activity, continuation);
            c04102.L$0 = obj;
            return c04102;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InAppMessageResultAndroid> continuation) {
            return ((C04102) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared {
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final BillingClient billingClient = OpenIapModule.this.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                if (billingClient.isReady()) {
                    ActiveStoreOperationRegistry activeStoreOperationRegistry = OpenIapModule.this.activeOperations;
                    final InAppMessageParamsAndroid inAppMessageParamsAndroid = this.$params;
                    final OpenIapModule openIapModule = OpenIapModule.this;
                    final Activity activity = this.$activity;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(billingClient);
                    this.label = 1;
                    obj = activeStoreOperationRegistry.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$showInAppMessages$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OpenIapModule.C04102.invokeSuspend$lambda$4(inAppMessageParamsAndroid, openIapModule, billingClient, activity, coroutineScope, (ActiveStoreOperationCompletion) obj2);
                        }
                    }, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:12:0x0039 A[Catch: Exception -> 0x00d2, ClassNotFoundException -> 0x0107, NoSuchMethodException -> 0x011c, TryCatch #2 {ClassNotFoundException -> 0x0107, NoSuchMethodException -> 0x011c, Exception -> 0x00d2, blocks: (B:3:0x0009, B:5:0x0026, B:7:0x002c, B:13:0x003f, B:14:0x0043, B:16:0x0049, B:17:0x006b, B:19:0x00b7, B:22:0x00bd, B:24:0x00c3, B:12:0x0039), top: B:37:0x0009 }] */
        public static final Unit invokeSuspend$lambda$4(InAppMessageParamsAndroid inAppMessageParamsAndroid, final OpenIapModule openIapModule, BillingClient billingClient, Activity activity, final CoroutineScope coroutineScope, final ActiveStoreOperationCompletion activeStoreOperationCompletion) {
            List<InAppMessageCategoryAndroid> listListOf;
            try {
                Class<?> cls = Class.forName("com.android.billingclient.api.InAppMessageParams");
                Class<?> cls2 = Class.forName("com.android.billingclient.api.InAppMessageParams$Builder");
                Object objInvoke = cls.getMethod(InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]).invoke(null, new Object[0]);
                if (inAppMessageParamsAndroid == null || (listListOf = inAppMessageParamsAndroid.getCategories()) == null) {
                    listListOf = CollectionsKt.listOf(InAppMessageCategoryAndroid.Transactional);
                } else {
                    if (listListOf.isEmpty()) {
                        listListOf = null;
                    }
                    if (listListOf == null) {
                        listListOf = CollectionsKt.listOf(InAppMessageCategoryAndroid.Transactional);
                    }
                }
                Iterator<InAppMessageCategoryAndroid> it = listListOf.iterator();
                while (it.hasNext()) {
                    cls2.getMethod("addInAppMessageCategoryToShow", Integer.TYPE).invoke(objInvoke, Integer.valueOf(openIapModule.inAppMessageCategoryToConstant(it.next())));
                }
                Object objInvoke2 = cls2.getMethod(InAppPurchaseConstants.METHOD_BUILD, new Class[0]).invoke(objInvoke, new Object[0]);
                Class<?> cls3 = Class.forName("com.android.billingclient.api.InAppMessageResponseListener");
                Object objInvoke3 = billingClient.getClass().getMethod("showInAppMessages", Activity.class, cls, cls3).invoke(billingClient, activity, objInvoke2, Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$showInAppMessages$2$$ExternalSyntheticLambda1
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return OpenIapModule.C04102.invokeSuspend$lambda$4$lambda$3(coroutineScope, activeStoreOperationCompletion, openIapModule, obj, method, objArr);
                    }
                }));
                BillingResult billingResult = objInvoke3 instanceof BillingResult ? (BillingResult) objInvoke3 : null;
                if (billingResult != null && billingResult.getResponseCode() != 0) {
                    ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.PurchaseFailed(billingResult.getDebugMessage()), null, 2, null);
                }
            } catch (ClassNotFoundException e) {
                OpenIapLog.INSTANCE.error("InAppMessageParams not found. Requires Billing Library 4.1.0+", e, OpenIapModule.TAG);
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.FeatureNotSupported(null, 1, null), null, 2, null);
            } catch (NoSuchMethodException e2) {
                OpenIapLog.INSTANCE.error("showInAppMessages not found. Requires Billing Library 4.1.0+", e2, OpenIapModule.TAG);
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.FeatureNotSupported(null, 1, null), null, 2, null);
            } catch (Exception e3) {
                OpenIapLog.INSTANCE.error("Failed to show in-app messages: " + e3.getMessage(), e3, OpenIapModule.TAG);
                String message = e3.getMessage();
                if (message == null) {
                    message = e3.getClass().getSimpleName();
                }
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, new OpenIapError.PurchaseFailed(message), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invokeSuspend$lambda$4$lambda$3(CoroutineScope coroutineScope, ActiveStoreOperationCompletion activeStoreOperationCompletion, OpenIapModule openIapModule, Object obj, Method method, Object[] objArr) {
            Object objM4249constructorimpl;
            Object objM4249constructorimpl2;
            Class<?> cls;
            Method method2;
            Class<?> cls2;
            Method method3;
            if (Intrinsics.areEqual(method.getName(), "onInAppMessageResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Object objInvoke = (obj2 == null || (cls2 = obj2.getClass()) == null || (method3 = cls2.getMethod(InAppPurchaseConstants.METHOD_GET_RESPONSE_CODE, new Class[0])) == null) ? null : method3.invoke(obj2, new Object[0]);
                    objM4249constructorimpl = Result.m4249constructorimpl(objInvoke instanceof Integer ? (Integer) objInvoke : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                    objM4249constructorimpl = null;
                }
                Integer num = (Integer) objM4249constructorimpl;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Object objInvoke2 = (obj2 == null || (cls = obj2.getClass()) == null || (method2 = cls.getMethod("getPurchaseToken", new Class[0])) == null) ? null : method2.invoke(obj2, new Object[0]);
                    objM4249constructorimpl2 = Result.m4249constructorimpl(objInvoke2 instanceof String ? (String) objInvoke2 : null);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m4255isFailureimpl(objM4249constructorimpl2)) {
                    objM4249constructorimpl2 = null;
                }
                ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, new InAppMessageResultAndroid((String) objM4249constructorimpl2, openIapModule.inAppMessageResponseCodeFromConstant(num)), null, 2, null);
            }
            return null;
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Object showInAppMessages(Activity activity, InAppMessageParamsAndroid inAppMessageParamsAndroid, Continuation<? super InAppMessageResultAndroid> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C04102(inAppMessageParamsAndroid, activity, null), continuation);
    }

    public final void enableBillingProgram(BillingProgramAndroid program) {
        Intrinsics.checkNotNullParameter(program, "program");
        if (program != BillingProgramAndroid.Unspecified) {
            synchronized (this.connectionLifecycleLock) {
                this.pendingBillingPrograms.add(program);
            }
            OpenIapLog.INSTANCE.debug("Billing program queued for next connection: " + program, TAG);
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<RequestPurchaseProps, Continuation<? super RequestPurchaseResult>, Object> getRequestPurchase() {
        return this.requestPurchase;
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$getAvailableItems$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Ldev/hyo/openiap/Purchase;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$getAvailableItems$2", f = "OpenIapModule.kt", i = {0, 0}, l = {2222}, m = "invokeSuspend", n = {"client", "billingType"}, s = {"L$0", "L$1"})
    static final class C04032 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Purchase>>, Object> {
        final /* synthetic */ ProductQueryType $type;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04032(ProductQueryType productQueryType, Continuation<? super C04032> continuation) {
            super(2, continuation);
            this.$type = productQueryType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenIapModule.this.new C04032(this.$type, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Purchase>> continuation) {
            return ((C04032) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BillingClient billingClient = OpenIapModule.this.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                String str = this.$type == ProductQueryType.Subs ? BillingClient.ProductType.SUBS : BillingClient.ProductType.INAPP;
                this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                obj = HelpersKt.queryPurchases$default(billingClient, OpenIapModule.this.activeOperations, str, false, this, 8, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final Object getAvailableItems(ProductQueryType productQueryType, Continuation<? super List<? extends Purchase>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04032(productQueryType, null), continuation);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function3<Purchase, Boolean, Continuation<? super Unit>, Object> getFinishTransaction() {
        return this.finishTransaction;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<String, Continuation<? super Boolean>, Object> getAcknowledgePurchaseAndroid() {
        return this.acknowledgePurchaseAndroid;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<String, Continuation<? super Boolean>, Object> getConsumePurchaseAndroid() {
        return this.consumePurchaseAndroid;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<DeepLinkOptions, Continuation<? super Unit>, Object> getDeepLinkToSubscriptions() {
        return this.deepLinkToSubscriptions;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function1<Continuation<? super Unit>, Object> getRestorePurchases() {
        return this.restorePurchases;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<VerifyPurchaseProps, Continuation<? super VerifyPurchaseResult>, Object> getValidateReceipt() {
        return this.validateReceipt;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<VerifyPurchaseProps, Continuation<? super VerifyPurchaseResult>, Object> getVerifyPurchase() {
        return this.verifyPurchase;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public Function2<VerifyPurchaseWithProviderProps, Continuation<? super VerifyPurchaseWithProviderResult>, Object> getVerifyPurchaseWithProvider() {
        return this.verifyPurchaseWithProvider;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public QueryHandlers getQueryHandlers() {
        return this.queryHandlers;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public MutationHandlers getMutationHandlers() {
        return this.mutationHandlers;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public SubscriptionHandlers getSubscriptionHandlers() {
        return this.subscriptionHandlers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitPurchaseError(OpenIapError error) {
        for (OpenIapPurchaseErrorListener openIapPurchaseErrorListener : this.purchaseErrorListeners) {
            try {
                Result.Companion companion = Result.INSTANCE;
                OpenIapModule openIapModule = this;
                openIapPurchaseErrorListener.onPurchaseError(error);
                Result.m4249constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$getStorefront$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$getStorefront$2", f = "OpenIapModule.kt", i = {0}, l = {2447}, m = "invokeSuspend", n = {"client"}, s = {"L$0"})
    static final class C04052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        Object L$0;
        int label;

        C04052(Continuation<? super C04052> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenIapModule.this.new C04052(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C04052) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final BillingClient billingClient = OpenIapModule.this.billingClient;
                    if (billingClient == null) {
                        CommonHelpersKt.emitFailureAndThrow(OpenIapError.NotPrepared.INSTANCE, new OpenIapModule$getStorefront$2$client$1(OpenIapModule.this));
                        throw new KotlinNothingValueException();
                    }
                    if (billingClient.isReady()) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                        this.label = 1;
                        obj = OpenIapModule.this.activeOperations.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$getStorefront$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return OpenIapModule.C04052.invokeSuspend$lambda$1(billingClient, (ActiveStoreOperationCompletion) obj2);
                            }
                        }, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        CommonHelpersKt.emitFailureAndThrow(OpenIapError.NotPrepared.INSTANCE, new AnonymousClass1(OpenIapModule.this));
                        throw new KotlinNothingValueException();
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (String) obj;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                OpenIapError.ServiceUnavailable serviceUnavailable = e2 instanceof OpenIapError ? (OpenIapError) e2 : null;
                if (serviceUnavailable == null) {
                    serviceUnavailable = new OpenIapError.ServiceUnavailable(e2.getMessage());
                }
                OpenIapLog.INSTANCE.warn("getStorefront failed: " + serviceUnavailable.getMessage(), OpenIapModule.TAG);
                OpenIapModule.this.emitPurchaseError(serviceUnavailable);
                throw serviceUnavailable;
            }
        }

        /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$getStorefront$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: OpenIapModule.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<OpenIapError, Unit> {
            AnonymousClass1(Object obj) {
                super(1, obj, OpenIapModule.class, "emitPurchaseError", "emitPurchaseError(Ldev/hyo/openiap/OpenIapError;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OpenIapError openIapError) {
                invoke2(openIapError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OpenIapError p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                ((OpenIapModule) this.receiver).emitPurchaseError(p0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(BillingClient billingClient, final ActiveStoreOperationCompletion activeStoreOperationCompletion) {
            billingClient.getBillingConfigAsync(GetBillingConfigParams.newBuilder().build(), new BillingConfigResponseListener() { // from class: dev.hyo.openiap.OpenIapModule$getStorefront$2$$ExternalSyntheticLambda1
                @Override // com.android.billingclient.api.BillingConfigResponseListener
                public final void onBillingConfigResponse(BillingResult billingResult, BillingConfig billingConfig) {
                    OpenIapModule.C04052.invokeSuspend$lambda$1$lambda$0(activeStoreOperationCompletion, billingResult, billingConfig);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(ActiveStoreOperationCompletion activeStoreOperationCompletion, BillingResult billingResult, BillingConfig billingConfig) {
            String countryCode;
            if (billingResult.getResponseCode() != 0) {
                ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, OpenIapErrorExtensionsKt.toOpenIapError(billingResult), null, 2, null);
                return;
            }
            if (billingConfig != null) {
                try {
                    countryCode = billingConfig.getCountryCode();
                } catch (OpenIapError e) {
                    ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, e, null, 2, null);
                    return;
                }
            } else {
                countryCode = null;
            }
            ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, CommonHelpersKt.requireAuthoritativeStorefrontCountry(countryCode), null, 2, null);
        }
    }

    public final Object getStorefront(Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04052(null), continuation);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void addPurchaseUpdateListener(OpenIapPurchaseUpdateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.purchaseUpdateListeners.add(listener);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void removePurchaseUpdateListener(OpenIapPurchaseUpdateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.purchaseUpdateListeners.remove(listener);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void addPurchaseErrorListener(OpenIapPurchaseErrorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.purchaseErrorListeners.add(listener);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void removePurchaseErrorListener(OpenIapPurchaseErrorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.purchaseErrorListeners.remove(listener);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void addUserChoiceBillingListener(OpenIapUserChoiceBillingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.userChoiceBillingListeners.add(listener);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void removeUserChoiceBillingListener(OpenIapUserChoiceBillingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.userChoiceBillingListeners.remove(listener);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void addDeveloperProvidedBillingListener(OpenIapDeveloperProvidedBillingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.developerProvidedBillingListeners.add(listener);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void removeDeveloperProvidedBillingListener(OpenIapDeveloperProvidedBillingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.developerProvidedBillingListeners.remove(listener);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void addSubscriptionBillingIssueListener(OpenIapSubscriptionBillingIssueListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.subscriptionBillingIssueListeners.add(listener);
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void removeSubscriptionBillingIssueListener(OpenIapSubscriptionBillingIssueListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.subscriptionBillingIssueListeners.remove(listener);
    }

    @Override // com.android.billingclient.api.PurchasesUpdatedListener
    public void onPurchasesUpdated(BillingResult billingResult, List<? extends com.android.billingclient.api.Purchase> purchases) {
        BillingClient billingClient;
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        synchronized (this.connectionLifecycleLock) {
            billingClient = this.billingClient;
        }
        if (billingClient == null) {
            return;
        }
        onPurchasesUpdated(billingClient, listenerOwner(billingClient), billingResult, purchases);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifySuspendedSubscriptions(List<? extends Purchase> purchases, ActiveStoreListenerOwner<BillingClient> owner) {
        String purchaseToken;
        if (this.subscriptionBillingIssueListeners.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Purchase purchase : purchases) {
            Pair pair = null;
            PurchaseAndroid purchaseAndroid = purchase instanceof PurchaseAndroid ? (PurchaseAndroid) purchase : null;
            if (purchaseAndroid != null && Intrinsics.areEqual((Object) purchaseAndroid.isSuspendedAndroid(), (Object) true) && (purchaseToken = purchaseAndroid.getPurchaseToken()) != null) {
                pair = TuplesKt.to(purchaseAndroid, purchaseToken);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        final ArrayList arrayList2 = arrayList;
        List<PurchaseAndroid> listEmptyList = (List) owner.claim(new Function0() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenIapModule.notifySuspendedSubscriptions$lambda$36(arrayList2, this);
            }
        });
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        for (PurchaseAndroid purchaseAndroid2 : listEmptyList) {
            Iterator<OpenIapSubscriptionBillingIssueListener> it = this.subscriptionBillingIssueListeners.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                try {
                    it.next().onSubscriptionBillingIssue(purchaseAndroid2);
                } catch (Throwable th) {
                    OpenIapLog.INSTANCE.error("subscriptionBillingIssue listener threw", th, TAG);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List notifySuspendedSubscriptions$lambda$36(List list, OpenIapModule openIapModule) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            PurchaseAndroid purchaseAndroid = (PurchaseAndroid) pair.component1();
            if (!openIapModule.emittedBillingIssueTokens.add((String) pair.component2())) {
                purchaseAndroid = null;
            }
            if (purchaseAndroid != null) {
                arrayList.add(purchaseAndroid);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean deliverPurchasesIfActive(final List<? extends Purchase> purchases, final ActiveStoreListenerOwner<BillingClient> owner) {
        return owner.deliver(new Function0() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenIapModule.deliverPurchasesIfActive$lambda$38(this.f$0, purchases, owner);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deliverPurchasesIfActive$lambda$38(OpenIapModule openIapModule, List list, ActiveStoreListenerOwner activeStoreListenerOwner) {
        openIapModule.notifySuspendedSubscriptions(list, activeStoreListenerOwner);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            Iterator<OpenIapPurchaseUpdateListener> it2 = openIapModule.purchaseUpdateListeners.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                OpenIapPurchaseUpdateListener next = it2.next();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    next.onPurchaseUpdated(purchase);
                    Result.m4249constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m4249constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ void reconcilePurchaseFlowError$default(OpenIapModule openIapModule, BillingClient billingClient, ActiveStoreListenerOwner activeStoreListenerOwner, PendingPurchaseSnapshot pendingPurchaseSnapshot, OpenIapError openIapError, String str, Double d, boolean z, int i, Object obj) {
        openIapModule.reconcilePurchaseFlowError(billingClient, activeStoreListenerOwner, pendingPurchaseSnapshot, openIapError, str, (i & 32) != 0 ? null : d, (i & 64) != 0 ? false : z);
    }

    private final void reconcilePurchaseFlowError(final BillingClient sourceClient, final ActiveStoreListenerOwner<BillingClient> owner, final PendingPurchaseSnapshot pendingRequest, final OpenIapError error, final String reason, Double purchasedSinceMillis, final boolean deliverIfRequestCompletedElsewhere) {
        String requestedProductType = pendingRequest.getRequestedProductType();
        if (requestedProductType == null) {
            Function1<Result<? extends List<? extends Purchase>>, Unit> callback = pendingRequest.getCallback();
            Result.Companion companion = Result.INSTANCE;
            finishPurchaseCallback(sourceClient, callback, Result.m4249constructorimpl(CollectionsKt.emptyList()), error, true);
        } else {
            OpenIapLog.INSTANCE.debug(reason + " received via listener; querying owned purchases for " + pendingRequest.getRequestedSkus(), TAG);
            HelpersKt.queryAlreadyOwnedPurchases(sourceClient, requestedProductType, CollectionsKt.toList(pendingRequest.getRequestedSkus()), pendingRequest.getSelectedBasePlanIdsBySku(), purchasedSinceMillis, purchasedSinceMillis != null ? 3 : 1, AMBIGUOUS_PURCHASE_QUERY_RETRY_DELAY_MILLIS, new Function2() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(OpenIapModule.reconcilePurchaseFlowError$lambda$40(this.f$0, ((Long) obj).longValue(), (Function0) obj2));
                }
            }, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenIapModule.reconcilePurchaseFlowError$lambda$41(reason, this, sourceClient, pendingRequest, error, deliverIfRequestCompletedElsewhere, owner, (List) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean reconcilePurchaseFlowError$lambda$40(OpenIapModule openIapModule, long j, final Function0 retry) {
        Intrinsics.checkNotNullParameter(retry, "retry");
        return openIapModule.getMainHandler().postDelayed(new Runnable() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                retry.invoke();
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reconcilePurchaseFlowError$lambda$41(String str, OpenIapModule openIapModule, BillingClient billingClient, PendingPurchaseSnapshot pendingPurchaseSnapshot, OpenIapError openIapError, boolean z, ActiveStoreListenerOwner activeStoreListenerOwner, List recovered) {
        Intrinsics.checkNotNullParameter(recovered, "recovered");
        if (recovered.isEmpty()) {
            OpenIapLog.INSTANCE.warn(str + " recovery found no matching owned purchases", TAG);
            Function1<Result<? extends List<? extends Purchase>>, Unit> callback = pendingPurchaseSnapshot.getCallback();
            Result.Companion companion = Result.INSTANCE;
            openIapModule.finishPurchaseCallback(billingClient, callback, Result.m4249constructorimpl(CollectionsKt.emptyList()), openIapError, true);
            return Unit.INSTANCE;
        }
        PendingPurchaseSnapshot pendingPurchaseSnapshotClaimPurchaseCallback = openIapModule.claimPurchaseCallback(billingClient, pendingPurchaseSnapshot.getCallback(), true);
        OpenIapLog.INSTANCE.debug("Recovered " + recovered.size() + " owned purchase(s) after " + str, TAG);
        boolean zDeliverPurchasesIfActive = (pendingPurchaseSnapshotClaimPurchaseCallback != null || z) ? openIapModule.deliverPurchasesIfActive(recovered, activeStoreListenerOwner) : false;
        if (pendingPurchaseSnapshotClaimPurchaseCallback != null) {
            Function1<Result<? extends List<? extends Purchase>>, Unit> callback2 = pendingPurchaseSnapshotClaimPurchaseCallback.getCallback();
            Result.Companion companion2 = Result.INSTANCE;
            callback2.invoke(Result.m4248boximpl(Result.m4249constructorimpl(recovered)));
        } else {
            OpenIapLog.INSTANCE.warn("Purchase request completed elsewhere; recovered purchases delivered to active listeners=" + zDeliverPurchasesIfActive, TAG);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0150 A[EDGE_INSN: B:37:0x0150->B:38:0x0151 BREAK  A[LOOP:2: B:32:0x0138->B:159:?]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0196  */
    /* JADX WARN: Code duplicated, block: B:69:0x019b  */
    /* JADX WARN: Code duplicated, block: B:71:0x019e  */
    /* JADX WARN: Code duplicated, block: B:74:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:75:0x01af  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void onPurchasesUpdated(final BillingClient sourceClient, ActiveStoreListenerOwner<BillingClient> owner, BillingResult billingResult, List<? extends com.android.billingclient.api.Purchase> purchases) {
        ArrayList arrayListEmptyList;
        Double launchStartedAtMillis;
        boolean z;
        String requestedProductType;
        String basePlanId;
        List<ProductDetails.SubscriptionOfferDetails> listEmptyList;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails;
        Map<String, String> selectedBasePlanIdsBySku;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (Intrinsics.areEqual(owner.claim(new Function0() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(OpenIapModule.onPurchasesUpdated$lambda$43(objectRef, this, sourceClient));
            }
        }), (Object) true)) {
            PendingPurchaseSnapshot pendingPurchaseSnapshot = (PendingPurchaseSnapshot) objectRef.element;
            OpenIapLog.INSTANCE.debug("onPurchasesUpdated: code=" + billingResult.getResponseCode() + " msg=" + billingResult.getDebugMessage() + " count=" + (purchases != null ? purchases.size() : 0), TAG);
            if (purchases != null) {
                int i = 0;
                for (Iterator it = purchases.iterator(); it.hasNext(); it = it) {
                    com.android.billingclient.api.Purchase purchase = (com.android.billingclient.api.Purchase) it.next();
                    OpenIapLog.INSTANCE.debug("[Purchase " + i + "] orderId=" + purchase.getOrderId() + " state=" + purchase.getPurchaseState() + " autoRenew=" + purchase.isAutoRenewing() + " acknowledged=" + purchase.isAcknowledged() + " products=" + purchase.getProducts(), TAG);
                    i++;
                }
            }
            if (billingResult.getResponseCode() != 0) {
                SubResponseCodeAndroid openIapSubResponseCode = BillingResultConvertersKt.toOpenIapSubResponseCode(billingResult.getOnPurchasesUpdatedSubResponseCode());
                int responseCode = billingResult.getResponseCode();
                if (responseCode != -1 && responseCode != 12) {
                    if (responseCode == 1) {
                        OpenIapError openIapErrorWithSubResponseCode$openiap_playRelease = new OpenIapError.UserCancelled(billingResult.getDebugMessage()).withSubResponseCode$openiap_playRelease(openIapSubResponseCode);
                        if (pendingPurchaseSnapshot != null) {
                            Function1<Result<? extends List<? extends Purchase>>, Unit> callback = pendingPurchaseSnapshot.getCallback();
                            Result.Companion companion = Result.INSTANCE;
                            finishPurchaseCallback(sourceClient, callback, Result.m4249constructorimpl(CollectionsKt.emptyList()), openIapErrorWithSubResponseCode$openiap_playRelease, true);
                            return;
                        }
                        return;
                    }
                    if (responseCode != 2 && responseCode != 6) {
                        if (responseCode == 7) {
                            OpenIapError openIapErrorFromBillingResponseCode = OpenIapErrorExtensionsKt.fromBillingResponseCode(OpenIapError.INSTANCE, billingResult.getResponseCode(), billingResult.getDebugMessage(), openIapSubResponseCode);
                            if (pendingPurchaseSnapshot != null) {
                                reconcilePurchaseFlowError$default(this, sourceClient, owner, pendingPurchaseSnapshot, openIapErrorFromBillingResponseCode, "ITEM_ALREADY_OWNED", null, true, 32, null);
                                return;
                            } else {
                                OpenIapLog.INSTANCE.warn("Purchase failed: code=" + billingResult.getResponseCode() + " msg=" + openIapErrorFromBillingResponseCode.getMessage(), TAG);
                                return;
                            }
                        }
                        OpenIapError openIapErrorFromBillingResponseCode2 = OpenIapErrorExtensionsKt.fromBillingResponseCode(OpenIapError.INSTANCE, billingResult.getResponseCode(), billingResult.getDebugMessage(), openIapSubResponseCode);
                        OpenIapLog.INSTANCE.warn("Purchase failed: code=" + billingResult.getResponseCode() + " msg=" + openIapErrorFromBillingResponseCode2.getMessage(), TAG);
                        if (pendingPurchaseSnapshot != null) {
                            Function1<Result<? extends List<? extends Purchase>>, Unit> callback2 = pendingPurchaseSnapshot.getCallback();
                            Result.Companion companion2 = Result.INSTANCE;
                            finishPurchaseCallback(sourceClient, callback2, Result.m4249constructorimpl(CollectionsKt.emptyList()), openIapErrorFromBillingResponseCode2, true);
                            return;
                        }
                        return;
                    }
                }
                OpenIapError openIapErrorFromBillingResponseCode3 = OpenIapErrorExtensionsKt.fromBillingResponseCode(OpenIapError.INSTANCE, billingResult.getResponseCode(), billingResult.getDebugMessage(), openIapSubResponseCode);
                Double launchStartedAtMillis2 = pendingPurchaseSnapshot != null ? pendingPurchaseSnapshot.getLaunchStartedAtMillis() : null;
                if (pendingPurchaseSnapshot != null && launchStartedAtMillis2 != null) {
                    reconcilePurchaseFlowError$default(this, sourceClient, owner, pendingPurchaseSnapshot, openIapErrorFromBillingResponseCode3, "ambiguous purchase-flow error " + billingResult.getResponseCode(), launchStartedAtMillis2, false, 64, null);
                    return;
                } else {
                    OpenIapLog.INSTANCE.warn("Purchase failed: code=" + billingResult.getResponseCode() + " msg=" + openIapErrorFromBillingResponseCode3.getMessage(), TAG);
                    return;
                }
            }
            if (purchases != null) {
                List<? extends com.android.billingclient.api.Purchase> list = purchases;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (com.android.billingclient.api.Purchase purchase2 : list) {
                    List<String> products = purchase2.getProducts();
                    Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
                    String str = (String) CollectionsKt.firstOrNull((List) products);
                    ProductDetails productDetails = str != null ? this.productManager.get(str) : null;
                    if (pendingPurchaseSnapshot == null) {
                        z = false;
                        break;
                    }
                    List<String> products2 = purchase2.getProducts();
                    Intrinsics.checkNotNullExpressionValue(products2, "getProducts(...)");
                    List<String> list2 = products2;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (pendingPurchaseSnapshot.getRequestedSkus().contains((String) it2.next())) {
                                    z = true;
                                    break;
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    if (productDetails == null || (requestedProductType = productDetails.getProductType()) == null) {
                        if (pendingPurchaseSnapshot == null || (requestedProductType = pendingPurchaseSnapshot.getRequestedProductType()) == null || !z) {
                            requestedProductType = null;
                        }
                        if (requestedProductType == null) {
                            if (purchase2.isAutoRenewing()) {
                                requestedProductType = BillingClient.ProductType.SUBS;
                            } else {
                                requestedProductType = BillingClient.ProductType.INAPP;
                            }
                        }
                    }
                    if (!Intrinsics.areEqual(requestedProductType, BillingClient.ProductType.SUBS)) {
                        basePlanId = null;
                    } else if (str == null) {
                        if (productDetails != null) {
                            listEmptyList = productDetails.getSubscriptionOfferDetails();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) CollectionsKt.singleOrNull((List) listEmptyList);
                        if (subscriptionOfferDetails != null) {
                            basePlanId = subscriptionOfferDetails.getBasePlanId();
                        } else {
                            basePlanId = null;
                        }
                    } else {
                        basePlanId = (pendingPurchaseSnapshot == null || (selectedBasePlanIdsBySku = pendingPurchaseSnapshot.getSelectedBasePlanIdsBySku()) == null) ? null : selectedBasePlanIdsBySku.get(str);
                        if (basePlanId == null) {
                            if (productDetails != null) {
                                listEmptyList = productDetails.getSubscriptionOfferDetails();
                            } else {
                                listEmptyList = null;
                            }
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) CollectionsKt.singleOrNull((List) listEmptyList);
                            if (subscriptionOfferDetails != null) {
                                basePlanId = subscriptionOfferDetails.getBasePlanId();
                            } else {
                                basePlanId = null;
                            }
                        } else {
                            if (!z) {
                                basePlanId = null;
                            }
                            if (basePlanId == null) {
                                if (productDetails != null) {
                                    listEmptyList = productDetails.getSubscriptionOfferDetails();
                                } else {
                                    listEmptyList = null;
                                }
                                if (listEmptyList == null) {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) CollectionsKt.singleOrNull((List) listEmptyList);
                                if (subscriptionOfferDetails != null) {
                                    basePlanId = subscriptionOfferDetails.getBasePlanId();
                                } else {
                                    basePlanId = null;
                                }
                            }
                        }
                    }
                    OpenIapLog.INSTANCE.debug("Mapping purchase products=" + purchase2.getProducts() + " to type=" + requestedProductType + " basePlanId=" + basePlanId + " (cached=" + (productDetails != null) + ")", TAG);
                    arrayList.add(BillingConverters.INSTANCE.toPurchase(purchase2, requestedProductType, basePlanId));
                }
                ArrayList arrayList2 = arrayList;
                if (pendingPurchaseSnapshot == null || (launchStartedAtMillis = pendingPurchaseSnapshot.getLaunchStartedAtMillis()) == null) {
                    arrayListEmptyList = null;
                } else {
                    double dDoubleValue = launchStartedAtMillis.doubleValue();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        PurchaseAndroid purchaseAndroid = (PurchaseAndroid) obj;
                        double transactionDate = purchaseAndroid.getTransactionDate();
                        List listListOf = CollectionsKt.listOf(purchaseAndroid.getProductId());
                        List<String> ids = purchaseAndroid.getIds();
                        if (ids == null) {
                            ids = CollectionsKt.emptyList();
                        }
                        if (CommonHelpersKt.isPurchaseForPendingRequest(transactionDate, CollectionsKt.plus((Collection) listListOf, (Iterable) ids), pendingPurchaseSnapshot.getRequestedSkus(), dDoubleValue)) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayListEmptyList = arrayList3;
                }
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = CollectionsKt.emptyList();
                }
                List list3 = arrayListEmptyList;
                PendingPurchaseSnapshot pendingPurchaseSnapshotClaimPurchaseCallback = (list3.isEmpty() || pendingPurchaseSnapshot == null) ? null : claimPurchaseCallback(sourceClient, pendingPurchaseSnapshot.getCallback(), true);
                OpenIapLog.INSTANCE.debug("Mapped purchases count=" + arrayList2.size(), TAG);
                if (!deliverPurchasesIfActive(arrayList2, owner)) {
                    OpenIapLog.INSTANCE.warn("Ignoring purchase update from an inactive BillingClient connection", TAG);
                }
                if (pendingPurchaseSnapshotClaimPurchaseCallback != null) {
                    Function1<Result<? extends List<? extends Purchase>>, Unit> callback3 = pendingPurchaseSnapshotClaimPurchaseCallback.getCallback();
                    Result.Companion companion3 = Result.INSTANCE;
                    callback3.invoke(Result.m4248boximpl(Result.m4249constructorimpl(arrayListEmptyList)));
                    return;
                } else if (!list3.isEmpty() && pendingPurchaseSnapshot != null) {
                    OpenIapLog.INSTANCE.warn("Purchase request completed elsewhere; delivered purchase update to listeners only", TAG);
                    return;
                } else {
                    if (arrayList2.isEmpty() || pendingPurchaseSnapshot == null) {
                        return;
                    }
                    OpenIapLog.INSTANCE.warn("Ignoring unrelated purchase update while another purchase is pending", TAG);
                    return;
                }
            }
            OpenIapLog.INSTANCE.debug("Purchase successful but purchases list is null (DEFERRED mode)", TAG);
            if ((pendingPurchaseSnapshot != null ? pendingPurchaseSnapshot.getLaunchStartedAtMillis() : null) != null) {
                Function1<Result<? extends List<? extends Purchase>>, Unit> callback4 = pendingPurchaseSnapshot.getCallback();
                Result.Companion companion4 = Result.INSTANCE;
                finishPurchaseCallback$default(this, sourceClient, callback4, Result.m4249constructorimpl(CollectionsKt.emptyList()), null, true, 8, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean onPurchasesUpdated$lambda$43(Ref.ObjectRef objectRef, OpenIapModule openIapModule, BillingClient billingClient) {
        T t;
        PendingPurchaseSnapshot pendingPurchaseSnapshot = openIapModule.pendingPurchase;
        if (pendingPurchaseSnapshot == null || pendingPurchaseSnapshot.getClient() != billingClient) {
            t = pendingPurchaseSnapshot;
            t = 0;
        }
        t = pendingPurchaseSnapshot;
        objectRef.element = t;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingClient buildBillingClient(BillingConnectionConfiguration configuration, long sourceGeneration) throws Exception {
        OpenIapLog.INSTANCE.debug("=== buildBillingClient START ===", TAG);
        OpenIapLog.INSTANCE.debug("alternativeBillingMode: " + configuration.getAlternativeBillingMode(), TAG);
        final AtomicReference atomicReference = new AtomicReference();
        final ActiveStoreListenerOwner<BillingClient> activeStoreListenerOwnerListenerOwner = listenerOwner(new OpenIapModule$buildBillingClient$eventOwner$1(atomicReference), sourceGeneration);
        BillingClient.Builder builderEnablePendingPurchases = BillingClient.newBuilder(this.context).setListener(new PurchasesUpdatedListener() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda15
            @Override // com.android.billingclient.api.PurchasesUpdatedListener
            public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                OpenIapModule.buildBillingClient$lambda$53(atomicReference, this, activeStoreListenerOwnerListenerOwner, billingResult, list);
            }
        }).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build());
        Intrinsics.checkNotNullExpressionValue(builderEnablePendingPurchases, "enablePendingPurchases(...)");
        enableAutoServiceReconnectionIfAvailable(builderEnablePendingPurchases);
        int i = WhenMappings.$EnumSwitchMapping$4[configuration.getAlternativeBillingMode().ordinal()];
        if (i == 1) {
            OpenIapLog.INSTANCE.debug("Standard Google Play billing mode", TAG);
        } else if (i == 2) {
            OpenIapLog.INSTANCE.debug("=== USER CHOICE BILLING INITIALIZATION ===", TAG);
            try {
                Class<?> cls = Class.forName("com.android.billingclient.api.UserChoiceBillingListener");
                builderEnablePendingPurchases.getClass().getMethod("enableUserChoiceBilling", cls).invoke(builderEnablePendingPurchases, Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda16
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return OpenIapModule.buildBillingClient$lambda$60(this.f$0, activeStoreListenerOwnerListenerOwner, obj, method, objArr);
                    }
                }));
                OpenIapLog.INSTANCE.debug("✓ User choice billing enabled successfully", TAG);
                if (this.userChoiceBillingListener != null) {
                    OpenIapLog.INSTANCE.debug("✓ UserChoiceBillingListener registered", TAG);
                } else {
                    OpenIapLog.INSTANCE.warn("⚠ No UserChoiceBillingListener provided", TAG);
                }
                OpenIapLog.INSTANCE.debug("=== END USER CHOICE BILLING INITIALIZATION ===", TAG);
            } catch (Exception e) {
                OpenIapLog.INSTANCE.warn("✗ Failed to enable user choice billing: " + e.getClass().getSimpleName() + ": " + e.getMessage(), TAG);
                OpenIapLog.INSTANCE.warn("User choice billing requires Billing Library 7.0+ and Google Play Console setup", TAG);
                throw e;
            }
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            OpenIapLog.INSTANCE.debug("=== ALTERNATIVE BILLING ONLY INITIALIZATION ===", TAG);
            try {
                Method[] methods = builderEnablePendingPurchases.getClass().getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                Method[] methodArr = methods;
                ArrayList arrayList = new ArrayList(methodArr.length);
                for (Method method : methodArr) {
                    arrayList.add(method.getName());
                }
                OpenIapLog.INSTANCE.debug("All BillingClient.Builder methods: " + CollectionsKt.sorted(arrayList), TAG);
            } catch (Exception e2) {
                OpenIapLog.INSTANCE.warn("Could not list methods: " + e2.getMessage(), TAG);
            }
            try {
                OpenIapLog.INSTANCE.debug("Attempting to call enableAlternativeBillingOnly()...", TAG);
                Method method2 = builderEnablePendingPurchases.getClass().getMethod("enableAlternativeBillingOnly", new Class[0]);
                OpenIapLog.INSTANCE.debug("Method found: " + method2, TAG);
                method2.invoke(builderEnablePendingPurchases, new Object[0]);
                OpenIapLog.INSTANCE.debug("✓ Alternative billing only enabled successfully", TAG);
                OpenIapLog.INSTANCE.debug("=== END ALTERNATIVE BILLING ONLY INITIALIZATION ===", TAG);
            } catch (NoSuchMethodException e3) {
                OpenIapLog.INSTANCE.error("✗ enableAlternativeBillingOnly() method not found", e3, TAG);
                OpenIapLog.error$default(OpenIapLog.INSTANCE, "This method requires Billing Library 6.2+", null, TAG, 2, null);
                OpenIapLog.error$default(OpenIapLog.INSTANCE, "Current library version: 9.1.0", null, TAG, 2, null);
                OpenIapLog.error$default(OpenIapLog.INSTANCE, "Alternative billing will NOT work - standard Google Play billing will be used", null, TAG, 2, null);
                throw e3;
            } catch (Exception e4) {
                OpenIapLog.INSTANCE.error("✗ Failed to enable alternative billing only: " + e4.getClass().getSimpleName() + ": " + e4.getMessage(), e4, TAG);
                throw e4;
            }
        }
        if (!configuration.getBillingPrograms().isEmpty()) {
            OpenIapLog.INSTANCE.debug("=== BILLING PROGRAMS INITIALIZATION ===", TAG);
            for (BillingProgramAndroid billingProgramAndroid : configuration.getBillingPrograms()) {
                if (billingProgramAndroid == BillingProgramAndroid.UserChoiceBilling) {
                    OpenIapLog.INSTANCE.debug("✓ User Choice Billing handled via AlternativeBillingMode", TAG);
                } else {
                    int i2 = WhenMappings.$EnumSwitchMapping$0[billingProgramAndroid.ordinal()];
                    if (i2 != 5 && i2 != 6) {
                        int iBillingProgramToConstant = billingProgramToConstant(billingProgramAndroid);
                        if (billingProgramAndroid == BillingProgramAndroid.ExternalPayments || (billingProgramAndroid == BillingProgramAndroid.BillingChoice && configuration.getBillingChoiceScreenType() != BillingChoiceScreenTypeAndroid.DeveloperRendered)) {
                            try {
                                enableBillingProgramWithDeveloperListener(builderEnablePendingPurchases, billingProgramAndroid, iBillingProgramToConstant, activeStoreListenerOwnerListenerOwner);
                                OpenIapLog.INSTANCE.debug("✓ Billing program enabled with developer listener: " + billingProgramAndroid, TAG);
                            } catch (NoSuchMethodException e5) {
                                OpenIapLog.INSTANCE.warn("✗ EnableBillingProgramParams not found for " + billingProgramAndroid, TAG);
                                throw e5;
                            } catch (Exception e6) {
                                OpenIapLog.INSTANCE.warn("✗ Failed to enable billing program " + billingProgramAndroid + ": " + e6.getMessage(), TAG);
                                throw e6;
                            }
                        } else if (billingProgramAndroid == BillingProgramAndroid.BillingChoice) {
                            try {
                                enableBillingProgramWithoutDeveloperListener(builderEnablePendingPurchases, billingProgramAndroid, iBillingProgramToConstant);
                                OpenIapLog.INSTANCE.debug("✓ Developer-rendered Billing Choice enabled without developer listener", TAG);
                            } catch (NoSuchMethodException e7) {
                                OpenIapLog.INSTANCE.warn("✗ EnableBillingProgramParams not found for " + billingProgramAndroid, TAG);
                                throw e7;
                            } catch (Exception e8) {
                                OpenIapLog.INSTANCE.warn("✗ Failed to enable billing program " + billingProgramAndroid + ": " + e8.getMessage(), TAG);
                                throw e8;
                            }
                        } else {
                            try {
                                builderEnablePendingPurchases.getClass().getMethod("enableBillingProgram", Integer.TYPE).invoke(builderEnablePendingPurchases, Integer.valueOf(iBillingProgramToConstant));
                                OpenIapLog.INSTANCE.debug("✓ Billing program enabled: " + billingProgramAndroid + " (constant=" + iBillingProgramToConstant + ")", TAG);
                            } catch (NoSuchMethodException e9) {
                                OpenIapLog.INSTANCE.warn("✗ enableBillingProgram not found. Requires Billing Library 8.2.0+", TAG);
                                throw e9;
                            } catch (Exception e10) {
                                OpenIapLog.INSTANCE.warn("✗ Failed to enable billing program " + billingProgramAndroid + ": " + e10.getMessage(), TAG);
                                throw e10;
                            }
                        }
                    }
                }
            }
            OpenIapLog.INSTANCE.debug("=== END BILLING PROGRAMS INITIALIZATION ===", TAG);
        }
        OpenIapLog.INSTANCE.debug("=== buildBillingClient END ===", TAG);
        BillingClient billingClientBuild = builderEnablePendingPurchases.build();
        Intrinsics.checkNotNullExpressionValue(billingClientBuild, "build(...)");
        atomicReference.set(billingClientBuild);
        return billingClientBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildBillingClient$lambda$53(AtomicReference atomicReference, OpenIapModule openIapModule, ActiveStoreListenerOwner activeStoreListenerOwner, BillingResult result, List list) {
        Intrinsics.checkNotNullParameter(result, "result");
        BillingClient billingClient = (BillingClient) atomicReference.get();
        if (billingClient != null) {
            openIapModule.onPurchasesUpdated(billingClient, activeStoreListenerOwner, result, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object buildBillingClient$lambda$60(final OpenIapModule openIapModule, ActiveStoreListenerOwner activeStoreListenerOwner, Object obj, Method method, Object[] objArr) {
        Class<?> cls;
        Object objM4249constructorimpl;
        DeveloperProvidedBillingProductAndroid developerProvidedBillingProductAndroid;
        Class<?> cls2;
        ProductType productType;
        if (Intrinsics.areEqual(method.getName(), "userSelectedAlternativeBilling")) {
            OpenIapLog.INSTANCE.debug("=== USER SELECTED ALTERNATIVE BILLING ===", TAG);
            Object obj2 = objArr != null ? objArr[0] : null;
            OpenIapLog.INSTANCE.debug("UserChoiceDetails received (sensitive fields redacted)", TAG);
            if (obj2 != null) {
                try {
                    cls = obj2.getClass();
                } catch (Exception e) {
                    OpenIapLog.INSTANCE.error("Error processing user choice details", e, TAG);
                }
            } else {
                cls = null;
            }
            Method method2 = cls != null ? cls.getMethod("getExternalTransactionToken", new Class[0]) : null;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(cls != null ? cls.getMethod("getOriginalExternalTransactionId", new Class[0]) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                objM4249constructorimpl = null;
            }
            Method method3 = (Method) objM4249constructorimpl;
            Method method4 = cls != null ? cls.getMethod("getProducts", new Class[0]) : null;
            Object objInvoke = method2 != null ? method2.invoke(obj2, new Object[0]) : null;
            final String str = objInvoke instanceof String ? (String) objInvoke : null;
            Object objInvoke2 = method3 != null ? method3.invoke(obj2, new Object[0]) : null;
            String str2 = objInvoke2 instanceof String ? (String) objInvoke2 : null;
            Object objInvoke3 = method4 != null ? method4.invoke(obj2, new Object[0]) : null;
            List list = objInvoke3 instanceof List ? (List) objInvoke3 : null;
            if (str == null || list == null) {
                OpenIapLog.INSTANCE.warn("Failed to extract user choice details", TAG);
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (obj3 == null || (cls2 = obj3.getClass()) == null) {
                        developerProvidedBillingProductAndroid = null;
                    } else {
                        Object objInvoke4 = cls2.getMethod("getId", new Class[0]).invoke(obj3, new Object[0]);
                        String str3 = objInvoke4 instanceof String ? (String) objInvoke4 : null;
                        if (str3 != null) {
                            Object objInvoke5 = cls2.getMethod("getType", new Class[0]).invoke(obj3, new Object[0]);
                            String str4 = objInvoke5 instanceof String ? (String) objInvoke5 : null;
                            if (Intrinsics.areEqual(str4, BillingClient.ProductType.INAPP)) {
                                productType = ProductType.InApp;
                            } else if (Intrinsics.areEqual(str4, BillingClient.ProductType.SUBS)) {
                                productType = ProductType.Subs;
                            }
                            Object objInvoke6 = cls2.getMethod("getOfferToken", new Class[0]).invoke(obj3, new Object[0]);
                            String str5 = objInvoke6 instanceof String ? (String) objInvoke6 : null;
                            if (str5 == null || StringsKt.isBlank(str5)) {
                                str5 = null;
                            }
                            developerProvidedBillingProductAndroid = new DeveloperProvidedBillingProductAndroid(str3, str5, productType);
                        }
                        developerProvidedBillingProductAndroid = null;
                    }
                    if (developerProvidedBillingProductAndroid != null) {
                        arrayList.add(developerProvidedBillingProductAndroid);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((DeveloperProvidedBillingProductAndroid) it.next()).getId());
                }
                final ArrayList arrayList5 = arrayList4;
                OpenIapLog.INSTANCE.debug("External transaction token received", TAG);
                OpenIapLog.INSTANCE.debug("Products: " + arrayList5, TAG);
                final UserChoiceBillingDetails userChoiceBillingDetails = new UserChoiceBillingDetails(str, arrayList5, arrayList2, str2);
                activeStoreListenerOwner.deliver(new Function0() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OpenIapModule.buildBillingClient$lambda$60$lambda$59(this.f$0, userChoiceBillingDetails, str, arrayList5);
                    }
                });
            }
            OpenIapLog.INSTANCE.debug("==========================================", TAG);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildBillingClient$lambda$60$lambda$59(OpenIapModule openIapModule, UserChoiceBillingDetails userChoiceBillingDetails, String str, List list) {
        UserChoiceBillingListener userChoiceBillingListener = openIapModule.userChoiceBillingListener;
        if (userChoiceBillingListener != null) {
            try {
                userChoiceBillingListener.onUserSelectedAlternativeBilling(new UserChoiceDetails(str, list));
            } catch (Exception e) {
                OpenIapLog.INSTANCE.warn("Legacy UserChoiceBilling listener error: " + e.getMessage(), TAG);
            }
        }
        Iterator<OpenIapUserChoiceBillingListener> it = openIapModule.userChoiceBillingListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                it.next().onUserChoiceBilling(userChoiceBillingDetails);
            } catch (Exception e2) {
                OpenIapLog.INSTANCE.warn("UserChoiceBilling listener error: " + e2.getMessage(), TAG);
            }
        }
        return Unit.INSTANCE;
    }

    private final void enableAutoServiceReconnectionIfAvailable(BillingClient.Builder builder) {
        try {
            builder.getClass().getMethod("enableAutoServiceReconnection", new Class[0]).invoke(builder, new Object[0]);
            OpenIapLog.INSTANCE.debug("✓ Auto service reconnection enabled", TAG);
        } catch (NoSuchMethodException unused) {
            OpenIapLog.INSTANCE.warn("Auto service reconnection unavailable. Requires Billing Library 8.0+.", TAG);
        } catch (Throwable th) {
            OpenIapLog.INSTANCE.warn("Failed to enable auto service reconnection: " + th.getMessage(), TAG);
        }
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    public void setActivity(Activity activity) {
        this.currentActivityRef = activity != null ? new WeakReference<>(activity) : null;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    @Deprecated(message = "Use addUserChoiceBillingListener and removeUserChoiceBillingListener instead. Scheduled for removal in OpenIAP 3.0.")
    public void setUserChoiceBillingListener(UserChoiceBillingListener listener) {
        this.userChoiceBillingListener = listener;
    }

    @Override // dev.hyo.openiap.OpenIapProtocol
    @Deprecated(message = "Use addDeveloperProvidedBillingListener and removeDeveloperProvidedBillingListener instead. Scheduled for removal in OpenIAP 3.0.")
    public void setDeveloperProvidedBillingListener(DeveloperProvidedBillingListener listener) {
        this.developerProvidedBillingListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applySubscriptionProductReplacementParams(BillingFlowParams.ProductDetailsParams.Builder builder, SubscriptionProductReplacementParamsAndroid params) throws OpenIapError {
        try {
            int replacementModeConstant = SubscriptionReplacementModeAndroidExtKt.toReplacementModeConstant(params.getReplacementMode());
            Class<?> cls = Class.forName("com.android.billingclient.api.BillingFlowParams$ProductDetailsParams$SubscriptionProductReplacementParams");
            Class<?> cls2 = Class.forName("com.android.billingclient.api.BillingFlowParams$ProductDetailsParams$SubscriptionProductReplacementParams$Builder");
            Object objInvoke = cls.getMethod(InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]).invoke(null, new Object[0]);
            cls2.getMethod("setOldProductId", String.class).invoke(objInvoke, params.getOldProductId());
            cls2.getMethod("setReplacementMode", Integer.TYPE).invoke(objInvoke, Integer.valueOf(replacementModeConstant));
            builder.getClass().getMethod("setSubscriptionProductReplacementParams", cls).invoke(builder, cls2.getMethod(InAppPurchaseConstants.METHOD_BUILD, new Class[0]).invoke(objInvoke, new Object[0]));
            OpenIapLog.INSTANCE.debug("Applied SubscriptionProductReplacementParams: oldProductId=" + params.getOldProductId() + ", mode=" + params.getReplacementMode() + " (constant=" + replacementModeConstant + ")", TAG);
        } catch (OpenIapError e) {
            throw e;
        } catch (ClassNotFoundException unused) {
            OpenIapLog.INSTANCE.warn("SubscriptionProductReplacementParams class not found. Requires Billing Library 8.1.0+.", TAG);
            throw new OpenIapError.FeatureNotSupported("Subscription product replacement requires Play Billing 8.1.0+");
        } catch (NoSuchMethodException unused2) {
            OpenIapLog.INSTANCE.warn("setSubscriptionProductReplacementParams not found. Requires Billing Library 8.1.0+.", TAG);
            throw new OpenIapError.FeatureNotSupported("Subscription product replacement requires Play Billing 8.1.0+");
        } catch (Exception e2) {
            OpenIapLog.INSTANCE.error("Failed to apply SubscriptionProductReplacementParams: " + e2.getMessage(), e2, TAG);
            String message = e2.getMessage();
            if (message == null) {
                message = "Invalid subscription product replacement parameters";
            }
            throw new OpenIapError.DeveloperError(message);
        }
    }

    private final void enableBillingProgramWithDeveloperListener(BillingClient.Builder builder, BillingProgramAndroid program, int programConstant, final ActiveStoreListenerOwner<BillingClient> listenerOwner) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        OpenIapLog.INSTANCE.debug("=== BILLING PROGRAM INITIALIZATION WITH DEVELOPER LISTENER: " + program + " ===", TAG);
        Class<?> cls = Class.forName("com.android.billingclient.api.DeveloperProvidedBillingListener");
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda11
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return OpenIapModule.enableBillingProgramWithDeveloperListener$lambda$71(listenerOwner, this, obj, method, objArr);
            }
        });
        Class<?> cls2 = Class.forName("com.android.billingclient.api.EnableBillingProgramParams");
        Class<?> cls3 = Class.forName("com.android.billingclient.api.EnableBillingProgramParams$Builder");
        Object objInvoke = cls2.getMethod(InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]).invoke(null, new Object[0]);
        cls3.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(programConstant));
        cls3.getMethod("setDeveloperProvidedBillingListener", cls).invoke(objInvoke, objNewProxyInstance);
        builder.getClass().getMethod("enableBillingProgram", cls2).invoke(builder, cls3.getMethod(InAppPurchaseConstants.METHOD_BUILD, new Class[0]).invoke(objInvoke, new Object[0]));
        OpenIapLog.INSTANCE.debug("✓ DeveloperProvidedBillingListener registered", TAG);
        OpenIapLog.INSTANCE.debug("=== END BILLING PROGRAM INITIALIZATION WITH DEVELOPER LISTENER ===", TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object enableBillingProgramWithDeveloperListener$lambda$71(ActiveStoreListenerOwner activeStoreListenerOwner, final OpenIapModule openIapModule, Object obj, Method method, Object[] objArr) {
        Class<?> cls;
        DeveloperProvidedBillingProductAndroid developerProvidedBillingProductAndroid;
        Class<?> cls2;
        ProductType productType;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        if (Intrinsics.areEqual(method.getName(), "onUserSelectedDeveloperBilling")) {
            OpenIapLog.INSTANCE.debug("=== USER SELECTED DEVELOPER PROVIDED BILLING ===", TAG);
            Object obj2 = objArr != null ? objArr[0] : null;
            OpenIapLog.INSTANCE.debug("DeveloperProvidedBillingDetails received (sensitive fields redacted)", TAG);
            if (obj2 != null) {
                try {
                    cls = obj2.getClass();
                } catch (Exception e) {
                    OpenIapLog.INSTANCE.error("Error processing developer billing details", e, TAG);
                }
            } else {
                cls = null;
            }
            Object objInvoke = (cls == null || (method5 = cls.getMethod("getExternalTransactionToken", new Class[0])) == null) ? null : method5.invoke(obj2, new Object[0]);
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            final String str2 = (str == null || StringsKt.isBlank(str)) ? null : str;
            Object objInvoke2 = (cls == null || (method4 = cls.getMethod("getLinkUri", new Class[0])) == null) ? null : method4.invoke(obj2, new Object[0]);
            String str3 = objInvoke2 instanceof String ? (String) objInvoke2 : null;
            final String str4 = (str3 == null || StringsKt.isBlank(str3)) ? null : str3;
            Object objInvoke3 = (cls == null || (method3 = cls.getMethod("getOriginalExternalTransactionId", new Class[0])) == null) ? null : method3.invoke(obj2, new Object[0]);
            String str5 = objInvoke3 instanceof String ? (String) objInvoke3 : null;
            final String str6 = (str5 == null || StringsKt.isBlank(str5)) ? null : str5;
            Object objInvoke4 = (cls == null || (method2 = cls.getMethod("getProducts", new Class[0])) == null) ? null : method2.invoke(obj2, new Object[0]);
            List listEmptyList = objInvoke4 instanceof List ? (List) objInvoke4 : null;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listEmptyList) {
                if (obj3 == null || (cls2 = obj3.getClass()) == null) {
                    developerProvidedBillingProductAndroid = null;
                } else {
                    Object objInvoke5 = cls2.getMethod("getId", new Class[0]).invoke(obj3, new Object[0]);
                    String str7 = objInvoke5 instanceof String ? (String) objInvoke5 : null;
                    if (str7 != null) {
                        Object objInvoke6 = cls2.getMethod("getType", new Class[0]).invoke(obj3, new Object[0]);
                        String str8 = objInvoke6 instanceof String ? (String) objInvoke6 : null;
                        if (Intrinsics.areEqual(str8, BillingClient.ProductType.INAPP)) {
                            productType = ProductType.InApp;
                        } else if (Intrinsics.areEqual(str8, BillingClient.ProductType.SUBS)) {
                            productType = ProductType.Subs;
                        }
                        Object objInvoke7 = cls2.getMethod("getOfferToken", new Class[0]).invoke(obj3, new Object[0]);
                        String str9 = objInvoke7 instanceof String ? (String) objInvoke7 : null;
                        if (str9 == null || StringsKt.isBlank(str9)) {
                            str9 = null;
                        }
                        developerProvidedBillingProductAndroid = new DeveloperProvidedBillingProductAndroid(str7, str9, productType);
                    }
                    developerProvidedBillingProductAndroid = null;
                }
                if (developerProvidedBillingProductAndroid != null) {
                    arrayList.add(developerProvidedBillingProductAndroid);
                }
            }
            final ArrayList arrayList2 = arrayList;
            final DeveloperProvidedBillingDetailsAndroid developerProvidedBillingDetailsAndroid = new DeveloperProvidedBillingDetailsAndroid(str2, str4, str6, arrayList2);
            activeStoreListenerOwner.deliver(new Function0() { // from class: dev.hyo.openiap.OpenIapModule$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OpenIapModule.enableBillingProgramWithDeveloperListener$lambda$71$lambda$70(this.f$0, developerProvidedBillingDetailsAndroid, str2, str4, str6, arrayList2);
                }
            });
            OpenIapLog.INSTANCE.debug("==========================================", TAG);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enableBillingProgramWithDeveloperListener$lambda$71$lambda$70(OpenIapModule openIapModule, DeveloperProvidedBillingDetailsAndroid developerProvidedBillingDetailsAndroid, String str, String str2, String str3, List list) {
        DeveloperProvidedBillingListener developerProvidedBillingListener = openIapModule.developerProvidedBillingListener;
        if (developerProvidedBillingListener != null) {
            try {
                developerProvidedBillingListener.onUserSelectedDeveloperBilling(new DeveloperProvidedBillingDetails(str, str2, str3, list));
            } catch (Exception e) {
                OpenIapLog.INSTANCE.warn("Legacy DeveloperProvidedBilling listener error: " + e.getMessage(), TAG);
            }
        }
        Iterator<OpenIapDeveloperProvidedBillingListener> it = openIapModule.developerProvidedBillingListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                it.next().onDeveloperProvidedBilling(developerProvidedBillingDetailsAndroid);
            } catch (Exception e2) {
                OpenIapLog.INSTANCE.warn("DeveloperProvidedBilling listener error: " + e2.getMessage(), TAG);
            }
        }
        return Unit.INSTANCE;
    }

    private final void enableBillingProgramWithoutDeveloperListener(BillingClient.Builder builder, BillingProgramAndroid program, int programConstant) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        Class<?> cls = Class.forName("com.android.billingclient.api.EnableBillingProgramParams");
        Class<?> cls2 = Class.forName("com.android.billingclient.api.EnableBillingProgramParams$Builder");
        Object objInvoke = cls.getMethod(InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]).invoke(null, new Object[0]);
        cls2.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(programConstant));
        builder.getClass().getMethod("enableBillingProgram", cls).invoke(builder, cls2.getMethod(InAppPurchaseConstants.METHOD_BUILD, new Class[0]).invoke(objInvoke, new Object[0]));
        OpenIapLog.INSTANCE.debug("Billing program enabled without developer listener: " + program, TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyDeveloperBillingOption(BillingFlowParams.Builder flowBuilder, DeveloperBillingOptionParamsAndroid params) throws Exception {
        Integer num;
        try {
            OpenIapLog openIapLog = OpenIapLog.INSTANCE;
            BillingProgramAndroid billingProgram = params.getBillingProgram();
            DeveloperBillingLaunchModeAndroid launchMode = params.getLaunchMode();
            String linkUri = params.getLinkUri();
            openIapLog.debug("Applying DeveloperBillingOption: program=" + billingProgram + ", launchMode=" + launchMode + ", uriPresent=" + ((linkUri == null || StringsKt.isBlank(linkUri)) ? false : true), TAG);
            int iBillingProgramToConstant = billingProgramToConstant(params.getBillingProgram());
            DeveloperBillingLaunchModeAndroid launchMode2 = params.getLaunchMode();
            int i = launchMode2 == null ? -1 : WhenMappings.$EnumSwitchMapping$5[launchMode2.ordinal()];
            if (i == -1) {
                num = null;
            } else if (i == 1) {
                num = 1;
            } else {
                if (i != 2) {
                    if (i == 3) {
                        throw new IllegalArgumentException("Cannot use UNSPECIFIED launch mode");
                    }
                    throw new NoWhenBranchMatchedException();
                }
                num = 2;
            }
            Class<?> cls = Class.forName("com.android.billingclient.api.DeveloperBillingOptionParams");
            Class<?> cls2 = Class.forName("com.android.billingclient.api.DeveloperBillingOptionParams$Builder");
            Object objInvoke = cls.getMethod(InAppPurchaseConstants.METHOD_NEW_BUILDER, new Class[0]).invoke(null, new Object[0]);
            cls2.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(iBillingProgramToConstant));
            String linkUri2 = params.getLinkUri();
            if (linkUri2 != null) {
                if (StringsKt.isBlank(linkUri2)) {
                    linkUri2 = null;
                }
                if (linkUri2 != null) {
                    cls2.getMethod("setLinkUri", Uri.class).invoke(objInvoke, Uri.parse(linkUri2));
                }
            }
            if (num != null) {
                cls2.getMethod("setLaunchMode", Integer.TYPE).invoke(objInvoke, Integer.valueOf(num.intValue()));
            }
            String externalTransactionToken = params.getExternalTransactionToken();
            if (externalTransactionToken != null) {
                if (StringsKt.isBlank(externalTransactionToken)) {
                    externalTransactionToken = null;
                }
                if (externalTransactionToken != null) {
                    cls2.getMethod("setExternalTransactionToken", String.class).invoke(objInvoke, externalTransactionToken);
                }
            }
            flowBuilder.getClass().getMethod("enableDeveloperBillingOption", cls).invoke(flowBuilder, cls2.getMethod(InAppPurchaseConstants.METHOD_BUILD, new Class[0]).invoke(objInvoke, new Object[0]));
            OpenIapLog.INSTANCE.debug("✓ DeveloperBillingOption applied successfully", TAG);
        } catch (ClassNotFoundException unused) {
            OpenIapLog.INSTANCE.warn("DeveloperBillingOptionParams class not found. Requires Billing Library 8.3.0+", TAG);
            throw new OpenIapError.FeatureNotSupported(null, 1, null);
        } catch (NoSuchMethodException unused2) {
            OpenIapLog.INSTANCE.warn("DeveloperBillingOption not found. Requires Billing Library 8.3.0+", TAG);
            throw new OpenIapError.FeatureNotSupported(null, 1, null);
        } catch (Exception e) {
            OpenIapLog.INSTANCE.error("Failed to apply DeveloperBillingOption: " + e.getMessage(), e, TAG);
            throw e;
        }
    }
}
