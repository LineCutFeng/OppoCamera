package com.oplus.tbluniformeditor.common.opengl2.canvas;

import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.es7;
import com.oplus.aiunit.vision.gz2;
import com.oplus.aiunit.vision.lka;
import com.oplus.aiunit.vision.meb;
import com.oplus.aiunit.vision.nja;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlCanvas.kt */
/* loaded from: classes12.dex */
public abstract class GlCanvas<T extends gz2> implements lka, nja {

    /* renamed from: a  reason: collision with root package name */
    public static final a f16204a = new a();

    /* compiled from: GlCanvas.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/tbluniformeditor/common/opengl2/canvas/GlCanvas$GlCanvasException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "message", "", "(Ljava/lang/String;)V", "foundation-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes12.dex */
    public static final class GlCanvasException extends IllegalArgumentException {
        public GlCanvasException(String str) {
            super(str);
        }
    }

    /* compiled from: GlCanvas.kt */
    /* loaded from: classes12.dex */
    public static final class a extends ThreadLocal<meb<gz2, GlCanvas<?>>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final meb<gz2, GlCanvas<?>> initialValue() {
            return new meb<>(4, a.INSTANCE);
        }
    }

    /* compiled from: GlCanvas.kt */
    /* loaded from: classes12.dex */
    public static final class b {
        public static GlCanvas a(es7 es7) {
            Intrinsics.checkNotNullParameter(es7, "key");
            meb<gz2, GlCanvas<?>> meb = GlCanvas.f16204a.get();
            Intrinsics.checkNotNull(meb);
            GlCanvas<?> a2 = meb.a(es7);
            Intrinsics.checkNotNull(a2);
            return a2;
        }
    }

    @Override // com.oplus.aiunit.vision.lka
    public final void a() {
        meb<gz2, GlCanvas<?>> meb = f16204a.get();
        Intrinsics.checkNotNull(meb);
        meb.b(((ds7) this).b, this);
    }

    @Override // com.oplus.aiunit.vision.nja
    public void recycle() {
    }
}
