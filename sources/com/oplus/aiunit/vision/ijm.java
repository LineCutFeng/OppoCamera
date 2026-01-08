package com.oplus.aiunit.vision;

import android.graphics.Color;
import com.oplusos.vfxsdk.doodleengine.Paint;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Toolkit.kt */
/* loaded from: classes4.dex */
public final class ijm {

    /* renamed from: a  reason: collision with root package name */
    public static Function1<? super Integer, Unit> f5527a;

    public static final int a(int i, int i2) {
        return Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i));
    }

    public static final int b(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        return Color.argb(paint.getMAlpha(), paint.getMRed(), paint.getMGreen(), paint.getMBlue());
    }

    public static final int c(int i) {
        return Color.rgb(Color.red(i), Color.green(i), Color.blue(i));
    }

    public static final int d(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        return Color.rgb(paint.getMRed(), paint.getMGreen(), paint.getMBlue());
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006c  */
    @android.annotation.SuppressLint({"DiscouragedApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void e(int r7, android.content.Context r8) {
        /*
            java.lang.String r0 = "android"
            java.lang.String r1 = "PAINT:Toolkit"
            java.lang.String r2 = "openNewNoteWhenOnStart: isScreenOn{"
            java.lang.String r3 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
            kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r3 = com.oplus.aiunit.vision.ijm.f5527a
            if (r3 == 0) goto L_0x0017
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r3.invoke(r7)
            return
        L_0x0017:
            r3 = 0
            java.lang.String r4 = "power"
            java.lang.Object r4 = r8.getSystemService(r4)     // Catch: Exception -> 0x005c
            java.lang.String r5 = "null cannot be cast to non-null type android.os.PowerManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)     // Catch: Exception -> 0x005c
            android.os.PowerManager r4 = (android.os.PowerManager) r4     // Catch: Exception -> 0x005c
            boolean r4 = r4.isInteractive()     // Catch: Exception -> 0x005c
            java.lang.String r5 = "keyguard"
            java.lang.Object r5 = r8.getSystemService(r5)     // Catch: Exception -> 0x005c
            java.lang.String r6 = "null cannot be cast to non-null type android.app.KeyguardManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)     // Catch: Exception -> 0x005c
            android.app.KeyguardManager r5 = (android.app.KeyguardManager) r5     // Catch: Exception -> 0x005c
            boolean r5 = r5.isKeyguardLocked()     // Catch: Exception -> 0x005c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Exception -> 0x005c
            r6.<init>(r2)     // Catch: Exception -> 0x005c
            r6.append(r4)     // Catch: Exception -> 0x005c
            java.lang.String r2 = "} isDark{"
            r6.append(r2)     // Catch: Exception -> 0x005c
            r6.append(r5)     // Catch: Exception -> 0x005c
            r2 = 125(0x7d, float:1.75E-43)
            r6.append(r2)     // Catch: Exception -> 0x005c
            java.lang.String r2 = r6.toString()     // Catch: Exception -> 0x005c
            android.util.Log.d(r1, r2)     // Catch: Exception -> 0x005c
            if (r4 == 0) goto L_0x0061
            if (r5 != 0) goto L_0x0061
            r1 = 1
            goto L_0x0062
        L_0x005c:
            java.lang.String r2 = "Get KeyguardManager failed"
            android.util.Log.e(r1, r2)
        L_0x0061:
            r1 = r3
        L_0x0062:
            if (r1 == 0) goto L_0x006c
            android.widget.Toast r7 = android.widget.Toast.makeText(r8, r7, r3)
            r7.show()
            goto L_0x00d2
        L_0x006c:
            android.widget.Toast r1 = new android.widget.Toast
            android.content.Context r2 = r8.getApplicationContext()
            r1.<init>(r2)
            android.content.res.Resources r2 = r8.getResources()     // Catch: Exception -> 0x00cc
            java.lang.String r4 = "transient_notification"
            java.lang.String r5 = "layout"
            int r2 = r2.getIdentifier(r4, r5, r0)     // Catch: Exception -> 0x00cc
            android.content.res.Resources r4 = r8.getResources()     // Catch: Exception -> 0x00cc
            java.lang.String r5 = "message"
            java.lang.String r6 = "id"
            int r0 = r4.getIdentifier(r5, r6, r0)     // Catch: Exception -> 0x00cc
            if (r2 <= 0) goto L_0x00af
            if (r0 <= 0) goto L_0x00af
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r8)     // Catch: Exception -> 0x00cc
            r5 = 0
            android.view.View r2 = r4.inflate(r2, r5)     // Catch: Exception -> 0x00cc
            java.lang.String r4 = "from(ctx).inflate(viewResId, null)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)     // Catch: Exception -> 0x00cc
            android.view.View r0 = r2.findViewById(r0)     // Catch: Exception -> 0x00cc
            android.widget.TextView r0 = (android.widget.TextView) r0     // Catch: Exception -> 0x00cc
            java.lang.String r7 = r8.getString(r7)     // Catch: Exception -> 0x00cc
            r0.setText(r7)     // Catch: Exception -> 0x00cc
            r1.setView(r2)     // Catch: Exception -> 0x00cc
        L_0x00af:
            int r7 = com.oplus.aiunit.vision.kbn.f6254a     // Catch: Exception -> 0x00cc
            com.oplus.utils.reflect.RefMethod r7 = com.oplus.aiunit.vision.him.a()     // Catch: Exception -> 0x00cc
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch: Exception -> 0x00cc
            java.lang.Object r7 = r7.call(r1, r8)     // Catch: Exception -> 0x00cc
            android.view.WindowManager$LayoutParams r7 = (android.view.WindowManager.LayoutParams) r7     // Catch: Exception -> 0x00cc
            java.lang.String r8 = "getWindowParams(toast)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)     // Catch: Exception -> 0x00cc
            int r8 = r7.flags     // Catch: Exception -> 0x00cc
            r0 = 524288(0x80000, float:7.34684E-40)
            r8 = r8 | r0
            r0 = 2097152(0x200000, float:2.938736E-39)
            r8 = r8 | r0
            r7.flags = r8     // Catch: Exception -> 0x00cc
        L_0x00cc:
            r1.setDuration(r3)
            r1.show()
        L_0x00d2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ijm.e(int, android.content.Context):void");
    }
}
