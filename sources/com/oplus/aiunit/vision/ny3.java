package com.oplus.aiunit.vision;

import android.graphics.PointF;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CoordinateMappingManager.kt */
/* loaded from: classes8.dex */
public final class ny3 extends b16 implements ku4 {
    public final String b = "coordinateMapping";
    public final q38 c = new q38();
    public final g38 d = new g38();

    /* compiled from: CoordinateMappingManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<g38, Boolean> {
        final /* synthetic */ PointF $point;
        final /* synthetic */ ny3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ny3 ny3, PointF pointF) {
            super(1);
            this.this$0 = ny3;
            this.$point = pointF;
        }

        public final Boolean invoke(g38 g38) {
            Intrinsics.checkNotNullParameter(g38, "$this$withLayoutToPresentation");
            ny3.V0(this.this$0, g38, this.$point);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ny3(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "context");
    }

    public static final void V0(ny3 ny3, g38 g38, PointF pointF) {
        q38 q38 = ny3.c;
        q38.n(pointF.x, pointF.y, 0.0f, 1.0f);
        g38.t0(g38, q38);
        float[] fArr = q38.f8797a;
        pointF.set(fArr[0], fArr[1]);
        q38.n(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.oplus.aiunit.vision.ku4
    public final boolean K(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "point");
        a aVar = new a(this, pointF);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.f2177a.a().a(new py3(this, true, booleanRef, aVar));
        return booleanRef.element;
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.ku4
    public final boolean n(int i, PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "point");
        my3 my3 = new my3(this, pointF);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.f2177a.a().a(new oy3(i, this, false, booleanRef, my3));
        return booleanRef.element;
    }
}
