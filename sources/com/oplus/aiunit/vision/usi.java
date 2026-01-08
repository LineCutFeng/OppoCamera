package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.aiunit.vision.m54;
import com.oplus.aiunit.vision.p38;
import com.oplus.aiunit.vision.pri;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.systemdependencies.config.s1;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systems.rendering.RenderingSystem$onUpdateEntities$lambda$3$$inlined$obtain$libcobox_release$1;
import com.oplus.gallery.cobox.systems.rendering.RenderingSystem$onUpdateEntities$lambda$3$$inlined$obtain$libcobox_release$2;
import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenderingSystem.kt */
@SourceDebugExtension({"SMAP\nRenderingSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderingSystem.kt\ncom/oplus/gallery/cobox/systems/rendering/RenderingSystem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 4 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,597:1\n1#2:598\n1#2:625\n41#3,5:599\n41#3,5:627\n41#3,3:632\n45#3:637\n41#3,3:638\n45#3:643\n41#3,5:644\n191#4,2:604\n193#4,2:609\n195#4,2:615\n243#4,8:617\n198#4:626\n372#5,3:606\n375#5,4:611\n1855#6,2:635\n1855#6,2:641\n*S KotlinDebug\n*F\n+ 1 RenderingSystem.kt\ncom/oplus/gallery/cobox/systems/rendering/RenderingSystem\n*L\n180#1:625\n161#1:599,5\n190#1:627,5\n201#1:632,3\n201#1:637\n224#1:638,3\n224#1:643\n531#1:644,5\n180#1:604,2\n180#1:609,2\n180#1:615,2\n180#1:617,8\n180#1:626\n180#1:606,3\n180#1:611,4\n217#1:635,2\n256#1:641,2\n*E\n"})
/* loaded from: classes8.dex */
public final class usi extends e6l {
    public static final ghm q = new ghm(3000000);
    public static final ghm r = new ghm(3000000);
    public yk7 j;
    public zri k;
    public hlb l;
    public final e54 g = c(ssi.INSTANCE);
    public final e54 h = c(cti.INSTANCE);
    public final e54 i = c(tsi.INSTANCE);
    public final Lazy m = LazyKt.lazy(new dti(this));
    public final Lazy n = LazyKt.lazy(new rsi(this));
    public final Lazy o = LazyKt.lazy(new ysi(this));
    public final wa7 p = new wa7();

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ usi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(usi usi) {
            super(1);
            this.this$0 = usi;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
            invoke(m9i);
            return Unit.INSTANCE;
        }

