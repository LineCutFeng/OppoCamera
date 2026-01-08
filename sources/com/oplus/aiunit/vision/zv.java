package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustmentSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class zv implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AdjustmentSection f13147a;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;

    public /* synthetic */ zv(AdjustmentSection adjustmentSection, View view, int i) {
        this.f13147a = adjustmentSection;
        this.b = view;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustmentSection adjustmentSection = this.f13147a;
        Intrinsics.checkNotNullParameter(adjustmentSection, "this$0");
        View view = this.b;
        Intrinsics.checkNotNullParameter(view, "$view");
        adjustmentSection.a0(this.c, view);
    }
}
