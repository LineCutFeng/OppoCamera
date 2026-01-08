package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.kyj;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.naive.coe.api.IUpdate;
import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import com.oplus.vfxsdk.naive.coe.engine.NativeEngine;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COEEngine.kt */
@SourceDebugExtension({"SMAP\nCOEEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COEEngine.kt\ncom/oplus/vfxsdk/naive/COEEngine\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,943:1\n13309#2:944\n13310#2:947\n215#3,2:945\n215#3,2:948\n1855#4,2:950\n1855#4,2:953\n1855#4,2:955\n1855#4,2:957\n1855#4,2:959\n1855#4,2:961\n1855#4,2:972\n1855#4,2:974\n1#5:952\n32#6,2:963\n372#7,7:965\n*S KotlinDebug\n*F\n+ 1 COEEngine.kt\ncom/oplus/vfxsdk/naive/COEEngine\n*L\n178#1:944\n178#1:947\n179#1:945,2\n196#1:948,2\n221#1:950,2\n290#1:953,2\n305#1:955,2\n334#1:957,2\n562#1:959,2\n610#1:961,2\n840#1:972,2\n846#1:974,2\n680#1:963,2\n829#1:965,7\n*E\n"})
/* loaded from: classes4.dex */
public final class si2 extends vi2 {
    public final Context c;
    public NativeEngine d;
    public int f;
    public int g;
    public b5a h;
    public boolean i;
    public ui2 j;
    public final ri2 q;
    public final CopyOnWriteArrayList<BaseRenderer> e = new CopyOnWriteArrayList<>();
    public final HashMap<String, via<?, ?, ?>> k = new HashMap<>();
    public final HashMap<Integer, uia> l = new HashMap<>();
    public final ConcurrentHashMap<String, Object> m = new ConcurrentHashMap<>();
    public final ni2 n = new ni2();
    public final LinkedHashMap o = new LinkedHashMap();
    public final ArrayList<b5a> p = new ArrayList<>();
    public final fsi r = new fsi(new ti2(this));

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public si2(Context context) {
        super(context);
        wi2 wi2 = new wi2(0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wi2, "options");
        this.c = context;
        ri2 ri2 = new ri2(this);
        this.q = ri2;
        NativeEngine nativeEngine = new NativeEngine(0);
        Intrinsics.checkNotNullParameter(nativeEngine, "<set-?>");
        this.d = nativeEngine;
        e().attachAssetManager(context.getAssets());
        e().attachClassLoader(context.getClassLoader());
        e().initEngine();
        ri2.onInit();
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0179 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.vi2
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.oplus.vfxsdk.common.COEData r24, boolean r25, boolean r26) {
        /*
        // Method dump skipped, instructions count: 857
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.si2.c(com.oplus.vfxsdk.common.COEData, boolean, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0035, code lost:
        if (r1.containsKey(r4) == true) goto L_0x0039;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.vfxsdk.common.Animator d(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.oplus.aiunit.vision.ni2 r1 = r3.n
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.HashMap<java.lang.String, com.oplus.vfxsdk.common.Animator> r0 = r1.f7608a
            java.lang.Object r0 = r0.get(r4)
            com.oplus.vfxsdk.common.Animator r0 = (com.oplus.vfxsdk.common.Animator) r0
            if (r0 == 0) goto L_0x0018
            return r0
        L_0x0018:
            java.util.concurrent.CopyOnWriteArrayList<com.oplus.vfxsdk.naive.coe.engine.BaseRenderer> r3 = r3.e
            java.util.Iterator r3 = r3.iterator()
        L_0x001e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x004b
            java.lang.Object r0 = r3.next()
            com.oplus.vfxsdk.naive.coe.engine.BaseRenderer r0 = (com.oplus.vfxsdk.naive.coe.engine.BaseRenderer) r0
            java.util.HashMap r1 = r0.getAnimators()
            if (r1 == 0) goto L_0x0038
            boolean r1 = r1.containsKey(r4)
            r2 = 1
            if (r1 != r2) goto L_0x0038
            goto L_0x0039
        L_0x0038:
            r2 = 0
        L_0x0039:
            if (r2 == 0) goto L_0x001e
            java.util.HashMap r0 = r0.getAnimators()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.get(r4)
            com.oplus.vfxsdk.common.Animator r0 = (com.oplus.vfxsdk.common.Animator) r0
            if (r0 == 0) goto L_0x001e
            return r0
        L_0x004b:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.si2.d(java.lang.String):com.oplus.vfxsdk.common.Animator");
    }

    public final NativeEngine e() {
        NativeEngine nativeEngine = this.d;
        if (nativeEngine != null) {
            return nativeEngine;
        }
        Intrinsics.throwUninitializedPropertyAccessException("engine");
        return null;
    }

    public final void f() {
        kyj.a aVar = kyj.d;
        Context context = this.c;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        kyj kyj = kyj.f;
        if (kyj == null) {
            synchronized (aVar) {
                kyj = kyj.f;
                if (kyj == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    kyj = new kyj(applicationContext);
                    kyj.f = kyj;
                }
            }
        }
        if (kyj.b.getValue(kyj, kyj.e[0]).booleanValue()) {
            kyj.f6541a.a();
        }
        kyj.c.clear();
        this.m.clear();
        Iterator<BaseRenderer> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        this.e.clear();
        e().destroyEngine();
        this.q.b();
        Log.d("VFX:COEEngine", "engine destroyed");
    }

    public final void g(Surface surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Log.d("VFX:COEEngine", "onSurfaceTextureAvailable");
        e().setSurface(surface);
        for (BaseRenderer baseRenderer : this.e) {
            baseRenderer.onSizeChanged(i, i2, this.f, this.g);
        }
        this.f = i;
        this.g = i2;
    }

    public final void h(Surface surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Log.d("VFX:COEEngine", "onSurfaceTextureSizeChanged");
        if (this.f != i || this.g != i2) {
            e().setSurface(surface);
            this.q.c();
            Iterator<BaseRenderer> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().onSizeChanged(i, i2, this.f, this.g);
            }
            this.f = i;
            this.g = i2;
        }
    }

    public final void i(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Animator d = d(str);
        if (d != null) {
            d.play(false);
            fsi fsi = this.r;
            fsi.getClass();
            Intrinsics.checkNotNullParameter(d, "listener");
            CopyOnWriteArrayList<Animator> copyOnWriteArrayList = fsi.c;
            if (!copyOnWriteArrayList.contains(d)) {
                String name = d.getData().getName();
                copyOnWriteArrayList.add(d);
                fsi.d.add(d);
                ConcurrentHashMap<String, iv0> concurrentHashMap = fsi.e;
                if (!concurrentHashMap.containsKey(name)) {
                    dsi dsi = new dsi(fsi, d);
                    concurrentHashMap.put(name, dsi);
                    d.addAnimEndListener(dsi);
                }
            }
        }
    }

    public final void j(String str, Animator.AnimMode animMode) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(animMode, RequestParamConstant.RSP_KEY_MODE);
        Animator d = d(str);
        if (d != null) {
            d.setMAnimMode(animMode);
        }
    }

    public final void k() {
        fsi fsi = this.r;
        Iterator<Animator> it = fsi.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Animator next = it.next();
            next.stop();
            Intrinsics.checkNotNull(next);
            fsi.getClass();
            Intrinsics.checkNotNullParameter(next, "listener");
            fsi.c.remove(next);
            ConcurrentHashMap<String, iv0> concurrentHashMap = fsi.e;
            iv0 iv0 = concurrentHashMap.get(next.getData().getName());
            if (iv0 != null) {
                next.removeAnimEndListener(iv0);
            }
            concurrentHashMap.remove(next.getData().getName());
            fsi.d.remove(next);
        }
        fsi.d.clear();
    }

    /* compiled from: COEEngine.kt */
    /* loaded from: classes4.dex */
    public static final class a implements IUpdate {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ si2 f9935a;

        public a(si2 si2) {
            this.f9935a = si2;
        }

        @Override // com.oplus.vfxsdk.naive.coe.api.IUpdate
        public final void onUpdate(double d) {
            fsi fsi = this.f9935a.r;
            if (!fsi.d.isEmpty()) {
                Trace.beginSection("Animator.onUpdate");
                CopyOnWriteArrayList<Animator> copyOnWriteArrayList = fsi.c;
                Iterator<Animator> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    Animator next = it.next();
                    if (next.isPlay()) {
                        next.onUpdate(d);
                    }
                }
                Trace.endSection();
                Trace.beginSection("Animator.flush");
                fsi.f4268a.invoke();
                copyOnWriteArrayList.removeIf(new csi(esi.INSTANCE));
                Trace.endSection();
            }
        }

        @Override // com.oplus.vfxsdk.naive.coe.api.IUpdate
        public final void postUpdate(double d) {
        }
    }
}
