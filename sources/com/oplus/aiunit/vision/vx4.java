package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.n92;
import com.oplus.aiunit.vision.re8;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateCaptionTask.kt */
/* loaded from: classes10.dex */
public final class vx4 implements re8.a<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f11450a;
    public final n92.a b;

    public vx4(Bitmap bitmap, n92.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "operation");
        this.f11450a = bitmap;
        this.b = aVar;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        if (this.f11450a != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final Object b(re8.c cVar) {
        return new yyl(this.b.a(this.f11450a));
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }
}
