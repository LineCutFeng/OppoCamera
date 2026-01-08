package com.oplus.gallery.foundation.opengl2.canvas;

import com.oplus.aiunit.vision.hz2;
import com.oplus.aiunit.vision.mka;
import com.oplus.aiunit.vision.neb;
import com.oplus.aiunit.vision.oja;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlCanvas.kt */
/* loaded from: classes9.dex */
public abstract class GlCanvas<T extends hz2> implements mka, oja {

    /* renamed from: a  reason: collision with root package name */
    public static final a f13983a = new a();

    /* compiled from: GlCanvas.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/opengl2/canvas/GlCanvas$GlCanvasException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "message", "", "(Ljava/lang/String;)V", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class GlCanvasException extends IllegalArgumentException {
        public GlCanvasException(String str) {
            super(str);
        }
    }

    /* compiled from: GlCanvas.kt */
    /* loaded from: classes9.dex */
    public static final class a extends ThreadLocal<neb<hz2, GlCanvas<?>>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final neb<hz2, GlCanvas<?>> initialValue() {
            return new neb<>(4, a.INSTANCE);
        }
    }

    /* compiled from: GlCanvas.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        public static GlCanvas a(hz2 hz2) {
            Intrinsics.checkNotNullParameter(hz2, "key");
            neb<hz2, GlCanvas<?>> neb = GlCanvas.f13983a.get();
            Intrinsics.checkNotNull(neb);
            return neb.b(hz2);
        }
    }

    @Override // com.oplus.aiunit.vision.mka
    public final void a() {
        neb<hz2, GlCanvas<?>> neb = f13983a.get();
        Intrinsics.checkNotNull(neb);
        neb.c(b(), this);
    }

    public abstract T b();

    @Override // com.oplus.aiunit.vision.oja
    public void recycle() {
    }
}
