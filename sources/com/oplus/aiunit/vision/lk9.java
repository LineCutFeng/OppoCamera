package com.oplus.aiunit.vision;

import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.ehm;
import com.oplus.aiunit.vision.qyc;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxTextureFramePoolImpl.kt */
@SourceDebugExtension({"SMAP\nGxTextureFramePoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxTextureFramePoolImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/GxTextureFramePoolImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,317:1\n1855#2,2:318\n1855#2,2:320\n*S KotlinDebug\n*F\n+ 1 GxTextureFramePoolImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/GxTextureFramePoolImpl\n*L\n232#1:318,2\n236#1:320,2\n*E\n"})
/* loaded from: classes8.dex */
public final class lk9 implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final xj9 f6811a;
    public final ContentType b;
    public final int c = 2;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final Stack<b> e = new Stack<>();
    public final HashMap f = new HashMap();
    public final ReentrantLock g;
    public final Condition h;

    /* compiled from: GxTextureFramePoolImpl.kt */
    /* loaded from: classes8.dex */
    public final class a implements ezl {

        /* renamed from: a  reason: collision with root package name */
        public final vyl f6812a;
        public final ehm b;
        public final qyc c;
        public final ehm.c d;

        public a(vyl vyl, ContentType contentType) {
            ehm.c cVar = ehm.c.f3696a;
            qyc.a aVar = qyc.a.f9213a;
            Intrinsics.checkNotNullParameter(contentType, "type");
            Intrinsics.checkNotNullParameter(cVar, "duration");
            Intrinsics.checkNotNullParameter(aVar, TtmlNode.TAG_METADATA);
            this.f6812a = vyl;
            this.b = cVar;
            this.c = aVar;
            this.d = cVar;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final ehm a() {
            return this.d;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ezl, com.oplus.aiunit.vision.w58
        /* renamed from: getContent  reason: collision with other method in class */
        public final vyl mo83getContent() {
            return this.f6812a;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final qyc getMetadata() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.ezl, com.oplus.aiunit.vision.w58
        /* renamed from: getContent */
        public final vyl mo83getContent() {
            return this.f6812a;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final void b(SyncFenceCompat syncFenceCompat) {
        }
    }

    /* compiled from: GxTextureFramePoolImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public ezl f6813a;
        public SyncFenceCompat b = null;

        public b(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "textureFrame");
            this.f6813a = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f6813a, bVar.f6813a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f6813a.hashCode() * 31;
            SyncFenceCompat syncFenceCompat = this.b;
            if (syncFenceCompat == null) {
                i = 0;
            } else {
                i = syncFenceCompat.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            ezl ezl = this.f6813a;
            SyncFenceCompat syncFenceCompat = this.b;
            return "TextureFrameRecord(textureFrame=" + ezl + ", fence=" + syncFenceCompat + ")";
        }
    }

    public lk9(xj9 xj9, ContentType contentType) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.f6811a = xj9;
        this.b = contentType;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.g = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(newCondition, "newCondition(...)");
        this.h = newCondition;
    }

    public final void a() {
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        Stack<b> stack = this.e;
        try {
            for (b bVar : stack) {
                m(bVar);
            }
            stack.clear();
            HashMap hashMap = this.f;
            for (b bVar2 : hashMap.values()) {
                SyncFenceCompat syncFenceCompat = bVar2.b;
                if (syncFenceCompat != null) {
                    syncFenceCompat.close();
                }
                vyl content = bVar2.f6813a.mo83getContent();
                if (content != null) {
                    this.f6811a.getResources().h(content);
                }
            }
            hashMap.clear();
            this.h.signalAll();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r19v0, resolved type: com.oplus.aiunit.vision.lk9 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, java.lang.Object, com.oplus.aiunit.vision.lk9$b] */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b4, code lost:
        r8.element = r11;
     */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x008f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0085 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.ezl c(int r20, int r21, com.oplus.aiunit.vision.vyl.b r22) {
        /*
        // Method dump skipped, instructions count: 367
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lk9.c(int, int, com.oplus.aiunit.vision.vyl$b):com.oplus.aiunit.vision.ezl");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.d.compareAndSet(false, true)) {
            a();
        }
    }

    public final void k(ezl ezl, SyncFenceCompat syncFenceCompat) {
        boolean z;
        Intrinsics.checkNotNullParameter(ezl, "textureFrame");
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            vyl content = ezl.mo83getContent();
            if (content != null) {
                b bVar = (b) this.f.remove(content);
                if (bVar != null) {
                    vyl content2 = bVar.f6813a.mo83getContent();
                    if (content2 == null || !content2.isValid()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!(!z) && !this.d.get()) {
                        bVar.b = syncFenceCompat;
                        Intrinsics.checkNotNullParameter(ezl, "<set-?>");
                        bVar.f6813a = ezl;
                        this.e.push(bVar);
                        this.h.signalAll();
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    m(bVar);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void m(b bVar) {
        SyncFenceCompat syncFenceCompat = bVar.b;
        if (syncFenceCompat != null) {
            syncFenceCompat.close();
        }
        vyl content = bVar.f6813a.mo83getContent();
        if (content != null) {
            this.f6811a.getResources().h(content);
        }
    }
}
