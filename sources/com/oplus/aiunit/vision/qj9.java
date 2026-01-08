package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.aiunit.vision.jfi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxRboWorkerImpl.kt */
@SourceDebugExtension({"SMAP\nGxRboWorkerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxRboWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxRboWorkerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
/* loaded from: classes8.dex */
public final class qj9 implements pj9 {

    /* renamed from: a  reason: collision with root package name */
    public final fh9 f9022a;

    /* compiled from: GxRboWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends bh9 implements jfi {
        public final int d;
        public final int e;
        public final jfi.a f;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, jfi.a aVar, int i3) {
            super(i3);
            Intrinsics.checkNotNullParameter(aVar, "format");
            this.d = i;
            this.e = i2;
            this.f = aVar;
        }

        @Override // com.oplus.aiunit.vision.jfi
        public final jfi.a getFormat() {
            return this.f;
        }

        public final String toString() {
            StringBuilder a2 = be8.a("RboImpl(handle=", u(), ", width=");
            a2.append(this.d);
            a2.append(", height=");
            a2.append(this.e);
            a2.append(", format=");
            a2.append(this.f);
            a2.append(")");
            return a2.toString();
        }
    }

    /* compiled from: GxRboWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $error;
        final /* synthetic */ a $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, int i) {
            super(0);
            this.$this_apply = aVar;
            this.$error = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a aVar = this.$this_apply;
            int i = this.$error;
            return "[createRbo] Failed to create " + aVar + ", gxError=" + i;
        }
    }

    public qj9(fh9 fh9) {
        Intrinsics.checkNotNullParameter(fh9, "gxDispensers");
        this.f9022a = fh9;
    }

    @Override // com.oplus.aiunit.vision.pj9
    public final void y(jfi jfi) {
        jfi.b bVar;
        Intrinsics.checkNotNullParameter(jfi, "rbo");
        a aVar = null;
        if (jfi instanceof jfi.b) {
            bVar = (jfi.b) jfi;
        } else {
            bVar = null;
        }
        if (bVar == null) {
            if (jfi instanceof a) {
                aVar = (a) jfi;
            }
            if (aVar != null) {
                int z = aVar.z();
                if (z != 0) {
                    this.f9022a.n().e(Integer.valueOf(z));
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Rbo(" + jfi + ") not controlled by GxRboWorker, Check coding");
        }
    }

    @Override // com.oplus.aiunit.vision.pj9
    public final jfi z(int i, int i2, jfi.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "format");
        GLES20.glGetError();
        fh9 fh9 = this.f9022a;
        int intValue = ((Number) fh9.n().b()).intValue();
        GLES20.glBindRenderbuffer(36161, intValue);
        GLES20.glRenderbufferStorage(36161, aVar.f5877a, i, i2);
        GLES20.glBindRenderbuffer(36161, 0);
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return new a(i, i2, aVar, intValue);
        }
        fh9.n().e(Integer.valueOf(intValue));
        a aVar2 = new a(i, i2, aVar, 0);
        cj.d("GxRboWorkerImpl", null, new b(aVar2, glGetError), 2);
        return aVar2;
    }
}
