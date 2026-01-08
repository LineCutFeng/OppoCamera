package com.oplus.gallery.photoeditor.renderer;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.util.ArrayMap;
import android.view.SurfaceHolder;
import androidx.core.view.ViewCompat;
import androidx.graphics.lowlatency.BufferInfo;
import androidx.graphics.opengl.FrameBuffer;
import androidx.graphics.opengl.GLFrameBufferRenderer;
import androidx.graphics.opengl.GLRenderer;
import androidx.graphics.opengl.egl.EGLManager;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.aw;
import com.oplus.aiunit.vision.eri;
import com.oplus.aiunit.vision.es9;
import com.oplus.aiunit.vision.f7j;
import com.oplus.aiunit.vision.gbn;
import com.oplus.aiunit.vision.gkl;
import com.oplus.aiunit.vision.gsi;
import com.oplus.aiunit.vision.ib3;
import com.oplus.aiunit.vision.ioa;
import com.oplus.aiunit.vision.iri;
import com.oplus.aiunit.vision.isi;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pkd;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.sb5;
import com.oplus.aiunit.vision.seb;
import com.oplus.aiunit.vision.tja;
import com.oplus.aiunit.vision.wjd;
import com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RendererAdapter.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photoeditor/renderer/RendererAdapter;", "Landroidx/graphics/opengl/GLRenderer$EGLContextCallback;", "Landroidx/graphics/opengl/GLFrameBufferRenderer$Callback;", "Landroid/view/SurfaceHolder$Callback;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRendererAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RendererAdapter.kt\ncom/oplus/gallery/photoeditor/renderer/RendererAdapter\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,335:1\n215#2,2:336\n*S KotlinDebug\n*F\n+ 1 RendererAdapter.kt\ncom/oplus/gallery/photoeditor/renderer/RendererAdapter\n*L\n250#1:336,2\n*E\n"})
/* loaded from: classes10.dex */
public final class RendererAdapter implements GLRenderer.EGLContextCallback, GLFrameBufferRenderer.Callback, SurfaceHolder.Callback {
    public static final Set<seb> j;

    /* renamed from: a  reason: collision with root package name */
    public final EditingSurfaceView f15141a;
    public final GLRenderer b;
    public final es9 g;
    public Color h;
    public final Lazy c = LazyKt.lazy(f.INSTANCE);
    public final eri d = eri.b.a();
    public final eri e = eri.b.a();
    public final Set<tja> f = Collections.synchronizedSet(new HashSet());
    public Function0<Unit> i = e.INSTANCE;

    /* compiled from: RendererAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Result<? extends Unit>> {
        final /* synthetic */ SurfaceControlCompat $targetSurfaceControl;
        final /* synthetic */ SurfaceControlCompat.Transaction $transaction;
        final /* synthetic */ long $vsyncId;
        final /* synthetic */ RendererAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(RendererAdapter rendererAdapter, SurfaceControlCompat.Transaction transaction, long j, SurfaceControlCompat surfaceControlCompat) {
            super(0);
            this.this$0 = rendererAdapter;
            this.$transaction = transaction;
            this.$vsyncId = j;
            this.$targetSurfaceControl = surfaceControlCompat;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Result<? extends Unit> invoke() {
            return Result.m98boximpl(m86invoked1pmJ48());
        }

        /* renamed from: invoke-d1pmJ48  reason: not valid java name */
        public final Object m86invoked1pmJ48() {
            Object obj;
            RendererAdapter rendererAdapter = this.this$0;
            SurfaceControlCompat.Transaction transaction = this.$transaction;
            long j = this.$vsyncId;
            SurfaceControlCompat surfaceControlCompat = this.$targetSurfaceControl;
            try {
                Result.Companion companion = Result.Companion;
                Lazy lazy = gbn.f4514a;
                if (gbn.d()) {
                    gkl.b(transaction).setFrameTimeline(j);
                }
                rendererAdapter.g.e(rendererAdapter.e, transaction, surfaceControlCompat);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.l("RendererAdapter", 3, "[onDrawComplete] error", r0);
            }
            return obj;
        }
    }

