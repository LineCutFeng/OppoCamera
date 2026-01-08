package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.pe6;

/* compiled from: EditorBaseUIController.java */
/* loaded from: classes10.dex */
public final class re6 extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pe6 f9393a;

    public re6(pe6 pe6) {
        this.f9393a = pe6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
        pe6 pe6;
        pe6.b bVar;
        if (i == 0 && (bVar = (pe6 = this.f9393a).r) != null) {
            if (bVar.hasMessages(11)) {
                pe6.r.removeMessages(11);
            }
            pe6.r.sendEmptyMessageDelayed(11, 1000);
        }
        super.onScrollStateChanged(recyclerView, i);
    }
}
