package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.timelinepage.presentation.PickedDayPresentation;

/* compiled from: PickedDayPresentation.kt */
/* loaded from: classes10.dex */
public final class k5h implements ElementAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PickedDayPresentation f6158a;

    public k5h(PickedDayPresentation pickedDayPresentation) {
        this.f6158a = pickedDayPresentation;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
    public final void onFinish() {
        ElementAdapter.b bVar = this.f6158a.l;
        if (bVar != null) {
            bVar.onFinish();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
    public final void onStart() {
        ElementAdapter.b bVar = this.f6158a.l;
        if (bVar != null) {
            bVar.onStart();
        }
    }
}
