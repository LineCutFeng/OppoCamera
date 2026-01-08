package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.util.Size;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.izl;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GpuFrameManager.kt */
/* loaded from: classes9.dex */
public final class k89 {

    /* renamed from: a  reason: collision with root package name */
    public final izl f6216a;
    public final ArrayList b = new ArrayList();

    /* compiled from: GpuFrameManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFrame.ColorFormat $colorFormat;
        final /* synthetic */ Size $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Size size, BaseFrame.ColorFormat colorFormat) {
            super(0);
            this.$size = size;
            this.$colorFormat = colorFormat;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[allocateGpuFrame] data is inValid, width = " + this.$size.getWidth() + " Height = " + this.$size.getHeight() + " colorFormat = " + this.$colorFormat;
        }
    }

    public k89() {
        izl izl = new izl(new z58(0));
        Intrinsics.checkNotNullParameter(izl, "texturePool");
        this.f6216a = izl;
    }

    /* JADX INFO: finally extract failed */
    public final d a(Size size, BaseFrame.ColorFormat colorFormat, float f) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(colorFormat, "colorFormat");
        izl.l lVar = null;
        if (size.getWidth() <= 0 || size.getHeight() <= 0 || colorFormat == BaseFrame.ColorFormat.None) {
            f96.b(kg8.f6299a, "GpuFrameManager", new a(size, colorFormat));
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        izl izl = this.f6216a;
        izl.getClass();
        Intrinsics.checkNotNullParameter(colorFormat, "colorFormat");
        ReentrantLock reentrantLock = izl.b;
        reentrantLock.lock();
        try {
            Queue queue = (Queue) izl.e.get(new Pair(new Size(width, height), colorFormat));
            if (queue != null) {
                lVar = (izl.l) queue.poll();
            }
            boolean z = false;
            if (lVar == null) {
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                int i = iArr[0];
                izl.c();
                izl.g += (long) izl.a(width, height, colorFormat);
                long currentTimeMillis = System.currentTimeMillis();
                EGLDisplay eGLDisplay = (EGLDisplay) izl.d.getValue();
                Intrinsics.checkNotNullExpressionValue(eGLDisplay, "<get-display>(...)");
                z = true;
                lVar = new izl.l(i, width, height, colorFormat, currentTimeMillis, eGLDisplay);
            }
            GLES20.glBindTexture(3553, lVar.f5698a);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            izl.c();
            if (z) {
                izl.f(lVar);
            }
            izl.f.add(lVar);
            izl.g("[acquireTexture]");
            izl.e();
            Pair pair = new Pair(Integer.valueOf(lVar.f5698a), lVar.h);
            reentrantLock.unlock();
            GLES20.glBindTexture(3553, ((Number) pair.getFirst()).intValue());
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            d dVar = new d(this, ((Number) pair.getFirst()).intValue(), size, colorFormat, d.r);
            dVar.o = f;
            dVar.k = (HardwareBuffer) pair.getSecond();
            this.b.add(dVar);
            return dVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
