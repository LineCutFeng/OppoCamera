package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DbAnnotationParser.kt */
/* loaded from: classes6.dex */
public final class z65 implements g8a {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<Class<?>, h75> f12859a = new HashMap<>();
    public final HashMap<Class<?>, Map<String, a75>> b = new HashMap<>();

    public static Object c(Class cls, String str) {
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        if (cls == null || str == null) {
            return null;
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || StringsKt.isBlank(str)) {
            return null;
        }
        Class cls2 = Integer.TYPE;
        if (Intrinsics.areEqual(cls2, cls) || Intrinsics.areEqual(cls2, cls)) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt(str)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj)) {
                return null;
            }
            return obj;
        }
        Class cls3 = Long.TYPE;
        if (Intrinsics.areEqual(cls3, cls) || Intrinsics.areEqual(cls3, cls)) {
            try {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(Long.valueOf(Long.parseLong(str)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m105isFailureimpl(obj2)) {
                return null;
            }
            return obj2;
        } else if (Intrinsics.areEqual(Double.TYPE, cls) || Intrinsics.areEqual(Double.TYPE, cls)) {
            try {
                Result.Companion companion5 = Result.Companion;
                obj3 = Result.m99constructorimpl(Double.valueOf(Double.parseDouble(str)));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                obj3 = Result.m99constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m105isFailureimpl(obj3)) {
                return null;
            }
            return obj3;
        } else {
            Class cls4 = Float.TYPE;
            if (Intrinsics.areEqual(cls4, cls) || Intrinsics.areEqual(cls4, cls)) {
                try {
                    Result.Companion companion7 = Result.Companion;
                    obj4 = Result.m99constructorimpl(Float.valueOf(Float.parseFloat(str)));
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.Companion;
                    obj4 = Result.m99constructorimpl(ResultKt.createFailure(th4));
                }
                if (Result.m105isFailureimpl(obj4)) {
                    return null;
                }
                return obj4;
            }
            Class cls5 = Boolean.TYPE;
            if (!Intrinsics.areEqual(cls5, cls) && !Intrinsics.areEqual(cls5, cls)) {
                return str;
            }
            try {
                Result.Companion companion9 = Result.Companion;
                obj5 = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt(str)));
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.Companion;
                obj5 = Result.m99constructorimpl(ResultKt.createFailure(th5));
            }
            if (Result.m105isFailureimpl(obj5)) {
                return null;
            }
            return obj5;
        }
    }

    public static String d(Class cls) {
        if (cls == null) {
            return null;
        }
        Class cls2 = Integer.TYPE;
        if (!Intrinsics.areEqual(cls2, cls) && !Intrinsics.areEqual(cls2, cls)) {
            Class cls3 = Long.TYPE;
            if (!Intrinsics.areEqual(cls3, cls) && !Intrinsics.areEqual(cls3, cls)) {
                if (Intrinsics.areEqual(Double.TYPE, cls) || Intrinsics.areEqual(Double.TYPE, cls)) {
                    return "real";
                }
                Class cls4 = Float.TYPE;
                if (Intrinsics.areEqual(cls4, cls) || Intrinsics.areEqual(cls4, cls)) {
                    return "real";
                }
                if (Intrinsics.areEqual(String.class, cls)) {
                    return "text";
                }
                Class cls5 = Boolean.TYPE;
                if (Intrinsics.areEqual(cls5, cls) || Intrinsics.areEqual(cls5, cls)) {
                    return TypedValues.Custom.S_INT;
                }
                if (Intrinsics.areEqual(byte[].class, cls)) {
                    return "blob";
                }
                if (Intrinsics.areEqual(List.class, cls)) {
                    return "text";
                }
                return null;
            }
        }
        return TypedValues.Custom.S_INT;
    }

    @Override // com.oplus.aiunit.vision.g8a
    public final Map<String, a75> a(Class<?> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        return this.b.get(cls);
    }

    @Override // com.oplus.aiunit.vision.g8a
    public final String b(Class<?> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        h75 h75 = this.f12859a.get(cls);
        if (h75 == null) {
            return null;
        }
        Intrinsics.checkExpressionValueIsNotNull(h75, "mDbTableMap[clazz] ?: return null");
        return h75.b;
    }

    public final String e(Class<?> cls) {
        h75 h75;
        Map<String, a75> map;
        if (!(cls == null || (h75 = this.f12859a.get(cls)) == null)) {
            Intrinsics.checkExpressionValueIsNotNull(h75, "mDbTableMap[dbClass] ?: return null");
            String str = h75.b;
            if (!TextUtils.isEmpty(str) && (map = this.b.get(cls)) != null) {
                Intrinsics.checkExpressionValueIsNotNull(map, "mDbColumnMap[dbClass] ?: return null");
                StringBuilder sb = new StringBuilder("create table ");
                sb.append(str);
                sb.append(" ( _id integer primary key autoincrement, ");
                Set<Map.Entry<String, a75>> entrySet = map.entrySet();
                int size = entrySet.size();
                int i = 0;
                for (Map.Entry<String, a75> entry : entrySet) {
                    i++;
                    a75 value = entry.getValue();
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        String str2 = value.b;
                        String d = d(value.c);
                        Object c = c(value.c, value.e);
                        sb.append(str2);
                        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                        sb.append(d);
                        if (value.d) {
                            sb.append(" not null unique");
                        }
                        if (c != null) {
                            sb.append(" default ");
                            sb.append(c);
                        }
                        if (i == size) {
                            sb.append(")");
                        } else {
                            sb.append(", ");
                        }
                    }
                }
                return sb.toString();
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0114 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x010d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(java.lang.Class<?>[] r19) {
        /*
        // Method dump skipped, instructions count: 283
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z65.f(java.lang.Class[]):void");
    }
}
