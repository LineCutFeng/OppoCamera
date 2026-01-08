package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.google.android.material.search.SearchView;
import com.oplus.aiunit.vision.bj6;
import com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class fnj implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4217a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fnj(Object obj, int i) {
        this.f4217a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        wed wed;
        int i = this.f4217a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((SearchView) obj).lambda$clearFocusAndHideKeyboard$9();
                return;
            case 1:
                RecyclerViewFastScroller recyclerViewFastScroller = (RecyclerViewFastScroller) obj;
                int i2 = RecyclerViewFastScroller.u;
                Intrinsics.checkNotNullParameter(recyclerViewFastScroller, "this$0");
                recyclerViewFastScroller.requestLayout();
                return;
            case 2:
                ay5 ay5 = (ay5) obj;
                Intrinsics.checkNotNullParameter(ay5, "this$0");
                if (!ay5.f2141a.isDetached() && ay5.f != null) {
                    long currentTimeMillis = System.currentTimeMillis() - ay5.d;
                    if (currentTimeMillis < 500) {
                        long j = 500 - currentTimeMillis;
                        kg8.F("DropProgressDialogController", "hideProcessDialogInternal, end");
                        Handler handler = ay5.e;
                        handler.removeCallbacks(ay5.h);
                        fnj fnj = ay5.i;
                        handler.removeCallbacks(fnj);
                        handler.postDelayed(fnj, j);
                        return;
                    }
                    h6i h6i = ay5.f;
                    if (h6i != null) {
                        h6i.b();
                        return;
                    }
                    return;
                }
                return;
            case 3:
            default:
                bfm.a((TimelineTabFragment) obj);
                return;
            case 4:
                e4 e4Var = (e4) obj;
                Intrinsics.checkNotNullParameter(e4Var, "this$0");
                e4Var.getClass();
                kg8.c("AIBestTakeProgressBarManager", 3, new i4(e4Var));
                el7 el7 = e4Var.f3531a;
                if (el7 == null || !el7.c) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    if (el7 == null || !el7.d) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        float f = e4Var.d;
                        if (f > 0.9f) {
                            e4Var.e(f);
                            e4Var.g();
                        } else if (f > 0.75f) {
                            e4Var.e(f);
                            e4Var.f();
                        } else {
                            e4Var.e(f);
                            e4Var.a();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(e4Var.d, 0.75f);
                            ofFloat.setDuration(5000L);
                            ofFloat.setRepeatCount(0);
                            ofFloat.setInterpolator(new COUIMoveEaseInterpolator());
                            ofFloat.addUpdateListener(new mu5(e4Var, 1));
                            Intrinsics.checkNotNull(ofFloat);
                            ofFloat.addListener(new h4(e4Var));
                            e4Var.h = ofFloat;
                            ofFloat.start();
                            kg8.c("AIBestTakeProgressBarManager", 3, g4.INSTANCE);
                        }
                        kg8.c("AIBestTakeProgressBarManager", 3, new j4(e4Var));
                        return;
                    }
                }
                e4Var.d = 0.0f;
                e4Var.d();
                return;
            case 5:
                bj6 bj6 = (bj6) obj;
                Intrinsics.checkNotNullParameter(bj6, "this$0");
                kg8.H("EditorGroupPhotoUIController", 3, bj6.g.INSTANCE);
                bj6.I0();
                bj6.W0(bj6.U);
                return;
            case 6:
                dx6 dx6 = (dx6) obj;
                PathInterpolator pathInterpolator = dx6.B0;
                Intrinsics.checkNotNullParameter(dx6, "this$0");
                Bitmap bitmap = dx6.D;
                if (bitmap != null) {
                    wed = new wed(bitmap);
                } else {
                    wed = null;
                }
                zd6 zd6 = dx6.p;
                zd6.c.b0(wed, true);
                zd6.c.Z(true);
                return;
        }
    }
}
