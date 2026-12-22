package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.models.classes.Question;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemQuestionBinding extends ViewDataBinding {
    public final RadioButton answer1RadioBtn;
    public final RadioButton answer2RadioBtn;

    @Bindable
    protected Question mQuestion;
    public final TextView questionTextView;
    public final RadioGroup radioGroup;

    public abstract void setQuestion(Question question);

    protected ItemQuestionBinding(Object _bindingComponent, View _root, int _localFieldCount, RadioButton answer1RadioBtn, RadioButton answer2RadioBtn, TextView questionTextView, RadioGroup radioGroup) {
        super(_bindingComponent, _root, _localFieldCount);
        this.answer1RadioBtn = answer1RadioBtn;
        this.answer2RadioBtn = answer2RadioBtn;
        this.questionTextView = questionTextView;
        this.radioGroup = radioGroup;
    }

    public Question getQuestion() {
        return this.mQuestion;
    }

    public static ItemQuestionBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemQuestionBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ItemQuestionBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_question, root, attachToRoot, component);
    }

    public static ItemQuestionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemQuestionBinding inflate(LayoutInflater inflater, Object component) {
        return (ItemQuestionBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_question, null, false, component);
    }

    public static ItemQuestionBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemQuestionBinding bind(View view, Object component) {
        return (ItemQuestionBinding) bind(component, view, R.layout.item_question);
    }
}
