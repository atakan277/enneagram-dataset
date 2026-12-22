package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityMbticharacterBinding extends ViewDataBinding {
    public final RecyclerView adsList;
    public final ImageView charImageView;
    public final TextView charNameTextView;
    public final LinearLayout characterLayout;
    public final LinearLayout fbAdViewLayout;
    public final LinearLayout fbAdViewLayout1;
    public final RecyclerView resultList;

    protected ActivityMbticharacterBinding(Object _bindingComponent, View _root, int _localFieldCount, RecyclerView adsList, ImageView charImageView, TextView charNameTextView, LinearLayout characterLayout, LinearLayout fbAdViewLayout, LinearLayout fbAdViewLayout1, RecyclerView resultList) {
        super(_bindingComponent, _root, _localFieldCount);
        this.adsList = adsList;
        this.charImageView = charImageView;
        this.charNameTextView = charNameTextView;
        this.characterLayout = characterLayout;
        this.fbAdViewLayout = fbAdViewLayout;
        this.fbAdViewLayout1 = fbAdViewLayout1;
        this.resultList = resultList;
    }

    public static ActivityMbticharacterBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityMbticharacterBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ActivityMbticharacterBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_mbticharacter, root, attachToRoot, component);
    }

    public static ActivityMbticharacterBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityMbticharacterBinding inflate(LayoutInflater inflater, Object component) {
        return (ActivityMbticharacterBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_mbticharacter, null, false, component);
    }

    public static ActivityMbticharacterBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityMbticharacterBinding bind(View view, Object component) {
        return (ActivityMbticharacterBinding) bind(component, view, R.layout.activity_mbticharacter);
    }
}
