package dev.hyo.openiap.store;

import android.app.Activity;
import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import dev.hyo.openiap.ActiveSubscription;
import dev.hyo.openiap.BillingChoiceInfoAndroid;
import dev.hyo.openiap.BillingProgramAndroid;
import dev.hyo.openiap.BillingProgramAvailabilityResultAndroid;
import dev.hyo.openiap.BillingProgramInformationDialogParamsAndroid;
import dev.hyo.openiap.BillingProgramReportingDetailsAndroid;
import dev.hyo.openiap.BillingResultAndroid;
import dev.hyo.openiap.DeepLinkOptions;
import dev.hyo.openiap.DeveloperBillingTypeAndroid;
import dev.hyo.openiap.FetchProductsResult;
import dev.hyo.openiap.GetBillingChoiceInfoParamsAndroid;
import dev.hyo.openiap.InAppMessageParamsAndroid;
import dev.hyo.openiap.InAppMessageResultAndroid;
import dev.hyo.openiap.InitConnectionConfig;
import dev.hyo.openiap.LaunchExternalLinkParamsAndroid;
import dev.hyo.openiap.OpenIapError;
import dev.hyo.openiap.OpenIapLog;
import dev.hyo.openiap.OpenIapProtocol;
import dev.hyo.openiap.Product;
import dev.hyo.openiap.ProductRequest;
import dev.hyo.openiap.ProductSubscription;
import dev.hyo.openiap.Purchase;
import dev.hyo.openiap.PurchaseOptions;
import dev.hyo.openiap.RequestPurchaseProps;
import dev.hyo.openiap.RequestPurchaseResult;
import dev.hyo.openiap.listener.DeveloperProvidedBillingListener;
import dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener;
import dev.hyo.openiap.listener.OpenIapPurchaseErrorListener;
import dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener;
import dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener;
import dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener;
import dev.hyo.openiap.listener.UserChoiceBillingListener;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OpenIapStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ø\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\u000bB%\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\rJ\u0012\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108H\u0007J\u0012\u00109\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010:H\u0007J\u0010\u0010;\u001a\u0002062\b\u0010<\u001a\u0004\u0018\u00010=J\u0006\u0010>\u001a\u000206J\u000e\u0010?\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010JJ&\u0010i\u001a\b\u0012\u0004\u0012\u00020j0\u001b2\u0010\b\u0002\u0010k\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001bH\u0086@¢\u0006\u0002\u0010lJ \u0010m\u001a\u00020\u00122\u0010\b\u0002\u0010k\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001bH\u0086@¢\u0006\u0002\u0010lJ\u0018\u0010n\u001a\u0004\u0018\u0001062\u0006\u0010X\u001a\u00020oH\u0086@¢\u0006\u0002\u0010pJ\u000e\u0010q\u001a\u00020\u0012H\u0087@¢\u0006\u0002\u0010JJ\u0016\u0010r\u001a\u00020\u00122\u0006\u0010<\u001a\u00020=H\u0087@¢\u0006\u0002\u0010sJ\u0010\u0010t\u001a\u0004\u0018\u00010\nH\u0087@¢\u0006\u0002\u0010JJ\u0016\u0010u\u001a\u00020v2\u0006\u0010w\u001a\u00020xH\u0086@¢\u0006\u0002\u0010yJ\"\u0010z\u001a\u00020{2\u0006\u0010w\u001a\u00020x2\n\b\u0002\u0010|\u001a\u0004\u0018\u00010}H\u0086@¢\u0006\u0002\u0010~J \u0010\u007f\u001a\u00020\u00122\u0006\u0010<\u001a\u00020=2\u0007\u0010S\u001a\u00030\u0080\u0001H\u0086@¢\u0006\u0003\u0010\u0081\u0001J\u0017\u0010\u0082\u0001\u001a\u00020\u00122\u0006\u0010<\u001a\u00020=H\u0086@¢\u0006\u0002\u0010sJ\u001a\u0010\u0083\u0001\u001a\u00030\u0084\u00012\u0007\u0010S\u001a\u00030\u0085\u0001H\u0086@¢\u0006\u0003\u0010\u0086\u0001J\"\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u0006\u0010<\u001a\u00020=2\u0007\u0010S\u001a\u00030\u0089\u0001H\u0086@¢\u0006\u0003\u0010\u008a\u0001J&\u0010\u008b\u0001\u001a\u00030\u008c\u00012\u0006\u0010<\u001a\u00020=2\u000b\b\u0002\u0010S\u001a\u0005\u0018\u00010\u008d\u0001H\u0086@¢\u0006\u0003\u0010\u008e\u0001J\u000f\u0010\u008f\u0001\u001a\u0002062\u0006\u0010w\u001a\u00020xJ\u000f\u0010\u0090\u0001\u001a\u0002062\u0006\u00107\u001a\u000202J\u000f\u0010\u0091\u0001\u001a\u0002062\u0006\u00107\u001a\u000202J\u000f\u0010\u0092\u0001\u001a\u0002062\u0006\u00107\u001a\u000204J\u000f\u0010\u0093\u0001\u001a\u0002062\u0006\u00107\u001a\u000204J\u0010\u0010\u0094\u0001\u001a\u0002062\u0007\u00107\u001a\u00030\u0095\u0001J\u0010\u0010\u0096\u0001\u001a\u0002062\u0007\u00107\u001a\u00030\u0095\u0001J\u0010\u0010\u0097\u0001\u001a\u0002062\u0007\u00107\u001a\u00030\u0098\u0001J\u0010\u0010\u0099\u0001\u001a\u0002062\u0007\u00107\u001a\u00030\u0098\u0001J\u0010\u0010\u009a\u0001\u001a\u0002062\u0007\u00107\u001a\u00030\u009b\u0001J\u0010\u0010\u009c\u0001\u001a\u0002062\u0007\u00107\u001a\u00030\u009b\u0001J\u001f\u0010\u009d\u0001\u001a\u0002062\u0014\u0010\u009e\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009f\u0001\u0012\u0004\u0012\u0002060LH\u0002J\u0014\u0010 \u0001\u001a\u0002062\t\u0010¡\u0001\u001a\u0004\u0018\u00010\nH\u0002JB\u0010¢\u0001\u001a\u0002062\u0007\u0010¡\u0001\u001a\u00020\n2\u0007\u0010,\u001a\u00030£\u00012\u000b\b\u0002\u0010¤\u0001\u001a\u0004\u0018\u00010\n2\u000b\b\u0002\u0010¥\u0001\u001a\u0004\u0018\u00010\n2\u000b\b\u0002\u0010¦\u0001\u001a\u0004\u0018\u00010\nH\u0002J&\u0010§\u0001\u001a\u0002062\u0007\u0010¡\u0001\u001a\u00020\n2\u0007\u0010,\u001a\u00030£\u00012\u000b\b\u0002\u0010¤\u0001\u001a\u0004\u0018\u00010\nJ\u0007\u0010¨\u0001\u001a\u000206J\u0012\u0010©\u0001\u001a\u0002062\u0007\u0010¤\u0001\u001a\u00020\nH\u0002J\u0012\u0010ª\u0001\u001a\u0002062\u0007\u0010¤\u0001\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u001a\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001b0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001b0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u001a\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001b0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001b0\u0014¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0015R\u0016\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0015R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0015R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000RD\u0010?\u001a3\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010A¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(D\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120E\u0012\u0006\u0012\u0004\u0018\u00010\u00010@j\u0002`F¢\u0006\n\n\u0002\u0010I\u001a\u0004\bG\u0010HR-\u0010K\u001a\u001c\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120E\u0012\u0006\u0012\u0004\u0018\u00010\u00010Lj\u0002`M¢\u0006\n\n\u0002\u0010P\u001a\u0004\bN\u0010ORB\u0010Q\u001a1\b\u0001\u0012\u0013\u0012\u00110R¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(S\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0E\u0012\u0006\u0012\u0004\u0018\u00010\u00010@j\u0002`U¢\u0006\n\n\u0002\u0010I\u001a\u0004\bV\u0010HRJ\u0010&\u001a9\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010W¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(X\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001b0E\u0012\u0006\u0012\u0004\u0018\u00010\u00010@j\u0002`Y¢\u0006\n\n\u0002\u0010I\u001a\u0004\bZ\u0010HRD\u0010[\u001a3\b\u0001\u0012\u0013\u0012\u00110\\¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(S\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010]0E\u0012\u0006\u0012\u0004\u0018\u00010\u00010@j\u0002`^¢\u0006\n\n\u0002\u0010I\u001a\u0004\b_\u0010HRl\u0010`\u001a[\b\u0001\u0012&\u0012$0$j\u0011`c¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(b¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(b\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(d\u0012\n\u0012\b\u0012\u0004\u0012\u0002060E\u0012\u0006\u0012\u0004\u0018\u00010\u00010aj\u0002`e¢\u0006\n\n\u0002\u0010h\u001a\u0004\bf\u0010g¨\u0006«\u0001"}, d2 = {"Ldev/hyo/openiap/store/OpenIapStore;", "", "module", "Ldev/hyo/openiap/OpenIapProtocol;", "<init>", "(Ldev/hyo/openiap/OpenIapProtocol;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "store", "", "(Landroid/content/Context;Ljava/lang/String;)V", "appId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "storeScope", "Lkotlinx/coroutines/CoroutineScope;", "_isConnected", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isConnected", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "connectionStatus", "getConnectionStatus$annotations", "()V", "getConnectionStatus", "_products", "", "Ldev/hyo/openiap/Product;", "products", "getProducts", "_subscriptions", "Ldev/hyo/openiap/ProductSubscription;", BillingClient.FeatureType.SUBSCRIPTIONS, "getSubscriptions", "_availablePurchases", "Ldev/hyo/openiap/Purchase;", "availablePurchases", "getAvailablePurchases", "_currentPurchase", "currentPurchase", "getCurrentPurchase", "_status", "Ldev/hyo/openiap/store/IapStatus;", "status", "getStatus", "processedPurchaseTokens", "", "pendingRequestProductId", "purchaseUpdateListener", "Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;", "purchaseErrorListener", "Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;", "setUserChoiceBillingListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Ldev/hyo/openiap/listener/UserChoiceBillingListener;", "setDeveloperProvidedBillingListener", "Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;", "setActivity", "activity", "Landroid/app/Activity;", "clear", "initConnection", "Lkotlin/Function2;", "Ldev/hyo/openiap/InitConnectionConfig;", "Lkotlin/ParameterName;", "name", "config", "Lkotlin/coroutines/Continuation;", "Ldev/hyo/openiap/MutationInitConnectionHandler;", "getInitConnection", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endConnection", "Lkotlin/Function1;", "Ldev/hyo/openiap/MutationEndConnectionHandler;", "getEndConnection", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "fetchProducts", "Ldev/hyo/openiap/ProductRequest;", "params", "Ldev/hyo/openiap/FetchProductsResult;", "Ldev/hyo/openiap/QueryFetchProductsHandler;", "getFetchProducts", "Ldev/hyo/openiap/PurchaseOptions;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Ldev/hyo/openiap/QueryGetAvailablePurchasesHandler;", "getGetAvailablePurchases", "requestPurchase", "Ldev/hyo/openiap/RequestPurchaseProps;", "Ldev/hyo/openiap/RequestPurchaseResult;", "Ldev/hyo/openiap/MutationRequestPurchaseHandler;", "getRequestPurchase", "finishTransaction", "Lkotlin/Function3;", FirebaseAnalytics.Event.PURCHASE, "Ldev/hyo/openiap/PurchaseInput;", "isConsumable", "Ldev/hyo/openiap/MutationFinishTransactionHandler;", "getFinishTransaction", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function3;", "getActiveSubscriptions", "Ldev/hyo/openiap/ActiveSubscription;", "subscriptionIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasActiveSubscriptions", "deepLinkToSubscriptions", "Ldev/hyo/openiap/DeepLinkOptions;", "(Ldev/hyo/openiap/DeepLinkOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkAlternativeBillingAvailability", "showAlternativeBillingInformationDialog", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAlternativeBillingReportingToken", "isBillingProgramAvailable", "Ldev/hyo/openiap/BillingProgramAvailabilityResultAndroid;", "program", "Ldev/hyo/openiap/BillingProgramAndroid;", "(Ldev/hyo/openiap/BillingProgramAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createBillingProgramReportingDetails", "Ldev/hyo/openiap/BillingProgramReportingDetailsAndroid;", "developerBillingType", "Ldev/hyo/openiap/DeveloperBillingTypeAndroid;", "(Ldev/hyo/openiap/BillingProgramAndroid;Ldev/hyo/openiap/DeveloperBillingTypeAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchExternalLink", "Ldev/hyo/openiap/LaunchExternalLinkParamsAndroid;", "(Landroid/app/Activity;Ldev/hyo/openiap/LaunchExternalLinkParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openRedeemOfferCode", "getBillingChoiceInfo", "Ldev/hyo/openiap/BillingChoiceInfoAndroid;", "Ldev/hyo/openiap/GetBillingChoiceInfoParamsAndroid;", "(Ldev/hyo/openiap/GetBillingChoiceInfoParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showBillingProgramInformationDialog", "Ldev/hyo/openiap/BillingResultAndroid;", "Ldev/hyo/openiap/BillingProgramInformationDialogParamsAndroid;", "(Landroid/app/Activity;Ldev/hyo/openiap/BillingProgramInformationDialogParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showInAppMessages", "Ldev/hyo/openiap/InAppMessageResultAndroid;", "Ldev/hyo/openiap/InAppMessageParamsAndroid;", "(Landroid/app/Activity;Ldev/hyo/openiap/InAppMessageParamsAndroid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableBillingProgram", "addPurchaseUpdateListener", "removePurchaseUpdateListener", "addPurchaseErrorListener", "removePurchaseErrorListener", "addUserChoiceBillingListener", "Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;", "removeUserChoiceBillingListener", "addDeveloperProvidedBillingListener", "Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;", "removeDeveloperProvidedBillingListener", "addSubscriptionBillingIssueListener", "Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;", "removeSubscriptionBillingIssueListener", "setLoading", "block", "Ldev/hyo/openiap/store/LoadingStates;", "setError", "message", "setStatusMessage", "Ldev/hyo/openiap/store/PurchaseResultStatus;", "productId", "transactionId", "code", "postStatusMessage", "clearStatusMessage", "addPurchasing", "removePurchasing", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OpenIapStore {
    public static final int $stable = 8;
    private final MutableStateFlow<List<Purchase>> _availablePurchases;
    private final MutableStateFlow<Purchase> _currentPurchase;
    private final MutableStateFlow<Boolean> _isConnected;
    private final MutableStateFlow<List<Product>> _products;
    private final MutableStateFlow<IapStatus> _status;
    private final MutableStateFlow<List<ProductSubscription>> _subscriptions;
    private final StateFlow<List<Purchase>> availablePurchases;
    private final StateFlow<Purchase> currentPurchase;
    private final Function1<Continuation<? super Boolean>, Object> endConnection;
    private final Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> fetchProducts;
    private final Function3<Purchase, Boolean, Continuation<? super Unit>, Object> finishTransaction;
    private final Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> getAvailablePurchases;
    private final Function2<InitConnectionConfig, Continuation<? super Boolean>, Object> initConnection;
    private final StateFlow<Boolean> isConnected;
    private final OpenIapProtocol module;
    private String pendingRequestProductId;
    private final Set<String> processedPurchaseTokens;
    private final StateFlow<List<Product>> products;
    private final OpenIapPurchaseErrorListener purchaseErrorListener;
    private final OpenIapPurchaseUpdateListener purchaseUpdateListener;
    private final Function2<RequestPurchaseProps, Continuation<? super RequestPurchaseResult>, Object> requestPurchase;
    private final StateFlow<IapStatus> status;
    private final CoroutineScope storeScope;
    private final StateFlow<List<ProductSubscription>> subscriptions;

    /* JADX INFO: renamed from: dev.hyo.openiap.store.OpenIapStore$getActiveSubscriptions$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapStore.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.store.OpenIapStore", f = "OpenIapStore.kt", i = {0}, l = {554}, m = "getActiveSubscriptions", n = {"subscriptionIds"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenIapStore.this.getActiveSubscriptions(null, this);
        }
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.store.OpenIapStore$hasActiveSubscriptions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapStore.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.store.OpenIapStore", f = "OpenIapStore.kt", i = {0}, l = {562}, m = "hasActiveSubscriptions", n = {"subscriptionIds"}, s = {"L$0"})
    static final class C04161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04161(Continuation<? super C04161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenIapStore.this.hasActiveSubscriptions(null, this);
        }
    }

    @Deprecated(message = "Use isConnected instead. Scheduled for removal in OpenIAP 3.0.", replaceWith = @ReplaceWith(expression = "isConnected", imports = {}))
    public static /* synthetic */ void getConnectionStatus$annotations() {
    }

    public OpenIapStore(OpenIapProtocol module) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.module = module;
        OpenIapLog.INSTANCE.info("Initialized with module: " + module.getClass().getSimpleName(), "OpenIapStore");
        this.storeScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._isConnected = MutableStateFlow;
        this.isConnected = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<List<Product>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._products = MutableStateFlow2;
        this.products = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<List<ProductSubscription>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._subscriptions = MutableStateFlow3;
        this.subscriptions = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow<List<Purchase>> MutableStateFlow4 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._availablePurchases = MutableStateFlow4;
        this.availablePurchases = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow<Purchase> MutableStateFlow5 = StateFlowKt.MutableStateFlow(null);
        this._currentPurchase = MutableStateFlow5;
        this.currentPurchase = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow<IapStatus> MutableStateFlow6 = StateFlowKt.MutableStateFlow(new IapStatus(null, null, null, null, null, 31, null));
        this._status = MutableStateFlow6;
        this.status = FlowKt.asStateFlow(MutableStateFlow6);
        this.processedPurchaseTokens = new LinkedHashSet();
        OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener = new OpenIapPurchaseUpdateListener() { // from class: dev.hyo.openiap.store.OpenIapStore$$ExternalSyntheticLambda0
            @Override // dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener
            public final void onPurchaseUpdated(Purchase purchase) {
                OpenIapStore.purchaseUpdateListener$lambda$0(this.f$0, purchase);
            }
        };
        this.purchaseUpdateListener = openIapPurchaseUpdateListener;
        OpenIapPurchaseErrorListener openIapPurchaseErrorListener = new OpenIapPurchaseErrorListener() { // from class: dev.hyo.openiap.store.OpenIapStore$$ExternalSyntheticLambda1
            @Override // dev.hyo.openiap.listener.OpenIapPurchaseErrorListener
            public final void onPurchaseError(OpenIapError openIapError) {
                OpenIapStore.purchaseErrorListener$lambda$2(this.f$0, openIapError);
            }
        };
        this.purchaseErrorListener = openIapPurchaseErrorListener;
        module.addPurchaseUpdateListener(openIapPurchaseUpdateListener);
        module.addPurchaseErrorListener(openIapPurchaseErrorListener);
        this.initConnection = new C04171(null);
        this.endConnection = new OpenIapStore$endConnection$1(this, null);
        this.fetchProducts = new OpenIapStore$fetchProducts$1(this, null);
        this.getAvailablePurchases = new C04151(null);
        this.requestPurchase = new OpenIapStore$requestPurchase$1(this, null);
        this.finishTransaction = new OpenIapStore$finishTransaction$1(this, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenIapStore(Context context) {
        this(OpenIapStoreKt.buildModule(context, null, null));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenIapStore(Context context, String str) {
        this(OpenIapStoreKt.buildModule(context, str, null));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenIapStore(Context context, String str, String str2) {
        this(OpenIapStoreKt.buildModule(context, str, str2));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final StateFlow<Boolean> isConnected() {
        return this.isConnected;
    }

    public final StateFlow<Boolean> getConnectionStatus() {
        return this.isConnected;
    }

    public final StateFlow<List<Product>> getProducts() {
        return this.products;
    }

    public final StateFlow<List<ProductSubscription>> getSubscriptions() {
        return this.subscriptions;
    }

    public final StateFlow<List<Purchase>> getAvailablePurchases() {
        return this.availablePurchases;
    }

    public final StateFlow<Purchase> getCurrentPurchase() {
        return this.currentPurchase;
    }

    public final StateFlow<IapStatus> getStatus() {
        return this.status;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void purchaseUpdateListener$lambda$0(OpenIapStore openIapStore, Purchase purchase) {
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        openIapStore._currentPurchase.setValue(purchase);
        setStatusMessage$default(openIapStore, "Purchase successful", PurchaseResultStatus.Success, purchase.getProductId(), purchase.getId(), null, 16, null);
        MutableStateFlow<IapStatus> mutableStateFlow = openIapStore._status;
        mutableStateFlow.setValue(IapStatus.copy$default(mutableStateFlow.getValue(), null, null, null, null, null, 27, null));
        openIapStore.pendingRequestProductId = null;
        BuildersKt__Builders_commonKt.launch$default(openIapStore.storeScope, null, null, new OpenIapStore$purchaseUpdateListener$1$1(openIapStore, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    public static final void purchaseErrorListener$lambda$2(OpenIapStore openIapStore, OpenIapError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if ((error instanceof OpenIapError.UserCancelled) || (error instanceof OpenIapError.PurchaseCancelled)) {
            String code = OpenIapError.INSTANCE.toCode(error);
            setStatusMessage$default(openIapStore, OpenIapError.INSTANCE.defaultMessage(code), PurchaseResultStatus.Info, openIapStore.pendingRequestProductId, null, code, 8, null);
            MutableStateFlow<IapStatus> mutableStateFlow = openIapStore._status;
            mutableStateFlow.setValue(IapStatus.copy$default(mutableStateFlow.getValue(), null, null, null, null, null, 27, null));
            openIapStore.pendingRequestProductId = null;
            return;
        }
        String code2 = OpenIapError.INSTANCE.toCode(error);
        String message = error.getMessage();
        if (message == null) {
            message = OpenIapError.INSTANCE.defaultMessage(code2);
        } else {
            if (StringsKt.isBlank(message)) {
                message = null;
            }
            if (message == null) {
                message = OpenIapError.INSTANCE.defaultMessage(code2);
            }
        }
        String str = message;
        setStatusMessage$default(openIapStore, str, PurchaseResultStatus.Error, openIapStore.pendingRequestProductId, null, code2, 8, null);
        MutableStateFlow<IapStatus> mutableStateFlow2 = openIapStore._status;
        mutableStateFlow2.setValue(IapStatus.copy$default(mutableStateFlow2.getValue(), null, null, new ErrorData(code2, str, null, 0L, 12, null), null, null, 27, null));
        openIapStore.pendingRequestProductId = null;
    }

    @Deprecated(message = "Use addUserChoiceBillingListener and removeUserChoiceBillingListener instead. Scheduled for removal in OpenIAP 3.0.")
    public final void setUserChoiceBillingListener(UserChoiceBillingListener listener) {
        this.module.setUserChoiceBillingListener(listener);
    }

    @Deprecated(message = "Use addDeveloperProvidedBillingListener and removeDeveloperProvidedBillingListener instead. Scheduled for removal in OpenIAP 3.0.")
    public final void setDeveloperProvidedBillingListener(DeveloperProvidedBillingListener listener) {
        this.module.setDeveloperProvidedBillingListener(listener);
    }

    public final void setActivity(Activity activity) {
        this.module.setActivity(activity);
    }

    public final void clear() {
        this.module.removePurchaseUpdateListener(this.purchaseUpdateListener);
        this.module.removePurchaseErrorListener(this.purchaseErrorListener);
        this.processedPurchaseTokens.clear();
        this.pendingRequestProductId = null;
        CoroutineScopeKt.cancel$default(this.storeScope, null, 1, null);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.store.OpenIapStore$initConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "config", "Ldev/hyo/openiap/InitConnectionConfig;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.store.OpenIapStore$initConnection$1", f = "OpenIapStore.kt", i = {0}, l = {305}, m = "invokeSuspend", n = {"config"}, s = {"L$0"})
    static final class C04171 extends SuspendLambda implements Function2<InitConnectionConfig, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C04171(Continuation<? super C04171> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04171 c04171 = OpenIapStore.this.new C04171(continuation);
            c04171.L$0 = obj;
            return c04171;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InitConnectionConfig initConnectionConfig, Continuation<? super Boolean> continuation) {
            return ((C04171) create(initConnectionConfig, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InitConnectionConfig initConnectionConfig = (InitConnectionConfig) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        OpenIapStore.this.setLoading(new Function1() { // from class: dev.hyo.openiap.store.OpenIapStore$initConnection$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return OpenIapStore.C04171.invokeSuspend$lambda$0((LoadingStates) obj2);
                            }
                        });
                        OpenIapLog.INSTANCE.info("OpenIapStore.initConnection: Calling module.initConnection...", "OpenIapStore");
                        Function2<InitConnectionConfig, Continuation<? super Boolean>, Object> initConnection = OpenIapStore.this.module.getInitConnection();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(initConnectionConfig);
                        this.label = 1;
                        obj = initConnection.invoke(initConnectionConfig, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    OpenIapLog.INSTANCE.info("OpenIapStore.initConnection: module.initConnection returned: " + zBooleanValue, "OpenIapStore");
                    OpenIapStore.this._isConnected.setValue(Boxing.boxBoolean(zBooleanValue));
                    OpenIapStore.this.setLoading(new Function1() { // from class: dev.hyo.openiap.store.OpenIapStore$initConnection$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OpenIapStore.C04171.invokeSuspend$lambda$1((LoadingStates) obj2);
                        }
                    });
                    return Boxing.boxBoolean(zBooleanValue);
                } catch (Exception e) {
                    OpenIapLog.INSTANCE.error("OpenIapStore.initConnection: Exception", e, "OpenIapStore");
                    OpenIapStore.this.setError(e.getMessage());
                    throw e;
                }
            } catch (Throwable th) {
                OpenIapStore.this.setLoading(new Function1() { // from class: dev.hyo.openiap.store.OpenIapStore$initConnection$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OpenIapStore.C04171.invokeSuspend$lambda$1((LoadingStates) obj2);
                    }
                });
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(LoadingStates loadingStates) {
            loadingStates.setInitConnection(true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(LoadingStates loadingStates) {
            loadingStates.setInitConnection(false);
            return Unit.INSTANCE;
        }
    }

    public final Function2<InitConnectionConfig, Continuation<? super Boolean>, Object> getInitConnection() {
        return this.initConnection;
    }

    public final Object initConnection(Continuation<? super Boolean> continuation) {
        OpenIapLog.INSTANCE.info("OpenIapStore.initConnection(): Calling initConnection(null)...", "OpenIapStore");
        return this.initConnection.invoke(null, continuation);
    }

    public final Function1<Continuation<? super Boolean>, Object> getEndConnection() {
        return this.endConnection;
    }

    public final Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> getFetchProducts() {
        return this.fetchProducts;
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.store.OpenIapStore$getAvailablePurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenIapStore.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Ldev/hyo/openiap/Purchase;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Ldev/hyo/openiap/PurchaseOptions;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.store.OpenIapStore$getAvailablePurchases$1", f = "OpenIapStore.kt", i = {0}, l = {468}, m = "invokeSuspend", n = {SDKConstants.PARAM_GAME_REQUESTS_OPTIONS}, s = {"L$0"})
    static final class C04151 extends SuspendLambda implements Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C04151(Continuation<? super C04151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04151 c04151 = OpenIapStore.this.new C04151(continuation);
            c04151.L$0 = obj;
            return c04151;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PurchaseOptions purchaseOptions, Continuation<? super List<? extends Purchase>> continuation) {
            return ((C04151) create(purchaseOptions, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PurchaseOptions purchaseOptions = (PurchaseOptions) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        OpenIapLog.INSTANCE.info("getAvailablePurchases called, module type: " + OpenIapStore.this.module.getClass().getSimpleName(), "OpenIapStore");
                        OpenIapStore.this.setLoading(new Function1() { // from class: dev.hyo.openiap.store.OpenIapStore$getAvailablePurchases$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return OpenIapStore.C04151.invokeSuspend$lambda$0((LoadingStates) obj2);
                            }
                        });
                        OpenIapLog.INSTANCE.info("Calling module.getAvailablePurchases(options)", "OpenIapStore");
                        Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> getAvailablePurchases = OpenIapStore.this.module.getGetAvailablePurchases();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(purchaseOptions);
                        this.label = 1;
                        obj = getAvailablePurchases.invoke(purchaseOptions, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    List list = (List) obj;
                    OpenIapLog.INSTANCE.info("module.getAvailablePurchases returned " + list.size() + " purchases", "OpenIapStore");
                    OpenIapStore.this._availablePurchases.setValue(list);
                    OpenIapStore.this.setLoading(new Function1() { // from class: dev.hyo.openiap.store.OpenIapStore$getAvailablePurchases$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OpenIapStore.C04151.invokeSuspend$lambda$1((LoadingStates) obj2);
                        }
                    });
                    return list;
                } catch (Exception e) {
                    OpenIapLog.INSTANCE.error("getAvailablePurchases exception: " + e.getMessage(), e, "OpenIapStore");
                    OpenIapStore.this.setError(e.getMessage());
                    throw e;
                }
            } catch (Throwable th) {
                OpenIapStore.this.setLoading(new Function1() { // from class: dev.hyo.openiap.store.OpenIapStore$getAvailablePurchases$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OpenIapStore.C04151.invokeSuspend$lambda$1((LoadingStates) obj2);
                    }
                });
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(LoadingStates loadingStates) {
            loadingStates.setRestorePurchases(true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(LoadingStates loadingStates) {
            loadingStates.setRestorePurchases(false);
            return Unit.INSTANCE;
        }
    }

    public final Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> getGetAvailablePurchases() {
        return this.getAvailablePurchases;
    }

    public final Function2<RequestPurchaseProps, Continuation<? super RequestPurchaseResult>, Object> getRequestPurchase() {
        return this.requestPurchase;
    }

    public final Function3<Purchase, Boolean, Continuation<? super Unit>, Object> getFinishTransaction() {
        return this.finishTransaction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getActiveSubscriptions$default(OpenIapStore openIapStore, List list, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        return openIapStore.getActiveSubscriptions(list, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getActiveSubscriptions(List<String> list, Continuation<? super List<ActiveSubscription>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Function2<List<String>, Continuation<? super List<ActiveSubscription>>, Object> getActiveSubscriptions = this.module.getQueryHandlers().getGetActiveSubscriptions();
            if (getActiveSubscriptions != null) {
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                anonymousClass1.label = 1;
                objInvoke = getActiveSubscriptions.invoke(list, anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return CollectionsKt.emptyList();
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objInvoke);
        List list2 = (List) objInvoke;
        if (list2 != null) {
            return list2;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object hasActiveSubscriptions$default(OpenIapStore openIapStore, List list, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        return openIapStore.hasActiveSubscriptions(list, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object hasActiveSubscriptions(List<String> list, Continuation<? super Boolean> continuation) {
        C04161 c04161;
        boolean zBooleanValue;
        if (continuation instanceof C04161) {
            c04161 = (C04161) continuation;
            if ((c04161.label & Integer.MIN_VALUE) != 0) {
                c04161.label -= Integer.MIN_VALUE;
            } else {
                c04161 = new C04161(continuation);
            }
        } else {
            c04161 = new C04161(continuation);
        }
        Object objInvoke = c04161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04161.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Function2<List<String>, Continuation<? super Boolean>, Object> hasActiveSubscriptions = this.module.getQueryHandlers().getHasActiveSubscriptions();
            if (hasActiveSubscriptions != null) {
                c04161.L$0 = SpillingKt.nullOutSpilledVariable(list);
                c04161.label = 1;
                objInvoke = hasActiveSubscriptions.invoke(list, c04161);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zBooleanValue = false;
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objInvoke);
        zBooleanValue = ((Boolean) objInvoke).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    public final Object deepLinkToSubscriptions(DeepLinkOptions deepLinkOptions, Continuation<? super Unit> continuation) {
        Function2<DeepLinkOptions, Continuation<? super Unit>, Object> deepLinkToSubscriptions = this.module.getMutationHandlers().getDeepLinkToSubscriptions();
        if (deepLinkToSubscriptions == null) {
            return null;
        }
        Object objInvoke = deepLinkToSubscriptions.invoke(deepLinkOptions, continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    @Deprecated(message = "Use isBillingProgramAvailable with BillingProgramAndroid.ExternalOffer instead. Scheduled for removal in OpenIAP 3.0.")
    public final Object checkAlternativeBillingAvailability(Continuation<? super Boolean> continuation) {
        return this.module.checkAlternativeBillingAvailability(continuation);
    }

    @Deprecated(message = "Use launchExternalLink instead. Scheduled for removal in OpenIAP 3.0.")
    public final Object showAlternativeBillingInformationDialog(Activity activity, Continuation<? super Boolean> continuation) {
        return this.module.showAlternativeBillingInformationDialog(activity, continuation);
    }

    @Deprecated(message = "Use createBillingProgramReportingDetails with BillingProgramAndroid.ExternalOffer instead. Scheduled for removal in OpenIAP 3.0.")
    public final Object createAlternativeBillingReportingToken(Continuation<? super String> continuation) {
        return this.module.createAlternativeBillingReportingToken(continuation);
    }

    public final Object isBillingProgramAvailable(BillingProgramAndroid billingProgramAndroid, Continuation<? super BillingProgramAvailabilityResultAndroid> continuation) {
        return this.module.isBillingProgramAvailable(billingProgramAndroid, continuation);
    }

    public static /* synthetic */ Object createBillingProgramReportingDetails$default(OpenIapStore openIapStore, BillingProgramAndroid billingProgramAndroid, DeveloperBillingTypeAndroid developerBillingTypeAndroid, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            developerBillingTypeAndroid = null;
        }
        return openIapStore.createBillingProgramReportingDetails(billingProgramAndroid, developerBillingTypeAndroid, continuation);
    }

    public final Object createBillingProgramReportingDetails(BillingProgramAndroid billingProgramAndroid, DeveloperBillingTypeAndroid developerBillingTypeAndroid, Continuation<? super BillingProgramReportingDetailsAndroid> continuation) {
        return this.module.createBillingProgramReportingDetails(billingProgramAndroid, developerBillingTypeAndroid, continuation);
    }

    public final Object launchExternalLink(Activity activity, LaunchExternalLinkParamsAndroid launchExternalLinkParamsAndroid, Continuation<? super Boolean> continuation) {
        return this.module.launchExternalLink(activity, launchExternalLinkParamsAndroid, continuation);
    }

    public final Object openRedeemOfferCode(Activity activity, Continuation<? super Boolean> continuation) {
        return this.module.openRedeemOfferCode(activity, continuation);
    }

    public final Object getBillingChoiceInfo(GetBillingChoiceInfoParamsAndroid getBillingChoiceInfoParamsAndroid, Continuation<? super BillingChoiceInfoAndroid> continuation) {
        return this.module.getBillingChoiceInfo(getBillingChoiceInfoParamsAndroid, continuation);
    }

    public final Object showBillingProgramInformationDialog(Activity activity, BillingProgramInformationDialogParamsAndroid billingProgramInformationDialogParamsAndroid, Continuation<? super BillingResultAndroid> continuation) {
        return this.module.showBillingProgramInformationDialog(activity, billingProgramInformationDialogParamsAndroid, continuation);
    }

    public static /* synthetic */ Object showInAppMessages$default(OpenIapStore openIapStore, Activity activity, InAppMessageParamsAndroid inAppMessageParamsAndroid, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            inAppMessageParamsAndroid = null;
        }
        return openIapStore.showInAppMessages(activity, inAppMessageParamsAndroid, continuation);
    }

    public final Object showInAppMessages(Activity activity, InAppMessageParamsAndroid inAppMessageParamsAndroid, Continuation<? super InAppMessageResultAndroid> continuation) {
        return this.module.showInAppMessages(activity, inAppMessageParamsAndroid, continuation);
    }

    public final void enableBillingProgram(BillingProgramAndroid program) {
        Intrinsics.checkNotNullParameter(program, "program");
        try {
            this.module.getClass().getMethod("enableBillingProgram", BillingProgramAndroid.class).invoke(this.module, program);
            OpenIapLog.INSTANCE.debug("Billing program enabled via store: " + program, "OpenIapStore");
        } catch (NoSuchMethodException unused) {
            OpenIapLog.INSTANCE.warn("enableBillingProgram not available (Horizon flavor or older library)", "OpenIapStore");
        } catch (Exception e) {
            OpenIapLog.INSTANCE.error("Failed to enable billing program: " + e.getMessage(), e, "OpenIapStore");
        }
    }

    public final void addPurchaseUpdateListener(OpenIapPurchaseUpdateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.module.addPurchaseUpdateListener(listener);
    }

    public final void removePurchaseUpdateListener(OpenIapPurchaseUpdateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.module.removePurchaseUpdateListener(listener);
    }

    public final void addPurchaseErrorListener(OpenIapPurchaseErrorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.module.addPurchaseErrorListener(listener);
    }

    public final void removePurchaseErrorListener(OpenIapPurchaseErrorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.module.removePurchaseErrorListener(listener);
    }

    public final void addUserChoiceBillingListener(OpenIapUserChoiceBillingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.module.addUserChoiceBillingListener(listener);
    }

    public final void removeUserChoiceBillingListener(OpenIapUserChoiceBillingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.module.removeUserChoiceBillingListener(listener);
    }

    public final void addDeveloperProvidedBillingListener(OpenIapDeveloperProvidedBillingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.module.addDeveloperProvidedBillingListener(listener);
    }

    public final void removeDeveloperProvidedBillingListener(OpenIapDeveloperProvidedBillingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.module.removeDeveloperProvidedBillingListener(listener);
    }

    public final void addSubscriptionBillingIssueListener(OpenIapSubscriptionBillingIssueListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.module.addSubscriptionBillingIssueListener(listener);
    }

    public final void removeSubscriptionBillingIssueListener(OpenIapSubscriptionBillingIssueListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.module.removeSubscriptionBillingIssueListener(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLoading(Function1<? super LoadingStates, Unit> block) {
        IapStatus value = this._status.getValue();
        LoadingStates loadingStatesCopy$default = LoadingStates.copy$default(value.getLoadings(), false, false, false, null, 15, null);
        block.invoke(loadingStatesCopy$default);
        this._status.setValue(IapStatus.copy$default(value, loadingStatesCopy$default, null, null, null, null, 30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setError(String message) {
        setStatusMessage$default(this, message == null ? "Operation failed" : message, PurchaseResultStatus.Error, null, null, null, 28, null);
        MutableStateFlow<IapStatus> mutableStateFlow = this._status;
        mutableStateFlow.setValue(IapStatus.copy$default(mutableStateFlow.getValue(), null, null, message != null ? new ErrorData("ERROR", message, null, 0L, 12, null) : null, null, null, 27, null));
    }

    static /* synthetic */ void setStatusMessage$default(OpenIapStore openIapStore, String str, PurchaseResultStatus purchaseResultStatus, String str2, String str3, String str4, int i, Object obj) {
        openIapStore.setStatusMessage(str, purchaseResultStatus, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4);
    }

    private final void setStatusMessage(String message, PurchaseResultStatus status, String productId, String transactionId, String code) {
        MutableStateFlow<IapStatus> mutableStateFlow = this._status;
        mutableStateFlow.setValue(IapStatus.copy$default(mutableStateFlow.getValue(), null, new PurchaseResultData(productId, transactionId, message, status, code, 0L, 32, null), null, null, null, 29, null));
    }

    public static /* synthetic */ void postStatusMessage$default(OpenIapStore openIapStore, String str, PurchaseResultStatus purchaseResultStatus, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        openIapStore.postStatusMessage(str, purchaseResultStatus, str2);
    }

    public final void postStatusMessage(String message, PurchaseResultStatus status, String productId) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(status, "status");
        setStatusMessage$default(this, message, status, productId, null, null, 24, null);
        MutableStateFlow<IapStatus> mutableStateFlow = this._status;
        mutableStateFlow.setValue(IapStatus.copy$default(mutableStateFlow.getValue(), null, null, status == PurchaseResultStatus.Error ? new ErrorData("ERROR", message, null, 0L, 12, null) : null, null, null, 27, null));
    }

    public final void clearStatusMessage() {
        MutableStateFlow<IapStatus> mutableStateFlow = this._status;
        mutableStateFlow.setValue(IapStatus.copy$default(mutableStateFlow.getValue(), null, null, null, null, null, 29, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPurchasing(String productId) {
        IapStatus value = this._status.getValue();
        Set mutableSet = CollectionsKt.toMutableSet(value.getLoadings().getPurchasing());
        mutableSet.add(productId);
        this._status.setValue(IapStatus.copy$default(value, LoadingStates.copy$default(value.getLoadings(), false, false, false, mutableSet, 7, null), null, null, null, null, 30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removePurchasing(String productId) {
        IapStatus value = this._status.getValue();
        Set mutableSet = CollectionsKt.toMutableSet(value.getLoadings().getPurchasing());
        mutableSet.remove(productId);
        this._status.setValue(IapStatus.copy$default(value, LoadingStates.copy$default(value.getLoadings(), false, false, false, mutableSet, 7, null), null, null, null, null, 30, null));
    }
}
