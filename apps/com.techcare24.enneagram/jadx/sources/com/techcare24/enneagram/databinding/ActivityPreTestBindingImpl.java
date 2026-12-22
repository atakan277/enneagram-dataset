package com.techcare24.enneagram.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.activities.PreTestActivity;
import com.techcare24.enneagram.generated.callback.OnClickListener;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityPreTestBindingImpl extends ActivityPreTestBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback6;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.title_text_view, 2);
        sparseIntArray.put(R.id.main_image_view, 3);
        sparseIntArray.put(R.id.fb_ad_view_layout, 4);
    }

    public ActivityPreTestBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 5, sIncludes, sViewsWithIds));
    }

    private ActivityPreTestBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (LinearLayout) bindings[4], (ImageView) bindings[3], (Button) bindings[1], (TextView) bindings[2]);
        this.mDirtyFlags = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) bindings[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
        this.startTest.setTag(null);
        setRootTag(root);
        this.mCallback6 = new OnClickListener(this, 1);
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
        if (2 != variableId) {
            return false;
        }
        setCallback((PreTestActivity) variable);
        return true;
    }

    @Override // com.techcare24.enneagram.databinding.ActivityPreTestBinding
    public void setCallback(PreTestActivity Callback) {
        this.mCallback = Callback;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        PreTestActivity preTestActivity = this.mCallback;
        if ((j & 2) != 0) {
            this.startTest.setOnClickListener(this.mCallback6);
        }
    }

    @Override // com.techcare24.enneagram.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int sourceId, View callbackArg_0) {
        PreTestActivity preTestActivity = this.mCallback;
        if (preTestActivity != null) {
            preTestActivity.startTestClicked();
        }
    }
}
