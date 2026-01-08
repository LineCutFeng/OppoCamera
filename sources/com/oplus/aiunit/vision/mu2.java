package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CacheKeyFactory.kt */
@SourceDebugExtension({"SMAP\nCacheKeyFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheKeyFactory.kt\ncom/oplus/gallery/framework/abilities/caching/key/CacheKeyFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
/* loaded from: classes9.dex */
public final class mu2 {
    @JvmStatic
    public static final lu2 a(sxi sxi, sy4 sy4) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(sxi, "resourceKey");
        Intrinsics.checkNotNullParameter(sy4, "cropParams");
        lu2 lu2 = null;
        if (sxi instanceof swb) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(new cwb((swb) sxi, sy4));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r6 = Result.m102exceptionOrNullimpl(obj);
            if (r6 != null) {
                kg8.o("CacheKeyFactory", "Exception when create cacheKey with message " + r6.getMessage() + ' ', null);
            }
            if (!Result.m105isFailureimpl(obj)) {
                lu2 = obj;
            }
            return lu2;
        } else if (sxi instanceof ho7) {
            try {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(new go7((ho7) sxi));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r62 = Result.m102exceptionOrNullimpl(obj2);
            if (r62 != null) {
                kg8.o("CacheKeyFactory", "Exception when create cacheKey with message " + r62.getMessage() + ' ', null);
            }
            if (!Result.m105isFailureimpl(obj2)) {
                lu2 = obj2;
            }
            return (lu2) lu2;
        } else if (sxi instanceof dmh) {
            return new cwb((dmh) sxi, sy4);
        } else {
            if (sxi instanceof s7n) {
                return new b7n((s7n) sxi, sy4);
            }
            if (sxi instanceof x8m) {
                return new h7m((x8m) sxi);
            }
            kg8.o("CacheKeyFactory", "Not support the resource key.", null);
            return null;
        }
    }

    @JvmStatic
    public static final cwb b(fue fue, long j, String str, sy4 sy4) {
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        Intrinsics.checkNotNullParameter(sy4, "cropParams");
        return new cwb(fue, j, str, sy4);
    }

    public static cwb c(fue fue, long j, String str, sy4 sy4, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        if ((i & 4) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            sy4 = tjd.f10378a;
        }
        return b(fue, j, str, sy4);
    }

    @JvmStatic
    public static final mik d(String str) {
        Intrinsics.checkNotNullParameter(str, "fileId");
        return new mik(str);
    }

    @JvmStatic
    public static final cwb e(long j, long j2, int i, String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        return new cwb(str, j, j2, i);
    }
}
