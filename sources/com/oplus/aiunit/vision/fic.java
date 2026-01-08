package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.framework.editingability.cache.BaseContent;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MediaCache.kt */
@WorkerThread
/* loaded from: classes9.dex */
public final class fic {

    /* renamed from: a  reason: collision with root package name */
    public final mv2 f4152a;

    public fic(cu2 cu2, v86 v86, p96 p96) {
        Intrinsics.checkNotNullParameter(cu2, "cacheConfig");
        Intrinsics.checkNotNullParameter(v86, "editingCoroutineScope");
        Intrinsics.checkNotNullParameter(p96, "onCacheSpaceInfo");
        this.f4152a = new mv2(cu2, v86, p96);
    }

    public static String b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return String.valueOf(lowerCase.hashCode());
    }

    @WorkerThread
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        String b = b(str);
        mv2 mv2 = this.f4152a;
        mv2.getClass();
        Intrinsics.checkNotNullParameter(b, "key");
        mv2.d().b(b, true);
        mv2.c().b(b, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.framework.editingability.cache.IContent c(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r7 = b(r7)
            com.oplus.aiunit.vision.mv2 r6 = r6.f4152a
            r6.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.e(r7)
            r1 = 0
            if (r0 != 0) goto L_0x0019
            goto L_0x0081
        L_0x0019:
            com.oplus.aiunit.vision.o7a r0 = r6.d()
            com.oplus.gallery.framework.editingability.cache.ICacheable r0 = r0.h(r7)
            java.lang.String r2 = "Cache#CacheRouter"
            r3 = 1
            if (r0 == 0) goto L_0x0044
            boolean r4 = com.oplus.aiunit.vision.bi8.t()
            if (r4 == 0) goto L_0x0036
            com.oplus.aiunit.vision.kg8 r4 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.fv2 r5 = new com.oplus.aiunit.vision.fv2
            r5.<init>(r7, r0)
            com.oplus.aiunit.vision.f96.a(r4, r2, r5)
        L_0x0036:
            boolean r4 = r0.isRecycle()
            if (r4 != 0) goto L_0x003d
            goto L_0x0082
        L_0x003d:
            com.oplus.aiunit.vision.o7a r0 = r6.d()
            r0.b(r7, r3)
        L_0x0044:
            com.oplus.aiunit.vision.o7a r0 = r6.c()
            com.oplus.gallery.framework.editingability.cache.ICacheable r0 = r0.h(r7)
            if (r0 == 0) goto L_0x0081
            boolean r4 = com.oplus.aiunit.vision.bi8.t()
            if (r4 == 0) goto L_0x005e
            com.oplus.aiunit.vision.kg8 r4 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.gv2 r5 = new com.oplus.aiunit.vision.gv2
            r5.<init>(r7, r0)
            com.oplus.aiunit.vision.f96.a(r4, r2, r5)
        L_0x005e:
            boolean r2 = r0.isRecycle()
            if (r2 != 0) goto L_0x007a
            com.oplus.aiunit.vision.ov2 r2 = r6.b()
            r2.getClass()
            java.lang.String r2 = "cache"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            boolean r2 = r0.supportCache(r3)
            if (r2 == 0) goto L_0x0082
            r6.f(r7, r0)
            goto L_0x0082
        L_0x007a:
            com.oplus.aiunit.vision.o7a r6 = r6.c()
            r6.b(r7, r3)
        L_0x0081:
            r0 = r1
        L_0x0082:
            boolean r6 = r0 instanceof com.oplus.gallery.framework.editingability.cache.IContent
            if (r6 == 0) goto L_0x0089
            r1 = r0
            com.oplus.gallery.framework.editingability.cache.IContent r1 = (com.oplus.gallery.framework.editingability.cache.IContent) r1
        L_0x0089:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fic.c(java.lang.String):com.oplus.gallery.framework.editingability.cache.IContent");
    }

    @WorkerThread
    public final void d(String str, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(baseContent, "content");
        String b = b(str);
        mv2 mv2 = this.f4152a;
        mv2.getClass();
        Intrinsics.checkNotNullParameter(b, "key");
        Intrinsics.checkNotNullParameter(baseContent, "content");
        if (baseContent.getNeedForceUpdate() || !mv2.e(b)) {
            mv2.b().getClass();
            Intrinsics.checkNotNullParameter(baseContent, "cache");
            if (baseContent.supportCache(1)) {
                mv2.f(b, baseContent);
            } else {
                mv2.b().getClass();
                Intrinsics.checkNotNullParameter(baseContent, "cache");
                if (baseContent.supportCache(2)) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(mv2.f7343a, Dispatchers.getIO(), null, new iv2(mv2, b, baseContent, null), 2, null);
                } else {
                    f96.b(kg8.f6299a, "Cache#CacheRouter", new jv2(baseContent));
                }
            }
        } else {
            f96.b(kg8.f6299a, "Cache#CacheRouter", new hv2(b));
        }
        if (Unit.INSTANCE == null) {
            f96.b(kg8.f6299a, "Cache#MediaCache", new eic(baseContent));
        }
    }
}
