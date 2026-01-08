package com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.ipa;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.widget.EditTimelineView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class EditorTimeCoverAdapter extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    public final int f15625a;
    public final int b;
    public int c;
    public boolean d;
    public final Context g;
    public final ArrayList h;
    public List<ipa> i;
    public int j;
    public final double k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public d p;
    public String r;
    public ColorStateList s;
    public ColorStateList t;
    public Drawable u;
    public Drawable v;
    public final boolean e = true;
    public boolean f = false;
    public boolean q = false;
    public boolean w = true;

    /* loaded from: classes11.dex */
    public class HeadHolder extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final TextView f15626a;

        /* loaded from: classes11.dex */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ee6 ee6;
                HeadHolder headHolder = HeadHolder.this;
                EditorTimeCoverAdapter editorTimeCoverAdapter = EditorTimeCoverAdapter.this;
                d dVar = editorTimeCoverAdapter.p;
                if (dVar != null) {
                    boolean z = !editorTimeCoverAdapter.q;
                    editorTimeCoverAdapter.q = z;
                    EditTimelineView.e eVar = EditTimelineView.this.p;
                    if (!(eVar == null || (ee6 = ((EditorBaseUIController) eVar).e) == null)) {
                        ee6.t0(z);
                    }
                    headHolder.D();
                }
            }
        }

        public HeadHolder(@NonNull View view) {
            super(view);
            int i;
            TextView textView = (TextView) view.findViewById(R$id.mute_icon);
            this.f15626a = textView;
            if (EditorTimeCoverAdapter.this.w) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            textView.setOnClickListener(new a());
        }

        public final void D() {
            TextView textView = this.f15626a;
            if (textView != null) {
                EditorTimeCoverAdapter editorTimeCoverAdapter = EditorTimeCoverAdapter.this;
                if (editorTimeCoverAdapter.t != null && editorTimeCoverAdapter.s != null) {
                    textView.setSelected(editorTimeCoverAdapter.q);
                    textView.setText(editorTimeCoverAdapter.r);
                    textView.setCompoundDrawablePadding(editorTimeCoverAdapter.g.getResources().getDimensionPixelSize(R$dimen.music_mute_compound_padding));
                    int i = 0;
                    textView.setPadding(0, editorTimeCoverAdapter.g.getResources().getDimensionPixelSize(R$dimen.editor_sound_text_margin_bottom), 0, 0);
                    if (editorTimeCoverAdapter.q) {
                        textView.setTextColor(editorTimeCoverAdapter.t);
                        textView.setCompoundDrawables(null, editorTimeCoverAdapter.u, null, null);
                    } else {
                        textView.setTextColor(editorTimeCoverAdapter.s);
                        textView.setCompoundDrawables(null, editorTimeCoverAdapter.v, null, null);
                    }
                    if (!editorTimeCoverAdapter.w) {
                        i = 8;
                    }
                    textView.setVisibility(i);
                }
            }
        }
    }

    /* loaded from: classes11.dex */
    public class a extends RecyclerView.ViewHolder {
    }

    /* loaded from: classes11.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public String f15628a;
        public ColorStateList b;
        public ColorStateList c;
        public Drawable d;
        public Drawable e;
        public boolean f;
    }

    /* loaded from: classes11.dex */
    public class c extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final TextView f15629a;
        public final View b;

        public c(@NonNull View view) {
            super(view);
            this.f15629a = (TextView) view.findViewById(R$id.edit_timeline_cover_text);
            this.b = view.findViewById(R$id.thumbnail_spread_view);
        }

        public final void D(boolean z) {
            TextView textView = this.f15629a;
            textView.setVisibility(8);
            EditorTimeCoverAdapter editorTimeCoverAdapter = EditorTimeCoverAdapter.this;
            if (z) {
                textView.setPadding(editorTimeCoverAdapter.l, 0, editorTimeCoverAdapter.n, 0);
                this.itemView.setBackgroundResource(R$drawable.edit_drawable_corner_white_black);
                return;
            }
            textView.setPadding(editorTimeCoverAdapter.m, 0, editorTimeCoverAdapter.n, 0);
            this.itemView.setBackgroundResource(R$drawable.edit_drawable_corner_black_black);
        }
    }

    /* loaded from: classes11.dex */
    public interface d<T> {
    }

    public EditorTimeCoverAdapter(Context context, int i, int i2, List<ipa> list, double d2) {
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.i = new ArrayList();
        this.g = context;
        this.f15625a = i;
        this.b = i2;
        this.k = d2;
        this.l = context.getResources().getDimensionPixelOffset(R$dimen.edit_time_edit_timeline_add_tail_span_text_padding_start);
        this.m = context.getResources().getDimensionPixelOffset(R$dimen.edit_time_edit_timeline_add_tail_icon_margin_start);
        this.n = context.getResources().getDimensionPixelOffset(R$dimen.edit_time_edit_timeline_add_tail_span_text_padding_end);
        this.o = context.getResources().getDimensionPixelSize(R$dimen.edit_time_edit_timeline_span_line_height);
        arrayList.clear();
        arrayList.add(Integer.valueOf(i));
        this.i.clear();
        this.i = list;
        for (ipa ipa : list) {
            double d3 = this.k;
            arrayList.add(Integer.valueOf(((int) Math.floor((((double) ipa.getOutPoint()) * d3) + 0.5d)) - ((int) Math.floor((((double) ipa.getInPoint()) * d3) + 0.5d))));
        }
        arrayList.add(Integer.valueOf(this.b));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.h.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == getItemCount() - 1) {
            return 2;
        }
        return 1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x014e  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.ViewHolder r17, int r18) {
        /*
        // Method dump skipped, instructions count: 421
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter.EditorTimeCoverAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 0) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.engine_timeline_editor_mute_sound_view, viewGroup, false);
            inflate.setLayoutParams(new ViewGroup.LayoutParams(this.f15625a, -1));
            inflate.setBackgroundColor(viewGroup.getContext().getResources().getColor(R$color.editor_engine_background_color));
            return new HeadHolder(inflate);
        } else if (i != 2) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.engine_timeline_editor_cover_view, (ViewGroup) null));
        } else {
            View view = new View(this.g);
            view.setLayoutParams(new ViewGroup.LayoutParams(this.b, -1));
            return new a(view);
        }
    }

    public int z() {
        return getItemCount() - 2;
    }
}
