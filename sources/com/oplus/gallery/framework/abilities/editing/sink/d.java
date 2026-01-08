package com.oplus.gallery.framework.abilities.editing.sink;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.wh1;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IOutputSink.kt */
/* loaded from: classes9.dex */
public final class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final wh1 f14132a;
    public final String b;
    public final Function3<Bitmap, rba, Integer, Unit> c;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function3<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rba, ? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public d(wh1 wh1, String str, Function3<? super Bitmap, ? super rba, ? super Integer, Unit> function3) {
        Intrinsics.checkNotNullParameter(wh1, "avResolution");
        Intrinsics.checkNotNullParameter(str, "outputSinkName");
        Intrinsics.checkNotNullParameter(function3, "onReceived");
        this.f14132a = wh1;
        this.b = str;
        this.c = function3;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final String b() {
        return IAvSink.a.a(this);
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final IAvSink.AvSinkType c() {
        return IAvSink.AvSinkType.OUTPUT;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.g
    public final void d(Bitmap bitmap, up9 up9, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.c.invoke(bitmap, up9, Integer.valueOf(i));
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final void f(IAvSink.b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, TypedValues.AttributesType.S_FRAME);
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final wh1 g() {
        return this.f14132a;
    }

    public final String toString() {
        return "DefaultOutputSink(outputSinkName = " + this.b + ", presentResolution=" + this.f14132a + ')';
    }
}
