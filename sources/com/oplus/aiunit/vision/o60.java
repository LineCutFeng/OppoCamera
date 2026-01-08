package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.os.Build;
import com.oplus.aiunit.vision.d80;
import com.oplus.aiunit.vision.t2a;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.tbluniformeditor.plugins.textureblend.constvalue.Const;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;

/* compiled from: AiLightingPipelineImpl.kt */
@SourceDebugExtension({"SMAP\nAiLightingPipelineImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiLightingPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/pipeline/AiLightingPipelineImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,389:1\n1#2:390\n314#3,11:391\n*S KotlinDebug\n*F\n+ 1 AiLightingPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/pipeline/AiLightingPipelineImpl\n*L\n264#1:391,11\n*E\n"})
/* loaded from: classes10.dex */
public final class o60 {

    /* renamed from: a  reason: collision with root package name */
    public final EditingVM f7898a;
    public final t2a b;
    public final xpa c;
    public h70 d;
    public z60 e;
    public f60 f;
    public boolean g;
    public r52 h;
    public r52 i;
    public Function1<? super h70, Unit> k;
    public Function1<? super Integer, Unit> l;
    public Job p;
    public final a70 j = new a70();
    public final w60 m = new w60(this);
    public final int n = -1;
    public final x60 o = new x60(this);

    /* compiled from: AiLightingPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "aiLightingResult.bitmap is null when lightingTexture is null";
        }
    }

    public o60(EditingVM editingVM, d80.s sVar) {
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        Intrinsics.checkNotNullParameter(sVar, "aiLightingOperator");
        this.f7898a = editingVM;
        this.b = sVar;
        this.c = editingVM.x;
    }

    public static void a(o60 o60, Bitmap bitmap, float f) {
        Unit unit;
        Bitmap gainmapContents;
        int i;
        r52 r52;
        Gainmap gainmap;
        Bitmap gainmapContents2;
        r52 r522;
        Intrinsics.checkNotNullParameter(o60, "this$0");
        if (o60.h == null) {
            if (bitmap != null) {
                r522 = new r52(bitmap);
                r522.load();
            } else {
                r522 = null;
            }
            o60.h = r522;
            Unit unit2 = Unit.INSTANCE;
        }
        if (o60.i == null) {
            if (Build.VERSION.SDK_INT >= 34) {
                if (bitmap == null || (gainmap = bitmap.getGainmap()) == null || (gainmapContents2 = gainmap.getGainmapContents()) == null) {
                    r52 = null;
                } else {
                    r52 = new r52(gainmapContents2);
                    r52.load();
                }
                o60.i = r52;
            }
            Unit unit3 = Unit.INSTANCE;
        }
        f60 f60 = o60.f;
        t2a t2a = o60.b;
        if (f60 != null) {
            f60.d().put(Const.PARAM_KEY_MIX_RATIO, Float.valueOf(f));
            t2a.a.a(t2a, f60, null, null, 14);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            r52 r523 = o60.h;
            int i2 = 0;
            if (r523 != null) {
                i = r523.getTextureId();
            } else {
                i = 0;
            }
            r52 r524 = o60.i;
            if (r524 != null) {
                i2 = r524.getTextureId();
            }
            f60 f602 = new f60(i, i2, f);
            o60.f = f602;
            t2a.a.a(t2a, f602, null, null, 14);
        }
        if (Build.VERSION.SDK_INT >= 34 && bitmap != null) {
            Gainmap gainmap2 = bitmap.getGainmap();
            if (!(gainmap2 == null || (gainmapContents = gainmap2.getGainmapContents()) == null)) {
                gainmapContents.recycle();
            }
            bitmap.setGainmap(null);
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    public final void b(Bitmap bitmap, float f) {
        boolean z;
        o60 o60;
        if (bitmap == null && this.h == null) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            o60 = this;
        } else {
            o60 = null;
        }
        if (o60 == null) {
            kg8.H("AiLightingPipelineImpl", 3, a.INSTANCE);
            return;
        }
        this.f7898a.B(new Runnable(bitmap, f) { // from class: com.oplus.aiunit.vision.n60
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ float c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                o60.a(o60.this, this.b, this.c);
            }
        });
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v2, resolved type: com.oplus.aiunit.vision.a0k */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.oplus.gallery.framework.abilities.editing.sink.IAvSink, com.oplus.gallery.framework.abilities.editing.sink.b] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rba, kotlin.Unit> r11) {
        /*
            r10 = this;
            long r4 = java.lang.System.currentTimeMillis()
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            com.oplus.gallery.framework.abilities.editing.sink.b r7 = new com.oplus.gallery.framework.abilities.editing.sink.b
            int r8 = com.oplus.aiunit.vision.wp4.b.d
            com.oplus.aiunit.vision.o60$b r9 = new com.oplus.aiunit.vision.o60$b
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r6
            r0.<init>(r1, r2, r3, r4)
            r7.<init>(r8, r8, r9)
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r10 = r10.f7898a
            com.oplus.aiunit.vision.a0k r10 = r10.b
            com.oplus.gallery.framework.abilities.editing.sink.IAvSink$AvSinkType r11 = com.oplus.gallery.framework.abilities.editing.sink.IAvSink.AvSinkType.BITMAP
            r10.c(r11, r7)
            r6.element = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o60.c(kotlin.jvm.functions.Function2):void");
    }

    public final void d() {
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.h("OperatingVM/EffectUsage", this.m);
            xpa.h("Pipeline/EditorResultState", this.o);
        }
    }

    /* compiled from: AiLightingPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<Bitmap, rba, Unit> {
        final /* synthetic */ Function2<Bitmap, rba, Unit> $onBitmapReceive;
        final /* synthetic */ Ref.ObjectRef<com.oplus.gallery.framework.abilities.editing.sink.b> $stackTopBitmapSink;
        final /* synthetic */ long $startTime;
        final /* synthetic */ o60 this$0;

        /* compiled from: AiLightingPipelineImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Bitmap bitmap, long j) {
                super(0);
                this.$bitmap = bitmap;
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[requestStackTopBitmap], bitmap size=(");
                zgl.a(this.$bitmap, sb, FileHighlighter.PARAMS_DIVIDER);
                rpb.a(this.$bitmap, sb, "), cost time=");
                long j = this.$startTime;
                kg8 kg8 = kg8.f6299a;
                return wr3.a(j, sb);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rba, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(o60 o60, Function2<? super Bitmap, ? super rba, Unit> function2, Ref.ObjectRef<com.oplus.gallery.framework.abilities.editing.sink.b> objectRef, long j) {
            super(2);
            this.this$0 = o60;
            this.$onBitmapReceive = function2;
            this.$stackTopBitmapSink = objectRef;
            this.$startTime = j;
        }

        public final void invoke(Bitmap bitmap, rba rba) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            kg8.c("AiLightingPipelineImpl", 3, new a(bitmap, this.$startTime));
            if (!this.this$0.g) {
                this.$onBitmapReceive.invoke(bitmap, rba);
            }
            Ref.ObjectRef<com.oplus.gallery.framework.abilities.editing.sink.b> objectRef = this.$stackTopBitmapSink;
            com.oplus.gallery.framework.abilities.editing.sink.b bVar = objectRef.element;
            if (bVar != null) {
                this.this$0.f7898a.b.K(IAvSink.AvSinkType.BITMAP, bVar);
                objectRef.element = null;
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
            invoke(bitmap, rba);
            return Unit.INSTANCE;
        }
    }
}
