package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortUIController;
import com.oplus.gallery.videoeditorpage.widget.viewholder.BaseRecycleViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class fr6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4251a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fr6(Object obj, long j, int i) {
        this.f4251a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.f4251a;
        long j = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                BaseRecycleViewHolder baseRecycleViewHolder = ((EditorSortUIController) obj).A.k;
                if (baseRecycleViewHolder == null) {
                    kg8.G(3, "SortMenuDataAdapter", "[currentItemView] mSelectedViewHolder is null.");
                    return;
                } else {
                    ((EditorSortItemView) baseRecycleViewHolder.itemView).e(j);
                    return;
                }
            default:
                do6 do6 = (do6) obj;
                Intrinsics.checkNotNullParameter(do6, "this$0");
                if (do6.d || j != do6.j) {
                    z = false;
                } else {
                    z = true;
                }
                StringBuilder sb = new StringBuilder("[onPlaybackStopped] post seek. isPlaying: ");
                cm0.b(sb, do6.d, "，canSeek: ", z, "，supply: ");
                sb.append(do6.j);
                kg8.b("EditorPlayerManager", 3, lp6.b(sb, ", seek: ", j));
                if (z) {
                    do6.g(j, false);
                    do6.f();
                    return;
                }
                return;
        }
    }
}
