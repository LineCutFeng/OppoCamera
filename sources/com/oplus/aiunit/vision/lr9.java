package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrImageRenderer.kt */
/* loaded from: classes8.dex */
public final class lr9<RenderTarget, RenderContent> extends dw5<RenderTarget, RenderContent> implements u4a, uja {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lr9(zv5<RenderTarget, RenderContent> zv5) {
        super(bq4.e("feature_is_support_local_hdr_only", false, 6) ? new or9(zv5) : zv5);
        Intrinsics.checkNotNullParameter(zv5, "wrappedRender");
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void b() {
        u4a u4a;
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof u4a) {
            u4a = (u4a) zv5;
        } else {
            u4a = null;
        }
        if (u4a != null) {
            u4a.b();
        }
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void c(boolean z) {
        u4a u4a;
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof u4a) {
            u4a = (u4a) zv5;
        } else {
            u4a = null;
        }
        if (u4a != null) {
            u4a.c(z);
        }
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void e() {
        uja uja;
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof uja) {
            uja = (uja) zv5;
        } else {
            uja = null;
        }
        if (uja != null) {
            uja.e();
        }
    }

    @Override // com.oplus.aiunit.vision.pha
    public final void g(boolean z) {
        u4a u4a;
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof u4a) {
            u4a = (u4a) zv5;
        } else {
            u4a = null;
        }
        if (u4a != null) {
            u4a.g(z);
        }
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void h(Rect rect) {
        u4a u4a;
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof u4a) {
            u4a = (u4a) zv5;
        } else {
            u4a = null;
        }
        if (u4a != null) {
            u4a.h(rect);
        }
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void m() {
        uja uja;
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof uja) {
            uja = (uja) zv5;
        } else {
            uja = null;
        }
        if (uja != null) {
            uja.m();
        }
    }

    @Override // com.oplus.aiunit.vision.pha
    public final void o(boolean z, boolean z2) {
        u4a u4a;
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof u4a) {
            u4a = (u4a) zv5;
        } else {
            u4a = null;
        }
        if (u4a != null) {
            u4a.o(z, z2);
        }
    }

    @Override // com.oplus.aiunit.vision.tha
    public final void onPageScrollStateChanged(int i) {
        uja uja;
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof uja) {
            uja = (uja) zv5;
        } else {
            uja = null;
        }
        if (uja != null) {
            uja.onPageScrollStateChanged(i);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.a
    public final void p(IBrightenSession.ChannelState channelState) {
        u4a u4a;
        Intrinsics.checkNotNullParameter(channelState, "state");
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof u4a) {
            u4a = (u4a) zv5;
        } else {
            u4a = null;
        }
        if (u4a != null) {
            u4a.p(channelState);
        }
    }

    @Override // com.oplus.aiunit.vision.qda
    public final void s(String str) {
        u4a u4a;
        Intrinsics.checkNotNullParameter(str, "reason");
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof u4a) {
            u4a = (u4a) zv5;
        } else {
            u4a = null;
        }
        if (u4a != null) {
            u4a.s(str);
        }
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void u(boolean z) {
        uja uja;
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof uja) {
            uja = (uja) zv5;
        } else {
            uja = null;
        }
        if (uja != null) {
            uja.u(z);
        }
    }

    @Override // com.oplus.aiunit.vision.pha
    public final void x(boolean z) {
        u4a u4a;
        zv5<RenderTarget, RenderContent> zv5 = this.g;
        if (zv5 instanceof u4a) {
            u4a = (u4a) zv5;
        } else {
            u4a = null;
        }
        if (u4a != null) {
            u4a.x(z);
        }
    }
}
