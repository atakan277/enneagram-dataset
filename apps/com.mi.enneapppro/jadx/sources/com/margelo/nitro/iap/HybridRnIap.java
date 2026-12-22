package com.margelo.nitro.iap;

import android.app.Activity;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.android.billingclient.api.BillingClient;
import com.caverock.androidsvg.SVGParser;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.henninghall.date_picker.props.ModeProp;
import com.margelo.nitro.NitroModules;
import com.margelo.nitro.core.NullType;
import com.margelo.nitro.core.Promise;
import dev.hyo.openiap.ActiveSubscription;
import dev.hyo.openiap.BillingChoiceInfoAndroid;
import dev.hyo.openiap.BillingProgramAvailabilityResultAndroid;
import dev.hyo.openiap.BillingProgramReportingDetailsAndroid;
import dev.hyo.openiap.BillingResultAndroid;
import dev.hyo.openiap.DeepLinkOptions;
import dev.hyo.openiap.DiscountOffer;
import dev.hyo.openiap.FetchProductsResult;
import dev.hyo.openiap.FetchProductsResultAll;
import dev.hyo.openiap.FetchProductsResultProducts;
import dev.hyo.openiap.FetchProductsResultSubscriptions;
import dev.hyo.openiap.GetBillingChoiceInfoParamsAndroid;
import dev.hyo.openiap.IapkitProductClientPayload;
import dev.hyo.openiap.InAppMessageResultAndroid;
import dev.hyo.openiap.LaunchExternalLinkParamsAndroid;
import dev.hyo.openiap.OpenIapError;
import dev.hyo.openiap.OpenIapModule;
import dev.hyo.openiap.PricingPhaseAndroid;
import dev.hyo.openiap.PricingPhasesAndroid;
import dev.hyo.openiap.Product;
import dev.hyo.openiap.ProductAndroid;
import dev.hyo.openiap.ProductAndroidOneTimePurchaseOfferDetail;
import dev.hyo.openiap.ProductCommon;
import dev.hyo.openiap.ProductOrSubscription;
import dev.hyo.openiap.ProductQueryType;
import dev.hyo.openiap.ProductRequest;
import dev.hyo.openiap.ProductStatusAndroid;
import dev.hyo.openiap.ProductSubscription;
import dev.hyo.openiap.ProductSubscriptionAndroid;
import dev.hyo.openiap.ProductSubscriptionAndroidOfferDetails;
import dev.hyo.openiap.PurchaseOptions;
import dev.hyo.openiap.RequestPurchaseResultPurchase;
import dev.hyo.openiap.RequestPurchaseResultPurchases;
import dev.hyo.openiap.RequestVerifyPurchaseWithIapkitResult;
import dev.hyo.openiap.SubscriptionOffer;
import dev.hyo.openiap.VerifyPurchaseGoogleOptions;
import dev.hyo.openiap.VerifyPurchaseProps;
import dev.hyo.openiap.VerifyPurchaseResult;
import dev.hyo.openiap.VerifyPurchaseResultAndroid;
import dev.hyo.openiap.VerifyPurchaseWithProviderError;
import dev.hyo.openiap.VerifyPurchaseWithProviderProps;
import dev.hyo.openiap.VerifyPurchaseWithProviderResult;
import dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener;
import dev.hyo.openiap.store.OpenIapStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: HybridRnIap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000þ\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002¤\u0002B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010,*\u0004\u0018\u00010\u0011H\u0002J\u0015\u0010+\u001a\u0004\u0018\u00010-*\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0002\u0010.J\u0015\u0010+\u001a\u0004\u0018\u00010/*\u0004\u0018\u00010'H\u0002¢\u0006\u0002\u00100J\u0016\u0010+\u001a\u0004\u0018\u000101*\n\u0012\u0004\u0012\u00020\u0011\u0018\u000102H\u0002J\u0010\u0010+\u001a\u0004\u0018\u000103*\u0004\u0018\u000104H\u0002J\u0010\u00105\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010,H\u0002J\u0015\u00106\u001a\u0004\u0018\u00010\u0016*\u0004\u0018\u00010-H\u0002¢\u0006\u0002\u00107J\u0015\u00108\u001a\u0004\u0018\u00010'*\u0004\u0018\u00010/H\u0002¢\u0006\u0002\u00109J\u000e\u0010:\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010;J\u0018\u0010<\u001a\b\u0012\u0004\u0012\u00020'0=2\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020'0=H\u0016J/\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0B0=2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00110B2\u0006\u0010D\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010EJ\u0016\u0010F\u001a\b\u0012\u0004\u0012\u00020G0=2\u0006\u0010H\u001a\u00020IH\u0016J\u001e\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0B0=2\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J)\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0B0=2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010BH\u0016¢\u0006\u0002\u0010PJ#\u0010Q\u001a\b\u0012\u0004\u0012\u00020'0=2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010BH\u0016¢\u0006\u0002\u0010PJ\u0016\u0010R\u001a\b\u0012\u0004\u0012\u00020S0=2\u0006\u0010T\u001a\u00020UH\u0016J\u000e\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00110=H\u0016J5\u0010[\u001a\u00020\u00162!\u0010\\\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b]\u0012\b\b^\u0012\u0004\b\b(_\u0012\u0004\u0012\u00020\u001a0\u00182\b\u0010K\u001a\u0004\u0018\u00010`H\u0016J+\u0010a\u001a\u00020\u001a2!\u0010\\\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b]\u0012\b\b^\u0012\u0004\b\b(b\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016J\b\u0010c\u001a\u00020\u001aH\u0002J\b\u0010d\u001a\u00020\u001aH\u0002J\u0010\u0010e\u001a\u00020\u001a2\u0006\u0010f\u001a\u00020\u0016H\u0016J+\u0010g\u001a\u00020\u001a2!\u0010\\\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b]\u0012\b\b^\u0012\u0004\b\b(b\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016J+\u0010h\u001a\u00020\u001a2!\u0010\\\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b]\u0012\b\b^\u0012\u0004\b\b(i\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016J+\u0010j\u001a\u00020\u001a2!\u0010\\\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b]\u0012\b\b^\u0012\u0004\b\b(i\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016J\u0010\u0010k\u001a\u00020\u001a2\u0006\u0010_\u001a\u00020\u001dH\u0002J\u0010\u0010l\u001a\u00020\u001a2\u0006\u0010b\u001a\u00020\u0019H\u0002JA\u0010m\u001a\u00020\u00192\u0006\u0010n\u001a\u00020\u00112\u0006\u0010o\u001a\u00020\u00112\n\b\u0002\u0010p\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010q\u001a\u0004\u0018\u00010r2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010tJ\u0010\u0010u\u001a\u00020v2\u0006\u0010w\u001a\u00020\u0011H\u0002J\u0010\u0010x\u001a\u00020y2\u0006\u0010z\u001a\u00020{H\u0002J\u0012\u0010|\u001a\b\u0012\u0004\u0012\u00020}02*\u00020~H\u0002J\u0016\u0010\u007f\u001a\t\u0012\u0005\u0012\u00030\u0080\u000102*\u0005\u0018\u00010\u0081\u0001H\u0002J\u0019\u0010\u0082\u0001\u001a\u00020\u00112\u000e\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u000102H\u0002J\u0019\u0010\u0085\u0001\u001a\u00020\u00112\u000e\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u000102H\u0002J\u0019\u0010\u0087\u0001\u001a\u00020\u00112\u000e\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u000102H\u0002J\u0011\u0010\u0089\u0001\u001a\u00020 2\u0006\u0010i\u001a\u00020}H\u0002J\u0012\u0010\u008a\u0001\u001a\u00020\u001d2\u0007\u0010_\u001a\u00030\u0080\u0001H\u0002J\u0014\u0010\u008b\u0001\u001a\u00030\u008c\u00012\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002J\u0014\u0010\u008f\u0001\u001a\u00030\u0090\u00012\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0002J\u000f\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110=H\u0016J\u000f\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020,0=H\u0016J\u0018\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0=2\u0007\u0010K\u001a\u00030\u0096\u0001H\u0016J\u0010\u0010\u0097\u0001\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010=H\u0016J\u0010\u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010=H\u0016J\u000f\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020'0=H\u0016J\u000f\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020'0=H\u0016J\u000f\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0=H\u0016J\u0017\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020,0=2\u0006\u0010p\u001a\u00020\u0011H\u0016J\u0015\u0010\u009e\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0B0=H\u0016J\u000f\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020'0=H\u0016J\u0019\u0010 \u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010=2\u0007\u0010T\u001a\u00030¢\u0001H\u0016J\u0019\u0010£\u0001\u001a\t\u0012\u0005\u0012\u00030¤\u00010=2\u0007\u0010T\u001a\u00030¥\u0001H\u0016J\u0018\u0010¦\u0001\u001a\t\u0012\u0005\u0012\u00030§\u00010=2\u0006\u0010p\u001a\u00020\u0011H\u0016J\u0018\u0010¨\u0001\u001a\t\u0012\u0005\u0012\u00030©\u00010=2\u0006\u0010p\u001a\u00020\u0011H\u0016J\u0018\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030©\u00010=2\u0006\u0010p\u001a\u00020\u0011H\u0016J\u0015\u0010«\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0B0=H\u0016J\u0015\u0010¬\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0B0=H\u0016J\u000f\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020'0=H\u0016J\u0018\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020'0=2\u0007\u0010¯\u0001\u001a\u00020\u0011H\u0016J\u000f\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110=H\u0016J\u000f\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110=H\u0016J\u000f\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110=H\u0016J\u0017\u0010³\u0001\u001a\b\u0012\u0004\u0012\u00020'0=2\u0006\u0010p\u001a\u00020\u0011H\u0016J\u0017\u0010´\u0001\u001a\b\u0012\u0004\u0012\u00020,0=2\u0006\u0010p\u001a\u00020\u0011H\u0016J\u000f\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020'0=H\u0016J\u000f\u0010¶\u0001\u001a\b\u0012\u0004\u0012\u00020'0=H\u0016J\u0019\u0010·\u0001\u001a\b\u0012\u0004\u0012\u00020,0=2\b\u0010p\u001a\u0004\u0018\u00010,H\u0016J\u001d\u0010¸\u0001\u001a\u00020\u001a2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016J\u001d\u0010¹\u0001\u001a\u00020\u001a2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016J\u0012\u0010º\u0001\u001a\u00020\u001a2\u0007\u0010»\u0001\u001a\u00020\"H\u0002J\u001d\u0010¼\u0001\u001a\u00020\u001a2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016J\u001d\u0010½\u0001\u001a\u00020\u001a2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016J\u0012\u0010¾\u0001\u001a\u00020\u001a2\u0007\u0010»\u0001\u001a\u00020$H\u0002J,\u0010Ä\u0001\u001a\u00020\u001a2!\u0010\\\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b]\u0012\b\b^\u0012\u0004\b\b(_\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016J,\u0010Å\u0001\u001a\u00020\u001a2!\u0010\\\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b]\u0012\b\b^\u0012\u0004\b\b(_\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016J\t\u0010Æ\u0001\u001a\u00020\u001aH\u0002J\t\u0010Ç\u0001\u001a\u00020\u001aH\u0002J\t\u0010È\u0001\u001a\u00020\u001aH\u0002J\u0013\u0010Î\u0001\u001a\u00020\u001a2\b\u0010Ï\u0001\u001a\u00030Ð\u0001H\u0016J\u001a\u0010Ñ\u0001\u001a\t\u0012\u0005\u0012\u00030Ò\u00010=2\b\u0010Ï\u0001\u001a\u00030Ð\u0001H\u0016J\u0019\u0010Ó\u0001\u001a\t\u0012\u0005\u0012\u00030Ô\u00010=2\u0007\u0010T\u001a\u00030Õ\u0001H\u0016J&\u0010Ö\u0001\u001a\t\u0012\u0005\u0012\u00030×\u00010=2\b\u0010Ï\u0001\u001a\u00030Ð\u00012\n\u0010Ø\u0001\u001a\u0005\u0018\u00010Ù\u0001H\u0016J\u0019\u0010Ú\u0001\u001a\t\u0012\u0005\u0012\u00030Û\u00010=2\u0007\u0010T\u001a\u00030Ü\u0001H\u0016J\u001b\u0010Ý\u0001\u001a\t\u0012\u0005\u0012\u00030Þ\u00010=2\t\u0010T\u001a\u0005\u0018\u00010ß\u0001H\u0016J\u0018\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020'0=2\u0007\u0010T\u001a\u00030á\u0001H\u0016J\u000f\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020'0=H\u0016J\u0014\u0010ã\u0001\u001a\u00030ä\u00012\b\u0010Ï\u0001\u001a\u00030Ð\u0001H\u0002J\u0014\u0010å\u0001\u001a\u00030æ\u00012\b\u0010ç\u0001\u001a\u00030è\u0001H\u0002J\u0013\u0010é\u0001\u001a\u00030ê\u00012\u0007\u0010D\u001a\u00030ë\u0001H\u0002J\u0013\u0010ì\u0001\u001a\u00030ë\u00012\u0007\u0010D\u001a\u00030ê\u0001H\u0002J\u0017\u0010í\u0001\u001a\u0005\u0018\u00010î\u00012\t\u0010D\u001a\u0005\u0018\u00010Ù\u0001H\u0002J\u0018\u0010ï\u0001\u001a\u0005\u0018\u00010ð\u00012\n\u0010ñ\u0001\u001a\u0005\u0018\u00010ò\u0001H\u0002J\u0014\u0010ó\u0001\u001a\u00030ô\u00012\b\u0010õ\u0001\u001a\u00030ö\u0001H\u0002J\u0014\u0010÷\u0001\u001a\u00030ø\u00012\b\u0010ù\u0001\u001a\u00030ú\u0001H\u0002J\u0014\u0010û\u0001\u001a\u00030ü\u00012\b\u0010ñ\u0001\u001a\u00030ý\u0001H\u0002J\u0013\u0010þ\u0001\u001a\u00030ÿ\u00012\u0007\u0010z\u001a\u00030\u0080\u0002H\u0002J\u0013\u0010\u0081\u0002\u001a\u00030\u0082\u00022\u0007\u0010D\u001a\u00030\u0083\u0002H\u0002J\u000f\u0010\u0084\u0002\u001a\b\u0012\u0004\u0012\u00020'0=H\u0016J\u0010\u0010\u0085\u0002\u001a\t\u0012\u0005\u0012\u00030\u0086\u00020=H\u0016J\u0019\u0010\u0087\u0002\u001a\t\u0012\u0005\u0012\u00030\u0088\u00020=2\u0007\u0010\u0089\u0002\u001a\u00020\u0011H\u0016J\u000f\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020'0=H\u0016J\u001a\u0010\u008b\u0002\u001a\t\u0012\u0005\u0012\u00030\u008c\u00020=2\b\u0010\u008d\u0002\u001a\u00030\u008e\u0002H\u0016J\u001a\u0010\u008f\u0002\u001a\t\u0012\u0005\u0012\u00030\u0090\u00020=2\b\u0010\u0091\u0002\u001a\u00030\u0092\u0002H\u0016J\u0014\u0010\u0093\u0002\u001a\u00030\u0094\u00022\b\u0010\u0095\u0002\u001a\u00030\u0096\u0002H\u0002J8\u0010\u0097\u0002\u001a\u00020\u00112\u0007\u0010b\u001a\u00030\u0094\u00022\u000b\b\u0002\u0010\u0098\u0002\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\u00112\u000b\b\u0002\u0010\u0099\u0002\u001a\u0004\u0018\u00010\u0011H\u0002J\u0013\u0010\u009a\u0002\u001a\u00030\u009b\u00022\u0007\u0010\u009c\u0002\u001a\u00020\u0011H\u0002J\u0013\u0010\u009d\u0002\u001a\u00030\u0090\u00012\u0007\u0010\u009e\u0002\u001a\u00020\u0011H\u0002J\u0013\u0010\u009f\u0002\u001a\u00030 \u00022\u0007\u0010¡\u0002\u001a\u00020\u0011H\u0002J\u000b\u0010¢\u0002\u001a\u0004\u0018\u00010\u0011H\u0002J8\u0010£\u0002\u001a\u00020\u00192\u0007\u0010b\u001a\u00030\u0094\u00022\u000b\b\u0002\u0010\u0098\u0002\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\u00112\u000b\b\u0002\u0010\u0099\u0002\u001a\u0004\u0018\u00010\u0011H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00180\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001a0\u00180\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001a0\u00180\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001a0\u00180\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0\u00180\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010W\u001a\u00020X8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u000f\u0010¿\u0001\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010À\u0001\u001a\u00030Á\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010Â\u0001\u001a\u0005\u0018\u00010Ã\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010É\u0001\u001a\u00030Ê\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÍ\u0001\u0010\t\u001a\u0006\bË\u0001\u0010Ì\u0001¨\u0006¥\u0002"}, d2 = {"Lcom/margelo/nitro/iap/HybridRnIap;", "Lcom/margelo/nitro/iap/HybridRnIapSpec;", "<init>", "()V", "context", "Lcom/facebook/react/bridge/ReactApplicationContext;", "getContext", "()Lcom/facebook/react/bridge/ReactApplicationContext;", "context$delegate", "Lkotlin/Lazy;", "openIap", "Ldev/hyo/openiap/OpenIapModule;", "getOpenIap", "()Ldev/hyo/openiap/OpenIapModule;", "openIap$delegate", "productTypeBySku", "", "", "purchaseUpdatedListeners", "", "Lcom/margelo/nitro/iap/HybridRnIap$PurchaseUpdatedListenerRegistration;", "nextPurchaseUpdatedListenerToken", "", "purchaseErrorListeners", "Lkotlin/Function1;", "Lcom/margelo/nitro/iap/NitroPurchaseResult;", "", "pendingPurchaseUpdates", "Lcom/margelo/nitro/iap/PendingEventBuffer;", "Lcom/margelo/nitro/iap/NitroPurchase;", "pendingPurchaseErrors", "promotedProductListenersIOS", "Lcom/margelo/nitro/iap/NitroProduct;", "userChoiceBillingListenersAndroid", "Lcom/margelo/nitro/iap/UserChoiceBillingDetails;", "developerProvidedBillingListenersAndroid", "Lcom/margelo/nitro/iap/DeveloperProvidedBillingDetailsAndroid;", "subscriptionBillingIssueListeners", "listenersAttached", "", "isInitialized", "connectionLifecycleQueue", "Lcom/margelo/nitro/iap/ConnectionLifecycleQueue;", "wrapVariant", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "(Ljava/lang/Double;)Lcom/margelo/nitro/iap/Variant_NullType_Double;", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "(Ljava/lang/Boolean;)Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;", "", "Lcom/margelo/nitro/iap/Variant_NullType_PendingPurchaseUpdateAndroid;", "Ldev/hyo/openiap/PendingPurchaseUpdateAndroid;", "unwrapString", "unwrapDouble", "(Lcom/margelo/nitro/iap/Variant_NullType_Double;)Ljava/lang/Double;", "unwrapBool", "(Lcom/margelo/nitro/iap/Variant_NullType_Boolean;)Ljava/lang/Boolean;", "ensureConnection", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initConnection", "Lcom/margelo/nitro/core/Promise;", "config", "Lcom/margelo/nitro/iap/Variant_NullType_InitConnectionConfig;", "endConnection", "fetchProducts", "", "skus", "type", "([Ljava/lang/String;Ljava/lang/String;)Lcom/margelo/nitro/core/Promise;", "requestPurchase", "Lcom/margelo/nitro/iap/RequestPurchaseResult;", "request", "Lcom/margelo/nitro/iap/NitroPurchaseRequest;", "getAvailablePurchases", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/margelo/nitro/iap/NitroAvailablePurchasesOptions;", "getActiveSubscriptions", "Lcom/margelo/nitro/iap/NitroActiveSubscription;", "subscriptionIds", "([Ljava/lang/String;)Lcom/margelo/nitro/core/Promise;", "hasActiveSubscriptions", "finishTransaction", "Lcom/margelo/nitro/iap/Variant_Boolean_NitroPurchaseResult;", "params", "Lcom/margelo/nitro/iap/NitroFinishTransactionParams;", "getStorefront", "memorySize", "", "getMemorySize", "()J", "addPurchaseUpdatedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Event.PURCHASE, "Lcom/margelo/nitro/iap/PurchaseUpdatedListenerOptions;", "addPurchaseErrorListener", "error", "flushPendingPurchaseUpdates", "flushPendingPurchaseErrors", "removePurchaseUpdatedListener", "token", "removePurchaseErrorListener", "addPromotedProductListenerIOS", "product", "removePromotedProductListenerIOS", "sendPurchaseUpdate", "sendPurchaseError", "createPurchaseErrorResult", "errorCode", "message", "sku", "responseCode", "", "debugMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/margelo/nitro/iap/NitroPurchaseResult;", "parseProductQueryType", "Ldev/hyo/openiap/ProductQueryType;", "rawType", "parseSubscriptionReplacementMode", "Ldev/hyo/openiap/SubscriptionReplacementModeAndroid;", ModeProp.name, "Lcom/margelo/nitro/iap/SubscriptionReplacementModeAndroid;", "productsOrEmpty", "Ldev/hyo/openiap/ProductCommon;", "Ldev/hyo/openiap/FetchProductsResult;", "purchasesOrEmpty", "Ldev/hyo/openiap/Purchase;", "Ldev/hyo/openiap/RequestPurchaseResult;", "serializeSubscriptionOffers", "offers", "Ldev/hyo/openiap/ProductSubscriptionAndroidOfferDetails;", "serializeStandardizedSubscriptionOffers", "Ldev/hyo/openiap/SubscriptionOffer;", "serializeStandardizedDiscountOffers", "Ldev/hyo/openiap/DiscountOffer;", "convertToNitroProduct", "convertToNitroPurchase", "mapPurchaseState", "Lcom/margelo/nitro/iap/PurchaseState;", ServerProtocol.DIALOG_PARAM_STATE, "Ldev/hyo/openiap/PurchaseState;", "mapIapStore", "Lcom/margelo/nitro/iap/IapStore;", "store", "Ldev/hyo/openiap/IapStore;", "getStorefrontIOS", "getAppTransactionIOS", "deepLinkToSubscriptionsAndroid", "Lcom/margelo/nitro/iap/NitroDeepLinkOptionsAndroid;", "getPromotedProductIOS", "Lcom/margelo/nitro/iap/Variant_NullType_NitroProduct;", "requestPromotedProductIOS", "buyPromotedProductIOS", "presentCodeRedemptionSheetIOS", "clearTransactionIOS", "beginRefundRequestIOS", "showManageSubscriptionsIOS", "deepLinkToSubscriptionsIOS", "validateReceipt", "Lcom/margelo/nitro/iap/Variant_NitroReceiptValidationResultIOS_NitroReceiptValidationResultAndroid;", "Lcom/margelo/nitro/iap/NitroReceiptValidationParams;", "verifyPurchaseWithProvider", "Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithProviderResult;", "Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithProviderProps;", "subscriptionStatusIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Array_NitroSubscriptionStatus_;", "currentEntitlementIOS", "Lcom/margelo/nitro/iap/Variant_NullType_NitroPurchase;", "latestTransactionIOS", "getPendingTransactionsIOS", "getAllTransactionsIOS", "syncIOS", "isEligibleForIntroOfferIOS", "groupID", "getReceiptDataIOS", "getReceiptIOS", "requestReceiptRefreshIOS", "isTransactionVerifiedIOS", "getTransactionJwsIOS", "checkAlternativeBillingAvailabilityAndroid", "showAlternativeBillingDialogAndroid", "createAlternativeBillingTokenAndroid", "addUserChoiceBillingListenerAndroid", "removeUserChoiceBillingListenerAndroid", "sendUserChoiceBilling", "details", "addDeveloperProvidedBillingListenerAndroid", "removeDeveloperProvidedBillingListenerAndroid", "sendDeveloperProvidedBilling", "subscriptionBillingIssueAttached", "subscriptionBillingIssueAttachLock", "", "subscriptionBillingIssueNativeListener", "Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;", "addSubscriptionBillingIssueListener", "removeSubscriptionBillingIssueListener", "attachSubscriptionBillingIssueIfNeeded", "detachSubscriptionBillingIssueIfNeeded", "clearSubscriptionBillingIssueListeners", "openIapStore", "Ldev/hyo/openiap/store/OpenIapStore;", "getOpenIapStore", "()Ldev/hyo/openiap/store/OpenIapStore;", "openIapStore$delegate", "enableBillingProgramAndroid", "program", "Lcom/margelo/nitro/iap/BillingProgramAndroid;", "isBillingProgramAvailableAndroid", "Lcom/margelo/nitro/iap/NitroBillingProgramAvailabilityResultAndroid;", "getBillingChoiceInfoAndroid", "Lcom/margelo/nitro/iap/NitroBillingChoiceInfoAndroid;", "Lcom/margelo/nitro/iap/NitroGetBillingChoiceInfoParamsAndroid;", "createBillingProgramReportingDetailsAndroid", "Lcom/margelo/nitro/iap/NitroBillingProgramReportingDetailsAndroid;", "developerBillingType", "Lcom/margelo/nitro/iap/DeveloperBillingTypeAndroid;", "showBillingProgramInformationDialogAndroid", "Lcom/margelo/nitro/iap/NitroBillingResultAndroid;", "Lcom/margelo/nitro/iap/NitroBillingProgramInformationDialogParamsAndroid;", "showInAppMessagesAndroid", "Lcom/margelo/nitro/iap/NitroInAppMessageResultAndroid;", "Lcom/margelo/nitro/iap/Variant_NullType_NitroInAppMessageParamsAndroid;", "launchExternalLinkAndroid", "Lcom/margelo/nitro/iap/NitroLaunchExternalLinkParamsAndroid;", "openRedeemOfferCodeAndroid", "mapBillingProgram", "Ldev/hyo/openiap/BillingProgramAndroid;", "mapBillingChoiceImageLayout", "Ldev/hyo/openiap/BillingChoiceImageLayoutAndroid;", "layout", "Lcom/margelo/nitro/iap/BillingChoiceImageLayoutAndroid;", "mapBillingChoiceScreenType", "Lcom/margelo/nitro/iap/BillingChoiceScreenTypeAndroid;", "Ldev/hyo/openiap/BillingChoiceScreenTypeAndroid;", "mapBillingChoiceScreenTypeToOpenIap", "mapDeveloperBillingType", "Ldev/hyo/openiap/DeveloperBillingTypeAndroid;", "mapSubResponseCode", "Lcom/margelo/nitro/iap/SubResponseCodeAndroid;", "code", "Ldev/hyo/openiap/SubResponseCodeAndroid;", "mapDeveloperBillingOption", "Ldev/hyo/openiap/DeveloperBillingOptionParamsAndroid;", "option", "Lcom/margelo/nitro/iap/DeveloperBillingOptionParamsAndroid;", "mapInAppMessageCategory", "Ldev/hyo/openiap/InAppMessageCategoryAndroid;", "category", "Lcom/margelo/nitro/iap/InAppMessageCategoryAndroid;", "mapInAppMessageResponseCode", "Lcom/margelo/nitro/iap/InAppMessageResponseCodeAndroid;", "Ldev/hyo/openiap/InAppMessageResponseCodeAndroid;", "mapExternalLinkLaunchMode", "Ldev/hyo/openiap/ExternalLinkLaunchModeAndroid;", "Lcom/margelo/nitro/iap/ExternalLinkLaunchModeAndroid;", "mapExternalLinkType", "Ldev/hyo/openiap/ExternalLinkTypeAndroid;", "Lcom/margelo/nitro/iap/ExternalLinkTypeAndroid;", "canPresentExternalPurchaseNoticeIOS", "presentExternalPurchaseNoticeSheetIOS", "Lcom/margelo/nitro/iap/ExternalPurchaseNoticeResultIOS;", "presentExternalPurchaseLinkIOS", "Lcom/margelo/nitro/iap/ExternalPurchaseLinkResultIOS;", "url", "isEligibleForExternalPurchaseCustomLinkIOS", "getExternalPurchaseCustomLinkTokenIOS", "Lcom/margelo/nitro/iap/ExternalPurchaseCustomLinkTokenResultIOS;", "tokenType", "Lcom/margelo/nitro/iap/ExternalPurchaseCustomLinkTokenTypeIOS;", "showExternalPurchaseCustomLinkNoticeIOS", "Lcom/margelo/nitro/iap/ExternalPurchaseCustomLinkNoticeResultIOS;", "noticeType", "Lcom/margelo/nitro/iap/ExternalPurchaseCustomLinkNoticeTypeIOS;", "parseOpenIapError", "Ldev/hyo/openiap/OpenIapError;", NotificationCompat.CATEGORY_ERROR, "", "toErrorJson", "productId", "messageOverride", "mapIapkitPurchaseState", "Lcom/margelo/nitro/iap/IapkitPurchaseState;", "stateName", "mapIapkitStore", "storeName", "mapPurchaseVerificationProvider", "Lcom/margelo/nitro/iap/PurchaseVerificationProvider;", "providerName", "getIapkitApiKeyFromManifest", "toErrorResult", "PurchaseUpdatedListenerRegistration", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HybridRnIap extends HybridRnIapSpec {
    private boolean isInitialized;
    private boolean listenersAttached;
    private volatile boolean subscriptionBillingIssueAttached;
    private OpenIapSubscriptionBillingIssueListener subscriptionBillingIssueNativeListener;

    /* JADX INFO: renamed from: context$delegate, reason: from kotlin metadata */
    private final Lazy context = LazyKt.lazy(new Function0() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HybridRnIap.context_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: openIap$delegate, reason: from kotlin metadata */
    private final Lazy openIap = LazyKt.lazy(new Function0() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HybridRnIap.openIap_delegate$lambda$0(this.f$0);
        }
    });
    private final Map<String, String> productTypeBySku = new LinkedHashMap();
    private final List<PurchaseUpdatedListenerRegistration> purchaseUpdatedListeners = new ArrayList();
    private double nextPurchaseUpdatedListenerToken = 1.0d;
    private final List<Function1<NitroPurchaseResult, Unit>> purchaseErrorListeners = new ArrayList();
    private final PendingEventBuffer<NitroPurchase> pendingPurchaseUpdates = new PendingEventBuffer<>(200, new Function0() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HybridRnIap.pendingPurchaseUpdates$lambda$0();
        }
    });
    private final PendingEventBuffer<NitroPurchaseResult> pendingPurchaseErrors = new PendingEventBuffer<>(200, new Function0() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HybridRnIap.pendingPurchaseErrors$lambda$0();
        }
    });
    private final List<Function1<NitroProduct, Unit>> promotedProductListenersIOS = new ArrayList();
    private final List<Function1<UserChoiceBillingDetails, Unit>> userChoiceBillingListenersAndroid = new ArrayList();
    private final List<Function1<DeveloperProvidedBillingDetailsAndroid, Unit>> developerProvidedBillingListenersAndroid = new ArrayList();
    private final List<Function1<NitroPurchase, Unit>> subscriptionBillingIssueListeners = new ArrayList();
    private final ConnectionLifecycleQueue connectionLifecycleQueue = new ConnectionLifecycleQueue();
    private final Object subscriptionBillingIssueAttachLock = new Object();

    /* JADX INFO: renamed from: openIapStore$delegate, reason: from kotlin metadata */
    private final Lazy openIapStore = LazyKt.lazy(new Function0() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HybridRnIap.openIapStore_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$10;
        public static final /* synthetic */ int[] $EnumSwitchMapping$11;
        public static final /* synthetic */ int[] $EnumSwitchMapping$12;
        public static final /* synthetic */ int[] $EnumSwitchMapping$13;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;
        public static final /* synthetic */ int[] $EnumSwitchMapping$8;
        public static final /* synthetic */ int[] $EnumSwitchMapping$9;

        static {
            int[] iArr = new int[SubscriptionReplacementModeAndroid.values().length];
            try {
                iArr[SubscriptionReplacementModeAndroid.WITH_TIME_PRORATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubscriptionReplacementModeAndroid.CHARGE_PRORATED_PRICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubscriptionReplacementModeAndroid.CHARGE_FULL_PRICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SubscriptionReplacementModeAndroid.WITHOUT_PRORATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SubscriptionReplacementModeAndroid.DEFERRED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SubscriptionReplacementModeAndroid.KEEP_EXISTING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SubscriptionReplacementModeAndroid.UNKNOWN_REPLACEMENT_MODE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[dev.hyo.openiap.PurchaseState.values().length];
            try {
                iArr2[dev.hyo.openiap.PurchaseState.Purchased.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[dev.hyo.openiap.PurchaseState.Pending.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[dev.hyo.openiap.PurchaseState.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[dev.hyo.openiap.IapStore.values().length];
            try {
                iArr3[dev.hyo.openiap.IapStore.Apple.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[dev.hyo.openiap.IapStore.Google.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[dev.hyo.openiap.IapStore.Horizon.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[dev.hyo.openiap.IapStore.Amazon.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[dev.hyo.openiap.IapStore.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[BillingProgramAndroid.values().length];
            try {
                iArr4[BillingProgramAndroid.UNSPECIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[BillingProgramAndroid.EXTERNAL_CONTENT_LINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[BillingProgramAndroid.EXTERNAL_OFFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[BillingProgramAndroid.EXTERNAL_PAYMENTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[BillingProgramAndroid.USER_CHOICE_BILLING.ordinal()] = 5;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[BillingProgramAndroid.BILLING_CHOICE.ordinal()] = 6;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[BillingChoiceImageLayoutAndroid.values().length];
            try {
                iArr5[BillingChoiceImageLayoutAndroid.RECTANGULAR_FOUR_BY_ONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[BillingChoiceImageLayoutAndroid.RECTANGULAR_THREE_BY_ONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[BillingChoiceImageLayoutAndroid.RECTANGULAR_TWO_BY_TWO.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[dev.hyo.openiap.BillingChoiceScreenTypeAndroid.values().length];
            try {
                iArr6[dev.hyo.openiap.BillingChoiceScreenTypeAndroid.Unspecified.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr6[dev.hyo.openiap.BillingChoiceScreenTypeAndroid.DeveloperRendered.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr6[dev.hyo.openiap.BillingChoiceScreenTypeAndroid.GoogleRendered.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[BillingChoiceScreenTypeAndroid.values().length];
            try {
                iArr7[BillingChoiceScreenTypeAndroid.UNSPECIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr7[BillingChoiceScreenTypeAndroid.DEVELOPER_RENDERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr7[BillingChoiceScreenTypeAndroid.GOOGLE_RENDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            $EnumSwitchMapping$6 = iArr7;
            int[] iArr8 = new int[DeveloperBillingTypeAndroid.values().length];
            try {
                iArr8[DeveloperBillingTypeAndroid.DEVELOPER_BILLING_TYPE_UNSPECIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr8[DeveloperBillingTypeAndroid.IN_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr8[DeveloperBillingTypeAndroid.EXTERNAL_LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            $EnumSwitchMapping$7 = iArr8;
            int[] iArr9 = new int[dev.hyo.openiap.SubResponseCodeAndroid.values().length];
            try {
                iArr9[dev.hyo.openiap.SubResponseCodeAndroid.NoApplicableSubResponseCode.ordinal()] = 1;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr9[dev.hyo.openiap.SubResponseCodeAndroid.PaymentDeclinedDueToInsufficientFunds.ordinal()] = 2;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr9[dev.hyo.openiap.SubResponseCodeAndroid.UserIneligible.ordinal()] = 3;
            } catch (NoSuchFieldError unused36) {
            }
            $EnumSwitchMapping$8 = iArr9;
            int[] iArr10 = new int[DeveloperBillingLaunchModeAndroid.values().length];
            try {
                iArr10[DeveloperBillingLaunchModeAndroid.UNSPECIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr10[DeveloperBillingLaunchModeAndroid.LAUNCH_IN_EXTERNAL_BROWSER_OR_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr10[DeveloperBillingLaunchModeAndroid.CALLER_WILL_LAUNCH_LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused39) {
            }
            $EnumSwitchMapping$9 = iArr10;
            int[] iArr11 = new int[InAppMessageCategoryAndroid.values().length];
            try {
                iArr11[InAppMessageCategoryAndroid.UNKNOWN_IN_APP_MESSAGE_CATEGORY_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr11[InAppMessageCategoryAndroid.TRANSACTIONAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused41) {
            }
            $EnumSwitchMapping$10 = iArr11;
            int[] iArr12 = new int[dev.hyo.openiap.InAppMessageResponseCodeAndroid.values().length];
            try {
                iArr12[dev.hyo.openiap.InAppMessageResponseCodeAndroid.NoActionNeeded.ordinal()] = 1;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr12[dev.hyo.openiap.InAppMessageResponseCodeAndroid.SubscriptionStatusUpdated.ordinal()] = 2;
            } catch (NoSuchFieldError unused43) {
            }
            $EnumSwitchMapping$11 = iArr12;
            int[] iArr13 = new int[ExternalLinkLaunchModeAndroid.values().length];
            try {
                iArr13[ExternalLinkLaunchModeAndroid.UNSPECIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr13[ExternalLinkLaunchModeAndroid.LAUNCH_IN_EXTERNAL_BROWSER_OR_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr13[ExternalLinkLaunchModeAndroid.CALLER_WILL_LAUNCH_LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused46) {
            }
            $EnumSwitchMapping$12 = iArr13;
            int[] iArr14 = new int[ExternalLinkTypeAndroid.values().length];
            try {
                iArr14[ExternalLinkTypeAndroid.UNSPECIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr14[ExternalLinkTypeAndroid.LINK_TO_DIGITAL_CONTENT_OFFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr14[ExternalLinkTypeAndroid.LINK_TO_APP_DOWNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused49) {
            }
            $EnumSwitchMapping$13 = iArr14;
        }
    }

    @Override // com.margelo.nitro.core.HybridObject
    public long getMemorySize() {
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/margelo/nitro/iap/HybridRnIap$PurchaseUpdatedListenerRegistration;", "", "token", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "Lcom/margelo/nitro/iap/NitroPurchase;", "", "<init>", "(DLkotlin/jvm/functions/Function1;)V", "getToken", "()D", "getListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class PurchaseUpdatedListenerRegistration {
        private final Function1<NitroPurchase, Unit> listener;
        private final double token;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PurchaseUpdatedListenerRegistration copy$default(PurchaseUpdatedListenerRegistration purchaseUpdatedListenerRegistration, double d, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                d = purchaseUpdatedListenerRegistration.token;
            }
            if ((i & 2) != 0) {
                function1 = purchaseUpdatedListenerRegistration.listener;
            }
            return purchaseUpdatedListenerRegistration.copy(d, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getToken() {
            return this.token;
        }

        public final Function1<NitroPurchase, Unit> component2() {
            return this.listener;
        }

        public final PurchaseUpdatedListenerRegistration copy(double token, Function1<? super NitroPurchase, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            return new PurchaseUpdatedListenerRegistration(token, listener);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PurchaseUpdatedListenerRegistration)) {
                return false;
            }
            PurchaseUpdatedListenerRegistration purchaseUpdatedListenerRegistration = (PurchaseUpdatedListenerRegistration) other;
            return Double.compare(this.token, purchaseUpdatedListenerRegistration.token) == 0 && Intrinsics.areEqual(this.listener, purchaseUpdatedListenerRegistration.listener);
        }

        public int hashCode() {
            return (Double.hashCode(this.token) * 31) + this.listener.hashCode();
        }

        public String toString() {
            return "PurchaseUpdatedListenerRegistration(token=" + this.token + ", listener=" + this.listener + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PurchaseUpdatedListenerRegistration(double d, Function1<? super NitroPurchase, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.token = d;
            this.listener = listener;
        }

        public final double getToken() {
            return this.token;
        }

        public final Function1<NitroPurchase, Unit> getListener() {
            return this.listener;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReactApplicationContext getContext() {
        return (ReactApplicationContext) this.context.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReactApplicationContext context_delegate$lambda$0() {
        ReactApplicationContext applicationContext = NitroModules.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.facebook.react.bridge.ReactApplicationContext");
        return applicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OpenIapModule getOpenIap() {
        return (OpenIapModule) this.openIap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpenIapModule openIap_delegate$lambda$0(HybridRnIap hybridRnIap) {
        return new OpenIapModule(hybridRnIap.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pendingPurchaseUpdates$lambda$0() {
        RnIapLog.INSTANCE.warn("pendingPurchaseUpdates overflow; dropping oldest");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pendingPurchaseErrors$lambda$0() {
        RnIapLog.INSTANCE.warn("pendingPurchaseErrors overflow; dropping oldest");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Variant_NullType_String wrapVariant(String str) {
        return str != null ? new Variant_NullType_String.Second(str) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Variant_NullType_Double wrapVariant(Double d) {
        return d != null ? new Variant_NullType_Double.Second(d.doubleValue()) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Variant_NullType_Boolean wrapVariant(Boolean bool) {
        return bool != null ? new Variant_NullType_Boolean.Second(bool.booleanValue()) : null;
    }

    private final Variant_NullType_Array_String_ wrapVariant(List<String> list) {
        return list != null ? new Variant_NullType_Array_String_.Second((String[]) list.toArray(new String[0])) : null;
    }

    private final Variant_NullType_PendingPurchaseUpdateAndroid wrapVariant(dev.hyo.openiap.PendingPurchaseUpdateAndroid pendingPurchaseUpdateAndroid) {
        return pendingPurchaseUpdateAndroid != null ? new Variant_NullType_PendingPurchaseUpdateAndroid.Second(new PendingPurchaseUpdateAndroid((String[]) pendingPurchaseUpdateAndroid.getProducts().toArray(new String[0]), pendingPurchaseUpdateAndroid.getPurchaseToken())) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String unwrapString(Variant_NullType_String variant_NullType_String) {
        Variant_NullType_String.Second second = variant_NullType_String instanceof Variant_NullType_String.Second ? (Variant_NullType_String.Second) variant_NullType_String : null;
        if (second != null) {
            return second.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Double unwrapDouble(Variant_NullType_Double variant_NullType_Double) {
        Variant_NullType_Double.Second second = variant_NullType_Double instanceof Variant_NullType_Double.Second ? (Variant_NullType_Double.Second) variant_NullType_Double : null;
        if (second != null) {
            return Double.valueOf(second.getValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean unwrapBool(Variant_NullType_Boolean variant_NullType_Boolean) {
        Variant_NullType_Boolean.Second second = variant_NullType_Boolean instanceof Variant_NullType_Boolean.Second ? (Variant_NullType_Boolean.Second) variant_NullType_Boolean : null;
        if (second != null) {
            return Boolean.valueOf(second.getValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object ensureConnection(Continuation<? super Unit> continuation) throws Throwable {
        Object objAwait = initConnection(null).await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> initConnection(Variant_NullType_InitConnectionConfig config) {
        Variant_NullType_InitConnectionConfig.Second second = config instanceof Variant_NullType_InitConnectionConfig.Second ? (Variant_NullType_InitConnectionConfig.Second) config : null;
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02111(this.connectionLifecycleQueue.enqueueInit(new HybridRnIap$initConnection$performInit$1(second != null ? second.getValue() : null, this, null), new Function1() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HybridRnIap.initConnection$lambda$0(this.f$0, ((Boolean) obj).booleanValue());
            }
        }, new Function1() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HybridRnIap.initConnection$lambda$1(this.f$0, (Throwable) obj);
            }
        }), null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initConnection$lambda$0(HybridRnIap hybridRnIap, boolean z) {
        hybridRnIap.isInitialized = z;
        RnIapLog.INSTANCE.result("initConnection", Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initConnection$lambda$1(HybridRnIap hybridRnIap, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        hybridRnIap.isInitialized = false;
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$initConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$initConnection$1", f = "HybridRnIap.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02111 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ ConnectionLifecycleQueue.Invocation<Boolean> $invocation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02111(ConnectionLifecycleQueue.Invocation<Boolean> invocation, Continuation<? super C02111> continuation) {
            super(1, continuation);
            this.$invocation = invocation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02111(this.$invocation, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C02111) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$invocation.await(this);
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

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> endConnection() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01941(this.connectionLifecycleQueue.enqueueEnd(new OpenIapException(toErrorJson$default(this, new OpenIapError.ServiceDisconnected("Connection ended while initialization was in progress"), null, null, null, 14, null), null, 2, null), new HybridRnIap$endConnection$invocation$1(this, null)), null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$endConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$endConnection$1", f = "HybridRnIap.kt", i = {}, l = {427}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01941 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ ConnectionLifecycleQueue.Invocation<Boolean> $invocation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01941(ConnectionLifecycleQueue.Invocation<Boolean> invocation, Continuation<? super C01941> continuation) {
            super(1, continuation);
            this.$invocation = invocation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C01941(this.$invocation, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C01941) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$invocation.await(this);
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

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$fetchProducts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/margelo/nitro/iap/NitroProduct;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$fetchProducts$1", f = "HybridRnIap.kt", i = {1, 1}, l = {446, 466}, m = "invokeSuspend", n = {"queryType", "skusList"}, s = {"L$0", "L$1"}, v = 1)
    static final class C01951 extends SuspendLambda implements Function1<Continuation<? super NitroProduct[]>, Object> {
        final /* synthetic */ String[] $skus;
        final /* synthetic */ String $type;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01951(String[] strArr, String str, HybridRnIap hybridRnIap, Continuation<? super C01951> continuation) {
            super(1, continuation);
            this.$skus = strArr;
            this.$type = str;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C01951(this.$skus, this.$type, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroProduct[]> continuation) {
            return ((C01951) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x010f A[Catch: OpenIapError -> 0x002d, LOOP:0: B:28:0x0107->B:31:0x010f, LOOP_END, TRY_ENTER, TryCatch #0 {OpenIapError -> 0x002d, blocks: (B:7:0x0025, B:27:0x00eb, B:28:0x0107, B:31:0x010f, B:32:0x0138, B:33:0x0159, B:35:0x015f, B:36:0x016e, B:37:0x0182, B:39:0x0188, B:41:0x0196, B:46:0x01a4, B:47:0x01ac, B:48:0x01b2, B:50:0x01b8, B:52:0x01c8, B:23:0x00ad), top: B:72:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x015f A[Catch: OpenIapError -> 0x002d, LOOP:1: B:33:0x0159->B:35:0x015f, LOOP_END, TryCatch #0 {OpenIapError -> 0x002d, blocks: (B:7:0x0025, B:27:0x00eb, B:28:0x0107, B:31:0x010f, B:32:0x0138, B:33:0x0159, B:35:0x015f, B:36:0x016e, B:37:0x0182, B:39:0x0188, B:41:0x0196, B:46:0x01a4, B:47:0x01ac, B:48:0x01b2, B:50:0x01b8, B:52:0x01c8, B:23:0x00ad), top: B:72:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0188 A[Catch: OpenIapError -> 0x002d, TryCatch #0 {OpenIapError -> 0x002d, blocks: (B:7:0x0025, B:27:0x00eb, B:28:0x0107, B:31:0x010f, B:32:0x0138, B:33:0x0159, B:35:0x015f, B:36:0x016e, B:37:0x0182, B:39:0x0188, B:41:0x0196, B:46:0x01a4, B:47:0x01ac, B:48:0x01b2, B:50:0x01b8, B:52:0x01c8, B:23:0x00ad), top: B:72:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:44:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:50:0x01b8 A[Catch: OpenIapError -> 0x002d, TryCatch #0 {OpenIapError -> 0x002d, blocks: (B:7:0x0025, B:27:0x00eb, B:28:0x0107, B:31:0x010f, B:32:0x0138, B:33:0x0159, B:35:0x015f, B:36:0x016e, B:37:0x0182, B:39:0x0188, B:41:0x0196, B:46:0x01a4, B:47:0x01ac, B:48:0x01b2, B:50:0x01b8, B:52:0x01c8, B:23:0x00ad), top: B:72:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x01da A[LOOP:4: B:55:0x01d4->B:57:0x01da, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:61:0x020b A[LOOP:5: B:59:0x0205->B:61:0x020b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:65:0x0250 A[LOOP:6: B:63:0x024a->B:65:0x0250, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:77:0x0196 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x01a4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x0182 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x0182 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:84:0x01c8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:0x01b2 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            List list;
            Object objInvoke;
            HybridRnIap hybridRnIap;
            ArrayList arrayList;
            LinkedHashMap linkedHashMap;
            LinkedHashSet linkedHashSet;
            ArrayList arrayList2;
            Iterator it;
            HybridRnIap hybridRnIap2;
            ArrayList arrayList3;
            HybridRnIap hybridRnIap3;
            ArrayList arrayList4;
            Iterator it2;
            ProductCommon productCommon;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 2;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        hybridRnIap = (HybridRnIap) this.L$2;
                        List list2 = (List) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        list = list2;
                        objInvoke = obj;
                    }
                    List<ProductCommon> listProductsOrEmpty = hybridRnIap.productsOrEmpty((FetchProductsResult) objInvoke);
                    RnIapLog rnIapLog = RnIapLog.INSTANCE;
                    List<ProductCommon> list3 = listProductsOrEmpty;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    for (ProductCommon productCommon2 : list3) {
                        Pair[] pairArr = new Pair[i2];
                        pairArr[0] = TuplesKt.to("id", productCommon2.getId());
                        pairArr[1] = TuplesKt.to("type", productCommon2.getType().getRawValue());
                        arrayList.add(MapsKt.mapOf(pairArr));
                        i2 = 2;
                    }
                    rnIapLog.result("fetchProducts.native", arrayList);
                    List list4 = listProductsOrEmpty;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list4, 10)), 16));
                    for (Object obj2 : list4) {
                        linkedHashMap.put(((ProductCommon) obj2).getId(), obj2);
                    }
                    linkedHashSet = new LinkedHashSet();
                    arrayList2 = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        productCommon = (ProductCommon) linkedHashMap.get((String) it.next());
                        if (productCommon == null) {
                            if (linkedHashSet.add(productCommon.getId())) {
                                productCommon = null;
                            }
                            if (productCommon != null) {
                                Boxing.boxBoolean(arrayList2.add(productCommon));
                            }
                        }
                    }
                    for (ProductCommon productCommon3 : listProductsOrEmpty) {
                        if (linkedHashSet.add(productCommon3.getId())) {
                            arrayList2.add(productCommon3);
                        }
                    }
                    ArrayList<ProductCommon> arrayList5 = arrayList2;
                    hybridRnIap2 = this.this$0;
                    for (ProductCommon productCommon4 : arrayList5) {
                        hybridRnIap2.productTypeBySku.put(productCommon4.getId(), productCommon4.getType().getRawValue());
                    }
                    RnIapLog rnIapLog2 = RnIapLog.INSTANCE;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                    for (ProductCommon productCommon5 : arrayList5) {
                        arrayList3.add(MapsKt.mapOf(TuplesKt.to("id", productCommon5.getId()), TuplesKt.to("type", productCommon5.getType().getRawValue())));
                    }
                    rnIapLog2.result("fetchProducts", arrayList3);
                    hybridRnIap3 = this.this$0;
                    arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                    it2 = arrayList5.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(hybridRnIap3.convertToNitroProduct((ProductCommon) it2.next()));
                    }
                    return arrayList4.toArray(new NitroProduct[0]);
                }
                ResultKt.throwOnFailure(obj);
                RnIapLog.INSTANCE.payload("fetchProducts", MapsKt.mapOf(TuplesKt.to("skus", ArraysKt.toList(this.$skus)), TuplesKt.to("type", this.$type)));
                if (this.$skus.length != 0) {
                    this.label = 1;
                    if (this.this$0.ensureConnection(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, OpenIapError.EmptySkuList.INSTANCE, null, null, null, 14, null), null, 2, null);
                }
                String string = StringsKt.trim((CharSequence) this.$type).toString();
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String lowerCase = string.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, BillingClient.ProductType.INAPP)) {
                    RnIapLog.INSTANCE.deprecation("product-type.inapp", "fetchProducts received legacy type 'inapp'; forwarding as 'in-app'. The alias will be removed in react-native-iap 16.0.0.");
                }
                ProductQueryType productQueryType = this.this$0.parseProductQueryType(this.$type);
                list = ArraysKt.toList(this.$skus);
                RnIapLog.INSTANCE.payload("fetchProducts.native", MapsKt.mapOf(TuplesKt.to("skus", list), TuplesKt.to("type", productQueryType.getRawValue())));
                HybridRnIap hybridRnIap4 = this.this$0;
                Function2<ProductRequest, Continuation<? super FetchProductsResult>, Object> fetchProducts = hybridRnIap4.getOpenIap().getFetchProducts();
                ProductRequest productRequest = new ProductRequest(list, productQueryType);
                this.L$0 = SpillingKt.nullOutSpilledVariable(productQueryType);
                this.L$1 = list;
                this.L$2 = hybridRnIap4;
                this.label = 2;
                objInvoke = fetchProducts.invoke(productRequest, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hybridRnIap = hybridRnIap4;
                List<ProductCommon> listProductsOrEmpty2 = hybridRnIap.productsOrEmpty((FetchProductsResult) objInvoke);
                RnIapLog rnIapLog3 = RnIapLog.INSTANCE;
                List<ProductCommon> list5 = listProductsOrEmpty2;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                while (r4.hasNext()) {
                    Pair[] pairArr2 = new Pair[i2];
                    pairArr2[0] = TuplesKt.to("id", productCommon2.getId());
                    pairArr2[1] = TuplesKt.to("type", productCommon2.getType().getRawValue());
                    arrayList.add(MapsKt.mapOf(pairArr2));
                    i2 = 2;
                }
                rnIapLog3.result("fetchProducts.native", arrayList);
                List list6 = listProductsOrEmpty2;
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list6, 10)), 16));
                while (r2.hasNext()) {
                    linkedHashMap.put(((ProductCommon) obj2).getId(), obj2);
                }
                linkedHashSet = new LinkedHashSet();
                arrayList2 = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    productCommon = (ProductCommon) linkedHashMap.get((String) it.next());
                    if (productCommon == null) {
                        if (linkedHashSet.add(productCommon.getId())) {
                            productCommon = null;
                        }
                        if (productCommon != null) {
                            Boxing.boxBoolean(arrayList2.add(productCommon));
                        }
                    }
                }
                while (r0.hasNext()) {
                    if (linkedHashSet.add(productCommon3.getId())) {
                        arrayList2.add(productCommon3);
                    }
                }
                ArrayList<ProductCommon> arrayList6 = arrayList2;
                hybridRnIap2 = this.this$0;
                while (r2.hasNext()) {
                    hybridRnIap2.productTypeBySku.put(productCommon4.getId(), productCommon4.getType().getRawValue());
                }
                RnIapLog rnIapLog4 = RnIapLog.INSTANCE;
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                while (r4.hasNext()) {
                    arrayList3.add(MapsKt.mapOf(TuplesKt.to("id", productCommon5.getId()), TuplesKt.to("type", productCommon5.getType().getRawValue())));
                }
                rnIapLog4.result("fetchProducts", arrayList3);
                hybridRnIap3 = this.this$0;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                it2 = arrayList6.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(hybridRnIap3.convertToNitroProduct((ProductCommon) it2.next()));
                }
                return arrayList4.toArray(new NitroProduct[0]);
            } catch (OpenIapError e) {
                throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, e, null, null, null, 14, null), null, 2, null);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroProduct[]> fetchProducts(String[] skus, String type) {
        Intrinsics.checkNotNullParameter(skus, "skus");
        Intrinsics.checkNotNullParameter(type, "type");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01951(skus, type, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$requestPurchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/RequestPurchaseResult;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$requestPurchase$1", f = "HybridRnIap.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {541, 544, 555, 564, 658}, m = "invokeSuspend", n = {"defaultResult", "androidRequest", "defaultResult", "androidRequest", "defaultResult", "androidRequest", "activity", "defaultResult", "androidRequest", "activity", "missingSkus", "$this$forEach$iv", "element$iv", "sku", "$this$invokeSuspend_u24lambda_u242_u240", "$i$f$forEach", "$i$a$-forEach-HybridRnIap$requestPurchase$1$2", "$i$a$-runCatching-HybridRnIap$requestPurchase$1$2$fetched$1", "defaultResult", "androidRequest", "activity", "missingSkus", "typeHint", "queryType", "subscriptionOffers", "normalizedOffers", "developerBillingOption", "requestProps"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"}, v = 1)
    static final class C02231 extends SuspendLambda implements Function1<Continuation<? super RequestPurchaseResult>, Object> {
        final /* synthetic */ NitroPurchaseRequest $request;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$requestPurchase$1$WhenMappings */
        /* JADX INFO: compiled from: HybridRnIap.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProductQueryType.values().length];
                try {
                    iArr[ProductQueryType.Subs.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProductQueryType.InApp.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ProductQueryType.All.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02231(NitroPurchaseRequest nitroPurchaseRequest, HybridRnIap hybridRnIap, Continuation<? super C02231> continuation) {
            super(1, continuation);
            this.$request = nitroPurchaseRequest;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02231(this.$request, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super RequestPurchaseResult> continuation) {
            return ((C02231) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0292 A[Catch: Exception -> 0x00e1, TRY_LEAVE, TryCatch #9 {Exception -> 0x00e1, blocks: (B:98:0x028c, B:100:0x0292, B:89:0x024d, B:91:0x025e, B:93:0x026a, B:94:0x026d, B:95:0x0270, B:97:0x027b, B:27:0x00cd, B:81:0x0201, B:83:0x0205, B:85:0x0222, B:30:0x00dc, B:78:0x01e0, B:75:0x01cd), top: B:236:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:109:0x030a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:110:0x030b  */
        /* JADX WARN: Code duplicated, block: B:125:0x0347  */
        /* JADX WARN: Code duplicated, block: B:126:0x0348 A[Catch: Exception -> 0x039d, TryCatch #2 {Exception -> 0x039d, blocks: (B:123:0x0341, B:127:0x0353, B:129:0x035d, B:130:0x0372, B:132:0x037c, B:102:0x02a2, B:122:0x0334, B:139:0x03af, B:141:0x03bb, B:144:0x03cb, B:146:0x03d9, B:149:0x03df, B:151:0x03e5, B:153:0x03f0, B:155:0x0403, B:158:0x040d, B:161:0x0416, B:162:0x0419, B:163:0x041c, B:165:0x0424, B:169:0x0430, B:171:0x0438, B:174:0x043e, B:176:0x0444, B:178:0x044c, B:185:0x045e, B:186:0x0463, B:187:0x0464, B:202:0x057c, B:204:0x05a7, B:206:0x05ad, B:188:0x04c8, B:190:0x04d4, B:192:0x04e2, B:194:0x04ea, B:197:0x04f0, B:199:0x04f6, B:201:0x050e, B:164:0x0420, B:126:0x0348), top: B:223:0x0341 }] */
        /* JADX WARN: Code duplicated, block: B:129:0x035d A[Catch: Exception -> 0x039d, TryCatch #2 {Exception -> 0x039d, blocks: (B:123:0x0341, B:127:0x0353, B:129:0x035d, B:130:0x0372, B:132:0x037c, B:102:0x02a2, B:122:0x0334, B:139:0x03af, B:141:0x03bb, B:144:0x03cb, B:146:0x03d9, B:149:0x03df, B:151:0x03e5, B:153:0x03f0, B:155:0x0403, B:158:0x040d, B:161:0x0416, B:162:0x0419, B:163:0x041c, B:165:0x0424, B:169:0x0430, B:171:0x0438, B:174:0x043e, B:176:0x0444, B:178:0x044c, B:185:0x045e, B:186:0x0463, B:187:0x0464, B:202:0x057c, B:204:0x05a7, B:206:0x05ad, B:188:0x04c8, B:190:0x04d4, B:192:0x04e2, B:194:0x04ea, B:197:0x04f0, B:199:0x04f6, B:201:0x050e, B:164:0x0420, B:126:0x0348), top: B:223:0x0341 }] */
        /* JADX WARN: Code duplicated, block: B:132:0x037c A[Catch: Exception -> 0x039d, TryCatch #2 {Exception -> 0x039d, blocks: (B:123:0x0341, B:127:0x0353, B:129:0x035d, B:130:0x0372, B:132:0x037c, B:102:0x02a2, B:122:0x0334, B:139:0x03af, B:141:0x03bb, B:144:0x03cb, B:146:0x03d9, B:149:0x03df, B:151:0x03e5, B:153:0x03f0, B:155:0x0403, B:158:0x040d, B:161:0x0416, B:162:0x0419, B:163:0x041c, B:165:0x0424, B:169:0x0430, B:171:0x0438, B:174:0x043e, B:176:0x0444, B:178:0x044c, B:185:0x045e, B:186:0x0463, B:187:0x0464, B:202:0x057c, B:204:0x05a7, B:206:0x05ad, B:188:0x04c8, B:190:0x04d4, B:192:0x04e2, B:194:0x04ea, B:197:0x04f0, B:199:0x04f6, B:201:0x050e, B:164:0x0420, B:126:0x0348), top: B:223:0x0341 }] */
        /* JADX WARN: Code duplicated, block: B:134:0x0393  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v15 */
        /* JADX WARN: Type inference failed for: r2v18, types: [com.margelo.nitro.iap.RequestPurchaseResult] */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v21 */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v36 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x030b -> B:224:0x0312). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x0334 -> B:223:0x0341). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r41) {
            /*
                Method dump skipped, instruction units count: 1697
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.margelo.nitro.iap.HybridRnIap.C02231.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$requestPurchase$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: HybridRnIap.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$requestPurchase$1$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            int label;
            final /* synthetic */ HybridRnIap this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00521(HybridRnIap hybridRnIap, Activity activity, Continuation<? super C00521> continuation) {
                super(2, continuation);
                this.this$0 = hybridRnIap;
                this.$activity = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00521(this.this$0, this.$activity, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getOpenIap().setActivity(this.$activity);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<RequestPurchaseResult> requestPurchase(NitroPurchaseRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02231(request, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getAvailablePurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/margelo/nitro/iap/NitroPurchase;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getAvailablePurchases$1", f = "HybridRnIap.kt", i = {0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {689, 725, 728}, m = "invokeSuspend", n = {"androidOptions", "androidOptions", "typeName", "normalizedType", "purchaseOptions", "typeEnum", "includeSuspended", "androidOptions", "typeName", "normalizedType", "purchaseOptions", "includeSuspended"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    static final class C02001 extends SuspendLambda implements Function1<Continuation<? super NitroPurchase[]>, Object> {
        final /* synthetic */ NitroAvailablePurchasesOptions $options;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02001(NitroAvailablePurchasesOptions nitroAvailablePurchasesOptions, HybridRnIap hybridRnIap, Continuation<? super C02001> continuation) {
            super(1, continuation);
            this.$options = nitroAvailablePurchasesOptions;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02001(this.$options, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroPurchase[]> continuation) {
            return ((C02001) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:66:0x0126  */
        /* JADX WARN: Code duplicated, block: B:80:0x0215 A[LOOP:0: B:78:0x020f->B:80:0x0215, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:84:0x024c A[LOOP:1: B:82:0x0246->B:84:0x024c, LOOP_END] */
        /* JADX WARN: Type inference failed for: r9v12 */
        /* JADX WARN: Type inference failed for: r9v5 */
        /* JADX WARN: Type inference failed for: r9v6, types: [boolean, int] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NitroAvailablePurchasesAndroidOptions value;
            String lowerCase;
            Object objInvoke;
            Object availableItems;
            NitroAvailablePurchasesAndroidType type;
            String strName;
            NitroAvailablePurchasesAndroidType type2;
            List list;
            ArrayList arrayList;
            Iterator it;
            HybridRnIap hybridRnIap;
            ArrayList arrayList2;
            Iterator it2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String str = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NitroAvailablePurchasesOptions nitroAvailablePurchasesOptions = this.$options;
                Variant_NullType_NitroAvailablePurchasesAndroidOptions android2 = nitroAvailablePurchasesOptions != null ? nitroAvailablePurchasesOptions.getAndroid() : null;
                Variant_NullType_NitroAvailablePurchasesAndroidOptions.Second second = android2 instanceof Variant_NullType_NitroAvailablePurchasesAndroidOptions.Second ? (Variant_NullType_NitroAvailablePurchasesAndroidOptions.Second) android2 : null;
                value = second != null ? second.getValue() : null;
                this.L$0 = value;
                this.label = 1;
                if (this.this$0.ensureConnection(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        availableItems = obj;
                        list = (List) availableItems;
                        RnIapLog rnIapLog = RnIapLog.INSTANCE;
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("purchaseCount", Boxing.boxInt(list.size()));
                        List list2 = list;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((dev.hyo.openiap.Purchase) it.next()).getProductId());
                        }
                        pairArr[1] = TuplesKt.to(InAppPurchaseConstants.PRODUCT_IDS, arrayList);
                        rnIapLog.result("getAvailablePurchases", MapsKt.mapOf(pairArr));
                        hybridRnIap = this.this$0;
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(hybridRnIap.convertToNitroPurchase((dev.hyo.openiap.Purchase) it2.next()));
                        }
                        return arrayList2.toArray(new NitroPurchase[0]);
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objInvoke = obj;
                    list = (List) objInvoke;
                    RnIapLog rnIapLog2 = RnIapLog.INSTANCE;
                    Pair[] pairArr2 = new Pair[2];
                    pairArr2[0] = TuplesKt.to("purchaseCount", Boxing.boxInt(list.size()));
                    List list3 = list;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((dev.hyo.openiap.Purchase) it.next()).getProductId());
                    }
                    pairArr2[1] = TuplesKt.to(InAppPurchaseConstants.PRODUCT_IDS, arrayList);
                    rnIapLog2.result("getAvailablePurchases", MapsKt.mapOf(pairArr2));
                    hybridRnIap = this.this$0;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(hybridRnIap.convertToNitroPurchase((dev.hyo.openiap.Purchase) it2.next()));
                    }
                    return arrayList2.toArray(new NitroPurchase[0]);
                }
                value = (NitroAvailablePurchasesAndroidOptions) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Boolean boolUnwrapBool = this.this$0.unwrapBool(value != null ? value.getIncludeSuspended() : null);
            ?? BooleanValue = boolUnwrapBool != null ? boolUnwrapBool.booleanValue() : 0;
            RnIapLog rnIapLog3 = RnIapLog.INSTANCE;
            Pair[] pairArr3 = new Pair[2];
            pairArr3[0] = TuplesKt.to("type", (value == null || (type2 = value.getType()) == null) ? null : type2.name());
            pairArr3[1] = TuplesKt.to("includeSuspended", Boxing.boxBoolean(BooleanValue));
            rnIapLog3.payload("getAvailablePurchases", MapsKt.mapOf(pairArr3));
            if (value == null || (type = value.getType()) == null || (strName = type.name()) == null) {
                lowerCase = null;
            } else {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                lowerCase = strName.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase != null) {
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != -1185881735) {
                    if (iHashCode != 3541555) {
                        if (iHashCode == 100343516 && lowerCase.equals(BillingClient.ProductType.INAPP)) {
                            RnIapLog.INSTANCE.deprecation("product-type.inapp", "getAvailablePurchases received legacy type 'inapp'; forwarding as 'in-app'. The alias will be removed in react-native-iap 16.0.0.");
                            str = "in-app";
                        }
                    } else if (lowerCase.equals(BillingClient.ProductType.SUBS)) {
                        str = lowerCase;
                    }
                } else if (lowerCase.equals("in-app")) {
                    str = lowerCase;
                }
            }
            PurchaseOptions purchaseOptions = new PurchaseOptions(null, Boxing.boxBoolean(BooleanValue), null, 5, null);
            if (str != null) {
                ProductQueryType productQueryType = this.this$0.parseProductQueryType(str);
                RnIapLog.INSTANCE.payload("getAvailablePurchases.native", MapsKt.mapOf(TuplesKt.to("type", productQueryType.getRawValue()), TuplesKt.to("includeSuspended", Boxing.boxBoolean(BooleanValue))));
                this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                this.L$1 = SpillingKt.nullOutSpilledVariable(lowerCase);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                this.L$3 = SpillingKt.nullOutSpilledVariable(purchaseOptions);
                this.L$4 = SpillingKt.nullOutSpilledVariable(productQueryType);
                this.I$0 = BooleanValue;
                this.label = 2;
                availableItems = this.this$0.getOpenIap().getAvailableItems(productQueryType, this);
                if (availableItems == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = (List) availableItems;
                RnIapLog rnIapLog4 = RnIapLog.INSTANCE;
                Pair[] pairArr4 = new Pair[2];
                pairArr4[0] = TuplesKt.to("purchaseCount", Boxing.boxInt(list.size()));
                List list4 = list;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(((dev.hyo.openiap.Purchase) it.next()).getProductId());
                }
                pairArr4[1] = TuplesKt.to(InAppPurchaseConstants.PRODUCT_IDS, arrayList);
                rnIapLog4.result("getAvailablePurchases", MapsKt.mapOf(pairArr4));
                hybridRnIap = this.this$0;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(hybridRnIap.convertToNitroPurchase((dev.hyo.openiap.Purchase) it2.next()));
                }
                return arrayList2.toArray(new NitroPurchase[0]);
            }
            RnIapLog.INSTANCE.payload("getAvailablePurchases.native", MapsKt.mapOf(TuplesKt.to("type", SVGParser.XML_STYLESHEET_ATTR_MEDIA_ALL), TuplesKt.to("includeSuspended", Boxing.boxBoolean(BooleanValue))));
            Function2<PurchaseOptions, Continuation<? super List<? extends dev.hyo.openiap.Purchase>>, Object> getAvailablePurchases = this.this$0.getOpenIap().getGetAvailablePurchases();
            this.L$0 = SpillingKt.nullOutSpilledVariable(value);
            this.L$1 = SpillingKt.nullOutSpilledVariable(lowerCase);
            this.L$2 = SpillingKt.nullOutSpilledVariable(str);
            this.L$3 = SpillingKt.nullOutSpilledVariable(purchaseOptions);
            this.I$0 = BooleanValue;
            this.label = 3;
            objInvoke = getAvailablePurchases.invoke(purchaseOptions, this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = (List) objInvoke;
            RnIapLog rnIapLog5 = RnIapLog.INSTANCE;
            Pair[] pairArr5 = new Pair[2];
            pairArr5[0] = TuplesKt.to("purchaseCount", Boxing.boxInt(list.size()));
            List list5 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            it = list5.iterator();
            while (it.hasNext()) {
                arrayList.add(((dev.hyo.openiap.Purchase) it.next()).getProductId());
            }
            pairArr5[1] = TuplesKt.to(InAppPurchaseConstants.PRODUCT_IDS, arrayList);
            rnIapLog5.result("getAvailablePurchases", MapsKt.mapOf(pairArr5));
            hybridRnIap = this.this$0;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            it2 = list5.iterator();
            while (it2.hasNext()) {
                arrayList2.add(hybridRnIap.convertToNitroPurchase((dev.hyo.openiap.Purchase) it2.next()));
            }
            return arrayList2.toArray(new NitroPurchase[0]);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroPurchase[]> getAvailablePurchases(NitroAvailablePurchasesOptions options) {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02001(options, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getActiveSubscriptions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/margelo/nitro/iap/NitroActiveSubscription;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getActiveSubscriptions$1", f = "HybridRnIap.kt", i = {}, l = {743, 753}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01971 extends SuspendLambda implements Function1<Continuation<? super NitroActiveSubscription[]>, Object> {
        final /* synthetic */ String[] $subscriptionIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01971(String[] strArr, Continuation<? super C01971> continuation) {
            super(1, continuation);
            this.$subscriptionIds = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C01971(this.$subscriptionIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroActiveSubscription[]> continuation) {
            return ((C01971) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00a2 A[Catch: Exception -> 0x0019, LOOP:0: B:30:0x009b->B:32:0x00a2, LOOP_END, TryCatch #0 {Exception -> 0x0019, blocks: (B:6:0x0013, B:29:0x0084, B:30:0x009b, B:32:0x00a2, B:33:0x00f4, B:34:0x010a, B:36:0x0110, B:37:0x013c, B:22:0x0054, B:24:0x0075, B:26:0x007b), top: B:41:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:36:0x0110 A[Catch: Exception -> 0x0019, LOOP:1: B:34:0x010a->B:36:0x0110, LOOP_END, TryCatch #0 {Exception -> 0x0019, blocks: (B:6:0x0013, B:29:0x0084, B:30:0x009b, B:32:0x00a2, B:33:0x00f4, B:34:0x010a, B:36:0x0110, B:37:0x013c, B:22:0x0054, B:24:0x0075, B:26:0x007b), top: B:41:0x000d }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Object list;
            Object objInvoke;
            HybridRnIap hybridRnIap;
            ArrayList arrayList;
            ArrayList arrayList2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (HybridRnIap.this.ensureConnection(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        objInvoke = obj;
                    }
                    List<ActiveSubscription> list2 = (List) objInvoke;
                    hybridRnIap = HybridRnIap.this;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    for (ActiveSubscription activeSubscription : list2) {
                        arrayList.add(new NitroActiveSubscription(activeSubscription.getProductId(), activeSubscription.isActive(), activeSubscription.getTransactionId(), hybridRnIap.wrapVariant(activeSubscription.getPurchaseToken()), activeSubscription.getTransactionDate(), null, null, null, null, null, hybridRnIap.wrapVariant(activeSubscription.getAutoRenewingAndroid()), hybridRnIap.wrapVariant(activeSubscription.getBasePlanIdAndroid()), hybridRnIap.wrapVariant(activeSubscription.getCurrentPlanId()), hybridRnIap.wrapVariant(activeSubscription.getPurchaseTokenAndroid())));
                    }
                    ArrayList arrayList3 = arrayList;
                    RnIapLog rnIapLog = RnIapLog.INSTANCE;
                    ArrayList<NitroActiveSubscription> arrayList4 = arrayList3;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                    for (NitroActiveSubscription nitroActiveSubscription : arrayList4) {
                        arrayList2.add(MapsKt.mapOf(TuplesKt.to("productId", nitroActiveSubscription.getProductId()), TuplesKt.to("isActive", Boxing.boxBoolean(nitroActiveSubscription.isActive()))));
                    }
                    rnIapLog.result("getActiveSubscriptions", arrayList2);
                    return (NitroActiveSubscription[]) arrayList3.toArray(new NitroActiveSubscription[0]);
                }
                RnIapLog rnIapLog2 = RnIapLog.INSTANCE;
                String[] strArr = this.$subscriptionIds;
                if (strArr == null || (list = ArraysKt.toList(strArr)) == null) {
                    list = SVGParser.XML_STYLESHEET_ATTR_MEDIA_ALL;
                }
                rnIapLog2.payload("getActiveSubscriptions", MapsKt.mapOf(TuplesKt.to("subscriptionIds", list)));
                RnIapLog.INSTANCE.payload("getActiveSubscriptions.native", MapsKt.mapOf(TuplesKt.to("type", BillingClient.ProductType.SUBS)));
                Function2<List<String>, Continuation<? super List<ActiveSubscription>>, Object> getActiveSubscriptions = HybridRnIap.this.getOpenIap().getGetActiveSubscriptions();
                String[] strArr2 = this.$subscriptionIds;
                List<String> list3 = strArr2 != null ? ArraysKt.toList(strArr2) : null;
                this.label = 2;
                objInvoke = getActiveSubscriptions.invoke(list3, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List<ActiveSubscription> list4 = (List) objInvoke;
                hybridRnIap = HybridRnIap.this;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                while (r2.hasNext()) {
                    arrayList.add(new NitroActiveSubscription(activeSubscription.getProductId(), activeSubscription.isActive(), activeSubscription.getTransactionId(), hybridRnIap.wrapVariant(activeSubscription.getPurchaseToken()), activeSubscription.getTransactionDate(), null, null, null, null, null, hybridRnIap.wrapVariant(activeSubscription.getAutoRenewingAndroid()), hybridRnIap.wrapVariant(activeSubscription.getBasePlanIdAndroid()), hybridRnIap.wrapVariant(activeSubscription.getCurrentPlanId()), hybridRnIap.wrapVariant(activeSubscription.getPurchaseTokenAndroid())));
                }
                ArrayList arrayList5 = arrayList;
                RnIapLog rnIapLog3 = RnIapLog.INSTANCE;
                ArrayList<NitroActiveSubscription> arrayList6 = arrayList5;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                while (r2.hasNext()) {
                    arrayList2.add(MapsKt.mapOf(TuplesKt.to("productId", nitroActiveSubscription.getProductId()), TuplesKt.to("isActive", Boxing.boxBoolean(nitroActiveSubscription.isActive()))));
                }
                rnIapLog3.result("getActiveSubscriptions", arrayList2);
                return (NitroActiveSubscription[]) arrayList5.toArray(new NitroActiveSubscription[0]);
            } catch (Exception e) {
                RnIapLog.INSTANCE.failure("getActiveSubscriptions", e);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.ServiceUnavailable(null, 1, null), null, e.getMessage(), "Failed to get active subscriptions: " + e.getMessage(), 2, null), null, 2, null);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroActiveSubscription[]> getActiveSubscriptions(String[] subscriptionIds) {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01971(subscriptionIds, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$hasActiveSubscriptions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$hasActiveSubscriptions$1", f = "HybridRnIap.kt", i = {}, l = {798, 806}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02101 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ String[] $subscriptionIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02101(String[] strArr, Continuation<? super C02101> continuation) {
            super(1, continuation);
            this.$subscriptionIds = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02101(this.$subscriptionIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C02101) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Object list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (HybridRnIap.this.ensureConnection(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    RnIapLog.INSTANCE.result("hasActiveSubscriptions", Boxing.boxBoolean(zBooleanValue));
                    return Boxing.boxBoolean(zBooleanValue);
                }
                RnIapLog rnIapLog = RnIapLog.INSTANCE;
                String[] strArr = this.$subscriptionIds;
                if (strArr == null || (list = ArraysKt.toList(strArr)) == null) {
                    list = SVGParser.XML_STYLESHEET_ATTR_MEDIA_ALL;
                }
                rnIapLog.payload("hasActiveSubscriptions", MapsKt.mapOf(TuplesKt.to("subscriptionIds", list)));
                Function2<List<String>, Continuation<? super Boolean>, Object> hasActiveSubscriptions = HybridRnIap.this.getOpenIap().getHasActiveSubscriptions();
                String[] strArr2 = this.$subscriptionIds;
                List<String> list2 = strArr2 != null ? ArraysKt.toList(strArr2) : null;
                this.label = 2;
                obj = hasActiveSubscriptions.invoke(list2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                RnIapLog.INSTANCE.result("hasActiveSubscriptions", Boxing.boxBoolean(zBooleanValue2));
                return Boxing.boxBoolean(zBooleanValue2);
            } catch (Exception e) {
                RnIapLog.INSTANCE.failure("hasActiveSubscriptions", e);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.ServiceUnavailable(null, 1, null), null, e.getMessage(), "Failed to check active subscriptions: " + e.getMessage(), 2, null), null, 2, null);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> hasActiveSubscriptions(String[] subscriptionIds) {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02101(subscriptionIds, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$finishTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_Boolean_NitroPurchaseResult;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$finishTransaction$1", f = "HybridRnIap.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {860, 881, 883}, m = "invokeSuspend", n = {"androidParams", "purchaseToken", "isConsumable", "androidParams", "purchaseToken", "isConsumable", "androidParams", "purchaseToken", "isConsumable"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, v = 1)
    static final class C01961 extends SuspendLambda implements Function1<Continuation<? super Variant_Boolean_NitroPurchaseResult>, Object> {
        final /* synthetic */ NitroFinishTransactionParams $params;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01961(NitroFinishTransactionParams nitroFinishTransactionParams, HybridRnIap hybridRnIap, Continuation<? super C01961> continuation) {
            super(1, continuation);
            this.$params = nitroFinishTransactionParams;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C01961(this.$params, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_Boolean_NitroPurchaseResult> continuation) {
            return ((C01961) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:62:0x019d  */
        /* JADX WARN: Code duplicated, block: B:73:0x01de  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v12, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r2v17, types: [int] */
        /* JADX WARN: Type inference failed for: r2v34 */
        /* JADX WARN: Type inference failed for: r2v35 */
        /* JADX WARN: Type inference failed for: r2v36 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String message;
            String str;
            String message2;
            NitroFinishTransactionAndroidParams value;
            String purchaseToken;
            ?? BooleanValue;
            ?? r2;
            Object objInvoke;
            String str2;
            Object objInvoke2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Variant_NullType_NitroFinishTransactionAndroidParams android2 = this.$params.getAndroid();
                        Variant_NullType_NitroFinishTransactionAndroidParams.Second second = android2 instanceof Variant_NullType_NitroFinishTransactionAndroidParams.Second ? (Variant_NullType_NitroFinishTransactionAndroidParams.Second) android2 : null;
                        if (second == null || (value = second.getValue()) == null) {
                            return new Variant_Boolean_NitroPurchaseResult.First(true);
                        }
                        purchaseToken = value.getPurchaseToken();
                        Boolean boolUnwrapBool = this.this$0.unwrapBool(value.isConsumable());
                        BooleanValue = boolUnwrapBool != null ? boolUnwrapBool.booleanValue() : 0;
                        RnIapLog.INSTANCE.payload("finishTransaction", MapsKt.mapOf(TuplesKt.to("purchaseToken", "<hidden>"), TuplesKt.to("isConsumable", Boxing.boxBoolean(BooleanValue))));
                        if (!StringsKt.isBlank(purchaseToken)) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                            this.L$1 = purchaseToken;
                            this.I$0 = BooleanValue;
                            this.label = 1;
                            if (this.this$0.ensureConnection(this) == coroutine_suspended) {
                                r2 = BooleanValue;
                                return coroutine_suspended;
                            }
                        } else {
                            RnIapLog.INSTANCE.warn("finishTransaction called with missing purchaseToken");
                            return new Variant_Boolean_NitroPurchaseResult.Second(new NitroPurchaseResult(-1.0d, "Missing purchaseToken", OpenIapError.INSTANCE.toCode(new OpenIapError.DeveloperError(null, 1, null)), "Missing purchaseToken", null, null, null, null, null, null));
                        }
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                str2 = (String) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                objInvoke2 = obj;
                                ((Boolean) objInvoke2).booleanValue();
                                Variant_Boolean_NitroPurchaseResult.Second second2 = new Variant_Boolean_NitroPurchaseResult.Second(new NitroPurchaseResult(0.0d, null, AppEventsConstants.EVENT_PARAM_VALUE_NO, "OK", str2, null, null, null, null, null));
                                RnIapLog.INSTANCE.result("finishTransaction", MapsKt.mapOf(TuplesKt.to("success", Boxing.boxBoolean(true))));
                                return second2;
                            }
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str2 = (String) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            objInvoke = obj;
                            ((Boolean) objInvoke).booleanValue();
                            Variant_Boolean_NitroPurchaseResult.Second second3 = new Variant_Boolean_NitroPurchaseResult.Second(new NitroPurchaseResult(0.0d, null, AppEventsConstants.EVENT_PARAM_VALUE_NO, "OK", str2, null, null, null, null, null));
                            RnIapLog.INSTANCE.result("finishTransaction", MapsKt.mapOf(TuplesKt.to("success", Boxing.boxBoolean(true))));
                            return second3;
                        }
                        int i2 = this.I$0;
                        purchaseToken = (String) this.L$1;
                        value = (NitroFinishTransactionAndroidParams) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r2 = i2;
                    }
                    if (r2 != 0) {
                        Function2<String, Continuation<? super Boolean>, Object> consumePurchaseAndroid = this.this$0.getOpenIap().getConsumePurchaseAndroid();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                        this.L$1 = purchaseToken;
                        this.I$0 = r2;
                        this.label = 2;
                        objInvoke2 = consumePurchaseAndroid.invoke(purchaseToken, this);
                        if (objInvoke2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = purchaseToken;
                        ((Boolean) objInvoke2).booleanValue();
                        Variant_Boolean_NitroPurchaseResult.Second second4 = new Variant_Boolean_NitroPurchaseResult.Second(new NitroPurchaseResult(0.0d, null, AppEventsConstants.EVENT_PARAM_VALUE_NO, "OK", str2, null, null, null, null, null));
                        RnIapLog.INSTANCE.result("finishTransaction", MapsKt.mapOf(TuplesKt.to("success", Boxing.boxBoolean(true))));
                        return second4;
                    }
                    Function2<String, Continuation<? super Boolean>, Object> acknowledgePurchaseAndroid = this.this$0.getOpenIap().getAcknowledgePurchaseAndroid();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    this.L$1 = purchaseToken;
                    this.I$0 = r2;
                    this.label = 3;
                    objInvoke = acknowledgePurchaseAndroid.invoke(purchaseToken, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = purchaseToken;
                    ((Boolean) objInvoke).booleanValue();
                    Variant_Boolean_NitroPurchaseResult.Second second5 = new Variant_Boolean_NitroPurchaseResult.Second(new NitroPurchaseResult(0.0d, null, AppEventsConstants.EVENT_PARAM_VALUE_NO, "OK", str2, null, null, null, null, null));
                    RnIapLog.INSTANCE.result("finishTransaction", MapsKt.mapOf(TuplesKt.to("success", Boxing.boxBoolean(true))));
                    return second5;
                } catch (Exception e) {
                    OpenIapError.InitConnection initConnection = OpenIapError.InitConnection.INSTANCE;
                    String message3 = e.getMessage();
                    String code = OpenIapError.INSTANCE.toCode(initConnection);
                    String message4 = e.getMessage();
                    if (message4 == null) {
                        message2 = initConnection.getMessage();
                    } else {
                        str = StringsKt.isBlank(message4) ? null : message4;
                        if (str == null) {
                            message2 = initConnection.getMessage();
                        } else {
                            message2 = str;
                        }
                    }
                    return new Variant_Boolean_NitroPurchaseResult.Second(new NitroPurchaseResult(-1.0d, message3, code, message2, purchaseToken, null, null, null, null, null));
                }
            } catch (Exception e2) {
                OpenIapError.BillingError billingError = new OpenIapError.BillingError(null, 1, null);
                RnIapLog.INSTANCE.failure("finishTransaction", e2);
                String message5 = e2.getMessage();
                String code2 = OpenIapError.INSTANCE.toCode(billingError);
                String message6 = e2.getMessage();
                if (message6 == null) {
                    message = billingError.getMessage();
                } else {
                    str = StringsKt.isBlank(message6) ? null : message6;
                    if (str == null) {
                        message = billingError.getMessage();
                    } else {
                        message = str;
                    }
                }
                return new Variant_Boolean_NitroPurchaseResult.Second(new NitroPurchaseResult(-1.0d, message5, code2, message, null, null, null, null, null, null));
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_Boolean_NitroPurchaseResult> finishTransaction(NitroFinishTransactionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01961(params, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getStorefront$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getStorefront$1", f = "HybridRnIap.kt", i = {}, l = {925, 927}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02071 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        int label;

        C02071(Continuation<? super C02071> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02071(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C02071) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x005c A[Catch: Exception -> 0x0021, OpenIapError -> 0x0023, OpenIapException -> 0x0026, TryCatch #2 {OpenIapException -> 0x0026, OpenIapError -> 0x0023, Exception -> 0x0021, blocks: (B:6:0x0011, B:25:0x0051, B:27:0x005c, B:29:0x0062, B:30:0x0069, B:10:0x001d, B:22:0x003a, B:19:0x002c), top: B:37:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:29:0x0062 A[Catch: Exception -> 0x0021, OpenIapError -> 0x0023, OpenIapException -> 0x0026, TryCatch #2 {OpenIapException -> 0x0026, OpenIapError -> 0x0023, Exception -> 0x0021, blocks: (B:6:0x0011, B:25:0x0051, B:27:0x005c, B:29:0x0062, B:30:0x0069, B:10:0x001d, B:22:0x003a, B:19:0x002c), top: B:37:0x000b }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (HybridRnIap.this.ensureConnection(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    str = (String) obj;
                    if (!StringsKt.isBlank(str)) {
                        throw new OpenIapError.ServiceUnavailable("Storefront lookup returned no country code");
                    }
                    RnIapLog.INSTANCE.result("getStorefront", str);
                    return str;
                }
                RnIapLog.INSTANCE.payload("getStorefront", null);
                this.label = 2;
                obj = HybridRnIap.this.getOpenIap().getStorefront(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = (String) obj;
                if (!StringsKt.isBlank(str)) {
                    throw new OpenIapError.ServiceUnavailable("Storefront lookup returned no country code");
                }
                RnIapLog.INSTANCE.result("getStorefront", str);
                return str;
            } catch (OpenIapException e) {
                RnIapLog.INSTANCE.failure("getStorefront", e);
                throw e;
            } catch (OpenIapError e2) {
                RnIapLog.INSTANCE.failure("getStorefront", e2);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, e2, null, null, null, 14, null), null, 2, null);
            } catch (Exception e3) {
                Exception exc = e3;
                RnIapLog.INSTANCE.failure("getStorefront", exc);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.ServiceUnavailable(e3.getMessage()), null, e3.getMessage(), "Failed to get storefront", 2, null), exc);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<String> getStorefront() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02071(null), 1, null);
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public double addPurchaseUpdatedListener(Function1<? super NitroPurchase, Unit> listener, PurchaseUpdatedListenerOptions options) {
        Pair pair;
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.purchaseUpdatedListeners) {
            double d = this.nextPurchaseUpdatedListenerToken;
            this.nextPurchaseUpdatedListenerToken = 1.0d + d;
            this.purchaseUpdatedListeners.add(new PurchaseUpdatedListenerRegistration(d, listener));
            pair = TuplesKt.to(Double.valueOf(d), Boolean.valueOf(this.pendingPurchaseUpdates.beginFlushIfNeeded()));
        }
        double dDoubleValue = ((Number) pair.component1()).doubleValue();
        if (((Boolean) pair.component2()).booleanValue()) {
            flushPendingPurchaseUpdates();
        }
        return dDoubleValue;
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void addPurchaseErrorListener(Function1<? super NitroPurchaseResult, Unit> listener) {
        boolean zBeginFlushIfNeeded;
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.purchaseErrorListeners) {
            this.purchaseErrorListeners.add(listener);
            zBeginFlushIfNeeded = this.pendingPurchaseErrors.beginFlushIfNeeded();
        }
        if (zBeginFlushIfNeeded) {
            flushPendingPurchaseErrors();
        }
    }

    private final void flushPendingPurchaseUpdates() {
        PendingEventBufferKt.drainPendingEvents(new Function0() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HybridRnIap.flushPendingPurchaseUpdates$lambda$0(this.f$0);
            }
        }, new Function1() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HybridRnIap.flushPendingPurchaseUpdates$lambda$1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingEventDelivery flushPendingPurchaseUpdates$lambda$0(HybridRnIap hybridRnIap) {
        PendingEventDelivery pendingEventDelivery;
        synchronized (hybridRnIap.purchaseUpdatedListeners) {
            List<NitroPurchase> listTakeBatchOrFinish = hybridRnIap.pendingPurchaseUpdates.takeBatchOrFinish();
            if (listTakeBatchOrFinish != null) {
                List<PurchaseUpdatedListenerRegistration> list = hybridRnIap.purchaseUpdatedListeners;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PurchaseUpdatedListenerRegistration) it.next()).getListener());
                }
                pendingEventDelivery = new PendingEventDelivery(listTakeBatchOrFinish, arrayList);
            } else {
                pendingEventDelivery = null;
            }
        }
        return pendingEventDelivery;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flushPendingPurchaseUpdates$lambda$1(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RnIapLog.INSTANCE.failure("purchaseUpdatedListener.flush", it);
        return Unit.INSTANCE;
    }

    private final void flushPendingPurchaseErrors() {
        PendingEventBufferKt.drainPendingEvents(new Function0() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HybridRnIap.flushPendingPurchaseErrors$lambda$0(this.f$0);
            }
        }, new Function1() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HybridRnIap.flushPendingPurchaseErrors$lambda$1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingEventDelivery flushPendingPurchaseErrors$lambda$0(HybridRnIap hybridRnIap) {
        PendingEventDelivery pendingEventDelivery;
        synchronized (hybridRnIap.purchaseErrorListeners) {
            List<NitroPurchaseResult> listTakeBatchOrFinish = hybridRnIap.pendingPurchaseErrors.takeBatchOrFinish();
            pendingEventDelivery = listTakeBatchOrFinish != null ? new PendingEventDelivery(listTakeBatchOrFinish, new ArrayList(hybridRnIap.purchaseErrorListeners)) : null;
        }
        return pendingEventDelivery;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flushPendingPurchaseErrors$lambda$1(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RnIapLog.INSTANCE.failure("purchaseErrorListener.flush", it);
        return Unit.INSTANCE;
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void removePurchaseUpdatedListener(final double token) {
        synchronized (this.purchaseUpdatedListeners) {
            CollectionsKt.removeAll((List) this.purchaseUpdatedListeners, new Function1() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(HybridRnIap.removePurchaseUpdatedListener$lambda$0$0(token, (HybridRnIap.PurchaseUpdatedListenerRegistration) obj));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removePurchaseUpdatedListener$lambda$0$0(double d, PurchaseUpdatedListenerRegistration it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getToken() == d;
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void removePurchaseErrorListener(Function1<? super NitroPurchaseResult, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        HybridRnIapKt.removeSingletonBridgeListener(this.purchaseErrorListeners, listener);
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void addPromotedProductListenerIOS(Function1<? super NitroProduct, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.promotedProductListenersIOS.add(listener);
        RnIapLog.INSTANCE.warn("addPromotedProductListenerIOS called on Android - promoted products are iOS-only");
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void removePromotedProductListenerIOS(Function1<? super NitroProduct, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.promotedProductListenersIOS.remove(listener)) {
            RnIapLog.INSTANCE.warn("removePromotedProductListenerIOS: listener not found");
        }
        RnIapLog.INSTANCE.warn("removePromotedProductListenerIOS called on Android - promoted products are iOS-only");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendPurchaseUpdate(NitroPurchase purchase) {
        ArrayList arrayListEmptyList;
        RnIapLog.INSTANCE.result("sendPurchaseUpdate", MapsKt.mapOf(TuplesKt.to("productId", purchase.getProductId()), TuplesKt.to("platform", purchase.getPlatform())));
        synchronized (this.purchaseUpdatedListeners) {
            if (this.pendingPurchaseUpdates.enqueueIfNeeded(!this.purchaseUpdatedListeners.isEmpty(), purchase)) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<PurchaseUpdatedListenerRegistration> list = this.purchaseUpdatedListeners;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PurchaseUpdatedListenerRegistration) it.next()).getListener());
                }
                arrayListEmptyList = arrayList;
            }
        }
        Iterator it2 = arrayListEmptyList.iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(purchase);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendPurchaseError(NitroPurchaseResult error) {
        ArrayList arrayList;
        RnIapLog.INSTANCE.result("sendPurchaseError", MapsKt.mapOf(TuplesKt.to("code", error.getCode()), TuplesKt.to("message", error.getMessage())));
        synchronized (this.purchaseErrorListeners) {
            if (this.pendingPurchaseErrors.enqueueIfNeeded(!this.purchaseErrorListeners.isEmpty(), error)) {
                arrayList = CollectionsKt.emptyList();
            } else {
                arrayList = new ArrayList(this.purchaseErrorListeners);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NitroPurchaseResult createPurchaseErrorResult(String errorCode, String message, String sku, Integer responseCode, String debugMessage) {
        return new NitroPurchaseResult(responseCode != null ? responseCode.intValue() : -1.0d, debugMessage, errorCode, message, null, sku, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0050, code lost:
    
        if (r15.equals(com.android.billingclient.api.BillingClient.ProductType.SUBS) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x003e, code lost:
    
        if (r15.equals(com.android.billingclient.api.BillingClient.FeatureType.SUBSCRIPTIONS) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0047, code lost:
    
        if (r15.equals("subscription") != false) goto L14;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final dev.hyo.openiap.ProductQueryType parseProductQueryType(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.CharSequence r15 = (java.lang.CharSequence) r15
            java.lang.CharSequence r15 = kotlin.text.StringsKt.trim(r15)
            java.lang.String r15 = r15.toString()
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "US"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r2 = r15.toLowerCase(r0)
            java.lang.String r15 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r15)
            r6 = 4
            r7 = 0
            java.lang.String r3 = "_"
            java.lang.String r4 = ""
            r5 = 0
            java.lang.String r8 = kotlin.text.StringsKt.replace$default(r2, r3, r4, r5, r6, r7)
            r12 = 4
            r13 = 0
            java.lang.String r9 = "-"
            java.lang.String r10 = ""
            r11 = 0
            java.lang.String r15 = kotlin.text.StringsKt.replace$default(r8, r9, r10, r11, r12, r13)
            int r0 = r15.hashCode()
            switch(r0) {
                case 96673: goto L56;
                case 3541555: goto L4a;
                case 341203229: goto L41;
                case 1987365622: goto L38;
                default: goto L37;
            }
        L37:
            goto L62
        L38:
            java.lang.String r0 = "subscriptions"
            boolean r15 = r15.equals(r0)
            if (r15 != 0) goto L53
            goto L62
        L41:
            java.lang.String r0 = "subscription"
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L62
            goto L53
        L4a:
            java.lang.String r0 = "subs"
            boolean r15 = r15.equals(r0)
            if (r15 != 0) goto L53
            goto L62
        L53:
            dev.hyo.openiap.ProductQueryType r15 = dev.hyo.openiap.ProductQueryType.Subs
            goto L64
        L56:
            java.lang.String r0 = "all"
            boolean r15 = r15.equals(r0)
            if (r15 != 0) goto L5f
            goto L62
        L5f:
            dev.hyo.openiap.ProductQueryType r15 = dev.hyo.openiap.ProductQueryType.All
            goto L64
        L62:
            dev.hyo.openiap.ProductQueryType r15 = dev.hyo.openiap.ProductQueryType.InApp
        L64:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.margelo.nitro.iap.HybridRnIap.parseProductQueryType(java.lang.String):dev.hyo.openiap.ProductQueryType");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dev.hyo.openiap.SubscriptionReplacementModeAndroid parseSubscriptionReplacementMode(SubscriptionReplacementModeAndroid mode) {
        switch (WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
            case 1:
                return dev.hyo.openiap.SubscriptionReplacementModeAndroid.WithTimeProration;
            case 2:
                return dev.hyo.openiap.SubscriptionReplacementModeAndroid.ChargeProratedPrice;
            case 3:
                return dev.hyo.openiap.SubscriptionReplacementModeAndroid.ChargeFullPrice;
            case 4:
                return dev.hyo.openiap.SubscriptionReplacementModeAndroid.WithoutProration;
            case 5:
                return dev.hyo.openiap.SubscriptionReplacementModeAndroid.Deferred;
            case 6:
                return dev.hyo.openiap.SubscriptionReplacementModeAndroid.KeepExisting;
            case 7:
                return dev.hyo.openiap.SubscriptionReplacementModeAndroid.UnknownReplacementMode;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ProductCommon> productsOrEmpty(FetchProductsResult fetchProductsResult) {
        if (!(fetchProductsResult instanceof FetchProductsResultProducts)) {
            if (!(fetchProductsResult instanceof FetchProductsResultSubscriptions)) {
                if (!(fetchProductsResult instanceof FetchProductsResultAll)) {
                    throw new NoWhenBranchMatchedException();
                }
                List<ProductOrSubscription> value = ((FetchProductsResultAll) fetchProductsResult).getValue();
                if (value == null) {
                    value = CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : value) {
                    if (obj instanceof ProductCommon) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
            List<ProductSubscription> value2 = ((FetchProductsResultSubscriptions) fetchProductsResult).getValue();
            if (value2 == null) {
                value2 = CollectionsKt.emptyList();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : value2) {
                if (obj2 instanceof ProductCommon) {
                    arrayList2.add(obj2);
                }
            }
            return arrayList2;
        }
        List<Product> value3 = ((FetchProductsResultProducts) fetchProductsResult).getValue();
        if (value3 == null) {
            value3 = CollectionsKt.emptyList();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : value3) {
            if (obj3 instanceof ProductCommon) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<dev.hyo.openiap.Purchase> purchasesOrEmpty(dev.hyo.openiap.RequestPurchaseResult requestPurchaseResult) {
        if (!(requestPurchaseResult instanceof RequestPurchaseResultPurchases)) {
            if (!(requestPurchaseResult instanceof RequestPurchaseResultPurchase)) {
                return CollectionsKt.emptyList();
            }
            dev.hyo.openiap.Purchase value = ((RequestPurchaseResultPurchase) requestPurchaseResult).getValue();
            List<dev.hyo.openiap.Purchase> listListOf = value != null ? CollectionsKt.listOf(value) : null;
            return listListOf == null ? CollectionsKt.emptyList() : listListOf;
        }
        List<dev.hyo.openiap.Purchase> value2 = ((RequestPurchaseResultPurchases) requestPurchaseResult).getValue();
        if (value2 == null) {
            value2 = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (dev.hyo.openiap.Purchase purchase : value2) {
            if (purchase != null) {
                arrayList.add(purchase);
            }
        }
        return arrayList;
    }

    private final String serializeSubscriptionOffers(List<ProductSubscriptionAndroidOfferDetails> offers) {
        String string = new JSONArray((Collection) ProductSerializationKt.legacySubscriptionOfferMaps(offers)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String serializeStandardizedSubscriptionOffers(List<SubscriptionOffer> offers) {
        String string = new JSONArray((Collection) ProductSerializationKt.subscriptionOfferMaps(offers)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String serializeStandardizedDiscountOffers(List<DiscountOffer> offers) {
        String string = new JSONArray((Collection) ProductSerializationKt.discountOfferMaps(offers)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:102:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:106:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:120:0x0209  */
    /* JADX WARN: Code duplicated, block: B:121:0x020c  */
    /* JADX WARN: Code duplicated, block: B:123:0x020f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0214  */
    /* JADX WARN: Code duplicated, block: B:126:0x0217  */
    /* JADX WARN: Code duplicated, block: B:127:0x021f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0221  */
    /* JADX WARN: Code duplicated, block: B:129:0x0229  */
    /* JADX WARN: Code duplicated, block: B:131:0x022c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0236  */
    /* JADX WARN: Code duplicated, block: B:136:0x0239  */
    /* JADX WARN: Code duplicated, block: B:137:0x023e  */
    /* JADX WARN: Code duplicated, block: B:140:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:141:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b1  */
    public final NitroProduct convertToNitroProduct(ProductCommon product) {
        List<ProductSubscriptionAndroidOfferDetails> listEmptyList;
        List<ProductAndroidOneTimePurchaseOfferDetail> oneTimePurchaseOfferDetailsAndroid;
        NitroOneTimePurchaseOfferDetail[] nitroOneTimePurchaseOfferDetailArr;
        Object next;
        String billingPeriod;
        Object next2;
        Double dValueOf;
        String billingPeriod2;
        Double dValueOf2;
        Object next3;
        String formattedPrice;
        Double doubleOrNull;
        String billingPeriod3;
        Long longOrNull;
        PricingPhasesAndroid pricingPhases;
        boolean z;
        String nameAndroid;
        ProductStatusAndroid productStatusAndroid;
        String rawValue;
        List<SubscriptionOffer> subscriptionOffers;
        String strSerializeStandardizedSubscriptionOffers;
        List<DiscountOffer> discountOffers;
        String strSerializeStandardizedDiscountOffers;
        Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_.Second second;
        List<SubscriptionOffer> list;
        ProductStatusAndroid productStatusAndroid2;
        ProductAndroidOneTimePurchaseOfferDetail productAndroidOneTimePurchaseOfferDetail;
        boolean z2 = product instanceof ProductSubscriptionAndroid;
        if (z2) {
            listEmptyList = ((ProductSubscriptionAndroid) product).getSubscriptionOfferDetailsAndroid();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else if (!(product instanceof ProductAndroid) || (listEmptyList = ((ProductAndroid) product).getSubscriptionOfferDetailsAndroid()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (z2) {
            oneTimePurchaseOfferDetailsAndroid = ((ProductSubscriptionAndroid) product).getOneTimePurchaseOfferDetailsAndroid();
        } else {
            oneTimePurchaseOfferDetailsAndroid = product instanceof ProductAndroid ? ((ProductAndroid) product).getOneTimePurchaseOfferDetailsAndroid() : null;
        }
        List<ProductSubscriptionAndroidOfferDetails> list2 = !listEmptyList.isEmpty() ? listEmptyList : null;
        String strSerializeSubscriptionOffers = list2 != null ? serializeSubscriptionOffers(list2) : null;
        if (oneTimePurchaseOfferDetailsAndroid != null) {
            List<ProductAndroidOneTimePurchaseOfferDetail> list3 = oneTimePurchaseOfferDetailsAndroid;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(ProductSerializationKt.toNitroOneTimePurchaseOfferDetail((ProductAndroidOneTimePurchaseOfferDetail) it.next()));
            }
            nitroOneTimePurchaseOfferDetailArr = (NitroOneTimePurchaseOfferDetail[]) arrayList.toArray(new NitroOneTimePurchaseOfferDetail[0]);
        } else {
            nitroOneTimePurchaseOfferDetailArr = null;
        }
        if (product.getType() != dev.hyo.openiap.ProductType.InApp) {
            ProductSubscriptionAndroidOfferDetails productSubscriptionAndroidOfferDetails = (ProductSubscriptionAndroidOfferDetails) CollectionsKt.firstOrNull((List) listEmptyList);
            List<PricingPhaseAndroid> pricingPhaseList = (productSubscriptionAndroidOfferDetails == null || (pricingPhases = productSubscriptionAndroidOfferDetails.getPricingPhases()) == null) ? null : pricingPhases.getPricingPhaseList();
            if (pricingPhaseList == null) {
                pricingPhaseList = CollectionsKt.emptyList();
            }
            if (!pricingPhaseList.isEmpty()) {
                List<PricingPhaseAndroid> list4 = pricingPhaseList;
                Iterator<T> it2 = list4.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((PricingPhaseAndroid) next).getRecurrenceMode() != 2);
                PricingPhaseAndroid pricingPhaseAndroid = (PricingPhaseAndroid) next;
                if (pricingPhaseAndroid == null) {
                    pricingPhaseAndroid = (PricingPhaseAndroid) CollectionsKt.last((List) pricingPhaseList);
                }
                String formattedPrice2 = pricingPhaseAndroid.getFormattedPrice();
                Double doubleOrNull2 = StringsKt.toDoubleOrNull(pricingPhaseAndroid.getPriceAmountMicros());
                billingPeriod = pricingPhaseAndroid.getBillingPeriod();
                Iterator<T> it3 = list4.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                    PricingPhaseAndroid pricingPhaseAndroid2 = (PricingPhaseAndroid) next2;
                    if (pricingPhaseAndroid2.getBillingCycleCount() > 0) {
                        Long longOrNull2 = StringsKt.toLongOrNull(pricingPhaseAndroid2.getPriceAmountMicros());
                        if ((longOrNull2 != null ? longOrNull2.longValue() : 0L) > 0) {
                            break;
                        }
                    }
                }
                PricingPhaseAndroid pricingPhaseAndroid3 = (PricingPhaseAndroid) next2;
                if (pricingPhaseAndroid3 != null) {
                    Double doubleOrNull3 = StringsKt.toDoubleOrNull(pricingPhaseAndroid3.getPriceAmountMicros());
                    dValueOf = doubleOrNull3 != null ? Double.valueOf(doubleOrNull3.doubleValue() / 1000000.0d) : null;
                    dValueOf2 = Double.valueOf(pricingPhaseAndroid3.getBillingCycleCount());
                    billingPeriod2 = pricingPhaseAndroid3.getBillingPeriod();
                } else {
                    dValueOf = null;
                    billingPeriod2 = null;
                    dValueOf2 = null;
                }
                Iterator<T> it4 = list4.iterator();
                do {
                    if (!it4.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it4.next();
                    longOrNull = StringsKt.toLongOrNull(((PricingPhaseAndroid) next3).getPriceAmountMicros());
                } while ((longOrNull != null ? longOrNull.longValue() : 0L) != 0);
                PricingPhaseAndroid pricingPhaseAndroid4 = (PricingPhaseAndroid) next3;
                if (pricingPhaseAndroid4 != null) {
                    formattedPrice = formattedPrice2;
                    doubleOrNull = doubleOrNull2;
                    billingPeriod3 = pricingPhaseAndroid4.getBillingPeriod();
                } else {
                    formattedPrice = formattedPrice2;
                    doubleOrNull = doubleOrNull2;
                    billingPeriod3 = null;
                }
            }
            z = product instanceof ProductAndroid;
            if (z) {
                nameAndroid = ((ProductAndroid) product).getNameAndroid();
            } else if (z2) {
                nameAndroid = ((ProductSubscriptionAndroid) product).getNameAndroid();
            } else {
                nameAndroid = null;
            }
            if (z) {
                productStatusAndroid2 = ((ProductAndroid) product).getProductStatusAndroid();
                if (productStatusAndroid2 != null) {
                    rawValue = productStatusAndroid2.getRawValue();
                } else {
                    rawValue = null;
                }
            } else if (z2) {
                rawValue = null;
            } else {
                rawValue = null;
            }
            if (z2) {
                subscriptionOffers = ((ProductSubscriptionAndroid) product).getSubscriptionOffers();
            } else if (z) {
                subscriptionOffers = ((ProductAndroid) product).getSubscriptionOffers();
            } else {
                subscriptionOffers = null;
            }
            if (subscriptionOffers == null) {
                strSerializeStandardizedSubscriptionOffers = null;
            } else {
                if (subscriptionOffers.isEmpty()) {
                    list = null;
                } else {
                    list = subscriptionOffers;
                }
                if (list != null) {
                    strSerializeStandardizedSubscriptionOffers = serializeStandardizedSubscriptionOffers(list);
                } else {
                    strSerializeStandardizedSubscriptionOffers = null;
                }
            }
            if (z2) {
                discountOffers = ((ProductSubscriptionAndroid) product).getDiscountOffers();
            } else if (z) {
                discountOffers = ((ProductAndroid) product).getDiscountOffers();
            } else {
                discountOffers = null;
            }
            if (discountOffers == null) {
                strSerializeStandardizedDiscountOffers = null;
            } else {
                if (discountOffers.isEmpty()) {
                    discountOffers = null;
                }
                if (discountOffers != null) {
                    strSerializeStandardizedDiscountOffers = serializeStandardizedDiscountOffers(discountOffers);
                } else {
                    strSerializeStandardizedDiscountOffers = null;
                }
            }
            String id = product.getId();
            String title = product.getTitle();
            String description = product.getDescription();
            Variant_NullType_String variant_NullType_StringNitroDebugDescription = ProductSerializationKt.nitroDebugDescription(product);
            String rawValue2 = product.getType().getRawValue();
            Variant_NullType_String variant_NullType_StringWrapVariant = wrapVariant(product.getDisplayName());
            String displayPrice = product.getDisplayPrice();
            String currency = product.getCurrency();
            Variant_NullType_Double variant_NullType_DoubleWrapVariant = wrapVariant(product.getPrice());
            IapPlatform iapPlatform = IapPlatform.ANDROID;
            PaymentModeIOS paymentModeIOS = PaymentModeIOS.EMPTY;
            Variant_NullType_String variant_NullType_StringWrapVariant2 = wrapVariant(strSerializeStandardizedSubscriptionOffers);
            Variant_NullType_String variant_NullType_StringWrapVariant3 = wrapVariant(strSerializeStandardizedDiscountOffers);
            Variant_NullType_String variant_NullType_StringWrapVariant4 = wrapVariant(nameAndroid);
            Variant_NullType_String variant_NullType_StringWrapVariant5 = wrapVariant(formattedPrice);
            Variant_NullType_Double variant_NullType_DoubleWrapVariant2 = wrapVariant(doubleOrNull);
            Variant_NullType_Double variant_NullType_DoubleWrapVariant3 = wrapVariant(dValueOf);
            Variant_NullType_Double variant_NullType_DoubleWrapVariant4 = wrapVariant(dValueOf2);
            Variant_NullType_String variant_NullType_StringWrapVariant6 = wrapVariant(billingPeriod2);
            Variant_NullType_String variant_NullType_StringWrapVariant7 = wrapVariant(billingPeriod);
            Variant_NullType_String variant_NullType_StringWrapVariant8 = wrapVariant(billingPeriod3);
            Variant_NullType_String variant_NullType_StringWrapVariant9 = wrapVariant(strSerializeSubscriptionOffers);
            if (nitroOneTimePurchaseOfferDetailArr != null) {
                second = new Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_.Second(nitroOneTimePurchaseOfferDetailArr);
            } else {
                second = null;
            }
            return new NitroProduct(id, title, description, variant_NullType_StringNitroDebugDescription, rawValue2, variant_NullType_StringWrapVariant, displayPrice, currency, variant_NullType_DoubleWrapVariant, iapPlatform, null, null, null, null, null, null, null, null, null, paymentModeIOS, null, null, null, null, variant_NullType_StringWrapVariant2, variant_NullType_StringWrapVariant3, variant_NullType_StringWrapVariant4, variant_NullType_StringWrapVariant5, variant_NullType_DoubleWrapVariant2, variant_NullType_DoubleWrapVariant4, variant_NullType_StringWrapVariant6, variant_NullType_DoubleWrapVariant3, variant_NullType_StringWrapVariant7, variant_NullType_StringWrapVariant8, variant_NullType_StringWrapVariant9, second, wrapVariant(rawValue));
        }
        if (oneTimePurchaseOfferDetailsAndroid != null && (productAndroidOneTimePurchaseOfferDetail = (ProductAndroidOneTimePurchaseOfferDetail) CollectionsKt.firstOrNull((List) oneTimePurchaseOfferDetailsAndroid)) != null) {
            formattedPrice = productAndroidOneTimePurchaseOfferDetail.getFormattedPrice();
            doubleOrNull = StringsKt.toDoubleOrNull(productAndroidOneTimePurchaseOfferDetail.getPriceAmountMicros());
        }
        billingPeriod3 = null;
        billingPeriod = null;
        dValueOf = null;
        billingPeriod2 = null;
        dValueOf2 = null;
        z = product instanceof ProductAndroid;
        if (z) {
            nameAndroid = ((ProductAndroid) product).getNameAndroid();
        } else if (z2) {
            nameAndroid = ((ProductSubscriptionAndroid) product).getNameAndroid();
        } else {
            nameAndroid = null;
        }
        if (z) {
            productStatusAndroid2 = ((ProductAndroid) product).getProductStatusAndroid();
            if (productStatusAndroid2 != null) {
                rawValue = productStatusAndroid2.getRawValue();
            } else {
                rawValue = null;
            }
        } else if (z2 || (productStatusAndroid = ((ProductSubscriptionAndroid) product).getProductStatusAndroid()) == null) {
            rawValue = null;
        } else {
            rawValue = productStatusAndroid.getRawValue();
        }
        if (z2) {
            subscriptionOffers = ((ProductSubscriptionAndroid) product).getSubscriptionOffers();
        } else if (z) {
            subscriptionOffers = ((ProductAndroid) product).getSubscriptionOffers();
        } else {
            subscriptionOffers = null;
        }
        if (subscriptionOffers == null) {
            strSerializeStandardizedSubscriptionOffers = null;
        } else {
            if (subscriptionOffers.isEmpty()) {
                list = subscriptionOffers;
            } else {
                list = null;
            }
            if (list != null) {
                strSerializeStandardizedSubscriptionOffers = serializeStandardizedSubscriptionOffers(list);
            } else {
                strSerializeStandardizedSubscriptionOffers = null;
            }
        }
        if (z2) {
            discountOffers = ((ProductSubscriptionAndroid) product).getDiscountOffers();
        } else if (z) {
            discountOffers = ((ProductAndroid) product).getDiscountOffers();
        } else {
            discountOffers = null;
        }
        if (discountOffers == null) {
            strSerializeStandardizedDiscountOffers = null;
        } else {
            if (discountOffers.isEmpty()) {
                discountOffers = null;
            }
            if (discountOffers != null) {
                strSerializeStandardizedDiscountOffers = serializeStandardizedDiscountOffers(discountOffers);
            } else {
                strSerializeStandardizedDiscountOffers = null;
            }
        }
        String id2 = product.getId();
        String title2 = product.getTitle();
        String description2 = product.getDescription();
        Variant_NullType_String variant_NullType_StringNitroDebugDescription2 = ProductSerializationKt.nitroDebugDescription(product);
        String rawValue3 = product.getType().getRawValue();
        Variant_NullType_String variant_NullType_StringWrapVariant10 = wrapVariant(product.getDisplayName());
        String displayPrice2 = product.getDisplayPrice();
        String currency2 = product.getCurrency();
        Variant_NullType_Double variant_NullType_DoubleWrapVariant5 = wrapVariant(product.getPrice());
        IapPlatform iapPlatform2 = IapPlatform.ANDROID;
        PaymentModeIOS paymentModeIOS2 = PaymentModeIOS.EMPTY;
        Variant_NullType_String variant_NullType_StringWrapVariant11 = wrapVariant(strSerializeStandardizedSubscriptionOffers);
        Variant_NullType_String variant_NullType_StringWrapVariant12 = wrapVariant(strSerializeStandardizedDiscountOffers);
        Variant_NullType_String variant_NullType_StringWrapVariant13 = wrapVariant(nameAndroid);
        Variant_NullType_String variant_NullType_StringWrapVariant14 = wrapVariant(formattedPrice);
        Variant_NullType_Double variant_NullType_DoubleWrapVariant6 = wrapVariant(doubleOrNull);
        Variant_NullType_Double variant_NullType_DoubleWrapVariant7 = wrapVariant(dValueOf);
        Variant_NullType_Double variant_NullType_DoubleWrapVariant8 = wrapVariant(dValueOf2);
        Variant_NullType_String variant_NullType_StringWrapVariant15 = wrapVariant(billingPeriod2);
        Variant_NullType_String variant_NullType_StringWrapVariant16 = wrapVariant(billingPeriod);
        Variant_NullType_String variant_NullType_StringWrapVariant17 = wrapVariant(billingPeriod3);
        Variant_NullType_String variant_NullType_StringWrapVariant18 = wrapVariant(strSerializeSubscriptionOffers);
        if (nitroOneTimePurchaseOfferDetailArr != null) {
            second = new Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_.Second(nitroOneTimePurchaseOfferDetailArr);
        } else {
            second = null;
        }
        return new NitroProduct(id2, title2, description2, variant_NullType_StringNitroDebugDescription2, rawValue3, variant_NullType_StringWrapVariant10, displayPrice2, currency2, variant_NullType_DoubleWrapVariant5, iapPlatform2, null, null, null, null, null, null, null, null, null, paymentModeIOS2, null, null, null, null, variant_NullType_StringWrapVariant11, variant_NullType_StringWrapVariant12, variant_NullType_StringWrapVariant13, variant_NullType_StringWrapVariant14, variant_NullType_DoubleWrapVariant6, variant_NullType_DoubleWrapVariant8, variant_NullType_StringWrapVariant15, variant_NullType_DoubleWrapVariant7, variant_NullType_StringWrapVariant16, variant_NullType_StringWrapVariant17, variant_NullType_StringWrapVariant18, second, wrapVariant(rawValue));
        doubleOrNull = null;
        formattedPrice = null;
        billingPeriod3 = null;
        billingPeriod = null;
        dValueOf = null;
        billingPeriod2 = null;
        dValueOf2 = null;
        z = product instanceof ProductAndroid;
        if (z) {
            nameAndroid = ((ProductAndroid) product).getNameAndroid();
        } else if (z2) {
            nameAndroid = ((ProductSubscriptionAndroid) product).getNameAndroid();
        } else {
            nameAndroid = null;
        }
        if (z) {
            productStatusAndroid2 = ((ProductAndroid) product).getProductStatusAndroid();
            if (productStatusAndroid2 != null) {
                rawValue = productStatusAndroid2.getRawValue();
            } else {
                rawValue = null;
            }
        } else if (z2) {
            rawValue = null;
        } else {
            rawValue = null;
        }
        if (z2) {
            subscriptionOffers = ((ProductSubscriptionAndroid) product).getSubscriptionOffers();
        } else if (z) {
            subscriptionOffers = ((ProductAndroid) product).getSubscriptionOffers();
        } else {
            subscriptionOffers = null;
        }
        if (subscriptionOffers == null) {
            strSerializeStandardizedSubscriptionOffers = null;
        } else {
            if (subscriptionOffers.isEmpty()) {
                list = subscriptionOffers;
            } else {
                list = null;
            }
            if (list != null) {
                strSerializeStandardizedSubscriptionOffers = serializeStandardizedSubscriptionOffers(list);
            } else {
                strSerializeStandardizedSubscriptionOffers = null;
            }
        }
        if (z2) {
            discountOffers = ((ProductSubscriptionAndroid) product).getDiscountOffers();
        } else if (z) {
            discountOffers = ((ProductAndroid) product).getDiscountOffers();
        } else {
            discountOffers = null;
        }
        if (discountOffers == null) {
            strSerializeStandardizedDiscountOffers = null;
        } else {
            if (discountOffers.isEmpty()) {
                discountOffers = null;
            }
            if (discountOffers != null) {
                strSerializeStandardizedDiscountOffers = serializeStandardizedDiscountOffers(discountOffers);
            } else {
                strSerializeStandardizedDiscountOffers = null;
            }
        }
        String id3 = product.getId();
        String title3 = product.getTitle();
        String description3 = product.getDescription();
        Variant_NullType_String variant_NullType_StringNitroDebugDescription3 = ProductSerializationKt.nitroDebugDescription(product);
        String rawValue4 = product.getType().getRawValue();
        Variant_NullType_String variant_NullType_StringWrapVariant19 = wrapVariant(product.getDisplayName());
        String displayPrice3 = product.getDisplayPrice();
        String currency3 = product.getCurrency();
        Variant_NullType_Double variant_NullType_DoubleWrapVariant9 = wrapVariant(product.getPrice());
        IapPlatform iapPlatform3 = IapPlatform.ANDROID;
        PaymentModeIOS paymentModeIOS3 = PaymentModeIOS.EMPTY;
        Variant_NullType_String variant_NullType_StringWrapVariant110 = wrapVariant(strSerializeStandardizedSubscriptionOffers);
        Variant_NullType_String variant_NullType_StringWrapVariant111 = wrapVariant(strSerializeStandardizedDiscountOffers);
        Variant_NullType_String variant_NullType_StringWrapVariant112 = wrapVariant(nameAndroid);
        Variant_NullType_String variant_NullType_StringWrapVariant113 = wrapVariant(formattedPrice);
        Variant_NullType_Double variant_NullType_DoubleWrapVariant10 = wrapVariant(doubleOrNull);
        Variant_NullType_Double variant_NullType_DoubleWrapVariant11 = wrapVariant(dValueOf);
        Variant_NullType_Double variant_NullType_DoubleWrapVariant12 = wrapVariant(dValueOf2);
        Variant_NullType_String variant_NullType_StringWrapVariant114 = wrapVariant(billingPeriod2);
        Variant_NullType_String variant_NullType_StringWrapVariant115 = wrapVariant(billingPeriod);
        Variant_NullType_String variant_NullType_StringWrapVariant116 = wrapVariant(billingPeriod3);
        Variant_NullType_String variant_NullType_StringWrapVariant117 = wrapVariant(strSerializeSubscriptionOffers);
        if (nitroOneTimePurchaseOfferDetailArr != null) {
            second = new Variant_NullType_Array_NitroOneTimePurchaseOfferDetail_.Second(nitroOneTimePurchaseOfferDetailArr);
        } else {
            second = null;
        }
        return new NitroProduct(id3, title3, description3, variant_NullType_StringNitroDebugDescription3, rawValue4, variant_NullType_StringWrapVariant19, displayPrice3, currency3, variant_NullType_DoubleWrapVariant9, iapPlatform3, null, null, null, null, null, null, null, null, null, paymentModeIOS3, null, null, null, null, variant_NullType_StringWrapVariant110, variant_NullType_StringWrapVariant111, variant_NullType_StringWrapVariant112, variant_NullType_StringWrapVariant113, variant_NullType_DoubleWrapVariant10, variant_NullType_DoubleWrapVariant12, variant_NullType_StringWrapVariant114, variant_NullType_DoubleWrapVariant11, variant_NullType_StringWrapVariant115, variant_NullType_StringWrapVariant116, variant_NullType_StringWrapVariant117, second, wrapVariant(rawValue));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NitroPurchase convertToNitroPurchase(dev.hyo.openiap.Purchase purchase) {
        double d;
        dev.hyo.openiap.PurchaseAndroid purchaseAndroid = purchase instanceof dev.hyo.openiap.PurchaseAndroid ? (dev.hyo.openiap.PurchaseAndroid) purchase : null;
        int i = WhenMappings.$EnumSwitchMapping$1[purchase.getPurchaseState().ordinal()];
        if (i != 1) {
            d = i != 2 ? 0.0d : 2.0d;
        } else {
            d = 1.0d;
        }
        return new NitroPurchase(purchase.getId(), wrapVariant(purchaseAndroid != null ? purchaseAndroid.getTransactionId() : null), purchase.getProductId(), purchase.getTransactionDate(), wrapVariant(purchase.getPurchaseToken()), wrapVariant(purchase.getCurrentPlanId()), wrapVariant(purchase.getIds()), IapPlatform.ANDROID, mapIapStore(purchase.getStore()), purchase.getQuantity(), mapPurchaseState(purchase.getPurchaseState()), purchase.isAutoRenewing(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, wrapVariant(purchaseAndroid != null ? purchaseAndroid.getPurchaseToken() : null), wrapVariant(purchaseAndroid != null ? purchaseAndroid.getDataAndroid() : null), wrapVariant(purchaseAndroid != null ? purchaseAndroid.getSignatureAndroid() : null), wrapVariant(purchaseAndroid != null ? purchaseAndroid.getAutoRenewingAndroid() : null), wrapVariant(Double.valueOf(d)), wrapVariant(purchaseAndroid != null ? purchaseAndroid.isAcknowledgedAndroid() : null), wrapVariant(purchaseAndroid != null ? purchaseAndroid.getPackageNameAndroid() : null), wrapVariant(purchaseAndroid != null ? purchaseAndroid.getObfuscatedAccountIdAndroid() : null), wrapVariant(purchaseAndroid != null ? purchaseAndroid.getObfuscatedProfileIdAndroid() : null), wrapVariant(purchaseAndroid != null ? purchaseAndroid.getDeveloperPayloadAndroid() : null), wrapVariant(purchaseAndroid != null ? purchaseAndroid.isSuspendedAndroid() : null), wrapVariant(purchaseAndroid != null ? purchaseAndroid.getPendingPurchaseUpdateAndroid() : null));
    }

    private final PurchaseState mapPurchaseState(dev.hyo.openiap.PurchaseState state) {
        int i = WhenMappings.$EnumSwitchMapping$1[state.ordinal()];
        if (i == 1) {
            return PurchaseState.PURCHASED;
        }
        if (i == 2) {
            return PurchaseState.PENDING;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return PurchaseState.UNKNOWN;
    }

    private final IapStore mapIapStore(dev.hyo.openiap.IapStore store) {
        int i = WhenMappings.$EnumSwitchMapping$2[store.ordinal()];
        if (i == 1) {
            return IapStore.APPLE;
        }
        if (i == 2) {
            return IapStore.GOOGLE;
        }
        if (i == 3) {
            return IapStore.HORIZON;
        }
        if (i == 4) {
            return IapStore.AMAZON;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return IapStore.UNKNOWN;
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getStorefrontIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getStorefrontIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02081 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        int label;

        C02081(Continuation<? super C02081> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02081(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C02081) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<String> getStorefrontIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02081(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getAppTransactionIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_NullType_String;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getAppTransactionIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01991 extends SuspendLambda implements Function1<Continuation<? super Variant_NullType_String>, Object> {
        int label;

        C01991(Continuation<? super C01991> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C01991(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_NullType_String> continuation) {
            return ((C01991) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_NullType_String> getAppTransactionIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01991(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$deepLinkToSubscriptionsAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$deepLinkToSubscriptionsAndroid$1", f = "HybridRnIap.kt", i = {1, 1}, l = {1400, 1404}, m = "invokeSuspend", n = {"it", "$i$a$-let-HybridRnIap$deepLinkToSubscriptionsAndroid$1$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class C01921 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ NitroDeepLinkOptionsAndroid $options;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01921(NitroDeepLinkOptionsAndroid nitroDeepLinkOptionsAndroid, Continuation<? super C01921> continuation) {
            super(1, continuation);
            this.$options = nitroDeepLinkOptionsAndroid;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C01921(this.$options, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C01921) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (HybridRnIap.this.ensureConnection(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    RnIapLog.INSTANCE.result("deepLinkToSubscriptionsAndroid", Boxing.boxBoolean(true));
                    return Unit.INSTANCE;
                }
                DeepLinkOptions deepLinkOptions = new DeepLinkOptions(HybridRnIap.this.unwrapString(this.$options.getPackageNameAndroid()), HybridRnIap.this.unwrapString(this.$options.getSkuAndroid()));
                Function2<DeepLinkOptions, Continuation<? super Unit>, Object> deepLinkToSubscriptions = HybridRnIap.this.getOpenIap().getDeepLinkToSubscriptions();
                this.L$0 = SpillingKt.nullOutSpilledVariable(deepLinkOptions);
                this.I$0 = 0;
                this.label = 2;
                if (deepLinkToSubscriptions.invoke(deepLinkOptions, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                RnIapLog.INSTANCE.result("deepLinkToSubscriptionsAndroid", Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            } catch (Exception e) {
                RnIapLog.INSTANCE.failure("deepLinkToSubscriptionsAndroid", e);
                throw e;
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Unit> deepLinkToSubscriptionsAndroid(NitroDeepLinkOptionsAndroid options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01921(options, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getPromotedProductIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_NullType_NitroProduct;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getPromotedProductIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02041 extends SuspendLambda implements Function1<Continuation<? super Variant_NullType_NitroProduct>, Object> {
        int label;

        C02041(Continuation<? super C02041> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02041(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_NullType_NitroProduct> continuation) {
            return ((C02041) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Variant_NullType_NitroProduct.First(NullType.NULL);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_NullType_NitroProduct> getPromotedProductIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02041(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$requestPromotedProductIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_NullType_NitroProduct;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$requestPromotedProductIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02221 extends SuspendLambda implements Function1<Continuation<? super Variant_NullType_NitroProduct>, Object> {
        int label;

        C02221(Continuation<? super C02221> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02221(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_NullType_NitroProduct> continuation) {
            return ((C02221) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Variant_NullType_NitroProduct.First(NullType.NULL);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_NullType_NitroProduct> requestPromotedProductIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02221(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$buyPromotedProductIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$buyPromotedProductIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01851 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C01851(Continuation<? super C01851> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C01851(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C01851) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(false);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> buyPromotedProductIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01851(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$presentCodeRedemptionSheetIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$presentCodeRedemptionSheetIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02191 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C02191(Continuation<? super C02191> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02191(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C02191) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(false);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> presentCodeRedemptionSheetIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02191(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$clearTransactionIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$clearTransactionIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01881 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        C01881(Continuation<? super C01881> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C01881(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C01881) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Unit> clearTransactionIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01881(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$beginRefundRequestIOS$1, reason: invalid class name */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_NullType_String;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$beginRefundRequestIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Variant_NullType_String>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_NullType_String> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Variant_NullType_String.First(NullType.NULL);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_NullType_String> beginRefundRequestIOS(String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new AnonymousClass1(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$showManageSubscriptionsIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/margelo/nitro/iap/NitroPurchase;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$showManageSubscriptionsIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02291 extends SuspendLambda implements Function1<Continuation<? super NitroPurchase[]>, Object> {
        int label;

        C02291(Continuation<? super C02291> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02291(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroPurchase[]> continuation) {
            return ((C02291) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new NitroPurchase[0];
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroPurchase[]> showManageSubscriptionsIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02291(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$deepLinkToSubscriptionsIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$deepLinkToSubscriptionsIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01931 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C01931(Continuation<? super C01931> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C01931(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C01931) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(false);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> deepLinkToSubscriptionsIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01931(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$validateReceipt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_NitroReceiptValidationResultIOS_NitroReceiptValidationResultAndroid;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$validateReceipt$1", f = "HybridRnIap.kt", i = {0, 0, 0, 0}, l = {1513}, m = "invokeSuspend", n = {"nitroGoogleOptions", "validations", "googleOptions", "props"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C02321 extends SuspendLambda implements Function1<Continuation<? super Variant_NitroReceiptValidationResultIOS_NitroReceiptValidationResultAndroid>, Object> {
        final /* synthetic */ NitroReceiptValidationParams $params;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02321(NitroReceiptValidationParams nitroReceiptValidationParams, HybridRnIap hybridRnIap, Continuation<? super C02321> continuation) {
            super(1, continuation);
            this.$params = nitroReceiptValidationParams;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02321(this.$params, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_NitroReceiptValidationResultIOS_NitroReceiptValidationResultAndroid> continuation) {
            return ((C02321) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            NitroReceiptValidationGoogleOptions value;
            Object objInvoke;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Variant_NullType_NitroReceiptValidationGoogleOptions google = this.$params.getGoogle();
                    Variant_NullType_NitroReceiptValidationGoogleOptions.Second second = google instanceof Variant_NullType_NitroReceiptValidationGoogleOptions.Second ? (Variant_NullType_NitroReceiptValidationGoogleOptions.Second) google : null;
                    if (second == null || (value = second.getValue()) == null) {
                        throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, new OpenIapError.DeveloperError(null, 1, null), null, "Missing required parameter: google options", null, 10, null), null, 2, null);
                    }
                    Map mapMapOf = MapsKt.mapOf(TuplesKt.to("google.sku", value.getSku()), TuplesKt.to("google.accessToken", value.getAccessToken()), TuplesKt.to("google.packageName", value.getPackageName()), TuplesKt.to("google.purchaseToken", value.getPurchaseToken()));
                    for (Map.Entry entry : mapMapOf.entrySet()) {
                        String str = (String) entry.getKey();
                        if (((String) entry.getValue()).length() == 0) {
                            throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, new OpenIapError.DeveloperError(null, 1, null), null, "Missing or empty required parameter: " + str, null, 10, null), null, 2, null);
                        }
                    }
                    RnIapLog.INSTANCE.payload("validateReceipt", MapsKt.mapOf(TuplesKt.to("sku", value.getSku()), TuplesKt.to("packageName", value.getPackageName()), TuplesKt.to("isSub", this.this$0.unwrapBool(value.isSub()))));
                    VerifyPurchaseGoogleOptions verifyPurchaseGoogleOptions = new VerifyPurchaseGoogleOptions(value.getAccessToken(), this.this$0.unwrapBool(value.isSub()), value.getPackageName(), value.getPurchaseToken(), value.getSku());
                    VerifyPurchaseProps verifyPurchaseProps = new VerifyPurchaseProps(null, verifyPurchaseGoogleOptions, null, 5, null);
                    Function2<VerifyPurchaseProps, Continuation<? super VerifyPurchaseResult>, Object> verifyPurchase = this.this$0.getOpenIap().getVerifyPurchase();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(mapMapOf);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(verifyPurchaseGoogleOptions);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(verifyPurchaseProps);
                    this.label = 1;
                    objInvoke = verifyPurchase.invoke(verifyPurchaseProps, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objInvoke = obj;
                }
                VerifyPurchaseResult verifyPurchaseResult = (VerifyPurchaseResult) objInvoke;
                VerifyPurchaseResultAndroid verifyPurchaseResultAndroid = verifyPurchaseResult instanceof VerifyPurchaseResultAndroid ? (VerifyPurchaseResultAndroid) verifyPurchaseResult : null;
                if (verifyPurchaseResultAndroid == null) {
                    throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, OpenIapError.InvalidPurchaseVerification.INSTANCE, null, "Unexpected result type from verifyPurchase", null, 10, null), null, 2, null);
                }
                RnIapLog.INSTANCE.result("validateReceipt", MapsKt.mapOf(TuplesKt.to("productId", verifyPurchaseResultAndroid.getProductId()), TuplesKt.to("testTransaction", Boxing.boxBoolean(verifyPurchaseResultAndroid.getTestTransaction()))));
                return new Variant_NitroReceiptValidationResultIOS_NitroReceiptValidationResultAndroid.Second(new NitroReceiptValidationResultAndroid(verifyPurchaseResultAndroid.getAutoRenewing(), verifyPurchaseResultAndroid.getBetaProduct(), this.this$0.wrapVariant(verifyPurchaseResultAndroid.getCancelDate()), this.this$0.wrapVariant(verifyPurchaseResultAndroid.getCancelReason()), this.this$0.wrapVariant(verifyPurchaseResultAndroid.getDeferredDate()), this.this$0.wrapVariant(verifyPurchaseResultAndroid.getDeferredSku()), verifyPurchaseResultAndroid.getFreeTrialEndDate(), verifyPurchaseResultAndroid.getGracePeriodEndDate(), verifyPurchaseResultAndroid.getParentProductId(), verifyPurchaseResultAndroid.getProductId(), verifyPurchaseResultAndroid.getProductType(), verifyPurchaseResultAndroid.getPurchaseDate(), verifyPurchaseResultAndroid.getQuantity(), verifyPurchaseResultAndroid.getReceiptId(), verifyPurchaseResultAndroid.getRenewalDate(), verifyPurchaseResultAndroid.getTerm(), verifyPurchaseResultAndroid.getTermSku(), verifyPurchaseResultAndroid.getTestTransaction()));
            } catch (OpenIapException e) {
                RnIapLog.INSTANCE.failure("validateReceipt", e);
                throw e;
            } catch (Exception e2) {
                RnIapLog.INSTANCE.failure("validateReceipt", e2);
                String message = e2.getMessage();
                throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, OpenIapError.InvalidPurchaseVerification.INSTANCE, null, message, "Receipt validation failed: " + (message == null ? "unknown reason" : message), 2, null), null, 2, null);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_NitroReceiptValidationResultIOS_NitroReceiptValidationResultAndroid> validateReceipt(NitroReceiptValidationParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02321(params, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$verifyPurchaseWithProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithProviderResult;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$verifyPurchaseWithProvider$1", f = "HybridRnIap.kt", i = {0, 0, 0}, l = {1605}, m = "invokeSuspend", n = {"providerString", "propsMap", "props"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class C02331 extends SuspendLambda implements Function1<Continuation<? super NitroVerifyPurchaseWithProviderResult>, Object> {
        final /* synthetic */ NitroVerifyPurchaseWithProviderProps $params;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02331(NitroVerifyPurchaseWithProviderProps nitroVerifyPurchaseWithProviderProps, HybridRnIap hybridRnIap, Continuation<? super C02331> continuation) {
            super(1, continuation);
            this.$params = nitroVerifyPurchaseWithProviderProps;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02331(this.$params, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroVerifyPurchaseWithProviderResult> continuation) {
            return ((C02331) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Object objInvoke;
            NitroVerifyPurchaseWithIapkitProps value;
            NitroVerifyPurchaseWithIapkitAppleProps value2;
            NitroVerifyPurchaseWithIapkitAmazonProps value3;
            NitroVerifyPurchaseWithIapkitGoogleProps value4;
            NitroVerifyPurchaseWithIapkitResult nitroVerifyPurchaseWithIapkitResult;
            NitroVerifyPurchaseWithProviderError[] nitroVerifyPurchaseWithProviderErrorArr;
            NitroIapkitProductClientPayload nitroIapkitProductClientPayload;
            IapkitClientPayloadFormat iapkitClientPayloadFormat;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String strName = this.$params.getProvider().name();
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = strName.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    RnIapLog.INSTANCE.payload("verifyPurchaseWithProvider", MapsKt.mapOf(TuplesKt.to("provider", lowerCase)));
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("provider", lowerCase));
                    Variant_NullType_NitroVerifyPurchaseWithIapkitProps iapkit = this.$params.getIapkit();
                    Variant_NullType_NitroVerifyPurchaseWithIapkitProps.Second second = iapkit instanceof Variant_NullType_NitroVerifyPurchaseWithIapkitProps.Second ? (Variant_NullType_NitroVerifyPurchaseWithIapkitProps.Second) iapkit : null;
                    if (second != null && (value = second.getValue()) != null) {
                        HybridRnIap hybridRnIap = this.this$0;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String strUnwrapString = hybridRnIap.unwrapString(value.getApiKey());
                        if (strUnwrapString == null) {
                            strUnwrapString = hybridRnIap.getIapkitApiKeyFromManifest();
                        }
                        if (strUnwrapString != null) {
                            linkedHashMap.put("apiKey", strUnwrapString);
                        }
                        String strUnwrapString2 = hybridRnIap.unwrapString(value.getBaseUrl());
                        if (strUnwrapString2 != null) {
                            linkedHashMap.put("baseUrl", strUnwrapString2);
                        }
                        Boolean boolUnwrapBool = hybridRnIap.unwrapBool(value.getIncludeClientPayload());
                        if (boolUnwrapBool != null) {
                            linkedHashMap.put("includeClientPayload", Boxing.boxBoolean(boolUnwrapBool.booleanValue()));
                        }
                        Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps google = value.getGoogle();
                        Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps.Second second2 = google instanceof Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps.Second ? (Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps.Second) google : null;
                        if (second2 != null && (value4 = second2.getValue()) != null) {
                            linkedHashMap.put("google", MapsKt.mapOf(TuplesKt.to("purchaseToken", value4.getPurchaseToken())));
                        }
                        Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps amazon = value.getAmazon();
                        Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps.Second second3 = amazon instanceof Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps.Second ? (Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps.Second) amazon : null;
                        if (second3 != null && (value3 = second3.getValue()) != null) {
                            Map mapMutableMapOf2 = MapsKt.mutableMapOf(TuplesKt.to("receiptId", value3.getReceiptId()));
                            String strUnwrapString3 = hybridRnIap.unwrapString(value3.getUserId());
                            if (strUnwrapString3 != null) {
                                mapMutableMapOf2.put("userId", strUnwrapString3);
                            }
                            Boolean boolUnwrapBool2 = hybridRnIap.unwrapBool(value3.getSandbox());
                            if (boolUnwrapBool2 != null) {
                                mapMutableMapOf2.put("sandbox", Boxing.boxBoolean(boolUnwrapBool2.booleanValue()));
                            }
                            linkedHashMap.put("amazon", mapMutableMapOf2);
                        }
                        Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps apple = value.getApple();
                        Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps.Second second4 = apple instanceof Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps.Second ? (Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps.Second) apple : null;
                        if (second4 != null && (value2 = second4.getValue()) != null) {
                            linkedHashMap.put("apple", MapsKt.mapOf(TuplesKt.to("jws", value2.getJws())));
                        }
                        mapMutableMapOf.put("iapkit", linkedHashMap);
                    }
                    VerifyPurchaseWithProviderProps verifyPurchaseWithProviderPropsFromJson = VerifyPurchaseWithProviderProps.INSTANCE.fromJson(mapMutableMapOf);
                    if (verifyPurchaseWithProviderPropsFromJson != null) {
                        Function2<VerifyPurchaseWithProviderProps, Continuation<? super VerifyPurchaseWithProviderResult>, Object> verifyPurchaseWithProvider = this.this$0.getOpenIap().getVerifyPurchaseWithProvider();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(lowerCase);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(mapMutableMapOf);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(verifyPurchaseWithProviderPropsFromJson);
                        this.label = 1;
                        objInvoke = verifyPurchaseWithProvider.invoke(verifyPurchaseWithProviderPropsFromJson, this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new Exception("Failed to parse VerifyPurchaseWithProviderProps");
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objInvoke = obj;
                }
                VerifyPurchaseWithProviderResult verifyPurchaseWithProviderResult = (VerifyPurchaseWithProviderResult) objInvoke;
                RnIapLog rnIapLog = RnIapLog.INSTANCE;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("provider", verifyPurchaseWithProviderResult.getProvider());
                pairArr[1] = TuplesKt.to("hasIapkit", Boxing.boxBoolean(verifyPurchaseWithProviderResult.getIapkit() != null));
                rnIapLog.result("verifyPurchaseWithProvider", MapsKt.mapOf(pairArr));
                RequestVerifyPurchaseWithIapkitResult iapkit2 = verifyPurchaseWithProviderResult.getIapkit();
                if (iapkit2 != null) {
                    HybridRnIap hybridRnIap2 = this.this$0;
                    IapkitProductClientPayload clientPayload = iapkit2.getClientPayload();
                    if (clientPayload != null) {
                        String body = clientPayload.getBody();
                        String rawValue = clientPayload.getFormat().getRawValue();
                        if (Intrinsics.areEqual(rawValue, "toml")) {
                            iapkitClientPayloadFormat = IapkitClientPayloadFormat.TOML;
                        } else {
                            iapkitClientPayloadFormat = Intrinsics.areEqual(rawValue, "json") ? IapkitClientPayloadFormat.JSON : IapkitClientPayloadFormat.TEXT;
                        }
                        nitroIapkitProductClientPayload = new NitroIapkitProductClientPayload(body, iapkitClientPayloadFormat, clientPayload.getUpdatedAt(), clientPayload.getVersion());
                    } else {
                        nitroIapkitProductClientPayload = null;
                    }
                    Variant_NullType_NitroIapkitProductClientPayload.Second second5 = nitroIapkitProductClientPayload != null ? new Variant_NullType_NitroIapkitProductClientPayload.Second(nitroIapkitProductClientPayload) : null;
                    boolean zIsValid = iapkit2.isValid();
                    String productId = iapkit2.getProductId();
                    nitroVerifyPurchaseWithIapkitResult = new NitroVerifyPurchaseWithIapkitResult(second5, zIsValid, productId != null ? new Variant_NullType_String.Second(productId) : null, hybridRnIap2.mapIapkitPurchaseState(iapkit2.getState().getRawValue()), hybridRnIap2.mapIapkitStore(iapkit2.getStore().getRawValue()));
                } else {
                    nitroVerifyPurchaseWithIapkitResult = null;
                }
                List<VerifyPurchaseWithProviderError> errors = verifyPurchaseWithProviderResult.getErrors();
                if (errors != null) {
                    List<VerifyPurchaseWithProviderError> list = errors;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (VerifyPurchaseWithProviderError verifyPurchaseWithProviderError : list) {
                        String code = verifyPurchaseWithProviderError.getCode();
                        Variant_NullType_String.Second second6 = code != null ? new Variant_NullType_String.Second(code) : null;
                        String message = verifyPurchaseWithProviderError.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        arrayList.add(new NitroVerifyPurchaseWithProviderError(second6, message));
                    }
                    nitroVerifyPurchaseWithProviderErrorArr = (NitroVerifyPurchaseWithProviderError[]) arrayList.toArray(new NitroVerifyPurchaseWithProviderError[0]);
                } else {
                    nitroVerifyPurchaseWithProviderErrorArr = null;
                }
                return new NitroVerifyPurchaseWithProviderResult(nitroVerifyPurchaseWithIapkitResult != null ? new Variant_NullType_NitroVerifyPurchaseWithIapkitResult.Second(nitroVerifyPurchaseWithIapkitResult) : null, nitroVerifyPurchaseWithProviderErrorArr != null ? new Variant_NullType_Array_NitroVerifyPurchaseWithProviderError_.Second(nitroVerifyPurchaseWithProviderErrorArr) : null, this.this$0.mapPurchaseVerificationProvider(verifyPurchaseWithProviderResult.getProvider().getRawValue()));
            } catch (Exception e) {
                RnIapLog.INSTANCE.failure("verifyPurchaseWithProvider", e);
                OpenIapError.VerificationFailed verificationFailed = OpenIapError.VerificationFailed.INSTANCE;
                HybridRnIap hybridRnIap3 = this.this$0;
                OpenIapError.VerificationFailed verificationFailed2 = verificationFailed;
                String message2 = e.getMessage();
                String message3 = e.getMessage();
                if (message3 == null) {
                    message3 = "unknown reason";
                }
                throw new OpenIapException(HybridRnIap.toErrorJson$default(hybridRnIap3, verificationFailed2, null, message2, "Verification failed: " + message3, 2, null), null, 2, null);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroVerifyPurchaseWithProviderResult> verifyPurchaseWithProvider(NitroVerifyPurchaseWithProviderProps params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02331(params, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$subscriptionStatusIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_NullType_Array_NitroSubscriptionStatus_;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$subscriptionStatusIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02301 extends SuspendLambda implements Function1<Continuation<? super Variant_NullType_Array_NitroSubscriptionStatus_>, Object> {
        int label;

        C02301(Continuation<? super C02301> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02301(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_NullType_Array_NitroSubscriptionStatus_> continuation) {
            return ((C02301) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_NullType_Array_NitroSubscriptionStatus_> subscriptionStatusIOS(String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02301(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$currentEntitlementIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_NullType_NitroPurchase;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$currentEntitlementIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01911 extends SuspendLambda implements Function1<Continuation<? super Variant_NullType_NitroPurchase>, Object> {
        int label;

        C01911(Continuation<? super C01911> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C01911(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_NullType_NitroPurchase> continuation) {
            return ((C01911) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_NullType_NitroPurchase> currentEntitlementIOS(String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01911(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$latestTransactionIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_NullType_NitroPurchase;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$latestTransactionIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02161 extends SuspendLambda implements Function1<Continuation<? super Variant_NullType_NitroPurchase>, Object> {
        int label;

        C02161(Continuation<? super C02161> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02161(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_NullType_NitroPurchase> continuation) {
            return ((C02161) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_NullType_NitroPurchase> latestTransactionIOS(String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02161(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getPendingTransactionsIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/margelo/nitro/iap/NitroPurchase;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getPendingTransactionsIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02031 extends SuspendLambda implements Function1<Continuation<? super NitroPurchase[]>, Object> {
        int label;

        C02031(Continuation<? super C02031> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02031(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroPurchase[]> continuation) {
            return ((C02031) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroPurchase[]> getPendingTransactionsIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02031(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getAllTransactionsIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/margelo/nitro/iap/NitroPurchase;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getAllTransactionsIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01981 extends SuspendLambda implements Function1<Continuation<? super NitroPurchase[]>, Object> {
        int label;

        C01981(Continuation<? super C01981> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C01981(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroPurchase[]> continuation) {
            return ((C01981) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroPurchase[]> getAllTransactionsIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01981(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$syncIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$syncIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02311 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C02311(Continuation<? super C02311> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02311(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C02311) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> syncIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02311(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$isEligibleForIntroOfferIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$isEligibleForIntroOfferIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02141 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C02141(Continuation<? super C02141> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02141(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C02141) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> isEligibleForIntroOfferIOS(String groupID) {
        Intrinsics.checkNotNullParameter(groupID, "groupID");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02141(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getReceiptDataIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getReceiptDataIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02051 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        int label;

        C02051(Continuation<? super C02051> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02051(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C02051) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<String> getReceiptDataIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02051(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getReceiptIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getReceiptIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02061 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        int label;

        C02061(Continuation<? super C02061> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02061(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C02061) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<String> getReceiptIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02061(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$requestReceiptRefreshIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$requestReceiptRefreshIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02241 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        int label;

        C02241(Continuation<? super C02241> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02241(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C02241) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<String> requestReceiptRefreshIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02241(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$isTransactionVerifiedIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$isTransactionVerifiedIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02151 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C02151(Continuation<? super C02151> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02151(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C02151) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> isTransactionVerifiedIOS(String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02151(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getTransactionJwsIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_NullType_String;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getTransactionJwsIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02091 extends SuspendLambda implements Function1<Continuation<? super Variant_NullType_String>, Object> {
        int label;

        C02091(Continuation<? super C02091> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02091(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_NullType_String> continuation) {
            return ((C02091) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_NullType_String> getTransactionJwsIOS(String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02091(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$checkAlternativeBillingAvailabilityAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$checkAlternativeBillingAvailabilityAndroid$1", f = "HybridRnIap.kt", i = {}, l = {1749}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01871 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C01871(Continuation<? super C01871> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C01871(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C01871) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RnIapLog.INSTANCE.payload("checkAlternativeBillingAvailabilityAndroid", null);
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$checkAlternativeBillingAvailabilityAndroid$1$isAvailable$1(HybridRnIap.this, null), this);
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
                RnIapLog.INSTANCE.result("checkAlternativeBillingAvailabilityAndroid", Boxing.boxBoolean(zBooleanValue));
                return Boxing.boxBoolean(zBooleanValue);
            } catch (Throwable th) {
                RnIapLog.INSTANCE.failure("checkAlternativeBillingAvailabilityAndroid", th);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, HybridRnIap.this.parseOpenIapError(th), null, th.getMessage(), null, 10, null), th);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> checkAlternativeBillingAvailabilityAndroid() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01871(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$showAlternativeBillingDialogAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$showAlternativeBillingDialogAndroid$1", f = "HybridRnIap.kt", i = {0}, l = {1770}, m = "invokeSuspend", n = {"activity"}, s = {"L$0"}, v = 1)
    static final class C02251 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        Object L$0;
        int label;

        C02251(Continuation<? super C02251> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02251(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C02251) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RnIapLog.INSTANCE.payload("showAlternativeBillingDialogAndroid", null);
                    Activity currentActivity = HybridRnIap.this.getContext().getCurrentActivity();
                    if (currentActivity == null) {
                        throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.DeveloperError(null, 1, null), null, "Activity not available", null, 10, null), null, 2, null);
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(currentActivity);
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$showAlternativeBillingDialogAndroid$1$userAccepted$1(HybridRnIap.this, currentActivity, null), this);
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
                RnIapLog.INSTANCE.result("showAlternativeBillingDialogAndroid", Boxing.boxBoolean(zBooleanValue));
                return Boxing.boxBoolean(zBooleanValue);
            } catch (Throwable th) {
                RnIapLog.INSTANCE.failure("showAlternativeBillingDialogAndroid", th);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, HybridRnIap.this.parseOpenIapError(th), null, th.getMessage(), null, 10, null), th);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> showAlternativeBillingDialogAndroid() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02251(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$createAlternativeBillingTokenAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/Variant_NullType_String;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$createAlternativeBillingTokenAndroid$1", f = "HybridRnIap.kt", i = {0}, l = {1792}, m = "invokeSuspend", n = {"skuValue"}, s = {"L$0"}, v = 1)
    static final class C01891 extends SuspendLambda implements Function1<Continuation<? super Variant_NullType_String>, Object> {
        final /* synthetic */ Variant_NullType_String $sku;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01891(Variant_NullType_String variant_NullType_String, Continuation<? super C01891> continuation) {
            super(1, continuation);
            this.$sku = variant_NullType_String;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C01891(this.$sku, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Variant_NullType_String> continuation) {
            return ((C01891) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String strUnwrapString = HybridRnIap.this.unwrapString(this.$sku);
                    RnIapLog.INSTANCE.payload("createAlternativeBillingTokenAndroid", MapsKt.mapOf(TuplesKt.to("sku", strUnwrapString)));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(strUnwrapString);
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$createAlternativeBillingTokenAndroid$1$token$1(HybridRnIap.this, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                String str = (String) obj;
                String str2 = str;
                RnIapLog.INSTANCE.result("createAlternativeBillingTokenAndroid", (str2 == null || StringsKt.isBlank(str2)) ? "<empty>" : "<token>");
                return str != null ? new Variant_NullType_String.Second(str) : new Variant_NullType_String.First(NullType.NULL);
            } catch (Throwable th) {
                RnIapLog.INSTANCE.failure("createAlternativeBillingTokenAndroid", th);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, HybridRnIap.this.parseOpenIapError(th), null, th.getMessage(), null, 10, null), th);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Variant_NullType_String> createAlternativeBillingTokenAndroid(Variant_NullType_String sku) {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01891(sku, null), 1, null);
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void addUserChoiceBillingListenerAndroid(Function1<? super UserChoiceBillingDetails, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.userChoiceBillingListenersAndroid) {
            this.userChoiceBillingListenersAndroid.add(listener);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void removeUserChoiceBillingListenerAndroid(Function1<? super UserChoiceBillingDetails, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.userChoiceBillingListenersAndroid) {
            this.userChoiceBillingListenersAndroid.remove(listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendUserChoiceBilling(UserChoiceBillingDetails details) {
        ArrayList arrayList;
        synchronized (this.userChoiceBillingListenersAndroid) {
            arrayList = new ArrayList(this.userChoiceBillingListenersAndroid);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(details);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void addDeveloperProvidedBillingListenerAndroid(Function1<? super DeveloperProvidedBillingDetailsAndroid, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.developerProvidedBillingListenersAndroid) {
            this.developerProvidedBillingListenersAndroid.add(listener);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void removeDeveloperProvidedBillingListenerAndroid(Function1<? super DeveloperProvidedBillingDetailsAndroid, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.developerProvidedBillingListenersAndroid) {
            this.developerProvidedBillingListenersAndroid.remove(listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendDeveloperProvidedBilling(DeveloperProvidedBillingDetailsAndroid details) {
        ArrayList arrayList;
        synchronized (this.developerProvidedBillingListenersAndroid) {
            arrayList = new ArrayList(this.developerProvidedBillingListenersAndroid);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(details);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void addSubscriptionBillingIssueListener(Function1<? super NitroPurchase, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.subscriptionBillingIssueAttachLock) {
            synchronized (this.subscriptionBillingIssueListeners) {
                this.subscriptionBillingIssueListeners.add(listener);
            }
            attachSubscriptionBillingIssueIfNeeded();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void removeSubscriptionBillingIssueListener(Function1<? super NitroPurchase, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.subscriptionBillingIssueAttachLock) {
            synchronized (this.subscriptionBillingIssueListeners) {
                this.subscriptionBillingIssueListeners.remove(listener);
            }
        }
    }

    private final void attachSubscriptionBillingIssueIfNeeded() {
        synchronized (this.subscriptionBillingIssueAttachLock) {
            if (this.subscriptionBillingIssueAttached) {
                return;
            }
            OpenIapSubscriptionBillingIssueListener openIapSubscriptionBillingIssueListener = new OpenIapSubscriptionBillingIssueListener() { // from class: com.margelo.nitro.iap.HybridRnIap$$ExternalSyntheticLambda5
                @Override // dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener
                public final void onSubscriptionBillingIssue(dev.hyo.openiap.Purchase purchase) {
                    HybridRnIap.attachSubscriptionBillingIssueIfNeeded$lambda$0$0(this.f$0, purchase);
                }
            };
            getOpenIap().addSubscriptionBillingIssueListener(openIapSubscriptionBillingIssueListener);
            this.subscriptionBillingIssueNativeListener = openIapSubscriptionBillingIssueListener;
            this.subscriptionBillingIssueAttached = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachSubscriptionBillingIssueIfNeeded$lambda$0$0(HybridRnIap hybridRnIap, dev.hyo.openiap.Purchase purchase) {
        Object objM4249constructorimpl;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        try {
            Result.Companion companion = Result.INSTANCE;
            NitroPurchase nitroPurchaseConvertToNitroPurchase = hybridRnIap.convertToNitroPurchase(purchase);
            synchronized (hybridRnIap.subscriptionBillingIssueListeners) {
                arrayList = new ArrayList(hybridRnIap.subscriptionBillingIssueListeners);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(nitroPurchaseConvertToNitroPurchase);
            }
            objM4249constructorimpl = Result.m4249constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(objM4249constructorimpl);
        if (thM4252exceptionOrNullimpl != null) {
            RnIapLog.INSTANCE.failure("subscriptionBillingIssueListener", thM4252exceptionOrNullimpl);
        }
    }

    private final void detachSubscriptionBillingIssueIfNeeded() {
        synchronized (this.subscriptionBillingIssueAttachLock) {
            OpenIapSubscriptionBillingIssueListener openIapSubscriptionBillingIssueListener = this.subscriptionBillingIssueNativeListener;
            if (openIapSubscriptionBillingIssueListener != null) {
                getOpenIap().removeSubscriptionBillingIssueListener(openIapSubscriptionBillingIssueListener);
            }
            this.subscriptionBillingIssueNativeListener = null;
            this.subscriptionBillingIssueAttached = false;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearSubscriptionBillingIssueListeners() {
        synchronized (this.subscriptionBillingIssueAttachLock) {
            synchronized (this.subscriptionBillingIssueListeners) {
                this.subscriptionBillingIssueListeners.clear();
                Unit unit = Unit.INSTANCE;
            }
            detachSubscriptionBillingIssueIfNeeded();
            Unit unit2 = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OpenIapStore getOpenIapStore() {
        return (OpenIapStore) this.openIapStore.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpenIapStore openIapStore_delegate$lambda$0(HybridRnIap hybridRnIap) {
        return new OpenIapStore(hybridRnIap.getOpenIap());
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public void enableBillingProgramAndroid(BillingProgramAndroid program) {
        Intrinsics.checkNotNullParameter(program, "program");
        RnIapLog.INSTANCE.payload("enableBillingProgramAndroid", MapsKt.mapOf(TuplesKt.to("program", program.name())));
        try {
            getOpenIapStore().enableBillingProgram(mapBillingProgram(program));
            RnIapLog.INSTANCE.result("enableBillingProgramAndroid", true);
        } catch (Throwable th) {
            RnIapLog.INSTANCE.failure("enableBillingProgramAndroid", th);
        }
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$isBillingProgramAvailableAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/NitroBillingProgramAvailabilityResultAndroid;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$isBillingProgramAvailableAndroid$1", f = "HybridRnIap.kt", i = {1}, l = {1931, 1933}, m = "invokeSuspend", n = {"openIapProgram"}, s = {"L$0"}, v = 1)
    static final class C02121 extends SuspendLambda implements Function1<Continuation<? super NitroBillingProgramAvailabilityResultAndroid>, Object> {
        final /* synthetic */ BillingProgramAndroid $program;
        Object L$0;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02121(BillingProgramAndroid billingProgramAndroid, HybridRnIap hybridRnIap, Continuation<? super C02121> continuation) {
            super(1, continuation);
            this.$program = billingProgramAndroid;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02121(this.$program, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroBillingProgramAvailabilityResultAndroid> continuation) {
            return ((C02121) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0077 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:7:0x0014, B:22:0x006d, B:24:0x0077, B:26:0x007f, B:11:0x0020, B:19:0x004d, B:16:0x003f), top: B:30:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:25:0x007e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            dev.hyo.openiap.BillingChoiceScreenTypeAndroid choiceScreenType;
            BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroidMapBillingChoiceScreenType;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    BillingProgramAvailabilityResultAndroid billingProgramAvailabilityResultAndroid = (BillingProgramAvailabilityResultAndroid) obj;
                    BillingProgramAndroid billingProgramAndroid = this.$program;
                    choiceScreenType = billingProgramAvailabilityResultAndroid.getChoiceScreenType();
                    if (choiceScreenType != null) {
                        billingChoiceScreenTypeAndroidMapBillingChoiceScreenType = this.this$0.mapBillingChoiceScreenType(choiceScreenType);
                    } else {
                        billingChoiceScreenTypeAndroidMapBillingChoiceScreenType = null;
                    }
                    NitroBillingProgramAvailabilityResultAndroid nitroBillingProgramAvailabilityResultAndroid = new NitroBillingProgramAvailabilityResultAndroid(billingProgramAndroid, billingChoiceScreenTypeAndroidMapBillingChoiceScreenType, billingProgramAvailabilityResultAndroid.isAvailable(), this.this$0.wrapVariant(billingProgramAvailabilityResultAndroid.isExternalLinkAvailable()));
                    RnIapLog.INSTANCE.result("isBillingProgramAvailableAndroid", MapsKt.mapOf(TuplesKt.to("isAvailable", Boxing.boxBoolean(billingProgramAvailabilityResultAndroid.isAvailable()))));
                    return nitroBillingProgramAvailabilityResultAndroid;
                }
                ResultKt.throwOnFailure(obj);
                RnIapLog.INSTANCE.payload("isBillingProgramAvailableAndroid", MapsKt.mapOf(TuplesKt.to("program", this.$program.name())));
                this.label = 1;
                if (this.this$0.ensureConnection(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dev.hyo.openiap.BillingProgramAndroid billingProgramAndroidMapBillingProgram = this.this$0.mapBillingProgram(this.$program);
                this.L$0 = SpillingKt.nullOutSpilledVariable(billingProgramAndroidMapBillingProgram);
                this.label = 2;
                obj = this.this$0.getOpenIapStore().isBillingProgramAvailable(billingProgramAndroidMapBillingProgram, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                BillingProgramAvailabilityResultAndroid billingProgramAvailabilityResultAndroid2 = (BillingProgramAvailabilityResultAndroid) obj;
                BillingProgramAndroid billingProgramAndroid2 = this.$program;
                choiceScreenType = billingProgramAvailabilityResultAndroid2.getChoiceScreenType();
                if (choiceScreenType != null) {
                    billingChoiceScreenTypeAndroidMapBillingChoiceScreenType = this.this$0.mapBillingChoiceScreenType(choiceScreenType);
                } else {
                    billingChoiceScreenTypeAndroidMapBillingChoiceScreenType = null;
                }
                NitroBillingProgramAvailabilityResultAndroid nitroBillingProgramAvailabilityResultAndroid2 = new NitroBillingProgramAvailabilityResultAndroid(billingProgramAndroid2, billingChoiceScreenTypeAndroidMapBillingChoiceScreenType, billingProgramAvailabilityResultAndroid2.isAvailable(), this.this$0.wrapVariant(billingProgramAvailabilityResultAndroid2.isExternalLinkAvailable()));
                RnIapLog.INSTANCE.result("isBillingProgramAvailableAndroid", MapsKt.mapOf(TuplesKt.to("isAvailable", Boxing.boxBoolean(billingProgramAvailabilityResultAndroid2.isAvailable()))));
                return nitroBillingProgramAvailabilityResultAndroid2;
            } catch (Throwable th) {
                RnIapLog.INSTANCE.failure("isBillingProgramAvailableAndroid", th);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, this.this$0.parseOpenIapError(th), null, th.getMessage(), null, 10, null), th);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroBillingProgramAvailabilityResultAndroid> isBillingProgramAvailableAndroid(BillingProgramAndroid program) {
        Intrinsics.checkNotNullParameter(program, "program");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02121(program, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getBillingChoiceInfoAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/NitroBillingChoiceInfoAndroid;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getBillingChoiceInfoAndroid$1", f = "HybridRnIap.kt", i = {}, l = {1958, 1959}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02011 extends SuspendLambda implements Function1<Continuation<? super NitroBillingChoiceInfoAndroid>, Object> {
        final /* synthetic */ NitroGetBillingChoiceInfoParamsAndroid $params;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02011(NitroGetBillingChoiceInfoParamsAndroid nitroGetBillingChoiceInfoParamsAndroid, HybridRnIap hybridRnIap, Continuation<? super C02011> continuation) {
            super(1, continuation);
            this.$params = nitroGetBillingChoiceInfoParamsAndroid;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02011(this.$params, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroBillingChoiceInfoAndroid> continuation) {
            return ((C02011) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    BillingChoiceInfoAndroid billingChoiceInfoAndroid = (BillingChoiceInfoAndroid) obj;
                    NitroBillingChoiceInfoAndroid nitroBillingChoiceInfoAndroid = new NitroBillingChoiceInfoAndroid(billingChoiceInfoAndroid.getPlayBillingChoiceImageUrl(), this.this$0.wrapVariant(billingChoiceInfoAndroid.getPlayBillingLoyaltyInfo()));
                    RnIapLog.INSTANCE.result("getBillingChoiceInfoAndroid", MapsKt.mapOf(TuplesKt.to("hasImageUrl", Boxing.boxBoolean(!StringsKt.isBlank(billingChoiceInfoAndroid.getPlayBillingChoiceImageUrl())))));
                    return nitroBillingChoiceInfoAndroid;
                }
                ResultKt.throwOnFailure(obj);
                RnIapLog.INSTANCE.payload("getBillingChoiceInfoAndroid", MapsKt.mapOf(TuplesKt.to("billingProgram", this.$params.getBillingProgram().name()), TuplesKt.to("playBillingChoiceImageLayout", this.$params.getPlayBillingChoiceImageLayout().name()), TuplesKt.to("userLocale", this.this$0.unwrapString(this.$params.getUserLocale()))));
                this.label = 1;
                if (this.this$0.ensureConnection(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 2;
                obj = this.this$0.getOpenIapStore().getBillingChoiceInfo(new GetBillingChoiceInfoParamsAndroid(this.this$0.mapBillingProgram(this.$params.getBillingProgram()), this.this$0.mapBillingChoiceImageLayout(this.$params.getPlayBillingChoiceImageLayout()), this.this$0.unwrapString(this.$params.getUserLocale())), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                BillingChoiceInfoAndroid billingChoiceInfoAndroid2 = (BillingChoiceInfoAndroid) obj;
                NitroBillingChoiceInfoAndroid nitroBillingChoiceInfoAndroid2 = new NitroBillingChoiceInfoAndroid(billingChoiceInfoAndroid2.getPlayBillingChoiceImageUrl(), this.this$0.wrapVariant(billingChoiceInfoAndroid2.getPlayBillingLoyaltyInfo()));
                RnIapLog.INSTANCE.result("getBillingChoiceInfoAndroid", MapsKt.mapOf(TuplesKt.to("hasImageUrl", Boxing.boxBoolean(!StringsKt.isBlank(billingChoiceInfoAndroid2.getPlayBillingChoiceImageUrl())))));
                return nitroBillingChoiceInfoAndroid2;
            } catch (Throwable th) {
                RnIapLog.INSTANCE.failure("getBillingChoiceInfoAndroid", th);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, this.this$0.parseOpenIapError(th), null, th.getMessage(), null, 10, null), th);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroBillingChoiceInfoAndroid> getBillingChoiceInfoAndroid(NitroGetBillingChoiceInfoParamsAndroid params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02011(params, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$createBillingProgramReportingDetailsAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/NitroBillingProgramReportingDetailsAndroid;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$createBillingProgramReportingDetailsAndroid$1", f = "HybridRnIap.kt", i = {1}, l = {1990, 1992}, m = "invokeSuspend", n = {"openIapProgram"}, s = {"L$0"}, v = 1)
    static final class C01901 extends SuspendLambda implements Function1<Continuation<? super NitroBillingProgramReportingDetailsAndroid>, Object> {
        final /* synthetic */ DeveloperBillingTypeAndroid $developerBillingType;
        final /* synthetic */ BillingProgramAndroid $program;
        Object L$0;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01901(BillingProgramAndroid billingProgramAndroid, DeveloperBillingTypeAndroid developerBillingTypeAndroid, HybridRnIap hybridRnIap, Continuation<? super C01901> continuation) {
            super(1, continuation);
            this.$program = billingProgramAndroid;
            this.$developerBillingType = developerBillingTypeAndroid;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C01901(this.$program, this.$developerBillingType, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroBillingProgramReportingDetailsAndroid> continuation) {
            return ((C01901) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RnIapLog rnIapLog = RnIapLog.INSTANCE;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("program", this.$program.name());
                    DeveloperBillingTypeAndroid developerBillingTypeAndroid = this.$developerBillingType;
                    pairArr[1] = TuplesKt.to("developerBillingType", developerBillingTypeAndroid != null ? developerBillingTypeAndroid.name() : null);
                    rnIapLog.payload("createBillingProgramReportingDetailsAndroid", MapsKt.mapOf(pairArr));
                    this.label = 1;
                    if (this.this$0.ensureConnection(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    NitroBillingProgramReportingDetailsAndroid nitroBillingProgramReportingDetailsAndroid = new NitroBillingProgramReportingDetailsAndroid(this.$program, ((BillingProgramReportingDetailsAndroid) obj).getExternalTransactionToken());
                    RnIapLog.INSTANCE.result("createBillingProgramReportingDetailsAndroid", MapsKt.mapOf(TuplesKt.to("hasToken", Boxing.boxBoolean(true))));
                    return nitroBillingProgramReportingDetailsAndroid;
                }
                dev.hyo.openiap.BillingProgramAndroid billingProgramAndroidMapBillingProgram = this.this$0.mapBillingProgram(this.$program);
                this.L$0 = SpillingKt.nullOutSpilledVariable(billingProgramAndroidMapBillingProgram);
                this.label = 2;
                obj = this.this$0.getOpenIapStore().createBillingProgramReportingDetails(billingProgramAndroidMapBillingProgram, this.this$0.mapDeveloperBillingType(this.$developerBillingType), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                NitroBillingProgramReportingDetailsAndroid nitroBillingProgramReportingDetailsAndroid2 = new NitroBillingProgramReportingDetailsAndroid(this.$program, ((BillingProgramReportingDetailsAndroid) obj).getExternalTransactionToken());
                RnIapLog.INSTANCE.result("createBillingProgramReportingDetailsAndroid", MapsKt.mapOf(TuplesKt.to("hasToken", Boxing.boxBoolean(true))));
                return nitroBillingProgramReportingDetailsAndroid2;
            } catch (Throwable th) {
                RnIapLog.INSTANCE.failure("createBillingProgramReportingDetailsAndroid", th);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, this.this$0.parseOpenIapError(th), null, th.getMessage(), null, 10, null), th);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroBillingProgramReportingDetailsAndroid> createBillingProgramReportingDetailsAndroid(BillingProgramAndroid program, DeveloperBillingTypeAndroid developerBillingType) {
        Intrinsics.checkNotNullParameter(program, "program");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01901(program, developerBillingType, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$showBillingProgramInformationDialogAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/NitroBillingResultAndroid;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$showBillingProgramInformationDialogAndroid$1", f = "HybridRnIap.kt", i = {2}, l = {2016, 2017, 2020}, m = "invokeSuspend", n = {"activity"}, s = {"L$0"}, v = 1)
    static final class C02261 extends SuspendLambda implements Function1<Continuation<? super NitroBillingResultAndroid>, Object> {
        final /* synthetic */ NitroBillingProgramInformationDialogParamsAndroid $params;
        Object L$0;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02261(NitroBillingProgramInformationDialogParamsAndroid nitroBillingProgramInformationDialogParamsAndroid, HybridRnIap hybridRnIap, Continuation<? super C02261> continuation) {
            super(1, continuation);
            this.$params = nitroBillingProgramInformationDialogParamsAndroid;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02261(this.$params, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroBillingResultAndroid> continuation) {
            return ((C02261) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0079 A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:8:0x0018, B:29:0x009c, B:12:0x0025, B:24:0x0075, B:26:0x0079, B:31:0x00d4, B:32:0x00ee, B:13:0x0029, B:21:0x005a, B:18:0x004c), top: B:35:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:28:0x009b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x00d4 A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:8:0x0018, B:29:0x009c, B:12:0x0025, B:24:0x0075, B:26:0x0079, B:31:0x00d4, B:32:0x00ee, B:13:0x0029, B:21:0x005a, B:18:0x004c), top: B:35:0x000c }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Activity activity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        activity = (Activity) obj;
                        if (activity != null) {
                            throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, new OpenIapError.DeveloperError(null, 1, null), null, "Activity not available", null, 10, null), null, 2, null);
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                        this.label = 3;
                        obj = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$showBillingProgramInformationDialogAndroid$1$result$1(this.this$0, activity, this.$params, null), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    BillingResultAndroid billingResultAndroid = (BillingResultAndroid) obj;
                    RnIapLog.INSTANCE.result("showBillingProgramInformationDialogAndroid", MapsKt.mapOf(TuplesKt.to("responseCode", Boxing.boxInt(billingResultAndroid.getResponseCode()))));
                    return new NitroBillingResultAndroid(billingResultAndroid.getResponseCode(), this.this$0.wrapVariant(billingResultAndroid.getDebugMessage()), this.this$0.mapSubResponseCode(billingResultAndroid.getSubResponseCode()));
                }
                ResultKt.throwOnFailure(obj);
                RnIapLog.INSTANCE.payload("showBillingProgramInformationDialogAndroid", MapsKt.mapOf(TuplesKt.to("program", this.$params.getBillingProgram().name())));
                this.label = 1;
                if (this.this$0.ensureConnection(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 2;
                obj = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$showBillingProgramInformationDialogAndroid$1$activity$1(this.this$0, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                activity = (Activity) obj;
                if (activity != null) {
                    throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, new OpenIapError.DeveloperError(null, 1, null), null, "Activity not available", null, 10, null), null, 2, null);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                this.label = 3;
                obj = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$showBillingProgramInformationDialogAndroid$1$result$1(this.this$0, activity, this.$params, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                BillingResultAndroid billingResultAndroid2 = (BillingResultAndroid) obj;
                RnIapLog.INSTANCE.result("showBillingProgramInformationDialogAndroid", MapsKt.mapOf(TuplesKt.to("responseCode", Boxing.boxInt(billingResultAndroid2.getResponseCode()))));
                return new NitroBillingResultAndroid(billingResultAndroid2.getResponseCode(), this.this$0.wrapVariant(billingResultAndroid2.getDebugMessage()), this.this$0.mapSubResponseCode(billingResultAndroid2.getSubResponseCode()));
            } catch (Throwable th) {
                RnIapLog.INSTANCE.failure("showBillingProgramInformationDialogAndroid", th);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, this.this$0.parseOpenIapError(th), null, th.getMessage(), null, 10, null), th);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroBillingResultAndroid> showBillingProgramInformationDialogAndroid(NitroBillingProgramInformationDialogParamsAndroid params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02261(params, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$showInAppMessagesAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/NitroInAppMessageResultAndroid;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$showInAppMessagesAndroid$1", f = "HybridRnIap.kt", i = {0, 0, 1, 1, 2, 2, 2}, l = {2051, 2052, 2055}, m = "invokeSuspend", n = {"messageParams", "categories", "messageParams", "categories", "messageParams", "categories", "activity"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
    static final class C02281 extends SuspendLambda implements Function1<Continuation<? super NitroInAppMessageResultAndroid>, Object> {
        final /* synthetic */ Variant_NullType_NitroInAppMessageParamsAndroid $params;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02281(Variant_NullType_NitroInAppMessageParamsAndroid variant_NullType_NitroInAppMessageParamsAndroid, HybridRnIap hybridRnIap, Continuation<? super C02281> continuation) {
            super(1, continuation);
            this.$params = variant_NullType_NitroInAppMessageParamsAndroid;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02281(this.$params, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NitroInAppMessageResultAndroid> continuation) {
            return ((C02281) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00c8 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:8:0x0020, B:49:0x00fa, B:13:0x0035, B:44:0x00c4, B:46:0x00c8, B:51:0x012d, B:52:0x0147, B:16:0x0043, B:41:0x00a5, B:37:0x0092), top: B:55:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:48:0x00f9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:51:0x012d A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:8:0x0020, B:49:0x00fa, B:13:0x0035, B:44:0x00c4, B:46:0x00c8, B:51:0x012d, B:52:0x0147, B:16:0x0043, B:41:0x00a5, B:37:0x0092), top: B:55:0x000c }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            InAppMessageCategoryAndroid[] inAppMessageCategoryAndroidArrAsSecondOrNull;
            ArrayList arrayList;
            NitroInAppMessageParamsAndroid nitroInAppMessageParamsAndroid;
            Variant_NullType_Array_InAppMessageCategoryAndroid_ categories;
            NitroInAppMessageParamsAndroid nitroInAppMessageParamsAndroid2;
            Activity activity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        inAppMessageCategoryAndroidArrAsSecondOrNull = (InAppMessageCategoryAndroid[]) this.L$1;
                        nitroInAppMessageParamsAndroid = (NitroInAppMessageParamsAndroid) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else if (i == 2) {
                        inAppMessageCategoryAndroidArrAsSecondOrNull = (InAppMessageCategoryAndroid[]) this.L$1;
                        nitroInAppMessageParamsAndroid = (NitroInAppMessageParamsAndroid) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        nitroInAppMessageParamsAndroid2 = nitroInAppMessageParamsAndroid;
                        activity = (Activity) obj;
                        if (activity != null) {
                            throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, new OpenIapError.DeveloperError(null, 1, null), null, "Activity not available", null, 10, null), null, 2, null);
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(nitroInAppMessageParamsAndroid2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(inAppMessageCategoryAndroidArrAsSecondOrNull);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(activity);
                        this.label = 3;
                        obj = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$showInAppMessagesAndroid$1$result$1(this.this$0, activity, nitroInAppMessageParamsAndroid2, inAppMessageCategoryAndroidArrAsSecondOrNull, null), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    InAppMessageResultAndroid inAppMessageResultAndroid = (InAppMessageResultAndroid) obj;
                    RnIapLog.INSTANCE.result("showInAppMessagesAndroid", MapsKt.mapOf(TuplesKt.to("responseCode", inAppMessageResultAndroid.getResponseCode().name())));
                    return new NitroInAppMessageResultAndroid(this.this$0.mapInAppMessageResponseCode(inAppMessageResultAndroid.getResponseCode()), this.this$0.wrapVariant(inAppMessageResultAndroid.getPurchaseToken()));
                }
                ResultKt.throwOnFailure(obj);
                Variant_NullType_NitroInAppMessageParamsAndroid variant_NullType_NitroInAppMessageParamsAndroid = this.$params;
                NitroInAppMessageParamsAndroid nitroInAppMessageParamsAndroidAsSecondOrNull = variant_NullType_NitroInAppMessageParamsAndroid != null ? variant_NullType_NitroInAppMessageParamsAndroid.asSecondOrNull() : null;
                inAppMessageCategoryAndroidArrAsSecondOrNull = (nitroInAppMessageParamsAndroidAsSecondOrNull == null || (categories = nitroInAppMessageParamsAndroidAsSecondOrNull.getCategories()) == null) ? null : categories.asSecondOrNull();
                RnIapLog rnIapLog = RnIapLog.INSTANCE;
                if (inAppMessageCategoryAndroidArrAsSecondOrNull != null) {
                    ArrayList arrayList2 = new ArrayList(inAppMessageCategoryAndroidArrAsSecondOrNull.length);
                    for (InAppMessageCategoryAndroid inAppMessageCategoryAndroid : inAppMessageCategoryAndroidArrAsSecondOrNull) {
                        arrayList2.add(inAppMessageCategoryAndroid.name());
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = null;
                }
                rnIapLog.payload("showInAppMessagesAndroid", MapsKt.mapOf(TuplesKt.to("categories", arrayList)));
                this.L$0 = nitroInAppMessageParamsAndroidAsSecondOrNull;
                this.L$1 = inAppMessageCategoryAndroidArrAsSecondOrNull;
                this.label = 1;
                if (this.this$0.ensureConnection(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                nitroInAppMessageParamsAndroid = nitroInAppMessageParamsAndroidAsSecondOrNull;
                this.L$0 = nitroInAppMessageParamsAndroid;
                this.L$1 = inAppMessageCategoryAndroidArrAsSecondOrNull;
                this.label = 2;
                obj = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$showInAppMessagesAndroid$1$activity$1(this.this$0, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                nitroInAppMessageParamsAndroid2 = nitroInAppMessageParamsAndroid;
                activity = (Activity) obj;
                if (activity != null) {
                    throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, new OpenIapError.DeveloperError(null, 1, null), null, "Activity not available", null, 10, null), null, 2, null);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(nitroInAppMessageParamsAndroid2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(inAppMessageCategoryAndroidArrAsSecondOrNull);
                this.L$2 = SpillingKt.nullOutSpilledVariable(activity);
                this.label = 3;
                obj = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$showInAppMessagesAndroid$1$result$1(this.this$0, activity, nitroInAppMessageParamsAndroid2, inAppMessageCategoryAndroidArrAsSecondOrNull, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                InAppMessageResultAndroid inAppMessageResultAndroid2 = (InAppMessageResultAndroid) obj;
                RnIapLog.INSTANCE.result("showInAppMessagesAndroid", MapsKt.mapOf(TuplesKt.to("responseCode", inAppMessageResultAndroid2.getResponseCode().name())));
                return new NitroInAppMessageResultAndroid(this.this$0.mapInAppMessageResponseCode(inAppMessageResultAndroid2.getResponseCode()), this.this$0.wrapVariant(inAppMessageResultAndroid2.getPurchaseToken()));
            } catch (Throwable th) {
                RnIapLog.INSTANCE.failure("showInAppMessagesAndroid", th);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, this.this$0.parseOpenIapError(th), null, th.getMessage(), null, 10, null), th);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<NitroInAppMessageResultAndroid> showInAppMessagesAndroid(Variant_NullType_NitroInAppMessageParamsAndroid params) {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02281(params, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$launchExternalLinkAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$launchExternalLinkAndroid$1", f = "HybridRnIap.kt", i = {2, 2}, l = {2087, 2089, 2101}, m = "invokeSuspend", n = {"activity", "openIapParams"}, s = {"L$0", "L$1"}, v = 1)
    static final class C02171 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ NitroLaunchExternalLinkParamsAndroid $params;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02171(NitroLaunchExternalLinkParamsAndroid nitroLaunchExternalLinkParamsAndroid, HybridRnIap hybridRnIap, Continuation<? super C02171> continuation) {
            super(1, continuation);
            this.$params = nitroLaunchExternalLinkParamsAndroid;
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C02171(this.$params, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C02171) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00bc A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:8:0x001f, B:29:0x011f, B:12:0x002e, B:24:0x00b8, B:26:0x00bc, B:32:0x0133, B:33:0x014d, B:13:0x0035, B:21:0x009d, B:18:0x008f), top: B:36:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:28:0x011e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x0133 A[Catch: all -> 0x0039, TRY_ENTER, TryCatch #0 {all -> 0x0039, blocks: (B:8:0x001f, B:29:0x011f, B:12:0x002e, B:24:0x00b8, B:26:0x00bc, B:32:0x0133, B:33:0x014d, B:13:0x0035, B:21:0x009d, B:18:0x008f), top: B:36:0x000f }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Object objWithContext;
            Activity activity;
            Object objWithContext2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RnIapLog.INSTANCE.payload("launchExternalLinkAndroid", MapsKt.mapOf(TuplesKt.to("billingProgram", this.$params.getBillingProgram().name()), TuplesKt.to("launchMode", this.$params.getLaunchMode().name()), TuplesKt.to("linkType", this.$params.getLinkType().name()), TuplesKt.to("linkUri", this.$params.getLinkUri())));
                    this.label = 1;
                    if (this.this$0.ensureConnection(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        objWithContext = obj;
                        activity = (Activity) objWithContext;
                        if (activity != null) {
                            throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, new OpenIapError.DeveloperError(null, 1, null), null, "Activity not available", null, 10, null), null, 2, null);
                        }
                        LaunchExternalLinkParamsAndroid launchExternalLinkParamsAndroid = new LaunchExternalLinkParamsAndroid(this.this$0.mapBillingProgram(this.$params.getBillingProgram()), this.this$0.unwrapString(this.$params.getExternalTransactionToken()), this.this$0.mapExternalLinkLaunchMode(this.$params.getLaunchMode()), this.this$0.mapExternalLinkType(this.$params.getLinkType()), this.$params.getLinkUri());
                        this.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(launchExternalLinkParamsAndroid);
                        this.label = 3;
                        objWithContext2 = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$launchExternalLinkAndroid$1$result$1(this.this$0, activity, launchExternalLinkParamsAndroid, null), this);
                        if (objWithContext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        objWithContext2 = obj;
                    }
                    boolean zBooleanValue = ((Boolean) objWithContext2).booleanValue();
                    RnIapLog.INSTANCE.result("launchExternalLinkAndroid", Boxing.boxBoolean(zBooleanValue));
                    return Boxing.boxBoolean(zBooleanValue);
                }
                this.label = 2;
                objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$launchExternalLinkAndroid$1$activity$1(this.this$0, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                activity = (Activity) objWithContext;
                if (activity != null) {
                    throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, new OpenIapError.DeveloperError(null, 1, null), null, "Activity not available", null, 10, null), null, 2, null);
                }
                LaunchExternalLinkParamsAndroid launchExternalLinkParamsAndroid2 = new LaunchExternalLinkParamsAndroid(this.this$0.mapBillingProgram(this.$params.getBillingProgram()), this.this$0.unwrapString(this.$params.getExternalTransactionToken()), this.this$0.mapExternalLinkLaunchMode(this.$params.getLaunchMode()), this.this$0.mapExternalLinkType(this.$params.getLinkType()), this.$params.getLinkUri());
                this.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                this.L$1 = SpillingKt.nullOutSpilledVariable(launchExternalLinkParamsAndroid2);
                this.label = 3;
                objWithContext2 = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$launchExternalLinkAndroid$1$result$1(this.this$0, activity, launchExternalLinkParamsAndroid2, null), this);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                boolean zBooleanValue2 = ((Boolean) objWithContext2).booleanValue();
                RnIapLog.INSTANCE.result("launchExternalLinkAndroid", Boxing.boxBoolean(zBooleanValue2));
                return Boxing.boxBoolean(zBooleanValue2);
            } catch (Throwable th) {
                RnIapLog.INSTANCE.failure("launchExternalLinkAndroid", th);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, this.this$0.parseOpenIapError(th), null, th.getMessage(), null, 10, null), null, 2, null);
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> launchExternalLinkAndroid(NitroLaunchExternalLinkParamsAndroid params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02171(params, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$openRedeemOfferCodeAndroid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$openRedeemOfferCodeAndroid$1", f = "HybridRnIap.kt", i = {1}, l = {2118, 2123}, m = "invokeSuspend", n = {"handler"}, s = {"L$0"}, v = 1)
    static final class C02181 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        Object L$0;
        int label;

        C02181(Continuation<? super C02181> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02181(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C02181) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RnIapLog.INSTANCE.payload("openRedeemOfferCodeAndroid", null);
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new C00511(HybridRnIap.this, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    RnIapLog.INSTANCE.result("openRedeemOfferCodeAndroid", Boxing.boxBoolean(zBooleanValue));
                    return Boxing.boxBoolean(zBooleanValue);
                }
                Function1<Continuation<? super Boolean>, Object> openRedeemOfferCodeAndroid = HybridRnIap.this.getOpenIap().getMutationHandlers().getOpenRedeemOfferCodeAndroid();
                if (openRedeemOfferCodeAndroid == null) {
                    throw new OpenIapError.FeatureNotSupported(null, 1, null);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(openRedeemOfferCodeAndroid);
                this.label = 2;
                obj = openRedeemOfferCodeAndroid.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                RnIapLog.INSTANCE.result("openRedeemOfferCodeAndroid", Boxing.boxBoolean(zBooleanValue2));
                return Boxing.boxBoolean(zBooleanValue2);
            } catch (Throwable th) {
                RnIapLog.INSTANCE.failure("openRedeemOfferCodeAndroid", th);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, HybridRnIap.this.parseOpenIapError(th), null, th.getMessage(), null, 10, null), th);
            }
        }

        /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$openRedeemOfferCodeAndroid$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: HybridRnIap.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$openRedeemOfferCodeAndroid$1$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HybridRnIap this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00511(HybridRnIap hybridRnIap, Continuation<? super C00511> continuation) {
                super(2, continuation);
                this.this$0 = hybridRnIap;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00511 c00511 = new C00511(this.this$0, continuation);
                c00511.L$0 = obj;
                return c00511;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM4249constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                HybridRnIap hybridRnIap = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM4249constructorimpl = Result.m4249constructorimpl(hybridRnIap.getContext().getCurrentActivity());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                    objM4249constructorimpl = null;
                }
                Activity activity = (Activity) objM4249constructorimpl;
                if (activity == null) {
                    return null;
                }
                this.this$0.getOpenIap().setActivity(activity);
                return Unit.INSTANCE;
            }
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> openRedeemOfferCodeAndroid() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02181(null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dev.hyo.openiap.BillingProgramAndroid mapBillingProgram(BillingProgramAndroid program) {
        switch (WhenMappings.$EnumSwitchMapping$3[program.ordinal()]) {
            case 1:
                return dev.hyo.openiap.BillingProgramAndroid.Unspecified;
            case 2:
                return dev.hyo.openiap.BillingProgramAndroid.ExternalContentLink;
            case 3:
                return dev.hyo.openiap.BillingProgramAndroid.ExternalOffer;
            case 4:
                return dev.hyo.openiap.BillingProgramAndroid.ExternalPayments;
            case 5:
                return dev.hyo.openiap.BillingProgramAndroid.UserChoiceBilling;
            case 6:
                return dev.hyo.openiap.BillingProgramAndroid.BillingChoice;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dev.hyo.openiap.BillingChoiceImageLayoutAndroid mapBillingChoiceImageLayout(BillingChoiceImageLayoutAndroid layout) {
        int i = WhenMappings.$EnumSwitchMapping$4[layout.ordinal()];
        if (i == 1) {
            return dev.hyo.openiap.BillingChoiceImageLayoutAndroid.RectangularFourByOne;
        }
        if (i == 2) {
            return dev.hyo.openiap.BillingChoiceImageLayoutAndroid.RectangularThreeByOne;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return dev.hyo.openiap.BillingChoiceImageLayoutAndroid.RectangularTwoByTwo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingChoiceScreenTypeAndroid mapBillingChoiceScreenType(dev.hyo.openiap.BillingChoiceScreenTypeAndroid type) {
        int i = WhenMappings.$EnumSwitchMapping$5[type.ordinal()];
        if (i == 1) {
            return BillingChoiceScreenTypeAndroid.UNSPECIFIED;
        }
        if (i == 2) {
            return BillingChoiceScreenTypeAndroid.DEVELOPER_RENDERED;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return BillingChoiceScreenTypeAndroid.GOOGLE_RENDERED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dev.hyo.openiap.BillingChoiceScreenTypeAndroid mapBillingChoiceScreenTypeToOpenIap(BillingChoiceScreenTypeAndroid type) {
        int i = WhenMappings.$EnumSwitchMapping$6[type.ordinal()];
        if (i == 1) {
            return dev.hyo.openiap.BillingChoiceScreenTypeAndroid.Unspecified;
        }
        if (i == 2) {
            return dev.hyo.openiap.BillingChoiceScreenTypeAndroid.DeveloperRendered;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return dev.hyo.openiap.BillingChoiceScreenTypeAndroid.GoogleRendered;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dev.hyo.openiap.DeveloperBillingTypeAndroid mapDeveloperBillingType(DeveloperBillingTypeAndroid type) {
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$7[type.ordinal()];
        if (i == -1 || i == 1) {
            return null;
        }
        if (i == 2) {
            return dev.hyo.openiap.DeveloperBillingTypeAndroid.InApp;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return dev.hyo.openiap.DeveloperBillingTypeAndroid.ExternalLink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SubResponseCodeAndroid mapSubResponseCode(dev.hyo.openiap.SubResponseCodeAndroid code) {
        int i = code == null ? -1 : WhenMappings.$EnumSwitchMapping$8[code.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return SubResponseCodeAndroid.NO_APPLICABLE_SUB_RESPONSE_CODE;
        }
        if (i == 2) {
            return SubResponseCodeAndroid.PAYMENT_DECLINED_DUE_TO_INSUFFICIENT_FUNDS;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return SubResponseCodeAndroid.USER_INELIGIBLE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dev.hyo.openiap.DeveloperBillingOptionParamsAndroid mapDeveloperBillingOption(DeveloperBillingOptionParamsAndroid option) {
        dev.hyo.openiap.DeveloperBillingLaunchModeAndroid developerBillingLaunchModeAndroid;
        DeveloperBillingLaunchModeAndroid launchMode = option.getLaunchMode();
        int i = launchMode == null ? -1 : WhenMappings.$EnumSwitchMapping$9[launchMode.ordinal()];
        if (i == -1) {
            developerBillingLaunchModeAndroid = null;
        } else if (i == 1) {
            developerBillingLaunchModeAndroid = dev.hyo.openiap.DeveloperBillingLaunchModeAndroid.Unspecified;
        } else if (i == 2) {
            developerBillingLaunchModeAndroid = dev.hyo.openiap.DeveloperBillingLaunchModeAndroid.LaunchInExternalBrowserOrApp;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            developerBillingLaunchModeAndroid = dev.hyo.openiap.DeveloperBillingLaunchModeAndroid.CallerWillLaunchLink;
        }
        return new dev.hyo.openiap.DeveloperBillingOptionParamsAndroid(mapBillingProgram(option.getBillingProgram()), unwrapString(option.getExternalTransactionToken()), developerBillingLaunchModeAndroid, unwrapString(option.getLinkUri()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dev.hyo.openiap.InAppMessageCategoryAndroid mapInAppMessageCategory(InAppMessageCategoryAndroid category) {
        int i = WhenMappings.$EnumSwitchMapping$10[category.ordinal()];
        if (i == 1) {
            return dev.hyo.openiap.InAppMessageCategoryAndroid.UnknownInAppMessageCategoryId;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return dev.hyo.openiap.InAppMessageCategoryAndroid.Transactional;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InAppMessageResponseCodeAndroid mapInAppMessageResponseCode(dev.hyo.openiap.InAppMessageResponseCodeAndroid code) {
        int i = WhenMappings.$EnumSwitchMapping$11[code.ordinal()];
        if (i == 1) {
            return InAppMessageResponseCodeAndroid.NO_ACTION_NEEDED;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return InAppMessageResponseCodeAndroid.SUBSCRIPTION_STATUS_UPDATED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dev.hyo.openiap.ExternalLinkLaunchModeAndroid mapExternalLinkLaunchMode(ExternalLinkLaunchModeAndroid mode) {
        int i = WhenMappings.$EnumSwitchMapping$12[mode.ordinal()];
        if (i == 1) {
            return dev.hyo.openiap.ExternalLinkLaunchModeAndroid.Unspecified;
        }
        if (i == 2) {
            return dev.hyo.openiap.ExternalLinkLaunchModeAndroid.LaunchInExternalBrowserOrApp;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return dev.hyo.openiap.ExternalLinkLaunchModeAndroid.CallerWillLaunchLink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dev.hyo.openiap.ExternalLinkTypeAndroid mapExternalLinkType(ExternalLinkTypeAndroid type) {
        int i = WhenMappings.$EnumSwitchMapping$13[type.ordinal()];
        if (i == 1) {
            return dev.hyo.openiap.ExternalLinkTypeAndroid.Unspecified;
        }
        if (i == 2) {
            return dev.hyo.openiap.ExternalLinkTypeAndroid.LinkToDigitalContentOffer;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return dev.hyo.openiap.ExternalLinkTypeAndroid.LinkToAppDownload;
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$canPresentExternalPurchaseNoticeIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$canPresentExternalPurchaseNoticeIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01861 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C01861(Continuation<? super C01861> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C01861(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C01861) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> canPresentExternalPurchaseNoticeIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C01861(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$presentExternalPurchaseNoticeSheetIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/ExternalPurchaseNoticeResultIOS;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$presentExternalPurchaseNoticeSheetIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02211 extends SuspendLambda implements Function1<Continuation<? super ExternalPurchaseNoticeResultIOS>, Object> {
        int label;

        C02211(Continuation<? super C02211> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02211(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ExternalPurchaseNoticeResultIOS> continuation) {
            return ((C02211) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<ExternalPurchaseNoticeResultIOS> presentExternalPurchaseNoticeSheetIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02211(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$presentExternalPurchaseLinkIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/ExternalPurchaseLinkResultIOS;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$presentExternalPurchaseLinkIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02201 extends SuspendLambda implements Function1<Continuation<? super ExternalPurchaseLinkResultIOS>, Object> {
        int label;

        C02201(Continuation<? super C02201> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02201(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ExternalPurchaseLinkResultIOS> continuation) {
            return ((C02201) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<ExternalPurchaseLinkResultIOS> presentExternalPurchaseLinkIOS(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02201(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$isEligibleForExternalPurchaseCustomLinkIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$isEligibleForExternalPurchaseCustomLinkIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02131 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C02131(Continuation<? super C02131> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02131(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C02131) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<Boolean> isEligibleForExternalPurchaseCustomLinkIOS() {
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02131(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$getExternalPurchaseCustomLinkTokenIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/ExternalPurchaseCustomLinkTokenResultIOS;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$getExternalPurchaseCustomLinkTokenIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02021 extends SuspendLambda implements Function1<Continuation<? super ExternalPurchaseCustomLinkTokenResultIOS>, Object> {
        int label;

        C02021(Continuation<? super C02021> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02021(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ExternalPurchaseCustomLinkTokenResultIOS> continuation) {
            return ((C02021) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<ExternalPurchaseCustomLinkTokenResultIOS> getExternalPurchaseCustomLinkTokenIOS(ExternalPurchaseCustomLinkTokenTypeIOS tokenType) {
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02021(null), 1, null);
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$showExternalPurchaseCustomLinkNoticeIOS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/margelo/nitro/iap/ExternalPurchaseCustomLinkNoticeResultIOS;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$showExternalPurchaseCustomLinkNoticeIOS$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02271 extends SuspendLambda implements Function1<Continuation<? super ExternalPurchaseCustomLinkNoticeResultIOS>, Object> {
        int label;

        C02271(Continuation<? super C02271> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HybridRnIap.this.new C02271(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ExternalPurchaseCustomLinkNoticeResultIOS> continuation) {
            return ((C02271) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(HybridRnIap.this, new OpenIapError.FeatureNotSupported(null, 1, null), null, null, null, 14, null), null, 2, null);
        }
    }

    @Override // com.margelo.nitro.iap.HybridRnIapSpec
    public Promise<ExternalPurchaseCustomLinkNoticeResultIOS> showExternalPurchaseCustomLinkNoticeIOS(ExternalPurchaseCustomLinkNoticeTypeIOS noticeType) {
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        return Promise.Companion.async$default(Promise.INSTANCE, null, new C02271(null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OpenIapError parseOpenIapError(Throwable err) {
        while (err != null) {
            String message = err.getMessage();
            if (message == null) {
                message = "";
            }
            String str = message;
            if (StringsKt.contains((CharSequence) str, (CharSequence) "not prepared", true) || StringsKt.contains((CharSequence) str, (CharSequence) "not initialized", true)) {
                return OpenIapError.NotPrepared.INSTANCE;
            }
            if (StringsKt.contains((CharSequence) str, (CharSequence) "developer error", true) || StringsKt.contains((CharSequence) str, (CharSequence) "activity not available", true)) {
                return new OpenIapError.DeveloperError(null, 1, null);
            }
            if (StringsKt.contains((CharSequence) str, (CharSequence) "network", true)) {
                return OpenIapError.NetworkError.INSTANCE;
            }
            if (StringsKt.contains((CharSequence) str, (CharSequence) "service unavailable", true) || StringsKt.contains((CharSequence) str, (CharSequence) "billing unavailable", true)) {
                return new OpenIapError.ServiceUnavailable(null, 1, null);
            }
            err = err.getCause();
        }
        return new OpenIapError.ServiceUnavailable(null, 1, null);
    }

    static /* synthetic */ String toErrorJson$default(HybridRnIap hybridRnIap, OpenIapError openIapError, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return hybridRnIap.toErrorJson(openIapError, str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    private final String toErrorJson(OpenIapError error, String productId, String debugMessage, String messageOverride) {
        String message;
        String sku;
        String code = OpenIapError.INSTANCE.toCode(error);
        if (messageOverride != null) {
            message = !StringsKt.isBlank(messageOverride) ? messageOverride : null;
            if (message == null) {
                message = error.getMessage();
                if (message != null) {
                    message = null;
                } else {
                    message = null;
                }
                if (message == null) {
                    message = OpenIapError.INSTANCE.defaultMessage(code);
                }
            }
        } else {
            message = error.getMessage();
            if (message != null || StringsKt.isBlank(message)) {
                message = null;
            }
            if (message == null) {
                message = OpenIapError.INSTANCE.defaultMessage(code);
            }
        }
        Map<String, Object> json = error.toJSON();
        Object obj = json.get("responseCode");
        Number number = obj instanceof Number ? (Number) obj : null;
        Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
        if (productId == null) {
            Object obj2 = json.get("productId");
            sku = obj2 instanceof String ? (String) obj2 : null;
            if (sku == null) {
                if (error instanceof OpenIapError.ProductNotFound) {
                    sku = ((OpenIapError.ProductNotFound) error).getProductId();
                } else {
                    sku = error instanceof OpenIapError.SkuNotFound ? ((OpenIapError.SkuNotFound) error).getSku() : null;
                }
            }
        } else {
            sku = productId;
        }
        Object obj3 = json.get(InAppPurchaseConstants.PRODUCT_IDS);
        List list = obj3 instanceof List ? (List) obj3 : null;
        Object obj4 = json.get("productType");
        String str = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = json.get("isEmptyProductList");
        Boolean bool = obj5 instanceof Boolean ? (Boolean) obj5 : null;
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("code", code), TuplesKt.to("message", message));
        if (numValueOf != null) {
            mapMutableMapOf.put("responseCode", Integer.valueOf(numValueOf.intValue()));
        }
        if (debugMessage != null) {
            mapMutableMapOf.put("debugMessage", debugMessage);
        } else {
            Object obj6 = json.get("debugMessage");
            String str2 = obj6 instanceof String ? (String) obj6 : null;
            if (str2 != null) {
                mapMutableMapOf.put("debugMessage", str2);
            } else {
                String message2 = error.getMessage();
                if (message2 != null) {
                    mapMutableMapOf.put("debugMessage", message2);
                }
            }
        }
        if (sku != null) {
            mapMutableMapOf.put("productId", sku);
        }
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            mapMutableMapOf.put(InAppPurchaseConstants.PRODUCT_IDS, list);
        }
        if (str != null) {
            mapMutableMapOf.put("productType", str);
        }
        if (bool != null) {
            mapMutableMapOf.put("isEmptyProductList", Boolean.valueOf(bool.booleanValue()));
        }
        Object obj7 = json.get("subResponseCodeAndroid");
        String str3 = obj7 instanceof String ? (String) obj7 : null;
        if (str3 != null) {
            mapMutableMapOf.put("subResponseCodeAndroid", str3);
        }
        try {
            String string = new JSONObject(mapMutableMapOf).toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            return code + ": " + message;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r2.equals("READY_TO_CONSUME") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r2.equals("PENDING_ACKNOWLEDGMENT") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r2.equals("READY-TO-CONSUME") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return com.margelo.nitro.iap.IapkitPurchaseState.PENDING_ACKNOWLEDGMENT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return com.margelo.nitro.iap.IapkitPurchaseState.READY_TO_CONSUME;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001a, code lost:
    
        if (r2.equals("PENDING-ACKNOWLEDGMENT") == false) goto L42;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.margelo.nitro.iap.IapkitPurchaseState mapIapkitPurchaseState(java.lang.String r2) {
        /*
            r1 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toUpperCase(r0)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1791011564: goto L7c;
                case -1319484683: goto L71;
                case -591252731: goto L65;
                case -518720776: goto L59;
                case -401624177: goto L4d;
                case -203095468: goto L44;
                case 35394935: goto L38;
                case 214856680: goto L2c;
                case 659453081: goto L1e;
                case 1530196701: goto L14;
                default: goto L12;
            }
        L12:
            goto L88
        L14:
            java.lang.String r0 = "PENDING-ACKNOWLEDGMENT"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L56
            goto L88
        L1e:
            java.lang.String r0 = "CANCELED"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L28
            goto L88
        L28:
            com.margelo.nitro.iap.IapkitPurchaseState r2 = com.margelo.nitro.iap.IapkitPurchaseState.CANCELED
            goto L8a
        L2c:
            java.lang.String r0 = "CONSUMED"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L35
            goto L88
        L35:
            com.margelo.nitro.iap.IapkitPurchaseState r2 = com.margelo.nitro.iap.IapkitPurchaseState.CONSUMED
            goto L8a
        L38:
            java.lang.String r0 = "PENDING"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L41
            goto L88
        L41:
            com.margelo.nitro.iap.IapkitPurchaseState r2 = com.margelo.nitro.iap.IapkitPurchaseState.PENDING
            goto L8a
        L44:
            java.lang.String r0 = "READY_TO_CONSUME"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L85
            goto L88
        L4d:
            java.lang.String r0 = "PENDING_ACKNOWLEDGMENT"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L56
            goto L88
        L56:
            com.margelo.nitro.iap.IapkitPurchaseState r2 = com.margelo.nitro.iap.IapkitPurchaseState.PENDING_ACKNOWLEDGMENT
            goto L8a
        L59:
            java.lang.String r0 = "INAUTHENTIC"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L62
            goto L88
        L62:
            com.margelo.nitro.iap.IapkitPurchaseState r2 = com.margelo.nitro.iap.IapkitPurchaseState.INAUTHENTIC
            goto L8a
        L65:
            java.lang.String r0 = "EXPIRED"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L6e
            goto L88
        L6e:
            com.margelo.nitro.iap.IapkitPurchaseState r2 = com.margelo.nitro.iap.IapkitPurchaseState.EXPIRED
            goto L8a
        L71:
            java.lang.String r0 = "ENTITLED"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L88
            com.margelo.nitro.iap.IapkitPurchaseState r2 = com.margelo.nitro.iap.IapkitPurchaseState.ENTITLED
            goto L8a
        L7c:
            java.lang.String r0 = "READY-TO-CONSUME"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L85
            goto L88
        L85:
            com.margelo.nitro.iap.IapkitPurchaseState r2 = com.margelo.nitro.iap.IapkitPurchaseState.READY_TO_CONSUME
            goto L8a
        L88:
            com.margelo.nitro.iap.IapkitPurchaseState r2 = com.margelo.nitro.iap.IapkitPurchaseState.UNKNOWN
        L8a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.margelo.nitro.iap.HybridRnIap.mapIapkitPurchaseState(java.lang.String):com.margelo.nitro.iap.IapkitPurchaseState");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final IapStore mapIapkitStore(String storeName) {
        String upperCase = storeName.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case 62491450:
                if (upperCase.equals("APPLE")) {
                    return IapStore.APPLE;
                }
                break;
            case 1815451003:
                if (upperCase.equals("HORIZON")) {
                    return IapStore.HORIZON;
                }
                break;
            case 1934031364:
                if (upperCase.equals("AMAZON")) {
                    return IapStore.AMAZON;
                }
                break;
            case 2108052025:
                if (upperCase.equals("GOOGLE")) {
                    return IapStore.GOOGLE;
                }
                break;
        }
        return IapStore.UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PurchaseVerificationProvider mapPurchaseVerificationProvider(String providerName) {
        String upperCase = providerName.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return Intrinsics.areEqual(upperCase, "IAPKIT") ? PurchaseVerificationProvider.IAPKIT : PurchaseVerificationProvider.NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getIapkitApiKeyFromManifest() {
        try {
            ApplicationInfo applicationInfo = getContext().getPackageManager().getApplicationInfo(getContext().getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                return bundle.getString("dev.iapkit.API_KEY");
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    static /* synthetic */ NitroPurchaseResult toErrorResult$default(HybridRnIap hybridRnIap, OpenIapError openIapError, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return hybridRnIap.toErrorResult(openIapError, str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    private final NitroPurchaseResult toErrorResult(OpenIapError error, String productId, String debugMessage, String messageOverride) {
        String message;
        String str;
        String[] strArr;
        Object objM4249constructorimpl;
        dev.hyo.openiap.SubResponseCodeAndroid subResponseCodeAndroid;
        String message2;
        String code = OpenIapError.INSTANCE.toCode(error);
        if (messageOverride != null) {
            message = !StringsKt.isBlank(messageOverride) ? messageOverride : null;
            if (message == null) {
                message = error.getMessage();
                if (message != null) {
                    message = null;
                } else {
                    message = null;
                }
                if (message == null) {
                    message = OpenIapError.INSTANCE.defaultMessage(code);
                }
            }
        } else {
            message = error.getMessage();
            if (message != null || StringsKt.isBlank(message)) {
                message = null;
            }
            if (message == null) {
                message = OpenIapError.INSTANCE.defaultMessage(code);
            }
        }
        String str2 = message;
        Map<String, Object> json = error.toJSON();
        Object obj = json.get("responseCode");
        Number number = obj instanceof Number ? (Number) obj : null;
        Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
        Object obj2 = json.get("debugMessage");
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        if (productId == null) {
            Object obj3 = json.get("productId");
            String sku = obj3 instanceof String ? (String) obj3 : null;
            if (sku != null) {
                str = sku;
            } else {
                if (error instanceof OpenIapError.ProductNotFound) {
                    sku = ((OpenIapError.ProductNotFound) error).getProductId();
                } else if (error instanceof OpenIapError.SkuNotFound) {
                    sku = ((OpenIapError.SkuNotFound) error).getSku();
                } else {
                    str = null;
                }
                str = sku;
            }
        } else {
            str = productId;
        }
        Object obj4 = json.get(InAppPurchaseConstants.PRODUCT_IDS);
        Iterable iterable = obj4 instanceof Iterable ? (Iterable) obj4 : null;
        if (iterable != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj5 : iterable) {
                if (obj5 instanceof String) {
                    arrayList.add(obj5);
                }
            }
            strArr = (String[]) arrayList.toArray(new String[0]);
        } else {
            strArr = null;
        }
        Object obj6 = json.get("subResponseCodeAndroid");
        String str4 = obj6 instanceof String ? (String) obj6 : null;
        if (str4 != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                HybridRnIap hybridRnIap = this;
                objM4249constructorimpl = Result.m4249constructorimpl(dev.hyo.openiap.SubResponseCodeAndroid.INSTANCE.fromJson(str4));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                objM4249constructorimpl = null;
            }
            subResponseCodeAndroid = (dev.hyo.openiap.SubResponseCodeAndroid) objM4249constructorimpl;
        } else {
            subResponseCodeAndroid = null;
        }
        double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : -1.0d;
        if (debugMessage == null) {
            message2 = str3 == null ? error.getMessage() : str3;
        } else {
            message2 = debugMessage;
        }
        Object obj7 = json.get("productType");
        String str5 = obj7 instanceof String ? (String) obj7 : null;
        Object obj8 = json.get("isEmptyProductList");
        return new NitroPurchaseResult(dDoubleValue, message2, code, str2, null, str, strArr, str5, obj8 instanceof Boolean ? (Boolean) obj8 : null, mapSubResponseCode(subResponseCodeAndroid));
    }
}
