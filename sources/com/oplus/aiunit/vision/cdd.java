package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.engine.ui.MultiThumbnailSequenceView;

/* compiled from: MultiThumbnailSequenceView.java */
/* loaded from: classes11.dex */
public final class cdd implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MultiThumbnailSequenceView f2739a;

    public cdd(MultiThumbnailSequenceView multiThumbnailSequenceView) {
        this.f2739a = multiThumbnailSequenceView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = MultiThumbnailSequenceView.s;
        this.f2739a.d(true);
    }
}
