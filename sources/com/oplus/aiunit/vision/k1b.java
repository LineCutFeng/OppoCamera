package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: InitMeta.kt */
@SourceDebugExtension({"SMAP\nInitMeta.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitMeta.kt\ncom/oplus/gallery/router_lib/meta/InitMeta\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n26#2:65\n1#3:66\n*S KotlinDebug\n*F\n+ 1 InitMeta.kt\ncom/oplus/gallery/router_lib/meta/InitMeta\n*L\n26#1:65\n*E\n"})
/* loaded from: classes10.dex */
public final class k1b {

    /* renamed from: a  reason: collision with root package name */
    public final String f6123a;
    public final int b;
    public final String[] c;

    public k1b() {
        this(null, new String[0], 0);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(k1b.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.router_lib.meta.InitMeta");
        k1b k1b = (k1b) obj;
        if (Intrinsics.areEqual(this.f6123a, k1b.f6123a) && this.b == k1b.b && Arrays.equals(this.c, k1b.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f6123a;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return (((i * 31) + this.b) * 31) + Arrays.hashCode(this.c);
    }

    public final String toString() {
        return q15.a(new StringBuilder("InitMeta(clazz="), this.f6123a, ')');
    }

    public k1b(String str, String[] strArr, int i) {
        Intrinsics.checkNotNullParameter(strArr, "processes");
        this.f6123a = str;
        this.b = i;
        this.c = strArr;
    }
}
