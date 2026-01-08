package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import androidx.graphics.surface.SurfaceControlCompat;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SurfaceControlExt.kt */
/* loaded from: classes10.dex */
public final class gkl {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<SurfaceControlCompat.Transaction, SurfaceControl.Transaction> f4620a = Collections.synchronizedMap(new WeakHashMap());
    public static final Map<SurfaceControlCompat, SurfaceControl> b = Collections.synchronizedMap(new WeakHashMap());

    public static final SurfaceControl a(SurfaceControlCompat surfaceControlCompat) {
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "<this>");
        Map<SurfaceControlCompat, SurfaceControl> map = b;
        SurfaceControl surfaceControl = map.get(surfaceControlCompat);
        if (surfaceControl != null) {
            return surfaceControl;
        }
        Field declaredField = surfaceControlCompat.getClass().getDeclaredField("scImpl");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(surfaceControlCompat);
        Field declaredField2 = obj.getClass().getDeclaredField("surfaceControl");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(obj);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.view.SurfaceControl");
        SurfaceControl surfaceControl2 = (SurfaceControl) obj2;
        Intrinsics.checkNotNullExpressionValue(map, "cacheSurfaceControl");
        map.put(surfaceControlCompat, surfaceControl2);
        return surfaceControl2;
    }

    public static final SurfaceControl.Transaction b(SurfaceControlCompat.Transaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "<this>");
        Map<SurfaceControlCompat.Transaction, SurfaceControl.Transaction> map = f4620a;
        SurfaceControl.Transaction transaction2 = map.get(transaction);
        if (transaction2 != null) {
            return transaction2;
        }
        Field declaredField = transaction.getClass().getDeclaredField("mImpl");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(transaction);
        Field declaredField2 = obj.getClass().getDeclaredField("mTransaction");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(obj);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.view.SurfaceControl.Transaction");
        SurfaceControl.Transaction transaction3 = (SurfaceControl.Transaction) obj2;
        Intrinsics.checkNotNullExpressionValue(map, "cacheTransaction");
        map.put(transaction, transaction3);
        return transaction3;
    }
}
