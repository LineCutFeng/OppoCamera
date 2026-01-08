package com.oplus.aiunit.vision;

import android.media.Image;
import android.media.ImageWriter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxImageWriterFrameBufferPool.kt */
@SourceDebugExtension({"SMAP\nGxImageWriterFrameBufferPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxImageWriterFrameBufferPool.kt\ncom/oplus/gallery/cobox/gfx/graphics/impl/GxImageWriterFrameBufferPool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,152:1\n1855#2,2:153\n215#3,2:155\n*S KotlinDebug\n*F\n+ 1 GxImageWriterFrameBufferPool.kt\ncom/oplus/gallery/cobox/gfx/graphics/impl/GxImageWriterFrameBufferPool\n*L\n132#1:153,2\n135#1:155,2\n*E\n"})
/* loaded from: classes8.dex */
public final class jj9 implements ri9 {

    /* renamed from: a  reason: collision with root package name */
    public final vj9 f5923a;
    public final ImageWriter b;
    public final boolean c = true;
    public final LinkedList d = new LinkedList();
    public final LinkedHashMap e = new LinkedHashMap();
    public final ReentrantLock f;
    public final Condition g;
    public boolean h;

    public jj9(vj9 vj9, ImageWriter imageWriter) {
        Intrinsics.checkNotNullParameter(vj9, "gxResources");
        Intrinsics.checkNotNullParameter(imageWriter, "imageWriter");
        this.f5923a = vj9;
        this.b = imageWriter;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(newCondition, "newCondition(...)");
        this.g = newCondition;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ImageWriter imageWriter;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            if (!this.h) {
                this.h = true;
                LinkedList<oi9> linkedList = this.d;
                for (oi9 oi9 : linkedList) {
                    oi9.close();
                }
                linkedList.clear();
                LinkedHashMap linkedHashMap = this.e;
                Iterator it = linkedHashMap.entrySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    imageWriter = this.b;
                    if (!hasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    ((oi9) entry.getKey()).close();
                    imageWriter.queueInputImage((Image) entry.getValue());
                }
                linkedHashMap.clear();
                if (this.c) {
                    imageWriter.close();
                }
                this.g.signalAll();
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0016, code lost:
        if (r1.isValid() == true) goto L_0x001a;
     */
    @Override // com.oplus.aiunit.vision.ri9
    @android.annotation.SuppressLint({"WrongConstant"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j3(com.oplus.aiunit.vision.oi9 r6, com.oplus.aiunit.vision.si9 r7) {
        /*
            r5 = this;
            java.lang.String r0 = "GxFrameBuffer not obtained by "
            java.lang.String r1 = "buffer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            if (r7 == 0) goto L_0x000e
            androidx.hardware.SyncFenceCompat r1 = r7.c()
            goto L_0x000f
        L_0x000e:
            r1 = 0
        L_0x000f:
            if (r1 == 0) goto L_0x0019
            boolean r2 = r1.isValid()
            r3 = 1
            if (r2 != r3) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r3 = 0
        L_0x001a:
            if (r3 == 0) goto L_0x0022
            r1.awaitForever()
            r1.close()
        L_0x0022:
            java.util.concurrent.locks.ReentrantLock r1 = r5.f
            r1.lock()
            boolean r2 = r5.h     // Catch: all -> 0x008f
            if (r2 == 0) goto L_0x0032
            r6.close()     // Catch: all -> 0x008f
            r1.unlock()
            return
        L_0x0032:
            boolean r2 = r6.isClosed()     // Catch: all -> 0x008f
            if (r2 != 0) goto L_0x003d
            java.util.LinkedList r2 = r5.d     // Catch: all -> 0x008f
            r2.add(r6)     // Catch: all -> 0x008f
        L_0x003d:
            java.util.LinkedHashMap r2 = r5.e     // Catch: all -> 0x008f
            java.lang.Object r2 = r2.remove(r6)     // Catch: all -> 0x008f
            android.media.Image r2 = (android.media.Image) r2     // Catch: all -> 0x008f
            if (r2 == 0) goto L_0x0075
            if (r7 == 0) goto L_0x004e
            long r3 = r7.a()     // Catch: all -> 0x008f
            goto L_0x0052
        L_0x004e:
            long r3 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x008f
        L_0x0052:
            r2.setTimestamp(r3)     // Catch: all -> 0x008f
            com.oplus.aiunit.vision.oi9$a r6 = r6.c     // Catch: all -> 0x008f
            com.oplus.aiunit.vision.vyl r6 = r6.c     // Catch: all -> 0x008f
            int r6 = r6.d()     // Catch: all -> 0x008f
            r2.setDataSpace(r6)     // Catch: all -> 0x008f
            android.media.ImageWriter r6 = r5.b     // Catch: all -> 0x008f
            r6.queueInputImage(r2)     // Catch: all -> 0x008f
            java.util.concurrent.locks.Condition r5 = r5.g     // Catch: all -> 0x008f
            r5.signalAll()     // Catch: all -> 0x008f
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x008f
            r1.unlock()
            if (r7 == 0) goto L_0x0074
            r7.recycle()
        L_0x0074:
            return
        L_0x0075:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException     // Catch: all -> 0x008f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x008f
            r2.<init>(r0)     // Catch: all -> 0x008f
            r2.append(r5)     // Catch: all -> 0x008f
            java.lang.String r5 = ", buffer="
            r2.append(r5)     // Catch: all -> 0x008f
            r2.append(r6)     // Catch: all -> 0x008f
            java.lang.String r5 = r2.toString()     // Catch: all -> 0x008f
            r7.<init>(r5)     // Catch: all -> 0x008f
            throw r7     // Catch: all -> 0x008f
        L_0x008f:
            r5 = move-exception
            r1.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jj9.j3(com.oplus.aiunit.vision.oi9, com.oplus.aiunit.vision.si9):void");
    }
}
