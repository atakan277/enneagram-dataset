package com.techcare24.enneagram.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.bikomobile.donutprogress.DonutProgress;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.activities.TestResultActivity;
import com.techcare24.enneagram.generated.callback.OnClickListener;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityTestResultV2BindingImpl extends ActivityTestResultV2Binding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback7;
    private final View.OnClickListener mCallback8;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.char1_title, 3);
        sparseIntArray.put(R.id.char1_value, 4);
        sparseIntArray.put(R.id.res_char1_layout, 5);
        sparseIntArray.put(R.id.res_char1_title, 6);
        sparseIntArray.put(R.id.fb_ad_view_layout, 7);
        sparseIntArray.put(R.id.char2_title, 8);
        sparseIntArray.put(R.id.char2_value, 9);
        sparseIntArray.put(R.id.char3_title, 10);
        sparseIntArray.put(R.id.char3_value, 11);
        sparseIntArray.put(R.id.res_char2_layout, 12);
        sparseIntArray.put(R.id.res_char2_title, 13);
        sparseIntArray.put(R.id.res_char3_layout, 14);
        sparseIntArray.put(R.id.res_char3_title, 15);
        sparseIntArray.put(R.id.buttons_layout, 16);
    }

    public ActivityTestResultV2BindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 17, sIncludes, sViewsWithIds));
    }

    private ActivityTestResultV2BindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (LinearLayout) bindings[16], (TextView) bindings[3], (DonutProgress) bindings[4], (TextView) bindings[8], (DonutProgress) bindings[9], (TextView) bindings[10], (DonutProgress) bindings[11], (LinearLayout) bindings[7], (Button) bindings[2], (CardView) bindings[5], (TextView) bindings[6], (CardView) bindings[12], (TextView) bindings[13], (CardView) bindings[14], (TextView) bindings[15], (Button) bindings[1]);
        this.mDirtyFlags = -1L;
        this.homeBtn.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) bindings[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
        this.testAgainBtn.setTag(null);
        setRootTag(root);
        this.mCallback7 = new OnClickListener(this, 1);
        this.mCallback8 = new OnClickListener(this, 2);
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
        setCallback((TestResultActivity) variable);
        return true;
    }

    @Override // com.techcare24.enneagram.databinding.ActivityTestResultV2Binding
    public void setCallback(TestResultActivity Callback) {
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
        TestResultActivity testResultActivity = this.mCallback;
        if ((j & 2) != 0) {
            this.homeBtn.setOnClickListener(this.mCallback8);
            this.testAgainBtn.setOnClickListener(this.mCallback7);
        }
    }

    @Override // com.techcare24.enneagram.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int sourceId, View callbackArg_0) {
        if (sourceId == 1) {
            TestResultActivity testResultActivity = this.mCallback;
            if (testResultActivity != null) {
                testResultActivity.testAgainCLicked();
                return;
            }
            return;
        }
        if (sourceId != 2) {
            return;
        }
        TestResultActivity testResultActivity2 = this.mCallback;
        if (testResultActivity2 != null) {
            testResultActivity2.homeClicked();
        }
    }
}
