package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.b3b;
import com.oplus.aiunit.vision.o4k;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxProgramWorkerImpl.kt */
/* loaded from: classes8.dex */
public final class mj9 implements lj9 {

    /* renamed from: a  reason: collision with root package name */
    public final fh9 f7203a;
    public final Lazy b = LazyKt.lazy(new b(this));

    /* compiled from: GxProgramWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public final class a extends bh9 implements z5i {
        public final String toString() {
            return onb.a("ProgramImpl(handle=", u(), ")");
        }
    }

    /* compiled from: GxProgramWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ mj9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mj9 mj9) {
            super(0);
            this.this$0 = mj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(0);
        }
    }

    public mj9(fh9 fh9) {
        Intrinsics.checkNotNullParameter(fh9, "gxDispensers");
        this.f7203a = fh9;
    }

    @Override // com.oplus.aiunit.vision.lj9
    public final void a(z5i z5i) {
        a aVar;
        Intrinsics.checkNotNullParameter(z5i, "program");
        if (z5i instanceof a) {
            aVar = (a) z5i;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            int z = aVar.z();
            if (z != 0) {
                this.f7203a.o().e(Integer.valueOf(z));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("GLProgram(" + z5i + ") not controlled by GLProgramWorker, Check coding");
    }

    public final int b(o4k.a aVar, String str, vk4 vk4) {
        fh9 fh9 = this.f7203a;
        int intValue = fh9.m().a(Integer.valueOf(aVar.f7888a)).intValue();
        GLES20.glShaderSource(intValue, str);
        GLES20.glCompileShader(intValue);
        LinkedList<b3b> linkedList = b3b.b;
        boolean z = true;
        if (b3b.a.a(0, new nj9(intValue)) != 1) {
            z = false;
        }
        String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(intValue);
        Intrinsics.checkNotNull(glGetShaderInfoLog);
        Intrinsics.checkNotNullParameter(glGetShaderInfoLog, RequestData.TYPE_LOG);
        if (!z) {
            cj.d("RenderPass", null, new qri(glGetShaderInfoLog), 2);
        }
        if (z) {
            return intValue;
        }
        fh9.m().e(Integer.valueOf(intValue));
        return 0;
    }

    public final void c(int i) {
        if (i != 0) {
            this.f7203a.m().e(Integer.valueOf(i));
        }
    }

    @Override // com.oplus.aiunit.vision.lj9
    public final z5i m(String str, String str2, vk4 vk4) {
        z5i z5i;
        Intrinsics.checkNotNullParameter(str, "vertShaderSource");
        Intrinsics.checkNotNullParameter(str2, "fragShaderSource");
        Intrinsics.checkNotNullParameter(vk4, "buildResult");
        int b2 = b(o4k.a.b.b, str, vk4);
        int b3 = b(o4k.a.C0363a.b, str2, vk4);
        Lazy lazy = this.b;
        if (b2 == 0 || b3 == 0) {
            c(b2);
            c(b3);
            return (z5i) lazy.getValue();
        }
        fh9 fh9 = this.f7203a;
        int intValue = ((Number) fh9.o().b()).intValue();
        GLES20.glAttachShader(intValue, b2);
        GLES20.glAttachShader(intValue, b3);
        GLES20.glLinkProgram(intValue);
        GLES20.glDetachShader(intValue, b2);
        GLES20.glDetachShader(intValue, b3);
        LinkedList<b3b> linkedList = b3b.b;
        boolean z = false;
        if (b3b.a.a(0, new oj9(intValue)) == 1) {
            z = true;
        }
        String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(intValue);
        Intrinsics.checkNotNull(glGetProgramInfoLog);
        Intrinsics.checkNotNullParameter(glGetProgramInfoLog, RequestData.TYPE_LOG);
        if (!z) {
            cj.d("RenderPass", null, new qri(glGetProgramInfoLog), 2);
        }
        if (z) {
            z5i = new a(intValue);
        } else {
            fh9.o().e(Integer.valueOf(intValue));
            z5i = (z5i) lazy.getValue();
        }
        c(b2);
        c(b3);
        return z5i;
    }
}
