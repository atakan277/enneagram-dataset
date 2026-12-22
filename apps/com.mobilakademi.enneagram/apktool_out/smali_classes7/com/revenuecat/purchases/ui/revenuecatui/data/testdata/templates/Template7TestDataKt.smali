.class public final Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/templates/Template7TestDataKt;
.super Ljava/lang/Object;
.source "Template7TestData.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "template7",
        "Lcom/revenuecat/purchases/paywalls/PaywallData;",
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;",
        "getTemplate7",
        "(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;",
        "revenuecatui_defaultsRelease"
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
.method public static final getTemplate7(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;
    .locals 61

    const-string v0, "<this>"

    move-object/from16 v1, p0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    new-instance v1, Lcom/revenuecat/purchases/paywalls/PaywallData;

    .line 13
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v3

    const/4 v0, 0x3

    .line 15
    new-array v2, v0, [Lkotlin/Pair;

    new-instance v4, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Images;

    const/4 v8, 0x6

    const/4 v9, 0x0

    const-string v5, "954459_1703109702.png"

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v4 .. v9}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Images;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const-string v5, "basic"

    invoke-static {v5, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v4

    const/16 v18, 0x0

    aput-object v4, v2, v18

    .line 18
    new-instance v6, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Images;

    const/4 v10, 0x6

    const/4 v11, 0x0

    const-string v7, "954459_1692992845.png"

    const/4 v8, 0x0

    invoke-direct/range {v6 .. v11}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Images;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const-string/jumbo v4, "standard"

    invoke-static {v4, v6}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v6

    const/16 v19, 0x1

    aput-object v6, v2, v19

    .line 21
    new-instance v7, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Images;

    const/4 v11, 0x6

    const/4 v12, 0x0

    const-string v8, "954459_1701267532.jpeg"

    const/4 v10, 0x0

    invoke-direct/range {v7 .. v12}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Images;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const-string v6, "premium"

    invoke-static {v6, v7}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v7

    const/4 v8, 0x2

    aput-object v7, v2, v8

    .line 14
    invoke-static {v2}, Lkotlin/collections/MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v7

    .line 26
    new-array v2, v0, [Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Tier;

    new-instance v9, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Tier;

    .line 29
    sget-object v10, Lcom/revenuecat/purchases/PackageType;->ANNUAL:Lcom/revenuecat/purchases/PackageType;

    invoke-virtual {v10}, Lcom/revenuecat/purchases/PackageType;->getIdentifier()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 30
    sget-object v11, Lcom/revenuecat/purchases/PackageType;->MONTHLY:Lcom/revenuecat/purchases/PackageType;

    invoke-virtual {v11}, Lcom/revenuecat/purchases/PackageType;->getIdentifier()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    filled-new-array {v10, v11}, [Ljava/lang/String;

    move-result-object v10

    .line 28
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    .line 32
    sget-object v11, Lcom/revenuecat/purchases/PackageType;->ANNUAL:Lcom/revenuecat/purchases/PackageType;

    invoke-virtual {v11}, Lcom/revenuecat/purchases/PackageType;->getIdentifier()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 26
    invoke-direct {v9, v5, v10, v11}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Tier;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    aput-object v9, v2, v18

    .line 34
    new-instance v9, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Tier;

    .line 37
    sget-object v10, Lcom/revenuecat/purchases/PackageType;->TWO_MONTH:Lcom/revenuecat/purchases/PackageType;

    invoke-virtual {v10}, Lcom/revenuecat/purchases/PackageType;->getIdentifier()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 38
    sget-object v11, Lcom/revenuecat/purchases/PackageType;->SIX_MONTH:Lcom/revenuecat/purchases/PackageType;

    invoke-virtual {v11}, Lcom/revenuecat/purchases/PackageType;->getIdentifier()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    filled-new-array {v10, v11}, [Ljava/lang/String;

    move-result-object v10

    .line 36
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    .line 40
    sget-object v11, Lcom/revenuecat/purchases/PackageType;->SIX_MONTH:Lcom/revenuecat/purchases/PackageType;

    invoke-virtual {v11}, Lcom/revenuecat/purchases/PackageType;->getIdentifier()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 34
    invoke-direct {v9, v4, v10, v11}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Tier;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    aput-object v9, v2, v19

    .line 42
    new-instance v9, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Tier;

    .line 45
    sget-object v10, Lcom/revenuecat/purchases/PackageType;->THREE_MONTH:Lcom/revenuecat/purchases/PackageType;

    invoke-virtual {v10}, Lcom/revenuecat/purchases/PackageType;->getIdentifier()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 46
    sget-object v11, Lcom/revenuecat/purchases/PackageType;->LIFETIME:Lcom/revenuecat/purchases/PackageType;

    invoke-virtual {v11}, Lcom/revenuecat/purchases/PackageType;->getIdentifier()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    filled-new-array {v10, v11}, [Ljava/lang/String;

    move-result-object v10

    .line 44
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    .line 48
    sget-object v11, Lcom/revenuecat/purchases/PackageType;->THREE_MONTH:Lcom/revenuecat/purchases/PackageType;

    invoke-virtual {v11}, Lcom/revenuecat/purchases/PackageType;->getIdentifier()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 42
    invoke-direct {v9, v6, v10, v11}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Tier;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    aput-object v9, v2, v8

    .line 25
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v14

    .line 52
    new-instance v10, Ljava/net/URL;

    const-string v2, "https://revenuecat.com/tos"

    invoke-direct {v10, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 53
    new-instance v11, Ljava/net/URL;

    const-string v2, "https://revenuecat.com/privacy"

    invoke-direct {v11, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 55
    new-instance v12, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$ColorInformation;

    .line 56
    new-instance v20, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;

    .line 57
    new-instance v2, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    const-string v9, "#FFFFFF"

    invoke-direct {v2, v9}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 58
    new-instance v13, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    const-string v15, "#000000"

    invoke-direct {v13, v15}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 59
    new-instance v0, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    const-string v8, "#45c186"

    invoke-direct {v0, v8}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 60
    new-instance v8, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v25, v0

    const-string v0, "#ffffff"

    invoke-direct {v8, v0}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    const/16 v36, 0x7fcc

    const/16 v37, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    move-object/from16 v21, v2

    move-object/from16 v26, v8

    move-object/from16 v22, v13

    .line 56
    invoke-direct/range {v20 .. v37}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;-><init>(Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v2, v20

    const/4 v8, 0x0

    const/4 v13, 0x2

    .line 55
    invoke-direct {v12, v2, v8, v13, v8}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$ColorInformation;-><init>(Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v2, 0x3

    .line 65
    new-array v13, v2, [Lkotlin/Pair;

    new-instance v2, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$ColorInformation;

    .line 66
    new-instance v20, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;

    .line 67
    new-instance v8, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v8, v9}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v38, v1

    .line 68
    new-instance v1, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v1, v15}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v22, v1

    .line 69
    new-instance v1, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v1, v0}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v23, v1

    .line 70
    new-instance v1, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v39, v3

    const-string v3, "#30A0F8AA"

    invoke-direct {v1, v3}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v24, v1

    .line 71
    new-instance v1, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v40, v7

    const-string v7, "#3fc1f7"

    invoke-direct {v1, v7}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 72
    new-instance v7, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v7, v0}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v25, v1

    .line 73
    new-instance v1, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v26, v7

    const-string v7, "#2d7fc1"

    invoke-direct {v1, v7}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v28, v1

    .line 74
    new-instance v1, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v21, v8

    const-string v8, "#7676801F"

    invoke-direct {v1, v8}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v29, v1

    .line 75
    new-instance v1, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v41, v10

    const-string v10, "#100031"

    invoke-direct {v1, v10}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 76
    new-instance v10, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v30, v1

    const-string v1, "#eeeef0"

    invoke-direct {v10, v1}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v32, v10

    .line 77
    new-instance v10, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v10, v15}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v33, v10

    .line 78
    new-instance v10, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v10, v7}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 79
    new-instance v7, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v7, v15}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    const/16 v36, 0x440

    move-object/from16 v35, v7

    move-object/from16 v34, v10

    .line 66
    invoke-direct/range {v20 .. v37}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;-><init>(Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v7, v20

    const/4 v10, 0x2

    move-object/from16 v20, v11

    const/4 v11, 0x0

    .line 65
    invoke-direct {v2, v7, v11, v10, v11}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$ColorInformation;-><init>(Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-static {v5, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v2

    aput-object v2, v13, v18

    .line 82
    new-instance v2, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$ColorInformation;

    .line 83
    new-instance v42, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;

    .line 84
    new-instance v7, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v7, v9}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 85
    new-instance v10, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v10, v15}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 86
    new-instance v11, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v11, v0}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v21, v5

    .line 87
    new-instance v5, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v5, v3}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v46, v5

    .line 88
    new-instance v5, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v43, v7

    const-string v7, "#da4079"

    invoke-direct {v5, v7}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 89
    new-instance v7, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v7, v0}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v47, v5

    .line 90
    new-instance v5, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v48, v7

    const-string v7, "#cd0654"

    invoke-direct {v5, v7}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v50, v5

    .line 91
    new-instance v5, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v5, v8}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v51, v5

    .line 92
    new-instance v5, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v44, v10

    const-string v10, "#310217"

    invoke-direct {v5, v10}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 93
    new-instance v10, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v10, v1}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v52, v5

    .line 94
    new-instance v5, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v5, v15}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v55, v5

    .line 95
    new-instance v5, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v5, v7}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 96
    new-instance v7, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v7, v15}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    const/16 v58, 0x440

    const/16 v59, 0x0

    const/16 v49, 0x0

    const/16 v53, 0x0

    move-object/from16 v56, v5

    move-object/from16 v57, v7

    move-object/from16 v54, v10

    move-object/from16 v45, v11

    .line 83
    invoke-direct/range {v42 .. v59}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;-><init>(Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v5, v42

    const/4 v10, 0x2

    const/4 v11, 0x0

    .line 82
    invoke-direct {v2, v5, v11, v10, v11}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$ColorInformation;-><init>(Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-static {v4, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v2

    aput-object v2, v13, v19

    .line 99
    new-instance v2, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$ColorInformation;

    .line 100
    new-instance v42, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;

    .line 101
    new-instance v5, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v5, v9}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 102
    new-instance v7, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v7, v15}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 103
    new-instance v9, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v9, v0}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 104
    new-instance v10, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v10, v3}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 105
    new-instance v3, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    const-string v11, "#94d269"

    invoke-direct {v3, v11}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 106
    new-instance v11, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v11, v0}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 107
    new-instance v0, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v47, v3

    const-string v3, "#76c343"

    invoke-direct {v0, v3}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v50, v0

    .line 108
    new-instance v0, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v0, v8}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 109
    new-instance v8, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    move-object/from16 v51, v0

    const-string v0, "#213711"

    invoke-direct {v8, v0}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 110
    new-instance v0, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v0, v1}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 111
    new-instance v1, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v1, v15}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v54, v0

    .line 112
    new-instance v0, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v0, v3}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    .line 113
    new-instance v3, Lcom/revenuecat/purchases/paywalls/PaywallColor;

    invoke-direct {v3, v15}, Lcom/revenuecat/purchases/paywalls/PaywallColor;-><init>(Ljava/lang/String;)V

    move-object/from16 v56, v0

    move-object/from16 v55, v1

    move-object/from16 v57, v3

    move-object/from16 v43, v5

    move-object/from16 v44, v7

    move-object/from16 v52, v8

    move-object/from16 v45, v9

    move-object/from16 v46, v10

    move-object/from16 v48, v11

    .line 100
    invoke-direct/range {v42 .. v59}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;-><init>(Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;Lcom/revenuecat/purchases/paywalls/PaywallColor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v0, v42

    const/4 v10, 0x2

    const/4 v11, 0x0

    .line 99
    invoke-direct {v2, v0, v11, v10, v11}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$ColorInformation;-><init>(Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Colors;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-static {v6, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    aput-object v0, v13, v10

    .line 64
    invoke-static {v13}, Lkotlin/collections/MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v13

    .line 12
    new-instance v2, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration;

    const/16 v16, 0x102e

    const/16 v17, 0x0

    move-object v0, v4

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, v6

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x1

    const/4 v15, 0x0

    move-object/from16 v60, v1

    move-object/from16 v11, v20

    move-object/from16 v3, v39

    move-object/from16 v7, v40

    move-object v1, v0

    move/from16 v20, v10

    move-object/from16 v0, v21

    move-object/from16 v10, v41

    invoke-direct/range {v2 .. v17}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration;-><init>(Ljava/util/List;Ljava/lang/String;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Images;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Images;Ljava/util/Map;ZZLjava/net/URL;Ljava/net/URL;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$ColorInformation;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 118
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Constants;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Constants;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Constants;->getAssetBaseURL()Ljava/net/URL;

    move-result-object v4

    .line 120
    new-instance v21, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration;

    const/4 v3, 0x3

    .line 128
    new-array v5, v3, [Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    new-instance v6, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v10, 0x2

    const/4 v11, 0x0

    const-string v7, "Access to 10 cinematic LUTs"

    const/4 v8, 0x0

    const-string/jumbo v9, "tick"

    invoke-direct/range {v6 .. v11}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v6, v5, v18

    .line 132
    new-instance v7, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v11, 0x2

    const/4 v12, 0x0

    const-string v8, "Standard fonts"

    const/4 v9, 0x0

    const-string/jumbo v10, "tick"

    invoke-direct/range {v7 .. v12}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v7, v5, v19

    .line 136
    new-instance v8, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v12, 0x2

    const/4 v13, 0x0

    const-string v9, "2 templates"

    const/4 v10, 0x0

    const-string/jumbo v11, "tick"

    invoke-direct/range {v8 .. v13}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v8, v5, v20

    .line 127
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    const/16 v34, 0x892

    const/16 v35, 0x0

    .line 120
    const-string v22, "Get started with our Basic plan"

    const/16 v23, 0x0

    const-string/jumbo v24, "{{ price_per_period }}"

    const-string v25, "Start your {{ sub_offer_duration }} free trial"

    const/16 v26, 0x0

    const-string/jumbo v27, "{{ total_price_and_per_month }}"

    const-string v28, "Free for {{ sub_offer_duration }}, then {{ total_price_and_per_month }}"

    const/16 v29, 0x0

    const-string/jumbo v30, "{{ sub_period }}"

    const-string v32, "Basic"

    const/16 v33, 0x0

    invoke-direct/range {v21 .. v35}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v3, v21

    const-string v5, "en_US"

    invoke-static {v5, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v3

    .line 119
    invoke-static {v3}, Lkotlin/collections/MapsKt;->mapOf(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v6

    const/4 v3, 0x3

    .line 146
    new-array v7, v3, [Lkotlin/Pair;

    new-instance v21, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration;

    .line 154
    new-array v8, v3, [Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    new-instance v9, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v13, 0x2

    const/4 v14, 0x0

    const-string v10, "Access to 10 cinematic LUTs"

    const/4 v11, 0x0

    const-string/jumbo v12, "tick"

    invoke-direct/range {v9 .. v14}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v9, v8, v18

    .line 158
    new-instance v10, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v14, 0x2

    const-string v11, "Standard fonts"

    const/4 v12, 0x0

    const-string/jumbo v13, "tick"

    invoke-direct/range {v10 .. v15}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v10, v8, v19

    .line 162
    new-instance v11, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v15, 0x2

    const/16 v16, 0x0

    const-string v12, "2 templates"

    const/4 v13, 0x0

    const-string/jumbo v14, "tick"

    invoke-direct/range {v11 .. v16}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v11, v8, v20

    .line 153
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 146
    const-string v22, "Get started with our Basic plan"

    const-string v24, "Subscribe for {{ price_per_period }}"

    const-string v25, "Start your {{ sub_offer_duration }} free trial"

    const-string/jumbo v27, "{{ total_price_and_per_month }}"

    const-string/jumbo v28, "{{ total_price_and_per_month }} after {{ sub_offer_duration }} trial"

    const-string/jumbo v30, "{{ sub_period }}"

    const-string v32, "Basic"

    invoke-direct/range {v21 .. v35}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v3, v21

    invoke-static {v0, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    aput-object v0, v7, v18

    .line 169
    new-instance v21, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration;

    const/4 v3, 0x3

    .line 177
    new-array v0, v3, [Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    new-instance v8, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v12, 0x2

    const-string v9, "Access to 30 cinematic LUTs"

    const/4 v10, 0x0

    const-string/jumbo v11, "tick"

    invoke-direct/range {v8 .. v13}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v8, v0, v18

    .line 181
    new-instance v9, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v13, 0x2

    const/4 v14, 0x0

    const-string v10, "Pro fonts and transition effects"

    const/4 v11, 0x0

    const-string/jumbo v12, "tick"

    invoke-direct/range {v9 .. v14}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v9, v0, v19

    .line 185
    new-instance v10, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v14, 0x2

    const/4 v15, 0x0

    const-string v11, "10+ templates"

    const/4 v12, 0x0

    const-string/jumbo v13, "tick"

    invoke-direct/range {v10 .. v15}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v10, v0, v20

    .line 176
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 169
    const-string v22, "Get started with our Standard plan"

    const-string v24, "Subscribe for {{ price_per_period }}"

    const-string v25, "Start your {{ sub_offer_duration }} free trial"

    const-string/jumbo v27, "{{ total_price_and_per_month }}"

    const-string/jumbo v28, "{{ total_price_and_per_month }} after {{ sub_offer_duration }} trial"

    const-string/jumbo v30, "{{ sub_period }}"

    const-string v32, "Standard"

    invoke-direct/range {v21 .. v35}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v0, v21

    invoke-static {v1, v0}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    aput-object v0, v7, v19

    .line 192
    new-instance v21, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration;

    const/4 v3, 0x3

    .line 200
    new-array v0, v3, [Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    new-instance v8, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v12, 0x2

    const/4 v13, 0x0

    const-string v9, "Access to all 150 of our cinematic LUTs"

    const/4 v10, 0x0

    const-string/jumbo v11, "tick"

    invoke-direct/range {v8 .. v13}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v8, v0, v18

    .line 204
    new-instance v9, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v13, 0x2

    const/4 v14, 0x0

    const-string v10, "Custom design tools and transition effects"

    const/4 v11, 0x0

    const-string/jumbo v12, "tick"

    invoke-direct/range {v9 .. v14}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v9, v0, v19

    .line 208
    new-instance v10, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;

    const/4 v14, 0x2

    const-string v11, "100+ exclusive templates"

    const/4 v12, 0x0

    const-string/jumbo v13, "tick"

    invoke-direct/range {v10 .. v15}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration$Feature;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v10, v0, v20

    .line 199
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 192
    const-string v22, "Master the art of video editing"

    const-string v24, "Subscribe for {{ price_per_period }}"

    const-string v25, "Start your {{ sub_offer_duration }} free trial"

    const-string/jumbo v27, "{{ total_price_and_per_month }}"

    const-string/jumbo v28, "{{ total_price_and_per_month }} after {{ sub_offer_duration }} trial"

    const-string/jumbo v30, "{{ sub_period }}"

    const-string v32, "Premium"

    invoke-direct/range {v21 .. v35}, Lcom/revenuecat/purchases/paywalls/PaywallData$LocalizedConfiguration;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v0, v21

    move-object/from16 v1, v60

    invoke-static {v1, v0}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    aput-object v0, v7, v20

    .line 145
    invoke-static {v7}, Lkotlin/collections/MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    .line 144
    invoke-static {v0}, Lkotlin/collections/MapsKt;->mapOf(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v7

    .line 217
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Constants;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Constants;

    invoke-virtual {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Constants;->getZeroDecimalPlaceCountries()Ljava/util/List;

    move-result-object v8

    const/16 v10, 0x88

    const/4 v11, 0x0

    move-object v3, v2

    .line 10
    const-string v2, "7"

    const/4 v5, 0x0

    const/4 v9, 0x0

    move-object/from16 v1, v38

    invoke-direct/range {v1 .. v11}, Lcom/revenuecat/purchases/paywalls/PaywallData;-><init>(Ljava/lang/String;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration;Ljava/net/URL;ILjava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1
.end method
