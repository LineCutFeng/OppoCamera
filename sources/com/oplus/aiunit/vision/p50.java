package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pe6;

/* compiled from: AiIDPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class p50 implements pe6.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m50 f8342a;

    public p50(m50 m50) {
        this.f8342a = m50;
    }

    @Override // com.oplus.aiunit.vision.pe6.d
    public final void a() {
        m50 m50 = this.f8342a;
        m50.c.q();
        m50.X();
        c9h.f("undo", false, null, null, 14);
    }

    @Override // com.oplus.aiunit.vision.pe6.d
    public final void b() {
        m50 m50 = this.f8342a;
        m50.c.l();
        m50.X();
        c9h.f("redo", false, null, null, 14);
    }
}
