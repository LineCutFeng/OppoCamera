package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDrawable.kt */
/* loaded from: classes10.dex */
public final class qv5 {
    public final Rect b;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f9183a = LazyKt.lazy(a.INSTANCE);
    public final RectF c = new RectF();
    public final Matrix d = new Matrix();

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Paint> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            return new Paint(1);
        }
    }

    public qv5(int i) {
        this.b = new Rect(0, 0, i, i);
    }

    public final Paint a() {
        return (Paint) this.f9183a.getValue();
    }
}
