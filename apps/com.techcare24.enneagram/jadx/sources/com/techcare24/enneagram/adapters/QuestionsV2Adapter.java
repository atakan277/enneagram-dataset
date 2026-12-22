package com.techcare24.enneagram.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.databinding.ItemQuestionBinding;
import com.techcare24.enneagram.interfaces.AnswerClickedDelegate;
import com.techcare24.enneagram.models.classes.QuestionV2;
import com.techcare24.enneagram.viewHolders.QuestionViewHolder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class QuestionsV2Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private ArrayList<QuestionV2> data = new ArrayList<>();
    private AnswerClickedDelegate delegate;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position;
    }

    public QuestionsV2Adapter(Context context, AnswerClickedDelegate delegate) {
        this.context = context;
        this.delegate = delegate;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new QuestionViewHolder((ItemQuestionBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_question, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        QuestionViewHolder questionViewHolder = (QuestionViewHolder) holder;
        questionViewHolder.bindV2(this.data.get(position));
        AnswerClickedDelegate answerClickedDelegate = this.delegate;
        if (answerClickedDelegate != null) {
            questionViewHolder.setDelegate(answerClickedDelegate);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public void setData(ArrayList<QuestionV2> data) {
        this.data = data;
        notifyDataSetChanged();
    }
}
