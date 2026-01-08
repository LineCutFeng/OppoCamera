package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.model.layer.a;
import com.oplus.anim.model.layer.b;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: ShapeLayer.java */
/* loaded from: classes7.dex */
public final class q5k extends a {
    public final ms4 C;
    public final b D;

    public q5k(ky6 ky6, az6 az6, b bVar, Layer layer) {
        super(az6, layer);
        this.D = bVar;
        ms4 ms4 = new ms4(az6, this, new k5k("__container", layer.f13221a, false), ky6);
        this.C = ms4;
        ms4.e(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.mw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        this.C.a(rectF, this.n, z);
    }

    @Override // com.oplus.anim.model.layer.a
    public final void k(@NonNull Canvas canvas, Matrix matrix, int i) {
        this.C.c(canvas, matrix, i);
    }

    @Override // com.oplus.anim.model.layer.a
    @Nullable
    public final n72 l() {
        n72 n72 = this.p.w;
        if (n72 != null) {
            return n72;
        }
        return this.D.p.w;
    }

    @Override // com.oplus.anim.model.layer.a
    @Nullable
    public final by5 m() {
        by5 by5 = this.p.x;
        if (by5 != null) {
            return by5;
        }
        return this.D.p.x;
    }

    @Override // com.oplus.anim.model.layer.a
    public final void q(web web, int i, ArrayList arrayList, web web2) {
        this.C.h(web, i, arrayList, web2);
    }
}
