package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Size;
import com.oplus.aiunit.vision.uh1;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.framework.abilities.editing.editor.EditorRequestResult;
import com.oplus.gallery.framework.editingability.cache.ByteArrayContent;
import com.oplus.gallery.framework.editingability.cache.IContent;
import com.oplus.gallery.framework.editingability.cache.TextureContent;
import com.oplus.gallery.framework.editingability.pipeline.ExpectedDisplayMode;
import com.oplus.gallery.framework.editingability.pipeline.PipelineOutFrameType;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import com.oplus.gallery.framework.editingability.pipeline.frame.a;
import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import com.oplus.gallery.framework.editingability.pipeline.source.RenderCacheKeyType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FramePipelineDriver.kt */
@SourceDebugExtension({"SMAP\nFramePipelineDriver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FramePipelineDriver.kt\ncom/oplus/gallery/framework/editingability/pipeline/FramePipelineDriver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,960:1\n1864#2,2:961\n1866#2:966\n1864#2,3:973\n1855#2,2:977\n1855#2,2:979\n1855#2,2:981\n1855#2,2:983\n1855#2,2:987\n1855#2,2:989\n46#3,3:963\n46#3,3:967\n46#3,3:970\n1#4:976\n32#5,2:985\n*S KotlinDebug\n*F\n+ 1 FramePipelineDriver.kt\ncom/oplus/gallery/framework/editingability/pipeline/FramePipelineDriver\n*L\n264#1:961,2\n264#1:966\n356#1:973,3\n597#1:977,2\n623#1:979,2\n758#1:981,2\n763#1:983,2\n871#1:987,2\n259#1:989,2\n281#1:963,3\n321#1:967,3\n328#1:970,3\n864#1:985,2\n*E\n"})
/* loaded from: classes9.dex */
public final class i88 {

