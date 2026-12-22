.class public final Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;
.super Landroidx/lifecycle/ViewModel;
.source "TestData.kt"

# interfaces
.implements Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallViewModel;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0000\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001gB+\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0002\u0010\nJ\u000e\u0010J\u001a\u00020KH\u0082@\u00a2\u0006\u0002\u0010LJ\u0008\u0010M\u001a\u00020KH\u0016J\u0008\u0010N\u001a\u00020KH\u0016J\u0012\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010Q\u001a\u00020\"H\u0016J \u0010R\u001a\u00020K2\u0006\u0010S\u001a\u00020)2\u0008\u0010T\u001a\u0004\u0018\u00010*H\u0096@\u00a2\u0006\u0002\u0010UJ\u000e\u0010V\u001a\u00020KH\u0096@\u00a2\u0006\u0002\u0010LJ\u0008\u0010W\u001a\u00020KH\u0016J\u0008\u0010X\u001a\u0004\u0018\u00010YJ\u0012\u0010Z\u001a\u00020K2\u0008\u0010S\u001a\u0004\u0018\u00010)H\u0016J\u0018\u0010[\u001a\u00020K2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\u0008H\u0016J\u0008\u0010_\u001a\u00020KH\u0016J\u0008\u0010`\u001a\u00020KH\u0016J\u0010\u0010a\u001a\u00020K2\u0006\u0010b\u001a\u00020AH\u0016J\u0008\u0010c\u001a\u00020KH\u0002J\u0008\u0010d\u001a\u00020KH\u0016J\u0012\u0010e\u001a\u00020K2\u0008\u0008\u0002\u0010f\u001a\u00020PH\u0002R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0015R\u000e\u0010\u0007\u001a\u00020\u0008X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u001cR\u001e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010\u001cR*\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\"0!2\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\"0!@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008$\u0010%R\u001e\u0010&\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\'\u0010\u001cRF\u0010+\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010*0(0!2\u001a\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010*0(0!@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008,\u0010%R\u001e\u0010-\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008.\u0010\u001cR\u001e\u0010/\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00080\u0010\u001cR\u001e\u00101\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00082\u0010\u001cR.\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0!2\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0!@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00084\u0010%R\u001e\u00105\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00086\u0010\u001cR\u001e\u00107\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00088\u0010\u001cR\u0014\u00109\u001a\u00020:8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010<R\u001e\u0010=\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008>\u0010\u001cR\u001e\u0010?\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008@\u0010\u001cR*\u0010B\u001a\u0008\u0012\u0004\u0012\u00020A0!2\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020A0!@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008C\u0010%R\u000e\u0010\t\u001a\u00020\u0008X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010D\u001a\u0008\u0012\u0004\u0012\u00020\u00110E8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008F\u0010GR\u001e\u0010H\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008I\u0010\u001c\u00a8\u0006h"
    }
    d2 = {
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;",
        "Landroidx/lifecycle/ViewModel;",
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallViewModel;",
        "mode",
        "Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode;",
        "offering",
        "Lcom/revenuecat/purchases/Offering;",
        "allowsPurchases",
        "",
        "shouldErrorOnUnsupportedMethods",
        "(Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode;Lcom/revenuecat/purchases/Offering;ZZ)V",
        "_actionError",
        "Landroidx/compose/runtime/MutableState;",
        "Lcom/revenuecat/purchases/PurchasesError;",
        "_actionInProgress",
        "_state",
        "Lkotlinx/coroutines/flow/MutableStateFlow;",
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState;",
        "actionError",
        "Landroidx/compose/runtime/State;",
        "getActionError",
        "()Landroidx/compose/runtime/State;",
        "actionInProgress",
        "getActionInProgress",
        "<set-?>",
        "",
        "clearActionErrorCallCount",
        "getClearActionErrorCallCount",
        "()I",
        "closePaywallCallCount",
        "getClosePaywallCallCount",
        "getWebCheckoutUrlCallCount",
        "getGetWebCheckoutUrlCallCount",
        "",
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External$LaunchWebCheckout;",
        "getWebCheckoutUrlParams",
        "getGetWebCheckoutUrlParams",
        "()Ljava/util/List;",
        "handlePackagePurchaseCount",
        "getHandlePackagePurchaseCount",
        "Lkotlin/Pair;",
        "Landroid/app/Activity;",
        "Lcom/revenuecat/purchases/Package;",
        "handlePackagePurchaseParams",
        "getHandlePackagePurchaseParams",
        "handleRestorePurchasesCallCount",
        "getHandleRestorePurchasesCallCount",
        "invalidateCustomerInfoCacheCallCount",
        "getInvalidateCustomerInfoCacheCallCount",
        "purchaseSelectedPackageCallCount",
        "getPurchaseSelectedPackageCallCount",
        "purchaseSelectedPackageParams",
        "getPurchaseSelectedPackageParams",
        "refreshStateIfColorsChangedCallCount",
        "getRefreshStateIfColorsChangedCallCount",
        "refreshStateIfLocaleChangedCallCount",
        "getRefreshStateIfLocaleChangedCallCount",
        "resourceProvider",
        "Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;",
        "getResourceProvider",
        "()Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;",
        "restorePurchasesCallCount",
        "getRestorePurchasesCallCount",
        "selectPackageCallCount",
        "getSelectPackageCallCount",
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/TemplateConfiguration$PackageInfo;",
        "selectPackageCallParams",
        "getSelectPackageCallParams",
        "state",
        "Lkotlinx/coroutines/flow/StateFlow;",
        "getState",
        "()Lkotlinx/coroutines/flow/StateFlow;",
        "trackPaywallImpressionIfNeededCallCount",
        "getTrackPaywallImpressionIfNeededCallCount",
        "awaitSimulateActionInProgress",
        "",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "clearActionError",
        "closePaywall",
        "getWebCheckoutUrl",
        "",
        "launchWebCheckout",
        "handlePackagePurchase",
        "activity",
        "pkg",
        "(Landroid/app/Activity;Lcom/revenuecat/purchases/Package;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "handleRestorePurchases",
        "invalidateCustomerInfoCache",
        "loadedLegacyState",
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Legacy;",
        "purchaseSelectedPackage",
        "refreshStateIfColorsChanged",
        "colorScheme",
        "Landroidx/compose/material3/ColorScheme;",
        "isDarkMode",
        "refreshStateIfLocaleChanged",
        "restorePurchases",
        "selectPackage",
        "packageToSelect",
        "simulateActionInProgress",
        "trackPaywallImpressionIfNeeded",
        "unsupportedMethod",
        "errorMessage",
        "Companion",
        "revenuecatui_defaultsRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x0

.field private static final Companion:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$Companion;

.field private static final MILLIS_2025_01_25:J = 0x1949ac21c00L

.field public static final fakePurchaseDelayMillis:J = 0x7d0L
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final _actionError:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/revenuecat/purchases/PurchasesError;",
            ">;"
        }
    .end annotation
