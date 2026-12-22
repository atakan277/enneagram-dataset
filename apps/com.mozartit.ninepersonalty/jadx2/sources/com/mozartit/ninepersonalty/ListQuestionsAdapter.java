package com.mozartit.ninepersonalty;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ListQuestionsAdapter extends ArrayAdapter<ListQuestions> {
    private Context context;
    private ListQuestions[] data;
    ListQuestionsHolder holder;
    private int layoutResourceId;
    private LayoutInflater mLayoutInflater;
    private int mResourceId;
    private int mSelectedPosition;
    private RadioButton mSelectedRB;
    ArrayList selectedAnswers;
    private int selectedPosition_no;
    private int selectedPosition_yes;
    private int tc;

    public ListQuestionsAdapter(Context context, int i, ListQuestions[] listQuestionsArr, int i2) {
        super(context, i, listQuestionsArr);
        this.data = null;
        this.mResourceId = 0;
        this.selectedAnswers = new ArrayList();
        this.holder = null;
        this.mSelectedPosition = -1;
        this.selectedPosition_yes = 0;
        this.selectedPosition_no = 0;
        this.mResourceId = i;
        this.mLayoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.layoutResourceId = i;
        this.context = context;
        this.data = listQuestionsArr;
        this.tc = i2;
        for (int i3 = 0; i3 < 20; i3++) {
            this.selectedAnswers.add("Not Attempted");
        }
    }

    static class ListQuestionsHolder {
        RadioButton rb_no;
        RadioButton rb_yes;
        RadioGroup rg_test;
        TextView txtNumber;
        TextView txtTitle;

        ListQuestionsHolder() {
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            ((Activity) this.context).getLayoutInflater();
            view = this.mLayoutInflater.inflate(this.mResourceId, viewGroup, false);
            ListQuestionsHolder listQuestionsHolder = new ListQuestionsHolder();
            this.holder = listQuestionsHolder;
            listQuestionsHolder.txtNumber = (TextView) view.findViewById(R.id.txtNumber);
            this.holder.txtTitle = (TextView) view.findViewById(R.id.txtTitle);
            this.holder.rg_test = (RadioGroup) view.findViewById(R.id.rg_test);
            this.holder.rb_yes = (RadioButton) view.findViewById(R.id.rb_yes);
            this.holder.rb_no = (RadioButton) view.findViewById(R.id.rb_no);
            view.setTag(this.holder);
        } else {
            this.holder = (ListQuestionsHolder) view.getTag();
        }
        this.holder.rb_yes.setChecked(i == this.selectedPosition_yes);
        this.holder.rb_yes.setTag(Integer.valueOf(i));
        this.holder.rb_yes.setOnClickListener(new View.OnClickListener() { // from class: com.mozartit.ninepersonalty.ListQuestionsAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ListQuestionsAdapter.this.selectedPosition_yes = ((Integer) view2.getTag()).intValue();
                ListQuestionsAdapter.this.selectedAnswers.set(i, "yes");
            }
        });
        this.holder.rb_no.setChecked(i == this.selectedPosition_no);
        this.holder.rb_no.setTag(Integer.valueOf(i));
        this.holder.rb_no.setOnClickListener(new View.OnClickListener() { // from class: com.mozartit.ninepersonalty.ListQuestionsAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ListQuestionsAdapter.this.selectedPosition_no = ((Integer) view2.getTag()).intValue();
                ListQuestionsAdapter.this.selectedAnswers.set(i, "no");
            }
        });
        ListQuestions listQuestions = this.data[i];
        this.holder.txtNumber.setText(String.valueOf(i + 1));
        this.holder.txtTitle.setText(listQuestions.title);
        return view;
    }
}
