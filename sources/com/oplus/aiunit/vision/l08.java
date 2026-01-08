package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterAdapter;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector;
import com.oplus.gallery.photoeditor.editingvvm.blur.BlurSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class l08 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6565a = 0;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ l08(int i, View view, FilterSelector filterSelector) {
        this.b = view;
        this.c = i;
        this.d = filterSelector;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.f6565a;
        int i2 = this.c;
        View view = this.b;
        Object obj = this.d;
        switch (i) {
            case 0:
                FilterSelector filterSelector = (FilterSelector) obj;
                Intrinsics.checkNotNullParameter(view, "$view");
                Intrinsics.checkNotNullParameter(filterSelector, "this$0");
                FilterAdapter filterAdapter = filterSelector.m;
                if (filterAdapter == null || i2 != filterAdapter.F()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    view.performClick();
                    return;
                }
                return;
            default:
                BlurSection blurSection = (BlurSection) obj;
                doj doj = BlurSection.B;
                Intrinsics.checkNotNullParameter(blurSection, "this$0");
                Intrinsics.checkNotNullParameter(view, "$view");
                blurSection.a0(i2, view);
                return;
        }
    }

    public /* synthetic */ l08(BlurSection blurSection, View view, int i) {
        this.d = blurSection;
        this.b = view;
        this.c = i;
    }
}
