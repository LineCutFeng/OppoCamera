package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.na1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class kzl implements na1.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ lzl f6561a;

    public /* synthetic */ kzl(lzl lzl) {
        this.f6561a = lzl;
    }

    @Override // com.oplus.aiunit.vision.na1.c
    public final void a(Object obj) {
        lzl lzl = this.f6561a;
        yyl yyl = (yyl) obj;
        synchronized (lzl) {
            kae kae = lzl.f;
            if (kae != null) {
                kae.k(yyl);
            }
            lzl.f6988a = false;
            if (lzl.h.a()) {
                if (!lzl.e || lzl.b) {
                    kg8.K("TextureProcessor", "onDone, had not initialized or is saving, mIsSaving: " + lzl.b, null);
                } else {
                    lzl.h(lzl.h.e());
                    lzl.h.b();
                }
            }
        }
    }
}
