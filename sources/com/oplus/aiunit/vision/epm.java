package com.oplus.aiunit.vision;

/* compiled from: TransformAction.kt */
/* loaded from: classes9.dex */
public final class epm implements r5a {

    /* renamed from: a  reason: collision with root package name */
    public final float f3796a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final boolean h;
    public final boolean i;
    public final float j;
    public final float k;

    /* compiled from: TransformAction.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public float f3797a = 0.5f;
        public float b = 0.5f;
        public float c = 1.0f;
        public float d;
        public float e;
        public float f;
        public float g;
        public boolean h;
        public boolean i;
        public float j;
        public float k;
    }

    public epm(a aVar) {
        this.f3796a = aVar.f3797a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformAction(");
        sb.append(super.toString());
        sb.append(", anchorX=");
        sb.append(this.f3796a);
        sb.append(", anchorY=");
        sb.append(this.b);
        sb.append(", scaleFactor=");
        sb.append(this.c);
        sb.append(", translateRateX=");
        sb.append(this.d);
        sb.append(", translateRateY=");
        sb.append(this.e);
        sb.append(", fromAngle=");
        sb.append(this.f);
        sb.append(", toAngle=");
        sb.append(this.g);
        sb.append(", enableGestureX=");
        sb.append(this.h);
        sb.append(", enableGestureY=");
        sb.append(this.i);
        sb.append(", gestureX=");
        sb.append(this.j);
        sb.append(", gestureY=");
        return tue.b(sb, this.k, ')');
    }
}
