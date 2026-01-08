package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import androidx.core.content.res.ResourcesCompat;
import com.oplus.gallery.basebiz.widget.scroller.BaseFastScrollerView;
import com.oplus.gallery.searchpage.ui.ColorExpandableListView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class iyi implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5683a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iyi(int i, int i2, Object obj) {
        this.f5683a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5683a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                ((ResourcesCompat.FontCallback) obj).lambda$callbackFailAsync$1(i2);
                return;
            case 1:
                BaseFastScrollerView baseFastScrollerView = (BaseFastScrollerView) obj;
                PathInterpolator pathInterpolator = BaseFastScrollerView.b;
                Intrinsics.checkNotNullParameter(baseFastScrollerView, "this$0");
                baseFastScrollerView.a(i2);
                return;
            default:
                int i3 = ColorExpandableListView.f15379a;
                ((ColorExpandableListView) obj).smoothScrollBy(i2, 500);
                return;
        }
    }
}
