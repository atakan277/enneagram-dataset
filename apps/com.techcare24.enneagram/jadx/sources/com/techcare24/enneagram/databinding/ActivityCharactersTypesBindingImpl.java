package com.techcare24.enneagram.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.activities.CharactersTypesActivity;
import com.techcare24.enneagram.generated.callback.OnClickListener;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityCharactersTypesBindingImpl extends ActivityCharactersTypesBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback10;
    private final View.OnClickListener mCallback11;
    private final View.OnClickListener mCallback12;
    private final View.OnClickListener mCallback9;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private final CardView mboundView2;
    private final CardView mboundView4;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.fb_ad_view_layout, 5);
    }

    public ActivityCharactersTypesBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 6, sIncludes, sViewsWithIds));
    }

    private ActivityCharactersTypesBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (LinearLayout) bindings[1], (LinearLayout) bindings[3], (LinearLayout) bindings[5]);
        this.mDirtyFlags = -1L;
        this.charactersLayout1.setTag(null);
        this.charactersLayout2.setTag(null);
        LinearLayout linearLayout = (LinearLayout) bindings[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        CardView cardView = (CardView) bindings[2];
        this.mboundView2 = cardView;
        cardView.setTag(null);
        CardView cardView2 = (CardView) bindings[4];
        this.mboundView4 = cardView2;
        cardView2.setTag(null);
        setRootTag(root);
        this.mCallback12 = new OnClickListener(this, 4);
        this.mCallback10 = new OnClickListener(this, 2);
        this.mCallback11 = new OnClickListener(this, 3);
        this.mCallback9 = new OnClickListener(this, 1);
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
        setCallback((CharactersTypesActivity) variable);
        return true;
    }

    @Override // com.techcare24.enneagram.databinding.ActivityCharactersTypesBinding
    public void setCallback(CharactersTypesActivity Callback) {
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
        CharactersTypesActivity charactersTypesActivity = this.mCallback;
        if ((j & 2) != 0) {
            this.charactersLayout1.setOnClickListener(this.mCallback9);
            this.charactersLayout2.setOnClickListener(this.mCallback11);
            this.mboundView2.setOnClickListener(this.mCallback10);
            this.mboundView4.setOnClickListener(this.mCallback12);
        }
    }

    @Override // com.techcare24.enneagram.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int sourceId, View callbackArg_0) {
        if (sourceId == 1) {
            CharactersTypesActivity charactersTypesActivity = this.mCallback;
            if (charactersTypesActivity != null) {
                charactersTypesActivity.characterLayoutClicked();
                return;
            }
            return;
        }
        if (sourceId == 2) {
            CharactersTypesActivity charactersTypesActivity2 = this.mCallback;
            if (charactersTypesActivity2 != null) {
                charactersTypesActivity2.characterLayoutClicked();
                return;
            }
            return;
        }
        if (sourceId == 3) {
            CharactersTypesActivity charactersTypesActivity3 = this.mCallback;
            if (charactersTypesActivity3 != null) {
                charactersTypesActivity3.mbtiCharacterLayoutClicked();
                return;
            }
            return;
        }
        if (sourceId != 4) {
            return;
        }
        CharactersTypesActivity charactersTypesActivity4 = this.mCallback;
        if (charactersTypesActivity4 != null) {
            charactersTypesActivity4.mbtiCharacterLayoutClicked();
        }
    }
}
