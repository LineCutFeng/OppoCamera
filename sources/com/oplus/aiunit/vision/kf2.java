package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BrightenVideoRenderer.kt */
@SourceDebugExtension({"SMAP\nBrightenVideoRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrightenVideoRenderer.kt\ncom/oplus/gallery/business/renderer/brighten/BrightenVideoRenderer$screenBurnInPreventer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,521:1\n1#2:522\n*E\n"})
/* loaded from: classes8.dex */
public final class kf2 extends agj {
    public final /* synthetic */ hf2 f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kf2(hf2 hf2, long j) {
        super(j);
        this.f = hf2;
    }

    @Override // com.oplus.aiunit.vision.agj
    public final void b() {
        IBrightenSession iBrightenSession;
        hf2 hf2 = this.f;
        hf2.getClass();
        EdrFlags S = hf2.S(true, false);
        if (S != null && (iBrightenSession = hf2.r) != null) {
            iBrightenSession.K2(S);
        }
    }

    @Override // com.oplus.aiunit.vision.agj
    public final boolean c() {
        IBrightenSession iBrightenSession;
        hf2 hf2 = this.f;
        k3c.a(new StringBuilder("onHighlightScreen. isPrepared="), hf2.u, hf2.U(), null);
        if (!hf2.u) {
            return false;
        }
        EdrFlags S = hf2.S(false, true);
        if (!(S == null || (iBrightenSession = hf2.r) == null)) {
            iBrightenSession.K2(S);
        }
        return true;
    }
}
