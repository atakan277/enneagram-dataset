package dev.hyo.openiap.helpers;

import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.UnfetchedProduct;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProductManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/helpers/ProductQueryResult;", "", "productDetails", "", "Lcom/android/billingclient/api/ProductDetails;", "unfetchedProducts", "Lcom/android/billingclient/api/UnfetchedProduct;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getProductDetails", "()Ljava/util/List;", "getUnfetchedProducts", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductQueryResult {
    public static final int $stable = 8;
    private final List<ProductDetails> productDetails;
    private final List<UnfetchedProduct> unfetchedProducts;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductQueryResult copy$default(ProductQueryResult productQueryResult, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = productQueryResult.productDetails;
        }
        if ((i & 2) != 0) {
            list2 = productQueryResult.unfetchedProducts;
        }
        return productQueryResult.copy(list, list2);
    }

    public final List<ProductDetails> component1() {
        return this.productDetails;
    }

    public final List<UnfetchedProduct> component2() {
        return this.unfetchedProducts;
    }

    public final ProductQueryResult copy(List<ProductDetails> productDetails, List<UnfetchedProduct> unfetchedProducts) {
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        Intrinsics.checkNotNullParameter(unfetchedProducts, "unfetchedProducts");
        return new ProductQueryResult(productDetails, unfetchedProducts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductQueryResult)) {
            return false;
        }
        ProductQueryResult productQueryResult = (ProductQueryResult) other;
        return Intrinsics.areEqual(this.productDetails, productQueryResult.productDetails) && Intrinsics.areEqual(this.unfetchedProducts, productQueryResult.unfetchedProducts);
    }

    public int hashCode() {
        return (this.productDetails.hashCode() * 31) + this.unfetchedProducts.hashCode();
    }

    public String toString() {
        return "ProductQueryResult(productDetails=" + this.productDetails + ", unfetchedProducts=" + this.unfetchedProducts + ")";
    }

    public ProductQueryResult(List<ProductDetails> productDetails, List<UnfetchedProduct> unfetchedProducts) {
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        Intrinsics.checkNotNullParameter(unfetchedProducts, "unfetchedProducts");
        this.productDetails = productDetails;
        this.unfetchedProducts = unfetchedProducts;
    }

    public final List<ProductDetails> getProductDetails() {
        return this.productDetails;
    }

    public final List<UnfetchedProduct> getUnfetchedProducts() {
        return this.unfetchedProducts;
    }
}
