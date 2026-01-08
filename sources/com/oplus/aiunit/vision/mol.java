package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.a51;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SynergyTouchHelper.kt */
/* loaded from: classes9.dex */
public final class mol {

    /* renamed from: a  reason: collision with root package name */
    public static final mol f7264a = new mol();
    public static final a b = new a();
    public static boolean c;

    /* compiled from: SynergyTouchHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends dn9 {
        public a() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            mol.f7264a.getClass();
            mol.c = mol.a();
            k3c.a(new StringBuilder("onChange : "), mol.c, "SynergyTouchHelper", null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0063  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a() {
        /*
            r0 = 0
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0044
            android.content.Context r2 = com.oplus.aiunit.vision.zt4.f13129a     // Catch: all -> 0x0044
            if (r2 == 0) goto L_0x0009
            goto L_0x000f
        L_0x0009:
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)     // Catch: all -> 0x0044
            r2 = r1
        L_0x000f:
            android.content.ContentResolver r2 = r2.getContentResolver()     // Catch: all -> 0x0044
            java.lang.String r3 = "pad_connect_state"
            com.oplus.aiunit.vision.a51$c r4 = com.oplus.aiunit.vision.a51.e.b     // Catch: all -> 0x0044
            java.lang.String r2 = r4.a(r2, r3)     // Catch: all -> 0x0044
            if (r2 == 0) goto L_0x003a
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: NumberFormatException -> 0x0022, all -> 0x0044
            goto L_0x003b
        L_0x0022:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x0044
            java.lang.String r4 = "Secure getInt has Exception: "
            r3.<init>(r4)     // Catch: all -> 0x0044
            java.lang.String r2 = r2.getMessage()     // Catch: all -> 0x0044
            r3.append(r2)     // Catch: all -> 0x0044
            java.lang.String r2 = r3.toString()     // Catch: all -> 0x0044
            java.lang.String r3 = "AppSettings"
            android.util.Log.e(r3, r2)     // Catch: all -> 0x0044
        L_0x003a:
            r2 = r0
        L_0x003b:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: all -> 0x0044
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x0044
            goto L_0x004f
        L_0x0044:
            r2 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x004f:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r2)
            if (r3 == 0) goto L_0x005c
            java.lang.String r4 = "SynergyTouchHelper"
            java.lang.String r5 = "isTabletSynergyEnable, e:"
            com.oplus.aiunit.vision.kg8.o(r4, r5, r3)
        L_0x005c:
            boolean r3 = kotlin.Result.m105isFailureimpl(r2)
            if (r3 == 0) goto L_0x0063
            goto L_0x0064
        L_0x0063:
            r1 = r2
        L_0x0064:
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 != 0) goto L_0x0069
            goto L_0x0071
        L_0x0069:
            int r1 = r1.intValue()
            r2 = 1
            if (r1 != r2) goto L_0x0071
            r0 = r2
        L_0x0071:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mol.a():boolean");
    }

    public static void b() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Uri withAppendedPath = Uri.withAppendedPath(a51.e.f1789a, "pad_connect_state");
            Intrinsics.checkNotNullExpressionValue(withAppendedPath, "getUriFor(...)");
            et4.a(context, withAppendedPath, true, b);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.o("SynergyTouchHelper", "registerTabletConnectStateObserver e: ", r0);
        }
    }
}
