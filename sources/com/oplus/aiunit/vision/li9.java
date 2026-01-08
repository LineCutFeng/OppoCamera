package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.aiunit.vision.b3b;
import com.oplus.aiunit.vision.bs7;
import com.oplus.aiunit.vision.vyl;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxFboWorkerImpl.kt */
@SourceDebugExtension({"SMAP\nGxFboWorkerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxFboWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxFboWorkerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
/* loaded from: classes8.dex */
public final class li9 implements ji9 {

    /* renamed from: a  reason: collision with root package name */
    public final fh9 f6782a;
    public final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: GxFboWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public final class a extends bh9 implements bs7 {
        public final String toString() {
            return onb.a("FboImpl(handle=", u(), ")");
        }
    }

    /* compiled from: GxFboWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        /* compiled from: GxFboWorkerImpl.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<b3b, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            public final void invoke(b3b b3b) {
                Intrinsics.checkNotNullParameter(b3b, "it");
                GLES20.glGetIntegerv(36063, b3b.f2203a, 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b3b b3b) {
                invoke(b3b);
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            LinkedList<b3b> linkedList = b3b.b;
            return Integer.valueOf(b3b.a.a(0, a.INSTANCE));
        }
    }

    /* compiled from: GxFboWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateFrameBufferInternal] can't build fbo for empty attachments!";
        }
    }

    /* compiled from: GxFboWorkerImpl.kt */
    @SourceDebugExtension({"SMAP\nGxFboWorkerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxFboWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxFboWorkerImpl$updateFrameBufferInternal$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,152:1\n1864#2,3:153\n*S KotlinDebug\n*F\n+ 1 GxFboWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxFboWorkerImpl$updateFrameBufferInternal$2\n*L\n81#1:153,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function2<bs7.a, List<? extends yk9>, Unit> {
        final /* synthetic */ Map<bs7.a, List<yk9>> $attachments;
        final /* synthetic */ int $handle;
        final /* synthetic */ li9 this$0;

        /* compiled from: GxFboWorkerImpl.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Map<bs7.a, List<yk9>> $attachments;
            final /* synthetic */ int $handle;

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.aiunit.vision.bs7$a, ? extends java.util.List<? extends com.oplus.aiunit.vision.yk9>> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, Map<bs7.a, ? extends List<? extends yk9>> map) {
                super(0);
                this.$handle = i;
                this.$attachments = map;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                int i = this.$handle;
                Map<bs7.a, List<yk9>> map = this.$attachments;
                return "[updateFrameBufferInternal] The depth buffer or stencil buffer will only use the first one in the list, and the others will be ignored. Check Coding! fboHandle=" + i + ", attachments=" + map;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Map<com.oplus.aiunit.vision.bs7$a, ? extends java.util.List<? extends com.oplus.aiunit.vision.yk9>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(li9 li9, int i, Map<bs7.a, ? extends List<? extends yk9>> map) {
            super(2);
            this.this$0 = li9;
            this.$handle = i;
            this.$attachments = map;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(bs7.a aVar, List<? extends yk9> list) {
            invoke(aVar, list);
            return Unit.INSTANCE;
        }

        public final void invoke(bs7.a aVar, List<? extends yk9> list) {
            Intrinsics.checkNotNullParameter(aVar, "attachment");
            int i = 0;
            yk9 yk9 = null;
            if (Intrinsics.areEqual(aVar, bs7.a.C0121a.b)) {
                if (list != null) {
                    li9 li9 = this.this$0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        li9.a(li9, aVar.f2495a + i, (yk9) obj);
                        i = i2;
                    }
                } else {
                    list = null;
                }
                if (list == null) {
                    li9.a(this.this$0, aVar.f2495a, null);
                    return;
                }
                return;
            }
            if (list != null) {
                i = list.size();
            }
            if (i > 1) {
                cj.g("GxFboWorkerImpl", null, new a(this.$handle, this.$attachments));
            }
            li9 li92 = this.this$0;
            int i3 = aVar.f2495a;
            if (list != null) {
                yk9 = (yk9) CollectionsKt.firstOrNull((List<? extends Object>) list);
            }
            li9.a(li92, i3, yk9);
        }
    }

    /* compiled from: GxFboWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Map<bs7.a, List<yk9>> $attachments;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<com.oplus.aiunit.vision.bs7$a, ? extends java.util.List<? extends com.oplus.aiunit.vision.yk9>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Map<bs7.a, ? extends List<? extends yk9>> map) {
            super(0);
            this.$attachments = map;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Map<bs7.a, List<yk9>> map = this.$attachments;
            return "[updateFrameBufferInternal] can't build completed fbo for " + map + ". Check attachments completeness!";
        }
    }

    public li9(fh9 fh9) {
        Intrinsics.checkNotNullParameter(fh9, "gxDispensers");
        this.f6782a = fh9;
    }

    public static final void a(li9 li9, int i, yk9 yk9) {
        li9.getClass();
        if (yk9 instanceof vyl) {
            vyl vyl = (vyl) yk9;
            GLES20.glFramebufferTexture2D(36160, i, vyl.getType().f11485a, vyl.u(), 0);
        } else if (yk9 instanceof jfi) {
            GLES20.glFramebufferRenderbuffer(36160, i, 36161, ((jfi) yk9).u());
        } else if (yk9 != null) {
            cj.g("GxFboWorkerImpl", null, new mi9(yk9, i));
        } else {
            LinkedList<b3b> linkedList = b3b.b;
            int a2 = b3b.a.a(0, new ni9(i));
            if (a2 == vyl.e.c.c.f11485a) {
                GLES20.glFramebufferTexture2D(36160, i, a2, 0, 0);
            } else if (a2 == vyl.e.d.c.f11485a) {
                GLES20.glFramebufferTexture2D(36160, i, a2, 0, 0);
            } else if (a2 == 36161) {
                GLES20.glFramebufferRenderbuffer(36160, i, 36161, 0);
            }
        }
    }

    public final boolean b(int i, Map<bs7.a, ? extends List<? extends yk9>> map) {
        boolean z;
        if (map.isEmpty()) {
            cj.d("GxFboWorkerImpl", null, c.INSTANCE, 2);
            return false;
        }
        GLES20.glBindFramebuffer(36160, i);
        map.forEach(new BiConsumer(new d(this, i, map)) { // from class: com.oplus.aiunit.vision.ki9

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function2 f6332a;

            {
                this.f6332a = r1;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Function2 function2 = this.f6332a;
                Intrinsics.checkNotNullParameter(function2, "$tmp0");
                function2.invoke(obj, obj2);
            }
        });
        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return true;
        }
        cj.d("GxFboWorkerImpl", null, new e(map), 2);
        return false;
    }

    @Override // com.oplus.aiunit.vision.ji9
    public final bs7 l(Map<bs7.a, ? extends List<? extends yk9>> map) {
        Intrinsics.checkNotNullParameter(map, "attachments");
        fh9 fh9 = this.f6782a;
        int intValue = ((Number) fh9.a().b()).intValue();
        if (b(intValue, map)) {
            return new a(intValue);
        }
        fh9.a().e(Integer.valueOf(intValue));
        return new a(0);
    }

    @Override // com.oplus.aiunit.vision.ji9
    public final int t() {
        return ((Number) this.b.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.ji9
    public final void v(bs7 bs7) {
        bs7.b bVar;
        Intrinsics.checkNotNullParameter(bs7, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        a aVar = null;
        if (bs7 instanceof bs7.b) {
            bVar = (bs7.b) bs7;
        } else {
            bVar = null;
        }
        if (bVar == null) {
            if (bs7 instanceof a) {
                aVar = (a) bs7;
            }
            if (aVar != null) {
                int z = aVar.z();
                if (z != 0) {
                    this.f6782a.a().e(Integer.valueOf(z));
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("GlFrameBuffer(" + bs7 + ") not controlled by GlFrameBufferWorker, Check coding");
        }
    }

    @Override // com.oplus.aiunit.vision.ji9
    public final boolean x(bs7 bs7, Map<bs7.a, ? extends List<? extends yk9>> map) {
        Intrinsics.checkNotNullParameter(bs7, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        Intrinsics.checkNotNullParameter(map, "attachments");
        if (!bs7.isValid()) {
            return false;
        }
        return b(bs7.u(), map);
    }
}
