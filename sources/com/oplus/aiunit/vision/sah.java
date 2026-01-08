package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PipelineAbilityAccessor.kt */
@SourceDebugExtension({"SMAP\nPipelineAbilityAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineAbilityAccessor.kt\ncom/oplus/gallery/framework/editingability/pipeline/PipelineAbilityAccessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
/* loaded from: classes9.dex */
public final class sah implements IPluginPipelineAccessor {

    /* renamed from: a  reason: collision with root package name */
    public final se8 f9826a;
    public final x58 b;
    public String c = "";
    public final LinkedHashMap d = new LinkedHashMap();
    public final LinkedHashMap e = new LinkedHashMap();

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.framework.editingability.pipeline.frame.b $cpuFrame;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.oplus.gallery.framework.editingability.pipeline.frame.b bVar) {
            super(0);
            this.$cpuFrame = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addCpuFrame], cpuFrame bitmap = " + this.$cpuFrame.f14253a;
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.framework.editingability.pipeline.frame.d $gpuFrame;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.oplus.gallery.framework.editingability.pipeline.frame.d dVar) {
            super(0);
            this.$gpuFrame = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addGpuFrame], gpuFrame texture = " + this.$gpuFrame.b;
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.framework.editingability.pipeline.frame.d $gpuFrame;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.oplus.gallery.framework.editingability.pipeline.frame.d dVar) {
            super(0);
            this.$gpuFrame = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[allocate], texture textureId = ");
            com.oplus.gallery.framework.editingability.pipeline.frame.d dVar = this.$gpuFrame;
            sb.append(dVar != null ? Integer.valueOf(dVar.b) : null);
            return sb.toString();
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bitmap bitmap) {
            super(0);
            this.$this_apply = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[allocate], Bitmap bitmap = " + this.$this_apply;
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $textureId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i) {
            super(0);
            this.$textureId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reuse], textureId = " + this.$textureId;
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $textureId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i) {
            super(0);
            this.$textureId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reuse], textureId wrong, no this texture, textureId =" + this.$textureId;
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reuse], bitmap = " + this.$bitmap;
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reuse], It is not a bitmap that is assigned by the algorithm from Accessor, but it is also recycled to bitmapPool, bitmap =" + this.$bitmap;
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $textureId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i) {
            super(0);
            this.$textureId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[toBitmap], findGpuFrame is null, textureId = " + this.$textureId;
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $textureId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i, Bitmap bitmap) {
            super(0);
            this.$textureId = i;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[toBitmap], textureId = " + this.$textureId + "  bitmap = " + this.$bitmap;
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ com.oplus.gallery.framework.editingability.pipeline.frame.d $gpuFrame;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(com.oplus.gallery.framework.editingability.pipeline.frame.d dVar, Bitmap bitmap) {
            super(0);
            this.$gpuFrame = dVar;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[toTexture], gpuFrame textureId = ");
            com.oplus.gallery.framework.editingability.pipeline.frame.d dVar = this.$gpuFrame;
            sb.append(dVar != null ? Integer.valueOf(dVar.b) : null);
            sb.append("  bitmap = ");
            sb.append(this.$bitmap);
            return sb.toString();
        }
    }

    /* compiled from: PipelineAbilityAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[toTexture], findCpuFrame is null, bitmap = " + this.$bitmap;
        }
    }

    public sah(se8 se8, x58 x58) {
        Intrinsics.checkNotNullParameter(se8, "glEngine");
        Intrinsics.checkNotNullParameter(x58, "bitmapPool");
        this.f9826a = se8;
        this.b = x58;
    }

    public final void a(com.oplus.gallery.framework.editingability.pipeline.frame.b bVar) {
        kg8.c("PipelineAbilityAccessor", 3, new a(bVar));
        LinkedHashMap linkedHashMap = this.d;
        List list = (List) linkedHashMap.get(this.c);
        if (list != null) {
            list.add(bVar);
        } else {
            linkedHashMap.put(this.c, CollectionsKt.mutableListOf(bVar));
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final int allocate(int i2, int i3, int i4) {
        com.oplus.gallery.framework.editingability.pipeline.frame.d a2 = this.f9826a.f9870a.a(new Size(i2, i3), com.oplus.gallery.framework.editingability.pipeline.frame.a.b(i4), 1.0f);
        if (a2 != null) {
            b(a2);
        } else {
            a2 = null;
        }
        kg8.c("PipelineAbilityAccessor", 3, new c(a2));
        if (a2 != null) {
            return a2.b;
        }
        return -1;
    }

    public final void b(com.oplus.gallery.framework.editingability.pipeline.frame.d dVar) {
        kg8.c("PipelineAbilityAccessor", 3, new b(dVar));
        LinkedHashMap linkedHashMap = this.e;
        List list = (List) linkedHashMap.get(this.c);
        if (list != null) {
            list.add(dVar);
        } else {
            linkedHashMap.put(this.c, CollectionsKt.mutableListOf(dVar));
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final void reuse(int i2) {
        Object obj;
        boolean z;
        kg8.c("PipelineAbilityAccessor", 3, new e(i2));
        Iterator it = this.f9826a.f9870a.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((com.oplus.gallery.framework.editingability.pipeline.frame.d) obj).b == i2) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        com.oplus.gallery.framework.editingability.pipeline.frame.d dVar = (com.oplus.gallery.framework.editingability.pipeline.frame.d) obj;
        if (dVar != null) {
            List list = (List) this.e.get(this.c);
            if (list != null) {
                list.remove(dVar);
            }
            dVar.l();
            return;
        }
        kg8.s("PipelineAbilityAccessor", 3, null, new f(i2), 4);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final Bitmap toBitmap(int i2) {
        Bitmap bitmap;
        Object obj;
        boolean z;
        se8 se8 = this.f9826a;
        Iterator it = se8.f9870a.b.iterator();
        while (true) {
            bitmap = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((com.oplus.gallery.framework.editingability.pipeline.frame.d) obj).b == i2) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        com.oplus.gallery.framework.editingability.pipeline.frame.d dVar = (com.oplus.gallery.framework.editingability.pipeline.frame.d) obj;
        x58 x58 = this.b;
        if (dVar == null) {
            kg8.s("PipelineAbilityAccessor", 3, null, new i(i2), 4);
            return x58.b(1, 1, Bitmap.Config.ARGB_8888);
        }
        Bitmap c2 = se8.c(dVar);
        if (c2 != null) {
            a(new com.oplus.gallery.framework.editingability.pipeline.frame.b(c2, x58));
            bitmap = c2;
        }
        kg8.c("PipelineAbilityAccessor", 3, new j(i2, bitmap));
        if (bitmap == null) {
            return x58.b(1, 1, Bitmap.Config.ARGB_8888);
        }
        return bitmap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003d, code lost:
        if (r4 == null) goto L_0x003f;
     */
    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int toTexture(android.graphics.Bitmap r8) {
        /*
            r7 = this;
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.LinkedHashMap r0 = r7.d
            java.lang.String r1 = r7.c
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            r1 = 0
            r2 = 3
            java.lang.String r3 = "PipelineAbilityAccessor"
            if (r0 == 0) goto L_0x003f
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x001b:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x003a
            java.lang.Object r4 = r0.next()
            r5 = r4
            com.oplus.gallery.framework.editingability.pipeline.frame.b r5 = (com.oplus.gallery.framework.editingability.pipeline.frame.b) r5
            android.graphics.Bitmap r5 = r5.f14253a
            int r5 = r5.hashCode()
            int r6 = r8.hashCode()
            if (r5 != r6) goto L_0x0036
            r5 = 1
            goto L_0x0037
        L_0x0036:
            r5 = 0
        L_0x0037:
            if (r5 == 0) goto L_0x001b
            goto L_0x003b
        L_0x003a:
            r4 = r1
        L_0x003b:
            com.oplus.gallery.framework.editingability.pipeline.frame.b r4 = (com.oplus.gallery.framework.editingability.pipeline.frame.b) r4
            if (r4 != 0) goto L_0x004e
        L_0x003f:
            com.oplus.aiunit.vision.sah$l r0 = new com.oplus.aiunit.vision.sah$l
            r0.<init>(r8)
            com.oplus.aiunit.vision.kg8.H(r3, r2, r0)
            com.oplus.gallery.framework.editingability.pipeline.frame.b r4 = new com.oplus.gallery.framework.editingability.pipeline.frame.b
            com.oplus.aiunit.vision.x58 r0 = r7.b
            r4.<init>(r8, r0)
        L_0x004e:
            com.oplus.aiunit.vision.se8 r0 = r7.f9826a
            com.oplus.gallery.framework.editingability.pipeline.frame.d r0 = r0.k(r4)
            if (r0 == 0) goto L_0x005a
            r7.b(r0)
            r1 = r0
        L_0x005a:
            com.oplus.aiunit.vision.sah$k r7 = new com.oplus.aiunit.vision.sah$k
            r7.<init>(r1, r8)
            com.oplus.aiunit.vision.kg8.c(r3, r2, r7)
            if (r1 == 0) goto L_0x0067
            int r7 = r1.b
            goto L_0x0068
        L_0x0067:
            r7 = -1
        L_0x0068:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sah.toTexture(android.graphics.Bitmap):int");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final Bitmap allocate(int i2, int i3, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        x58 x58 = this.b;
        Bitmap b2 = x58.b(i2, i3, config);
        a(new com.oplus.gallery.framework.editingability.pipeline.frame.b(b2, x58));
        kg8.c("PipelineAbilityAccessor", 3, new d(b2));
        return b2;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final void reuse(Bitmap bitmap) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("PipelineAbilityAccessor", 3, new g(bitmap));
        List list = (List) this.d.get(this.c);
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((com.oplus.gallery.framework.editingability.pipeline.frame.b) obj).f14253a.hashCode() == bitmap.hashCode()) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            com.oplus.gallery.framework.editingability.pipeline.frame.b bVar = (com.oplus.gallery.framework.editingability.pipeline.frame.b) obj;
            if (bVar != null) {
                list.remove(bVar);
                bVar.x(false);
                return;
            }
            return;
        }
        kg8.H("PipelineAbilityAccessor", 3, new h(bitmap));
        x58 x58 = this.b;
        x58.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("Editor#FrameBitmapPool", 3, new y58(bitmap));
        x58.b.a(bitmap);
    }
}
