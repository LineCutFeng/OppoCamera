package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.explorepage.person.PersonDetailTimelineViewModel;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vxe implements wd8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ax1 f11455a;

    public /* synthetic */ vxe(ax1 ax1) {
        this.f11455a = ax1;
    }

    @Override // com.oplus.aiunit.vision.wd8
    public final void a(Future future) {
        int i = PersonDetailTimelineViewModel.h0;
        ax1 ax1 = this.f11455a;
        Intrinsics.checkNotNullParameter(ax1, "$task");
        Intrinsics.checkNotNullParameter(future, "future");
        Drawable drawable = (Drawable) d65.b(future);
        if (drawable != null) {
            ax1.h(drawable);
        }
    }
}
