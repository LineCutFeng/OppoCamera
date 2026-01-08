package com.oplus.gallery.framework.abilities.editing.sink;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.wh1;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IBitmapSink.kt */
/* loaded from: classes9.dex */
public final class a implements f {

    /* renamed from: a  reason: collision with root package name */
    public final int f14129a;
    public final int b;
    public final int c;
    public final Function4<Bitmap, Integer, Integer, Integer, Unit> d;

    public a() {
        throw null;
    }

    public a(int i, int i2, Function4 function4) {
        Intrinsics.checkNotNullParameter(function4, "onBitmapReceive");
        this.f14129a = i;
        this.b = i2;
        this.c = 8;
        this.d = function4;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.f
    public final boolean a() {
        return false;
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
        this.d.invoke(bitmap, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final void f(IAvSink.b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, TypedValues.AttributesType.S_FRAME);
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final wh1 g() {
        return new wh1(this.f14129a, this.b, this.c);
    }

    public final String toString() {
        return "DefaultBitmapSink(presentResolution=" + g() + ')';
    }
}
