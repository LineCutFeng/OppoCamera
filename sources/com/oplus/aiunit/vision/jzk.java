package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.RectF;
import com.oplus.gallery.foundation.opengl.transform.Polygon;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SnapCalculator.kt */
/* loaded from: classes9.dex */
public final class jzk extends Lambda implements Function0<String> {
    final /* synthetic */ PointF $centerPoint;
    final /* synthetic */ List<PointF> $intersectPointList;
    final /* synthetic */ Polygon $polygon;
    final /* synthetic */ RectF $rect;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends android.graphics.PointF> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jzk(List<? extends PointF> list, Polygon polygon, RectF rectF, PointF pointF) {
        super(0);
        this.$intersectPointList = list;
        this.$polygon = polygon;
        this.$rect = rectF;
        this.$centerPoint = pointF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateScale]: \nintersectPointList: " + this.$intersectPointList + "\npolygon: " + this.$polygon + "\nrect: " + this.$rect + "\ncenterPoint: " + this.$centerPoint;
    }
}
