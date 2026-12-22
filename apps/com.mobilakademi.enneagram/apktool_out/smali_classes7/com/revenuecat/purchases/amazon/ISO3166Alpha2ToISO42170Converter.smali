.class public final Lcom/revenuecat/purchases/amazon/ISO3166Alpha2ToISO42170Converter;
.super Ljava/lang/Object;
.source "ISO3166Alpha2ToISO42170Converter.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/revenuecat/purchases/amazon/ISO3166Alpha2ToISO42170Converter;",
        "",
        "()V",
        "conversions",
        "",
        "",
        "convertOrEmpty",
        "iso3166Alpha2Code",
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


# static fields
.field public static final INSTANCE:Lcom/revenuecat/purchases/amazon/ISO3166Alpha2ToISO42170Converter;

.field private static final conversions:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 16

    new-instance v0, Lcom/revenuecat/purchases/amazon/ISO3166Alpha2ToISO42170Converter;

    invoke-direct {v0}, Lcom/revenuecat/purchases/amazon/ISO3166Alpha2ToISO42170Converter;-><init>()V

    sput-object v0, Lcom/revenuecat/purchases/amazon/ISO3166Alpha2ToISO42170Converter;->INSTANCE:Lcom/revenuecat/purchases/amazon/ISO3166Alpha2ToISO42170Converter;

    const/16 v0, 0xf5

    .line 8
    new-array v0, v0, [Lkotlin/Pair;

    const-string v1, "AF"

    const-string v2, "AFN"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 9
    const-string v1, "AL"

    const-string v2, "ALL"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 10
    const-string v1, "DZ"

    const-string v2, "DZD"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    .line 11
    const-string v1, "AS"

    const-string v2, "USD"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v3, 0x3

    aput-object v1, v0, v3

    .line 12
    const-string v1, "AD"

    const-string v3, "EUR"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v4, 0x4

    aput-object v1, v0, v4

    .line 13
    const-string v1, "AO"

    const-string v4, "AOA"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v4, 0x5

    aput-object v1, v0, v4

    .line 14
    const-string v1, "AI"

    const-string v4, "XCD"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v5, 0x6

    aput-object v1, v0, v5

    .line 15
    const-string v1, "AG"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v5, 0x7

    aput-object v1, v0, v5

    .line 16
    const-string v1, "AR"

    const-string v5, "ARS"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x8

    aput-object v1, v0, v5

    .line 17
    const-string v1, "AM"

    const-string v5, "AMD"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x9

    aput-object v1, v0, v5

    .line 18
    const-string v1, "AW"

    const-string v5, "AWG"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0xa

    aput-object v1, v0, v5

    .line 19
    const-string v1, "AU"

    const-string v5, "AUD"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v6, 0xb

    aput-object v1, v0, v6

    .line 20
    const-string v1, "AT"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v6, 0xc

    aput-object v1, v0, v6

    .line 21
    const-string v1, "AZ"

    const-string v6, "AZN"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v6, 0xd

    aput-object v1, v0, v6

    .line 22
    const-string v1, "BS"

    const-string v6, "BSD"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v6, 0xe

    aput-object v1, v0, v6

    .line 23
    const-string v1, "BH"

    const-string v6, "BHD"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v6, 0xf

    aput-object v1, v0, v6

    .line 24
    const-string v1, "BD"

    const-string v6, "BDT"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v6, 0x10

    aput-object v1, v0, v6

    .line 25
    const-string v1, "BB"

    const-string v6, "BBD"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v6, 0x11

    aput-object v1, v0, v6

    .line 26
    const-string v1, "BY"

    const-string v6, "BYR"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v6, 0x12

    aput-object v1, v0, v6

    .line 27
    const-string v1, "BE"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v6, 0x13

    aput-object v1, v0, v6

    .line 28
    const-string v1, "BZ"

    const-string v6, "BZD"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v6, 0x14

    aput-object v1, v0, v6

    .line 29
    const-string v1, "BJ"

    const-string v6, "XOF"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x15

    aput-object v1, v0, v7

    .line 30
    const-string v1, "BM"

    const-string v7, "BMD"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x16

    aput-object v1, v0, v7

    .line 31
    const-string v1, "BT"

    const-string v7, "INR"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v8, 0x17

    aput-object v1, v0, v8

    .line 32
    const-string v1, "BO"

    const-string v8, "BOB"

    invoke-static {v1, v8}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v8, 0x18

    aput-object v1, v0, v8

    .line 33
    const-string v1, "BQ"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v8, 0x19

    aput-object v1, v0, v8

    .line 34
    const-string v1, "BA"

    const-string v8, "BAM"

    invoke-static {v1, v8}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v8, 0x1a

    aput-object v1, v0, v8

    .line 35
    const-string v1, "BW"

    const-string v8, "BWP"

    invoke-static {v1, v8}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v8, 0x1b

    aput-object v1, v0, v8

    .line 36
    const-string v1, "BV"

    const-string v8, "NOK"

    invoke-static {v1, v8}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x1c

    aput-object v1, v0, v9

    .line 37
    const-string v1, "BR"

    const-string v9, "BRL"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x1d

    aput-object v1, v0, v9

    .line 38
    const-string v1, "IO"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x1e

    aput-object v1, v0, v9

    .line 39
    const-string v1, "BN"

    const-string v9, "BND"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x1f

    aput-object v1, v0, v9

    .line 40
    const-string v1, "BG"

    const-string v9, "BGN"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x20

    aput-object v1, v0, v9

    .line 41
    const-string v1, "BF"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x21

    aput-object v1, v0, v9

    .line 42
    const-string v1, "BI"

    const-string v9, "BIF"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x22

    aput-object v1, v0, v9

    .line 43
    const-string v1, "KH"

    const-string v9, "KHR"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x23

    aput-object v1, v0, v9

    .line 44
    const-string v1, "CM"

    const-string v9, "XAF"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x24

    aput-object v1, v0, v10

    .line 45
    const-string v1, "CA"

    const-string v10, "CAD"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x25

    aput-object v1, v0, v10

    .line 46
    const-string v1, "CV"

    const-string v10, "CVE"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x26

    aput-object v1, v0, v10

    .line 47
    const-string v1, "KY"

    const-string v10, "KYD"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x27

    aput-object v1, v0, v10

    .line 48
    const-string v1, "CF"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x28

    aput-object v1, v0, v10

    .line 49
    const-string v1, "TD"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x29

    aput-object v1, v0, v10

    .line 50
    const-string v1, "CL"

    const-string v10, "CLP"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x2a

    aput-object v1, v0, v10

    .line 51
    const-string v1, "CN"

    const-string v10, "CNY"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x2b

    aput-object v1, v0, v10

    .line 52
    const-string v1, "CX"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x2c

    aput-object v1, v0, v10

    .line 53
    const-string v1, "CC"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x2d

    aput-object v1, v0, v10

    .line 54
    const-string v1, "CO"

    const-string v10, "COP"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x2e

    aput-object v1, v0, v10

    .line 55
    const-string v1, "KM"

    const-string v10, "KMF"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x2f

    aput-object v1, v0, v10

    .line 56
    const-string v1, "CG"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v10, 0x30

    aput-object v1, v0, v10

    .line 57
    const-string v1, "CK"

    const-string v10, "NZD"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v11, 0x31

    aput-object v1, v0, v11

    .line 58
    const-string v1, "CR"

    const-string v11, "CRC"

    invoke-static {v1, v11}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v11, 0x32

    aput-object v1, v0, v11

    .line 59
    const-string v1, "HR"

    const-string v11, "HRK"

    invoke-static {v1, v11}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v11, 0x33

    aput-object v1, v0, v11

    .line 60
    const-string v1, "CU"

    const-string v11, "CUP"

    invoke-static {v1, v11}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v11, 0x34

    aput-object v1, v0, v11

    .line 61
    const-string v1, "CW"

    const-string v11, "ANG"

    invoke-static {v1, v11}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x35

    aput-object v1, v0, v12

    .line 62
    const-string v1, "CY"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x36

    aput-object v1, v0, v12

    .line 63
    const-string v1, "CZ"

    const-string v12, "CZK"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x37

    aput-object v1, v0, v12

    .line 64
    const-string v1, "CI"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x38

    aput-object v1, v0, v12

    .line 65
    const-string v1, "DK"

    const-string v12, "DKK"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x39

    aput-object v1, v0, v13

    .line 66
    const-string v1, "DJ"

    const-string v13, "DJF"

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x3a

    aput-object v1, v0, v13

    .line 67
    const-string v1, "DM"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x3b

    aput-object v1, v0, v13

    .line 68
    const-string v1, "DO"

    const-string v13, "DOP"

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x3c

    aput-object v1, v0, v13

    .line 69
    const-string v1, "EC"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x3d

    aput-object v1, v0, v13

    .line 70
    const-string v1, "EG"

    const-string v13, "EGP"

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x3e

    aput-object v1, v0, v13

    .line 71
    const-string v1, "SV"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x3f

    aput-object v1, v0, v13

    .line 72
    const-string v1, "GQ"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x40

    aput-object v1, v0, v13

    .line 73
    const-string v1, "ER"

    const-string v13, "ERN"

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x41

    aput-object v1, v0, v13

    .line 74
    const-string v1, "EE"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x42

    aput-object v1, v0, v13

    .line 75
    const-string v1, "ET"

    const-string v13, "ETB"

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x43

    aput-object v1, v0, v13

    .line 76
    const-string v1, "FK"

    const-string v13, "FKP"

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x44

    aput-object v1, v0, v13

    .line 77
    const-string v1, "FO"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x45

    aput-object v1, v0, v13

    .line 78
    const-string v1, "FJ"

    const-string v13, "FJD"

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x46

    aput-object v1, v0, v13

    .line 79
    const-string v1, "FI"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x47

    aput-object v1, v0, v13

    .line 80
    const-string v1, "FR"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x48

    aput-object v1, v0, v13

    .line 81
    const-string v1, "GF"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x49

    aput-object v1, v0, v13

    .line 82
    const-string v1, "PF"

    const-string v13, "XPF"

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x4a

    aput-object v1, v0, v14

    .line 83
    const-string v1, "TF"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x4b

    aput-object v1, v0, v14

    .line 84
    const-string v1, "GA"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x4c

    aput-object v1, v0, v9

    .line 85
    const-string v1, "GM"

    const-string v9, "GMD"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x4d

    aput-object v1, v0, v9

    .line 86
    const-string v1, "GE"

    const-string v9, "GEL"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x4e

    aput-object v1, v0, v9

    .line 87
    const-string v1, "DE"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x4f

    aput-object v1, v0, v9

    .line 88
    const-string v1, "GH"

    const-string v9, "GHS"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x50

    aput-object v1, v0, v9

    .line 89
    const-string v1, "GI"

    const-string v9, "GIP"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x51

    aput-object v1, v0, v9

    .line 90
    const-string v1, "GR"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x52

    aput-object v1, v0, v9

    .line 91
    const-string v1, "GL"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x53

    aput-object v1, v0, v9

    .line 92
    const-string v1, "GD"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x54

    aput-object v1, v0, v9

    .line 93
    const-string v1, "GP"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x55

    aput-object v1, v0, v9

    .line 94
    const-string v1, "GU"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x56

    aput-object v1, v0, v9

    .line 95
    const-string v1, "GT"

    const-string v9, "GTQ"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v9, 0x57

    aput-object v1, v0, v9

    .line 96
    const-string v1, "GG"

    const-string v9, "GBP"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x58

    aput-object v1, v0, v12

    .line 97
    const-string v1, "GN"

    const-string v12, "GNF"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x59

    aput-object v1, v0, v12

    .line 98
    const-string v1, "GW"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x5a

    aput-object v1, v0, v12

    .line 99
    const-string v1, "GY"

    const-string v12, "GYD"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x5b

    aput-object v1, v0, v12

    .line 100
    const-string v1, "HT"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x5c

    aput-object v1, v0, v12

    .line 101
    const-string v1, "HM"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x5d

    aput-object v1, v0, v12

    .line 102
    const-string v1, "VA"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x5e

    aput-object v1, v0, v12

    .line 103
    const-string v1, "HN"

    const-string v12, "HNL"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x5f

    aput-object v1, v0, v12

    .line 104
    const-string v1, "HK"

    const-string v12, "HKD"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x60

    aput-object v1, v0, v12

    .line 105
    const-string v1, "HU"

    const-string v12, "HUF"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x61

    aput-object v1, v0, v12

    .line 106
    const-string v1, "IS"

    const-string v12, "ISK"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x62

    aput-object v1, v0, v12

    .line 107
    const-string v1, "IN"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x63

    aput-object v1, v0, v7

    .line 108
    const-string v1, "ID"

    const-string v7, "IDR"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x64

    aput-object v1, v0, v7

    .line 109
    const-string v1, "IR"

    const-string v7, "IRR"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x65

    aput-object v1, v0, v7

    .line 110
    const-string v1, "IQ"

    const-string v7, "IQD"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x66

    aput-object v1, v0, v7

    .line 111
    const-string v1, "IE"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x67

    aput-object v1, v0, v7

    .line 112
    const-string v1, "IM"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x68

    aput-object v1, v0, v7

    .line 113
    const-string v1, "IL"

    const-string v7, "ILS"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x69

    aput-object v1, v0, v7

    .line 114
    const-string v1, "IT"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x6a

    aput-object v1, v0, v7

    .line 115
    const-string v1, "JM"

    const-string v7, "JMD"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x6b

    aput-object v1, v0, v7

    .line 116
    const-string v1, "JP"

    const-string v7, "JPY"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x6c

    aput-object v1, v0, v7

    .line 117
    const-string v1, "JE"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x6d

    aput-object v1, v0, v7

    .line 118
    const-string v1, "JO"

    const-string v7, "JOD"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x6e

    aput-object v1, v0, v7

    .line 119
    const-string v1, "KZ"

    const-string v7, "KZT"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x6f

    aput-object v1, v0, v7

    .line 120
    const-string v1, "KE"

    const-string v7, "KES"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x70

    aput-object v1, v0, v7

    .line 121
    const-string v1, "KI"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x71

    aput-object v1, v0, v7

    .line 122
    const-string v1, "KP"

    const-string v7, "KPW"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x72

    aput-object v1, v0, v7

    .line 123
    const-string v1, "KR"

    const-string v7, "KRW"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x73

    aput-object v1, v0, v7

    .line 124
    const-string v1, "KW"

    const-string v7, "KWD"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x74

    aput-object v1, v0, v7

    .line 125
    const-string v1, "KG"

    const-string v7, "KGS"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x75

    aput-object v1, v0, v7

    .line 126
    const-string v1, "LA"

    const-string v7, "LAK"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x76

    aput-object v1, v0, v7

    .line 127
    const-string v1, "LV"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x77

    aput-object v1, v0, v7

    .line 128
    const-string v1, "LB"

    const-string v7, "LBP"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v7, 0x78

    aput-object v1, v0, v7

    .line 129
    const-string v1, "LS"

    const-string v7, "ZAR"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x79

    aput-object v1, v0, v12

    .line 130
    const-string v1, "LR"

    const-string v12, "LRD"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x7a

    aput-object v1, v0, v12

    .line 131
    const-string v1, "LY"

    const-string v12, "LYD"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v12, 0x7b

    aput-object v1, v0, v12

    .line 132
    const-string v1, "LI"

    const-string v12, "CHF"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x7c

    aput-object v1, v0, v14

    .line 133
    const-string v1, "LT"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x7d

    aput-object v1, v0, v14

    .line 134
    const-string v1, "LU"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x7e

    aput-object v1, v0, v14

    .line 135
    const-string v1, "MO"

    const-string v14, "MOP"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x7f

    aput-object v1, v0, v14

    .line 136
    const-string v1, "MK"

    const-string v14, "MKD"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x80

    aput-object v1, v0, v14

    .line 137
    const-string v1, "MG"

    const-string v14, "MGA"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x81

    aput-object v1, v0, v14

    .line 138
    const-string v1, "MW"

    const-string v14, "MWK"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x82

    aput-object v1, v0, v14

    .line 139
    const-string v1, "MY"

    const-string v14, "MYR"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x83

    aput-object v1, v0, v14

    .line 140
    const-string v1, "MV"

    const-string v14, "MVR"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x84

    aput-object v1, v0, v14

    .line 141
    const-string v1, "ML"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x85

    aput-object v1, v0, v14

    .line 142
    const-string v1, "MT"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x86

    aput-object v1, v0, v14

    .line 143
    const-string v1, "MH"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x87

    aput-object v1, v0, v14

    .line 144
    const-string v1, "MQ"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x88

    aput-object v1, v0, v14

    .line 145
    const-string v1, "MR"

    const-string v14, "MRO"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x89

    aput-object v1, v0, v14

    .line 146
    const-string v1, "MU"

    const-string v14, "MUR"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x8a

    aput-object v1, v0, v14

    .line 147
    const-string v1, "YT"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x8b

    aput-object v1, v0, v14

    .line 148
    const-string v1, "MX"

    const-string v14, "MXN"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x8c

    aput-object v1, v0, v14

    .line 149
    const-string v1, "FM"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x8d

    aput-object v1, v0, v14

    .line 150
    const-string v1, "MD"

    const-string v14, "MDL"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x8e

    aput-object v1, v0, v14

    .line 151
    const-string v1, "MC"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x8f

    aput-object v1, v0, v14

    .line 152
    const-string v1, "MN"

    const-string v14, "MNT"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x90

    aput-object v1, v0, v14

    .line 153
    const-string v1, "ME"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x91

    aput-object v1, v0, v14

    .line 154
    const-string v1, "MS"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v14, 0x92

    aput-object v1, v0, v14

    .line 155
    const-string v1, "MA"

    const-string v14, "MAD"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x93

    aput-object v1, v0, v15

    .line 156
    const-string v1, "MZ"

    const-string v15, "MZN"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x94

    aput-object v1, v0, v15

    .line 157
    const-string v1, "MM"

    const-string v15, "MMK"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x95

    aput-object v1, v0, v15

    .line 158
    const-string v1, "NA"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x96

    aput-object v1, v0, v15

    .line 159
    const-string v1, "NR"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x97

    aput-object v1, v0, v15

    .line 160
    const-string v1, "NP"

    const-string v15, "NPR"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x98

    aput-object v1, v0, v15

    .line 161
    const-string v1, "NL"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x99

    aput-object v1, v0, v15

    .line 162
    const-string v1, "NC"

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x9a

    aput-object v1, v0, v15

    .line 163
    const-string v1, "NZ"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x9b

    aput-object v1, v0, v15

    .line 164
    const-string v1, "NI"

    const-string v15, "NIO"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x9c

    aput-object v1, v0, v15

    .line 165
    const-string v1, "NE"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x9d

    aput-object v1, v0, v15

    .line 166
    const-string v1, "NG"

    const-string v15, "NGN"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x9e

    aput-object v1, v0, v15

    .line 167
    const-string v1, "NU"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0x9f

    aput-object v1, v0, v15

    .line 168
    const-string v1, "NF"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xa0

    aput-object v1, v0, v15

    .line 169
    const-string v1, "MP"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xa1

    aput-object v1, v0, v15

    .line 170
    const-string v1, "NO"

    invoke-static {v1, v8}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xa2

    aput-object v1, v0, v15

    .line 171
    const-string v1, "OM"

    const-string v15, "OMR"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xa3

    aput-object v1, v0, v15

    .line 172
    const-string v1, "PK"

    const-string v15, "PKR"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xa4

    aput-object v1, v0, v15

    .line 173
    const-string v1, "PW"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xa5

    aput-object v1, v0, v15

    .line 174
    const-string v1, "PA"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xa6

    aput-object v1, v0, v15

    .line 175
    const-string v1, "PG"

    const-string v15, "PGK"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xa7

    aput-object v1, v0, v15

    .line 176
    const-string v1, "PY"

    const-string v15, "PYG"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xa8

    aput-object v1, v0, v15

    .line 177
    const-string v1, "PE"

    const-string v15, "PEN"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xa9

    aput-object v1, v0, v15

    .line 178
    const-string v1, "PH"

    const-string v15, "PHP"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xaa

    aput-object v1, v0, v15

    .line 179
    const-string v1, "PN"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xab

    aput-object v1, v0, v15

    .line 180
    const-string v1, "PL"

    const-string v15, "PLN"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xac

    aput-object v1, v0, v15

    .line 181
    const-string v1, "PT"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xad

    aput-object v1, v0, v15

    .line 182
    const-string v1, "PR"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xae

    aput-object v1, v0, v15

    .line 183
    const-string v1, "QA"

    const-string v15, "QAR"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xaf

    aput-object v1, v0, v15

    .line 184
    const-string v1, "RO"

    const-string v15, "RON"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xb0

    aput-object v1, v0, v15

    .line 185
    const-string v1, "RU"

    const-string v15, "RUB"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xb1

    aput-object v1, v0, v15

    .line 186
    const-string v1, "RW"

    const-string v15, "RWF"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xb2

    aput-object v1, v0, v15

    .line 187
    const-string v1, "RE"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xb3

    aput-object v1, v0, v15

    .line 188
    const-string v1, "BL"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xb4

    aput-object v1, v0, v15

    .line 189
    const-string v1, "SH"

    const-string v15, "SHP"

    invoke-static {v1, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xb5

    aput-object v1, v0, v15

    .line 190
    const-string v1, "KN"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xb6

    aput-object v1, v0, v15

    .line 191
    const-string v1, "LC"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xb7

    aput-object v1, v0, v15

    .line 192
    const-string v1, "MF"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xb8

    aput-object v1, v0, v15

    .line 193
    const-string v1, "PM"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v15, 0xb9

    aput-object v1, v0, v15

    .line 194
    const-string v1, "VC"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xba

    aput-object v1, v0, v4

    .line 195
    const-string v1, "WS"

    const-string v4, "WST"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xbb

    aput-object v1, v0, v4

    .line 196
    const-string v1, "SM"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xbc

    aput-object v1, v0, v4

    .line 197
    const-string v1, "ST"

    const-string v4, "STD"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xbd

    aput-object v1, v0, v4

    .line 198
    const-string v1, "SA"

    const-string v4, "SAR"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xbe

    aput-object v1, v0, v4

    .line 199
    const-string v1, "SN"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xbf

    aput-object v1, v0, v4

    .line 200
    const-string v1, "RS"

    const-string v4, "RSD"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xc0

    aput-object v1, v0, v4

    .line 201
    const-string v1, "SC"

    const-string v4, "SCR"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xc1

    aput-object v1, v0, v4

    .line 202
    const-string v1, "SL"

    const-string v4, "SLL"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xc2

    aput-object v1, v0, v4

    .line 203
    const-string v1, "SG"

    const-string v4, "SGD"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xc3

    aput-object v1, v0, v4

    .line 204
    const-string v1, "SX"

    invoke-static {v1, v11}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xc4

    aput-object v1, v0, v4

    .line 205
    const-string v1, "SK"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xc5

    aput-object v1, v0, v4

    .line 206
    const-string v1, "SI"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xc6

    aput-object v1, v0, v4

    .line 207
    const-string v1, "SB"

    const-string v4, "SBD"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xc7

    aput-object v1, v0, v4

    .line 208
    const-string v1, "SO"

    const-string v4, "SOS"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xc8

    aput-object v1, v0, v4

    .line 209
    const-string v1, "ZA"

    invoke-static {v1, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xc9

    aput-object v1, v0, v4

    .line 210
    const-string v1, "SS"

    const-string v4, "SSP"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xca

    aput-object v1, v0, v4

    .line 211
    const-string v1, "ES"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xcb

    aput-object v1, v0, v4

    .line 212
    const-string v1, "LK"

    const-string v4, "LKR"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xcc

    aput-object v1, v0, v4

    .line 213
    const-string v1, "SD"

    const-string v4, "SDG"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xcd

    aput-object v1, v0, v4

    .line 214
    const-string v1, "SR"

    const-string v4, "SRD"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xce

    aput-object v1, v0, v4

    .line 215
    const-string v1, "SJ"

    invoke-static {v1, v8}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xcf

    aput-object v1, v0, v4

    .line 216
    const-string v1, "SZ"

    const-string v4, "SZL"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xd0

    aput-object v1, v0, v4

    .line 217
    const-string v1, "SE"

    const-string v4, "SEK"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xd1

    aput-object v1, v0, v4

    .line 218
    const-string v1, "CH"

    invoke-static {v1, v12}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xd2

    aput-object v1, v0, v4

    .line 219
    const-string v1, "SY"

    const-string v4, "SYP"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xd3

    aput-object v1, v0, v4

    .line 220
    const-string v1, "TW"

    const-string v4, "TWD"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xd4

    aput-object v1, v0, v4

    .line 221
    const-string v1, "TJ"

    const-string v4, "TJS"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xd5

    aput-object v1, v0, v4

    .line 222
    const-string v1, "TZ"

    const-string v4, "TZS"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xd6

    aput-object v1, v0, v4

    .line 223
    const-string v1, "TH"

    const-string v4, "THB"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xd7

    aput-object v1, v0, v4

    .line 224
    const-string v1, "TL"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xd8

    aput-object v1, v0, v4

    .line 225
    const-string v1, "TG"

    invoke-static {v1, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xd9

    aput-object v1, v0, v4

    .line 226
    const-string v1, "TK"

    invoke-static {v1, v10}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xda

    aput-object v1, v0, v4

    .line 227
    const-string v1, "TO"

    const-string v4, "TOP"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xdb

    aput-object v1, v0, v4

    .line 228
    const-string v1, "TT"

    const-string v4, "TTD"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xdc

    aput-object v1, v0, v4

    .line 229
    const-string v1, "TN"

    const-string v4, "TND"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xdd

    aput-object v1, v0, v4

    .line 230
    const-string v1, "TR"

    const-string v4, "TRY"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xde

    aput-object v1, v0, v4

    .line 231
    const-string v1, "TM"

    const-string v4, "TMT"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xdf

    aput-object v1, v0, v4

    .line 232
    const-string v1, "TC"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xe0

    aput-object v1, v0, v4

    .line 233
    const-string v1, "TV"

    invoke-static {v1, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xe1

    aput-object v1, v0, v4

    .line 234
    const-string v1, "UG"

    const-string v4, "UGX"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xe2

    aput-object v1, v0, v4

    .line 235
    const-string v1, "UA"

    const-string v4, "UAH"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xe3

    aput-object v1, v0, v4

    .line 236
    const-string v1, "AE"

    const-string v4, "AED"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xe4

    aput-object v1, v0, v4

    .line 237
    const-string v1, "GB"

    invoke-static {v1, v9}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xe5

    aput-object v1, v0, v4

    .line 238
    const-string v1, "US"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xe6

    aput-object v1, v0, v4

    .line 239
    const-string v1, "UM"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xe7

    aput-object v1, v0, v4

    .line 240
    const-string v1, "UY"

    const-string v4, "UYU"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xe8

    aput-object v1, v0, v4

    .line 241
    const-string v1, "UZ"

    const-string v4, "UZS"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xe9

    aput-object v1, v0, v4

    .line 242
    const-string v1, "VU"

    const-string v4, "VUV"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xea

    aput-object v1, v0, v4

    .line 243
    const-string v1, "VE"

    const-string v4, "VEF"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xeb

    aput-object v1, v0, v4

    .line 244
    const-string v1, "VN"

    const-string v4, "VND"

    invoke-static {v1, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xec

    aput-object v1, v0, v4

    .line 245
    const-string v1, "VG"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v4, 0xed

    aput-object v1, v0, v4

    .line 246
    const-string v1, "VI"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v2, 0xee

    aput-object v1, v0, v2

    .line 247
    const-string v1, "WF"

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v2, 0xef

    aput-object v1, v0, v2

    .line 248
    const-string v1, "EH"

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v2, 0xf0

    aput-object v1, v0, v2

    .line 249
    const-string v1, "YE"

    const-string v2, "YER"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v2, 0xf1

    aput-object v1, v0, v2

    .line 250
    const-string v1, "ZM"

    const-string v2, "ZMW"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v2, 0xf2

    aput-object v1, v0, v2

    .line 251
    const-string v1, "ZW"

    const-string v2, "ZWL"

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v2, 0xf3

    aput-object v1, v0, v2

    .line 252
    const-string v1, "AX"

    invoke-static {v1, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v2, 0xf4

    aput-object v1, v0, v2

    .line 7
    invoke-static {v0}, Lkotlin/collections/MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lcom/revenuecat/purchases/amazon/ISO3166Alpha2ToISO42170Converter;->conversions:Ljava/util/Map;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final convertOrEmpty(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "iso3166Alpha2Code"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    sget-object v0, Lcom/revenuecat/purchases/amazon/ISO3166Alpha2ToISO42170Converter;->conversions:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    return-object p1
.end method
