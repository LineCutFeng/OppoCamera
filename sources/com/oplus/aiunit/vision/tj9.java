package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.bs7;
import com.oplus.aiunit.vision.jfi;
import com.oplus.aiunit.vision.vj9;
import com.oplus.aiunit.vision.vyl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxRenderTargetWorkerImpl.kt */
@SourceDebugExtension({"SMAP\nGxRenderTargetWorkerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxRenderTargetWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxRenderTargetWorkerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,505:1\n1#2:506\n1855#3,2:507\n1855#3,2:509\n1855#3,2:511\n1726#3,3:513\n1549#3:516\n1620#3,3:517\n1855#3,2:520\n*S KotlinDebug\n*F\n+ 1 GxRenderTargetWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxRenderTargetWorkerImpl\n*L\n121#1:507,2\n144#1:509,2\n252#1:511,2\n334#1:513,3\n377#1:516\n377#1:517,3\n451#1:520,2\n*E\n"})
/* loaded from: classes8.dex */
public final class tj9 implements sj9 {

    /* renamed from: a  reason: collision with root package name */
    public final fh9 f10373a;
    public final ji9 b;
    public final pj9 c;
    public final mk9 d;

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public final class a extends b {
        public final int m;
        public final int n;

        public a(tj9 tj9, int i, int i2) {
            super(tj9, i, i2, null, null, CollectionsKt.emptyList(), null, null, 128);
            this.m = i;
            this.n = i2;
        }

        @Override // com.oplus.aiunit.vision.tj9.b, com.oplus.aiunit.vision.asi
        public final int getHeight() {
            return this.n;
        }

        @Override // com.oplus.aiunit.vision.tj9.b, com.oplus.aiunit.vision.asi
        public final int getWidth() {
            return this.m;
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public class b extends bh9 implements asi {
        public final int d;
        public final int e;
        public final bs7 f;
        public vyl g;
        public List<? extends vyl> h;
        public jfi i;
        public jfi j;
        public SyncFenceCompat k;
        public final /* synthetic */ tj9 l;

        public b() {
            throw null;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public b(com.oplus.aiunit.vision.tj9 r3, int r4, int r5, com.oplus.aiunit.vision.bs7 r6, com.oplus.aiunit.vision.vyl r7, java.util.List r8, com.oplus.aiunit.vision.jfi r9, com.oplus.aiunit.vision.jfi r10, int r11) {
            /*
                r2 = this;
                r0 = r11 & 8
                r1 = 0
                if (r0 == 0) goto L_0x0006
                r7 = r1
            L_0x0006:
                r0 = r11 & 16
                if (r0 == 0) goto L_0x000e
                java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
            L_0x000e:
                r0 = r11 & 32
                if (r0 == 0) goto L_0x0013
                r9 = r1
            L_0x0013:
                r0 = r11 & 64
                if (r0 == 0) goto L_0x0018
                r10 = r1
            L_0x0018:
                r11 = r11 & 256(0x100, float:3.59E-43)
                r0 = 0
                if (r11 == 0) goto L_0x0023
                if (r6 == 0) goto L_0x0023
                int r0 = r6.u()
            L_0x0023:
                java.lang.String r11 = "colorBuffers"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r11)
                r2.l = r3
                r2.<init>(r0)
                r2.d = r4
                r2.e = r5
                r2.f = r6
                r2.g = r7
                r2.h = r8
                r2.i = r9
                r2.j = r10
                r2.k = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tj9.b.<init>(com.oplus.aiunit.vision.tj9, int, int, com.oplus.aiunit.vision.bs7, com.oplus.aiunit.vision.vyl, java.util.List, com.oplus.aiunit.vision.jfi, com.oplus.aiunit.vision.jfi, int):void");
        }

        @Override // com.oplus.aiunit.vision.asi
        public final bs7 a() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final SyncFenceCompat e() {
            return this.k;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final jfi f() {
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.asi
        public int getHeight() {
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.asi
        public int getWidth() {
            return this.d;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final vyl h() {
            return this.g;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final void m(SyncFenceCompat syncFenceCompat) {
            this.k = syncFenceCompat;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final boolean t(tii tii, wj4 wj4, Float f, Integer num) {
            return this.l.f(this, tii, wj4, f, num);
        }

        public final String toString() {
            int u = u();
            int width = getWidth();
            int height = getHeight();
            vyl vyl = this.g;
            List<? extends vyl> list = this.h;
            jfi jfi = this.i;
            jfi jfi2 = this.j;
            StringBuilder a2 = bl2.a("RenderTargetImpl(handle=", u, ", width=", width, ", height=");
            a2.append(height);
            a2.append(", fbo=");
            a2.append(this.f);
            a2.append(", colorBuffer=");
            a2.append(vyl);
            a2.append(", colorBuffers=");
            a2.append(list);
            a2.append(", depthBuffer=");
            a2.append(jfi);
            a2.append(", stencilBuffer=");
            a2.append(jfi2);
            a2.append(")");
            return a2.toString();
        }

        @Override // com.oplus.aiunit.vision.asi
        public final jfi w() {
            return this.j;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.List<? extends com.oplus.aiunit.vision.vyl>, java.util.List<com.oplus.aiunit.vision.vyl> */
        @Override // com.oplus.aiunit.vision.asi
        public final List<vyl> x() {
            return this.h;
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Map<bs7.a, List<yk9>> $attachments;
        final /* synthetic */ asi $target;
        final /* synthetic */ tj9 this$0;

        /* compiled from: GxRenderTargetWorkerImpl.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<bs7, Map<bs7.a, ? extends List<? extends yk9>>, Boolean> {
            public a(Object obj) {
                super(2, obj, ji9.class, "updateFbo", "updateFbo(Lcom/oplus/gallery/cobox/gfx/runtime/res/Fbo;Ljava/util/Map;)Z", 0);
            }

            public final Boolean invoke(bs7 bs7, Map<bs7.a, ? extends List<? extends yk9>> map) {
                Intrinsics.checkNotNullParameter(bs7, "p0");
                Intrinsics.checkNotNullParameter(map, "p1");
                return Boolean.valueOf(((ji9) this.receiver).x(bs7, map));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Map<bs7.a, List<yk9>> map, asi asi, tj9 tj9) {
            super(0);
            this.$attachments = map;
            this.$target = asi;
            this.this$0 = tj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Map<bs7.a, List<yk9>> map = this.$attachments;
            asi asi = this.$target;
            a aVar = new a(this.this$0.b);
            return "[attachToRenderTarget] failed to attach " + map + " to " + asi + ", check error in " + aVar;
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ asi $target;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(asi asi) {
            super(0);
            this.$target = asi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            asi asi = this.$target;
            return "[clearRenderTarget] Failed to clear invalid " + asi;
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $error;
        final /* synthetic */ asi $target;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(asi asi, int i) {
            super(0);
            this.$target = asi;
            this.$error = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            asi asi = this.$target;
            int i = this.$error;
            return "[clearRenderTarget] Failed to clear " + asi + ", error=" + i;
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ vyl.b $colorFormat;
        final /* synthetic */ tj9 this$0;

        /* compiled from: GxRenderTargetWorkerImpl.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function5<Integer, Integer, vyl.b, vyl.e, Boolean, vyl> {
            public a(Object obj) {
                super(5, obj, mk9.class, "createTexture", "createTexture(IILcom/oplus/gallery/cobox/gfx/runtime/res/Texture$Format;Lcom/oplus/gallery/cobox/gfx/runtime/res/Texture$Type;Z)Lcom/oplus/gallery/cobox/gfx/runtime/res/Texture;", 0);
            }

            public final vyl invoke(int i, int i2, vyl.b bVar, vyl.e eVar, boolean z) {
                Intrinsics.checkNotNullParameter(bVar, "p2");
                Intrinsics.checkNotNullParameter(eVar, "p3");
                return ((mk9) this.receiver).g(i, i2, bVar, eVar, z);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ vyl invoke(Integer num, Integer num2, vyl.b bVar, vyl.e eVar, Boolean bool) {
                return invoke(num.intValue(), num2.intValue(), bVar, eVar, bool.booleanValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(vyl.b bVar, tj9 tj9) {
            super(0);
            this.$colorFormat = bVar;
            this.this$0 = tj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            vyl.b bVar = this.$colorFormat;
            a aVar = new a(this.this$0.d);
            return "[createColorBuffers] Failed to create tex of " + bVar + ", check error in " + aVar;
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ vyl.b $colorFormat;
        final /* synthetic */ vj9.c $hint;
        final /* synthetic */ tj9 this$0;

        /* compiled from: GxRenderTargetWorkerImpl.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function5<Integer, Integer, vyl.b, vyl.e, Boolean, vyl> {
            public a(Object obj) {
                super(5, obj, mk9.class, "createTexture", "createTexture(IILcom/oplus/gallery/cobox/gfx/runtime/res/Texture$Format;Lcom/oplus/gallery/cobox/gfx/runtime/res/Texture$Type;Z)Lcom/oplus/gallery/cobox/gfx/runtime/res/Texture;", 0);
            }

            public final vyl invoke(int i, int i2, vyl.b bVar, vyl.e eVar, boolean z) {
                Intrinsics.checkNotNullParameter(bVar, "p2");
                Intrinsics.checkNotNullParameter(eVar, "p3");
                return ((mk9) this.receiver).g(i, i2, bVar, eVar, z);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ vyl invoke(Integer num, Integer num2, vyl.b bVar, vyl.e eVar, Boolean bool) {
                return invoke(num.intValue(), num2.intValue(), bVar, eVar, bool.booleanValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(vyl.b bVar, vj9.c cVar, tj9 tj9) {
            super(0);
            this.$colorFormat = bVar;
            this.$hint = cVar;
            this.this$0 = tj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            vyl.b bVar = this.$colorFormat;
            vj9.c cVar = this.$hint;
            a aVar = new a(this.this$0.d);
            return "[createColorBuffers] Failed to create tex of " + bVar + " with " + cVar + ", check error in " + aVar;
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createRenderTarget] colorFormats and depthStencilFormat specify at least one!";
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ a $this_apply;
        final /* synthetic */ tj9 this$0;

        /* compiled from: GxRenderTargetWorkerImpl.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Map<bs7.a, ? extends List<? extends yk9>>, bs7> {
            public a(Object obj) {
                super(1, obj, ji9.class, "createFbo", "createFbo(Ljava/util/Map;)Lcom/oplus/gallery/cobox/gfx/runtime/res/Fbo;", 0);
            }

            public final bs7 invoke(Map<bs7.a, ? extends List<? extends yk9>> map) {
                Intrinsics.checkNotNullParameter(map, "p0");
                return ((ji9) this.receiver).l(map);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(a aVar, tj9 tj9) {
            super(0);
            this.$this_apply = aVar;
            this.this$0 = tj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a aVar = this.$this_apply;
            a aVar2 = new a(this.this$0.b);
            return "[createRenderTarget] Failed to create " + aVar + ", check error in " + aVar2;
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ List<vyl.b> $colorFormats;
        final /* synthetic */ tj9 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.vyl$b> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(List<? extends vyl.b> list, tj9 tj9) {
            super(0);
            this.$colorFormats = list;
            this.this$0 = tj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return nx9.a("[createRenderTarget] colorFormats too much, colorFormats=", this.$colorFormats.size(), ", maxColorAttachments=", this.this$0.b.t(), " !");
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ a $this_apply;
        final /* synthetic */ tj9 this$0;

        /* compiled from: GxRenderTargetWorkerImpl.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function4<Integer, Integer, List<? extends vyl.b>, vj9.c, List<? extends vyl>> {
            public a(Object obj) {
                super(4, obj, tj9.class, "createColorBuffers", "createColorBuffers(IILjava/util/List;Lcom/oplus/gallery/cobox/gfx/runtime/GxResources$RenderTargetHint;)Ljava/util/List;", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ List<? extends vyl> invoke(Integer num, Integer num2, List<? extends vyl.b> list, vj9.c cVar) {
                return invoke(num.intValue(), num2.intValue(), list, cVar);
            }

            public final List<vyl> invoke(int i, int i2, List<? extends vyl.b> list, vj9.c cVar) {
                Intrinsics.checkNotNullParameter(list, "p2");
                return ((tj9) this.receiver).a(i, i2, list, cVar);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(a aVar, tj9 tj9) {
            super(0);
            this.$this_apply = aVar;
            this.this$0 = tj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a aVar = this.$this_apply;
            a aVar2 = new a(this.this$0);
            return "[createRenderTarget] Failed to create " + aVar + ", check error in " + aVar2;
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ a $this_apply;
        final /* synthetic */ tj9 this$0;

        /* compiled from: GxRenderTargetWorkerImpl.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function3<Integer, Integer, jfi.a, jfi> {
            public a(Object obj) {
                super(3, obj, pj9.class, "createRbo", "createRbo(IILcom/oplus/gallery/cobox/gfx/runtime/res/Rbo$Format;)Lcom/oplus/gallery/cobox/gfx/runtime/res/Rbo;", 0);
            }

            public final jfi invoke(int i, int i2, jfi.a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "p2");
                return ((pj9) this.receiver).z(i, i2, aVar);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ jfi invoke(Integer num, Integer num2, jfi.a aVar) {
                return invoke(num.intValue(), num2.intValue(), aVar);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(a aVar, tj9 tj9) {
            super(0);
            this.$this_apply = aVar;
            this.this$0 = tj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a aVar = this.$this_apply;
            a aVar2 = new a(this.this$0.c);
            return "[createRenderTarget] Failed to create " + aVar + ", check error in " + aVar2;
        }
    }

    public tj9(fh9 fh9, ji9 ji9, pj9 pj9, mk9 mk9) {
        Intrinsics.checkNotNullParameter(fh9, "dispensers");
        Intrinsics.checkNotNullParameter(ji9, "fboWorker");
        Intrinsics.checkNotNullParameter(pj9, "rboWorker");
        Intrinsics.checkNotNullParameter(mk9, "texWorker");
        this.f10373a = fh9;
        this.b = ji9;
        this.c = pj9;
        this.d = mk9;
    }

    public final List<vyl> a(int i2, int i3, List<? extends vyl.b> list, vj9.c cVar) {
        boolean z;
        mk9 mk9;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        Iterator<? extends vyl.b> it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            z = false;
            mk9 = this.d;
            if (!hasNext) {
                break;
            }
            vyl.b bVar = (vyl.b) it.next();
            if (bVar == null) {
                arrayList.add(null);
            } else {
                mk9 mk92 = this.d;
                Lazy<List<vyl.e>> lazy = vyl.e.b;
                vyl g2 = mk92.g(i2, i3, bVar, vyl.e.b.a(bVar), false);
                if (!g2.isValid()) {
                    cj.d("GxRenderTargetWorkerImpl", null, new g(bVar, this), 2);
                    break;
                }
                if (bVar instanceof vyl.b.j) {
                    if (cVar == null || !cVar.f11289a) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        long j2 = cVar.b | 2816;
                        fh9 fh9 = this.f10373a;
                        vyl.b.j jVar = (vyl.b.j) bVar;
                        HardwareBuffer a2 = fh9.getHardwareBuffer().a(i2, i3, jVar.b, jVar.c, j2);
                        if (!mk9.d(g2, new vj9.d.b(a2, 0, true, 2))) {
                            cj.d("GxRenderTargetWorkerImpl", null, new h(bVar, cVar, this), 2);
                            fh9.getHardwareBuffer().b(a2);
                            break;
                        }
                    }
                }
                arrayList.add(g2);
            }
        }
        z = true;
        if (!z) {
            return arrayList;
        }
        for (vyl vyl : CollectionsKt.filterNotNull(arrayList)) {
            mk9.h(vyl);
        }
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [T, com.oplus.aiunit.vision.xii] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.sj9
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f(com.oplus.aiunit.vision.asi r11, com.oplus.aiunit.vision.tii r12, com.oplus.aiunit.vision.wj4 r13, java.lang.Float r14, java.lang.Integer r15) {
        /*
        // Method dump skipped, instructions count: 344
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tj9.f(com.oplus.aiunit.vision.asi, com.oplus.aiunit.vision.tii, com.oplus.aiunit.vision.wj4, java.lang.Float, java.lang.Integer):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        if ((!r8.isEmpty()) != false) goto L_0x002f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00e3  */
    @Override // com.oplus.aiunit.vision.sj9
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.vj9.b i(com.oplus.aiunit.vision.asi r7, boolean r8, boolean r9, boolean r10) {
        /*
        // Method dump skipped, instructions count: 329
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tj9.i(com.oplus.aiunit.vision.asi, boolean, boolean, boolean):com.oplus.aiunit.vision.vj9$b");
    }

    /* JADX WARNING: Removed duplicated region for block: B:62:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x014d  */
    @Override // com.oplus.aiunit.vision.sj9
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.asi k(int r16, int r17, java.util.List<? extends com.oplus.aiunit.vision.vyl.b> r18, com.oplus.aiunit.vision.asi.a r19, com.oplus.aiunit.vision.vj9.c r20) {
        /*
        // Method dump skipped, instructions count: 409
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tj9.k(int, int, java.util.List, com.oplus.aiunit.vision.asi$a, com.oplus.aiunit.vision.vj9$c):com.oplus.aiunit.vision.asi");
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x012d  */
    @Override // com.oplus.aiunit.vision.sj9
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.vj9.b o(com.oplus.aiunit.vision.asi r18, java.util.List<? extends com.oplus.aiunit.vision.vyl> r19, com.oplus.aiunit.vision.jfi r20, com.oplus.aiunit.vision.jfi r21) {
        /*
        // Method dump skipped, instructions count: 442
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tj9.o(com.oplus.aiunit.vision.asi, java.util.List, com.oplus.aiunit.vision.jfi, com.oplus.aiunit.vision.jfi):com.oplus.aiunit.vision.vj9$b");
    }

    @Override // com.oplus.aiunit.vision.sj9
    public final void u(asi asi) {
        asi.b bVar;
        a aVar;
        Intrinsics.checkNotNullParameter(asi, TypedValues.AttributesType.S_TARGET);
        b bVar2 = null;
        if (asi instanceof asi.b) {
            bVar = (asi.b) asi;
        } else {
            bVar = null;
        }
        if (bVar == null) {
            if (asi instanceof a) {
                aVar = (a) asi;
            } else {
                aVar = null;
            }
            if (aVar == null) {
                if (asi instanceof b) {
                    bVar2 = (b) asi;
                }
                if (bVar2 == null) {
                    throw new IllegalArgumentException("RenderTarget(" + asi + ") not controlled by GxRenderTargetWorker, Check coding");
                } else if (bVar2.z() != 0) {
                    bs7 a2 = asi.a();
                    if (a2 != null) {
                        this.b.v(a2);
                    }
                    b bVar3 = (b) asi;
                    for (vyl vyl : CollectionsKt.filterNotNull(bVar3.h)) {
                        this.d.h(vyl);
                    }
                    jfi jfi = bVar3.i;
                    pj9 pj9 = this.c;
                    if (jfi != null) {
                        pj9.y(jfi);
                    }
                    jfi jfi2 = bVar3.j;
                    if (jfi2 != null) {
                        pj9.y(jfi2);
                    }
                }
            }
        }
    }

    /* compiled from: GxRenderTargetWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<b3b, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(1);
        }

        public final void invoke(b3b b3b) {
            Intrinsics.checkNotNullParameter(b3b, "it");
            GLES20.glGetIntegerv(36006, b3b.f2203a, 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b3b b3b) {
            invoke(b3b);
            return Unit.INSTANCE;
        }
    }
}
