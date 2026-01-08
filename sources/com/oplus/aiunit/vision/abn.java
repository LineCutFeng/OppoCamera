package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: Version.kt */
/* loaded from: classes9.dex */
public final class abn implements Comparable<abn> {

    /* renamed from: a  reason: collision with root package name */
    public final int f1856a;
    public final int b;

    /* compiled from: Version.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static abn a(String str) {
            Object obj;
            Object obj2;
            Intrinsics.checkNotNullParameter(str, "inputString");
            List list = StringsKt__StringsKt.split$default(str, new String[]{"."}, false, 0, 6, (Object) null);
            int i = 0;
            if (list.size() >= 2) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt((String) list.get(0))));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r1 = Result.m102exceptionOrNullimpl(obj);
                if (r1 != null) {
                    kg8.l("Version", 3, "parseFromString first not number: ", r1);
                }
                boolean r12 = Result.m105isFailureimpl(obj);
                Object obj3 = obj;
                if (r12) {
                    obj3 = 0;
                }
                int intValue = ((Number) obj3).intValue();
                try {
                    obj2 = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt((String) list.get(1))));
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable r13 = Result.m102exceptionOrNullimpl(obj2);
                if (r13 != null) {
                    kg8.l("Version", 3, "parseFromString second not number: ", r13);
                }
                if (!Result.m105isFailureimpl(obj2)) {
                    i = obj2;
                }
                return new abn(intValue, ((Number) i).intValue());
            }
            kg8.b("Version", 3, "parseFromString not number: ".concat(str));
            return new abn(0, 0);
        }

        public static abn b(String str) {
            String str2;
            Object obj;
            Object obj2;
            Intrinsics.checkNotNullParameter(str, "inputString");
            int i = 0;
            if (StringsKt__StringsJVMKt.startsWith$default(str, "[", false, 2, null)) {
                str2 = str.substring(1);
                Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
            } else {
                str2 = str;
            }
            int length = str2.length();
            if (StringsKt__StringsJVMKt.endsWith$default(str, "]", false, 2, null)) {
                str2 = str2.substring(1, length - 1);
                Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
            }
            List list = StringsKt__StringsKt.split$default(str2, new String[]{"_"}, false, 0, 6, (Object) null);
            if (list.size() >= 2) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt((String) list.get(0))));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kg8.l("Version", 3, "parseFromString first not number: ", r0);
                }
                boolean r02 = Result.m105isFailureimpl(obj);
                Object obj3 = obj;
                if (r02) {
                    obj3 = 0;
                }
                int intValue = ((Number) obj3).intValue();
                try {
                    obj2 = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt((String) list.get(1))));
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable r2 = Result.m102exceptionOrNullimpl(obj2);
                if (r2 != null) {
                    kg8.l("Version", 3, "parseFromString second not number: ", r2);
                }
                if (!Result.m105isFailureimpl(obj2)) {
                    i = obj2;
                }
                return new abn(intValue, ((Number) i).intValue());
            }
            kg8.b("Version", 3, "parseFromString not number: " + str);
            return new abn(0, 0);
        }
    }

    public abn(int i, int i2) {
        this.f1856a = i;
        this.b = i2;
    }

    /* renamed from: a */
    public final int compareTo(abn abn) {
        Intrinsics.checkNotNullParameter(abn, "other");
        int i = abn.f1856a;
        int i2 = this.f1856a;
        if (i2 != i) {
            return i2 - i;
        }
        int i3 = this.b;
        int i4 = abn.b;
        if (i3 != i4) {
            return i3 - i4;
        }
        return 0;
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        abn abn;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof abn) && this.f1856a == (abn = (abn) obj).f1856a && this.b == abn.b) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f1856a) * 31);
    }

    @Override // java.lang.Object
    public final String toString() {
        StringBuilder sb = new StringBuilder("Version(date=");
        sb.append(this.f1856a);
        sb.append(", times=");
        return kj1.a(sb, this.b, ')');
    }
}
