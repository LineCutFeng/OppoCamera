package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.model.layer.a;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: ShapeLayer.java */
/* loaded from: classes.dex */
public final class r5k extends a {
    public final ns4 y;

    public r5k(g1c g1c, Layer layer) {
        super(g1c, layer);
        ns4 ns4 = new ns4(g1c, this, new l5k("__container", layer.f467a, false));
        this.y = ns4;
        ns4.e(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.nw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        this.y.a(rectF, this.l, z);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void j(@NonNull Canvas canvas, Matrix matrix, int i) {
        this.y.c(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void n(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
        this.y.f(xeb, i, arrayList, xeb2);
    }
}
