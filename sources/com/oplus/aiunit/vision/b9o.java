package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.timelinepage.presentation.a;

/* compiled from: YearMonthPresentation.kt */
/* loaded from: classes10.dex */
public final class b9o implements ElementAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f2273a;

    public b9o(a aVar) {
        this.f2273a = aVar;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
    public final void onFinish() {
        ElementAdapter.b bVar = this.f2273a.l;
        if (bVar != null) {
            bVar.onFinish();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
    public final void onStart() {
        ElementAdapter.b bVar = this.f2273a.l;
        if (bVar != null) {
            bVar.onStart();
        }
    }
}
