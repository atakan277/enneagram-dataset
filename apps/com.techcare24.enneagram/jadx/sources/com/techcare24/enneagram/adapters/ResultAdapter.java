package com.techcare24.enneagram.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.databinding.ItemResultBinding;
import com.techcare24.enneagram.models.classes.ResultItem;
import com.techcare24.enneagram.viewHolders.ResultViewHolder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ResultAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private ArrayList<ResultItem> data = new ArrayList<>();

    public ResultAdapter(Context context) {
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ResultViewHolder((ItemResultBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_result, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        ((ResultViewHolder) holder).setContent(this.data.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public void setData(ArrayList<ResultItem> data) {
        this.data = data;
        notifyDataSetChanged();
    }
}
