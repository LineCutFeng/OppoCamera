package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackEventDaoProviderImpl.kt */
/* loaded from: classes11.dex */
public final class nmm implements lmm {

    /* renamed from: a  reason: collision with root package name */
    public final long f7659a;
    public final Context b;

    public nmm(long j, Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f7659a = j;
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.lmm
    public final int a(List<Long> list, int i, int i2, Class<? extends qoa> cls) {
        Intrinsics.checkParameterIsNotNull(list, "ids");
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.b.getContentResolver();
            Uri uri = kmm.f6387a;
            Bundle bundle = new Bundle();
            bundle.putLongArray("_id", CollectionsKt.toLongArray(list));
            bundle.putInt("dataType", i2);
            bundle.putInt("eventCacheStatus", i);
            bundle.putInt("eventNetType", omm.c(cls));
            bundle.putInt("uploadType", omm.d(cls));
            Bundle call = contentResolver.call(uri, "updateEventCacheStatus", (String) null, bundle);
            if (call != null) {
                return lh2.a(0, GalleryOpenProvider.COLUMN_COUNT, call);
            }
            return 0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                i0c.b(tmm.f10424a, "TrackEventDaoProviderImpl", hbd.a("updateEventCacheStatus: error=", c), null, 12);
            }
            return 0;
        }
    }

    @Override // com.oplus.aiunit.vision.lmm
    public final int b(List<? extends qoa> list) {
        Intrinsics.checkParameterIsNotNull(list, "data");
        try {
            Result.Companion companion = Result.Companion;
            ArrayList<String> arrayList = new ArrayList<>();
            for (qoa qoa : list) {
                arrayList.add(omm.e(qoa).toString());
            }
            ContentResolver contentResolver = this.b.getContentResolver();
            Uri uri = kmm.f6387a;
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.f7659a);
            bundle.putStringArrayList("eventList", arrayList);
            Bundle call = contentResolver.call(uri, "removeEvent", (String) null, bundle);
            if (call != null) {
                return lh2.a(0, GalleryOpenProvider.COLUMN_COUNT, call);
            }
            return 0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                i0c.b(tmm.f10424a, "TrackEventDaoProviderImpl", hbd.a("removeEvent: error=", c), null, 12);
            }
            return 0;
        }
    }

    @Override // com.oplus.aiunit.vision.lmm
    public final List<qoa> c(long j, int i, int i2, Class<? extends qoa> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        return d(j, i, -1, i2, cls);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0063 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0064 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:3:0x0006, B:5:0x004a, B:7:0x0057, B:14:0x0064, B:15:0x006d, B:17:0x0073, B:19:0x007f), top: B:27:0x0006 }] */
    @Override // com.oplus.aiunit.vision.lmm
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.qoa> d(long r9, int r11, int r12, int r13, java.lang.Class<? extends com.oplus.aiunit.vision.qoa> r14) {
        /*
            r8 = this;
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r14, r0)
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0085
            android.content.Context r1 = r8.b     // Catch: all -> 0x0085
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: all -> 0x0085
            android.net.Uri r2 = com.oplus.aiunit.vision.kmm.f6387a     // Catch: all -> 0x0085
            java.lang.String r3 = "queryEvent"
            android.os.Bundle r4 = new android.os.Bundle     // Catch: all -> 0x0085
            r4.<init>()     // Catch: all -> 0x0085
            java.lang.String r5 = "appId"
            long r6 = r8.f7659a     // Catch: all -> 0x0085
            r4.putLong(r5, r6)     // Catch: all -> 0x0085
            java.lang.String r8 = "startIndex"
            r4.putLong(r8, r9)     // Catch: all -> 0x0085
            java.lang.String r8 = "limit"
            r4.putInt(r8, r11)     // Catch: all -> 0x0085
            java.lang.String r8 = "dataType"
            r4.putInt(r8, r12)     // Catch: all -> 0x0085
            java.lang.String r8 = "eventNetType"
            int r9 = com.oplus.aiunit.vision.omm.c(r14)     // Catch: all -> 0x0085
            r4.putInt(r8, r9)     // Catch: all -> 0x0085
            java.lang.String r8 = "uploadType"
            int r9 = com.oplus.aiunit.vision.omm.d(r14)     // Catch: all -> 0x0085
            r4.putInt(r8, r9)     // Catch: all -> 0x0085
            java.lang.String r8 = "eventCacheStatus"
            r4.putInt(r8, r13)     // Catch: all -> 0x0085
            android.os.Bundle r8 = r1.call(r2, r3, r0, r4)     // Catch: all -> 0x0085
            if (r8 == 0) goto L_0x0084
            java.lang.String r9 = "context.contentResolver.…        }) ?: return null"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r8, r9)     // Catch: all -> 0x0085
            java.lang.String r9 = "queryData"
            java.util.ArrayList r8 = com.oplus.aiunit.vision.lh2.d(r8, r9)     // Catch: all -> 0x0085
            if (r8 == 0) goto L_0x0060
            boolean r9 = r8.isEmpty()     // Catch: all -> 0x0085
            if (r9 == 0) goto L_0x005e
            goto L_0x0060
        L_0x005e:
            r9 = 0
            goto L_0x0061
        L_0x0060:
            r9 = 1
        L_0x0061:
            if (r9 == 0) goto L_0x0064
            return r0
        L_0x0064:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: all -> 0x0085
            r9.<init>()     // Catch: all -> 0x0085
            java.util.Iterator r8 = r8.iterator()     // Catch: all -> 0x0085
        L_0x006d:
            boolean r10 = r8.hasNext()     // Catch: all -> 0x0085
            if (r10 == 0) goto L_0x0083
            java.lang.Object r10 = r8.next()     // Catch: all -> 0x0085
            java.lang.String r10 = (java.lang.String) r10     // Catch: all -> 0x0085
            com.oplus.aiunit.vision.qoa r10 = com.oplus.aiunit.vision.omm.a(r10)     // Catch: all -> 0x0085
            if (r10 == 0) goto L_0x006d
            r9.add(r10)     // Catch: all -> 0x0085
            goto L_0x006d
        L_0x0083:
            return r9
        L_0x0084:
            return r0
        L_0x0085:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.Companion
            java.lang.Throwable r8 = com.oplus.aiunit.vision.vp1.c(r8)
            if (r8 == 0) goto L_0x009d
            com.oplus.aiunit.vision.i0c r9 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.String r10 = "queryEvent: error="
            java.lang.String r8 = com.oplus.aiunit.vision.hbd.a(r10, r8)
            r10 = 12
            java.lang.String r11 = "TrackEventDaoProviderImpl"
            com.oplus.aiunit.vision.i0c.b(r9, r11, r8, r0, r10)
        L_0x009d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nmm.d(long, int, int, int, java.lang.Class):java.util.List");
    }

    @Override // com.oplus.aiunit.vision.lmm
    public final int e(List<? extends qoa> list) {
        Intrinsics.checkParameterIsNotNull(list, "data");
        try {
            Result.Companion companion = Result.Companion;
            ArrayList<String> arrayList = new ArrayList<>();
            for (qoa qoa : list) {
                arrayList.add(omm.e(qoa).toString());
            }
            ContentResolver contentResolver = this.b.getContentResolver();
            Uri uri = kmm.f6387a;
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.f7659a);
            bundle.putStringArrayList("eventList", arrayList);
            Bundle call = contentResolver.call(uri, "insertEvent", (String) null, bundle);
            if (call != null) {
                return lh2.a(0, GalleryOpenProvider.COLUMN_COUNT, call);
            }
            return 0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                i0c.b(tmm.f10424a, "TrackEventDaoProviderImpl", hbd.a("insertEvent: error=", c), null, 12);
            }
            return 0;
        }
    }

    @Override // com.oplus.aiunit.vision.lmm
    public final int f(int i, Class<? extends qoa> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.b.getContentResolver();
            Uri uri = kmm.f6387a;
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.f7659a);
            bundle.putInt("dataType", i);
            bundle.putInt("eventNetType", omm.c(cls));
            bundle.putInt("uploadType", omm.d(cls));
            Bundle call = contentResolver.call(uri, "queryEventCount", (String) null, bundle);
            if (call != null) {
                return lh2.a(0, GalleryOpenProvider.COLUMN_COUNT, call);
            }
            return 0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                i0c.b(tmm.f10424a, "TrackEventDaoProviderImpl", hbd.a("queryEventCount: error=", c), null, 12);
            }
            return 0;
        }
    }
}
