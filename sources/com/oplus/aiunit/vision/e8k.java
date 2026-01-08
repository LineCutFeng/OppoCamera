package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.drm.DrmManagerClient;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.customer.feedback.sdk.util.LogUtil;
import com.heytap.addon.media.MediaFile;
import com.oplus.aiunit.vision.h6n;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShareMediaInfo.kt */
@SourceDebugExtension({"SMAP\nShareMediaInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareMediaInfo.kt\ncom/oplus/gallery/business_lib/securityshare/data/ShareMediaInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
/* loaded from: classes8.dex */
public class e8k implements zca {

    /* renamed from: a  reason: collision with root package name */
    public static final e8k f3584a = new e8k();
    public static long b;

    public e8k(int i) {
    }

    public static final boolean b(StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "<this>");
        if (storageType == StorageType.MEMORY_AND_DISK || storageType == StorageType.DISK_ONLY) {
            return true;
        }
        return false;
    }

    public static void c(int i, String str) {
        int lastIndexOf;
        int i2;
        String str2 = "";
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace != null && stackTrace.length > 1 && (str2 = stackTrace[1].getClassName()) != null && (lastIndexOf = str2.lastIndexOf(46)) > -1 && (i2 = lastIndexOf + 1) < str2.length()) {
            str2 = str2.substring(i2);
        }
        teo teo = new teo(System.currentTimeMillis(), i, str2, str);
        zeo zeo = zeo.d;
        if (zeo.f12967a == null) {
            LogUtil.e("FbLogUpdater", "log saved path is null.");
            return;
        }
        if (zeo.b == null) {
            synchronized (zeo) {
                if (zeo.b == null) {
                    Thread thread = new Thread(new yeo(zeo));
                    zeo.b = thread;
                    thread.setDaemon(true);
                    zeo.b.start();
                }
            }
        }
        try {
            zeo.c.put(teo);
        } catch (InterruptedException e) {
            LogUtil.e("FbLogUpdater", "exceptionInfo：" + e);
        }
    }

    public static boolean f(Context context, String str) {
        boolean z = false;
        if (!((Boolean) ps7.o0.getValue()).booleanValue() || TextUtils.isEmpty(str)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        String mimeTypeForFile = MediaFile.getMimeTypeForFile(str);
        Intrinsics.checkNotNullExpressionValue(mimeTypeForFile, "getMimeTypeForFile(...)");
        Intrinsics.checkNotNullParameter(mimeTypeForFile, "mimeType");
        if (MediaFile.isDrmFileType(MediaFile.getFileTypeForMimeType(mimeTypeForFile))) {
            try {
                DrmManagerClient drmManagerClient = new DrmManagerClient(context);
                z = drmManagerClient.canHandle(str, (String) null);
                drmManagerClient.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return z;
    }

    public static boolean g() {
        return h(300);
    }

    public static boolean h(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - b;
        if (0 < j && j < ((long) i)) {
            return true;
        }
        b = currentTimeMillis;
        return false;
    }

    public static final int j(String str) {
        Integer num;
        if (str == null) {
            return 0;
        }
        try {
            Result.Companion companion = Result.Companion;
            num = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt(str)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            kg8.u("parseIntSafely error", r1, null, 4);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        return ((Number) num).intValue();
    }

    public static final long k(String str) {
        Long l;
        if (str == null) {
            return 0;
        }
        try {
            Result.Companion companion = Result.Companion;
            l = Result.m99constructorimpl(Long.valueOf(Long.parseLong(str)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            l = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(l);
        if (r2 != null) {
            kg8.u("parseLongSafely error", r2, null, 4);
        }
        if (Result.m105isFailureimpl(l)) {
            l = 0L;
        }
        return ((Number) l).longValue();
    }

    public static void l(String str, String str2, String str3) {
        if (str3 != null) {
            if (!TextUtils.equals("/Picked/DayAlbum", str)) {
                s6o.b();
                uwj.f11008a.getClass();
                Intrinsics.checkNotNullParameter(str3, "filePath");
                ArrayList e = uwj.e(CollectionsKt.listOf(str3));
                List listOf = CollectionsKt.listOf(str3);
                ArrayList arrayList = new ArrayList();
                new wwj(listOf, arrayList).a();
                if (!e.contains(str3)) {
                    uwj.b(CollectionsKt.listOf(str3));
                } else if (arrayList.contains(str3)) {
                    uwj.g(CollectionsKt.listOf(str3));
                }
            } else {
                kg8.e("SeniorPickedScoreShare", "setAsSeniorPickedDataInternal.", null);
                s6o.b();
                if (!Intrinsics.areEqual(str3, str2)) {
                    uwj.f11008a.getClass();
                    uwj.f(str2, str3);
                } else {
                    uwj.f11008a.getClass();
                    Intrinsics.checkNotNullParameter(str3, "path");
                    ContentValues a2 = xn.a("senior_result_version", "");
                    a2.put("version", (Integer) 2);
                    h6n.a aVar = new h6n.a();
                    aVar.f6623a = 0;
                    aVar.b = 24;
                    aVar.g = "_data = ? ";
                    aVar.h = new String[]{str3};
                    aVar.f = new ut4(a2);
                    Integer a3 = new h6n(aVar).a();
                    Intrinsics.checkNotNull(a3);
                    if (a3.intValue() <= 0) {
                        uwj.f(null, str3);
                    }
                }
                kg8.e("SeniorPickedScoreShare", "setAsSeniorPickedDataInternal. end", null);
            }
        }
    }

    public List a() {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.zca
    public void d(String str, String str2, Object... objArr) {
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
    }

    @Override // com.oplus.aiunit.vision.zca
    public void e(String str, String str2, Object... objArr) {
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
    }

    @Override // com.oplus.aiunit.vision.zca
    public void i(String str, String str2, Object... objArr) {
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
    }

    @Override // com.oplus.aiunit.vision.zca
    public void v(String str, String str2, Object... objArr) {
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
    }

    @Override // com.oplus.aiunit.vision.zca
    public void w(String str, String str2, Object... objArr) {
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
    }
}
