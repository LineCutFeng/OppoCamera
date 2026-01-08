package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ax6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2128a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ax6(int i, Object obj, Object obj2) {
        this.f2128a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelativeLayout relativeLayout;
        ViewGroup.LayoutParams layoutParams;
        int i = this.f2128a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Bitmap bitmap = (Bitmap) obj2;
                dx6 dx6 = (dx6) obj;
                Intrinsics.checkNotNullParameter(bitmap, "$transparentBitmap");
                Intrinsics.checkNotNullParameter(dx6, "this$0");
                dx6.p.c.b0(new wed(bitmap), true);
                dx6.p.c.Z(true);
                return;
            default:
                TextView textView = (TextView) obj2;
                ImageView imageView = (ImageView) obj;
                Intrinsics.checkNotNullParameter(textView, "$it");
                ViewParent parent = textView.getParent();
                RelativeLayout.LayoutParams layoutParams2 = null;
                if (parent instanceof RelativeLayout) {
                    relativeLayout = (RelativeLayout) parent;
                } else {
                    relativeLayout = null;
                }
                if (imageView != null) {
                    layoutParams = imageView.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                }
                if (relativeLayout != null && layoutParams2 != null) {
                    textView.setMaxWidth((relativeLayout.getWidth() - imageView.getWidth()) - layoutParams2.getMarginStart());
                    return;
                }
                return;
        }
    }
}
