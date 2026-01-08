package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.oplus.gallery.cshot_page.ui.section.CShotContainerSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yn2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12622a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yn2(int i, Object obj, Object obj2) {
        this.f12622a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12622a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Bitmap bitmap = (Bitmap) obj2;
                do2 do2 = (do2) obj;
                Intrinsics.checkNotNullParameter(bitmap, "$coverPreview");
                Intrinsics.checkNotNullParameter(do2, "this$0");
                if (bitmap.isRecycled()) {
                    kg8.u("CShotEnterCoverMaskAnimManager", null, ao2.INSTANCE, 2);
                    return;
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                Rect invoke = do2.c.invoke(Integer.valueOf(width), Integer.valueOf(height));
                if (Intrinsics.areEqual(invoke, CShotContainerSection.e)) {
                    kg8.u("CShotEnterCoverMaskAnimManager", null, bo2.INSTANCE, 2);
                    return;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.width = invoke.width();
                layoutParams.height = invoke.height();
                layoutParams.leftMargin = invoke.left;
                layoutParams.topMargin = invoke.top;
                ImageView imageView = do2.b;
                imageView.setLayoutParams(layoutParams);
                imageView.setVisibility(0);
                imageView.setImageBitmap(bitmap);
                kg8.i("CShotEnterCoverMaskAnimManager", new co2(invoke, layoutParams), 2);
                return;
            default:
                oh6 oh6 = ((nh6) obj2).f7599a;
                oh6.z = false;
                oh6.w.removeMessages(1);
                zwl zwl = new zwl();
                zwl.f13173a = ((o90) obj).f7944a;
                mtb mtb = oh6.x;
                if (mtb == null || !mtb.f()) {
                    oh6.y = zwl;
                    return;
                }
                mtb mtb2 = oh6.x;
                if (mtb2 != null) {
                    mtb2.b();
                }
                oh6.Y(zwl);
                return;
        }
    }
}
