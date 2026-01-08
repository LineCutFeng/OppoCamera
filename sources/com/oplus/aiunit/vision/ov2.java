package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.CacheType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheStrategy.kt */
/* loaded from: classes9.dex */
public final class ov2 {

    /* compiled from: CacheStrategy.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8234a;

        static {
            int[] iArr = new int[CacheType.values().length];
            try {
                iArr[CacheType.RAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CacheType.DISK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CacheType.GPU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8234a = iArr;
        }
    }

    public static boolean a(cu2 cu2, o7a o7a) {
        Intrinsics.checkNotNullParameter(cu2, "cacheConfig");
        Intrinsics.checkNotNullParameter(o7a, "cache");
        int i = a.f8234a[o7a.a().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (o7a.e() >= cu2.e || o7a.d() >= cu2.d) {
                return true;
            }
        } else if (o7a.e() >= cu2.b || o7a.d() >= cu2.f2988a) {
            return true;
        }
        return false;
    }

    public static boolean b(cu2 cu2, o7a o7a, long j) {
        Intrinsics.checkNotNullParameter(cu2, "cacheConfig");
        Intrinsics.checkNotNullParameter(o7a, "cache");
        int i = a.f8234a[o7a.a().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (System.currentTimeMillis() - j > cu2.f) {
                return true;
            }
        } else if (System.currentTimeMillis() - j > cu2.c) {
            return true;
        }
        return false;
    }
}