    /* renamed from: a  reason: collision with root package name */
    public final e98 f5386a;
    public final ozj b;
    public final x58 c;
    public final jo0 d;
    public final se8 e;
    public final sah g;
    public boolean h;
    public final Lazy f = LazyKt.lazy(k88.INSTANCE);
    public final Lazy i = LazyKt.lazy(l88.INSTANCE);
    public final Lazy j = LazyKt.lazy(m88.INSTANCE);
    public ExpectedDisplayMode k = ExpectedDisplayMode.DISPLAY_SDR;

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5387a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PipelineOutFrameType.values().length];
            try {
                iArr[PipelineOutFrameType.OUT_FRAME_FOR_SINK_PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PipelineOutFrameType.OUT_FRAME_FOR_SINK_GET_BITMAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PipelineOutFrameType.OUT_FRAME_FOR_SINK_OUTPUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5387a = iArr;
            int[] iArr2 = new int[BaseFrame.MemoryLocation.values().length];
            try {
                iArr2[BaseFrame.MemoryLocation.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[BaseFrame.MemoryLocation.GPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ow5 $algoData;
        final /* synthetic */ int $requestCode;
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(i88 i88, ow5 ow5, int i) {
            super(0);
            this.this$0 = i88;
            this.$algoData = ow5;
            this.$requestCode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[executeAlgoSuccess], sessionName = " + this.this$0.b.f8285a + ", effectName = " + this.$algoData.b.f4131a.b() + ", requestCode = " + this.$requestCode;
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doRenderEffect] return null by Input source is not valid";
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ ow5 $algoData;
        final /* synthetic */ int $requestCode;
        final /* synthetic */ BaseFrame $sourceFrame;
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(i88 i88, ow5 ow5, int i, BaseFrame baseFrame) {
            super(0);
            this.this$0 = i88;
            this.$algoData = ow5;
            this.$requestCode = i;
            this.$sourceFrame = baseFrame;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doRenderEffect], sessionName = " + this.this$0.b.f8285a + ", effectName = " + this.$algoData.b.f4131a.b() + ", requestCode = " + this.$requestCode + ", sourceFrame = " + this.$sourceFrame;
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ yn0 $algoArgumentAccessor;
        final /* synthetic */ String $effectName;
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(i88 i88, String str, yn0 yn0) {
            super(0);
            this.this$0 = i88;
            this.$effectName = str;
            this.$algoArgumentAccessor = yn0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doRenderEffect], sessionName = " + this.this$0.b.f8285a + ", algo getInputInfo fail,algo = " + this.$effectName + ", errorInfo = " + f98.a(this.$algoArgumentAccessor);
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ String $effectName;
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(i88 i88, String str) {
            super(0);
            this.this$0 = i88;
            this.$effectName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doRenderEffect], sessionName = " + this.this$0.b.f8285a + ", algo prepareInputResource fail, algo = " + this.$effectName;
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ yn0 $algoArgumentAccessor;
        final /* synthetic */ String $effectName;
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(i88 i88, String str, yn0 yn0) {
            super(0);
            this.this$0 = i88;
            this.$effectName = str;
            this.$algoArgumentAccessor = yn0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doRenderEffect], sessionName = " + this.this$0.b.f8285a + ",algo getOutputInfo fail, algo = " + this.$effectName + ", errorInfo = " + f98.a(this.$algoArgumentAccessor);
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ String $effectName;
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(i88 i88, String str) {
            super(0);
            this.this$0 = i88;
            this.$effectName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doRenderEffect], sessionName = " + this.this$0.b.f8285a + ", algo prepareOutputResourcePair fail, algo = " + this.$effectName;
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ yn0 $algoArgumentAccessor;
        final /* synthetic */ String $effectName;
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(i88 i88, String str, yn0 yn0) {
            super(0);
            this.this$0 = i88;
            this.$effectName = str;
            this.$algoArgumentAccessor = yn0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doRenderEffect], sessionName = " + this.this$0.b.f8285a + ", algo onBindGL fail, algo = " + this.$effectName + ", errorInfo = " + f98.a(this.$algoArgumentAccessor);
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ yn0 $algoArgumentAccessor;
        final /* synthetic */ String $effectName;
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(i88 i88, String str, yn0 yn0) {
            super(0);
            this.this$0 = i88;
            this.$effectName = str;
            this.$algoArgumentAccessor = yn0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doRenderEffect], sessionName = " + this.this$0.b.f8285a + ", algo execute fail, algo = " + this.$effectName + ", errorInfo = " + f98.a(this.$algoArgumentAccessor);
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ i88 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(i88 i88) {
            super(0);
            this.this$0 = i88;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[doRenderLayerPipeline], sessionName = "), this.this$0.b.f8285a, ",hitGpuFrameCacheAndReplace GpuFrame hit cache fail");
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ ow5 $driverAlgo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(ow5 ow5) {
            super(0);
            this.$driverAlgo = ow5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doRenderLayerPipeline], doRenderEffect name = " + this.$driverAlgo.b.f4131a.b() + " fail";
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ mp6 $editorResultState;
        final /* synthetic */ fh1 $effectUsage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(fh1 fh1, mp6 mp6) {
            super(0);
            this.$effectUsage = fh1;
            this.$editorResultState = mp6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[executeAlgoFailed] execute algo = " + this.$effectUsage.f4131a.b() + " failed, editorResultState = " + this.$editorResultState;
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveOutputFrameToCache] return by stopped";
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ fh1 $effectUsage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(fh1 fh1) {
            super(0);
            this.$effectUsage = fh1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveOutputFrameToCache] render effectUsage " + this.$effectUsage.f4131a.b() + ", no caching required";
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ fh1 $effectUsage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(fh1 fh1) {
            super(0);
            this.$effectUsage = fh1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveOutputFrameToCache] effect " + this.$effectUsage.f4131a.b();
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveOutputFrameToCache], cpuFrame getAPairOfHdrBitmaps, baseBitmap is null";
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveOutputFrameToCache], cpuFrame getAPairOfHdrBitmaps, gainBitmap is null";
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveOutputFrameToCache], gpuFrame getAPairOfHdrBitmaps, baseBitmap is null";
        }
    }

    /* compiled from: FramePipelineDriver.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function0<String> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveOutputFrameToCache], gpuFrame getAPairOfHdrBitmaps, gainBitmap is null";
        }
    }

    public i88(e98 e98, Application application, ozj ozj, EGLContext eGLContext, x58 x58, jo0 jo0, k89 k89) {
        Intrinsics.checkNotNullParameter(e98, "driverCallback");
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(ozj, "sessionConfig");
        Intrinsics.checkNotNullParameter(eGLContext, "eglContext");
        Intrinsics.checkNotNullParameter(x58, "bitmapPool");
        Intrinsics.checkNotNullParameter(jo0, "algoSourcePool");
        Intrinsics.checkNotNullParameter(k89, "gpuFrameManager");
        this.f5386a = e98;
        this.b = ozj;
        this.c = x58;
        this.d = jo0;
        se8 se8 = new se8(application, eGLContext, k89);
        this.e = se8;
        this.g = new sah(se8, x58);
        g().b(1, new f88(this));
        g().b(2, new com.oplus.gallery.framework.editingability.pipeline.a(this));
        g().b(3, new g88(this));
        g().b(4, new h88(this));
        mn9 g2 = g();
        HandlerThread handlerThread = g2.f7244a;
        handlerThread.start();
        g2.b = new Handler(handlerThread.getLooper(), new kn9(g2));
        mn9.a(g(), 1, null, null, 14);
    }

    public static final void d(Ref.ObjectRef objectRef, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m68 m68 = (m68) it.next();
            m68.f7059a.f5771a.l();
            j68 j68 = m68.b;
            if (j68 != null) {
                j68.f5771a.l();
            }
        }
        BaseFrame baseFrame = (BaseFrame) objectRef.element;
        if (baseFrame != null) {
            baseFrame.l();
        }
        objectRef.element = null;
    }

    public static Pair e(yn0 yn0, int i2, fh1 fh1) {
        Pair<Integer, String> a2 = f98.a(yn0);
        mp6 mp6 = new mp6(i2, EditorRequestResult.RESULT_FAILURE_BY_DRIVE_ALGO_SOURCE_ERROR, a2.getFirst().intValue(), a2.getSecond());
        LinkedHashSet<Function1> linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = fh1.j;
        linkedHashSet.addAll(linkedHashSet2);
        for (Function1 function1 : linkedHashSet) {
            function1.invoke(mp6);
        }
        linkedHashSet2.clear();
        yn0.w();
        kg8.s("Editor#FramePipelineDriver", 3, null, new m(fh1, mp6), 4);
        return new Pair(null, mp6);
    }

    public static Pair f(yn0 yn0, int i2, BaseFrame baseFrame, fh1 fh1) {
        ArrayMap<String, Object> arrayMap = yn0.g;
        if (!arrayMap.isEmpty()) {
            yn0.f12620a.i(arrayMap);
        }
        Pair<Integer, String> a2 = f98.a(yn0);
        mp6 mp6 = new mp6(i2, EditorRequestResult.RESULT_SUCCESS, a2.getFirst().intValue(), a2.getSecond());
        LinkedHashSet<Function1> linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = fh1.j;
        linkedHashSet.addAll(linkedHashSet2);
        for (Function1 function1 : linkedHashSet) {
            function1.invoke(mp6);
        }
        linkedHashSet2.clear();
        yn0.w();
        return new Pair(baseFrame, mp6);
    }

    public static void k(ArrayList arrayList, BaseFrame baseFrame, BaseFrame baseFrame2) {
        arrayList.add(baseFrame);
        if (baseFrame2 != null) {
            arrayList.add(baseFrame2);
        }
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BaseFrame) it.next()).l();
        }
    }

    public final BaseFrame a(BaseFrame baseFrame, ArrayList arrayList) {
        String str;
        if (!(baseFrame instanceof com.oplus.gallery.framework.editingability.pipeline.frame.d) || baseFrame.v() != BaseFrame.ColorFormat.ARGB_F16 || Intrinsics.areEqual(baseFrame.j(), yk4.j())) {
            return baseFrame;
        }
        com.oplus.gallery.framework.editingability.pipeline.frame.d dVar = (com.oplus.gallery.framework.editingability.pipeline.frame.d) baseFrame;
        float f2 = dVar.o;
        String name = baseFrame.j().getName();
        ColorSpace.Rgb e2 = yk4.e();
        if (e2 != null) {
            str = e2.getName();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(name, str)) {
            dVar.o = 1.0f;
        }
        com.oplus.gallery.framework.editingability.pipeline.frame.d d2 = this.e.d(dVar, baseFrame.j(), yk4.j(), f2);
        if (d2 == null) {
            return baseFrame;
        }
        d2.d(baseFrame.o());
        d2.c(baseFrame.i());
        d2.u(baseFrame.s());
        LinkedHashMap d3 = com.oplus.gallery.framework.editingability.pipeline.frame.a.d(baseFrame.k());
        Intrinsics.checkNotNullParameter(d3, "<set-?>");
        d2.m = d3;
        d2.q = baseFrame.h();
        arrayList.add(baseFrame);
        return d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r0v168. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r14v33. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v182. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v201. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v205. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v207. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v209. Raw type applied. Possible types: T */
    /* JADX WARN: Type inference failed for: r43v0, types: [com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor, T, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame, java.lang.Object, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFrameMetaAccessor] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Throwable, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Throwable, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Throwable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r0v213, types: [T, java.lang.Object, com.oplus.gallery.framework.editingability.pipeline.frame.d] */
    /* JADX WARN: Type inference failed for: r9v30, types: [T, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v48, types: [com.oplus.gallery.framework.editingability.pipeline.frame.b] */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x05a3, code lost:
        if (r9 != 2) goto L_0x05aa;
     */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0354  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0375  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x041b  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x042b  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x043d  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0478  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x0480  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x050e  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x0593  */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x05b2  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x06f8  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x071d  */
    /* JADX WARNING: Removed duplicated region for block: B:337:0x0862  */
    /* JADX WARNING: Removed duplicated region for block: B:349:0x0877  */
    /* JADX WARNING: Removed duplicated region for block: B:350:0x0879  */
    /* JADX WARNING: Removed duplicated region for block: B:355:0x0881  */
    /* JADX WARNING: Removed duplicated region for block: B:356:0x0883  */
    /* JADX WARNING: Removed duplicated region for block: B:361:0x088b  */
    /* JADX WARNING: Removed duplicated region for block: B:362:0x088d  */
    /* JADX WARNING: Removed duplicated region for block: B:364:0x0892  */
    /* JADX WARNING: Removed duplicated region for block: B:381:0x08e0  */
    /* JADX WARNING: Removed duplicated region for block: B:382:0x08f0  */
    /* JADX WARNING: Unknown variable types count: 5 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame, com.oplus.aiunit.vision.mp6> b(com.oplus.aiunit.vision.ow5 r42, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame r43, android.graphics.ColorSpace r44, int r45) {
        /*
        // Method dump skipped, instructions count: 2943
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i88.b(com.oplus.aiunit.vision.ow5, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame, android.graphics.ColorSpace, int):kotlin.Pair");
    }

    public final Pair<BaseFrame, mp6> c(j68 j68, int i2, PipelineOutFrameType pipelineOutFrameType) {
        fh1 fh1;
        boolean z;
        String str;
        String g2;
        boolean z2;
        Unit unit;
        boolean z3;
        boolean z4;
        Iterator it;
        String str2;
        ColorSpace colorSpace;
        Object obj;
        TextureContent textureContent;
        boolean z5;
        String str3 = "Editor#FramePipelineDriver";
        f96.c(i2, str3, "[doRenderLayerPipeline]");
        com.oplus.gallery.framework.editingability.pipeline.frame.d dVar = j68.f5771a;
        int i3 = 4;
        Throwable th = null;
        if (dVar instanceof com.oplus.gallery.framework.editingability.pipeline.frame.d) {
            Collection<com.oplus.gallery.framework.editingability.pipeline.frame.d> values = h().values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            Iterator<T> it2 = values.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (((com.oplus.gallery.framework.editingability.pipeline.frame.d) obj).b == ((com.oplus.gallery.framework.editingability.pipeline.frame.d) dVar).b) {
                    z5 = true;
                    continue;
                } else {
                    z5 = false;
                    continue;
                }
                if (z5) {
                    break;
                }
            }
            com.oplus.gallery.framework.editingability.pipeline.frame.d dVar2 = (com.oplus.gallery.framework.editingability.pipeline.frame.d) obj;
            if (dVar2 != null) {
                kg8.c(str3, 3, new n88(this, dVar2));
                o88 o88 = new o88(dVar2, this);
                String g3 = dVar.g();
                if (g3 != null) {
                    uh1 uh1 = (uh1) this.f5386a;
                    uh1.getClass();
                    f71 f71 = uh1.c;
                    f71.getClass();
                    Intrinsics.checkNotNullParameter(g3, "cacheKey");
                    fic fic = f71.f4015a;
                    IContent c2 = fic.c(g3);
                    if (c2 instanceof TextureContent) {
                        textureContent = (TextureContent) c2;
                    } else {
                        textureContent = null;
                    }
                    if (textureContent != null) {
                        textureContent.setInUse(false);
                        fic.d(g3, textureContent);
                    }
                }
                Intrinsics.checkNotNullParameter(o88, "<this>");
                Intrinsics.checkNotNullParameter(str3, TriggerEvent.NOTIFICATION_TAG);
                Intrinsics.checkNotNullParameter("hitGpuEffectRenderCacheAndReplace copyFrame", "methodName");
                long nanoTime = System.nanoTime();
                com.oplus.gallery.framework.editingability.pipeline.frame.d invoke = o88.invoke();
                kg8.c(str3, 3, new t98("hitGpuEffectRenderCacheAndReplace copyFrame", ((double) (System.nanoTime() - nanoTime)) / 1000000.0d));
                dVar = invoke;
            } else {
                kg8.s(str3, 3, null, p88.INSTANCE, 4);
                dVar = null;
            }
        }
        if (dVar == null) {
            kg8.s(str3, 3, null, new k(this), 4);
            return new Pair<>(null, new mp6(i2, EditorRequestResult.RESULT_FAILURE_BY_REQUEST_PARAM_INVALID));
        }
        ColorSpace j2 = dVar.j();
        List<ow5> list = j68.b;
        ow5 ow5 = (ow5) CollectionsKt.lastOrNull((List<? extends Object>) list);
        if (ow5 != null) {
            fh1 = ow5.b;
        } else {
            fh1 = null;
        }
        if (fh1 != null) {
            z = fh1.h;
        } else {
            z = false;
        }
        Iterator it3 = list.iterator();
        int i4 = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ow5 ow52 = (ow5) next;
            f96.c(i2, str3, "[doRenderEffect], sessionName = " + this.b.f8285a + ", effectName = " + ow52.b.f4131a.b());
            Pair<BaseFrame, mp6> b2 = b(ow52, dVar, j2, i2);
            f96.d(i2);
            BaseFrame first = b2.getFirst();
            if (first == null) {
                kg8.s(str3, 3, th, new l(ow52), i3);
                return b2;
            }
            sah sah = this.g;
            List list2 = (List) sah.d.get(sah.c);
            if (list2 == null || !(!list2.isEmpty())) {
                z3 = false;
            } else {
                z3 = true;
            }
            List list3 = (List) sah.e.get(sah.c);
            if (list3 == null || !(!list3.isEmpty())) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z3 || z4) {
                colorSpace = j2;
                str2 = str3;
                it = it3;
                kg8.s("PipelineAbilityAccessor", 3, null, new tah(sah), 4);
                if (z3) {
                    kg8.s("PipelineAbilityAccessor", 3, null, new uah(sah), 4);
                }
                if (z4) {
                    kg8.s("PipelineAbilityAccessor", 3, null, new vah(sah), 4);
                }
            } else {
                kg8.c("PipelineAbilityAccessor", 3, new wah(sah));
                str2 = str3;
                colorSpace = j2;
                it = it3;
            }
            if (i4 != CollectionsKt.getLastIndex(list) && z) {
                fh1 fh12 = ow52.b;
                if (fh12.f4131a.a()) {
                    l(i2, first, fh12, false);
                }
            }
            it3 = it;
            dVar = first;
            i4 = i5;
            j2 = colorSpace;
            str3 = str2;
            i3 = 4;
            th = null;
        }
        if (fh1 != null) {
            str = str3;
            f96.c(i2, str, "[saveOutputFrameToCache]");
            l(i2, dVar, fh1, true);
            f96.d(i2);
        } else {
            str = str3;
        }
        if (!(pipelineOutFrameType == PipelineOutFrameType.OUT_FRAME_FOR_SINK_OUTPUT || (dVar instanceof com.oplus.gallery.framework.editingability.pipeline.frame.d) || (g2 = dVar.g()) == null)) {
            if (g2.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                g2 = null;
            }
            if (g2 != null) {
                BaseFrame b3 = f98.b(this.e, this.c, dVar, true, false);
                if (b3 != null) {
                    Intrinsics.checkNotNullParameter(g2, "parentKey");
                    j(new n89(ArraysKt___ArraysKt.joinToString$default(new String[]{g2, BaseFrame.MemoryLocation.GPU.toString()}, "-", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, tp1.INSTANCE, 30, (Object) null), RenderCacheKeyType.DECODER), (com.oplus.gallery.framework.editingability.pipeline.frame.d) b3, true, i2);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.s(str, 3, null, new c98(this), 4);
                }
            }
        }
        f96.d(i2);
        return new Pair<>(dVar, new mp6(i2, EditorRequestResult.RESULT_SUCCESS));
    }

    public final mn9 g() {
        return (mn9) this.f.getValue();
    }

    public final ConcurrentHashMap<n89, com.oplus.gallery.framework.editingability.pipeline.frame.d> h() {
        return (ConcurrentHashMap) this.i.getValue();
    }

    public final BaseFrame i(BaseFrame baseFrame, yn0 yn0) {
        Bitmap bitmap;
        BaseFrame b2;
        Bitmap bitmap2 = null;
        Object arg = yn0.getArg(Constants.GLOBAL_KEY_CUSTOMIZE_OUTPUT_PRIMARY_BITMAP, null);
        if (arg instanceof Bitmap) {
            bitmap = (Bitmap) arg;
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            return baseFrame;
        }
        x58 x58 = this.c;
        com.oplus.gallery.framework.editingability.pipeline.frame.b bVar = new com.oplus.gallery.framework.editingability.pipeline.frame.b(bitmap, x58);
        Object arg2 = yn0.getArg(Constants.GLOBAL_KEY_CUSTOMIZE_OUTPUT_GAIN_BITMAP, null);
        if (arg2 instanceof Bitmap) {
            bitmap2 = (Bitmap) arg2;
        }
        if (bitmap2 != null) {
            bVar.g = new com.oplus.gallery.framework.editingability.pipeline.frame.b(bitmap2, x58);
        } else if (!(baseFrame == null || (b2 = baseFrame.b()) == null)) {
            Bitmap bitmap3 = ((com.oplus.gallery.framework.editingability.pipeline.frame.b) b2).f14253a;
            Bitmap.Config config = bitmap3.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Intrinsics.checkNotNull(config);
            Bitmap copy = bitmap3.copy(config, true);
            Intrinsics.checkNotNullExpressionValue(copy, "copy(...)");
            bVar.g = new com.oplus.gallery.framework.editingability.pipeline.frame.b(copy, x58);
        }
        if (baseFrame != null) {
            baseFrame.l();
        }
        return bVar;
    }

    public final void j(n89 n89, com.oplus.gallery.framework.editingability.pipeline.frame.d dVar, boolean z, int i2) {
        com.oplus.gallery.framework.editingability.pipeline.frame.d dVar2 = h().get(n89);
        String str = n89.f7487a;
        e98 e98 = this.f5386a;
        if (dVar2 != null) {
            Boolean g2 = ((uh1) e98).g(str);
            Intrinsics.checkNotNullExpressionValue(g2, "getGpuFrameUseState(...)");
            if (g2.booleanValue()) {
                return;
            }
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (n89 n892 : h().keySet()) {
                if (n892.b == n89.b) {
                    Intrinsics.checkNotNull(n892);
                    arrayList.add(n892);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                n89 n893 = (n89) it.next();
                uh1 uh1 = (uh1) e98;
                if (!uh1.g(n893.f7487a).booleanValue()) {
                    com.oplus.gallery.framework.editingability.pipeline.frame.d remove = h().remove(n893);
                    if (remove != null) {
                        remove.l();
                    }
                    uh1.getClass();
                    uh1.h(new th1(0, uh1, n893.f7487a));
                }
            }
        }
        h().put(n89, dVar);
        uh1 uh12 = (uh1) e98;
        uh12.getClass();
        kg8.b("Editor#AvPipelineScheduler", 3, "[onSaveGpuFrame] requestCode:" + i2 + " cacheKey:" + str + " gpuFrame:" + dVar);
        uh12.h(new Function2(str, dVar) { // from class: com.oplus.aiunit.vision.hh1
            public final /* synthetic */ String b;
            public final /* synthetic */ d c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                String str2 = this.b;
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                uh1 uh13 = uh1.this;
                uh13.getClass();
                d dVar3 = this.c;
                int i3 = dVar3.b;
                ColorSpace colorSpace = dVar3.e;
                f71 f71 = uh13.c;
                f71.getClass();
                Intrinsics.checkNotNullParameter(str2, "cacheKey");
                Size size = dVar3.c;
                Intrinsics.checkNotNullParameter(size, "size");
                Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
                f71.f4015a.d(str2, new TextureContent(str2, 1, size.getWidth(), size.getHeight(), i3, colorSpace));
                return null;
            }
        });
    }

    public final void l(int i2, BaseFrame baseFrame, fh1 fh1, boolean z) {
        Pair pair;
        byte[] bArr;
        UltraHdrInfo ultraHdrInfo;
        byte[] e2;
        com.oplus.gallery.framework.editingability.pipeline.frame.b bVar;
        Bitmap bitmap;
        com.oplus.gallery.framework.editingability.pipeline.frame.d dVar;
        Bitmap bitmap2;
        com.oplus.gallery.framework.editingability.pipeline.frame.d dVar2;
        com.oplus.gallery.framework.editingability.pipeline.frame.d dVar3;
        Bitmap bitmap3;
        if (this.h) {
            kg8.H("Editor#FramePipelineDriver", 3, n.INSTANCE);
        } else if (!fh1.h) {
            kg8.c("Editor#FramePipelineDriver", 3, new o(fh1));
        } else {
            kg8.i("Editor#FramePipelineDriver", new p(fh1), 2);
            int i3 = a.b[baseFrame.e().ordinal()];
            byte[] bArr2 = null;
            if (i3 == 1) {
                Intrinsics.checkNotNull(baseFrame, "null cannot be cast to non-null type com.oplus.gallery.framework.editingability.pipeline.frame.CpuFrame");
                com.oplus.gallery.framework.editingability.pipeline.frame.b bVar2 = (com.oplus.gallery.framework.editingability.pipeline.frame.b) baseFrame;
                Intrinsics.checkNotNullParameter(bVar2, "<this>");
                Bitmap a2 = bVar2.b.a(bVar2.f14253a);
                BaseFrame baseFrame2 = bVar2.g;
                if (baseFrame2 instanceof com.oplus.gallery.framework.editingability.pipeline.frame.b) {
                    bVar = (com.oplus.gallery.framework.editingability.pipeline.frame.b) baseFrame2;
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    bitmap = bVar2.b.a(bVar.f14253a);
                } else {
                    bitmap = null;
                }
                Pair pair2 = new Pair(a2, bitmap);
                if (pair2.getFirst() == null) {
                    kg8.s("Editor#FramePipelineDriver", 3, null, q.INSTANCE, 4);
                    return;
                }
                if (BaseFrame.a.f(bVar2) && pair2.getSecond() == null) {
                    kg8.s("Editor#FramePipelineDriver", 3, null, r.INSTANCE, 4);
                }
                pair = pair2;
            } else if (i3 == 2) {
                Intrinsics.checkNotNull(baseFrame, "null cannot be cast to non-null type com.oplus.gallery.framework.editingability.pipeline.frame.GpuFrame");
                com.oplus.gallery.framework.editingability.pipeline.frame.d dVar4 = (com.oplus.gallery.framework.editingability.pipeline.frame.d) baseFrame;
                se8 se8 = this.e;
                Intrinsics.checkNotNullParameter(dVar4, "<this>");
                Intrinsics.checkNotNullParameter(se8, "glEngine");
                if (dVar4.p) {
                    Pair<Boolean, com.oplus.gallery.framework.editingability.pipeline.frame.d> g2 = se8.g(dVar4);
                    com.oplus.gallery.framework.editingability.pipeline.frame.d second = g2.getSecond();
                    if (second instanceof com.oplus.gallery.framework.editingability.pipeline.frame.d) {
                        dVar2 = second;
                    } else {
                        dVar2 = null;
                    }
                    if (!g2.getFirst().booleanValue() || dVar2 == null) {
                        kg8.s("GpuFrame", 3, null, j89.INSTANCE, 4);
                        pair = new Pair(null, null);
                    } else {
                        Bitmap c2 = se8.c(dVar2);
                        BaseFrame baseFrame3 = dVar2.j;
                        if (baseFrame3 instanceof com.oplus.gallery.framework.editingability.pipeline.frame.d) {
                            dVar3 = (com.oplus.gallery.framework.editingability.pipeline.frame.d) baseFrame3;
                        } else {
                            dVar3 = null;
                        }
                        if (dVar3 != null) {
                            bitmap3 = se8.c(dVar3);
                        } else {
                            bitmap3 = null;
                        }
                        dVar2.l();
                        pair = new Pair(c2, bitmap3);
                    }
                } else {
                    Bitmap c3 = se8.c(dVar4);
                    BaseFrame baseFrame4 = dVar4.j;
                    if (baseFrame4 instanceof com.oplus.gallery.framework.editingability.pipeline.frame.d) {
                        dVar = (com.oplus.gallery.framework.editingability.pipeline.frame.d) baseFrame4;
                    } else {
                        dVar = null;
                    }
                    if (dVar != null) {
                        bitmap2 = se8.c(dVar);
                    } else {
                        bitmap2 = null;
                    }
                    pair = new Pair(c3, bitmap2);
                }
                if (pair.getFirst() == null) {
                    kg8.s("Editor#FramePipelineDriver", 3, null, s.INSTANCE, 4);
                    return;
                }
                if (BaseFrame.a.f(dVar4) && !dVar4.p && pair.getSecond() == null) {
                    kg8.s("Editor#FramePipelineDriver", 3, null, t.INSTANCE, 4);
                }
                com.oplus.gallery.framework.editingability.pipeline.frame.d a3 = com.oplus.gallery.framework.editingability.pipeline.frame.e.a(dVar4, this.e);
                if (a3 != null) {
                    j(new n89(vdo.a(new StringBuilder(), fh1.l, "&GPU"), RenderCacheKeyType.EFFECT), a3, z, i2);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            e98 e98 = this.f5386a;
            Bitmap bitmap4 = (Bitmap) pair.getFirst();
            Bitmap bitmap5 = (Bitmap) pair.getSecond();
            Intrinsics.checkNotNullParameter(baseFrame, "<this>");
            int i4 = a.C0827a.f14252a[baseFrame.o().ordinal()];
            if (i4 == 1) {
                Object obj = baseFrame.k().get("local_hdr_metadata_info");
                if (obj instanceof byte[]) {
                    bArr = (byte[]) obj;
                } else {
                    bArr = null;
                }
                if (bArr != null) {
                    bArr2 = Arrays.copyOf(bArr, bArr.length);
                    Intrinsics.checkNotNullExpressionValue(bArr2, "copyOf(...)");
                }
            } else if (i4 == 2) {
                Object obj2 = baseFrame.k().get("ultra_hdr_metadata_info");
                if (obj2 instanceof UltraHdrInfo) {
                    ultraHdrInfo = (UltraHdrInfo) obj2;
                } else {
                    ultraHdrInfo = null;
                }
                if (!(ultraHdrInfo == null || (e2 = k78.e(ultraHdrInfo)) == null)) {
                    bArr2 = Arrays.copyOf(e2, e2.length);
                    Intrinsics.checkNotNullExpressionValue(bArr2, "copyOf(...)");
                }
            } else if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            String str = fh1.l;
            String k2 = fh1.k();
            String a4 = vdo.a(new StringBuilder(), fh1.l, "&Metadata");
            uh1 uh1 = (uh1) e98;
            uh1.getClass();
            kg8.b("Editor#AvPipelineScheduler", 3, "[onSaveCpuFrame] baseBitmapCacheKey:" + str + ", gainBitmapCacheKey:" + k2);
            String str2 = "image/jpeg";
            synchronized (uh1.i) {
                uh1.b bVar3 = uh1.i.get(Integer.valueOf(i2));
                if (bVar3 != null) {
                    try {
                        str2 = bVar3.f10809a.d.get(0).f9078a.get(0).f13034a.f13036a.d();
                    } catch (Exception unused) {
                        str2 = "image/jpeg";
                    }
                }
            }
            uh1.h(new Function2(str, bitmap4, str2, k2, bitmap5, a4, bArr2) { // from class: com.oplus.aiunit.vision.sh1
                public final /* synthetic */ String b;
                public final /* synthetic */ Bitmap c;
                public final /* synthetic */ String d;
                public final /* synthetic */ String e;
                public final /* synthetic */ Bitmap f;
                public final /* synthetic */ String g;
                public final /* synthetic */ byte[] h;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                    this.g = r7;
                    this.h = r8;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    byte[] bArr3;
                    Bitmap bitmap6;
                    Bitmap bitmap7;
                    CoroutineScope coroutineScope = (CoroutineScope) obj3;
                    Continuation continuation = (Continuation) obj4;
                    uh1 uh12 = uh1.this;
                    uh12.getClass();
                    String str3 = this.b;
                    boolean isEmpty = TextUtils.isEmpty(str3);
                    f71 f71 = uh12.c;
                    if (!isEmpty && (bitmap7 = this.c) != null) {
                        f71.e(bitmap7, str3, this.d);
                    }
                    String str4 = this.e;
                    if (!TextUtils.isEmpty(str4) && (bitmap6 = this.f) != null) {
                        f71.e(bitmap6, str4, "image/png");
                    }
                    String str5 = this.g;
                    if (TextUtils.isEmpty(str5) || (bArr3 = this.h) == null) {
                        return null;
                    }
                    f71.getClass();
                    Intrinsics.checkNotNullParameter(str5, "cacheKey");
                    Intrinsics.checkNotNullParameter(bArr3, "bytes");
                    fic fic = f71.f4015a;
                    fic.getClass();
                    Intrinsics.checkNotNullParameter(str5, "key");
                    if (fic.f4152a.e(fic.b(str5))) {
                        return null;
                    }
                    fic.d(str5, new ByteArrayContent(str5, 3, bArr3));
                    return null;
                }
            });
        }
    }
}