.end field

.field private final _actionInProgress:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _state:Lkotlinx/coroutines/flow/MutableStateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/MutableStateFlow<",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState;",
            ">;"
        }
    .end annotation
.end field

.field private final allowsPurchases:Z

.field private clearActionErrorCallCount:I

.field private closePaywallCallCount:I

.field private getWebCheckoutUrlCallCount:I

.field private getWebCheckoutUrlParams:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External$LaunchWebCheckout;",
            ">;"
        }
    .end annotation
.end field

.field private handlePackagePurchaseCount:I

.field private handlePackagePurchaseParams:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Landroid/app/Activity;",
            "Lcom/revenuecat/purchases/Package;",
            ">;>;"
        }
    .end annotation
.end field

.field private handleRestorePurchasesCallCount:I

.field private invalidateCustomerInfoCacheCallCount:I

.field private purchaseSelectedPackageCallCount:I

.field private purchaseSelectedPackageParams:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private refreshStateIfColorsChangedCallCount:I

.field private refreshStateIfLocaleChangedCallCount:I

.field private restorePurchasesCallCount:I

.field private selectPackageCallCount:I

.field private selectPackageCallParams:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/TemplateConfiguration$PackageInfo;",
            ">;"
        }
    .end annotation
.end field

.field private final shouldErrorOnUnsupportedMethods:Z

