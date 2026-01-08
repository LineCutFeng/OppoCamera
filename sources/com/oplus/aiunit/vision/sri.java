package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.annotation.VisibleForTesting;

/* compiled from: RenderProcessor.java */
/* loaded from: classes10.dex */
public class sri extends lzl {
    public gri i;

    @Override // com.oplus.aiunit.vision.lzl
    public final void a() {
        if (this.i == null) {
            this.i = new gri();
            kg8.d("RenderProcessor", "createEngine");
        }
    }

    @Override // com.oplus.aiunit.vision.lzl
    @VisibleForTesting(otherwise = 4)
    public final boolean b(int i, int i2) {
        gri gri = this.i;
        if (gri != null) {
            try {
                kg8.e("RenderEngine", "initRender: ", null);
                gri.f4720a = i;
                gri.b = i2;
                gri.c = true;
            } catch (Exception e) {
                kg8.M("RenderEngine", e);
            }
            kg8.e("RenderProcessor", cfi.a("initEngine, width: ", i, ", height: ", i2), null);
            return true;
        }
        kg8.K("RenderProcessor", "initEngine,engine is null!", null);
        return false;
    }

    @Override // com.oplus.aiunit.vision.lzl
    public final void e() {
        gri gri = this.i;
        if (gri != null && gri.c) {
            gri.getClass();
            try {
                gri.c = false;
            } catch (Exception e) {
                kg8.M("RenderEngine", e);
            }
            this.i = null;
            kg8.d("RenderProcessor", "releaseEngine");
        }
    }

    public void k() {
        boolean z;
        if (this.i != null) {
            synchronized (this) {
                z = this.e;
            }
            if (z) {
                this.i.getClass();
                GLES20.glBlendFunc(1, 771);
            }
        }
    }
}
