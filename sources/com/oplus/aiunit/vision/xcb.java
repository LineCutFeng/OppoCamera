package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.adobe.internal.xmp.XMPException;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes9.dex */
public final class xcb {

    /* renamed from: a  reason: collision with root package name */
    public final String f12054a;
    public final wcb b;
    public List<adb> c;

    public xcb(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "path");
        this.f12054a = str;
        wcb wcb = new wcb(new tv7(str), false);
        this.b = wcb;
        this.c = wcb.a();
        try {
            v6o v6o = k6o.f6181a;
            v6o.d("http://ns.google.com/photos/1.0/camera/", "GCamera");
            v6o.d("http://ns.oplus.com/photos/1.0/camera/", "OpCamera");
            v6o.d("http://ns.google.com/photos/1.0/container/", "Container");
            v6o.d("http://ns.google.com/photos/1.0/container/item/", "Item");
            v6o.d("http://ns.adobe.com/hdr-gain-map/1.0/", "hdrgm");
        } catch (XMPException unused) {
            Log.e("OLIVE.JpegOLiveWriter", "[init] failed xmp registerNamespace");
        }
    }

    public static int a(int i, List list) {
        int size = list.size();
        int i2 = -1;
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            if (((adb) list.get(i3)).f1875a == i) {
                i2 = i3;
            }
            i3 = i4;
        }
        return i2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x005c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0060 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List d(java.util.List r9, com.oplus.aiunit.vision.bad r10) {
        /*
            int r0 = r9.size()
            r1 = 1
            if (r0 > r1) goto L_0x0009
            r9 = 0
            return r9
        L_0x0009:
            byte[] r10 = r10.a()
            com.oplus.aiunit.vision.adb r0 = new com.oplus.aiunit.vision.adb
            r0.<init>()
            r2 = 226(0xe2, float:3.17E-43)
            r0.f1875a = r2
            int r3 = r10.length
            int r3 = r3 + 2
            r0.b = r3
            java.lang.String r3 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            r0.d = r10
            int r10 = r9.size()
            r3 = 0
            r4 = r3
        L_0x0028:
            if (r4 >= r10) goto L_0x0062
            int r5 = r4 + 1
            java.lang.Object r6 = r9.get(r4)
            com.oplus.aiunit.vision.adb r6 = (com.oplus.aiunit.vision.adb) r6
            int r6 = r6.f1875a
            if (r6 != r2) goto L_0x0060
            java.lang.Object r6 = r9.get(r4)
            com.oplus.aiunit.vision.adb r6 = (com.oplus.aiunit.vision.adb) r6
            byte[] r6 = r6.a()
            java.lang.String r7 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
            int r7 = r6.length
            r8 = 4
            if (r7 >= r8) goto L_0x004a
            goto L_0x0059
        L_0x004a:
            byte[] r7 = new byte[r8]
            java.lang.System.arraycopy(r6, r3, r7, r3, r8)
            byte[] r6 = com.oplus.aiunit.vision.dad.f3174a
            boolean r6 = java.util.Arrays.equals(r7, r6)
            if (r6 == 0) goto L_0x0059
            r6 = r1
            goto L_0x005a
        L_0x0059:
            r6 = r3
        L_0x005a:
            if (r6 == 0) goto L_0x0060
            r9.set(r4, r0)
            return r9
        L_0x0060:
            r4 = r5
            goto L_0x0028
        L_0x0062:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            int r2 = a(r2, r9)
            r4 = -1
            if (r2 != r4) goto L_0x0074
            r2 = 225(0xe1, float:3.15E-43)
            int r2 = a(r2, r9)
        L_0x0074:
            if (r2 != r4) goto L_0x007c
            r2 = 224(0xe0, float:3.14E-43)
            int r2 = a(r2, r9)
        L_0x007c:
            if (r2 != r4) goto L_0x007f
            r2 = r3
        L_0x007f:
            int r2 = r2 + r1
            int r1 = r9.size()
            if (r2 <= r1) goto L_0x008a
            int r2 = r9.size()
        L_0x008a:
            java.util.List r1 = r9.subList(r3, r2)
            r10.addAll(r1)
            r10.add(r0)
            int r0 = r9.size()
            java.util.List r9 = r9.subList(r2, r0)
            r10.addAll(r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xcb.d(java.util.List, com.oplus.aiunit.vision.bad):java.util.List");
    }

    public static List e(List list, i6o i6o) {
        if (list.size() <= 1) {
            return null;
        }
        try {
            pyj pyj = new pyj();
            pyj.e(64, true);
            pyj.e(16, true);
            byte[] b = k6o.b(i6o, pyj);
            Intrinsics.checkNotNullExpressionValue(b, "serializeToBuffer(xmpMeta, options)");
            if (b.length > 65502) {
                return null;
            }
            int length = b.length + 29;
            byte[] bArr = new byte[length];
            byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            System.arraycopy(bytes, 0, bArr, 0, 29);
            System.arraycopy(b, 0, bArr, 29, b.length);
            adb adb = new adb();
            adb.f1875a = 225;
            adb.b = length + 2;
            Intrinsics.checkNotNullParameter(bArr, "<set-?>");
            adb.d = bArr;
            int size = list.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                if (((adb) list.get(i)).f1875a == 225) {
                    Logger logger = ddb.f3209a;
                    if (ddb.b(((adb) list.get(i)).a())) {
                        list.set(i, adb);
                        return list;
                    }
                }
                i = i2;
            }
            ArrayList arrayList = new ArrayList();
            int a2 = a(225, list);
            if (a2 == -1) {
                a2 = a(224, list);
            }
            if (a2 == -1) {
                a2 = 0;
            }
            arrayList.addAll(list.subList(0, a2));
            arrayList.add(adb);
            arrayList.addAll(list.subList(a2, list.size()));
            return arrayList;
        } catch (XMPException unused) {
            return null;
        }
    }

    public final FileInputStream b() {
        return new FileInputStream(this.f12054a);
    }

    public final FileOutputStream c(boolean z) {
        return new FileOutputStream(this.f12054a, z);
    }

    public final void f(FileOutputStream fileOutputStream, List list) {
        Intrinsics.checkNotNullParameter(fileOutputStream, RequestData.TYPE_OS);
        Intrinsics.checkNotNullParameter(list, "sections");
        try {
            fileOutputStream.write(255);
            fileOutputStream.write(EventType.SCENE_MODE_BT_DEVICE);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                adb adb = (adb) it.next();
                fileOutputStream.write(255);
                fileOutputStream.write(adb.f1875a);
                int i = adb.b;
                if (i > 0) {
                    fileOutputStream.write(i >> 8);
                    fileOutputStream.write(i & 255);
                }
                fileOutputStream.write(adb.a());
            }
            Unit unit = Unit.INSTANCE;
            th = null;
            CloseableKt.closeFinally(fileOutputStream, th);
            fileOutputStream = b();
            try {
                Logger logger = cdb.f2737a;
                this.c = cdb.a(fileOutputStream, zcb.a());
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x003c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x003d A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #2 {all -> 0x005c, blocks: (B:12:0x001f, B:15:0x0026, B:16:0x002c, B:18:0x0030, B:25:0x003d, B:30:0x004d, B:26:0x0041, B:29:0x0048), top: B:38:0x001f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g(com.oplus.aiunit.vision.bad r6) {
        /*
            r5 = this;
            java.lang.String r0 = "mpfInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List<com.oplus.aiunit.vision.adb> r0 = r5.c
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0012
            goto L_0x0014
        L_0x0012:
            r0 = r2
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            java.lang.String r3 = "OLIVE.JpegOLiveWriter"
            if (r0 == 0) goto L_0x001f
            java.lang.String r5 = "[writeMpfInfo] jpeg file sections is empty"
            android.util.Log.e(r3, r5)
            return r2
        L_0x001f:
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x005c
            java.util.List<com.oplus.aiunit.vision.adb> r0 = r5.c     // Catch: all -> 0x005c
            if (r0 != 0) goto L_0x0026
            goto L_0x002c
        L_0x0026:
            java.util.List r6 = d(r0, r6)     // Catch: all -> 0x005c
            r5.c = r6     // Catch: all -> 0x005c
        L_0x002c:
            java.util.List<com.oplus.aiunit.vision.adb> r6 = r5.c     // Catch: all -> 0x005c
            if (r6 == 0) goto L_0x0039
            boolean r6 = r6.isEmpty()     // Catch: all -> 0x005c
            if (r6 == 0) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r6 = r2
            goto L_0x003a
        L_0x0039:
            r6 = r1
        L_0x003a:
            if (r6 == 0) goto L_0x003d
            return r2
        L_0x003d:
            java.io.FileOutputStream r6 = r5.c(r2)     // Catch: all -> 0x005c
            java.util.List<com.oplus.aiunit.vision.adb> r0 = r5.c     // Catch: all -> 0x0055
            r4 = 0
            if (r0 != 0) goto L_0x0048
            r5 = r4
            goto L_0x004d
        L_0x0048:
            r5.f(r6, r0)     // Catch: all -> 0x0055
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0055
        L_0x004d:
            kotlin.io.CloseableKt.closeFinally(r6, r4)     // Catch: all -> 0x005c
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x005c
            goto L_0x0067
        L_0x0055:
            r5 = move-exception
            throw r5     // Catch: all -> 0x0057
        L_0x0057:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r6, r5)     // Catch: all -> 0x005c
            throw r0     // Catch: all -> 0x005c
        L_0x005c:
            r5 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x0067:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            if (r5 != 0) goto L_0x006e
            return r1
        L_0x006e:
            java.lang.String r6 = "[writeXMPMeta] failed:"
            android.util.Log.e(r3, r6, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xcb.g(com.oplus.aiunit.vision.bad):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01de A[Catch: all -> 0x01fc, TRY_LEAVE, TryCatch #2 {all -> 0x01fc, blocks: (B:84:0x01c0, B:87:0x01c7, B:88:0x01cd, B:90:0x01d1, B:97:0x01de, B:102:0x01ed, B:98:0x01e2, B:101:0x01e8), top: B:110:0x01c0 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(com.oplus.aiunit.vision.yvh r13) {
        /*
        // Method dump skipped, instructions count: 533
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xcb.h(com.oplus.aiunit.vision.yvh):boolean");
    }
}
