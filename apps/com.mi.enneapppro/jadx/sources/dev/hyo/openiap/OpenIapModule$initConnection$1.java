package dev.hyo.openiap;

import com.android.billingclient.api.BillingClient;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import dev.hyo.openiap.helpers.CommonHelpersKt;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "config", "Ldev/hyo/openiap/InitConnectionConfig;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$initConnection$1", f = "OpenIapModule.kt", i = {0}, l = {531}, m = "invokeSuspend", n = {"config"}, s = {"L$0"})
final class OpenIapModule$initConnection$1 extends SuspendLambda implements Function2<InitConnectionConfig, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$initConnection$1(OpenIapModule openIapModule, Continuation<? super OpenIapModule$initConnection$1> continuation) {
        super(2, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenIapModule$initConnection$1 openIapModule$initConnection$1 = new OpenIapModule$initConnection$1(this.this$0, continuation);
        openIapModule$initConnection$1.L$0 = obj;
        return openIapModule$initConnection$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InitConnectionConfig initConnectionConfig, Continuation<? super Boolean> continuation) {
        return ((OpenIapModule$initConnection$1) create(initConnectionConfig, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$initConnection$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$initConnection$1$1", f = "OpenIapModule.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {589, 708}, m = "invokeSuspend", n = {"$this$withContext", ViewProps.START, "attempt", "$this$withContext", ViewProps.START, "attempt", "connectionConfiguration", "availability", "client", "previousClient", "replacedOperationFailures", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "startResult", "installed"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ InitConnectionConfig $config;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        final /* synthetic */ OpenIapModule this$0;

        /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$initConnection$1$1$WhenMappings */
        /* JADX INFO: compiled from: OpenIapModule.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[AlternativeBillingMode.values().length];
                try {
                    iArr[AlternativeBillingMode.NONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AlternativeBillingMode.USER_CHOICE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AlternativeBillingMode.ALTERNATIVE_ONLY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[AlternativeBillingModeAndroid.values().length];
                try {
                    iArr2[AlternativeBillingModeAndroid.None.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[AlternativeBillingModeAndroid.UserChoice.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[AlternativeBillingModeAndroid.AlternativeOnly.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OpenIapModule openIapModule, InitConnectionConfig initConnectionConfig, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = openIapModule;
            this.$config = initConnectionConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$config, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:106:0x01fd  */
        /* JADX WARN: Code duplicated, block: B:161:0x037e  */
        /* JADX WARN: Code duplicated, block: B:162:0x0386  */
        /* JADX WARN: Code duplicated, block: B:66:0x010e A[Catch: all -> 0x03c1, TryCatch #0 {, blocks: (B:12:0x0067, B:14:0x006d, B:16:0x0073, B:19:0x0079, B:21:0x0080, B:25:0x008b, B:36:0x00b1, B:38:0x00bd, B:40:0x00c3, B:42:0x00cd, B:46:0x00db, B:57:0x00f8, B:59:0x0100, B:61:0x0106, B:67:0x0110, B:66:0x010e, B:47:0x00de, B:48:0x00e3, B:49:0x00e4, B:51:0x00e9, B:53:0x00ef, B:55:0x00f3, B:56:0x00f6, B:173:0x03b9, B:174:0x03c0, B:27:0x0091, B:31:0x00a3, B:32:0x00a6, B:33:0x00ab, B:34:0x00ac, B:35:0x00af), top: B:178:0x0067 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x016b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AlternativeBillingModeAndroid alternativeBillingModeAndroid;
            AlternativeBillingMode alternativeBillingMode;
            BillingChoiceScreenTypeAndroid billingChoiceScreenTypeAndroid;
            OpenIapModule.ConnectionStart connectionStart;
            Object objM4249constructorimpl;
            BillingClient billingClient;
            Triple triple;
            Object objM4249constructorimpl2;
            Result resultM4248boximpl;
            Object objWithTimeoutOrNull;
            OpenIapModule.ConnectionAttempt connectionAttempt;
            List<Function0<Unit>> listEmptyList;
            Object objWithTimeoutOrNull2;
            Boolean bool;
            boolean zBooleanValue;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objWithTimeoutOrNull2 = obj;
                    Boolean bool2 = (Boolean) objWithTimeoutOrNull2;
                    return Boxing.boxBoolean(bool2 != null ? bool2.booleanValue() : false);
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                BillingClient billingClient2 = (BillingClient) this.L$5;
                connectionAttempt = (OpenIapModule.ConnectionAttempt) this.L$2;
                ResultKt.throwOnFailure(obj);
                billingClient = billingClient2;
                objWithTimeoutOrNull = obj;
                bool = (Boolean) objWithTimeoutOrNull;
                if (bool == null) {
                    this.this$0.finishConnectionAttempt(connectionAttempt, billingClient, false);
                    zBooleanValue = false;
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                return Boxing.boxBoolean(zBooleanValue);
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.this$0.connectionLifecycleLock;
            OpenIapModule openIapModule = this.this$0;
            InitConnectionConfig initConnectionConfig = this.$config;
            synchronized (obj2) {
                BillingClient billingClient3 = openIapModule.billingClient;
                if (billingClient3 != null && billingClient3.isReady()) {
                    return Boxing.boxBoolean(true);
                }
                OpenIapModule.ConnectionAttempt connectionAttempt2 = openIapModule.connectionAttempt;
                if (connectionAttempt2 == null) {
                    if (initConnectionConfig == null || (alternativeBillingModeAndroid = initConnectionConfig.getAlternativeBillingModeAndroid()) == null) {
                        int i2 = WhenMappings.$EnumSwitchMapping$0[openIapModule.defaultAlternativeBillingMode.ordinal()];
                        if (i2 == 1) {
                            alternativeBillingModeAndroid = AlternativeBillingModeAndroid.None;
                        } else if (i2 == 2) {
                            alternativeBillingModeAndroid = AlternativeBillingModeAndroid.UserChoice;
                        } else {
                            if (i2 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            alternativeBillingModeAndroid = AlternativeBillingModeAndroid.AlternativeOnly;
                        }
                    }
                    Set set = CollectionsKt.toSet(openIapModule.pendingBillingPrograms);
                    Set<BillingProgramAndroid> setResolveBillingProgramsForConnection = CommonHelpersKt.resolveBillingProgramsForConnection(set, initConnectionConfig != null ? initConnectionConfig.getEnableBillingProgramAndroid() : null);
                    if (CommonHelpersKt.hasLegacyBillingProgramConflict(alternativeBillingModeAndroid, setResolveBillingProgramsForConnection)) {
                        throw new OpenIapError.DeveloperError("alternativeBillingModeAndroid conflicts with enableBillingProgramAndroid");
                    }
                    int i3 = WhenMappings.$EnumSwitchMapping$1[alternativeBillingModeAndroid.ordinal()];
                    if (i3 == 1) {
                        if ((initConnectionConfig != null ? initConnectionConfig.getEnableBillingProgramAndroid() : null) == BillingProgramAndroid.UserChoiceBilling) {
                            alternativeBillingMode = AlternativeBillingMode.USER_CHOICE;
                        } else {
                            alternativeBillingMode = AlternativeBillingMode.NONE;
                        }
                    } else if (i3 == 2) {
                        alternativeBillingMode = AlternativeBillingMode.USER_CHOICE;
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        alternativeBillingMode = AlternativeBillingMode.ALTERNATIVE_ONLY;
                    }
                    Set set2 = CollectionsKt.toSet(setResolveBillingProgramsForConnection);
                    if (initConnectionConfig != null && (billingChoiceScreenTypeAndroid = initConnectionConfig.getBillingChoiceScreenTypeAndroid()) != null) {
                        if (billingChoiceScreenTypeAndroid == BillingChoiceScreenTypeAndroid.Unspecified) {
                            billingChoiceScreenTypeAndroid = null;
                        }
                        if (billingChoiceScreenTypeAndroid == null) {
                            billingChoiceScreenTypeAndroid = BillingChoiceScreenTypeAndroid.GoogleRendered;
                        }
                    } else {
                        billingChoiceScreenTypeAndroid = BillingChoiceScreenTypeAndroid.GoogleRendered;
                    }
                    OpenIapModule.ConnectionAttempt connectionAttempt3 = new OpenIapModule.ConnectionAttempt(openIapModule.connectionGeneration, new OpenIapModule.BillingConnectionConfiguration(alternativeBillingMode, set2, billingChoiceScreenTypeAndroid), set, null, 8, null);
                    openIapModule.connectionAttempt = connectionAttempt3;
                    connectionStart = new OpenIapModule.ConnectionStart(connectionAttempt3, true);
                } else {
                    connectionStart = new OpenIapModule.ConnectionStart(connectionAttempt2, false);
                }
                OpenIapModule.ConnectionStart connectionStart2 = connectionStart;
                OpenIapModule.ConnectionAttempt attempt = connectionStart2.getAttempt();
                if (!connectionStart2.isOwner()) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(connectionStart2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(attempt);
                    this.label = 1;
                    objWithTimeoutOrNull2 = TimeoutKt.withTimeoutOrNull(15000L, new C00581(attempt, null), this);
                    if (objWithTimeoutOrNull2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Boolean bool3 = (Boolean) objWithTimeoutOrNull2;
                    return Boxing.boxBoolean(bool3 != null ? bool3.booleanValue() : false);
                }
                OpenIapModule.BillingConnectionConfiguration configuration = attempt.getConfiguration();
                GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
                Intrinsics.checkNotNullExpressionValue(googleApiAvailability, "getInstance(...)");
                if (googleApiAvailability.isGooglePlayServicesAvailable(this.this$0.context) != 0) {
                    this.this$0.finishConnectionAttempt(attempt, null, false);
                    return Boxing.boxBoolean(false);
                }
                OpenIapModule openIapModule2 = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM4249constructorimpl = Result.m4249constructorimpl(openIapModule2.buildBillingClient(configuration, attempt.getGeneration()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
                }
                OpenIapModule openIapModule3 = this.this$0;
                Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(objM4249constructorimpl);
                if (thM4252exceptionOrNullimpl == null) {
                    billingClient = (BillingClient) objM4249constructorimpl;
                    Object obj3 = this.this$0.connectionLifecycleLock;
                    OpenIapModule openIapModule4 = this.this$0;
                    synchronized (obj3) {
                        if (CommonHelpersKt.isConnectionAttemptCurrent(openIapModule4.connectionGeneration, attempt.getGeneration(), openIapModule4.connectionAttempt == attempt, true)) {
                            BillingClient billingClientReplaceBillingClientLocked = openIapModule4.replaceBillingClientLocked(billingClient);
                            if (billingClientReplaceBillingClientLocked == null) {
                                listEmptyList = null;
                            } else {
                                BillingClient billingClient4 = billingClientReplaceBillingClientLocked != billingClient ? billingClientReplaceBillingClientLocked : null;
                                if (billingClient4 != null) {
                                    listEmptyList = openIapModule4.activeOperations.invalidate(billingClient4, new Function0() { // from class: dev.hyo.openiap.OpenIapModule$initConnection$1$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return OpenIapModule$initConnection$1.AnonymousClass1.invokeSuspend$lambda$8$lambda$7$lambda$6();
                                        }
                                    });
                                } else {
                                    listEmptyList = null;
                                }
                            }
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            triple = new Triple(Boxing.boxBoolean(true), billingClientReplaceBillingClientLocked, listEmptyList);
                        } else {
                            triple = new Triple(Boxing.boxBoolean(false), null, CollectionsKt.emptyList());
                        }
                    }
                    boolean zBooleanValue2 = ((Boolean) triple.component1()).booleanValue();
                    BillingClient billingClient5 = (BillingClient) triple.component2();
                    List list = (List) triple.component3();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                    if (!zBooleanValue2) {
                        billingClient.endConnection();
                        attempt.getCompletion().complete(Boxing.boxBoolean(false));
                        return Boxing.boxBoolean(false);
                    }
                    if (billingClient5 != null) {
                        BillingClient billingClient6 = billingClient5 != billingClient ? billingClient5 : null;
                        if (billingClient6 != null) {
                            this.this$0.failPurchaseCallbackForClient(billingClient6, new OpenIapError.ServiceDisconnected("Billing client was replaced during purchase"));
                            billingClient6.endConnection();
                        }
                    }
                    if (billingClient.isReady()) {
                        this.this$0.finishConnectionAttempt(attempt, billingClient, true);
                        return Boxing.boxBoolean(true);
                    }
                    OpenIapModule$initConnection$1$1$listener$1 openIapModule$initConnection$1$1$listener$1 = new OpenIapModule$initConnection$1$1$listener$1(this.this$0, attempt, billingClient);
                    Object obj4 = this.this$0.connectionLifecycleLock;
                    OpenIapModule openIapModule5 = this.this$0;
                    synchronized (obj4) {
                        if (CommonHelpersKt.isConnectionAttemptCurrent(openIapModule5.connectionGeneration, attempt.getGeneration(), openIapModule5.connectionAttempt == attempt, openIapModule5.billingClient == billingClient)) {
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                billingClient.startConnection(openIapModule$initConnection$1$1$listener$1);
                                objM4249constructorimpl2 = Result.m4249constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.INSTANCE;
                                objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th2));
                            }
                            resultM4248boximpl = Result.m4248boximpl(objM4249constructorimpl2);
                        } else {
                            resultM4248boximpl = null;
                        }
                    }
                    if (resultM4248boximpl == null) {
                        billingClient.endConnection();
                        attempt.getCompletion().complete(Boxing.boxBoolean(false));
                        return Boxing.boxBoolean(false);
                    }
                    Object value = resultM4248boximpl.getValue();
                    OpenIapModule openIapModule6 = this.this$0;
                    Throwable thM4252exceptionOrNullimpl2 = Result.m4252exceptionOrNullimpl(value);
                    if (thM4252exceptionOrNullimpl2 != null) {
                        OpenIapLog.INSTANCE.warn("Billing startConnection failed: " + thM4252exceptionOrNullimpl2.getMessage(), "OpenIapModule");
                        openIapModule6.finishConnectionAttempt(attempt, billingClient, false);
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(connectionStart2);
                    this.L$2 = attempt;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(configuration);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(googleApiAvailability);
                    this.L$5 = billingClient;
                    this.L$6 = SpillingKt.nullOutSpilledVariable(billingClient5);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(openIapModule$initConnection$1$1$listener$1);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(resultM4248boximpl);
                    this.Z$0 = zBooleanValue2;
                    this.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(15000L, new OpenIapModule$initConnection$1$1$connected$1(attempt, null), this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    connectionAttempt = attempt;
                    bool = (Boolean) objWithTimeoutOrNull;
                    if (bool == null) {
                        this.this$0.finishConnectionAttempt(connectionAttempt, billingClient, false);
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = bool.booleanValue();
                    }
                    return Boxing.boxBoolean(zBooleanValue);
                }
                OpenIapLog.INSTANCE.warn("Failed to build BillingClient: " + thM4252exceptionOrNullimpl.getMessage(), "OpenIapModule");
                openIapModule3.finishConnectionAttempt(attempt, null, false);
                return Boxing.boxBoolean(false);
            }
        }

        /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$initConnection$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: OpenIapModule.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$initConnection$1$1$1", f = "OpenIapModule.kt", i = {}, l = {590}, m = "invokeSuspend", n = {}, s = {})
        static final class C00581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ OpenIapModule.ConnectionAttempt $attempt;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00581(OpenIapModule.ConnectionAttempt connectionAttempt, Continuation<? super C00581> continuation) {
                super(2, continuation);
                this.$attempt = connectionAttempt;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00581(this.$attempt, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((C00581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = this.$attempt.getCompletion().await(this);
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final OpenIapError invokeSuspend$lambda$8$lambda$7$lambda$6() {
            return new OpenIapError.ServiceDisconnected("Billing client was replaced");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InitConnectionConfig initConnectionConfig = (InitConnectionConfig) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(initConnectionConfig);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, initConnectionConfig, null), this);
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
