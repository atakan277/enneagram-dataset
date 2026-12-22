.class public final Lcoil/request/Svgs;
.super Ljava/lang/Object;
.source "Svgs.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u0002\u001a\u000c\u0010\u0000\u001a\u0004\u0018\u00010\u0002*\u00020\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "css",
        "Lcoil/request/ImageRequest$Builder;",
        "",
        "Lcoil/request/Parameters;",
        "coil-svg_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final css(Lcoil/request/ImageRequest$Builder;Ljava/lang/String;)Lcoil/request/ImageRequest$Builder;
    .locals 6

    const/4 v4, 0x4

    const/4 v5, 0x0

    .line 13
    const-string v1, "coil#css"

    const/4 v3, 0x0

    move-object v0, p0

    move-object v2, p1

    invoke-static/range {v0 .. v5}, Lcoil/request/ImageRequest$Builder;->setParameter$default(Lcoil/request/ImageRequest$Builder;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Lcoil/request/ImageRequest$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static final css(Lcoil/request/Parameters;)Ljava/lang/String;
    .locals 1

    .line 19
    const-string v0, "coil#css"

    invoke-virtual {p0, v0}, Lcoil/request/Parameters;->value(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    return-object p0
.end method
