package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DiskCache.kt */
@SourceDebugExtension({"SMAP\nDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskCache.kt\ncom/oplus/gallery/foundation/cache/DiskCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
/* loaded from: classes9.dex */
public final class qk5 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9031a;
    public final a b;
    public fl5 c;

    /* compiled from: DiskCache.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f9032a = "eliminate_segment_mask_cache";
        public final int b = 1;
        public final long c = 52428800;
        public final int d = 1;

        public a() {
            Intrinsics.checkNotNullParameter("eliminate_segment_mask_cache", "name");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f9032a, aVar.f9032a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + u8b.a(this.c, l65.a(this.b, this.f9032a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CacheConfig(name=");
            sb.append(this.f9032a);
            sb.append(", version=");
            sb.append(this.b);
            sb.append(", maxSize=");
            sb.append(this.c);
            sb.append(", valueCount=");
            return kj1.a(sb, this.d, ')');
        }
    }

    public qk5(Application application, a aVar) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(aVar, "cacheConfig");
        this.f9031a = application;
        this.b = aVar;
    }

    public final void a(Context context) {
        Object obj;
        Unit unit;
        boolean z;
        fl5 fl5 = this.c;
        boolean z2 = false;
        if (fl5 != null) {
            if (fl5.i == null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                z2 = true;
            }
        }
        if (!z2) {
            a aVar = this.b;
            s6o.b();
            try {
                Result.Companion companion = Result.Companion;
                File cacheDir = context.getCacheDir();
                if (cacheDir != null) {
                    Intrinsics.checkNotNull(cacheDir);
                    tt7 tt7 = new tt7(cacheDir);
                    this.c = fl5.X(new tt7(tt7.f() + tt7.c + aVar.f9032a), aVar.b, aVar.d, aVar.c, false);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.l("ByteArrayDiskCache", 3, "openCache, cacheDir is null", null);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r11 = Result.m102exceptionOrNullimpl(obj);
            if (r11 != null) {
                v83.f("openCache, fail, ", r11, "ByteArrayDiskCache", 3, null);
            }
        }
    }
}
