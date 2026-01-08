package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.g3d;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.foundation.database.helper.InsertFileNameContentType;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RemoteModelInfoManager.kt */
@SourceDebugExtension({"SMAP\nRemoteModelInfoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteModelInfoManager.kt\ncom/oplus/gallery/basebiz/helper/RemoteModelInfoManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,306:1\n29#2:307\n29#2:309\n81#3:308\n81#3:310\n1855#4,2:311\n1855#4,2:313\n1#5:315\n215#6,2:316\n*S KotlinDebug\n*F\n+ 1 RemoteModelInfoManager.kt\ncom/oplus/gallery/basebiz/helper/RemoteModelInfoManager\n*L\n106#1:307\n143#1:309\n106#1:308\n143#1:310\n236#1:311,2\n251#1:313,2\n277#1:316,2\n*E\n"})
/* loaded from: classes8.dex */
public final class tpi {

    /* renamed from: a  reason: collision with root package name */
    public static volatile int f10462a;
    public static final HashMap<String, qpi> b = new HashMap<>();
    public static final ArrayList c = new ArrayList();

    /* compiled from: RemoteModelInfoManager.kt */
    /* loaded from: classes8.dex */
    public static final class a implements x41<uhe<g3d>> {
        @Override // com.oplus.aiunit.vision.x41
        public final void onFailed(int i, String str) {
            kg8.l("RemoteModelInfoManager", 3, dl2.a("onFailed, onFailed, code=", i, ", msg=", str), null);
            tpi.e(i);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.x41
        public final void onSuccess(uhe<g3d> uhe) {
            g3d g3d;
            List<g3d.a> list;
            List<b> mutableList;
            HashMap<String, qpi> hashMap;
            Object obj;
            uhe<g3d> uhe2 = uhe;
            if (uhe2 != null) {
                g3d = uhe2.b();
            } else {
                g3d = null;
            }
            if (g3d != null) {
                list = g3d.a();
            } else {
                list = null;
            }
            if (uhe2 == null || g3d == null || list == null) {
                kg8.s("RemoteModelInfoManager", 3, null, new rpi(uhe2, g3d, list), 4);
                tpi.e(1);
                return;
            }
            boolean d = tpi.d();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String valueOf = String.valueOf(m51.b(context));
            if (d && valueOf.length() > 8) {
                valueOf = valueOf.substring(0, 8);
                Intrinsics.checkNotNullExpressionValue(valueOf, "substring(...)");
            }
            int parseInt = Integer.parseInt(valueOf);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (g3d.a aVar : list) {
                try {
                    Result.Companion companion = Result.Companion;
                    if (bi8.H()) {
                        kg8.b("RemoteModelInfoManager", 3, "onSuccess, remoteModelBean=" + aVar);
                    }
                    String d2 = aVar.d();
                    Intrinsics.checkNotNullExpressionValue(d2, "getSendAppVersion(...)");
                    int parseInt2 = Integer.parseInt(d2);
                    if (parseInt2 > parseInt) {
                        kg8.c("RemoteModelInfoManager", 3, new spi(parseInt2, parseInt));
                    } else {
                        String c = aVar.c();
                        Intrinsics.checkNotNullExpressionValue(c, "getModelVersion(...)");
                        int parseInt3 = Integer.parseInt(c);
                        qpi qpi = (qpi) linkedHashMap.get(aVar.b());
                        if (qpi == null || parseInt3 > qpi.b) {
                            Intrinsics.checkNotNull(aVar);
                            String b = aVar.b();
                            String f = aVar.f();
                            String c2 = aVar.c();
                            Intrinsics.checkNotNullExpressionValue(c2, "getModelVersion(...)");
                            int parseInt4 = Integer.parseInt(c2);
                            String e = aVar.e();
                            Intrinsics.checkNotNull(b);
                            qpi qpi2 = new qpi(b, parseInt4, e, f);
                            linkedHashMap.put(qpi2.f9102a, qpi2);
                            nxh.e(aVar.b(), null, InsertFileNameContentType.REMOTE_MODEL);
                        }
                    }
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r5 = Result.m102exceptionOrNullimpl(obj);
                if (r5 != null) {
                    kg8.l("RemoteModelInfoManager", 3, "onSuccess, modelName = " + aVar.b() + ", modelId = " + aVar.a() + ", error = " + r5, null);
                }
            }
            kg8.b("RemoteModelInfoManager", 3, "onSuccess, modelBeanList=" + list.size() + ", tempModelInfoMap=" + linkedHashMap.size());
            HashMap<String, qpi> hashMap2 = tpi.b;
            synchronized (hashMap2) {
                hashMap2.clear();
                hashMap2.putAll(linkedHashMap);
                if (bi8.H()) {
                    Iterator<Map.Entry<String, qpi>> it = hashMap2.entrySet().iterator();
                    while (it.hasNext()) {
                        kg8.e("RemoteModelInfoManager", "initCache, entry=" + it.next(), null);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            int i = tpi.f10462a;
            tpi.f10462a = 2;
            ArrayList arrayList = tpi.c;
            synchronized (arrayList) {
                mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                kg8.e("RemoteModelInfoManager", "onSuccess, listenerList size=" + arrayList.size() + ", clear", null);
                arrayList.clear();
            }
            HashMap<String, qpi> hashMap3 = tpi.b;
            synchronized (hashMap3) {
                hashMap = new HashMap<>(hashMap3);
            }
            for (b bVar : mutableList) {
                bVar.a(hashMap);
            }
        }
    }

    /* compiled from: RemoteModelInfoManager.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void a(HashMap<String, qpi> hashMap);

        void onFailure(int i);
    }

    /* compiled from: RemoteModelInfoManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $entrance;
        final /* synthetic */ boolean $retryWhenInitFailed;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, boolean z) {
            super(0);
            this.$entrance = str;
            this.$retryWhenInitFailed = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "fetch, start, entrance=" + this.$entrance + " state=" + tpi.f10462a + ", retryWhenFailed=" + this.$retryWhenInitFailed;
        }
    }

    /* compiled from: RemoteModelInfoManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("fetch, cacheSize=");
            HashMap<String, qpi> hashMap = tpi.b;
            sb.append(hashMap.size());
            sb.append(" , modelInfoMap = ");
            sb.append(hashMap);
            return sb.toString();
        }
    }

    /* compiled from: RemoteModelInfoManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ String $entrance;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "fetchCacheRemoteModelInfo, start, entrance=" + this.$entrance + " state=" + tpi.f10462a + ", cacheSize=" + tpi.b.size();
        }
    }

    public static void a(b bVar) {
        ArrayList arrayList = c;
        synchronized (arrayList) {
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @JvmStatic
    public static final void b(Context context, b bVar, boolean z, String str) {
        GalleryApplication galleryApplication;
        Object obj;
        boolean z2;
        HashMap<String, qpi> hashMap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "entrance");
        Context applicationContext = context.getApplicationContext();
        kg8.i("RemoteModelInfoManager", new c(str, z), 2);
        Throwable th = null;
        if (!vid.d()) {
            kg8.K("RemoteModelInfoManager", "fetch, failed! no network permissions", th);
            if (bVar != null) {
                bVar.onFailure(0);
                return;
            }
            return;
        }
        if (f10462a == 2) {
            HashMap<String, qpi> hashMap2 = b;
            synchronized (hashMap2) {
                kg8.c("RemoteModelInfoManager", 3, d.INSTANCE);
                z2 = !hashMap2.isEmpty();
                hashMap = new HashMap<>(hashMap2);
                Unit unit = Unit.INSTANCE;
            }
            if (z2) {
                kg8.e("RemoteModelInfoManager", "fetch, success, return cache", th);
                if (bVar != null) {
                    bVar.a(hashMap);
                    return;
                }
                return;
            } else if (!z) {
                kg8.o("RemoteModelInfoManager", "fetch, failed! had init but cache error", th);
                if (bVar != null) {
                    bVar.onFailure(2);
                    return;
                }
                return;
            }
        }
        if (f10462a == 1) {
            kg8.e("RemoteModelInfoManager", "fetch, state is running, add listener", th);
            a(bVar);
            return;
        }
        kg8.e("RemoteModelInfoManager", "fetch, real fetch", th);
        f10462a = 1;
        a(bVar);
        Intrinsics.checkNotNull(applicationContext);
        Context applicationContext2 = applicationContext.getApplicationContext();
        if (applicationContext2 instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext2;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(IDownloadAbility.class);
        } else {
            obj = th;
        }
        IDownloadAbility iDownloadAbility = (IDownloadAbility) obj;
        if (iDownloadAbility != null) {
            try {
                if (iDownloadAbility.Y(applicationContext, new a(), new r09(applicationContext, new ghd(), d())) != null) {
                    return;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(iDownloadAbility, th2);
                }
            }
        }
        e(3);
        Unit unit2 = Unit.INSTANCE;
    }

    @JvmStatic
    public static final qpi c(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "modelName");
        Intrinsics.checkNotNullParameter(str2, "entrance");
        kg8.i("RemoteModelInfoManager", new e(str2), 2);
        if (f10462a == 2) {
            HashMap<String, qpi> hashMap = b;
            if (!hashMap.isEmpty()) {
                kg8.e("RemoteModelInfoManager", "fetchCacheRemoteModelInfo, success", null);
                return hashMap.get(str);
            }
        }
        return null;
    }

    public static boolean d() {
        if (bq4.d("is_region_cn", false, true) || !y11.i.a()) {
            return false;
        }
        return true;
    }

    public static void e(int i) {
        List<b> mutableList;
        f10462a = 2;
        ArrayList arrayList = c;
        synchronized (arrayList) {
            mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            kg8.e("RemoteModelInfoManager", "onFailure, listenerList size=" + arrayList.size() + ", clear", null);
            arrayList.clear();
            Unit unit = Unit.INSTANCE;
        }
        for (b bVar : mutableList) {
            bVar.onFailure(i);
        }
    }

    public static void f(b bVar) {
        ArrayList arrayList = c;
        synchronized (arrayList) {
            if (bVar != null) {
                arrayList.remove(bVar);
            }
        }
    }
}
