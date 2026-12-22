package com.techcare24.enneagram.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;

/* JADX INFO: loaded from: classes2.dex */
public class ItemResultBindingImpl extends ItemResultBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int variableId, Object variable) {
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.fb_ad_view_layout, 1);
        sparseIntArray.put(R.id.title_text_view, 2);
        sparseIntArray.put(R.id.content_text_view, 3);
        sparseIntArray.put(R.id.characters_layout, 4);
        sparseIntArray.put(R.id.char1, 5);
        sparseIntArray.put(R.id.char1_title, 6);
        sparseIntArray.put(R.id.char2, 7);
        sparseIntArray.put(R.id.char2_title, 8);
        sparseIntArray.put(R.id.char3, 9);
        sparseIntArray.put(R.id.char3_title, 10);
        sparseIntArray.put(R.id.char4, 11);
        sparseIntArray.put(R.id.char4_title, 12);
    }

    public ItemResultBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 13, sIncludes, sViewsWithIds));
    }

    private ItemResultBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (CardView) bindings[5], (TextView) bindings[6], (CardView) bindings[7], (TextView) bindings[8], (CardView) bindings[9], (TextView) bindings[10], (CardView) bindings[11], (TextView) bindings[12], (LinearLayout) bindings[4], (TextView) bindings[3], (LinearLayout) bindings[1], (TextView) bindings[2]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) bindings[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(root);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 1L;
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
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}
