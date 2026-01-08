package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;

/* compiled from: BaseSlotPresentation.kt */
/* loaded from: classes8.dex */
public final class gw1 implements ElementAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cw1<BaseLayouter, BaseSlotDrawer> f4811a;

    public gw1(cw1<BaseLayouter, BaseSlotDrawer> cw1) {
        this.f4811a = cw1;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
    public final void onFinish() {
        ElementAdapter.b bVar = this.f4811a.l;
        if (bVar != null) {
            bVar.onFinish();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
    public final void onStart() {
        ElementAdapter.b bVar = this.f4811a.l;
        if (bVar != null) {
            bVar.onStart();
        }
    }
}
