package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.aiunit.vision.b4a;
import com.oplus.aiunit.vision.sz;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AutoAdjustmentProxyImpl.kt */
@SourceDebugExtension({"SMAP\nAutoAdjustmentProxyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoAdjustmentProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/adjustment/AutoAdjustmentProxyImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,463:1\n1#2:464\n29#3:465\n29#3:467\n81#4:466\n81#4:468\n*S KotlinDebug\n*F\n+ 1 AutoAdjustmentProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/adjustment/AutoAdjustmentProxyImpl\n*L\n366#1:465\n390#1:467\n366#1:466\n390#1:468\n*E\n"})
/* loaded from: classes10.dex */
public final class le1 {

    /* renamed from: a  reason: collision with root package name */
    public final EditingVM f6725a;
    public final lga b;
    public final xpa c;
    public gmd<Unit> d;
    public List<Rect> e;
    public gv f;
    public gv g;
    public Function2<? super gv, ? super Bitmap, Unit> i;
    public com.oplus.gallery.framework.abilities.editing.sink.a j;
    public final Application l;
    public c9a m;
    public IAvTrack n;
    public IAvAsset o;
    public a4a p;
    public com.oplus.gallery.framework.abilities.editing.sink.a q;
    public final re1 h = new re1(this);
    public final se1 k = new se1(this);

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "callAutoAdjustAlgo. Start algo call.";
        }
    }

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    @SourceDebugExtension({"SMAP\nAutoAdjustmentProxyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoAdjustmentProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/adjustment/AutoAdjustmentProxyImpl$callAutoAdjustAlgo$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,463:1\n1#2:464\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<b4a, Unit> {
        final /* synthetic */ gv $adjustRecord;
        final /* synthetic */ c9a $this_apply;
        final /* synthetic */ Ref.ObjectRef<d4a> $usage;
        final /* synthetic */ le1 this$0;

        /* compiled from: AutoAdjustmentProxyImpl.kt */
        @SourceDebugExtension({"SMAP\nAutoAdjustmentProxyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoAdjustmentProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/adjustment/AutoAdjustmentProxyImpl$callAutoAdjustAlgo$2$1$usageScope$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,463:1\n215#2,2:464\n*S KotlinDebug\n*F\n+ 1 AutoAdjustmentProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/adjustment/AutoAdjustmentProxyImpl$callAutoAdjustAlgo$2$1$usageScope$1\n*L\n414#1:464,2\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<e4a, Unit> {
            final /* synthetic */ gv $adjustRecord;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(gv gvVar) {
                super(1);
                this.$adjustRecord = gvVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
                invoke(e4a);
                return Unit.INSTANCE;
            }

            public final void invoke(e4a e4a) {
                Intrinsics.checkNotNullParameter(e4a, "$this$null");
                for (Map.Entry<String, Object> entry : this.$adjustRecord.a(null).entrySet()) {
                    e4a.a(entry.getValue(), entry.getKey());
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(le1 le1, gv gvVar, Ref.ObjectRef<d4a> objectRef, c9a c9a) {
            super(1);
            this.this$0 = le1;
            this.$adjustRecord = gvVar;
            this.$usage = objectRef;
            this.$this_apply = c9a;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
            invoke(b4a);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r6v2, types: [com.oplus.aiunit.vision.d4a, T] */
        public final void invoke(b4a b4a) {
            AvEffect a2;
            Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
            le1 le1 = this.this$0;
            if (le1.p == null) {
                c9a c9a = this.$this_apply;
                IAvTrack iAvTrack = le1.n;
                if (iAvTrack != null) {
                    IAvAsset iAvAsset = le1.o;
                    le1.p = iAvAsset != null ? c9a.a().c(iAvTrack, iAvAsset, fhm.d, "") : null;
                    Unit unit = Unit.INSTANCE;
                }
            }
            a4a a4a = this.this$0.p;
            if (a4a != null && (a2 = AvEffect.r.a(this.$adjustRecord.e())) != null) {
                this.$usage.element = b4a.a.c(this.$this_apply.a(), a4a, a2, false, new a(this.$adjustRecord), 12);
            }
        }
    }

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ le1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(le1 le1) {
            super(0);
            this.this$0 = le1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "closeSubEditorSession close start, subEditorSession=" + this.this$0.m;
        }
    }

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "closeSubEditorSession close done";
        }
    }

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<pzj, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pzj pzj) {
            invoke(pzj);
            return Unit.INSTANCE;
        }

        public final void invoke(pzj pzj) {
            Intrinsics.checkNotNullParameter(pzj, "$this$createSession");
            pzj.f("auto_adjust_session");
            pzj.e();
            pzj.d();
            pzj.g(wp4.d.a());
        }
    }

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    @SourceDebugExtension({"SMAP\nAutoAdjustmentProxyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoAdjustmentProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/adjustment/AutoAdjustmentProxyImpl$initSubEditorSession$2$1\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,463:1\n46#2,3:464\n*S KotlinDebug\n*F\n+ 1 AutoAdjustmentProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/adjustment/AutoAdjustmentProxyImpl$initSubEditorSession$2$1\n*L\n380#1:464,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
        final /* synthetic */ c9a $this_apply;
        final /* synthetic */ le1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(c9a c9a, le1 le1) {
            super(4);
            this.$this_apply = c9a;
            this.this$0 = le1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
            invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(bitmap, "<anonymous parameter 0>");
            ai1 ai1 = this.$this_apply.X().f12982a;
            if (ai1 == null) {
                kg8.K("AiCompositionProxy.Adjustment", "getOrLog: removeSink is null.", null);
                ai1 = null;
            }
            if (ai1 != null) {
                IAvSink.AvSinkType avSinkType = IAvSink.AvSinkType.BITMAP;
                com.oplus.gallery.framework.abilities.editing.sink.a aVar = this.this$0.q;
                Intrinsics.checkNotNull(aVar);
                ai1.d(avSinkType, aVar);
            }
        }
    }

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ long $createSessionStartTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j) {
            super(0);
            this.$createSessionStartTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("initSubEditorSession complete. costTime=");
            long j = this.$createSessionStartTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    public le1(EditingVM editingVM, sz.l lVar) {
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        Intrinsics.checkNotNullParameter(lVar, "operatingStackOperator");
        this.f6725a = editingVM;
        this.b = lVar;
        this.c = editingVM.x;
        this.l = editingVM.getApplication();
    }

    public final d4a a() {
        String str;
        kg8.c("AiCompositionProxy.Adjustment", 3, a.INSTANCE);
        gv gvVar = new gv(1.0f, true, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, true, this.e, -4, 12);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        c9a c9a = this.m;
        if (c9a != null) {
            bh1 a2 = c9a.a();
            com.oplus.gallery.framework.abilities.editing.sink.a aVar = this.q;
            if (aVar == null || (str = IAvSink.a.a(aVar)) == null) {
                str = "";
            }
            a2.a1(str, new b(this, gvVar, objectRef, c9a));
        }
        return (d4a) objectRef.element;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.oplus.aiunit.vision.a4a, java.lang.Throwable] */
    public final void b() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        kg8.c("AiCompositionProxy.Adjustment", 3, new c(this));
        c9a c9a = this.m;
        if (c9a != null) {
            Context applicationContext = this.l.getApplicationContext();
            th = 0;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(z8a.class);
            } else {
                autoCloseable = th;
            }
            z8a z8a = (z8a) autoCloseable;
            if (z8a != null) {
                try {
                    z8a.r2(c9a.m());
                    this.p = th;
                    kg8.c("AiCompositionProxy.Adjustment", 3, d.INSTANCE);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(z8a, th);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.oplus.aiunit.vision.c9a] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(android.graphics.Bitmap r8) {
        /*
            r7 = this;
            long r0 = java.lang.System.currentTimeMillis()
            android.app.Application r2 = r7.l
            android.content.Context r2 = r2.getApplicationContext()
            boolean r3 = r2 instanceof com.oplus.gallery.framework.app.GalleryApplication
            r4 = 0
            if (r3 == 0) goto L_0x0012
            com.oplus.gallery.framework.app.GalleryApplication r2 = (com.oplus.gallery.framework.app.GalleryApplication) r2
            goto L_0x0013
        L_0x0012:
            r2 = r4
        L_0x0013:
            if (r2 == 0) goto L_0x001c
            java.lang.Class<com.oplus.aiunit.vision.z8a> r3 = com.oplus.aiunit.vision.z8a.class
            java.lang.AutoCloseable r2 = r2.a(r3)
            goto L_0x001d
        L_0x001c:
            r2 = r4
        L_0x001d:
            com.oplus.aiunit.vision.z8a r2 = (com.oplus.aiunit.vision.z8a) r2
            if (r2 == 0) goto L_0x0079
            com.oplus.aiunit.vision.je1 r3 = new com.oplus.aiunit.vision.je1     // Catch: all -> 0x0072
            r3.<init>()     // Catch: all -> 0x0072
            com.oplus.aiunit.vision.le1$e r5 = com.oplus.aiunit.vision.le1.e.INSTANCE     // Catch: all -> 0x0072
            r6 = 5
            com.oplus.aiunit.vision.c9a r3 = com.oplus.aiunit.vision.z8a.a.a(r2, r3, r4, r5, r6)     // Catch: all -> 0x0072
            kotlin.jdk7.AutoCloseableKt.closeFinally(r2, r4)
            if (r3 == 0) goto L_0x0079
            r2 = r3
            com.oplus.aiunit.vision.r96 r2 = (com.oplus.aiunit.vision.r96) r2
            com.oplus.aiunit.vision.bh1 r4 = r2.a()
            java.lang.String r5 = "AutoAdjustBitmap"
            com.oplus.gallery.framework.abilities.editing.track.IAvTrack$AvTrackType r6 = com.oplus.gallery.framework.abilities.editing.track.IAvTrack.AvTrackType.VIDEO
            com.oplus.aiunit.vision.di1 r4 = r4.n(r5, r6)
            r7.n = r4
            com.oplus.aiunit.vision.eh1 r4 = r2.p
            com.oplus.aiunit.vision.c4a.a.a(r4)
            com.oplus.aiunit.vision.bh1 r4 = r2.a()
            com.oplus.aiunit.vision.sg1 r4 = r4.a(r8)
            r7.o = r4
            com.oplus.gallery.framework.abilities.editing.sink.a r4 = new com.oplus.gallery.framework.abilities.editing.sink.a
            int r5 = r8.getWidth()
            int r8 = r8.getHeight()
            com.oplus.aiunit.vision.le1$f r6 = new com.oplus.aiunit.vision.le1$f
            r6.<init>(r3, r7)
            r4.<init>(r5, r8, r6)
            r7.q = r4
            com.oplus.aiunit.vision.zg1 r8 = r2.l
            com.oplus.aiunit.vision.ai1 r8 = r8.f12982a
            com.oplus.gallery.framework.abilities.editing.sink.IAvSink$AvSinkType r2 = com.oplus.gallery.framework.abilities.editing.sink.IAvSink.AvSinkType.BITMAP
            r5 = 0
            r8.a(r2, r4, r5)
            r4 = r3
            goto L_0x0079
        L_0x0072:
            r7 = move-exception
            throw r7     // Catch: all -> 0x0074
        L_0x0074:
            r8 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r2, r7)
            throw r8
        L_0x0079:
            r7.m = r4
            com.oplus.aiunit.vision.le1$g r7 = new com.oplus.aiunit.vision.le1$g
            r7.<init>(r0)
            java.lang.String r8 = "AiCompositionProxy.Adjustment"
            r0 = 3
            com.oplus.aiunit.vision.kg8.c(r8, r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.le1.c(android.graphics.Bitmap):void");
    }

    public final void d() {
        gmd<Unit> gmd = this.d;
        if (gmd != null) {
            this.d = null;
            xpa xpa = this.c;
            if (xpa != null) {
                han.s(xpa, "DetectingVM/DetectByStrategy", gmd);
            }
        }
    }
}
