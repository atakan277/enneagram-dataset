.class public Lorg/commonmark/internal/util/LinkScanner;
.super Ljava/lang/Object;
.source "LinkScanner.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static scanLinkDestination(Lorg/commonmark/internal/inline/Scanner;)Z
    .locals 4

    .line 38
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    const/16 v0, 0x3c

    .line 42
    invoke-virtual {p0, v0}, Lorg/commonmark/internal/inline/Scanner;->next(C)Z

    move-result v2

    if-eqz v2, :cond_5

    .line 43
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    .line 44
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->peek()C

    move-result v2

    const/16 v3, 0xa

    if-eq v2, v3, :cond_4

    if-eq v2, v0, :cond_4

    const/16 v3, 0x3e

    if-eq v2, v3, :cond_3

    const/16 v3, 0x5c

    if-eq v2, v3, :cond_2

    .line 58
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    goto :goto_0

    .line 46
    :cond_2
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    .line 47
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->peek()C

    move-result v2

    invoke-static {v2}, Lorg/commonmark/internal/util/Parsing;->isEscapable(C)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 48
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    goto :goto_0

    .line 55
    :cond_3
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    const/4 p0, 0x1

    return p0

    :cond_4
    return v1

    .line 63
    :cond_5
    invoke-static {p0}, Lorg/commonmark/internal/util/LinkScanner;->scanLinkDestinationWithBalancedParens(Lorg/commonmark/internal/inline/Scanner;)Z

    move-result p0

    return p0
.end method

.method private static scanLinkDestinationWithBalancedParens(Lorg/commonmark/internal/inline/Scanner;)Z
    .locals 7

    const/4 v0, 0x0

    const/4 v1, 0x1

    move v3, v0

    move v2, v1

    .line 124
    :goto_0
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    .line 125
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->peek()C

    move-result v4

    const/16 v5, 0x20

    if-eq v4, v5, :cond_7

    const/16 v6, 0x5c

    if-eq v4, v6, :cond_5

    const/16 v6, 0x28

    if-eq v4, v6, :cond_3

    const/16 v5, 0x29

    if-eq v4, v5, :cond_1

    .line 153
    invoke-static {v4}, Ljava/lang/Character;->isISOControl(C)Z

    move-result v4

    if-eqz v4, :cond_0

    xor-int/lit8 p0, v2, 0x1

    return p0

    .line 156
    :cond_0
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    goto :goto_1

    :cond_1
    if-nez v3, :cond_2

    return v1

    :cond_2
    add-int/lit8 v3, v3, -0x1

    .line 149
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    goto :goto_1

    :cond_3
    add-int/lit8 v3, v3, 0x1

    if-le v3, v5, :cond_4

    return v0

    .line 141
    :cond_4
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    goto :goto_1

    .line 130
    :cond_5
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    .line 131
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->peek()C

    move-result v2

    invoke-static {v2}, Lorg/commonmark/internal/util/Parsing;->isEscapable(C)Z

    move-result v2

    if-eqz v2, :cond_6

    .line 132
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    :cond_6
    :goto_1
    move v2, v0

    goto :goto_0

    :cond_7
    xor-int/lit8 p0, v2, 0x1

    return p0

    :cond_8
    return v1
.end method

.method public static scanLinkLabelContent(Lorg/commonmark/internal/inline/Scanner;)Z
    .locals 2

    .line 13
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->hasNext()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    .line 14
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->peek()C

    move-result v0

    packed-switch v0, :pswitch_data_0

    .line 28
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    goto :goto_0

    :pswitch_0
    return v1

    .line 16
    :pswitch_1
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    .line 17
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->peek()C

    move-result v0

    invoke-static {v0}, Lorg/commonmark/internal/util/Parsing;->isEscapable(C)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    goto :goto_0

    :pswitch_2
    const/4 p0, 0x0

    return p0

    :cond_1
    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x5b
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static scanLinkTitle(Lorg/commonmark/internal/inline/Scanner;)Z
    .locals 3

    .line 68
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 73
    :cond_0
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->peek()C

    move-result v0

    const/16 v2, 0x22

    if-eq v0, v2, :cond_2

    const/16 v2, 0x27

    if-eq v0, v2, :cond_2

    const/16 v2, 0x28

    if-eq v0, v2, :cond_1

    return v1

    :cond_1
    const/16 v2, 0x29

    .line 86
    :cond_2
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    .line 88
    invoke-static {p0, v2}, Lorg/commonmark/internal/util/LinkScanner;->scanLinkTitleContent(Lorg/commonmark/internal/inline/Scanner;C)Z

    move-result v0

    if-nez v0, :cond_3

    return v1

    .line 91
    :cond_3
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->hasNext()Z

    move-result v0

    if-nez v0, :cond_4

    return v1

    .line 94
    :cond_4
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    const/4 p0, 0x1

    return p0
.end method

.method public static scanLinkTitleContent(Lorg/commonmark/internal/inline/Scanner;C)Z
    .locals 3

    .line 99
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->hasNext()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_4

    .line 100
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->peek()C

    move-result v0

    const/16 v2, 0x5c

    if-ne v0, v2, :cond_1

    .line 102
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    .line 103
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->peek()C

    move-result v0

    invoke-static {v0}, Lorg/commonmark/internal/util/Parsing;->isEscapable(C)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 104
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    goto :goto_0

    :cond_1
    if-ne v0, p1, :cond_2

    return v1

    :cond_2
    const/16 v1, 0x29

    if-ne p1, v1, :cond_3

    const/16 v1, 0x28

    if-ne v0, v1, :cond_3

    const/4 p0, 0x0

    return p0

    .line 112
    :cond_3
    invoke-virtual {p0}, Lorg/commonmark/internal/inline/Scanner;->next()V

    goto :goto_0

    :cond_4
    return v1
.end method
