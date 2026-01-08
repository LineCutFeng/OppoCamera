package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.d6l;
import com.oplus.aiunit.vision.j6l;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class v3c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11085a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v3c(Object obj, int i) {
        this.f11085a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j6l.a aVar;
        boolean z;
        boolean z2;
        boolean z3;
        g6l g6l;
        boolean z4 = true;
        switch (this.f11085a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.b;
                int i = MainTabAlbumSetFragment.I0;
                Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
                recyclerView.smoothScrollToPosition(0);
                return;
            case 1:
                SuperTextSelectionLayout superTextSelectionLayout = (SuperTextSelectionLayout) this.b;
                int i2 = SuperTextSelectionLayout.u;
                Intrinsics.checkNotNullParameter(superTextSelectionLayout, "this$0");
                superTextSelectionLayout.i.invalidate();
                superTextSelectionLayout.post(new ijl(superTextSelectionLayout, 0));
                return;
            case 2:
                j6l j6l = (j6l) this.b;
                Intrinsics.checkNotNullParameter(j6l, "this$0");
                l6l l6l = new l6l(j6l);
                synchronized (j6l.c) {
                    aVar = (j6l.a) j6l.c.poll();
                }
                if (aVar != null) {
                    d6l[] d6lArr = aVar.c;
                    for (d6l d6l : d6lArr) {
                        Long valueOf = Long.valueOf(aVar.f5783a);
                        if (Intrinsics.areEqual(d6l, d6l.e.f3135a)) {
                            z = true;
                        } else {
                            z = Intrinsics.areEqual(d6l, d6l.f.f3136a);
                        }
                        if (z) {
                            z2 = true;
                        } else {
                            z2 = Intrinsics.areEqual(d6l, d6l.a.f3131a);
                        }
                        if (z2) {
                            z3 = true;
                        } else {
                            z3 = Intrinsics.areEqual(d6l, d6l.d.f3134a);
                        }
                        if (z3) {
                            g6l = j6l.d;
                        } else if (Intrinsics.areEqual(d6l, d6l.c.f3133a)) {
                            g6l = j6l.e;
                        } else if (Intrinsics.areEqual(d6l, d6l.b.f3132a)) {
                            g6l = j6l.f;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        l6l.invoke((l6l) d6l, (d6l) valueOf, (Long) g6l);
                    }
                    aVar.b.invoke();
                    j6l.a();
                    return;
                }
                return;
            case 3:
                MosaicSection mosaicSection = (MosaicSection) this.b;
                COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
                mosaicSection.F0().removeCallbacks(mosaicSection.d0);
                if (!mosaicSection.G0().isDetecting()) {
                    kg8.c("MosaicSection", 3, new g5d(mosaicSection));
                    mosaicSection.P0();
                    return;
                }
                if (mosaicSection.e0.getAndIncrement() < 2) {
                    z4 = false;
                }
                if (z4) {
                    kg8.c("MosaicSection", 3, new h5d(mosaicSection));
                    mosaicSection.P0();
                    return;
                }
                kg8.c("MosaicSection", 3, i5d.INSTANCE);
                View F0 = mosaicSection.F0();
                v3c v3c = mosaicSection.d0;
                F0.removeCallbacks(v3c);
                mosaicSection.F0().postDelayed(v3c, 2000);
                return;
            case 4:
                ig6 ig6 = (ig6) this.b;
                float[] fArr = ig6.c0;
                ig6.k.d(ig6.B.getUndoStatus(), ig6.B.getRedoStatus());
                return;
            default:
                EditorExportOliveUIController editorExportOliveUIController = (EditorExportOliveUIController) this.b;
                Intrinsics.checkNotNullParameter(editorExportOliveUIController, "this$0");
                editorExportOliveUIController.s.l0(editorExportOliveUIController.k0());
                editorExportOliveUIController.k0().setScrollListener(editorExportOliveUIController.W);
                editorExportOliveUIController.m0(editorExportOliveUIController.y);
                return;
        }
    }
}