    /* compiled from: RendererAdapter.kt */
    @SourceDebugExtension({"SMAP\nRendererAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RendererAdapter.kt\ncom/oplus/gallery/photoeditor/renderer/RendererAdapter$onDrawFrame$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,335:1\n468#2:336\n414#2:337\n1238#3,4:338\n1855#3,2:342\n*S KotlinDebug\n*F\n+ 1 RendererAdapter.kt\ncom/oplus/gallery/photoeditor/renderer/RendererAdapter$onDrawFrame$1\n*L\n163#1:336\n163#1:337\n163#1:338,4\n186#1:342,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ BufferInfo $bufferInfo;
        final /* synthetic */ EGLManager $eglManager;
        final /* synthetic */ int $height;
        final /* synthetic */ float[] $transform;
        final /* synthetic */ int $width;
        final /* synthetic */ RendererAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(RendererAdapter rendererAdapter, EGLManager eGLManager, int i, int i2, BufferInfo bufferInfo, float[] fArr) {
            super(0);
            this.this$0 = rendererAdapter;
            this.$eglManager = eGLManager;
            this.$width = i;
            this.$height = i2;
            this.$bufferInfo = bufferInfo;
            this.$transform = fArr;
        }

        /* JADX WARNING: Removed duplicated region for block: B:35:0x018f  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x0190  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x0194  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x0195  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x019a A[Catch: all -> 0x01fa, TryCatch #1 {all -> 0x01fa, blocks: (B:3:0x000c, B:4:0x0046, B:13:0x0088, B:14:0x0089, B:15:0x00b2, B:17:0x00b8, B:18:0x00d9, B:20:0x013e, B:25:0x0149, B:27:0x014d, B:33:0x0161, B:41:0x0196, B:43:0x019a, B:45:0x01a1, B:47:0x01c7, B:50:0x01cd, B:51:0x01d5, B:52:0x01e0, B:54:0x01e6, B:55:0x01f0, B:5:0x0047, B:6:0x005f, B:8:0x0065, B:9:0x006f, B:11:0x0083, B:12:0x0086), top: B:62:0x000c }] */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x019f  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x01c7 A[Catch: all -> 0x01fa, TryCatch #1 {all -> 0x01fa, blocks: (B:3:0x000c, B:4:0x0046, B:13:0x0088, B:14:0x0089, B:15:0x00b2, B:17:0x00b8, B:18:0x00d9, B:20:0x013e, B:25:0x0149, B:27:0x014d, B:33:0x0161, B:41:0x0196, B:43:0x019a, B:45:0x01a1, B:47:0x01c7, B:50:0x01cd, B:51:0x01d5, B:52:0x01e0, B:54:0x01e6, B:55:0x01f0, B:5:0x0047, B:6:0x005f, B:8:0x0065, B:9:0x006f, B:11:0x0083, B:12:0x0086), top: B:62:0x000c }] */
        /* JADX WARNING: Removed duplicated region for block: B:48:0x01ca  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x01cd A[Catch: all -> 0x01fa, TryCatch #1 {all -> 0x01fa, blocks: (B:3:0x000c, B:4:0x0046, B:13:0x0088, B:14:0x0089, B:15:0x00b2, B:17:0x00b8, B:18:0x00d9, B:20:0x013e, B:25:0x0149, B:27:0x014d, B:33:0x0161, B:41:0x0196, B:43:0x019a, B:45:0x01a1, B:47:0x01c7, B:50:0x01cd, B:51:0x01d5, B:52:0x01e0, B:54:0x01e6, B:55:0x01f0, B:5:0x0047, B:6:0x005f, B:8:0x0065, B:9:0x006f, B:11:0x0083, B:12:0x0086), top: B:62:0x000c }] */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x01e6 A[Catch: all -> 0x01fa, LOOP:2: B:52:0x01e0->B:54:0x01e6, LOOP_END, TryCatch #1 {all -> 0x01fa, blocks: (B:3:0x000c, B:4:0x0046, B:13:0x0088, B:14:0x0089, B:15:0x00b2, B:17:0x00b8, B:18:0x00d9, B:20:0x013e, B:25:0x0149, B:27:0x014d, B:33:0x0161, B:41:0x0196, B:43:0x019a, B:45:0x01a1, B:47:0x01c7, B:50:0x01cd, B:51:0x01d5, B:52:0x01e0, B:54:0x01e6, B:55:0x01f0, B:5:0x0047, B:6:0x005f, B:8:0x0065, B:9:0x006f, B:11:0x0083, B:12:0x0086), top: B:62:0x000c }] */
        /* JADX WARNING: Removed duplicated region for block: B:60:0x020b  */
        /* JADX WARNING: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 532
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.renderer.RendererAdapter.b.invoke():void");
        }
    }

    /* compiled from: RendererAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ RendererAdapter this$0;

        /* compiled from: RendererAdapter.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onEGLContextCreated: is called.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(RendererAdapter rendererAdapter) {
            super(0);
            this.this$0 = rendererAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("RendererAdapter", 3, a.INSTANCE);
            RendererAdapter rendererAdapter = this.this$0;
            synchronized (rendererAdapter.d) {
                eri eri = rendererAdapter.d;
                seb.a aVar = seb.d;
                pkd pkd = pkd.d;
                eri.n(aVar.a(pkd, "mixRatio"), Float.valueOf(1.0f));
                rendererAdapter.d.n(aVar.a(pkd, "texturePool"), new f7j(rendererAdapter.e, RendererAdapter.j));
                Unit unit = Unit.INSTANCE;
            }
            gsi.b bVar = gsi.d;
            ((sb5) this.this$0.c.getValue()).e(null);
            this.this$0.g.b();
        }
    }

    /* compiled from: RendererAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ RendererAdapter this$0;

        /* compiled from: RendererAdapter.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onEGLContextDestroyed: is called.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(RendererAdapter rendererAdapter) {
            super(0);
            this.this$0 = rendererAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("RendererAdapter", 3, a.INSTANCE);
            this.this$0.getClass();
            qi8.b("RendererAdapter.clearCache", isi.INSTANCE);
            this.this$0.g.f();
        }
    }

    /* compiled from: RendererAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    /* compiled from: RendererAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<sb5> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final sb5 invoke() {
            gsi.d.getClass();
            return (sb5) gsi.b.b(sb5.class);
        }
    }

    static {
        seb.a aVar = seb.d;
        ArrayMap<String, pkd> arrayMap = pkd.c;
        pkd pkd = pkd.d;
        j = SetsKt.setOf((Object[]) new seb[]{aVar.a(pkd, "imageTexture"), aVar.a(pkd, "thumbnail"), aVar.a(pkd, "imageGainmapTexture"), aVar.a(pkd, "videoTexture")});
    }

    public RendererAdapter(EditingSurfaceView editingSurfaceView, GLRenderer gLRenderer) {
        Intrinsics.checkNotNullParameter(editingSurfaceView, "editingSurfaceView");
        Intrinsics.checkNotNullParameter(gLRenderer, "glRenderer");
        this.f15141a = editingSurfaceView;
        this.b = gLRenderer;
        wjd<eri> wjd = eri.c;
        this.g = new es9(editingSurfaceView);
        Color valueOf = Color.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        this.h = valueOf;
    }

    public final void c(seb seb, Object obj) {
        ioa ioa;
        Intrinsics.checkNotNullParameter(seb, "keyName");
        synchronized (this.d) {
            this.d.n(seb, obj);
            if (obj instanceof ioa) {
                ioa = (ioa) obj;
            } else {
                ioa = null;
            }
            if (ioa != null) {
                iri.a(this.d, ioa);
            }
        }
    }

    @Override // androidx.graphics.opengl.GLFrameBufferRenderer.Callback
    @SuppressLint({"NewApi"})
    public final void onDrawComplete(SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction, FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "targetSurfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(frameBuffer, "frameBuffer");
        long a2 = ib3.a(this.f15141a.getChoreographer());
        qi8.b(aw.a("RendererAdapter.onDrawComplete ", a2), new a(this, transaction, a2, surfaceControlCompat));
    }

    @Override // androidx.graphics.opengl.GLFrameBufferRenderer.Callback
    public final void onDrawFrame(EGLManager eGLManager, int i, int i2, BufferInfo bufferInfo, float[] fArr) {
        Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
        Intrinsics.checkNotNullParameter(bufferInfo, "bufferInfo");
        Intrinsics.checkNotNullParameter(fArr, "transform");
        qi8.b("RendererAdapter.onDrawFrame", new b(this, eGLManager, i, i2, bufferInfo, fArr));
    }

    @Override // androidx.graphics.opengl.GLRenderer.EGLContextCallback
    public final void onEGLContextCreated(EGLManager eGLManager) {
        Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
        qi8.b("RendererAdapter.onEGLContextCreated", new c(this));
    }

    @Override // androidx.graphics.opengl.GLRenderer.EGLContextCallback
    public final void onEGLContextDestroyed(EGLManager eGLManager) {
        Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
        qi8.b("RendererAdapter.onEGLContextDestroyed", new d(this));
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        kg8.w("RendererAdapter", 3, "[surfaceChanged]");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        kg8.w("RendererAdapter", 3, "[surfaceCreated]");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        kg8.w("RendererAdapter", 3, "[surfaceDestroyed]");
        this.i.invoke();
    }
}
