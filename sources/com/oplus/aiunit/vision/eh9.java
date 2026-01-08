package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.aiunit.vision.ch9;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GxBufferWorkerImpl.kt */
/* loaded from: classes8.dex */
public final class eh9 implements dh9 {

    /* renamed from: a  reason: collision with root package name */
    public final fh9 f3685a;

    /* compiled from: GxBufferWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public final class a extends bh9 implements ch9 {
        public final ch9.a d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ch9.a aVar, int i) {
            super(i);
            Intrinsics.checkNotNullParameter(aVar, "type");
            this.d = aVar;
        }

        @Override // com.oplus.aiunit.vision.ch9
        public final ch9.a getType() {
            return this.d;
        }

        public final String toString() {
            int u = u();
            return "GxBufferImpl(handle=" + u + ", type=" + this.d + ")";
        }
    }

    public eh9(fh9 fh9) {
        Intrinsics.checkNotNullParameter(fh9, "gxDispensers");
        this.f3685a = fh9;
    }

    @Override // com.oplus.aiunit.vision.dh9
    public final ch9 c(ch9.a aVar, Buffer buffer) {
        int i;
        Intrinsics.checkNotNullParameter(aVar, "type");
        Intrinsics.checkNotNullParameter(buffer, "data");
        int intValue = ((Number) this.f3685a.getBuffer().b()).intValue();
        int remaining = buffer.remaining();
        if (!(buffer instanceof DoubleBuffer)) {
            if (!(buffer instanceof FloatBuffer)) {
                if (!(buffer instanceof LongBuffer)) {
                    if (!(buffer instanceof IntBuffer)) {
                        if ((buffer instanceof ShortBuffer) || (buffer instanceof CharBuffer)) {
                            i = 2;
                        } else if (buffer instanceof ByteBuffer) {
                            i = 1;
                        } else {
                            throw new IllegalArgumentException(if3.a("Unsupported buffer type: ", buffer.getClass().getSimpleName(), " by GLBufferWorker"));
                        }
                        int i2 = remaining * i;
                        GLES20.glBindBuffer(aVar.f2795a, intValue);
                        int i3 = aVar.f2795a;
                        GLES20.glBufferData(i3, i2, buffer, 35044);
                        GLES20.glBindBuffer(i3, 0);
                        return new a(aVar, intValue);
                    }
                }
            }
            i = 4;
            int i2 = remaining * i;
            GLES20.glBindBuffer(aVar.f2795a, intValue);
            int i3 = aVar.f2795a;
            GLES20.glBufferData(i3, i2, buffer, 35044);
            GLES20.glBindBuffer(i3, 0);
            return new a(aVar, intValue);
        }
        i = 8;
        int i2 = remaining * i;
        GLES20.glBindBuffer(aVar.f2795a, intValue);
        int i3 = aVar.f2795a;
        GLES20.glBufferData(i3, i2, buffer, 35044);
        GLES20.glBindBuffer(i3, 0);
        return new a(aVar, intValue);
    }

    @Override // com.oplus.aiunit.vision.dh9
    public final void w(ch9 ch9) {
        a aVar;
        Intrinsics.checkNotNullParameter(ch9, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        if (ch9 instanceof a) {
            aVar = (a) ch9;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            int z = aVar.z();
            if (z != 0) {
                this.f3685a.getBuffer().e(Integer.valueOf(z));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Buffer(" + ch9 + ") not controlled by GLBufferWorker, Check coding");
    }
}
