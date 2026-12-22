package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityCharacterDetailsBinding extends ViewDataBinding {
    public final RecyclerView adsList;
    public final TextView charNameTextView;
    public final LinearLayout characterLayout;
    public final LinearLayout fbAdViewLayout1;
    public final LinearLayout fbAdViewLayout2;
    public final View line;
    public final RecyclerView resultList;

    protected ActivityCharacterDetailsBinding(Object _bindingComponent, View _root, int _localFieldCount, RecyclerView adsList, TextView charNameTextView, LinearLayout characterLayout, LinearLayout fbAdViewLayout1, LinearLayout fbAdViewLayout2, View line, RecyclerView resultList) {
        super(_bindingComponent, _root, _localFieldCount);
        this.adsList = adsList;
        this.charNameTextView = charNameTextView;
        this.characterLayout = characterLayout;
        this.fbAdViewLayout1 = fbAdViewLayout1;
        this.fbAdViewLayout2 = fbAdViewLayout2;
        this.line = line;
        this.resultList = resultList;
    }

    public static ActivityCharacterDetailsBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCharacterDetailsBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ActivityCharacterDetailsBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_character_details, root, attachToRoot, component);
    }

    public static ActivityCharacterDetailsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCharacterDetailsBinding inflate(LayoutInflater inflater, Object component) {
        return (ActivityCharacterDetailsBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_character_details, null, false, component);
    }

    public static ActivityCharacterDetailsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCharacterDetailsBinding bind(View view, Object component) {
        return (ActivityCharacterDetailsBinding) bind(component, view, R.layout.activity_character_details);
    }
}
