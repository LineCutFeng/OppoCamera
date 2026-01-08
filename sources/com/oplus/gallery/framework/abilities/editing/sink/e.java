package com.oplus.gallery.framework.abilities.editing.sink;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.wh1;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IPreviewSink.kt */
/* loaded from: classes9.dex */
public final class e implements IAvSink {

    /* renamed from: a  reason: collision with root package name */
    public final wh1 f14133a;
    public final Function2<IAvSink.b, Integer, Unit> b;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.framework.abilities.editing.sink.IAvSink$b, ? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public e(wh1 wh1, Function2<? super IAvSink.b, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(wh1, "avResolution");
        this.f14133a = wh1;
        this.b = function2;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final String b() {
        return IAvSink.a.a(this);
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final IAvSink.AvSinkType c() {
        return IAvSink.AvSinkType.PREVIEW;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final void f(IAvSink.b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, TypedValues.AttributesType.S_FRAME);
        Function2<IAvSink.b, Integer, Unit> function2 = this.b;
        if (function2 != null) {
            function2.invoke(bVar, Integer.valueOf(i));
        }
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final wh1 g() {
        return this.f14133a;
    }

    public final String toString() {
        return "DefaultPreviewSink(presentResolution=" + this.f14133a + ')';
    }
}
