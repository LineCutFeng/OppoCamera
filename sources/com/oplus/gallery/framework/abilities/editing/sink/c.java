package com.oplus.gallery.framework.abilities.editing.sink;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.uh1;
import com.oplus.aiunit.vision.wh1;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EmptySink.kt */
/* loaded from: classes9.dex */
public final class c implements IAvSink {

    /* renamed from: a  reason: collision with root package name */
    public final wh1 f14131a;

    /* compiled from: EmptySink.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $responseCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$responseCode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onFrameReceived], Please provide the AvSink corresponding to the current config in SessionConfig !! responseCode = " + this.$responseCode;
        }
    }

    public c(wh1 wh1) {
        Intrinsics.checkNotNullParameter(wh1, "resolution");
        this.f14131a = wh1;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final String b() {
        return IAvSink.a.a(this);
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final IAvSink.AvSinkType c() {
        return IAvSink.AvSinkType.EMPTY;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final void f(IAvSink.b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, TypedValues.AttributesType.S_FRAME);
        kg8.i("DefaultEmptySink", new a(i), 2);
        uh1 uh1 = ((uh1.c) bVar.h).f10810a.get();
        if (uh1 != null) {
            uh1.l(bVar.f, bVar.f14128a, false);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.editing.sink.IAvSink
    public final wh1 g() {
        return this.f14131a;
    }

    public final String toString() {
        return "DefaultEmptySink(presentResolution=" + this.f14131a + ')';
    }
}
