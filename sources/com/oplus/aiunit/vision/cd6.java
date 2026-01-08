package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;

/* compiled from: EditorAiRepairState.java */
/* loaded from: classes10.dex */
public final class cd6 extends zd6 implements w9e {
    public fd6 p;

    public cd6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("AiRepair", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void C() {
        super.C();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        Context context = this.e;
        if (vrf.a(context)) {
            rectF.bottom -= (float) context.getResources().getDimensionPixelOffset(R$dimen.picture3d_ai_repair_preview_margin_bottom_landscape);
        }
        return rectF;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void N(boolean z) {
        super.N(z);
        S(false);
        this.c.I();
    }

    @Override // com.oplus.aiunit.vision.w9e
    public final void d(int i, View view) {
        P(false);
        O(false);
        PhotoEditorView photoEditorView = this.c;
        if (photoEditorView != null) {
            photoEditorView.U(false);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        kg8.d("EditorAiRepairState", "clickCancel, name = AiRepair, this = " + this);
        fd6 fd6 = this.p;
        if (fd6 != null) {
            fd6.getClass();
        }
        ljk ljk = this.g;
        if (ljk != null) {
            ljk.D();
        }
        this.f.post(new am2(this, 8));
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        super.o();
        pe6 pe6 = this.h;
        if (pe6 != null && (pe6 instanceof fd6)) {
            c9h.e(Integer.parseInt(TrackHelper.VALUE_SOURCE_IS_IM));
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new h90();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        fd6 fd6 = new fd6(this.d, this.f, this);
        this.p = fd6;
        fd6.C = this;
        return fd6;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void E(boolean z) {
    }
}
