package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.arch.core.util.Function;
import com.oplus.aiunit.vision.ai1;
import com.oplus.gallery.framework.abilities.editing.editor.EditorRequestResult;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.editingability.cache.IContent;
import com.oplus.gallery.framework.editingability.cache.TextureContent;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import com.oplus.gallery.framework.editingability.pipeline.frame.b;
import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: AvPipelineScheduler.java */
/* loaded from: classes9.dex */
public final class uh1 implements j78, e98 {

    /* renamed from: a  reason: collision with root package name */
    public final fic f10807a;
    public final x58 b;
    public final f71 c;
    public final n68 d;
    public final i88 e;
    public final jo0 f;
    public final ai1 g;
    public final Function1<? super mp6, Unit> l;
    public final v86 m;
    public final Function0<Unit> n;
    public long p;
    public int q;
    public final ozj s;
    public boolean j = false;
    public boolean r = false;
    public final ConcurrentLinkedQueue<mb8> k = new ConcurrentLinkedQueue<>();
    public final ConcurrentHashMap<Integer, b> h = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, b> i = new ConcurrentHashMap<>();
    public final ArrayList o = new ArrayList();

    /* compiled from: AvPipelineScheduler.java */
    /* loaded from: classes9.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10808a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[IAvSink.AvSinkType.values().length];
            c = iArr;
            try {
                iArr[IAvSink.AvSinkType.EMPTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[IAvSink.AvSinkType.BITMAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[IAvSink.AvSinkType.OUTPUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[IAvSink.AvSinkType.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[IAvSink.HdrFrameType.values().length];
            b = iArr2;
            try {
                iArr2[IAvSink.HdrFrameType.TYPE_LOCAL_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[IAvSink.HdrFrameType.TYPE_ULTRA_HDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[BaseFrame.MemoryLocation.values().length];
            f10808a = iArr3;
            try {
                iArr3[BaseFrame.MemoryLocation.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10808a[BaseFrame.MemoryLocation.GPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: AvPipelineScheduler.java */
    /* loaded from: classes9.dex */
    public static class b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final mb8 f10809a;
        @NonNull
        public final IAvSink b;

