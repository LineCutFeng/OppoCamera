package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CameraResourceManager.kt */
/* loaded from: classes10.dex */
public final class wx2 {
    public static final List<Integer> b = CollectionsKt.listOf((Object[]) new Integer[]{30, 30, 30, 30, 0, 30, 0, 0, 0, 0, 0, 30, 30});

    /* renamed from: a  reason: collision with root package name */
    public final Context f11893a;

    public wx2(Context context) {
        Object obj;
        Context context2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("com.oplus.camera", "packageName");
        Context context3 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (context != null) {
                context2 = context.createPackageContext("com.oplus.camera", 2);
            } else {
                context2 = null;
            }
            obj = Result.m99constructorimpl(context2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.o("ResourceExt", "getResourceContextSafe: ", r1);
        }
        this.f11893a = !Result.m105isFailureimpl(obj) ? obj : context3;
    }

    public static int e(int i, boolean z) {
        boolean z2;
        if (!z) {
            return 0;
        }
        List<Integer> list = b;
        if (i < 0 || i >= list.size()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return list.get(i).intValue();
        }
        return 0;
    }

    public final Integer a(String str) {
        Resources resources;
        int i;
        Intrinsics.checkNotNullParameter(str, "defaultValueName");
        Context context = this.f11893a;
        if (context != null) {
            try {
                resources = context.getResources();
            } catch (PackageManager.NameNotFoundException e) {
                kg8.o("CameraResourceManager", "getFaceBeautyIcon, e: " + e.getMessage(), null);
                return null;
            }
        } else {
            resources = null;
        }
        if (resources != null) {
            i = resources.getIdentifier(str, TypedValues.Custom.S_INT, "com.oplus.camera");
        } else {
            i = 0;
        }
        if (i != 0) {
            return Integer.valueOf(qxi.g(i, context));
        }
        return null;
    }

    public final Drawable b(String str) {
        Resources resources;
        int i;
        Intrinsics.checkNotNullParameter(str, "imageName");
        Context context = this.f11893a;
        if (context != null) {
            try {
                resources = context.getResources();
            } catch (PackageManager.NameNotFoundException e) {
                kg8.o("CameraResourceManager", "getFaceBeautyIcon, e: " + e.getMessage(), null);
            }
        } else {
            resources = null;
        }
        if (resources != null) {
            i = resources.getIdentifier(str, "drawable", "com.oplus.camera");
        } else {
            i = 0;
        }
        if (i != 0) {
            Drawable f = qxi.f(i, context);
            if (f != null) {
                f.setTint(-1);
            }
            return f;
        }
        return null;
    }

    public final String c(String str) {
        Resources resources;
        int i;
        Intrinsics.checkNotNullParameter(str, "textName");
        Context context = this.f11893a;
        if (context != null) {
            try {
                resources = context.getResources();
            } catch (PackageManager.NameNotFoundException e) {
                kg8.o("CameraResourceManager", "getFaceBeautyString, e: " + e.getMessage(), null);
            }
        } else {
            resources = null;
        }
        if (resources != null) {
            i = resources.getIdentifier(str, "string", "com.oplus.camera");
        } else {
            i = 0;
        }
        if (i != 0) {
            return qxi.j(i, context);
        }
        return "";
    }

    public final String d(String str) {
        Resources resources;
        int i;
        Intrinsics.checkNotNullParameter(str, "hintTextIdName");
        Context context = this.f11893a;
        if (context != null) {
            try {
                resources = context.getResources();
            } catch (PackageManager.NameNotFoundException e) {
                kg8.o("CameraResourceManager", "getFaceBeautyString, e: " + e.getMessage(), null);
            }
        } else {
            resources = null;
        }
        if (resources != null) {
            i = resources.getIdentifier(str, "string", "com.oplus.camera");
        } else {
            i = 0;
        }
        if (i != 0) {
            return qxi.j(i, context);
        }
        return "";
    }
}
