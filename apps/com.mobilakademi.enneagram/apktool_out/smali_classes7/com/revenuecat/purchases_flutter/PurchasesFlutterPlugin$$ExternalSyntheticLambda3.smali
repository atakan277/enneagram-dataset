.class public final synthetic Lcom/revenuecat/purchases_flutter/PurchasesFlutterPlugin$$ExternalSyntheticLambda3;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lcom/revenuecat/purchases/interfaces/UpdatedCustomerInfoListener;


# instance fields
.field public final synthetic f$0:Lcom/revenuecat/purchases_flutter/PurchasesFlutterPlugin;


# direct methods
.method public synthetic constructor <init>(Lcom/revenuecat/purchases_flutter/PurchasesFlutterPlugin;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/revenuecat/purchases_flutter/PurchasesFlutterPlugin$$ExternalSyntheticLambda3;->f$0:Lcom/revenuecat/purchases_flutter/PurchasesFlutterPlugin;

    return-void
.end method


# virtual methods
.method public final onReceived(Lcom/revenuecat/purchases/CustomerInfo;)V
    .locals 1

    .line 0
    iget-object v0, p0, Lcom/revenuecat/purchases_flutter/PurchasesFlutterPlugin$$ExternalSyntheticLambda3;->f$0:Lcom/revenuecat/purchases_flutter/PurchasesFlutterPlugin;

    invoke-virtual {v0, p1}, Lcom/revenuecat/purchases_flutter/PurchasesFlutterPlugin;->lambda$setUpdatedCustomerInfoListener$1$com-revenuecat-purchases_flutter-PurchasesFlutterPlugin(Lcom/revenuecat/purchases/CustomerInfo;)V

    return-void
.end method
