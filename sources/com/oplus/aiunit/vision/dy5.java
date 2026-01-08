package com.oplus.aiunit.vision;

import android.graphics.Color;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;

/* compiled from: DropShadowKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class dy5 implements pq1.a {

    /* renamed from: a  reason: collision with root package name */
    public final pq1.a f3472a;
    public final gk4 b;
    public final d38 c;
    public final d38 d;
    public final d38 e;
    public final d38 f;
    public boolean g = true;

    /* compiled from: DropShadowKeyframeAnimation.java */
    /* loaded from: classes7.dex */
    public class a extends a07<Float> {
        public final /* synthetic */ a07 c;

        public a(a07 a07) {
            this.c = a07;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.uz6] */
        @Override // com.oplus.aiunit.vision.a07
        @Nullable
        public final Float a(uz6<Float> uz6) {
            Float f = (Float) this.c.a(uz6);
            if (f == null) {
                return null;
            }
            return Float.valueOf(f.floatValue() * 2.55f);
        }
    }

    public dy5(pq1.a aVar, com.oplus.anim.model.layer.a aVar2, by5 by5) {
        this.f3472a = aVar;
        pq1<Integer, Integer> a2 = by5.f2582a.a();
        this.b = (gk4) a2;
        a2.a(this);
        aVar2.b(a2);
        pq1<Float, Float> a3 = by5.b.a();
        this.c = (d38) a3;
        a3.a(this);
        aVar2.b(a3);
        pq1<Float, Float> a4 = by5.c.a();
        this.d = (d38) a4;
        a4.a(this);
        aVar2.b(a4);
        pq1<Float, Float> a5 = by5.d.a();
        this.e = (d38) a5;
        a5.a(this);
        aVar2.b(a5);
        pq1<Float, Float> a6 = by5.e.a();
        this.f = (d38) a6;
        a6.a(this);
        aVar2.b(a6);
    }

    public final void a(lgb lgb) {
        if (this.g) {
            this.g = false;
            double floatValue = ((double) this.d.f().floatValue()) * 0.017453292519943295d;
            float floatValue2 = this.e.f().floatValue();
            float sin = ((float) Math.sin(floatValue)) * floatValue2;
            float cos = ((float) Math.cos(floatValue + 3.141592653589793d)) * floatValue2;
            int intValue = this.b.f().intValue();
            lgb.setShadowLayer(this.f.f().floatValue(), sin, cos, Color.argb(Math.round(this.c.f().floatValue()), Color.red(intValue), Color.green(intValue), Color.blue(intValue)));
        }
    }

    public final void b(@Nullable a07<Float> a07) {
        d38 d38 = this.c;
        if (a07 == null) {
            d38.k(null);
        } else {
            d38.k(new a(a07));
        }
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.g = true;
        this.f3472a.d();
    }
}
