package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.trim.a;

/* compiled from: EditorTrimState.java */
/* loaded from: classes11.dex */
public final class iw6 implements EditorTrackBaseUIController.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f5655a;

    public iw6(a aVar) {
        this.f5655a = aVar;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController.a
    public final void q(long j) {
        a aVar = this.f5655a;
        if (aVar.f.J()) {
            return;
        }
        if (j >= 0) {
            aVar.s0(j, false);
            return;
        }
        kg8.o("EditorTrimState", "onScrolling toPosition is :" + j, null);
    }
}
