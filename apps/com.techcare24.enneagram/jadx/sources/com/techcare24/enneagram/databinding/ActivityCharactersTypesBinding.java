package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.activities.CharactersTypesActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityCharactersTypesBinding extends ViewDataBinding {
    public final LinearLayout charactersLayout1;
    public final LinearLayout charactersLayout2;
    public final LinearLayout fbAdViewLayout;

    @Bindable
    protected CharactersTypesActivity mCallback;

    public abstract void setCallback(CharactersTypesActivity callback);

    protected ActivityCharactersTypesBinding(Object _bindingComponent, View _root, int _localFieldCount, LinearLayout charactersLayout1, LinearLayout charactersLayout2, LinearLayout fbAdViewLayout) {
        super(_bindingComponent, _root, _localFieldCount);
        this.charactersLayout1 = charactersLayout1;
        this.charactersLayout2 = charactersLayout2;
        this.fbAdViewLayout = fbAdViewLayout;
    }

    public CharactersTypesActivity getCallback() {
        return this.mCallback;
    }

    public static ActivityCharactersTypesBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCharactersTypesBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ActivityCharactersTypesBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_characters_types, root, attachToRoot, component);
    }

    public static ActivityCharactersTypesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCharactersTypesBinding inflate(LayoutInflater inflater, Object component) {
        return (ActivityCharactersTypesBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_characters_types, null, false, component);
    }

    public static ActivityCharactersTypesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCharactersTypesBinding bind(View view, Object component) {
        return (ActivityCharactersTypesBinding) bind(component, view, R.layout.activity_characters_types);
    }
}
