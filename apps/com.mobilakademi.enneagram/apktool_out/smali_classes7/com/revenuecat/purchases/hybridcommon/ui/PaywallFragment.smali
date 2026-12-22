.class public final Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;
.super Landroidx/fragment/app/Fragment;
.source "PaywallFragment.kt"

# interfaces
.implements Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResultHandler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion;,
        Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$ResultKey;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPaywallFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaywallFragment.kt\ncom/revenuecat/purchases/hybridcommon/ui/PaywallFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1#2:253\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0002&\'B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0008\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0012\u0010 \u001a\u00020\u001b2\u0008\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0008\u0010#\u001a\u00020\u001bH\u0002J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001fH\u0002J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u000bH\u0002R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0007R\u000e\u0010\u0008\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\rR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\rR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00178BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006("
    }
    d2 = {
        "Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;",
        "Landroidx/fragment/app/Fragment;",
        "Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResultHandler;",
        "()V",
        "fontFamily",
        "Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;",
        "getFontFamily",
        "()Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;",
        "launcher",
        "Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;",
        "offeringIdentifierArg",
        "",
        "getOfferingIdentifierArg",
        "()Ljava/lang/String;",
        "presentedOfferingContextArg",
        "Lcom/revenuecat/purchases/PresentedOfferingContext;",
        "getPresentedOfferingContextArg",
        "()Lcom/revenuecat/purchases/PresentedOfferingContext;",
        "requestKey",
        "getRequestKey",
        "requiredEntitlementIdentifier",
        "getRequiredEntitlementIdentifier",
        "shouldDisplayDismissButtonArg",
        "",
        "getShouldDisplayDismissButtonArg",
        "()Ljava/lang/Boolean;",
        "launchPaywall",
        "",
        "launchPaywallIfNeeded",
        "onActivityResult",
        "result",
        "Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;",
        "onCreate",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "removeFragment",
        "setFragmentResult",
        "paywallResult",
        "Companion",
        "ResultKey",
        "hybridcommon-ui_release"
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
.field public static final Companion:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion;

.field private static final notPresentedPaywallResult:Ljava/lang/String; = "NOT_PRESENTED"

.field public static final tag:Ljava/lang/String; = "revenuecat-paywall-fragment"


# instance fields
.field private launcher:Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->Companion:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 19
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    return-void
.end method

.method public static final synthetic access$removeFragment(Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;)V
    .locals 0

    .line 18
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->removeFragment()V

    return-void
.end method

.method public static final synthetic access$setFragmentResult(Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;Ljava/lang/String;)V
    .locals 0

    .line 18
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->setFragmentResult(Ljava/lang/String;)V

    return-void
.end method

.method private final getFontFamily()Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;
    .locals 3

    .line 118
    invoke-virtual {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    sget-object v2, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->FONT_FAMILY:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;

    invoke-virtual {v2}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->getKey()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_2

    .line 119
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    if-lt v1, v2, :cond_1

    .line 120
    sget-object v1, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->FONT_FAMILY:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->getKey()Ljava/lang/String;

    move-result-object v1

    const-class v2, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;

    invoke-static {v0, v1, v2}, Lcoil/fetch/ContentUriFetcher$$ExternalSyntheticApiModelOutline0;->m(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;

    return-object v0

    .line 123
    :cond_1
    sget-object v1, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->FONT_FAMILY:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->getKey()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;

    return-object v0

    :cond_2
    return-object v1
.end method

.method private final getOfferingIdentifierArg()Ljava/lang/String;
    .locals 2

    .line 128
    invoke-virtual {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v1, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->OFFERING_IDENTIFIER:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->getKey()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private final getPresentedOfferingContextArg()Lcom/revenuecat/purchases/PresentedOfferingContext;
    .locals 3

    .line 96
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    const/4 v2, 0x0

    if-lt v0, v1, :cond_1

    .line 97
    invoke-virtual {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 98
    sget-object v1, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->PRESENTED_OFFERING_CONTEXT:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->getKey()Ljava/lang/String;

    move-result-object v1

    .line 99
    const-class v2, Lcom/revenuecat/purchases/PresentedOfferingContext;

    .line 97
    invoke-static {v0, v1, v2}, Lcoil/fetch/ContentUriFetcher$$ExternalSyntheticApiModelOutline0;->m(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/revenuecat/purchases/PresentedOfferingContext;

    return-object v0

    :cond_0
    return-object v2

    .line 103
    :cond_1
    invoke-virtual {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_2

    sget-object v1, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->PRESENTED_OFFERING_CONTEXT:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->getKey()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lcom/revenuecat/purchases/PresentedOfferingContext;

    return-object v0

    :cond_2
    return-object v2
.end method

.method private final getRequestKey()Ljava/lang/String;
    .locals 2

    .line 90
    invoke-virtual {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v1, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->REQUEST_KEY:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->getKey()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "requestKey argument not provided"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private final getRequiredEntitlementIdentifier()Ljava/lang/String;
    .locals 2

    .line 93
    invoke-virtual {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v1, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->REQUIRED_ENTITLEMENT_IDENTIFIER:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->getKey()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private final getShouldDisplayDismissButtonArg()Ljava/lang/Boolean;
    .locals 3

    .line 108
    invoke-virtual {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 109
    sget-object v2, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->SHOULD_DISPLAY_DISMISS_BUTTON:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;

    invoke-virtual {v2}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->getKey()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 110
    sget-object v1, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->SHOULD_DISPLAY_DISMISS_BUTTON:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion$OptionKey;->getKey()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_0
    return-object v1
.end method

.method private final launchPaywall()V
    .locals 14

    .line 213
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getOfferingIdentifierArg()Ljava/lang/String;

    move-result-object v1

    .line 214
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getPresentedOfferingContextArg()Lcom/revenuecat/purchases/PresentedOfferingContext;

    move-result-object v0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    if-eqz v1, :cond_0

    new-instance v0, Lcom/revenuecat/purchases/PresentedOfferingContext;

    invoke-direct {v0, v1}, Lcom/revenuecat/purchases/PresentedOfferingContext;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    move-object v0, v2

    .line 215
    :cond_1
    :goto_0
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getShouldDisplayDismissButtonArg()Ljava/lang/Boolean;

    move-result-object v3

    .line 216
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getFontFamily()Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;

    move-result-object v4

    if-eqz v4, :cond_2

    new-instance v5, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomParcelizableFontProvider;

    invoke-direct {v5, v4}, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomParcelizableFontProvider;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;)V

    goto :goto_1

    :cond_2
    move-object v5, v2

    .line 218
    :goto_1
    const-string v4, "launcher"

    if-eqz v3, :cond_4

    if-eqz v1, :cond_4

    if-eqz v0, :cond_4

    .line 219
    iget-object v6, p0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launcher:Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;

    if-nez v6, :cond_3

    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    move-object v2, v6

    .line 223
    :goto_2
    check-cast v5, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;

    .line 220
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    const/16 v6, 0x10

    const/4 v7, 0x0

    move-object v3, v5

    const/4 v5, 0x0

    move-object v13, v2

    move-object v2, v0

    move-object v0, v13

    .line 219
    invoke-static/range {v0 .. v7}, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;->launchWithOfferingId$default(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;Ljava/lang/String;Lcom/revenuecat/purchases/PresentedOfferingContext;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;ZZILjava/lang/Object;)V

    return-void

    :cond_4
    move-object v13, v2

    move-object v2, v0

    move-object v0, v13

    if-eqz v3, :cond_6

    .line 226
    iget-object v1, p0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launcher:Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;

    if-nez v1, :cond_5

    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v0

    goto :goto_3

    :cond_5
    move-object v6, v1

    .line 228
    :goto_3
    move-object v8, v5

    check-cast v8, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;

    .line 227
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    const/16 v11, 0x9

    const/4 v12, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    .line 226
    invoke-static/range {v6 .. v12}, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;->launch$default(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;Lcom/revenuecat/purchases/Offering;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;ZZILjava/lang/Object;)V

    return-void

    :cond_6
    if-eqz v1, :cond_8

    if-eqz v2, :cond_8

    .line 231
    iget-object v3, p0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launcher:Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;

    if-nez v3, :cond_7

    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_4

    :cond_7
    move-object v0, v3

    .line 234
    :goto_4
    move-object v3, v5

    check-cast v3, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;

    const/16 v6, 0x18

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    .line 231
    invoke-static/range {v0 .. v7}, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;->launchWithOfferingId$default(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;Ljava/lang/String;Lcom/revenuecat/purchases/PresentedOfferingContext;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;ZZILjava/lang/Object;)V

    return-void

    .line 237
    :cond_8
    iget-object v1, p0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launcher:Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;

    if-nez v1, :cond_9

    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v0

    goto :goto_5

    :cond_9
    move-object v6, v1

    :goto_5
    move-object v8, v5

    check-cast v8, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;

    const/16 v11, 0xd

    const/4 v12, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v6 .. v12}, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;->launch$default(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;Lcom/revenuecat/purchases/Offering;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;ZZILjava/lang/Object;)V

    return-void
.end method

.method private final launchPaywallIfNeeded(Ljava/lang/String;)V
    .locals 21

    move-object/from16 v0, p0

    .line 165
    invoke-direct {v0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getShouldDisplayDismissButtonArg()Ljava/lang/Boolean;

    move-result-object v1

    .line 166
    invoke-direct {v0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getOfferingIdentifierArg()Ljava/lang/String;

    move-result-object v4

    .line 167
    invoke-direct {v0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getPresentedOfferingContextArg()Lcom/revenuecat/purchases/PresentedOfferingContext;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_1

    if-eqz v4, :cond_0

    new-instance v2, Lcom/revenuecat/purchases/PresentedOfferingContext;

    invoke-direct {v2, v4}, Lcom/revenuecat/purchases/PresentedOfferingContext;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    move-object v5, v3

    goto :goto_1

    :cond_1
    :goto_0
    move-object v5, v2

    .line 168
    :goto_1
    invoke-direct {v0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getFontFamily()Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;

    move-result-object v2

    if-eqz v2, :cond_2

    new-instance v6, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomParcelizableFontProvider;

    invoke-direct {v6, v2}, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomParcelizableFontProvider;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;)V

    goto :goto_2

    :cond_2
    move-object v6, v3

    .line 170
    :goto_2
    new-instance v2, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$launchPaywallIfNeeded$paywallDisplayCallback$1;

    invoke-direct {v2, v0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$launchPaywallIfNeeded$paywallDisplayCallback$1;-><init>(Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;)V

    .line 179
    const-string v7, "launcher"

    if-eqz v1, :cond_4

    if-eqz v4, :cond_4

    if-eqz v5, :cond_4

    .line 180
    iget-object v8, v0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launcher:Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;

    if-nez v8, :cond_3

    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_3

    :cond_3
    move-object v3, v8

    .line 186
    :goto_3
    check-cast v6, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;

    .line 182
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    .line 185
    move-object v9, v2

    check-cast v9, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallDisplayCallback;

    const/16 v10, 0x20

    const/4 v11, 0x0

    const/4 v8, 0x0

    move-object v2, v3

    move-object/from16 v3, p1

    .line 180
    invoke-static/range {v2 .. v11}, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;->launchIfNeededWithOfferingId$default(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;Ljava/lang/String;Ljava/lang/String;Lcom/revenuecat/purchases/PresentedOfferingContext;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;ZZLcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallDisplayCallback;ILjava/lang/Object;)V

    return-void

    :cond_4
    if-eqz v1, :cond_6

    .line 189
    iget-object v4, v0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launcher:Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;

    if-nez v4, :cond_5

    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v12, v3

    goto :goto_4

    :cond_5
    move-object v12, v4

    .line 193
    :goto_4
    move-object v15, v6

    check-cast v15, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;

    .line 191
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v16

    .line 192
    move-object/from16 v18, v2

    check-cast v18, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallDisplayCallback;

    const/16 v19, 0x12

    const/16 v20, 0x0

    const/4 v14, 0x0

    const/16 v17, 0x0

    move-object/from16 v13, p1

    .line 189
    invoke-static/range {v12 .. v20}, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;->launchIfNeeded$default(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;Ljava/lang/String;Lcom/revenuecat/purchases/Offering;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;ZZLcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallDisplayCallback;ILjava/lang/Object;)V

    return-void

    :cond_6
    if-eqz v4, :cond_8

    if-eqz v5, :cond_8

    .line 196
    iget-object v1, v0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launcher:Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;

    if-nez v1, :cond_7

    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_5

    :cond_7
    move-object v3, v1

    .line 201
    :goto_5
    check-cast v6, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;

    .line 200
    move-object v9, v2

    check-cast v9, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallDisplayCallback;

    const/16 v10, 0x30

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v2, v3

    move-object/from16 v3, p1

    .line 196
    invoke-static/range {v2 .. v11}, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;->launchIfNeededWithOfferingId$default(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;Ljava/lang/String;Ljava/lang/String;Lcom/revenuecat/purchases/PresentedOfferingContext;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;ZZLcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallDisplayCallback;ILjava/lang/Object;)V

    return-void

    .line 204
    :cond_8
    iget-object v1, v0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launcher:Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;

    if-nez v1, :cond_9

    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v12, v3

    goto :goto_6

    :cond_9
    move-object v12, v1

    .line 207
    :goto_6
    move-object v15, v6

    check-cast v15, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;

    .line 206
    move-object/from16 v18, v2

    check-cast v18, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallDisplayCallback;

    const/16 v19, 0x1a

    const/16 v20, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object/from16 v13, p1

    .line 204
    invoke-static/range {v12 .. v20}, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;->launchIfNeeded$default(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;Ljava/lang/String;Lcom/revenuecat/purchases/Offering;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;ZZLcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallDisplayCallback;ILjava/lang/Object;)V

    return-void
.end method

.method public static final newInstance(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;)Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;
    .locals 6
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    sget-object v0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->Companion:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-virtual/range {v0 .. v5}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$Companion;->newInstance(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;)Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;

    move-result-object p0

    return-object p0
.end method

.method private final removeFragment()V
    .locals 2

    .line 161
    invoke-virtual {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getParentFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->beginTransaction()Landroidx/fragment/app/FragmentTransaction;

    move-result-object v0

    move-object v1, p0

    check-cast v1, Landroidx/fragment/app/Fragment;

    invoke-virtual {v0, v1}, Landroidx/fragment/app/FragmentTransaction;->remove(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/FragmentTransaction;->commit()I

    return-void
.end method

.method private final setFragmentResult(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;)V
    .locals 0

    .line 242
    invoke-static {p1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultExtensionsKt;->getName(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->setFragmentResult(Ljava/lang/String;)V

    return-void
.end method

.method private final setFragmentResult(Ljava/lang/String;)V
    .locals 4

    .line 245
    move-object v0, p0

    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 246
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getRequestKey()Ljava/lang/String;

    move-result-object v1

    .line 247
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 248
    sget-object v3, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$ResultKey;->PAYWALL_RESULT:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$ResultKey;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment$ResultKey;->getKey()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 249
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 245
    invoke-static {v0, v1, v2}, Landroidx/fragment/app/FragmentKt;->setFragmentResult(Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method


# virtual methods
.method public onActivityResult(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;)V
    .locals 1

    const-string v0, "result"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->setFragmentResult(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;)V

    .line 157
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->removeFragment()V

    return-void
.end method

.method public bridge synthetic onActivityResult(Ljava/lang/Object;)V
    .locals 0

    .line 18
    check-cast p1, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;

    invoke-virtual {p0, p1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->onActivityResult(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 131
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 135
    sget-object p1, Lcom/revenuecat/purchases/Purchases;->Companion:Lcom/revenuecat/purchases/Purchases$Companion;

    invoke-virtual {p1}, Lcom/revenuecat/purchases/Purchases$Companion;->isConfigured()Z

    move-result p1

    if-nez p1, :cond_0

    .line 137
    const-string p1, "PaywallFragment"

    .line 138
    const-string v0, "Purchases is not configured. Make sure to call Purchases.configure() before launching the paywall. Dismissing."

    .line 136
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 141
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->removeFragment()V

    return-void

    .line 145
    :cond_0
    new-instance p1, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;

    .line 146
    move-object v0, p0

    check-cast v0, Landroidx/activity/result/ActivityResultCaller;

    .line 147
    move-object v1, p0

    check-cast v1, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResultHandler;

    .line 145
    invoke-direct {p1, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;-><init>(Landroidx/activity/result/ActivityResultCaller;Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResultHandler;)V

    iput-object p1, p0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launcher:Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallActivityLauncher;

    .line 150
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->getRequiredEntitlementIdentifier()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 151
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launchPaywallIfNeeded(Ljava/lang/String;)V

    .line 150
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_2

    .line 152
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallFragment;->launchPaywall()V

    :cond_2
    return-void
.end method
