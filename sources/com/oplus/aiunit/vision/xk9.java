package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.opengl.GLES30;
import com.oplus.aiunit.vision.ran;
import com.oplus.aiunit.vision.vj9;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxVaoWorkerImpl.kt */
@SourceDebugExtension({"SMAP\nGxVaoWorkerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxVaoWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxVaoWorkerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
/* loaded from: classes8.dex */
public final class xk9 implements vk9 {

    /* renamed from: a  reason: collision with root package name */
    public final fh9 f12155a;

    /* compiled from: GxVaoWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public final class a extends bh9 implements ran {
        public final String toString() {
            return onb.a("VaoImpl(handle=", u(), ")");
        }
    }

    /* compiled from: GxVaoWorkerImpl.kt */
    @SourceDebugExtension({"SMAP\nGxVaoWorkerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxVaoWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxVaoWorkerImpl$createVao$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1855#2,2:95\n*S KotlinDebug\n*F\n+ 1 GxVaoWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxVaoWorkerImpl$createVao$1\n*L\n47#1:95,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<ch9, List<? extends vj9.e>, Unit> {
        final /* synthetic */ z5i $program;

        /* compiled from: GxVaoWorkerImpl.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ vj9.e $desc;
            final /* synthetic */ z5i $program;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(vj9.e eVar, z5i z5i) {
                super(0);
                this.$desc = eVar;
                this.$program = z5i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                vj9.e eVar = this.$desc;
                String str = eVar.f11292a;
                z5i z5i = this.$program;
                return "[createVao] Attrib '" + str + "' is never used in " + z5i + ", vertex is " + eVar;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(z5i z5i) {
            super(2);
            this.$program = z5i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(ch9 ch9, List<? extends vj9.e> list) {
            invoke(ch9, (List<vj9.e>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(ch9 ch9, List<vj9.e> list) {
            Intrinsics.checkNotNullParameter(ch9, "vboBuffer");
            Intrinsics.checkNotNullParameter(list, "vertexAttrDescList");
            GLES20.glBindBuffer(ch9.getType().f2795a, ch9.u());
            z5i z5i = this.$program;
            for (vj9.e eVar : list) {
                int glGetAttribLocation = GLES20.glGetAttribLocation(z5i.u(), eVar.f11292a);
                if (glGetAttribLocation == -1) {
                    cj.g("GxVaoWorkerImpl", null, new a(eVar, z5i));
                } else {
                    GLES20.glEnableVertexAttribArray(glGetAttribLocation);
                    GLES20.glVertexAttribPointer(glGetAttribLocation, eVar.b, eVar.c, eVar.d, eVar.e, eVar.f);
                }
            }
            GLES20.glBindBuffer(ch9.getType().f2795a, 0);
        }
    }

    /* compiled from: GxVaoWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $error;
        final /* synthetic */ xk9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(xk9 xk9, int i) {
            super(0);
            this.this$0 = xk9;
            this.$error = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            xk9 xk9 = this.this$0;
            int i = this.$error;
            return "[createVao] Failed to create " + xk9 + ", gxError=" + i;
        }
    }

    public xk9(fh9 fh9) {
        Intrinsics.checkNotNullParameter(fh9, "gxDispensers");
        this.f12155a = fh9;
    }

    @Override // com.oplus.aiunit.vision.vk9
    public final ran q(z5i z5i, ch9 ch9, Map<ch9, ? extends List<vj9.e>> map) {
        Intrinsics.checkNotNullParameter(z5i, "program");
        Intrinsics.checkNotNullParameter(ch9, "ebo");
        Intrinsics.checkNotNullParameter(map, "data");
        GLES20.glGetError();
        fh9 fh9 = this.f12155a;
        int intValue = ((Number) fh9.l().b()).intValue();
        GLES30.glBindVertexArray(intValue);
        GLES20.glBindBuffer(ch9.getType().f2795a, ch9.u());
        map.forEach(new BiConsumer(new b(z5i)) { // from class: com.oplus.aiunit.vision.wk9

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function2 f11726a;

            {
                this.f11726a = r1;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Function2 function2 = this.f11726a;
                Intrinsics.checkNotNullParameter(function2, "$tmp0");
                function2.invoke(obj, obj2);
            }
        });
        GLES30.glBindVertexArray(0);
        GLES20.glBindBuffer(ch9.getType().f2795a, 0);
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return new a(intValue);
        }
        fh9.l().e(Integer.valueOf(intValue));
        cj.d("GxVaoWorkerImpl", null, new c(this, glGetError), 2);
        return ran.a.c;
    }

    @Override // com.oplus.aiunit.vision.vk9
    public final void r(ran ran) {
        ran.a aVar;
        Intrinsics.checkNotNullParameter(ran, "vao");
        a aVar2 = null;
        if (ran instanceof ran.a) {
            aVar = (ran.a) ran;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            if (ran instanceof a) {
                aVar2 = (a) ran;
            }
            if (aVar2 != null) {
                int z = aVar2.z();
                if (z != 0) {
                    this.f12155a.l().e(Integer.valueOf(z));
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("VertexArray(" + ran + ") not controlled by GLVertexArrayWorker, Check coding");
        }
    }
}