        public final void invoke(m9i m9i) {
            Intrinsics.checkNotNullParameter(m9i, AIAskManager.KEY_QUERY);
            usi usi = this.this$0;
            ra7 ra7 = (ra7) CollectionsKt.firstOrNull(m9i.a());
            usi.j = ra7 != null ? (yk7) pz9.c(ra7, yk7.s) : null;
        }
    }

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ usi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(usi usi) {
            super(1);
            this.this$0 = usi;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
            invoke(m9i);
            return Unit.INSTANCE;
        }

        public final void invoke(m9i m9i) {
            Intrinsics.checkNotNullParameter(m9i, AIAskManager.KEY_QUERY);
            usi usi = this.this$0;
            ra7 ra7 = (ra7) CollectionsKt.firstOrNull(m9i.a());
            usi.k = ra7 != null ? (zri) pz9.c(ra7, zri.w) : null;
        }
    }

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ usi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(usi usi) {
            super(1);
            this.this$0 = usi;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
            invoke(m9i);
            return Unit.INSTANCE;
        }

        public final void invoke(m9i m9i) {
            Intrinsics.checkNotNullParameter(m9i, AIAskManager.KEY_QUERY);
            usi usi = this.this$0;
            ra7 ra7 = (ra7) CollectionsKt.firstOrNull(m9i.a());
            usi.l = ra7 != null ? (hlb) pz9.c(ra7, hlb.g) : null;
        }
    }

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $entity;
        final /* synthetic */ ImageRenderingScope $this_renderEntityContent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ra7 ra7, ImageRenderingScope imageRenderingScope) {
            super(0);
            this.$entity = ra7;
            this.$this_renderEntityContent = imageRenderingScope;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String name = this.$entity.getName();
            tii bound = this.$this_renderEntityContent.getBound();
            return "[renderEntityContent] skip, entity=" + name + ", bound=" + bound;
        }
    }

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $entity;
        final /* synthetic */ ImageRenderingScope $this_renderEntityContent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ra7 ra7, ImageRenderingScope imageRenderingScope) {
            super(0);
            this.$entity = ra7;
            this.$this_renderEntityContent = imageRenderingScope;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String name = this.$entity.getName();
            tii bound = this.$this_renderEntityContent.getBound();
            return "[renderEntityContent] entity=" + name + ", bound=" + bound;
        }
    }

    /* compiled from: RenderingSystem.kt */
    @SourceDebugExtension({"SMAP\nRenderingSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderingSystem.kt\ncom/oplus/gallery/cobox/systems/rendering/RenderingSystem$renderEntityContent$2$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,597:1\n1#2:598\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ b71 $src;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(b71 b71) {
            super(0);
            this.$src = b71;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            b71 c = c71.c(this.$src);
            return lda.b("[renderEntityContent] background src is not ColorAsset, but ", c != null ? Reflection.getOrCreateKotlinClass(c.getClass()).getSimpleName() : null);
        }
    }

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $entity;
        final /* synthetic */ b71 $srcAsset;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ra7 ra7, b71 b71) {
            super(0);
            this.$entity = ra7;
            this.$srcAsset = b71;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String name = this.$entity.getName();
            b71 b71 = this.$srcAsset;
            return "[renderEntityContent] no image provided for Entity('" + name + "'), check fp of " + b71 + "!";
        }
    }

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $entity;
        final /* synthetic */ yhc $overlayAsset;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ra7 ra7, yhc yhc) {
            super(0);
            this.$entity = ra7;
            this.$overlayAsset = yhc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String name = this.$entity.getName();
            yhc yhc = this.$overlayAsset;
            return "[renderEntityContent] no mask provided for Entity('" + name + "'), check fp of " + yhc + "!";
        }
    }

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $entity;
        final /* synthetic */ b71 $outlineAsset;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(ra7 ra7, b71 b71) {
            super(0);
            this.$entity = ra7;
            this.$outlineAsset = b71;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String name = this.$entity.getName();
            b71 b71 = this.$outlineAsset;
            return "[renderEntityContent] no outline frame is provided for Entity('" + name + "'), check frameProvider of " + b71 + "!";
        }
    }

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $entity;
        final /* synthetic */ pri.i $error;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(pri.i iVar, ra7 ra7) {
            super(0);
            this.$error = iVar;
            this.$entity = ra7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            pri.i iVar = this.$error;
            String name = this.$entity.getName();
            return "[renderEntityContent] occur error=" + iVar + " when rendering Entity('" + name + "'), check rendering coding";
        }
    }

    static {
        jhm jhm = hhm.f5082a;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public usi() {
        super("rendering", psi.INSTANCE);
        Intrinsics.checkNotNullParameter("rendering", "name");
        int i2 = p38.d;
        p38.a.a(1.0f, 1.0f, 1.0f);
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void e(y06 y06, uol uol) {
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
        super.e(y06, uol);
        this.g.c(new a(this));
        this.h.c(new b(this));
        this.i.c(new c(this));
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void f() {
        super.f();
        this.g.d();
        this.h.d();
        this.i.d();
    }

    @Override // com.oplus.aiunit.vision.e6l
    public final void h(e54 e54, long j2) {
        s1 E0;
        m54 m54;
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        gj.a("RenderingSystem.rendering");
        try {
            msi msi = (msi) this.m.getValue();
            if (msi == null) {
                cj.d("RenderingSystem", null, xsi.INSTANCE, 2);
                return;
            }
            long j3 = j2 / ((long) 1000000);
            zri zri = this.k;
            if (zri == null) {
                cj.e("RenderingSystem", new wsi(j3));
                wa7 wa7 = this.p;
                wa7.a(wa7.b);
                wa7.a(wa7.c);
                return;
            }
            cj.e("RenderingSystem", new vsi(j3, zri));
            j(e54.b, msi, zri);
            t1 t1Var = (t1) this.n.getValue();
            if (!(t1Var == null || (E0 = t1Var.E0()) == null)) {
                ReentrantLock reentrantLock = m54.e;
                reentrantLock.lock();
                LinkedHashMap linkedHashMap = m54.c;
                Object obj = linkedHashMap.get(m54.h.class);
                if (obj == null) {
                    cj.a("CoboxSystemLifeEvent", RenderingSystem$onUpdateEntities$lambda$3$$inlined$obtain$libcobox_release$1.INSTANCE);
                    obj = new Pools.SimplePool(32);
                    linkedHashMap.put(m54.h.class, obj);
                }
                m54 m542 = (m54) ((Pools.SimplePool) obj).acquire();
                if (m542 == null) {
                    Function0 function0 = (Function0) m54.d.get(m54.h.class);
                    if (function0 != null) {
                        m54 = (m54) function0.invoke();
                    } else {
                        m54 = null;
                    }
                    if (!(m54 instanceof m54.h)) {
                        m54 = null;
                    }
                    m542 = (m54.h) m54;
                    if (m542 == null) {
                        cj.g("CoboxSystemLifeEvent", null, RenderingSystem$onUpdateEntities$lambda$3$$inlined$obtain$libcobox_release$2.INSTANCE);
                        m542 = (m54) m54.h.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    }
                }
                Intrinsics.checkNotNull(m542);
                m542.b.a(j2);
                m54.h hVar = (m54.h) m542;
                reentrantLock.unlock();
                E0.d(hVar);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:136:0x0275  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0291  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x029c  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x02a1  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x030d  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x0346  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x035b  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x038e  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x0393  */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x0398  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x039a  */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x039d  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x03a1  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x03cf  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x03d4  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x03d9  */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x03dc  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x03e6  */
    /* JADX WARNING: Removed duplicated region for block: B:240:0x0410  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x0464 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:251:0x04bd  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x04c0  */
    /* JADX WARNING: Removed duplicated region for block: B:255:0x04c5  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x04df  */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x04fc  */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x050e  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x0520  */
    /* JADX WARNING: Removed duplicated region for block: B:280:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00fa  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(com.oplus.gallery.cobox.technologies.ImageRenderingScope r20, com.oplus.aiunit.vision.msi r21, com.oplus.aiunit.vision.asi r22, com.oplus.aiunit.vision.zri r23, com.oplus.aiunit.vision.ra7 r24, int r25, com.oplus.aiunit.vision.tii r26, java.util.List<com.oplus.aiunit.vision.w58<?>> r27, boolean r28) {
        /*
        // Method dump skipped, instructions count: 1322
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.usi.i(com.oplus.gallery.cobox.technologies.ImageRenderingScope, com.oplus.aiunit.vision.msi, com.oplus.aiunit.vision.asi, com.oplus.aiunit.vision.zri, com.oplus.aiunit.vision.ra7, int, com.oplus.aiunit.vision.tii, java.util.List, boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x00af A[Catch: all -> 0x00e7, TryCatch #0 {all -> 0x00e7, blocks: (B:37:0x0094, B:39:0x009e, B:43:0x00a5, B:48:0x00af, B:49:0x00b2, B:50:0x00d1, B:52:0x00d7, B:53:0x00e1), top: B:62:0x0094 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00d7 A[Catch: all -> 0x00e7, LOOP:1: B:50:0x00d1->B:52:0x00d7, LOOP_END, TryCatch #0 {all -> 0x00e7, blocks: (B:37:0x0094, B:39:0x009e, B:43:0x00a5, B:48:0x00af, B:49:0x00b2, B:50:0x00d1, B:52:0x00d7, B:53:0x00e1), top: B:62:0x0094 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(java.util.Set r12, com.oplus.aiunit.vision.msi r13, com.oplus.aiunit.vision.zri r14) {
        /*
        // Method dump skipped, instructions count: 242
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.usi.j(java.util.Set, com.oplus.aiunit.vision.msi, com.oplus.aiunit.vision.zri):void");
    }
}
