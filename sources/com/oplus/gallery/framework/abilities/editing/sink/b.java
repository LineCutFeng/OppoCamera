package com.oplus.gallery.framework.abilities.editing.sink;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.wh1;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IBitmapSink.kt */
/* loaded from: classes9.dex */
public final class b implements f {

    /* renamed from: a  reason: collision with root package name */
    public final int f14130a;
    public final int b;
    public final int c;
    public final Function2<Bitmap, rba, Unit> d;

    public b() {
        throw null;
    }

    public b(int i, int i2, Function2 function2) {
        Intrinsics.checkNotNullParameter(function2, "onBitmapReceive");
        this.f14130a = i;
        this.b = i2;
        this.c = 8;
        this.d = function2;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.f
    public final boolean a() {
        return true;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final String b() {
        return IAvSink.a.a(this);
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final IAvSink.AvSinkType c() {
        return IAvSink.AvSinkType.BITMAP;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.f
    public final void e(Bitmap bitmap, int i, int i2, int i3, up9 up9) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.d.invoke(bitmap, up9);
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final void f(IAvSink.b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, TypedValues.AttributesType.S_FRAME);
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final wh1 g() {
        return new wh1(this.f14130a, this.b, this.c);
    }
}
