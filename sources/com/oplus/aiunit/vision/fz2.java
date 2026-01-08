package com.oplus.aiunit.vision;

import androidx.graphics.lowlatency.CanvasFrontBufferedRenderer$mHolderCallback$1;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.vision.hm4;
import com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b;
import com.oplus.tblplayer.TBLLoadControl;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class fz2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4349a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fz2(Object obj, int i) {
        this.f4349a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4349a;
        Object obj = this.b;
        switch (i) {
            case 0:
                CanvasFrontBufferedRenderer$mHolderCallback$1.surfaceRedrawNeeded$lambda$1((CountDownLatch) obj);
                return;
            case 1:
                AIConnector.a((AIConnector) obj);
                return;
            case 2:
                RecyclerViewFastScroller recyclerViewFastScroller = (RecyclerViewFastScroller) obj;
                int i2 = RecyclerViewFastScroller.u;
                Intrinsics.checkNotNullParameter(recyclerViewFastScroller, "this$0");
                RecyclerView recyclerView = recyclerViewFastScroller.k;
                RecyclerView recyclerView2 = null;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                RecyclerView recyclerView3 = recyclerViewFastScroller.k;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView3 = null;
                }
                int computeVerticalScrollRange = recyclerView3.computeVerticalScrollRange();
                RecyclerView recyclerView4 = recyclerViewFastScroller.k;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView4 = null;
                }
                int height = computeVerticalScrollRange - recyclerView4.getHeight();
                RecyclerView recyclerView5 = recyclerViewFastScroller.k;
                if (recyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    recyclerView2 = recyclerView5;
                }
                recyclerView.scrollBy(0, height - recyclerView2.computeVerticalScrollOffset());
                return;
            case 3:
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(function0, "$tmp0");
                function0.invoke();
                return;
            case 4:
                l5i.a((b) obj);
                return;
            case 5:
                hm4.a aVar = (hm4.a) obj;
                Intrinsics.checkNotNullParameter(aVar, "$listener");
                aVar.b(new c5i(ProcessResultCode.FAIL_DOWNLOAD_MISSING_INFO));
                return;
            case 6:
                r86.q((r86) obj);
                return;
            case 7:
                xil xil = (xil) obj;
                Intrinsics.checkNotNullParameter(xil, "this$0");
                xil.f12140a.b();
                xil.f12140a.j();
                return;
            default:
                TBLLoadControl.a((TBLLoadControl) obj);
                return;
        }
    }
}
