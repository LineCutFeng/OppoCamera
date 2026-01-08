package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppDataPermissionUtils.kt */
/* loaded from: classes9.dex */
public final class n21 {

    /* renamed from: a  reason: collision with root package name */
    public static final n21 f7411a = new n21();
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AppDataPermissionUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getPackageName();
        }
    }

    /* compiled from: AppDataPermissionUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return n21.class.getName();
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:10:0x000e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(int r10, java.lang.String r11) {
        /*
            kotlin.Lazy r0 = com.oplus.aiunit.vision.n21.b
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            com.oplus.aiunit.vision.n21 r2 = com.oplus.aiunit.vision.n21.f7411a
            java.lang.String r3 = "relativePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            r3 = 0
            r4 = 3
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch: all -> 0x0059
            r6 = 0
            r5[r6] = r1     // Catch: all -> 0x0059
            r7 = 1
            r5[r7] = r1     // Catch: all -> 0x0059
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch: all -> 0x0059
            r8 = 2
            r5[r8] = r1     // Catch: all -> 0x0059
            java.lang.Class<?> r1 = com.oplus.aiunit.vision.o21.f7873a     // Catch: all -> 0x0059
            if (r1 == 0) goto L_0x004a
            java.lang.String r9 = "fixupAppData"
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r4)     // Catch: all -> 0x0059
            java.lang.Class[] r5 = (java.lang.Class[]) r5     // Catch: all -> 0x0059
            java.lang.reflect.Method r5 = r1.getMethod(r9, r5)     // Catch: all -> 0x0059
            java.lang.Object r1 = r1.newInstance()     // Catch: all -> 0x0059
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: all -> 0x0059
            r2.getClass()     // Catch: all -> 0x0059
            kotlin.Lazy r9 = com.oplus.aiunit.vision.n21.c     // Catch: all -> 0x0059
            java.lang.Object r9 = r9.getValue()     // Catch: all -> 0x0059
            java.lang.String r9 = (java.lang.String) r9     // Catch: all -> 0x0059
            r4[r6] = r9     // Catch: all -> 0x0059
            r4[r7] = r11     // Catch: all -> 0x0059
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: all -> 0x0059
            r4[r8] = r10     // Catch: all -> 0x0059
            r5.invoke(r1, r4)     // Catch: all -> 0x0059
            goto L_0x0068
        L_0x004a:
            r2.getClass()     // Catch: all -> 0x0059
            java.lang.Object r10 = r0.getValue()     // Catch: all -> 0x0059
            java.lang.String r10 = (java.lang.String) r10     // Catch: all -> 0x0059
            java.lang.String r11 = "modifyDataPermission, OplusPackageManagerClass is null"
            com.oplus.aiunit.vision.kg8.o(r10, r11, r3)     // Catch: all -> 0x0059
            goto L_0x0068
        L_0x0059:
            r10 = move-exception
            r2.getClass()
            java.lang.Object r11 = r0.getValue()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r0 = "modifyDataPermission exception : "
            com.oplus.aiunit.vision.jq.a(r0, r10, r11, r3)
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n21.a(int, java.lang.String):void");
    }
}
