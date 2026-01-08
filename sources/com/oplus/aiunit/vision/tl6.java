package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: EditorMosaicState.java */
/* loaded from: classes10.dex */
public final class tl6 extends zd6 {
    public final boolean p;
    public final ula q;

    public tl6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView, boolean z, fyj fyj) {
        super("Mosaic", q8h, viewGroup, photoEditorView);
        this.p = false;
        this.p = z;
        this.q = fyj;
        if (z) {
            this.h = r();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        Context context = this.e;
        if (vrf.a(context) && this.p) {
            rectF.bottom -= (float) context.getResources().getDimensionPixelOffset(R$dimen.picture3d_mosaic_preview_margin_bottom_landscape);
        }
        return rectF;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void N(boolean z) {
        super.N(z);
        if (vrf.a(this.e) && this.p) {
            S(true);
            this.c.I();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        super.o();
        pe6 pe6 = this.h;
        if (pe6 != null && (pe6 instanceof fm6)) {
            c9h.e(Integer.parseInt(TrackHelper.VALUE_SOURCE_DD));
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.b.E.p = true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new q6d(this.p, this.q);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        return new fm6(this.d, this.f, this, this.p);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void t() {
        super.t();
        dg1 dg1 = dg1.g;
        if (dg1.f) {
            dg1.f3394a = null;
            dg1.c = null;
            dg1.d = null;
            dg1.f = false;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new zr1(dg1, null), 3, null);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }
}
