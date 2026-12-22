.class public final Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;
.super Ljava/lang/Object;
.source "PresentedStackPartial.kt"

# interfaces
.implements Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial<",
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0000\u0018\u0000 \u00192\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B5\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\u000cJ\u0012\u0010\u0017\u001a\u00020\u00002\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0000H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0013\u0010\u0008\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;",
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial;",
        "backgroundStyles",
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;",
        "borderStyles",
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;",
        "shadowStyles",
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;",
        "badgeStyle",
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;",
        "partial",
        "Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;",
        "(Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;)V",
        "getBackgroundStyles",
        "()Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;",
        "getBadgeStyle",
        "()Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;",
        "getBorderStyles",
        "()Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;",
        "getPartial",
        "()Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;",
        "getShadowStyles",
        "()Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;",
        "combine",
        "with",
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
.field public static final $stable:I

.field public static final Companion:Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial$Companion;


# instance fields
.field private final backgroundStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;

.field private final badgeStyle:Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;

.field private final borderStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;

.field private final partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

.field private final shadowStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->Companion:Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;)V
    .locals 1

    const-string v0, "partial"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->backgroundStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;

    .line 27
    iput-object p2, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->borderStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;

    .line 28
    iput-object p3, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->shadowStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;

    .line 29
    iput-object p4, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->badgeStyle:Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;

    .line 30
    iput-object p5, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    return-void
.end method


