package com.margelo.nitro.iap;

import android.app.Activity;
import com.facebook.internal.FacebookRequestErrorClassification;
import dev.hyo.openiap.OpenIapError;
import dev.hyo.openiap.OpenIapModule;
import dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener;
import dev.hyo.openiap.listener.OpenIapPurchaseErrorListener;
import dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener;
import dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: HybridRnIap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$initConnection$performInit$1", f = "HybridRnIap.kt", i = {1}, l = {FacebookRequestErrorClassification.EC_INVALID_TOKEN, 344}, m = "invokeSuspend", n = {"openIapConfig"}, s = {"L$0"}, v = 1)
final class HybridRnIap$initConnection$performInit$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ InitConnectionConfig $configValue;
    Object L$0;
    int label;
    final /* synthetic */ HybridRnIap this$0;

    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[dev.hyo.openiap.ProductType.values().length];
            try {
                iArr[dev.hyo.openiap.ProductType.InApp.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[dev.hyo.openiap.ProductType.Subs.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AlternativeBillingModeAndroid.values().length];
            try {
                iArr2[AlternativeBillingModeAndroid.USER_CHOICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AlternativeBillingModeAndroid.ALTERNATIVE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HybridRnIap$initConnection$performInit$1(InitConnectionConfig initConnectionConfig, HybridRnIap hybridRnIap, Continuation<? super HybridRnIap$initConnection$performInit$1> continuation) {
        super(1, continuation);
        this.$configValue = initConnectionConfig;
        this.this$0 = hybridRnIap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HybridRnIap$initConnection$performInit$1(this.$configValue, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((HybridRnIap$initConnection$performInit$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f A[Catch: Exception -> 0x0188, TRY_ENTER, TryCatch #4 {Exception -> 0x0188, blocks: (B:61:0x013f, B:62:0x0165, B:63:0x0166, B:64:0x0186, B:65:0x0187, B:32:0x00cc, B:34:0x00d0, B:43:0x00ed, B:45:0x00f3, B:47:0x00f9, B:49:0x00ff, B:51:0x0105, B:41:0x00e8, B:42:0x00eb, B:37:0x00da, B:7:0x001b, B:57:0x0132, B:54:0x010c), top: B:83:0x0011, inners: #6 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objWithContext;
        dev.hyo.openiap.InitConnectionConfig initConnectionConfig;
        Object objWithContext2;
        dev.hyo.openiap.AlternativeBillingModeAndroid alternativeBillingModeAndroid;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    try {
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                                objWithContext = obj;
                            } else {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                objWithContext2 = obj;
                            }
                            if (((Boolean) objWithContext2).booleanValue()) {
                                OpenIapError.InitConnection initConnection = OpenIapError.InitConnection.INSTANCE;
                                RnIapLog.INSTANCE.failure("initConnection.native", new Exception(initConnection.getMessage()));
                                throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, initConnection, null, null, "Failed to initialize connection", 6, null), null, 2, null);
                            }
                            return Boxing.boxBoolean(true);
                        }
                        ResultKt.throwOnFailure(obj);
                        RnIapLog.INSTANCE.payload("initConnection", this.$configValue);
                        if (this.this$0.isInitialized) {
                            return Boxing.boxBoolean(true);
                        }
                        this.label = 1;
                        objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.this$0, null), this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!this.this$0.listenersAttached) {
                            RnIapLog.INSTANCE.payload("listeners.attach", null);
                            OpenIapModule openIap = this.this$0.getOpenIap();
                            final HybridRnIap hybridRnIap = this.this$0;
                            openIap.addPurchaseUpdateListener(new OpenIapPurchaseUpdateListener() { // from class: com.margelo.nitro.iap.HybridRnIap$initConnection$performInit$1$$ExternalSyntheticLambda0
                                @Override // dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener
                                public final void onPurchaseUpdated(dev.hyo.openiap.Purchase purchase) {
                                    HybridRnIap$initConnection$performInit$1.invokeSuspend$lambda$0(hybridRnIap, purchase);
                                }
                            });
                            OpenIapModule openIap2 = this.this$0.getOpenIap();
                            final HybridRnIap hybridRnIap2 = this.this$0;
                            openIap2.addPurchaseErrorListener(new OpenIapPurchaseErrorListener() { // from class: com.margelo.nitro.iap.HybridRnIap$initConnection$performInit$1$$ExternalSyntheticLambda1
                                @Override // dev.hyo.openiap.listener.OpenIapPurchaseErrorListener
                                public final void onPurchaseError(OpenIapError openIapError) {
                                    HybridRnIap$initConnection$performInit$1.invokeSuspend$lambda$1(hybridRnIap2, openIapError);
                                }
                            });
                            OpenIapModule openIap3 = this.this$0.getOpenIap();
                            final HybridRnIap hybridRnIap3 = this.this$0;
                            openIap3.addUserChoiceBillingListener(new OpenIapUserChoiceBillingListener() { // from class: com.margelo.nitro.iap.HybridRnIap$initConnection$performInit$1$$ExternalSyntheticLambda2
                                @Override // dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener
                                public final void onUserChoiceBilling(dev.hyo.openiap.UserChoiceBillingDetails userChoiceBillingDetails) {
                                    HybridRnIap$initConnection$performInit$1.invokeSuspend$lambda$2(hybridRnIap3, userChoiceBillingDetails);
                                }
                            });
                            OpenIapModule openIap4 = this.this$0.getOpenIap();
                            final HybridRnIap hybridRnIap4 = this.this$0;
                            openIap4.addDeveloperProvidedBillingListener(new OpenIapDeveloperProvidedBillingListener() { // from class: com.margelo.nitro.iap.HybridRnIap$initConnection$performInit$1$$ExternalSyntheticLambda3
                                @Override // dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener
                                public final void onDeveloperProvidedBilling(dev.hyo.openiap.DeveloperProvidedBillingDetailsAndroid developerProvidedBillingDetailsAndroid) {
                                    HybridRnIap$initConnection$performInit$1.invokeSuspend$lambda$3(hybridRnIap4, developerProvidedBillingDetailsAndroid);
                                }
                            });
                            this.this$0.listenersAttached = true;
                            RnIapLog.INSTANCE.result("listeners.attach", "attached");
                        }
                        InitConnectionConfig initConnectionConfig2 = this.$configValue;
                        if (initConnectionConfig2 != null) {
                            HybridRnIap hybridRnIap5 = this.this$0;
                            AlternativeBillingModeAndroid alternativeBillingModeAndroid2 = initConnectionConfig2.getAlternativeBillingModeAndroid();
                            int i2 = alternativeBillingModeAndroid2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[alternativeBillingModeAndroid2.ordinal()];
                            if (i2 == 1) {
                                alternativeBillingModeAndroid = dev.hyo.openiap.AlternativeBillingModeAndroid.UserChoice;
                            } else {
                                alternativeBillingModeAndroid = i2 != 2 ? null : dev.hyo.openiap.AlternativeBillingModeAndroid.AlternativeOnly;
                            }
                            BillingProgramAndroid enableBillingProgramAndroid = initConnectionConfig2.getEnableBillingProgramAndroid();
                            dev.hyo.openiap.BillingProgramAndroid billingProgramAndroidMapBillingProgram = enableBillingProgramAndroid != null ? hybridRnIap5.mapBillingProgram(enableBillingProgramAndroid) : null;
                            BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid = initConnectionConfig2.getBillingChoiceScreenTypeAndroid();
                            initConnectionConfig = new dev.hyo.openiap.InitConnectionConfig(alternativeBillingModeAndroid, billingChoiceScreenTypeAndroid != null ? hybridRnIap5.mapBillingChoiceScreenTypeToOpenIap(billingChoiceScreenTypeAndroid) : null, billingProgramAndroidMapBillingProgram);
                        } else {
                            initConnectionConfig = null;
                        }
                        RnIapLog.INSTANCE.payload("initConnection.native", initConnectionConfig);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(initConnectionConfig);
                        this.label = 2;
                        objWithContext2 = BuildersKt.withContext(Dispatchers.getMain(), new HybridRnIap$initConnection$performInit$1$ok$1(this.this$0, initConnectionConfig, null), this);
                        if (objWithContext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objWithContext2).booleanValue()) {
                            OpenIapError.InitConnection initConnection2 = OpenIapError.InitConnection.INSTANCE;
                            RnIapLog.INSTANCE.failure("initConnection.native", new Exception(initConnection2.getMessage()));
                            throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, initConnection2, null, null, "Failed to initialize connection", 6, null), null, 2, null);
                        }
                        return Boxing.boxBoolean(true);
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Throwable th) {
                        this.this$0.listenersAttached = false;
                        OpenIapError.InitConnection initConnection3 = OpenIapError.InitConnection.INSTANCE;
                        String message = th.getMessage();
                        if (message == null) {
                            message = th.getClass().getName();
                        }
                        String str = message;
                        RnIapLog.INSTANCE.failure("initConnection.listeners", th);
                        OpenIapException openIapException = new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, initConnection3, null, str, "Failed to register billing listeners: " + str, 2, null), null, 2, null);
                        this.this$0.isInitialized = false;
                        throw openIapException;
                    }
                    ((Result) objWithContext).getValue();
                } catch (Exception e2) {
                    RnIapLog.INSTANCE.failure("initConnection", e2);
                    throw e2;
                }
            } catch (CancellationException e3) {
                throw e3;
            } catch (Throwable th2) {
                OpenIapError.InitConnection initConnection4 = OpenIapError.InitConnection.INSTANCE;
                RnIapLog.INSTANCE.failure("initConnection.native", th2);
                throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, initConnection4, null, th2.getMessage(), th2.getMessage(), 2, null), null, 2, null);
            }
        } catch (CancellationException e4) {
            throw e4;
        } catch (Throwable th3) {
            OpenIapError.InitConnection initConnection5 = OpenIapError.InitConnection.INSTANCE;
            String message2 = th3.getMessage();
            if (message2 == null) {
                message2 = th3.getClass().getName();
            }
            String str2 = message2;
            RnIapLog.INSTANCE.failure("initConnection.setActivity", th3);
            throw new OpenIapException(HybridRnIap.toErrorJson$default(this.this$0, initConnection5, null, str2, "Failed to set activity: " + str2, 2, null), null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIap$initConnection$performInit$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000f\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Landroid/app/Activity;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$initConnection$performInit$1$1", f = "HybridRnIap.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Activity>>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HybridRnIap this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(HybridRnIap hybridRnIap, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = hybridRnIap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Activity>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            HybridRnIap hybridRnIap2 = this.this$0;
            if (Result.m4256isSuccessimpl(objM4249constructorimpl)) {
                Activity activity = (Activity) objM4249constructorimpl;
                if (activity != null) {
                    RnIapLog.INSTANCE.debug("Activity available: " + activity.getClass().getName());
                    hybridRnIap2.getOpenIap().setActivity(activity);
                } else {
                    RnIapLog.INSTANCE.warn("Activity is null during initConnection");
                }
            }
            if (Result.m4252exceptionOrNullimpl(objM4249constructorimpl) != null) {
                RnIapLog.INSTANCE.warn("Activity not available during initConnection - OpenIAP will use Context");
            }
            return Result.m4248boximpl(objM4249constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(HybridRnIap hybridRnIap, dev.hyo.openiap.Purchase purchase) {
        Object objM4249constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            RnIapLog.INSTANCE.result("purchaseUpdatedListener", MapsKt.mapOf(TuplesKt.to("productId", purchase.getProductId())));
            hybridRnIap.sendPurchaseUpdate(hybridRnIap.convertToNitroPurchase(purchase));
            objM4249constructorimpl = Result.m4249constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(objM4249constructorimpl);
        if (thM4252exceptionOrNullimpl != null) {
            RnIapLog.INSTANCE.failure("purchaseUpdatedListener", thM4252exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(HybridRnIap hybridRnIap, OpenIapError openIapError) {
        Object objM4249constructorimpl;
        String code = OpenIapError.INSTANCE.toCode(openIapError);
        String message = openIapError.getMessage();
        if (message == null) {
            message = OpenIapError.INSTANCE.defaultMessage(code);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RnIapLog.INSTANCE.result("purchaseErrorListener", MapsKt.mapOf(TuplesKt.to("code", code), TuplesKt.to("message", message)));
            hybridRnIap.sendPurchaseError(HybridRnIap.toErrorResult$default(hybridRnIap, openIapError, null, null, null, 14, null));
            objM4249constructorimpl = Result.m4249constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(objM4249constructorimpl);
        if (thM4252exceptionOrNullimpl != null) {
            RnIapLog.INSTANCE.failure("purchaseErrorListener", thM4252exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2(HybridRnIap hybridRnIap, dev.hyo.openiap.UserChoiceBillingDetails userChoiceBillingDetails) {
        Object objM4249constructorimpl;
        Object objM4249constructorimpl2;
        Object objM4249constructorimpl3;
        ProductType productType;
        ArrayList arrayList;
        try {
            Result.Companion companion = Result.INSTANCE;
            RnIapLog.INSTANCE.result("userChoiceBillingListener", MapsKt.mapOf(TuplesKt.to("products", userChoiceBillingDetails.getProducts()), TuplesKt.to("token", userChoiceBillingDetails.getExternalTransactionToken())));
            Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_.Second second = null;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                Object objInvoke = userChoiceBillingDetails.getClass().getMethod("getOriginalExternalTransactionId", new Class[0]).invoke(userChoiceBillingDetails, new Object[0]);
                objM4249constructorimpl2 = Result.m4249constructorimpl(objInvoke instanceof String ? (String) objInvoke : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl2)) {
                objM4249constructorimpl2 = null;
            }
            String str = (String) objM4249constructorimpl2;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Object objInvoke2 = userChoiceBillingDetails.getClass().getMethod("getProductDetailsAndroid", new Class[0]).invoke(userChoiceBillingDetails, new Object[0]);
                List list = objInvoke2 instanceof List ? (List) objInvoke2 : null;
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        dev.hyo.openiap.DeveloperProvidedBillingProductAndroid developerProvidedBillingProductAndroid = obj instanceof dev.hyo.openiap.DeveloperProvidedBillingProductAndroid ? (dev.hyo.openiap.DeveloperProvidedBillingProductAndroid) obj : null;
                        if (developerProvidedBillingProductAndroid != null) {
                            arrayList2.add(developerProvidedBillingProductAndroid);
                        }
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = null;
                }
                objM4249constructorimpl3 = Result.m4249constructorimpl(arrayList);
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.INSTANCE;
                objM4249constructorimpl3 = Result.m4249constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl3)) {
                objM4249constructorimpl3 = null;
            }
            List list2 = (List) objM4249constructorimpl3;
            String externalTransactionToken = userChoiceBillingDetails.getExternalTransactionToken();
            Variant_NullType_String variant_NullType_StringWrapVariant = hybridRnIap.wrapVariant(str);
            if (list2 != null) {
                List<dev.hyo.openiap.DeveloperProvidedBillingProductAndroid> list3 = list2;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (dev.hyo.openiap.DeveloperProvidedBillingProductAndroid developerProvidedBillingProductAndroid2 : list3) {
                    String id = developerProvidedBillingProductAndroid2.getId();
                    Variant_NullType_String variant_NullType_StringWrapVariant2 = hybridRnIap.wrapVariant(developerProvidedBillingProductAndroid2.getOfferToken());
                    int i = WhenMappings.$EnumSwitchMapping$0[developerProvidedBillingProductAndroid2.getType().ordinal()];
                    if (i == 1) {
                        productType = ProductType.IN_APP;
                    } else {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        productType = ProductType.SUBS;
                    }
                    arrayList3.add(new DeveloperProvidedBillingProductAndroid(id, variant_NullType_StringWrapVariant2, productType));
                }
                DeveloperProvidedBillingProductAndroid[] developerProvidedBillingProductAndroidArr = (DeveloperProvidedBillingProductAndroid[]) arrayList3.toArray(new DeveloperProvidedBillingProductAndroid[0]);
                if (developerProvidedBillingProductAndroidArr != null) {
                    second = new Variant_NullType_Array_DeveloperProvidedBillingProductAndroid_.Second(developerProvidedBillingProductAndroidArr);
                }
            }
            hybridRnIap.sendUserChoiceBilling(new UserChoiceBillingDetails(externalTransactionToken, variant_NullType_StringWrapVariant, second, (String[]) userChoiceBillingDetails.getProducts().toArray(new String[0])));
            objM4249constructorimpl = Result.m4249constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(objM4249constructorimpl);
        if (thM4252exceptionOrNullimpl != null) {
            RnIapLog.INSTANCE.failure("userChoiceBillingListener", thM4252exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3(HybridRnIap hybridRnIap, dev.hyo.openiap.DeveloperProvidedBillingDetailsAndroid developerProvidedBillingDetailsAndroid) {
        Object objM4249constructorimpl;
        ProductType productType;
        try {
            Result.Companion companion = Result.INSTANCE;
            RnIapLog.INSTANCE.result("developerProvidedBillingListener", MapsKt.mapOf(TuplesKt.to("productCount", Integer.valueOf(developerProvidedBillingDetailsAndroid.getProducts().size()))));
            Variant_NullType_String variant_NullType_StringWrapVariant = hybridRnIap.wrapVariant(developerProvidedBillingDetailsAndroid.getExternalTransactionToken());
            Variant_NullType_String variant_NullType_StringWrapVariant2 = hybridRnIap.wrapVariant(developerProvidedBillingDetailsAndroid.getLinkUri());
            Variant_NullType_String variant_NullType_StringWrapVariant3 = hybridRnIap.wrapVariant(developerProvidedBillingDetailsAndroid.getOriginalExternalTransactionId());
            List<dev.hyo.openiap.DeveloperProvidedBillingProductAndroid> products = developerProvidedBillingDetailsAndroid.getProducts();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(products, 10));
            for (dev.hyo.openiap.DeveloperProvidedBillingProductAndroid developerProvidedBillingProductAndroid : products) {
                String id = developerProvidedBillingProductAndroid.getId();
                Variant_NullType_String variant_NullType_StringWrapVariant4 = hybridRnIap.wrapVariant(developerProvidedBillingProductAndroid.getOfferToken());
                int i = WhenMappings.$EnumSwitchMapping$0[developerProvidedBillingProductAndroid.getType().ordinal()];
                if (i == 1) {
                    productType = ProductType.IN_APP;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    productType = ProductType.SUBS;
                }
                arrayList.add(new DeveloperProvidedBillingProductAndroid(id, variant_NullType_StringWrapVariant4, productType));
            }
            hybridRnIap.sendDeveloperProvidedBilling(new DeveloperProvidedBillingDetailsAndroid(variant_NullType_StringWrapVariant, variant_NullType_StringWrapVariant2, variant_NullType_StringWrapVariant3, (DeveloperProvidedBillingProductAndroid[]) arrayList.toArray(new DeveloperProvidedBillingProductAndroid[0])));
            objM4249constructorimpl = Result.m4249constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(objM4249constructorimpl);
        if (thM4252exceptionOrNullimpl != null) {
            RnIapLog.INSTANCE.failure("developerProvidedBillingListener", thM4252exceptionOrNullimpl);
        }
    }
}
