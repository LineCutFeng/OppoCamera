package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.h6i;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.widget.scroller.BaseFastScrollerView;
import com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller;
import java.lang.ref.WeakReference;
import java.util.Timer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ncc implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7537a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ncc(Object obj, int i) {
        this.f7537a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h6i h6i;
        int i = this.f7537a;
        RecyclerView recyclerView = null;
        WeakReference<Activity> weakReference = null;
        Object obj = this.b;
        switch (i) {
            case 1:
                RecyclerViewFastScroller recyclerViewFastScroller = (RecyclerViewFastScroller) obj;
                int i2 = RecyclerViewFastScroller.u;
                Intrinsics.checkNotNullParameter(recyclerViewFastScroller, "this$0");
                BaseFastScrollerView baseFastScrollerView = recyclerViewFastScroller.i;
                if (baseFastScrollerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("thumbView");
                    baseFastScrollerView = null;
                }
                baseFastScrollerView.setX(0.0f);
                RecyclerView recyclerView2 = recyclerViewFastScroller.k;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    recyclerView = recyclerView2;
                }
                recyclerViewFastScroller.r.onScrolled(recyclerView, 0, 0);
                return;
            default:
                mm9 mm9 = (mm9) obj;
                Intrinsics.checkNotNullParameter(mm9, "this$0");
                WeakReference<Activity> weakReference2 = mm9.i;
                if (weakReference2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activityRef");
                } else {
                    weakReference = weakReference2;
                }
                Activity activity = weakReference.get();
                if (activity != null) {
                    h6i h6i2 = mm9.l;
                    if (h6i2 == null) {
                        h6i.a aVar = new h6i.a(activity, true);
                        aVar.i(R$string.base_transforming_to_compatible_format);
                        aVar.e = 100;
                        aVar.e(false);
                        aVar.l(activity.getString(17039360), new azk(mm9, 1));
                        h6i k = aVar.a();
                        k.k();
                        mm9.l = k;
                    } else if ((!h6i2.f()) && (h6i = mm9.l) != null) {
                        h6i.o(0);
                        h6i.k();
                    }
                    Timer timer = new Timer();
                    timer.schedule(new lm9(mm9, timer), 0, 5);
                    return;
                }
                return;
        }
    }
}
