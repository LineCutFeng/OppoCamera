package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import com.oplus.gallery.cshot_page.ui.section.CShotContainerSection;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: CShotContainerSection.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class kn2 extends FunctionReferenceImpl implements Function2<Integer, Integer, Rect> {
    public kn2(Object obj) {
        super(2, obj, CShotContainerSection.class, "calculateTargetPresentationRect", "calculateTargetPresentationRect(II)Landroid/graphics/Rect;", 0);
    }

    public final Rect invoke(int i, int i2) {
        Rect rect;
        CShotContainerSection cShotContainerSection = (CShotContainerSection) this.receiver;
        Rect rect2 = CShotContainerSection.e;
        cShotContainerSection.getClass();
        Rect rect3 = CShotContainerSection.e;
        if (i == 0 && i2 == 0) {
            return rect3;
        }
        CShotPagerSection W = cShotContainerSection.W();
        if (W != null) {
            float f = (float) i;
            float f2 = (float) i2;
            View view = W.d;
            boolean z = false;
            int width = (view != null ? view.getWidth() : 0) - W.X();
            int Z = W.Z();
            int Y = W.Y();
            View view2 = W.d;
            int height = view2 != null ? view2.getHeight() : 0;
            if (f == 0.0f) {
                z = true;
            }
            if (z || width <= 0 || height <= 0) {
                rect = new Rect();
            } else {
                int i3 = (height - Z) - Y;
                float f3 = (float) i3;
                float f4 = (float) width;
                int min = (int) Float.min((f3 * f) / f2, f4);
                int min2 = (int) Float.min(f3, (f4 * f2) / f);
                rect = new Rect((width - min) / 2, kk.b(i3, min2, 2, Z), (width + min) / 2, ((i3 + min2) / 2) + Z);
            }
            int X = W.X() / 2;
            return new Rect(rect.left + X, rect.top, rect.right + X, rect.bottom);
        }
        kg8.u("CShotContainerSection", null, new in2(cShotContainerSection), 2);
        return rect3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Rect invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }
}
