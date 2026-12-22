.class final Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;
.super Ljava/lang/Object;
.source "Template2.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTemplate2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Template2.kt\ncom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,472:1\n149#2:473\n149#2:474\n149#2:475\n*S KotlinDebug\n*F\n+ 1 Template2.kt\ncom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants\n*L\n79#1:473\n80#1:474\n81#1:475\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0005\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\u0008\u0005\u0010\u0006R\u000e\u0010\u0008\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\u0008\u000b\u0010\u0006R\u0019\u0010\u000c\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\u0008\r\u0010\u0006\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008!\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;",
        "",
        "()V",
        "checkmarkSize",
        "Landroidx/compose/ui/unit/Dp;",
        "getCheckmarkSize-D9Ej5fM",
        "()F",
        "F",
        "fadedColorOpacity",
        "",
        "iconCornerRadius",
        "getIconCornerRadius-D9Ej5fM",
        "maxIconWidth",
        "getMaxIconWidth-D9Ej5fM",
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
.field public static final INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;

.field private static final checkmarkSize:F

.field public static final fadedColorOpacity:F = 0.3f

.field private static final iconCornerRadius:F

.field private static final maxIconWidth:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;

    invoke-direct {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;-><init>()V

    sput-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;

    const/16 v0, 0x8c

    int-to-float v0, v0

    .line 473
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v0

    .line 79
    sput v0, Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;->maxIconWidth:F

    const/16 v0, 0x10

    int-to-float v0, v0

    .line 474
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v0

    .line 80
    sput v0, Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;->iconCornerRadius:F

    const/16 v0, 0x12

    int-to-float v0, v0

    .line 475
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v0

    .line 81
    sput v0, Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;->checkmarkSize:F

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 78
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getCheckmarkSize-D9Ej5fM()F
    .locals 1

    .line 81
    sget v0, Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;->checkmarkSize:F

    return v0
.end method

.method public final getIconCornerRadius-D9Ej5fM()F
    .locals 1

    .line 80
    sget v0, Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;->iconCornerRadius:F

    return v0
.end method

.method public final getMaxIconWidth-D9Ej5fM()F
    .locals 1

    .line 79
    sget v0, Lcom/revenuecat/purchases/ui/revenuecatui/templates/Template2UIConstants;->maxIconWidth:F

    return v0
.end method
