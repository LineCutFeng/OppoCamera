package com.oplus.gallery.framework.editingability.pipeline.frame;

import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.util.Size;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.f96;
import com.oplus.aiunit.vision.izl;
import com.oplus.aiunit.vision.jzl;
import com.oplus.aiunit.vision.k89;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l89;
import com.oplus.aiunit.vision.m89;
import com.oplus.aiunit.vision.mj0;
import com.oplus.aiunit.vision.yk4;
import com.oplus.aiunit.vision.z3a;
import com.oplus.aiunit.vision.z58;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.FileMetadataType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GpuFrame.kt */
/* loaded from: classes9.dex */
public final class d implements BaseFrame {
    public static final ColorSpace r = yk4.j();

    /* renamed from: a  reason: collision with root package name */
    public final k89 f14255a;
    public final int b;
    public final Size c;
    public final BaseFrame.ColorFormat d;
    public ColorSpace e;
    public String f;
    public BaseFrame j;
    public HardwareBuffer k;
    public boolean p;
    public z3a q;
    public IAvSink.HdrFrameType g = IAvSink.HdrFrameType.SDR;
    public String h = "";
    public String i = "";
    public final BaseFrame.MemoryLocation l = BaseFrame.MemoryLocation.GPU;
    public Map<String, Object> m = new LinkedHashMap();
    public int n = -1;
    public float o = 1.0f;

    public d(k89 k89, int i, Size size, BaseFrame.ColorFormat colorFormat, ColorSpace colorSpace) {
        boolean z;
        Intrinsics.checkNotNullParameter(k89, "gpuFrameManager");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(colorFormat, "colorFormat");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        this.f14255a = k89;
        this.b = i;
        this.c = size;
        this.d = colorFormat;
        this.e = colorSpace;
        if (colorFormat == BaseFrame.ColorFormat.ARGB_F16) {
            z = true;
        } else {
            z = false;
        }
        this.p = z;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final boolean a() {
        return this.p;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final BaseFrame b() {
        return this.j;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void d(IAvSink.HdrFrameType hdrFrameType) {
        Intrinsics.checkNotNullParameter(hdrFrameType, "<set-?>");
        this.g = hdrFrameType;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final BaseFrame.MemoryLocation e() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(d.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.editingability.pipeline.frame.GpuFrame");
        d dVar = (d) obj;
        if (this.b != dVar.b) {
            return false;
        }
        if (!Intrinsics.areEqual(this.c, dVar.c)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void f(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "<set-?>");
        this.e = colorSpace;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final String g() {
        return this.f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFrameMetaAccessor
    public final Map<String, Object> getMeta(String str) {
        return BaseFrame.a.b(this, str);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor
    public final Map<String, Object> getMetadata(String str, FileMetadataType fileMetadataType) {
        return BaseFrame.a.c(this, str, fileMetadataType);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor
    public final byte[] getMetadataBytes(String str, FileMetadataType fileMetadataType) {
        return BaseFrame.a.d(this, str, fileMetadataType);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor
    public final Object getMetadataObj(String str, FileMetadataType fileMetadataType) {
        return BaseFrame.a.e(this, str, fileMetadataType);
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final Size getSize() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final z3a h() {
        return this.q;
    }

    public final int hashCode() {
        int hashCode = this.d.hashCode() * 31;
        return this.c.hashCode() + hashCode + (this.b * 961);
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final String i() {
        return this.h;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final boolean isValid() {
        Size size = this.c;
        if (size.getWidth() <= 0 || size.getHeight() <= 0 || this.b <= 0 || this.d == BaseFrame.ColorFormat.None) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final ColorSpace j() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final Map<String, Object> k() {
        return this.m;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void l() {
        int i;
        Object obj;
        izl.l lVar;
        boolean z;
        k89 k89 = this.f14255a;
        k89.getClass();
        Intrinsics.checkNotNullParameter(this, "gpuFrame");
        if (isValid()) {
            if (bi8.t()) {
                kg8.c("GpuFrameManager", 3, new l89(this));
            }
            k89.b.removeIf(new mj0(new m89(this), 1));
            izl izl = k89.f6216a;
            ReentrantLock reentrantLock = izl.b;
            reentrantLock.lock();
            ConcurrentLinkedQueue concurrentLinkedQueue = izl.f;
            try {
                Iterator it = concurrentLinkedQueue.iterator();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((izl.l) obj).f5698a == this.b) {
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
                izl.l lVar2 = (izl.l) obj;
                LinkedHashMap linkedHashMap = izl.e;
                z58 z58 = izl.f5697a;
                if (lVar2 != null) {
                    concurrentLinkedQueue.remove(lVar2);
                    Pair pair = new Pair(new Size(lVar2.b, lVar2.c), lVar2.d);
                    lVar2.e = System.currentTimeMillis();
                    if (linkedHashMap.get(pair) == null) {
                        linkedHashMap.put(pair, new ConcurrentLinkedQueue());
                    }
                    Queue queue = (Queue) linkedHashMap.get(pair);
                    if (queue != null) {
                        if (queue.size() >= z58.f12849a && (lVar = (izl.l) queue.poll()) != null) {
                            Intrinsics.checkNotNull(lVar);
                            izl.d(lVar);
                        }
                        queue.offer(lVar2);
                    }
                    if (bi8.t()) {
                        f96.a(kg8.f6299a, "TAG_TEST", new jzl(lVar2));
                        izl.g("[releaseTexture]");
                    }
                }
                for (Queue queue2 : linkedHashMap.values()) {
                    i += queue2.size();
                }
                if (i > z58.b || izl.g > z58.c) {
                    izl.b();
                }
                izl.e();
                izl.c.signalAll();
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
        BaseFrame baseFrame = this.j;
        if (baseFrame != null) {
            baseFrame.l();
        }
        this.m.clear();
        d(IAvSink.HdrFrameType.SDR);
        this.j = null;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void m() {
        this.p = false;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final boolean n() {
        return BaseFrame.a.f(this);
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final IAvSink.HdrFrameType o() {
        return this.g;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void p(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
        this.m = linkedHashMap;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void q() {
        BaseFrame.a.a(this);
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void r(BaseFrame baseFrame) {
        this.j = baseFrame;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final String s() {
        return this.i;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void t(z3a z3a) {
        this.q = z3a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(textureId=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", hdrFrame=");
        sb.append(this.j);
        sb.append(", colorFormat=");
        sb.append(this.d);
        sb.append(", requestCode=");
        return kj1.a(sb, this.n, ')');
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void u(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.i = str;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final BaseFrame.ColorFormat v() {
        return this.d;
    }
}
