package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.caching.module.FileResultCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheFileOperator.kt */
/* loaded from: classes9.dex */
public final class dw7<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T f3446a;
    public final FileResultCode b;
    public final String c;
    public final Throwable d;

    public dw7() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dw7)) {
            return false;
        }
        dw7 dw7 = (dw7) obj;
        if (Intrinsics.areEqual(this.f3446a, dw7.f3446a) && this.b == dw7.b && Intrinsics.areEqual(this.c, dw7.c) && Intrinsics.areEqual(this.d, dw7.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        T t = this.f3446a;
        if (t == null) {
            i = 0;
        } else {
            i = t.hashCode();
        }
        int hashCode = (this.b.hashCode() + (i * 31)) * 31;
        String str = this.c;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int i4 = (hashCode + i2) * 31;
        Throwable th = this.d;
        if (th != null) {
            i3 = th.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        return "FileResult(data=" + this.f3446a + ", code=" + this.b + ", msg=" + this.c + ", throwable=" + this.d + ')';
    }

    public dw7(Object obj, FileResultCode fileResultCode, Throwable th, int i) {
        obj = (i & 1) != 0 ? (T) null : obj;
        fileResultCode = (i & 2) != 0 ? FileResultCode.OK : fileResultCode;
        th = (i & 8) != 0 ? null : th;
        Intrinsics.checkNotNullParameter(fileResultCode, "code");
        this.f3446a = (T) obj;
        this.b = fileResultCode;
        this.c = null;
        this.d = th;
    }
}
