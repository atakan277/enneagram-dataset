.class final Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey$Companion$1;
.super Lkotlin/jvm/internal/Lambda;
.source "Localization.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlinx/serialization/KSerializer<",
        "Ljava/lang/Object;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey$Companion$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey$Companion$1;

    invoke-direct {v0}, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey$Companion$1;-><init>()V

    sput-object v0, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey$Companion$1;->INSTANCE:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey$Companion$1;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 129
    invoke-virtual {p0}, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey$Companion$1;->invoke()Lkotlinx/serialization/KSerializer;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Lkotlinx/serialization/KSerializer;
    .locals 48
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/serialization/KSerializer<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 129
    invoke-static {}, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->values()[Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object v0

    check-cast v0, [Ljava/lang/Enum;

    const-string v45, "num_months_short"

    const-string v46, "num_years_short"

    const-string v1, "day"

    const-string v2, "daily"

    const-string v3, "day_short"

    const-string/jumbo v4, "week"

    const-string/jumbo v5, "weekly"

    const-string/jumbo v6, "week_short"

    const-string v7, "month"

    const-string v8, "monthly"

    const-string v9, "month_short"

    const-string/jumbo v10, "year"

    const-string/jumbo v11, "yearly"

    const-string/jumbo v12, "year_short"

    const-string v13, "annual"

    const-string v14, "annually"

    const-string v15, "annual_short"

    const-string v16, "lifetime"

    const-string v17, "free_price"

    const-string v18, "percent"

    const-string v19, "num_day_zero"

    const-string v20, "num_day_one"

    const-string v21, "num_day_two"

    const-string v22, "num_day_few"

    const-string v23, "num_day_many"

    const-string v24, "num_day_other"

    const-string v25, "num_week_zero"

    const-string v26, "num_week_one"

    const-string v27, "num_week_two"

    const-string v28, "num_week_few"

    const-string v29, "num_week_many"

    const-string v30, "num_week_other"

    const-string v31, "num_month_zero"

    const-string v32, "num_month_one"

    const-string v33, "num_month_two"

    const-string v34, "num_month_few"

    const-string v35, "num_month_many"

    const-string v36, "num_month_other"

    const-string v37, "num_year_zero"

    const-string v38, "num_year_one"

    const-string v39, "num_year_two"

    const-string v40, "num_year_few"

    const-string v41, "num_year_many"

    const-string v42, "num_year_other"

    const-string v43, "num_days_short"

    const-string v44, "num_weeks_short"

    filled-new-array/range {v1 .. v46}, [Ljava/lang/String;

    move-result-object v1

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    filled-new-array/range {v2 .. v47}, [[Ljava/lang/annotation/Annotation;

    move-result-object v2

    const-string v4, "com.revenuecat.purchases.paywalls.components.common.VariableLocalizationKey"

    invoke-static {v4, v0, v1, v2, v3}, Lkotlinx/serialization/internal/EnumsKt;->createAnnotatedEnumSerializer(Ljava/lang/String;[Ljava/lang/Enum;[Ljava/lang/String;[[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)Lkotlinx/serialization/KSerializer;

    move-result-object v0

    return-object v0
.end method
