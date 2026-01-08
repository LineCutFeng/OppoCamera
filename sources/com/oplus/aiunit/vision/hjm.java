package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.R$string;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class hjm implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PaintView.LassoOperation f5115a;
    public final /* synthetic */ Toolkit b;
    public final /* synthetic */ int c;

    public /* synthetic */ hjm(PaintView.LassoOperation lassoOperation, Toolkit toolkit, int i) {
        this.f5115a = lassoOperation;
        this.b = toolkit;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PaintView.LassoOperation lassoOperation = this.f5115a;
        Intrinsics.checkNotNullParameter(lassoOperation, "$op");
        Toolkit toolkit = this.b;
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        int i = Toolkit.m.a.f16267a[lassoOperation.ordinal()];
        if (i == 1) {
            c85 c85 = toolkit.getLassoMenuHelper();
            if (c85 != null) {
                Context context = c85.b.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "paintView.context");
                ijm.e(R$string.de_toolkit_copy_clipboard, context);
            }
        } else if (i == 2) {
            c85 c852 = toolkit.getLassoMenuHelper();
            if (c852 != null) {
                Context context2 = c852.b.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "paintView.context");
                ijm.e(R$string.de_toolkit_cut_clipboard, context2);
            }
        } else if (i == 3) {
            if (this.c == 0) {
                PaintView paintView = toolkit.paintView;
                Intrinsics.checkNotNull(paintView);
                Context context3 = paintView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "paintView!!.context");
                ijm.e(R$string.de_toolkit_save_to_local, context3);
                return;
            }
            PaintView paintView2 = toolkit.paintView;
            Intrinsics.checkNotNull(paintView2);
            Context context4 = paintView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "paintView!!.context");
            ijm.e(R$string.de_toolkit_save_failed, context4);
        }
    }
}
