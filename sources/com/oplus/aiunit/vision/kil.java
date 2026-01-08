package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.supertext.ostatic.R$dimen;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextGuide.kt */
@SourceDebugExtension({"SMAP\nSuperTextGuide.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextGuide.kt\ncom/oplus/supertext/core/view/supertext/SuperTextGuide\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,356:1\n1#2:357\n*E\n"})
/* loaded from: classes5.dex */
public final class kil {

    /* renamed from: a  reason: collision with root package name */
    public final thl f6337a;
    public final View b;
    public final c c;
    public final b d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Path i = new Path();
    public boolean j;
    public a k;

    /* compiled from: SuperTextGuide.kt */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public ValueAnimator f6338a;
        public ValueAnimator b;

        public a(PointF pointF) {
            Intrinsics.checkNotNullParameter(pointF, "centerPoint");
        }

        public final void a(ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(valueAnimator, "animator");
            if (this.f6338a == null) {
                this.f6338a = valueAnimator;
                this.b = valueAnimator;
                return;
            }
            ValueAnimator valueAnimator2 = this.b;
            if (valueAnimator2 != null) {
                valueAnimator2.addListener(new hil(valueAnimator));
            }
            this.b = valueAnimator;
        }
    }

    /* compiled from: SuperTextGuide.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        public int e;
        public float g;
        public int h;
        public float i;
        public int j;
        public int k;
        public final RectF l;
        public final RectF m;

        /* renamed from: a  reason: collision with root package name */
        public final PointF f6339a = new PointF();
        public final PointF b = new PointF();
        public final PointF c = new PointF();
        public final PointF d = new PointF();
        public final PointF f = new PointF();

        public b(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "resource");
            this.e = cVar.f6340a;
            this.g = cVar.d;
            float f = (float) cVar.b;
            this.l = new RectF(0.0f, 0.0f, f, f);
            this.m = new RectF(0.0f, 0.0f, f, f);
        }
    }

    /* compiled from: SuperTextGuide.kt */
    /* loaded from: classes5.dex */
    public static final class c {
        public final int b;
        public final float d;
        public final float e;
        public final float g;

        /* renamed from: a  reason: collision with root package name */
        public final int f6340a = 77;
        public final int c = 255;
        public final int f = 255;
        public final int h = 51;
        public final int i = 4680959;

        public c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            float f = (float) 2;
            this.g = context.getResources().getDimension(R$dimen.dp_60) / f;
            this.d = context.getResources().getDimension(R$dimen.dp_50) / f;
            this.e = context.getResources().getDimension(R$dimen.dp_40) / f;
            this.b = (int) context.getResources().getDimension(R$dimen.dp_16);
        }
    }

    public kil(xil xil, View view) {
        Intrinsics.checkNotNullParameter(xil, "mModel");
        Intrinsics.checkNotNullParameter(view, "mView");
        this.f6337a = xil;
        this.b = view;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c cVar = new c(context);
        this.c = cVar;
        this.d = new b(cVar);
        Paint paint = new Paint(5);
        int i = cVar.i;
        paint.setColor(i);
        this.e = paint;
        Paint paint2 = new Paint(5);
        paint2.setColor(i);
        this.f = paint2;
        Paint paint3 = new Paint(5);
        paint3.setColor(i);
        paint3.setStyle(Paint.Style.FILL);
        this.g = paint3;
        Paint paint4 = new Paint(5);
        paint4.setStyle(Paint.Style.FILL);
        this.h = paint4;
    }

    public final void a(boolean z) {
        ViewParent parent = this.b.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.setClipToPadding(!z);
            viewGroup.setClipChildren(!z);
        }
    }
}
