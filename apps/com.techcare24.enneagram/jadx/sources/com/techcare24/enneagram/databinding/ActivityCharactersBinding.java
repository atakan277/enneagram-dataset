package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityCharactersBinding extends ViewDataBinding {
    public final RecyclerView charactersList;
    public final LinearLayout fbAdViewLayout;
    public final LinearLayout fbAdViewLayout1;
    public final ImageView headerImageView;

    protected ActivityCharactersBinding(Object _bindingComponent, View _root, int _localFieldCount, RecyclerView charactersList, LinearLayout fbAdViewLayout, LinearLayout fbAdViewLayout1, ImageView headerImageView) {
        super(_bindingComponent, _root, _localFieldCount);
        this.charactersList = charactersList;
        this.fbAdViewLayout = fbAdViewLayout;
        this.fbAdViewLayout1 = fbAdViewLayout1;
        this.headerImageView = headerImageView;
    }

    public static ActivityCharactersBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCharactersBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ActivityCharactersBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_characters, root, attachToRoot, component);
    }

    public static ActivityCharactersBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCharactersBinding inflate(LayoutInflater inflater, Object component) {
        return (ActivityCharactersBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_characters, null, false, component);
    }

    public static ActivityCharactersBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCharactersBinding bind(View view, Object component) {
        return (ActivityCharactersBinding) bind(component, view, R.layout.activity_characters);
    }
}
