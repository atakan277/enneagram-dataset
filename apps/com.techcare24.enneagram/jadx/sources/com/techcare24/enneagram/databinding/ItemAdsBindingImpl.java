package com.techcare24.enneagram.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.models.classes.Ads;

/* JADX INFO: loaded from: classes2.dex */
public class ItemAdsBindingImpl extends ItemAdsBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ads_banner_layout, 3);
        sparseIntArray.put(R.id.banner_ads_image_view, 4);
        sparseIntArray.put(R.id.ads_with_content_layout, 5);
        sparseIntArray.put(R.id.logo_image_view, 6);
    }

    public ItemAdsBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 7, sIncludes, sViewsWithIds));
    }

    private ItemAdsBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (LinearLayout) bindings[3], (LinearLayout) bindings[5], (ImageView) bindings[4], (TextView) bindings[2], (ImageView) bindings[6], (TextView) bindings[1]);
        this.mDirtyFlags = -1L;
        this.descriptionTextView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) bindings[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.titleTextView.setTag(null);
        setRootTag(root);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int variableId, Object variable) {
        if (1 != variableId) {
            return false;
        }
        setAds((Ads) variable);
        return true;
    }

    @Override // com.techcare24.enneagram.databinding.ItemAdsBinding
    public void setAds(Ads Ads) {
        this.mAds = Ads;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String title;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Ads ads = this.mAds;
        long j2 = j & 3;
        String description = null;
        if (j2 == 0 || ads == null) {
            title = null;
        } else {
            description = ads.getDescription();
            title = ads.getTitle();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.descriptionTextView, description);
            TextViewBindingAdapter.setText(this.titleTextView, title);
        }
    }
}