        public b(@NonNull mb8 mb8, @NonNull IAvSink iAvSink) {
            this.f10809a = mb8;
            this.b = iAvSink;
        }
    }

    /* compiled from: AvPipelineScheduler.java */
    /* loaded from: classes9.dex */
    public static class c implements IAvSink.c {

        /* renamed from: a  reason: collision with root package name */
        public WeakReference<uh1> f10810a = null;
    }

    public uh1(ah1 ah1, ai1 ai1, tg1 tg1, rg1 rg1, fic fic, ozj ozj, EGLContext eGLContext, Function1 function1, v86 v86, q96 q96) {
        this.g = ai1;
        this.s = ozj;
        jo0 jo0 = new jo0();
        this.f = jo0;
        k89 k89 = new k89();
        this.m = v86;
        o71 o71 = new o71(tg1);
        x58 x58 = new x58(ah1.f1927a);
        this.b = x58;
        f71 f71 = new f71(fic, tg1, o71, x58);
        this.c = f71;
        this.f10807a = fic;
        this.d = new n68(this, ozj, f71, o71, rg1, x58, jo0, k89);
        this.e = new i88(this, ah1.f1927a, ozj, eGLContext, x58, jo0, k89);
        this.l = function1;
        this.n = q96;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0035 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r19) {
        /*
        // Method dump skipped, instructions count: 255
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uh1.a(boolean):void");
    }

    public final void b(String str) {
        Iterator<mb8> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().X(str);
        }
        this.k.clear();
        synchronized (this.h) {
            for (Map.Entry<Integer, b> entry : this.h.entrySet()) {
                entry.getValue().f10809a.X(str);
            }
            kg8.b("Editor#AvPipelineScheduler", 3, "[cancelAllFrameRenderingRequests] clear. cause:" + str);
            this.h.clear();
        }
        synchronized (this.i) {
            for (Map.Entry<Integer, b> entry2 : this.i.entrySet()) {
                entry2.getValue().f10809a.X(str);
            }
            this.i.clear();
        }
    }

    public final IAvSink.b c(d dVar, up9 up9, int i) {
        c cVar = new c();
        cVar.f10810a = new WeakReference<>(this);
        int i2 = dVar.b;
        Size size = dVar.c;
        return new IAvSink.b(i2, size.getWidth(), size.getHeight(), dVar.e, com.oplus.gallery.framework.editingability.pipeline.frame.a.f(dVar.d), i, up9, cVar);
    }

    public final void d(com.oplus.gallery.framework.editingability.pipeline.frame.b bVar, boolean z, Function<Bitmap, Unit> function) {
        if (bVar == null) {
            kg8.H("Editor#AvPipelineScheduler", 3, new pfh(2));
        } else {
            h(new Function2(bVar.f14253a, z, function, bVar) { // from class: com.oplus.aiunit.vision.jh1
                public final /* synthetic */ Bitmap b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ Function d;
                public final /* synthetic */ b e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    uh1.this.getClass();
                    Bitmap bitmap = this.b;
                    kg8.c("Editor#AvPipelineScheduler", 3, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0013: INVOKE  
                          ("Editor#AvPipelineScheduler")
                          (3 int)
                          (wrap: com.oplus.aiunit.vision.kh1 : 0x000d: CONSTRUCTOR  (r3v3 com.oplus.aiunit.vision.kh1 A[REMOVE]) = (r4v2 'bitmap' android.graphics.Bitmap) call: com.oplus.aiunit.vision.kh1.<init>(android.graphics.Bitmap):void type: CONSTRUCTOR)
                         type: STATIC call: com.oplus.aiunit.vision.kg8.c(java.lang.String, int, kotlin.jvm.functions.Function0):void in method: com.oplus.aiunit.vision.jh1.invoke(java.lang.Object, java.lang.Object):java.lang.Object, file: classes9.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.kh1, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                        	... 15 more
                        */
                    /*
                        this = this;
                        kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
                        kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                        com.oplus.aiunit.vision.uh1 r3 = com.oplus.aiunit.vision.uh1.this
                        r3.getClass()
                        com.oplus.aiunit.vision.kh1 r3 = new com.oplus.aiunit.vision.kh1
                        android.graphics.Bitmap r4 = r2.b
                        r3.<init>(r4)
                        java.lang.String r0 = "Editor#AvPipelineScheduler"
                        r1 = 3
                        com.oplus.aiunit.vision.kg8.c(r0, r1, r3)
                        boolean r3 = r2.c
                        androidx.arch.core.util.Function r0 = r2.d
                        com.oplus.gallery.framework.editingability.pipeline.frame.b r2 = r2.e
                        r1 = 1
                        if (r3 == 0) goto L_0x002f
                        android.graphics.Bitmap$Config r3 = r4.getConfig()
                        android.graphics.Bitmap r3 = r4.copy(r3, r1)
                        r0.apply(r3)
                        r3 = 0
                        r2.x(r3)
                        goto L_0x0035
                    L_0x002f:
                        r0.apply(r4)
                        r2.x(r1)
                    L_0x0035:
                        r2 = 0
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jh1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
        }
    }

    public final void e(int i, int i2, int i3) {
        for (int i4 = 0; i4 < i; i4++) {
            mb8 poll = this.k.poll();
            if (poll != null && bi8.t()) {
                StringBuilder sb = new StringBuilder("[dequeueNumberOfFrames] , requestCode:");
                u61.b(sb, poll.b, ", renderingRequestSendingRate:", i2, ", dequeueNumber:");
                kg8.b("Editor#AvPipelineScheduler", 3, yge.a(sb, i, ", size:", i3));
            }
        }
    }

    public final void f() {
        if (!this.r || this.j) {
            return;
        }
        if (!(!this.e.e.l)) {
            kg8.b("Editor#AvPipelineScheduler", 3, "[doRelease] return by frame render not released!");
        } else {
            h(new Function2() { // from class: com.oplus.aiunit.vision.lh1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Looper looper;
                    Looper looper2;
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    uh1 uh1 = uh1.this;
                    uh1.getClass();
                    kg8.b("Editor#AvPipelineScheduler", 3, "[doRelease] in");
                    mn9 a2 = uh1.d.a();
                    a2.c.clear();
                    Handler handler = a2.b;
                    if (!(handler == null || (looper2 = handler.getLooper()) == null)) {
                        looper2.quitSafely();
                    }
                    a2.f7244a.quitSafely();
                    a2.b = null;
                    mn9 g = uh1.e.g();
                    g.c.clear();
                    Handler handler2 = g.b;
                    if (!(handler2 == null || (looper = handler2.getLooper()) == null)) {
                        looper.quitSafely();
                    }
                    g.f7244a.quitSafely();
                    g.b = null;
                    x58 x58 = uh1.b;
                    x58.f11979a.unregisterComponentCallbacks(x58.c);
                    x58.b.c();
                    uh1.n.invoke();
                    kg8.b("Editor#AvPipelineScheduler", 3, "[doRelease] out");
                    return null;
                }
            });
        }
    }

    public final Boolean g(String str) {
        TextureContent textureContent;
        boolean z;
        f71 f71 = this.c;
        f71.getClass();
        Intrinsics.checkNotNullParameter(str, "cacheKey");
        IContent c2 = f71.f4015a.c(str);
        if (c2 instanceof TextureContent) {
            textureContent = (TextureContent) c2;
        } else {
            textureContent = null;
        }
        if (textureContent != null) {
            z = textureContent.isInUse();
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final void h(Function2<CoroutineScope, Continuation<? super Unit>, Unit> function2) {
        v86 v86 = this.m;
        BuildersKt.launch(v86, v86.f11133a, CoroutineStart.DEFAULT, new ohb(function2, 1));
    }

    public final void i(mp6 mp6, boolean z) {
        kg8.c("Editor#AvPipelineScheduler", 3, new Function0(z) { // from class: com.oplus.aiunit.vision.nh1
            public final /* synthetic */ boolean b;

            {
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "[notifyEditorResultState] resultState:" + mp6.this + " , changeScope = " + this.b;
            }
        });
        if (z) {
            h(new Function2(mp6) { // from class: com.oplus.aiunit.vision.oh1
                public final /* synthetic */ mp6 b;

                {
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    uh1.this.l.invoke(this.b);
                    return null;
                }
            });
        } else {
            this.l.invoke(mp6);
        }
    }

    public final void j(int i, mp6 mp6) {
        b remove;
        synchronized (this.i) {
            remove = this.i.remove(Integer.valueOf(i));
        }
        if (remove == null) {
            kg8.l("Editor#AvPipelineScheduler", 3, "[onFrameRenderFailed] Can not find frameRenderingRequest for requestCode:" + i, null);
            a(true);
            return;
        }
        EditorRequestResult editorRequestResult = mp6.b;
        remove.f10809a.G0(editorRequestResult.getResultCode(), editorRequestResult.getResultMsg());
        i(mp6, true);
        a(true);
    }

    public final IAvSink k(mb8 mb8) {
        boolean z;
        Object obj;
        IAvSink iAvSink;
        Object obj2;
        String str = mb8.c;
        ai1 ai1 = this.g;
        Object obj3 = ai1.c;
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        String str2 = (String) CollectionsKt.first((List<? extends Object>) StringsKt__StringsKt.split$default(str, new String[]{"-", "x"}, false, 0, 6, (Object) null));
        if (str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            iAvSink = ai1.e;
        } else {
            try {
                Result.Companion companion = Result.Companion;
                IAvSink.AvSinkType valueOf = IAvSink.AvSinkType.valueOf(str2);
                int i = ai1.a.f1939a[valueOf.ordinal()];
                if (i == 1) {
                    obj2 = (IAvSink) ((ConcurrentHashMap) ai1.f.getValue()).get(str);
                } else if (i == 2) {
                    obj2 = (IAvSink) ((ConcurrentHashMap) ai1.g.getValue()).get(str);
                } else if (i == 3) {
                    obj2 = (IAvSink) ((ConcurrentHashMap) ai1.h.getValue()).get(str);
                } else if (i == 4) {
                    obj2 = (IAvSink) ((ConcurrentHashMap) ai1.i.getValue()).get(str);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (obj2 == null) {
                    if (valueOf == ai1.e.c()) {
                        obj2 = ai1.e;
                    } else {
                        obj2 = obj3;
                    }
                }
                obj = Result.m99constructorimpl(obj2);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                f96.a(kg8.f6299a, "AvSinkManager", new bi1(ai1, r2));
            }
            if (!Result.m105isFailureimpl(obj)) {
                obj3 = obj;
            }
            iAvSink = (IAvSink) obj3;
        }
        if (bi8.t()) {
            kg8.b("Editor#AvPipelineScheduler", 3, "[parseSinkFormFrameRenderingRequest], sinkDescriptionKey = " + mb8.c + ", requestCode = " + mb8.b + ", sink.getSinkDescriptionKey() = " + iAvSink.b());
        }
        return iAvSink;
    }

    public final void l(int i, int i2, boolean z) {
        i88 i88 = this.e;
        i88.getClass();
        kg8.c("Editor#FramePipelineDriver", 3, new q88(i, i2, z));
        mn9.a(i88.g(), 4, Boolean.valueOf(z), new r88(i, i2), 4);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0094  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.up9 m(com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame r10, com.oplus.gallery.framework.editingability.pipeline.frame.b r11) {
        /*
            r9 = this;
            boolean r0 = r10.n()
            r1 = 0
            if (r0 == 0) goto L_0x00b8
            int[] r0 = com.oplus.aiunit.vision.uh1.a.f10808a
            com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame$MemoryLocation r2 = r10.e()
            int r2 = r2.ordinal()
            r0 = r0[r2]
            com.oplus.aiunit.vision.x58 r2 = r9.b
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L_0x0027
            if (r0 == r3) goto L_0x001c
            goto L_0x0025
        L_0x001c:
            if (r11 == 0) goto L_0x0025
            android.graphics.Bitmap r11 = r11.f14253a
            android.graphics.Bitmap r11 = r2.a(r11)
            goto L_0x0033
        L_0x0025:
            r11 = r1
            goto L_0x0033
        L_0x0027:
            com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame r11 = r10.b()
            com.oplus.gallery.framework.editingability.pipeline.frame.b r11 = (com.oplus.gallery.framework.editingability.pipeline.frame.b) r11
            android.graphics.Bitmap r11 = r11.f14253a
            android.graphics.Bitmap r11 = r2.a(r11)
        L_0x0033:
            com.oplus.aiunit.vision.ozj r9 = r9.s
            java.lang.String r0 = "[refreshMetadataInfo], sessionName = "
            r2 = 3
            java.lang.String r5 = "Editor#AvPipelineScheduler"
            if (r11 != 0) goto L_0x004d
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r0)
            java.lang.String r9 = r9.f8285a
            java.lang.String r11 = " gainBitmap is null"
            java.lang.String r9 = com.oplus.aiunit.vision.vdo.a(r10, r9, r11)
            com.oplus.aiunit.vision.kg8.l(r5, r2, r9, r1)
            return r1
        L_0x004d:
            java.util.Map r6 = r10.k()
            java.util.LinkedHashMap r6 = com.oplus.gallery.framework.editingability.pipeline.frame.a.d(r6)
            int[] r7 = com.oplus.aiunit.vision.uh1.a.b
            com.oplus.gallery.framework.abilities.editing.sink.IAvSink$HdrFrameType r8 = r10.o()
            int r8 = r8.ordinal()
            r7 = r7[r8]
            if (r7 == r4) goto L_0x0079
            if (r7 == r3) goto L_0x0066
            goto L_0x008b
        L_0x0066:
            java.lang.String r3 = "ultra_hdr_metadata_info"
            java.lang.Object r3 = r6.get(r3)
            boolean r4 = r3 instanceof com.oplus.gallery.addon.graphics.UltraHdrInfo
            if (r4 == 0) goto L_0x008b
            com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack r4 = new com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack
            com.oplus.gallery.addon.graphics.UltraHdrInfo r3 = (com.oplus.gallery.addon.graphics.UltraHdrInfo) r3
            r4.<init>(r3)
            goto L_0x008c
        L_0x0079:
            java.lang.String r3 = "local_hdr_metadata_info"
            java.lang.Object r3 = r6.get(r3)
            boolean r4 = r3 instanceof byte[]
            if (r4 == 0) goto L_0x008b
            com.oplus.gallery.standard_lib.codec.drawable.LHdrMetadataPack r4 = new com.oplus.gallery.standard_lib.codec.drawable.LHdrMetadataPack
            byte[] r3 = (byte[]) r3
            r4.<init>(r3)
            goto L_0x008c
        L_0x008b:
            r4 = r1
        L_0x008c:
            if (r4 == 0) goto L_0x0094
            com.oplus.aiunit.vision.up9 r1 = new com.oplus.aiunit.vision.up9
            r1.<init>(r11, r4)
            goto L_0x00b8
        L_0x0094:
            r6.clear()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r0)
            java.lang.String r9 = r9.f8285a
            r11.append(r9)
            java.lang.String r9 = " hdrMetadataPack is null, hdrFrameType = "
            r11.append(r9)
            com.oplus.gallery.framework.abilities.editing.sink.IAvSink$HdrFrameType r9 = r10.o()
            java.lang.String r9 = r9.name()
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            com.oplus.aiunit.vision.kg8.l(r5, r2, r9, r1)
        L_0x00b8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uh1.m(com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame, com.oplus.gallery.framework.editingability.pipeline.frame.b):com.oplus.aiunit.vision.up9");
    }

    public final void n() {
        synchronized (this.o) {
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                kg8.b("Editor#AvPipelineScheduler", 3, "[removeAbandonedEffectCache], cacheKey = " + str);
                this.f10807a.a(str);
            }
            this.o.clear();
        }
    }
}