.field private trackPaywallImpressionIfNeededCallCount:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->Companion:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode;Lcom/revenuecat/purchases/Offering;ZZ)V
    .locals 11

    const-string v0, "mode"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "offering"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 494
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 492
    iput-boolean p3, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->allowsPurchases:Z

    .line 493
    iput-boolean p4, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->shouldErrorOnUnsupportedMethods:Z

    .line 509
    sget-object p3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Constants;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Constants;

    invoke-virtual {p3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Constants;->getCurrentColorScheme()Landroidx/compose/material3/ColorScheme;

    move-result-object p3

    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->getResourceProvider()Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;

    move-result-object p4

    invoke-static {p2, p3, p4}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/OfferingToStateMapperKt;->validatedPaywall(Lcom/revenuecat/purchases/Offering;Landroidx/compose/material3/ColorScheme;Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;)Lcom/revenuecat/purchases/ui/revenuecatui/helpers/PaywallValidationResult;

    move-result-object p3

    .line 510
    instance-of p4, p3, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/PaywallValidationResult$Legacy;

    const/4 v0, 0x0

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-eqz p4, :cond_0

    .line 511
    new-instance v4, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;

    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->getResourceProvider()Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;

    move-result-object p4

    invoke-direct {v4, p4, v0, v1, v2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 513
    check-cast p3, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/PaywallValidationResult$Legacy;

    invoke-virtual {p3}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/PaywallValidationResult$Legacy;->getDisplayablePaywall()Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v6

    .line 514
    invoke-virtual {p3}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/PaywallValidationResult$Legacy;->getTemplate()Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/PaywallTemplate;

    move-result-object v7

    const/4 v8, 0x0

    .line 516
    const-string v9, "US"

    move-object v5, p1

    move-object v3, p2

    .line 510
    invoke-static/range {v3 .. v9}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/OfferingToStateMapperKt;->toLegacyPaywallState(Lcom/revenuecat/purchases/Offering;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode;Lcom/revenuecat/purchases/paywalls/PaywallData;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/PaywallTemplate;ZLjava/lang/String;)Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object v3, p2

    .line 518
    instance-of p1, p3, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/PaywallValidationResult$Components;

    if-eqz p1, :cond_1

    .line 519
    check-cast p3, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/PaywallValidationResult$Components;

    .line 518
    sget-object p1, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$_state$1;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$_state$1;

    check-cast p1, Lkotlin/jvm/functions/Function0;

    .line 522
    new-instance v4, Lcom/revenuecat/purchases/ui/revenuecatui/data/MockPurchasesType;

    const/16 v9, 0xf

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v10}, Lcom/revenuecat/purchases/ui/revenuecatui/data/MockPurchasesType;-><init>(Ljava/lang/String;Lcom/revenuecat/purchases/PurchasesAreCompletedBy;Ljava/lang/String;Lcom/revenuecat/purchases/customercenter/CustomerCenterListener;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    check-cast v4, Lcom/revenuecat/purchases/ui/revenuecatui/data/PurchasesType;

    .line 518
    invoke-static {v3, p3, v2, p1, v4}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/OfferingToStateMapperKt;->toComponentsPaywallState(Lcom/revenuecat/purchases/Offering;Lcom/revenuecat/purchases/ui/revenuecatui/helpers/PaywallValidationResult$Components;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/revenuecat/purchases/ui/revenuecatui/data/PurchasesType;)Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components;

    move-result-object p1

    check-cast p1, Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState;

    .line 508
    :goto_0
    invoke-static {p1}, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object p1

    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->_state:Lkotlinx/coroutines/flow/MutableStateFlow;

    .line 527
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {p1, v2, v1, v2}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object p1

    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->_actionInProgress:Landroidx/compose/runtime/MutableState;

    .line 528
    invoke-static {v2, v2, v1, v2}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object p1

    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->_actionError:Landroidx/compose/runtime/MutableState;

    .line 550
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/List;

    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->selectPackageCallParams:Ljava/util/List;

    .line 566
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/List;

    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->getWebCheckoutUrlParams:Ljava/util/List;

    .line 582
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/List;

    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->purchaseSelectedPackageParams:Ljava/util/List;

    .line 596
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/List;

    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->handlePackagePurchaseParams:Ljava/util/List;

    return-void

    .line 518
    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public synthetic constructor <init>(Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode;Lcom/revenuecat/purchases/Offering;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 490
    sget-object p1, Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode;->Companion:Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode$Companion;

    invoke-virtual {p1}, Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode$Companion;->getDefault()Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode;

    move-result-object p1

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x1

    .line 489
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode;Lcom/revenuecat/purchases/Offering;ZZ)V

    return-void
.end method

.method public static final synthetic access$awaitSimulateActionInProgress(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 488
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->awaitSimulateActionInProgress(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final awaitSimulateActionInProgress(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;

    iget v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;->label:I

    const/high16 v2, -0x80000000

    and-int/2addr v1, v2

    if-eqz v1, :cond_0

    iget p1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;->label:I

    sub-int/2addr p1, v2

    iput p1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;

    invoke-direct {v0, p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v1

    .line 643
    iget v2, v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;

    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 644
    iget-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->_actionInProgress:Landroidx/compose/runtime/MutableState;

    invoke-static {v3}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {p1, v2}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 645
    iput-object p0, v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$awaitSimulateActionInProgress$1;->label:I

    const-wide/16 v2, 0x7d0

    invoke-static {v2, v3, v0}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    .line 646
    :goto_1
    iget-object p1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->_actionInProgress:Landroidx/compose/runtime/MutableState;

    const/4 v0, 0x0

    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 647
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method private final simulateActionInProgress()V
    .locals 7

    .line 638
    move-object v0, p0

    check-cast v0, Landroidx/lifecycle/ViewModel;

    invoke-static {v0}, Landroidx/lifecycle/ViewModelKt;->getViewModelScope(Landroidx/lifecycle/ViewModel;)Lkotlinx/coroutines/CoroutineScope;

    move-result-object v1

    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$simulateActionInProgress$1;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel$simulateActionInProgress$1;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;Lkotlin/coroutines/Continuation;)V

    move-object v4, v0

    check-cast v4, Lkotlin/jvm/functions/Function2;

    const/4 v5, 0x3

    const/4 v6, 0x0

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    return-void
.end method

.method private final unsupportedMethod(Ljava/lang/String;)V
    .locals 1

    .line 650
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->shouldErrorOnUnsupportedMethods:Z

    if-nez v0, :cond_0

    return-void

    .line 651
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method static synthetic unsupportedMethod$default(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 649
    const-string p1, "Not supported"

    :cond_0
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->unsupportedMethod(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public clearActionError()V
    .locals 2

    .line 633
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->clearActionErrorCallCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->clearActionErrorCallCount:I

    .line 634
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->_actionError:Landroidx/compose/runtime/MutableState;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public closePaywall()V
    .locals 1

    .line 561
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->closePaywallCallCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->closePaywallCallCount:I

    return-void
.end method

.method public getActionError()Landroidx/compose/runtime/State;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/State<",
            "Lcom/revenuecat/purchases/PurchasesError;",
            ">;"
        }
    .end annotation

    .line 502
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->_actionError:Landroidx/compose/runtime/MutableState;

    check-cast v0, Landroidx/compose/runtime/State;

    return-object v0
.end method

.method public getActionInProgress()Landroidx/compose/runtime/State;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/State<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 500
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->_actionInProgress:Landroidx/compose/runtime/MutableState;

    check-cast v0, Landroidx/compose/runtime/State;

    return-object v0
.end method

.method public final getClearActionErrorCallCount()I
    .locals 1

    .line 630
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->clearActionErrorCallCount:I

    return v0
.end method

.method public final getClosePaywallCallCount()I
    .locals 1

    .line 558
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->closePaywallCallCount:I

    return v0
.end method

.method public final getGetWebCheckoutUrlCallCount()I
    .locals 1

    .line 564
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->getWebCheckoutUrlCallCount:I

    return v0
.end method

.method public final getGetWebCheckoutUrlParams()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External$LaunchWebCheckout;",
            ">;"
        }
    .end annotation

    .line 566
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->getWebCheckoutUrlParams:Ljava/util/List;

    return-object v0
.end method

.method public final getHandlePackagePurchaseCount()I
    .locals 1

    .line 594
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->handlePackagePurchaseCount:I

    return v0
.end method

.method public final getHandlePackagePurchaseParams()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Landroid/app/Activity;",
            "Lcom/revenuecat/purchases/Package;",
            ">;>;"
        }
    .end annotation

    .line 596
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->handlePackagePurchaseParams:Ljava/util/List;

    return-object v0
.end method

.method public final getHandleRestorePurchasesCallCount()I
    .locals 1

    .line 619
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->handleRestorePurchasesCallCount:I

    return v0
.end method

.method public final getInvalidateCustomerInfoCacheCallCount()I
    .locals 1

    .line 574
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->invalidateCustomerInfoCacheCallCount:I

    return v0
.end method

.method public final getPurchaseSelectedPackageCallCount()I
    .locals 1

    .line 580
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->purchaseSelectedPackageCallCount:I

    return v0
.end method

.method public final getPurchaseSelectedPackageParams()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation

    .line 582
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->purchaseSelectedPackageParams:Ljava/util/List;

    return-object v0
.end method

.method public final getRefreshStateIfColorsChangedCallCount()I
    .locals 1

    .line 542
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->refreshStateIfColorsChangedCallCount:I

    return v0
.end method

.method public final getRefreshStateIfLocaleChangedCallCount()I
    .locals 1

    .line 536
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->refreshStateIfLocaleChangedCallCount:I

    return v0
.end method

.method public getResourceProvider()Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;
    .locals 8

    .line 496
    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockResourceProvider;

    const/16 v6, 0x1f

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v7}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockResourceProvider;-><init>(Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Landroid/content/res/AssetManager;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    check-cast v0, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;

    return-object v0
.end method

.method public final getRestorePurchasesCallCount()I
    .locals 1

    .line 608
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->restorePurchasesCallCount:I

    return v0
.end method

.method public final getSelectPackageCallCount()I
    .locals 1

    .line 548
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->selectPackageCallCount:I

    return v0
.end method

.method public final getSelectPackageCallParams()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/TemplateConfiguration$PackageInfo;",
            ">;"
        }
    .end annotation

    .line 550
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->selectPackageCallParams:Ljava/util/List;

    return-object v0
.end method

.method public getState()Lkotlinx/coroutines/flow/StateFlow;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState;",
            ">;"
        }
    .end annotation

    .line 498
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->_state:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-static {v0}, Lkotlinx/coroutines/flow/FlowKt;->asStateFlow(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v0

    return-object v0
.end method

.method public final getTrackPaywallImpressionIfNeededCallCount()I
    .locals 1

    .line 530
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->trackPaywallImpressionIfNeededCallCount:I

    return v0
.end method

.method public getWebCheckoutUrl(Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External$LaunchWebCheckout;)Ljava/lang/String;
    .locals 1

    const-string v0, "launchWebCheckout"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 569
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->getWebCheckoutUrlCallCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->getWebCheckoutUrlCallCount:I

    .line 570
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->getWebCheckoutUrlParams:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 p1, 0x0

    return-object p1
.end method

.method public handlePackagePurchase(Landroid/app/Activity;Lcom/revenuecat/purchases/Package;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/revenuecat/purchases/Package;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 599
    iget p3, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->handlePackagePurchaseCount:I

    add-int/lit8 p3, p3, 0x1

    iput p3, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->handlePackagePurchaseCount:I

    .line 600
    iget-object p3, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->handlePackagePurchaseParams:Ljava/util/List;

    invoke-static {p1, p2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p1

    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 601
    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->allowsPurchases:Z

    if-eqz p1, :cond_0

    .line 602
    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->simulateActionInProgress()V

    goto :goto_0

    .line 604
    :cond_0
    const-string p1, "Can\'t purchase mock view model"

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->unsupportedMethod(Ljava/lang/String;)V

    .line 606
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public handleRestorePurchases(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 622
    iget p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->handleRestorePurchasesCallCount:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->handleRestorePurchasesCallCount:I

    .line 623
    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->allowsPurchases:Z

    if-eqz p1, :cond_0

    .line 624
    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->simulateActionInProgress()V

    goto :goto_0

    .line 626
    :cond_0
    const-string p1, "Can\'t restore purchases"

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->unsupportedMethod(Ljava/lang/String;)V

    .line 628
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public invalidateCustomerInfoCache()V
    .locals 1

    .line 577
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->invalidateCustomerInfoCacheCallCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->invalidateCustomerInfoCacheCallCount:I

    return-void
.end method

.method public final loadedLegacyState()Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Legacy;
    .locals 1

    .line 505
    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->getState()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v0

    invoke-interface {v0}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState;

    invoke-static {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallStateKt;->loadedLegacy(Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState;)Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Legacy;

    move-result-object v0

    return-object v0
.end method

.method public purchaseSelectedPackage(Landroid/app/Activity;)V
    .locals 1

    .line 585
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->purchaseSelectedPackageCallCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->purchaseSelectedPackageCallCount:I

    .line 586
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->purchaseSelectedPackageParams:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 587
    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->allowsPurchases:Z

    if-eqz p1, :cond_0

    .line 588
    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->simulateActionInProgress()V

    return-void

    .line 590
    :cond_0
    const-string p1, "Can\'t purchase mock view model"

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->unsupportedMethod(Ljava/lang/String;)V

    return-void
.end method

.method public refreshStateIfColorsChanged(Landroidx/compose/material3/ColorScheme;Z)V
    .locals 0

    const-string p2, "colorScheme"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 545
    iget p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->refreshStateIfColorsChangedCallCount:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->refreshStateIfColorsChangedCallCount:I

    return-void
.end method

.method public refreshStateIfLocaleChanged()V
    .locals 1

    .line 539
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->refreshStateIfLocaleChangedCallCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->refreshStateIfLocaleChangedCallCount:I

    return-void
.end method

.method public restorePurchases()V
    .locals 1

    .line 611
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->restorePurchasesCallCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->restorePurchasesCallCount:I

    .line 612
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->allowsPurchases:Z

    if-eqz v0, :cond_0

    .line 613
    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->simulateActionInProgress()V

    return-void

    .line 615
    :cond_0
    const-string v0, "Can\'t restore purchases"

    invoke-direct {p0, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->unsupportedMethod(Ljava/lang/String;)V

    return-void
.end method

.method public selectPackage(Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/TemplateConfiguration$PackageInfo;)V
    .locals 2

    const-string v0, "packageToSelect"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 553
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->selectPackageCallCount:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->selectPackageCallCount:I

    .line 554
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->selectPackageCallParams:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 p1, 0x0

    .line 555
    invoke-static {p0, p1, v1, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->unsupportedMethod$default(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;Ljava/lang/String;ILjava/lang/Object;)V

    return-void
.end method

.method public trackPaywallImpressionIfNeeded()V
    .locals 1

    .line 533
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->trackPaywallImpressionIfNeededCallCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/MockViewModel;->trackPaywallImpressionIfNeededCallCount:I

    return-void
.end method
