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
public class ActivityTestResultBindingImpl extends ActivityTestResultBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback2;
    private final View.OnClickListener mCallback3;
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
        sparseIntArray.put(R.id.char2_title, 5);
        sparseIntArray.put(R.id.char2_value, 6);
        sparseIntArray.put(R.id.char3_title, 7);
        sparseIntArray.put(R.id.char3_value, 8);
        sparseIntArray.put(R.id.char4_title, 9);
        sparseIntArray.put(R.id.char4_value, 10);
        sparseIntArray.put(R.id.char5_title, 11);
        sparseIntArray.put(R.id.char5_value, 12);
        sparseIntArray.put(R.id.char6_title, 13);
        sparseIntArray.put(R.id.char6_value, 14);
        sparseIntArray.put(R.id.char7_title, 15);
        sparseIntArray.put(R.id.char7_value, 16);
        sparseIntArray.put(R.id.char8_title, 17);
        sparseIntArray.put(R.id.char8_value, 18);
        sparseIntArray.put(R.id.char9_title, 19);
        sparseIntArray.put(R.id.char9_value, 20);
        sparseIntArray.put(R.id.fb_ad_view_layout, 21);
        sparseIntArray.put(R.id.res_char1_layout, 22);
        sparseIntArray.put(R.id.res_char1_title, 23);
        sparseIntArray.put(R.id.res_char2_layout, 24);
        sparseIntArray.put(R.id.res_char2_title, 25);
        sparseIntArray.put(R.id.res_char3_layout, 26);
        sparseIntArray.put(R.id.res_char3_title, 27);
        sparseIntArray.put(R.id.buttons_layout, 28);
    }

    public ActivityTestResultBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 29, sIncludes, sViewsWithIds));
    }

    private ActivityTestResultBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (LinearLayout) bindings[28], (TextView) bindings[3], (DonutProgress) bindings[4], (TextView) bindings[5], (DonutProgress) bindings[6], (TextView) bindings[7], (DonutProgress) bindings[8], (TextView) bindings[9], (DonutProgress) bindings[10], (TextView) bindings[11], (DonutProgress) bindings[12], (TextView) bindings[13], (DonutProgress) bindings[14], (TextView) bindings[15], (DonutProgress) bindings[16], (TextView) bindings[17], (DonutProgress) bindings[18], (TextView) bindings[19], (DonutProgress) bindings[20], (LinearLayout) bindings[21], (Button) bindings[2], (CardView) bindings[22], (TextView) bindings[23], (CardView) bindings[24], (TextView) bindings[25], (CardView) bindings[26], (TextView) bindings[27], (Button) bindings[1]);
        this.mDirtyFlags = -1L;
        this.homeBtn.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) bindings[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
        this.testAgainBtn.setTag(null);
        setRootTag(root);
        this.mCallback2 = new OnClickListener(this, 1);
        this.mCallback3 = new OnClickListener(this, 2);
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

    @Override // com.techcare24.enneagram.databinding.ActivityTestResultBinding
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
            this.homeBtn.setOnClickListener(this.mCallback3);
            this.testAgainBtn.setOnClickListener(this.mCallback2);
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
