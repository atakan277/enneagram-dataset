.class abstract Lcom/revenuecat/purchases/ui/revenuecatui/composables/ImageSource;
.super Ljava/lang/Object;
.source "RemoteImage.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/revenuecat/purchases/ui/revenuecatui/composables/ImageSource$Local;,
        Lcom/revenuecat/purchases/ui/revenuecatui/composables/ImageSource$Remote;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00083\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0007\u0008\u0004\u00a2\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0001X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005\u0082\u0001\u0002\u0008\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/revenuecat/purchases/ui/revenuecatui/composables/ImageSource;",
        "",
        "()V",
        "data",
        "getData",
        "()Ljava/lang/Object;",
        "Local",
        "Remote",
        "Lcom/revenuecat/purchases/ui/revenuecatui/composables/ImageSource$Local;",
        "Lcom/revenuecat/purchases/ui/revenuecatui/composables/ImageSource$Remote;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 85
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/composables/ImageSource;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract getData()Ljava/lang/Object;
.end method
