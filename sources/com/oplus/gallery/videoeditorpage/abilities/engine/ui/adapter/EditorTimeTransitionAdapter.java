package com.oplus.gallery.videoeditorpage.abilities.engine.ui.adapter;

import android.content.Context;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.spa;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class EditorTimeTransitionAdapter extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    public final int f15630a;
    public final int b;
    public final int c;
    public final Context d;
    public final ArrayList e;

    /* loaded from: classes11.dex */
    public class a extends RecyclerView.ViewHolder {
    }

    /* loaded from: classes11.dex */
    public class b extends RecyclerView.ViewHolder {
    }

    /* loaded from: classes11.dex */
    public class c extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final RelativeLayout f15631a;
        public final View b;

        public c(@NonNull View view) {
            super(view);
            this.f15631a = (RelativeLayout) view.findViewById(R$id.edit_thumbnail_trans_layout);
            this.b = view.findViewById(R$id.edit_thumbnail_trans_view);
        }
    }

    /* loaded from: classes11.dex */
    public class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f15632a;
        public final boolean b;

        public d(int i, boolean z) {
            this.f15632a = i;
            this.b = z;
        }
    }

    public EditorTimeTransitionAdapter(Context context, int i, int i2, List list, spa spa, ArrayList arrayList) {
        boolean z;
        d dVar;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        this.d = context;
        this.f15630a = i;
        this.b = i2;
        this.c = context.getResources().getDimensionPixelOffset(R$dimen.edit_timeline_preview_cut_to_button_height);
        arrayList2.clear();
        arrayList2.add(new d(i, false));
        if (arrayList.size() != list.size()) {
            kg8.l("EditorTimeTransitionAdapter", 3, "clipLengthList.size() != clipList.size():" + arrayList.size() + ",clipCount = " + list.size(), null);
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            ipa ipa = (ipa) list.get(i3);
            int intValue = ((Integer) ((Pair) arrayList.get(i3)).first).intValue();
            int intValue2 = ((Integer) ((Pair) arrayList.get(i3)).second).intValue();
            if (spa.t0(i3) != null) {
                z = true;
            } else {
                z = false;
            }
            ipa.getDuration();
            int i4 = this.c;
            if (i3 == 0) {
                dVar = new d((i4 / 2) + (intValue2 - intValue), z);
            } else if (i3 == list.size() - 1) {
                dVar = new d((intValue2 - intValue) - (i4 / 2), z);
            } else {
                dVar = new d(intValue2 - intValue, z);
            }
            arrayList2.add(dVar);
        }
        arrayList2.add(new d(this.b, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == getItemCount() - 1) {
            return 2;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        boolean z = viewHolder instanceof b;
        ArrayList arrayList = this.e;
        if (z) {
            viewHolder.itemView.setLayoutParams(new ViewGroup.LayoutParams(((d) arrayList.get(i)).f15632a, -1));
        } else if (viewHolder instanceof c) {
            c cVar = (c) viewHolder;
            cVar.f15631a.setLayoutParams(new ViewGroup.LayoutParams(((d) arrayList.get(i)).f15632a, -1));
            int size = arrayList.size() - 2;
            View view = cVar.b;
            if (i == size) {
                view.setVisibility(8);
                return;
            }
            ((d) arrayList.get(i)).getClass();
            view.setVisibility(0);
            if (((d) arrayList.get(i)).b) {
                view.setBackgroundResource(R$drawable.videoeditor_transition_added);
            } else {
                view.setBackgroundResource(R$drawable.videoeditor_transition_normal);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Context context = this.d;
        if (i == 0) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(this.f15630a, -1));
            return new b(view);
        } else if (i != 2) {
            return new c(LayoutInflater.from(context).inflate(R$layout.engin_timeline_editor_transition_view, viewGroup, false));
        } else {
            View view2 = new View(context);
            view2.setLayoutParams(new ViewGroup.LayoutParams(this.b, -1));
            return new a(view2);
        }
    }
}
