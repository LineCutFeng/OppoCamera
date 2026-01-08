package com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.ipa;
import java.util.List;

/* loaded from: classes11.dex */
public class EditorTimeCoverWithTailAdapter extends EditorTimeCoverAdapter {
    public EditorTimeCoverWithTailAdapter(Context context, int i, int i2, List<ipa> list, double d) {
        super(context, i, i2, list, d);
        this.h.add(1);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter.EditorTimeCoverAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == getItemCount() - 1) {
            return 2;
        }
        return 1;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter.EditorTimeCoverAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        super.onBindViewHolder(viewHolder, i);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter.EditorTimeCoverAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return super.onCreateViewHolder(viewGroup, i);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter.EditorTimeCoverAdapter
    public final int z() {
        return getItemCount() - 3;
    }
}
