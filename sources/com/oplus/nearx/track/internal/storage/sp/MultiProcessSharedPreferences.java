package com.oplus.nearx.track.internal.storage.sp;

import android.content.ContentValues;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.oplus.aiunit.vision.i0c;
import com.oplus.aiunit.vision.scd;
import com.oplus.aiunit.vision.tmm;
import com.oplus.aiunit.vision.vm2;
import com.oplus.aiunit.vision.ydo;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;

/* compiled from: MultiProcessSharedPreferences.kt */
/* loaded from: classes11.dex */
public final class MultiProcessSharedPreferences implements SharedPreferences {
    public static String h;
    public static Uri i;

    /* renamed from: a  reason: collision with root package name */
    public final Context f15942a;
    public final String b;
    public final int c = 0;
    public final Lazy d = LazyKt.lazy(scd.INSTANCE);
    public MultiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1 e;
    public static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MultiProcessSharedPreferences.class), "mListeners", "getMListeners()Ljava/util/WeakHashMap;"))};
    public static final a j = new a();
    public static final Object g = new Object();

    /* compiled from: MultiProcessSharedPreferences.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    /* compiled from: MultiProcessSharedPreferences.kt */
    /* loaded from: classes11.dex */
    public final class b implements SharedPreferences.Editor {

        /* renamed from: a  reason: collision with root package name */
        public final HashMap f15944a = new HashMap();
        public boolean b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        public final boolean a(String str) {
            i0c.b(tmm.f10424a, "MultiProcessSP", "setValue pathSegment=".concat(str), null, 12);
            MultiProcessSharedPreferences multiProcessSharedPreferences = MultiProcessSharedPreferences.this;
            boolean z = false;
            if (multiProcessSharedPreferences.a(multiProcessSharedPreferences.f15942a)) {
                String[] strArr = {String.valueOf(MultiProcessSharedPreferences.this.c), String.valueOf(this.b)};
                synchronized (this) {
                    MultiProcessSharedPreferences.j.getClass();
                    Uri withAppendedPath = Uri.withAppendedPath(Uri.withAppendedPath(MultiProcessSharedPreferences.i, MultiProcessSharedPreferences.this.b), str);
                    i0c.b(tmm.f10424a, "MultiProcessSP", "setValue uri=" + withAppendedPath.toString(), null, 12);
                    ContentValues contentValues = new ContentValues();
                    for (Map.Entry entry : this.f15944a.entrySet()) {
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            String str2 = (String) entry.getKey();
                            Object value2 = entry.getValue();
                            if (value2 != null) {
                                contentValues.put(str2, (String) value2);
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else if (value instanceof Integer) {
                            String str3 = (String) entry.getKey();
                            Object value3 = entry.getValue();
                            if (value3 != null) {
                                contentValues.put(str3, (Integer) value3);
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                            }
                        } else if (value instanceof Long) {
                            String str4 = (String) entry.getKey();
                            Object value4 = entry.getValue();
                            if (value4 != null) {
                                contentValues.put(str4, (Long) value4);
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                            }
                        } else if (value instanceof Float) {
                            String str5 = (String) entry.getKey();
                            Object value5 = entry.getValue();
                            if (value5 != null) {
                                contentValues.put(str5, (Float) value5);
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
                            }
                        } else if (value instanceof Boolean) {
                            String str6 = (String) entry.getKey();
                            Object value6 = entry.getValue();
                            if (value6 != null) {
                                contentValues.put(str6, (Boolean) value6);
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        } else if (value instanceof Object) {
                            contentValues.put((String) entry.getKey(), (Integer) null);
                        }
                    }
                    try {
                        if (MultiProcessSharedPreferences.this.f15942a.getContentResolver().update(withAppendedPath, contentValues, null, strArr) > 0) {
                            z = true;
                        }
                    } catch (IllegalArgumentException | RuntimeException unused) {
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            i0c i0c = tmm.f10424a;
            StringBuilder sb = new StringBuilder("setValue.mName = ");
            ydo.a(sb, MultiProcessSharedPreferences.this.b, ", pathSegment = ", str, ", mModified.size() = ");
            sb.append(this.f15944a.size());
            i0c.b(i0c, "MultiProcessSP", sb.toString(), null, 12);
            i0c.b(tmm.f10424a, "MultiProcessSP", vm2.b("setValue result=", z), null, 12);
            return z;
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            a("apply");
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            synchronized (this) {
                this.b = true;
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            return a("commit");
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            synchronized (this) {
                this.f15944a.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            synchronized (this) {
                this.f15944a.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            synchronized (this) {
                this.f15944a.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            synchronized (this) {
                this.f15944a.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String str, String str2) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            synchronized (this) {
                this.f15944a.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            synchronized (this) {
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String str) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            synchronized (this) {
                this.f15944a.put(str, new Object());
            }
            return this;
        }
    }

    public MultiProcessSharedPreferences(Context context, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(str, "name");
        this.f15942a = context;
        this.b = str;
    }

    public final boolean a(Context context) {
        String str;
        if (i == null) {
            synchronized (this) {
                if (i == null) {
                    StringBuilder sb = new StringBuilder();
                    if (context != null) {
                        str = context.getPackageName();
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append(".Track.MultiProcessSharedPreferencesProvider");
                    h = sb.toString();
                    i = Uri.parse(UriUtils.CONTENT_PREFIX + h);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        i0c.b(tmm.f10424a, "MultiProcessSP", "AUTHORITY:" + h, null, 12);
        i0c.b(tmm.f10424a, "MultiProcessSP", "AUTHORITY_URI:".concat(String.valueOf(i)), null, 12);
        if (i != null) {
            return true;
        }
        return false;
    }

    public final WeakHashMap<SharedPreferences.OnSharedPreferenceChangeListener, Object> b() {
        KProperty kProperty = f[0];
        return (WeakHashMap) this.d.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(java.lang.Object r13, java.lang.String r14, java.lang.String r15) {
        /*
            r12 = this;
            com.oplus.aiunit.vision.i0c r0 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.String r1 = "getValue pathSegment="
            java.lang.String r1 = r1.concat(r14)
            java.lang.String r2 = "MultiProcessSP"
            r3 = 0
            r4 = 12
            com.oplus.aiunit.vision.i0c.b(r0, r2, r1, r3, r4)
            android.content.Context r0 = r12.f15942a
            boolean r1 = r12.a(r0)
            java.lang.String r5 = r12.b
            if (r1 == 0) goto L_0x007b
            android.net.Uri r1 = com.oplus.nearx.track.internal.storage.sp.MultiProcessSharedPreferences.i
            android.net.Uri r1 = android.net.Uri.withAppendedPath(r1, r5)
            android.net.Uri r7 = android.net.Uri.withAppendedPath(r1, r14)
            com.oplus.aiunit.vision.i0c r1 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "getValue uri="
            r6.<init>(r8)
            java.lang.String r8 = r7.toString()
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.i0c.b(r1, r2, r6, r3, r4)
            r8 = 0
            r1 = 3
            java.lang.String[] r10 = new java.lang.String[r1]
            int r12 = r12.c
            java.lang.String r12 = java.lang.String.valueOf(r12)
            r1 = 0
            r10[r1] = r12
            r12 = 1
            r10[r12] = r15
            if (r13 == 0) goto L_0x0052
            java.lang.String r12 = r13.toString()
            goto L_0x0053
        L_0x0052:
            r12 = r3
        L_0x0053:
            r1 = 2
            r10[r1] = r12
            android.content.ContentResolver r6 = r0.getContentResolver()     // Catch: SecurityException | RuntimeException -> 0x0061
            r9 = 0
            r11 = 0
            android.database.Cursor r12 = r6.query(r7, r8, r9, r10, r11)     // Catch: SecurityException | RuntimeException -> 0x0061
            goto L_0x0062
        L_0x0061:
            r12 = r3
        L_0x0062:
            if (r12 == 0) goto L_0x007b
            android.os.Bundle r0 = r12.getExtras()     // Catch: RuntimeException -> 0x0069
            goto L_0x006a
        L_0x0069:
            r0 = r3
        L_0x006a:
            if (r0 == 0) goto L_0x0076
            java.lang.String r1 = "value"
            java.lang.Object r1 = r0.get(r1)
            r0.clear()
            goto L_0x0077
        L_0x0076:
            r1 = r3
        L_0x0077:
            r12.close()
            goto L_0x007c
        L_0x007b:
            r1 = r3
        L_0x007c:
            com.oplus.aiunit.vision.i0c r12 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.String r0 = "getValue.mName = "
            java.lang.String r6 = ", pathSegment = "
            java.lang.String r7 = ", key = "
            java.lang.StringBuilder r14 = com.oplus.aiunit.vision.xdo.a(r0, r5, r6, r14, r7)
            r14.append(r15)
            java.lang.String r15 = ", defValue = "
            r14.append(r15)
            r14.append(r13)
            java.lang.String r14 = r14.toString()
            com.oplus.aiunit.vision.i0c.b(r12, r2, r14, r3, r4)
            if (r1 == 0) goto L_0x009d
            r13 = r1
        L_0x009d:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.nearx.track.internal.storage.sp.MultiProcessSharedPreferences.c(java.lang.Object, java.lang.String, java.lang.String):java.lang.Object");
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Object c = c(Boolean.FALSE, "contains", str);
        if (c != null) {
            return ((Boolean) c).booleanValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new b();
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        Object c = c(null, "getAll", null);
        if (c != null) {
            Map<String, ?> asMutableMap = TypeIntrinsics.asMutableMap(c);
            if (asMutableMap != null) {
                return asMutableMap;
            }
            return new HashMap();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, *>");
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Object c = c(Boolean.valueOf(z), CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN, str);
        if (c != null) {
            return ((Boolean) c).booleanValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Object c = c(Float.valueOf(f2), "getFloat", str);
        if (c != null) {
            return ((Float) c).floatValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Object c = c(Integer.valueOf(i2), CloudAcrossProcDataProvider.METHOD_GET_INT, str);
        if (c != null) {
            return ((Integer) c).intValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Object c = c(Long.valueOf(j2), CloudAcrossProcDataProvider.METHOD_GET_LONG, str);
        if (c != null) {
            return ((Long) c).longValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object c = c(str2, CloudAcrossProcDataProvider.METHOD_GET_STRING, str);
        if (!(c instanceof String)) {
            c = null;
        }
        return (String) c;
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        return null;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        Intrinsics.checkParameterIsNotNull(onSharedPreferenceChangeListener, "listener");
        synchronized (this) {
            Object c = c(Boolean.FALSE, "registerOnSharedPreferenceChangeListener", null);
            if (c != null) {
                if (((Boolean) c).booleanValue()) {
                    b().put(onSharedPreferenceChangeListener, g);
                    if (this.e == null) {
                        MultiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1 multiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1 = new MultiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1(this);
                        this.e = multiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1;
                        Context context = this.f15942a;
                        String str = this.b;
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String format = String.format("%1$s_%2$s", Arrays.copyOf(new Object[]{MultiProcessSharedPreferences.class.getName(), str}, 2));
                        Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(format, *args)");
                        context.registerReceiver(multiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1, new IntentFilter(format));
                    }
                }
                Unit unit = Unit.INSTANCE;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
        }
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        MultiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1 multiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1;
        Intrinsics.checkParameterIsNotNull(onSharedPreferenceChangeListener, "listener");
        synchronized (this) {
            c(Boolean.FALSE, "unregisterOnSharedPreferenceChangeListener", null);
            b().remove(onSharedPreferenceChangeListener);
            if (b().isEmpty() && (multiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1 = this.e) != null) {
                this.f15942a.unregisterReceiver(multiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1);
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
