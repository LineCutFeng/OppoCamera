package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.hy9;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yye implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12770a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yye(Object obj, int i) {
        this.f12770a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = this.f12770a;
        Integer num = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) obj;
                Intrinsics.checkNotNullParameter(recyclerView, "$it");
                recyclerView.scrollToPosition(0);
                return;
            case 1:
                xqk xqk = (xqk) obj;
                Intrinsics.checkNotNullParameter(xqk, "this$0");
                MotionEvent motionEvent = xqk.F;
                if (motionEvent != null) {
                    Function3<Float, Float, Boolean, Integer> function3 = xqk.B;
                    if (function3 != null) {
                        num = function3.invoke(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()), Boolean.FALSE);
                    }
                    if (num != null) {
                        i = num.intValue();
                        kg8.i("SimpleSlidingSelectProcessor", new wqk(i), 2);
                        if (i != -1 && xqk.F != null) {
                            Function2<Integer, MotionEvent, Unit> function2 = xqk.A;
                            if (function2 != null) {
                                function2.invoke(Integer.valueOf(i), xqk.F);
                            }
                            xqk.G = true;
                            return;
                        }
                        return;
                    }
                }
                i = -1;
                kg8.i("SimpleSlidingSelectProcessor", new wqk(i), 2);
                if (i != -1) {
                    return;
                }
                return;
            case 2:
                hy9 hy9 = (hy9) obj;
                IntRange intRange = hy9.O;
                Intrinsics.checkNotNullParameter(hy9, "this$0");
                fw4.g(null, new hy9.j(hy9), 3);
                return;
            case 3:
                ig6 ig6 = (ig6) obj;
                float[] fArr = ig6.c0;
                ig6.k.d(ig6.B.getUndoStatus(), ig6.B.getRedoStatus());
                return;
            default:
                pjl pjl = (pjl) obj;
                Intrinsics.checkNotNullParameter(pjl, "this$0");
                pe6 pe6 = pjl.e.h;
                Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextUIController");
                ((qt6) pe6).D0(true);
                return;
        }
    }
}