# virtual methods
.method public bridge synthetic combine(Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial;)Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial;
    .locals 0

    .line 24
    check-cast p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;

    invoke-virtual {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->combine(Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;)Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;

    move-result-object p1

    check-cast p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial;

    return-object p1
.end method

.method public combine(Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;)Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    if-eqz v1, :cond_0

    .line 76
    iget-object v2, v1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    .line 78
    :goto_0
    new-instance v3, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;

    if-eqz v1, :cond_1

    .line 79
    iget-object v4, v1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->backgroundStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;

    if-nez v4, :cond_2

    :cond_1
    iget-object v4, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->backgroundStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;

    :cond_2
    if-eqz v1, :cond_3

    .line 80
    iget-object v5, v1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->borderStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;

    if-nez v5, :cond_4

    :cond_3
    iget-object v5, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->borderStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;

    :cond_4
    if-eqz v1, :cond_5

    .line 81
    iget-object v6, v1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->shadowStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;

    if-nez v6, :cond_6

    :cond_5
    iget-object v6, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->shadowStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;

    :cond_6
    if-eqz v1, :cond_7

    .line 82
    iget-object v1, v1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->badgeStyle:Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;

    if-nez v1, :cond_8

    :cond_7
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->badgeStyle:Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;

    :cond_8
    move-object v7, v1

    .line 83
    new-instance v8, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    if-eqz v2, :cond_9

    .line 84
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getVisible()Ljava/lang/Boolean;

    move-result-object v1

    if-nez v1, :cond_a

    :cond_9
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getVisible()Ljava/lang/Boolean;

    move-result-object v1

    :cond_a
    move-object v9, v1

    if-eqz v2, :cond_b

    .line 85
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getDimension()Lcom/revenuecat/purchases/paywalls/components/properties/Dimension;

    move-result-object v1

    if-nez v1, :cond_c

    :cond_b
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getDimension()Lcom/revenuecat/purchases/paywalls/components/properties/Dimension;

    move-result-object v1

    :cond_c
    move-object v10, v1

    if-eqz v2, :cond_d

    .line 86
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getSize()Lcom/revenuecat/purchases/paywalls/components/properties/Size;

    move-result-object v1

    if-nez v1, :cond_e

    :cond_d
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getSize()Lcom/revenuecat/purchases/paywalls/components/properties/Size;

    move-result-object v1

    :cond_e
    move-object v11, v1

    if-eqz v2, :cond_f

    .line 87
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getSpacing()Ljava/lang/Float;

    move-result-object v1

    if-nez v1, :cond_10

    :cond_f
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getSpacing()Ljava/lang/Float;

    move-result-object v1

    :cond_10
    move-object v12, v1

    if-eqz v2, :cond_11

    .line 88
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getBackgroundColor()Lcom/revenuecat/purchases/paywalls/components/properties/ColorScheme;

    move-result-object v1

    if-nez v1, :cond_12

    :cond_11
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getBackgroundColor()Lcom/revenuecat/purchases/paywalls/components/properties/ColorScheme;

    move-result-object v1

    :cond_12
    move-object v13, v1

    if-eqz v2, :cond_13

    .line 89
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getBackground()Lcom/revenuecat/purchases/paywalls/components/common/Background;

    move-result-object v1

    if-nez v1, :cond_14

    :cond_13
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getBackground()Lcom/revenuecat/purchases/paywalls/components/common/Background;

    move-result-object v1

    :cond_14
    move-object v14, v1

    if-eqz v2, :cond_15

    .line 90
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getPadding()Lcom/revenuecat/purchases/paywalls/components/properties/Padding;

    move-result-object v1

    if-nez v1, :cond_16

    :cond_15
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getPadding()Lcom/revenuecat/purchases/paywalls/components/properties/Padding;

    move-result-object v1

    :cond_16
    move-object v15, v1

    if-eqz v2, :cond_17

    .line 91
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getMargin()Lcom/revenuecat/purchases/paywalls/components/properties/Padding;

    move-result-object v1

    if-nez v1, :cond_18

    :cond_17
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getMargin()Lcom/revenuecat/purchases/paywalls/components/properties/Padding;

    move-result-object v1

    :cond_18
    move-object/from16 v16, v1

    if-eqz v2, :cond_19

    .line 92
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getShape()Lcom/revenuecat/purchases/paywalls/components/properties/Shape;

    move-result-object v1

    if-nez v1, :cond_1a

    :cond_19
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getShape()Lcom/revenuecat/purchases/paywalls/components/properties/Shape;

    move-result-object v1

    :cond_1a
    move-object/from16 v17, v1

    if-eqz v2, :cond_1b

    .line 93
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getBorder()Lcom/revenuecat/purchases/paywalls/components/properties/Border;

    move-result-object v1

    if-nez v1, :cond_1c

    :cond_1b
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getBorder()Lcom/revenuecat/purchases/paywalls/components/properties/Border;

    move-result-object v1

    :cond_1c
    move-object/from16 v18, v1

    if-eqz v2, :cond_1d

    .line 94
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getShadow()Lcom/revenuecat/purchases/paywalls/components/properties/Shadow;

    move-result-object v1

    if-nez v1, :cond_1e

    :cond_1d
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getShadow()Lcom/revenuecat/purchases/paywalls/components/properties/Shadow;

    move-result-object v1

    :cond_1e
    move-object/from16 v19, v1

    if-eqz v2, :cond_1f

    .line 95
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getBadge()Lcom/revenuecat/purchases/paywalls/components/properties/Badge;

    move-result-object v1

    if-nez v1, :cond_20

    :cond_1f
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getBadge()Lcom/revenuecat/purchases/paywalls/components/properties/Badge;

    move-result-object v1

    :cond_20
    move-object/from16 v20, v1

    if-eqz v2, :cond_21

    .line 96
    invoke-virtual {v2}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getOverflow()Lcom/revenuecat/purchases/paywalls/components/StackComponent$Overflow;

    move-result-object v1

    if-nez v1, :cond_22

    :cond_21
    iget-object v1, v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->getOverflow()Lcom/revenuecat/purchases/paywalls/components/StackComponent$Overflow;

    move-result-object v1

    :cond_22
    move-object/from16 v21, v1

    .line 83
    invoke-direct/range {v8 .. v21}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;-><init>(Ljava/lang/Boolean;Lcom/revenuecat/purchases/paywalls/components/properties/Dimension;Lcom/revenuecat/purchases/paywalls/components/properties/Size;Ljava/lang/Float;Lcom/revenuecat/purchases/paywalls/components/properties/ColorScheme;Lcom/revenuecat/purchases/paywalls/components/common/Background;Lcom/revenuecat/purchases/paywalls/components/properties/Padding;Lcom/revenuecat/purchases/paywalls/components/properties/Padding;Lcom/revenuecat/purchases/paywalls/components/properties/Shape;Lcom/revenuecat/purchases/paywalls/components/properties/Border;Lcom/revenuecat/purchases/paywalls/components/properties/Shadow;Lcom/revenuecat/purchases/paywalls/components/properties/Badge;Lcom/revenuecat/purchases/paywalls/components/StackComponent$Overflow;)V

    .line 78
    invoke-direct/range {v3 .. v8}, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;)V

    return-object v3
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;

    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->backgroundStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;

    iget-object v3, p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->backgroundStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->borderStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;

    iget-object v3, p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->borderStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->shadowStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;

    iget-object v3, p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->shadowStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->badgeStyle:Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;

    iget-object v3, p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->badgeStyle:Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    iget-object p1, p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final synthetic getBackgroundStyles()Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;
    .locals 1

    .line 26
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->backgroundStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;

    return-object v0
.end method

.method public final synthetic getBadgeStyle()Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;
    .locals 1

    .line 29
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->badgeStyle:Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;

    return-object v0
.end method

.method public final synthetic getBorderStyles()Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;
    .locals 1

    .line 27
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->borderStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;

    return-object v0
.end method

.method public final synthetic getPartial()Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;
    .locals 1

    .line 30
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    return-object v0
.end method

.method public final synthetic getShadowStyles()Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;
    .locals 1

    .line 28
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->shadowStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->backgroundStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->borderStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;

    if-nez v2, :cond_1

    move v2, v1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->shadowStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;

    if-nez v2, :cond_2

    move v2, v1

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;->hashCode()I

    move-result v2

    :goto_2
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->badgeStyle:Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;

    if-nez v2, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v2}, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;->hashCode()I

    move-result v1

    :goto_3
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PresentedStackPartial(backgroundStyles="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->backgroundStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BackgroundStyles;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", borderStyles="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->borderStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/BorderStyles;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", shadowStyles="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->shadowStyles:Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ShadowStyles;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", badgeStyle="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->badgeStyle:Lcom/revenuecat/purchases/ui/revenuecatui/components/style/BadgeStyle;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", partial="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedStackPartial;->partial:Lcom/revenuecat/purchases/paywalls/components/PartialStackComponent;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
