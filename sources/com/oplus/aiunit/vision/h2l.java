package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;
import com.oplus.aiunit.vision.y35;

/* compiled from: SourceGenerator.java */
/* loaded from: classes5.dex */
public final class h2l implements x35.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w2d.a f4895a;
    public final /* synthetic */ i2l b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public h2l(i2l i2l, w2d.a aVar) {
        this.b = i2l;
        this.f4895a = aVar;
    }

    @Override // com.oplus.aiunit.vision.x35.a
    public final void c(@Nullable Object obj) {
        boolean z;
        i2l i2l = this.b;
        w2d.a<?> aVar = this.f4895a;
        w2d.a<?> aVar2 = i2l.f;
        if (aVar2 == null || aVar2 != aVar) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i2l i2l2 = this.b;
            w2d.a aVar3 = this.f4895a;
            cl5 cl5 = i2l2.f5327a.p;
            if (obj == null || !cl5.c(aVar3.c.getDataSource())) {
                y35.a aVar4 = i2l2.b;
                heb heb = aVar3.f11534a;
                x35<Data> x35 = aVar3.c;
                aVar4.d(heb, obj, x35, x35.getDataSource(), i2l2.g);
                return;
            }
            i2l2.e = obj;
            i2l2.b.e();
        }
    }

    @Override // com.oplus.aiunit.vision.x35.a
    public final void d(@NonNull Exception exc) {
        boolean z;
        i2l i2l = this.b;
        w2d.a<?> aVar = this.f4895a;
        w2d.a<?> aVar2 = i2l.f;
        if (aVar2 == null || aVar2 != aVar) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i2l i2l2 = this.b;
            w2d.a aVar3 = this.f4895a;
            y35.a aVar4 = i2l2.b;
            heb heb = i2l2.g;
            x35<Data> x35 = aVar3.c;
            aVar4.a(heb, exc, x35, x35.getDataSource());
        }
    }
}
