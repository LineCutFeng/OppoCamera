package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.sri;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import java.util.Locale;

/* compiled from: RenderSheet.java */
/* loaded from: classes10.dex */
public abstract class xri<T extends sri> extends ljk {
    public T r;
    public final a s = new a();

    /* compiled from: RenderSheet.java */
    /* loaded from: classes10.dex */
    public class a implements PhotoEditorView.d {
        public a() {
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public void F() {
        b0();
        this.r.g(this);
        this.d.w = this.s;
        super.F();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public void H(re8.c cVar) {
        s(cVar);
        yyl yyl = this.g;
        if (yyl != null) {
            this.r.c(this.b.getResources(), yyl.f(), this.g.d());
        } else {
            kg8.K("RenderSheet", "onInitializeOnGL, mTexture is null!", null);
        }
        c0();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void J() {
        this.p = null;
        this.r.f();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void O() {
        V();
        this.r.j();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        boolean z;
        if (B()) {
            yyl yyl = this.c.b.e;
            if (yyl == null) {
                kg8.K("RenderSheet", "savePreTexture, texture is null!", null);
                q(bVar, false);
                z = false;
            } else {
                z = a0(yyl, new yri(this, bVar));
                if (!z) {
                    q(bVar, false);
                }
            }
            if (z) {
                return 0;
            }
            return 5;
        }
        yyl yyl2 = this.g;
        if (bVar != null) {
            bVar.onPrepared();
        }
        Y(yyl2, new wri(this, bVar));
        return 0;
    }

    public abstract boolean a0(yyl yyl, yri yri);

    public abstract void b0();

    public abstract void c0();

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
        yyl yyl;
        if (this.h) {
            yyl = this.c.f(cVar, this.l);
        } else {
            yyl = this.c.d();
        }
        if (yyl != null) {
            this.g = yyl;
            this.d.d0(yyl);
            kg8.e("RenderSheet", String.format(Locale.ENGLISH, "generateTexture, postEffectTexture mTexture with:%d, height:%d", Integer.valueOf(yyl.f()), Integer.valueOf(yyl.d())), null);
            return;
        }
        kg8.e("RenderSheet", "generateTexture, postEffectTexture is null!", null);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public String x() {
        return "RenderSheet";
    }
}
