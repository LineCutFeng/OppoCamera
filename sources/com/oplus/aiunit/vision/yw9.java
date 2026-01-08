package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.view.Surface;
import com.oplus.aiunit.vision.ghe;
import com.oplus.compat.utils.util.UnSupportedApiVersionException;
import com.oplus.media.OplusHeifConverter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeifDecodeFrameWrapper.kt */
/* loaded from: classes6.dex */
public final class yw9 extends xba {

    /* renamed from: a  reason: collision with root package name */
    public final ghe.a f12745a;

    public yw9(OplusHeifConverter.HeifDecodedFrame heifDecodedFrame) {
        Intrinsics.checkNotNullParameter(heifDecodedFrame, "decodeFrame");
        this.f12745a = new ghe.a(heifDecodedFrame);
    }

    @Override // com.oplus.aiunit.vision.xba
    public final long a() {
        return this.f12745a.d;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final ColorSpace b() {
        return this.f12745a.e;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final int c() {
        return this.f12745a.c;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final int d() {
        return this.f12745a.b;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final byte[] e() {
        return this.f12745a.f4587a;
    }

    @Override // com.oplus.aiunit.vision.xba
    public final boolean f() {
        ghe.a aVar = this.f12745a;
        aVar.getClass();
        try {
            OplusHeifConverter.HeifDecodedFrame heifDecodedFrame = aVar.f;
            if (heifDecodedFrame != null) {
                Object invoke = ghe.b.invoke(heifDecodedFrame, new Object[0]);
                if (invoke != null) {
                    return ((Boolean) invoke).booleanValue();
                }
                return false;
            }
            ghe.b.invoke(ghe.a.a(aVar.f4587a, aVar.b, aVar.c, aVar.d), new Object[0]);
            return false;
        } catch (Throwable th) {
            throw new UnSupportedApiVersionException(th);
        }
    }

    @Override // com.oplus.aiunit.vision.xba
    public final void g() {
        ghe.a aVar = this.f12745a;
        aVar.getClass();
        try {
            OplusHeifConverter.HeifDecodedFrame heifDecodedFrame = aVar.f;
            if (heifDecodedFrame != null) {
                ghe.c.invoke(heifDecodedFrame, new Object[0]);
                return;
            }
            ghe.c.invoke(ghe.a.a(aVar.f4587a, aVar.b, aVar.c, aVar.d), new Object[0]);
        } catch (Throwable th) {
            throw new UnSupportedApiVersionException(th);
        }
    }

    @Override // com.oplus.aiunit.vision.xba
    public final void h(Surface surface, boolean z, ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        ghe.a aVar = this.f12745a;
        OplusHeifConverter.HeifDecodedFrame heifDecodedFrame = aVar.f;
        if (heifDecodedFrame != null) {
            try {
                Object invoke = ghe.f4586a.invoke(heifDecodedFrame, surface, Boolean.valueOf(z));
                if (invoke != null) {
                    ((Boolean) invoke).booleanValue();
                }
            } finally {
                UnSupportedApiVersionException unSupportedApiVersionException = new UnSupportedApiVersionException(th);
            }
        } else {
            try {
                Object invoke2 = ghe.f4586a.invoke(ghe.a.a(aVar.f4587a, aVar.b, aVar.c, aVar.d), surface, Boolean.valueOf(z));
                if (invoke2 != null) {
                    ((Boolean) invoke2).booleanValue();
                }
            } catch (Exception th) {
                throw new UnSupportedApiVersionException(th);
            }
        }
    }
}
