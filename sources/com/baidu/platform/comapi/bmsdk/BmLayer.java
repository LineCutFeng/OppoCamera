package com.baidu.platform.comapi.bmsdk;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class BmLayer extends BmObject {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<BmDrawItem> f1044a = new ArrayList<>();
    private c b = null;
    private long c = 0;
    private final Object d = new Object();

    public BmLayer() {
        super(1, nativeCreate());
    }

    private static native boolean nativeAddDrawItem(long j, long j2);

    private static native boolean nativeAddDrawItemAbove(long j, long j2, long j3);

    private static native boolean nativeAddDrawItemBelow(long j, long j2, long j3);

    private static native boolean nativeAddDrawItemByZIndex(long j, long j2, int i);

    private static native boolean nativeClearDrawItems(long j);

    private static native boolean nativeCommitUpdate(long j);

    private static native long nativeCreate();

    private static native Bundle nativeGetDrawItemRect(long j, int i, int i2, int i3, int i4);

    private static native long nativeGetLayerId(long j);

    private static native boolean nativeHandleClick(long j, int i, int i2, int i3, long[] jArr);

    private static native boolean nativeRemoveDrawItem(long j, long j2);

    private static native boolean nativeSDKHandleClick(long j, int i, int i2, int i3, long[] jArr, Bundle bundle);

    private static native boolean nativeSetClickable(long j, boolean z);

    private static native boolean nativeSetCollideByArea(long j, boolean z);

    private static native boolean nativeSetCollisionBaseMap(long j, boolean z);

    private static native boolean nativeSetShowLevel(long j, int i, int i2);

    private static native boolean nativeSetVisibility(long j, int i);

    private static native boolean nativeUpdateDrawItemZIndex(long j, long j2, int i);

    public boolean a(BmDrawItem bmDrawItem, int i) {
        synchronized (this.d) {
            this.f1044a.add(bmDrawItem);
        }
        return nativeAddDrawItemByZIndex(getNativeInstance(), bmDrawItem.getNativeInstance(), i);
    }

    public boolean b() {
        return nativeCommitUpdate(getNativeInstance());
    }

    public long c() {
        if (this.c == 0) {
            this.c = nativeGetLayerId(getNativeInstance());
        }
        return this.c;
    }

    public BmLayer(boolean z) {
        super(1, nativeCreate());
        nativeSetCollisionBaseMap(getNativeInstance(), z);
    }

    public boolean a(String str, BmDrawItem bmDrawItem) {
        long j;
        synchronized (this.d) {
            if (!TextUtils.isEmpty(str)) {
                int size = this.f1044a.size();
                for (int i = 0; i < size; i++) {
                    if (str.equals(this.f1044a.get(i).getName())) {
                        j = this.f1044a.get(i).getNativeInstance();
                        this.f1044a.add(i + 1, bmDrawItem);
                        break;
                    }
                }
            }
            j = 0;
            if (j == 0) {
                this.f1044a.add(bmDrawItem);
            }
        }
        return nativeAddDrawItemAbove(getNativeInstance(), j, bmDrawItem.getNativeInstance());
    }

    public boolean a(BmDrawItem bmDrawItem) {
        if (bmDrawItem == null) {
            return false;
        }
        synchronized (this.d) {
            if (!this.f1044a.contains(bmDrawItem)) {
                return false;
            }
            this.f1044a.remove(bmDrawItem);
            return nativeRemoveDrawItem(getNativeInstance(), bmDrawItem.getNativeInstance());
        }
    }

    public boolean a() {
        synchronized (this.d) {
            this.f1044a.clear();
        }
        return nativeClearDrawItems(getNativeInstance());
    }

    public BmDrawItem a(String str) {
        synchronized (this.d) {
            Iterator<BmDrawItem> it = this.f1044a.iterator();
            while (it.hasNext()) {
                BmDrawItem next = it.next();
                if (!str.isEmpty() && next.getName().equals(str)) {
                    return next;
                }
            }
            return null;
        }
    }

    public boolean a(BmDrawItem bmDrawItem, short s) {
        return nativeUpdateDrawItemZIndex(getNativeInstance(), bmDrawItem.getNativeInstance(), s);
    }

    public BmDrawItem a(int i, int i2, int i3) {
        long[] jArr = {0, 0, -1};
        if (!nativeSDKHandleClick(getNativeInstance(), i, i2, i3, jArr, new Bundle()) || this.b == null) {
            return null;
        }
        long j = jArr[0];
        if (j == 0) {
            return null;
        }
        synchronized (this.d) {
            for (int i4 = 0; i4 < this.f1044a.size(); i4++) {
                BmDrawItem bmDrawItem = this.f1044a.get(i4);
                if (bmDrawItem.getNativeInstance() == j) {
                    return bmDrawItem;
                }
            }
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x006a A[Catch: all -> 0x00ae, TryCatch #0 {, blocks: (B:10:0x002a, B:12:0x0032, B:14:0x0042, B:16:0x0049, B:18:0x004d, B:19:0x0055, B:21:0x0059, B:23:0x0062, B:25:0x006a, B:26:0x0074, B:28:0x007c, B:32:0x008e, B:33:0x0094, B:35:0x009c, B:36:0x00a2, B:37:0x00a8, B:38:0x00ac), top: B:44:0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007c A[Catch: all -> 0x00ae, TryCatch #0 {, blocks: (B:10:0x002a, B:12:0x0032, B:14:0x0042, B:16:0x0049, B:18:0x004d, B:19:0x0055, B:21:0x0059, B:23:0x0062, B:25:0x006a, B:26:0x0074, B:28:0x007c, B:32:0x008e, B:33:0x0094, B:35:0x009c, B:36:0x00a2, B:37:0x00a8, B:38:0x00ac), top: B:44:0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x009a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(int r10, int r11, int r12, boolean r13, boolean r14) {
        /*
            r9 = this;
            r0 = 3
            long[] r0 = new long[r0]
            r0 = {x00b2: FILL_ARRAY_DATA  , data: [0, 0, -1} // fill-array
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            long r1 = r9.getNativeInstance()
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r0
            r7 = r8
            boolean r10 = nativeSDKHandleClick(r1, r3, r4, r5, r6, r7)
            if (r10 == 0) goto L_0x00b1
            com.baidu.platform.comapi.bmsdk.c r11 = r9.b
            if (r11 == 0) goto L_0x00b1
            r11 = 0
            r1 = r0[r11]
            r3 = 0
            int r12 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r12 == 0) goto L_0x00b1
            java.lang.Object r12 = r9.d
            monitor-enter(r12)
        L_0x002a:
            java.util.ArrayList<com.baidu.platform.comapi.bmsdk.BmDrawItem> r5 = r9.f1044a     // Catch: all -> 0x00ae
            int r5 = r5.size()     // Catch: all -> 0x00ae
            if (r11 >= r5) goto L_0x00ac
            java.util.ArrayList<com.baidu.platform.comapi.bmsdk.BmDrawItem> r5 = r9.f1044a     // Catch: all -> 0x00ae
            java.lang.Object r5 = r5.get(r11)     // Catch: all -> 0x00ae
            com.baidu.platform.comapi.bmsdk.BmDrawItem r5 = (com.baidu.platform.comapi.bmsdk.BmDrawItem) r5     // Catch: all -> 0x00ae
            long r6 = r5.getNativeInstance()     // Catch: all -> 0x00ae
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 != 0) goto L_0x00a8
            r11 = 1
            r0 = r0[r11]     // Catch: all -> 0x00ae
            int r11 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r11 == 0) goto L_0x0061
            boolean r11 = r5 instanceof com.baidu.platform.comapi.bmsdk.BmBaseMarker     // Catch: all -> 0x00ae
            if (r11 == 0) goto L_0x0055
            r11 = r5
            com.baidu.platform.comapi.bmsdk.BmBaseMarker r11 = (com.baidu.platform.comapi.bmsdk.BmBaseMarker) r11     // Catch: all -> 0x00ae
            com.baidu.platform.comapi.bmsdk.ui.BmBaseUI r11 = r11.b(r0)     // Catch: all -> 0x00ae
            goto L_0x0062
        L_0x0055:
            boolean r11 = r5 instanceof com.baidu.platform.comapi.bmsdk.Bm3DModel     // Catch: all -> 0x00ae
            if (r11 == 0) goto L_0x0061
            r11 = r5
            com.baidu.platform.comapi.bmsdk.Bm3DModel r11 = (com.baidu.platform.comapi.bmsdk.Bm3DModel) r11     // Catch: all -> 0x00ae
            com.baidu.platform.comapi.bmsdk.ui.BmBaseUI r11 = r11.b(r0)     // Catch: all -> 0x00ae
            goto L_0x0062
        L_0x0061:
            r11 = 0
        L_0x0062:
            java.lang.String r0 = "hole_index"
            boolean r0 = r8.containsKey(r0)     // Catch: all -> 0x00ae
            if (r0 == 0) goto L_0x0074
            java.lang.String r0 = "hole_index"
            int r0 = r8.getInt(r0)     // Catch: all -> 0x00ae
            long r0 = (long) r0     // Catch: all -> 0x00ae
            r5.a(r0)     // Catch: all -> 0x00ae
        L_0x0074:
            java.lang.String r0 = "multipoint_index"
            boolean r0 = r8.containsKey(r0)     // Catch: all -> 0x00ae
            if (r0 == 0) goto L_0x0088
            r0 = r5
            com.baidu.platform.comapi.bmsdk.BmMultiPoint r0 = (com.baidu.platform.comapi.bmsdk.BmMultiPoint) r0     // Catch: all -> 0x00ae
            java.lang.String r1 = "multipoint_index"
            int r1 = r8.getInt(r1)     // Catch: all -> 0x00ae
            r0.e(r1)     // Catch: all -> 0x00ae
        L_0x0088:
            if (r13 == 0) goto L_0x009a
            if (r14 == 0) goto L_0x00ac
            if (r11 == 0) goto L_0x0094
            com.baidu.platform.comapi.bmsdk.c r9 = r9.b     // Catch: all -> 0x00ae
            r9.a(r5, r11)     // Catch: all -> 0x00ae
            goto L_0x00ac
        L_0x0094:
            com.baidu.platform.comapi.bmsdk.c r9 = r9.b     // Catch: all -> 0x00ae
            r9.a(r5)     // Catch: all -> 0x00ae
            goto L_0x00ac
        L_0x009a:
            if (r11 == 0) goto L_0x00a2
            com.baidu.platform.comapi.bmsdk.c r9 = r9.b     // Catch: all -> 0x00ae
            r9.a(r5, r11)     // Catch: all -> 0x00ae
            goto L_0x00ac
        L_0x00a2:
            com.baidu.platform.comapi.bmsdk.c r9 = r9.b     // Catch: all -> 0x00ae
            r9.a(r5)     // Catch: all -> 0x00ae
            goto L_0x00ac
        L_0x00a8:
            int r11 = r11 + 1
            goto L_0x002a
        L_0x00ac:
            monitor-exit(r12)     // Catch: all -> 0x00ae
            goto L_0x00b1
        L_0x00ae:
            r9 = move-exception
            monitor-exit(r12)     // Catch: all -> 0x00ae
            throw r9
        L_0x00b1:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.bmsdk.BmLayer.a(int, int, int, boolean, boolean):boolean");
    }

    public void a(c cVar) {
        this.b = cVar;
    }
}
