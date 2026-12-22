.class public final Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;
.super Ljava/lang/Object;
.source "SimpleBottomSheetScaffold.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSimpleBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleBottomSheetScaffold.kt\ncom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,179:1\n81#2:180\n107#2,2:181\n81#2:183\n107#2,2:184\n81#2:186\n107#2,2:187\n*S KotlinDebug\n*F\n+ 1 SimpleBottomSheetScaffold.kt\ncom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState\n*L\n72#1:180\n72#1:181,2\n76#1:183\n76#1:184,2\n80#1:186\n80#1:187,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0001\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0019\u001a\u00020\rJ&\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0010\u001bR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u0006\u0010\u0007\"\u0004\u0008\u0008\u0010\tRA\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e2\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u000b\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R+\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u000b\u001a\u0004\u0008\u0016\u0010\u0007\"\u0004\u0008\u0017\u0010\t\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;",
        "",
        "()V",
        "<set-?>",
        "",
        "backgroundBlur",
        "getBackgroundBlur",
        "()Z",
        "setBackgroundBlur",
        "(Z)V",
        "backgroundBlur$delegate",
        "Landroidx/compose/runtime/MutableState;",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/Composable;",
        "content",
        "getContent",
        "()Lkotlin/jvm/functions/Function2;",
        "setContent",
        "(Lkotlin/jvm/functions/Function2;)V",
        "content$delegate",
        "visible",
        "getVisible",
        "setVisible",
        "visible$delegate",
        "hide",
        "show",
        "(ZLkotlin/jvm/functions/Function2;)V",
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
.field public static final $stable:I


# instance fields
.field private final backgroundBlur$delegate:Landroidx/compose/runtime/MutableState;

.field private final content$delegate:Landroidx/compose/runtime/MutableState;

.field private final visible$delegate:Landroidx/compose/runtime/MutableState;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 69
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 72
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v3

    iput-object v3, p0, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->backgroundBlur$delegate:Landroidx/compose/runtime/MutableState;

    .line 76
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/composables/ComposableSingletons$SimpleBottomSheetScaffoldKt;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/composables/ComposableSingletons$SimpleBottomSheetScaffoldKt;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/composables/ComposableSingletons$SimpleBottomSheetScaffoldKt;->getLambda-1$revenuecatui_defaultsRelease()Lkotlin/jvm/functions/Function2;

    move-result-object v3

    invoke-static {v3, v1, v2, v1}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v3

    iput-object v3, p0, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->content$delegate:Landroidx/compose/runtime/MutableState;

    .line 80
    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v0

    iput-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->visible$delegate:Landroidx/compose/runtime/MutableState;

    return-void
.end method

.method private final setBackgroundBlur(Z)V
    .locals 1

    .line 72
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->backgroundBlur$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    .line 181
    invoke-interface {v0, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private final setContent(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/Composer;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 76
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->content$delegate:Landroidx/compose/runtime/MutableState;

    .line 184
    invoke-interface {v0, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private final setVisible(Z)V
    .locals 1

    .line 80
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->visible$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    .line 187
    invoke-interface {v0, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final synthetic getBackgroundBlur()Z
    .locals 1

    .line 72
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->backgroundBlur$delegate:Landroidx/compose/runtime/MutableState;

    check-cast v0, Landroidx/compose/runtime/State;

    .line 180
    invoke-interface {v0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final synthetic getContent()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 76
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->content$delegate:Landroidx/compose/runtime/MutableState;

    check-cast v0, Landroidx/compose/runtime/State;

    .line 183
    invoke-interface {v0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function2;

    return-object v0
.end method

.method public final synthetic getVisible()Z
    .locals 1

    .line 80
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->visible$delegate:Landroidx/compose/runtime/MutableState;

    check-cast v0, Landroidx/compose/runtime/State;

    .line 186
    invoke-interface {v0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final hide()V
    .locals 1

    const/4 v0, 0x0

    .line 90
    invoke-direct {p0, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->setBackgroundBlur(Z)V

    .line 91
    invoke-direct {p0, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->setVisible(Z)V

    return-void
.end method

.method public final show(ZLkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/Composer;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "content"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->setBackgroundBlur(Z)V

    .line 85
    invoke-direct {p0, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->setContent(Lkotlin/jvm/functions/Function2;)V

    const/4 p1, 0x1

    .line 86
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;->setVisible(Z)V

    return-void
.end method
