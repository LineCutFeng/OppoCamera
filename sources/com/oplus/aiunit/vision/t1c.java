package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.Toast;
import androidx.graphics.lowlatency.LowLatencyCanvasView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.opensource.COUIOpenSourceStatementAdapter;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t1c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10177a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t1c(int i, Object obj, Object obj2) {
        this.f10177a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ShareGalleryAdapter.ItemViewHolder itemViewHolder;
        int i;
        int i2 = this.f10177a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                LowLatencyCanvasView.setRenderCallback$lambda$6((LowLatencyCanvasView) obj2, (LowLatencyCanvasView.Callback) obj);
                return;
            case 1:
                COUIOpenSourceStatementAdapter.z((COUIOpenSourceStatementAdapter) obj2, (ArrayList) obj);
                return;
            case 2:
                PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) obj2;
                Runnable runnable = (Runnable) obj;
                Intrinsics.checkNotNullParameter(photoPageTransitionManager, "this$0");
                Intrinsics.checkNotNullParameter(runnable, "$delayedNotifyEnterTransitionEndTask");
                photoPageTransitionManager.h = null;
                View view = photoPageTransitionManager.f13477a.getView();
                if (view != null) {
                    view.removeCallbacks(runnable);
                    return;
                }
                return;
            case 3:
                md.a((AIGraffitiSection) obj2, (PaintView) obj);
                return;
            case 4:
                l6i l6i = (l6i) obj2;
                q17 q17 = (q17) obj;
                Intrinsics.checkNotNullParameter(q17, "this$0");
                if (l6i != null) {
                    l6i.dismiss();
                }
                Toast.makeText(q17.e, R$string.picture3d_ai_filter_toast_download_fail, 0).show();
                z2a z2a = q17.b;
                if (z2a != null) {
                    if (l6i != null) {
                        i = l6i.c;
                    } else {
                        i = 6;
                    }
                    z2a.a(i);
                    return;
                }
                return;
            default:
                RecyclerView.LayoutManager layoutManager = (RecyclerView.LayoutManager) obj2;
                ShareGalleryRecyclerView shareGalleryRecyclerView = (ShareGalleryRecyclerView) obj;
                Intrinsics.checkNotNullParameter(layoutManager, "$manager");
                Intrinsics.checkNotNullParameter(shareGalleryRecyclerView, "$this_refreshItemView");
                for (Number number : CollectionsKt.sortedWith(new IntRange(qmi.a(layoutManager), qmi.b(layoutManager)), new g7k(shareGalleryRecyclerView))) {
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition = shareGalleryRecyclerView.findViewHolderForAdapterPosition(number.intValue());
                    if (findViewHolderForAdapterPosition instanceof ShareGalleryAdapter.ItemViewHolder) {
                        itemViewHolder = (ShareGalleryAdapter.ItemViewHolder) findViewHolderForAdapterPosition;
                    } else {
                        itemViewHolder = null;
                    }
                    if (itemViewHolder != null) {
                        ShareGalleryAdapter shareGalleryAdapter = itemViewHolder.h;
                        vbb a2 = shareGalleryAdapter.r.a(itemViewHolder.getLayoutPosition());
                        if (a2 != null) {
                            itemViewHolder.D();
                            new ShareGalleryAdapter.a(shareGalleryAdapter.c, itemViewHolder.getLayoutPosition(), shareGalleryAdapter.d, itemViewHolder).a(a2);
                        }
                    }
                }
                return;
        }
    }
}
