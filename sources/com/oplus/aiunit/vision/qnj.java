package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.archv2.lifecycle.SectionLifecycleDispatcher;
import com.oplus.gallery.photoeditor.EditingFragment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionPageManager.kt */
/* loaded from: classes9.dex */
public final class qnj {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ tpe f9076a;

    public qnj() {
        throw null;
    }

    public qnj(EditingFragment editingFragment, Map map) {
        snj snj = new snj(editingFragment);
        Intrinsics.checkNotNullParameter(editingFragment, "sectionBus");
        Intrinsics.checkNotNullParameter(map, "strategies");
        Intrinsics.checkNotNullParameter(snj, "sectionPool");
        SectionLifecycleDispatcher D3 = editingFragment.D3();
        editingFragment.X().n();
        this.f9076a = new tpe(D3, map, snj);
    }
}
