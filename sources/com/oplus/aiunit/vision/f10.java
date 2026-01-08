package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.tpi;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.photoeditor.aifilter.transform.ColorTransformProcessor;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: AiFilterHelper.kt */
@SourceDebugExtension({"SMAP\nAiFilterHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiFilterHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/aifilter/common/AiFilterHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,267:1\n37#2,2:268\n37#2,2:270\n29#3:272\n29#3:274\n81#4:273\n81#4:275\n*S KotlinDebug\n*F\n+ 1 AiFilterHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/aifilter/common/AiFilterHelper\n*L\n110#1:268,2\n135#1:270,2\n251#1:272\n262#1:274\n251#1:273\n262#1:275\n*E\n"})
/* loaded from: classes10.dex */
public final class f10 {

    /* renamed from: a  reason: collision with root package name */
    public static final f10 f3918a = new f10();
    public static final t30 b;
    public static boolean c;

    /* compiled from: AiFilterHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a implements tpi.b {
        @Override // com.oplus.aiunit.vision.tpi.b
        public final void a(HashMap<String, qpi> hashMap) {
            Intrinsics.checkNotNullParameter(hashMap, "modelInfoMap");
            t30 t30 = f10.b;
            t30.e = hashMap.get(t30.f12360a);
        }

        @Override // com.oplus.aiunit.vision.tpi.b
        public final void onFailure(int i) {
            z2c.a("init, fetch remote model failed, error code = ", i, "AiFilterHelper", null);
        }
    }

    static {
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        b = new t30(context);
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        tpi.b(context2, new a(), true, "AiFilterHelper");
    }

    public static int a() {
        qpi qpi = b.e;
        if (qpi != null) {
            return qpi.b;
        }
        return -1;
    }

    public static boolean b(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        for (String str2 : t30.n) {
            if (!new tt7(vdo.a(wdo.a(str), tt7.c, str2)).e()) {
                return false;
            }
        }
        return new tt7(vdo.a(wdo.a(str), tt7.c, "model.data")).e();
    }

    public static boolean c() {
        t30 t30 = b;
        if (t30.e() < 17) {
            return false;
        }
        if (c) {
            return b(t30.d());
        }
        c = t30.o();
        k3c.a(new StringBuilder("[isSourceReady]: isSourceReady = "), c, "AiFilterHelper", null);
        return c;
    }

    public static boolean d() {
        StringBuilder sb = new StringBuilder("isUpgradable: localVersion = ");
        t30 t30 = b;
        sb.append(t30.e());
        sb.append(" , cloudVersion = ");
        sb.append(a());
        kg8.e("AiFilterHelper", sb.toString(), null);
        if (t30.e() < a()) {
            return true;
        }
        return false;
    }

    public static boolean e() {
        try {
            ColorTransformProcessor.emptyCall();
            return true;
        } catch (Throwable unused) {
            kg8.e("AiFilterHelper", "loadDynamically: has not loaded yet.", null);
            String d = b.d();
            boolean z = false;
            if (!b(d)) {
                kg8.K("AiFilterHelper", "loadDynamically: currentPath is not exist, return", null);
                return false;
            }
            try {
                for (String str : t30.n) {
                    System.load(d + tt7.c + str);
                }
                if (d == null || d.length() == 0) {
                    z = true;
                }
                if (z) {
                    kg8.K("AiFilterHelper", "clearOldVersion: currentPath is null or empty, return", null);
                } else {
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), null, null, new g10(d, null), 3, null);
                }
                return true;
            } catch (Throwable th) {
                kg8.K("AiFilterHelper", "loadDynamically: ", th);
                return false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    public static void f(mt5 mt5) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(mt5, "listener");
        Integer num = mt5.c;
        if (num != null) {
            int intValue = num.intValue();
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(IDownloadAbility.class);
            } else {
                autoCloseable = th;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
            if (iDownloadAbility != null) {
                try {
                    iDownloadAbility.l7(intValue, mt5);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(iDownloadAbility, th);
                    }
                }
            }
        }
    }
}
