.class public final Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomParcelizableFontProvider;
.super Ljava/lang/Object;
.source "CustomParcelizableFontProvider.kt"

# interfaces
.implements Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomParcelizableFontProvider;",
        "Lcom/revenuecat/purchases/ui/revenuecatui/fonts/ParcelizableFontProvider;",
        "fontFamily",
        "Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;",
        "(Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;)V",
        "getFont",
        "type",
        "Lcom/revenuecat/purchases/ui/revenuecatui/fonts/TypographyType;",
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
.field private final fontFamily:Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;)V
    .locals 1

    const-string v0, "fontFamily"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomParcelizableFontProvider;->fontFamily:Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;

    return-void
.end method


# virtual methods
.method public getFont(Lcom/revenuecat/purchases/ui/revenuecatui/fonts/TypographyType;)Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;
    .locals 1

    const-string/jumbo v0, "type"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    iget-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomParcelizableFontProvider;->fontFamily:Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;

    return-object p1
.end method
