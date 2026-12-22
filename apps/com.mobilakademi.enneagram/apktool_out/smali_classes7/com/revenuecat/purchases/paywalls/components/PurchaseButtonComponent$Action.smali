.class public final enum Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;
.super Ljava/lang/Enum;
.source "PurchaseButtonComponent.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Action"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action$Companion;,
        Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action$WhenMappings;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0087\u0001\u0018\u0000 \u00082\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0008B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;",
        "",
        "(Ljava/lang/String;I)V",
        "toMethod",
        "Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method;",
        "IN_APP_CHECKOUT",
        "WEB_CHECKOUT",
        "WEB_PRODUCT_SELECTION",
        "Companion",
        "purchases_defaultsRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlinx/serialization/Serializable;
    with = Lcom/revenuecat/purchases/paywalls/components/ActionDeserializer;
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

.field public static final Companion:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action$Companion;

.field public static final enum IN_APP_CHECKOUT:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

.field public static final enum WEB_CHECKOUT:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

.field public static final enum WEB_PRODUCT_SELECTION:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;


# direct methods
.method private static final synthetic $values()[Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;
    .locals 3

    sget-object v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->IN_APP_CHECKOUT:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    sget-object v1, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->WEB_CHECKOUT:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    sget-object v2, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->WEB_PRODUCT_SELECTION:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    filled-new-array {v0, v1, v2}, [Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 25
    new-instance v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    const-string v1, "IN_APP_CHECKOUT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->IN_APP_CHECKOUT:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    .line 26
    new-instance v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    const-string v1, "WEB_CHECKOUT"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->WEB_CHECKOUT:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    .line 27
    new-instance v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    const-string v1, "WEB_PRODUCT_SELECTION"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->WEB_PRODUCT_SELECTION:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    invoke-static {}, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->$values()[Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    move-result-object v0

    sput-object v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->$VALUES:[Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    new-instance v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->Companion:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action$Companion;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 23
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;
    .locals 1

    const-class v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    return-object p0
.end method

.method public static values()[Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;
    .locals 1

    sget-object v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->$VALUES:[Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;

    return-object v0
.end method


# virtual methods
.method public final toMethod()Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method;
    .locals 4

    .line 30
    sget-object v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Action;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    const/4 v2, 0x3

    const/4 v3, 0x0

    if-eq v0, v1, :cond_1

    if-ne v0, v2, :cond_0

    .line 33
    new-instance v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method$WebProductSelection;

    invoke-direct {v0, v3, v3, v2, v3}, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method$WebProductSelection;-><init>(Ljava/lang/Boolean;Lcom/revenuecat/purchases/paywalls/components/ButtonComponent$UrlMethod;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    check-cast v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method;

    return-object v0

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    .line 32
    :cond_1
    new-instance v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method$WebCheckout;

    invoke-direct {v0, v3, v3, v2, v3}, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method$WebCheckout;-><init>(Ljava/lang/Boolean;Lcom/revenuecat/purchases/paywalls/components/ButtonComponent$UrlMethod;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    check-cast v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method;

    return-object v0

    .line 31
    :cond_2
    sget-object v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method$InAppCheckout;->INSTANCE:Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method$InAppCheckout;

    check-cast v0, Lcom/revenuecat/purchases/paywalls/components/PurchaseButtonComponent$Method;

    return-object v0
.end method
