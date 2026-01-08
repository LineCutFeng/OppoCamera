package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.view.Surface;
import com.oplus.media.OplusHeifConverter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeifDecodeFrameWrapper.kt */
/* loaded from: classes6.dex */
public final class zw9 extends xba {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13166a;

    /* compiled from: HeifDecodeFrameWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<xba> {
        final /* synthetic */ OplusHeifConverter.HeifDecodedFrame $decodeFrame;
        final /* synthetic */ zw9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zw9 zw9, OplusHeifConverter.HeifDecodedFrame heifDecodedFrame) {
            super(0);
            this.this$0 = zw9;
            this.$decodeFrame = heifDecodedFrame;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xba invoke() {
            Object obj;
            Object obj2;
            OplusHeifConverter.HeifDecodedFrame heifDecodedFrame = this.$decodeFrame;
            try {
                Result.Companion companion = Result.Companion;
                if (gbn.f(-1, -1)) {
                    obj2 = new xw9(heifDecodedFrame);
                } else {
                    obj2 = new yw9(heifDecodedFrame);
                }
                obj = Result.m99constructorimpl(obj2);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                q8j.f("HeifDecodeFrameWrapper", "innerDecodeFrame, e:", r0);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            return (xba) obj;
        }
    }

    public zw9(OplusHeifConverter.HeifDecodedFrame heifDecodedFrame) {
        Intrinsics.checkNotNullParameter(heifDecodedFrame, "decodeFrame");
        this.f13166a = LazyKt.lazy(new a(this, heifDecodedFrame));
    }

    @Override // com.oplus.aiunit.vision.xba
    public final long a() {
        Long l;
        long j;
        try {
            Result.Companion companion = Result.Companion;
            xba i = i();
            if (i != null) {
                j = i.a();
            } else {
                j = 0;
            }
            l = Result.m99constructorimpl(Long.valueOf(j));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            l = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(l);
        if (r2 != null) {
            q8j.f("HeifDecodeFrameWrapper", "bufferId, e:", r2);
        }
        if (Result.m105isFailureimpl(l)) {
            l = 0L;
        }
        return ((Number) l).longValue();
    }

    @Override // com.oplus.aiunit.vision.xba
    public final ColorSpace b() {
        Object obj;
        ColorSpace colorSpace;
        ColorSpace colorSpace2 = null;
        try {
            Result.Companion companion = Result.Companion;
            xba i = i();
            if (i != null) {
                colorSpace = i.b();
            } else {
                colorSpace = null;
            }
            obj = Result.m99constructorimpl(colorSpace);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            q8j.f("HeifDecodeFrameWrapper", "get colorSpace, e:", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            colorSpace2 = obj;
        }
        return colorSpace2;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final int c() {
        Integer num;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            xba i2 = i();
            if (i2 != null) {
                i = i2.c();
            } else {
                i = 0;
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            q8j.f("HeifDecodeFrameWrapper", "frameHeight, e:", r1);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        return ((Number) num).intValue();
    }

    @Override // com.oplus.aiunit.vision.xba
    public final int d() {
        Integer num;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            xba i2 = i();
            if (i2 != null) {
                i = i2.d();
            } else {
                i = 0;
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            q8j.f("HeifDecodeFrameWrapper", "frameWidth, e:", r1);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        return ((Number) num).intValue();
    }

    @Override // com.oplus.aiunit.vision.xba
    public final byte[] e() {
        Object obj;
        byte[] bArr;
        byte[] bArr2 = null;
        try {
            Result.Companion companion = Result.Companion;
            xba i = i();
            if (i != null) {
                bArr = i.e();
            } else {
                bArr = null;
            }
            obj = Result.m99constructorimpl(bArr);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            q8j.f("HeifDecodeFrameWrapper", "yuvData, e:", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bArr2 = obj;
        }
        return bArr2;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final boolean f() {
        Boolean bool;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            xba i = i();
            if (i != null) {
                z = i.f();
            } else {
                z = false;
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(bool);
        if (r0 != null) {
            q8j.f("HeifDecodeFrameWrapper", "isRecycled, e:", r0);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.xba
    public final void g() {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            xba i = i();
            if (i != null) {
                i.g();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("HeifDecodeFrameWrapper", "recycle, e:", r2);
        }
    }

    @Override // com.oplus.aiunit.vision.xba
    public final void h(Surface surface, boolean z, ColorSpace colorSpace) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(surface, "surface");
        try {
            Result.Companion companion = Result.Companion;
            xba i = i();
            if (i != null) {
                i.h(surface, z, colorSpace);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            q8j.f("HeifDecodeFrameWrapper", "render, e:", r1);
        }
    }

    public final xba i() {
        return (xba) this.f13166a.getValue();
    }
}
