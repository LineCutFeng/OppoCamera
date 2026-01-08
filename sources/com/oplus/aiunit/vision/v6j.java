package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RouterMeta.kt */
@SourceDebugExtension({"SMAP\nRouterMeta.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouterMeta.kt\ncom/oplus/gallery/router_lib/meta/RouterMeta\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
/* loaded from: classes10.dex */
public final class v6j {

    /* renamed from: a  reason: collision with root package name */
    public final String f11113a;
    public final String b;

    public v6j(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.f11113a = str;
        this.b = str2;
    }

    public final Class<?> a() {
        Object obj;
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            Result.Companion companion = Result.Companion;
            String str = this.b;
            if (str != null) {
                cls = Class.forName(str);
            } else {
                cls = null;
            }
            obj = Result.m99constructorimpl(cls);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.l("RouterMeta", 3, "getClass: ", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            cls2 = obj;
        }
        return cls2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v6j)) {
            return false;
        }
        v6j v6j = (v6j) obj;
        if (Intrinsics.areEqual(this.f11113a, v6j.f11113a) && Intrinsics.areEqual(this.b, v6j.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f11113a.hashCode() * 31;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return q15.a(new StringBuilder("RouterMeta(clazz="), this.b, ')');
    }
}
