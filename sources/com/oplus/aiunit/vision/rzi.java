package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RestrictButtonConfigUtils.kt */
@SourceDebugExtension({"SMAP\nRestrictButtonConfigUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictButtonConfigUtils.kt\ncom/oplus/gallery/basebiz/helper/restrict/RestrictButtonConfigUtils\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,394:1\n29#2:395\n29#2:398\n29#2:400\n29#2:414\n81#3:396\n81#3:399\n81#3:401\n81#3:415\n1#4:397\n1360#5:402\n1446#5,5:403\n1194#5,2:408\n1222#5,4:410\n*S KotlinDebug\n*F\n+ 1 RestrictButtonConfigUtils.kt\ncom/oplus/gallery/basebiz/helper/restrict/RestrictButtonConfigUtils\n*L\n151#1:395\n174#1:398\n185#1:400\n255#1:414\n151#1:396\n174#1:399\n185#1:401\n255#1:415\n205#1:402\n205#1:403,5\n212#1:408,2\n212#1:410,4\n*E\n"})
/* loaded from: classes8.dex */
public final class rzi {
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.tzi] */
    @JvmStatic
    public static final tzi a() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(ika.class);
        } else {
            autoCloseable = th;
        }
        ika ika = (ika) autoCloseable;
        if (ika == null) {
            return th;
        }
        try {
            return ika.f5();
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(ika, th);
            }
        }
    }

    @JvmStatic
    public static final String b(String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "styleId");
        p2j f = n2j.f7416a.f(str);
        if (f != null) {
            str2 = f.i;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        k2j.f6135a.getClass();
        l3j b = k2j.b(str2);
        if (b != null) {
            return b.f;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0043 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0045 A[ORIG_RETURN, RETURN] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean c() {
        /*
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            r1 = 0
            if (r0 == 0) goto L_0x0006
            goto L_0x000c
        L_0x0006:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L_0x000c:
            android.content.Context r0 = r0.getApplicationContext()
            boolean r2 = r0 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r2 == 0) goto L_0x0017
            com.oplus.gallery.framework.app.GalleryApplication r0 = (com.oplus.gallery.framework.app.GalleryApplication) r0
            goto L_0x0018
        L_0x0017:
            r0 = r1
        L_0x0018:
            if (r0 == 0) goto L_0x0021
            java.lang.Class<com.oplus.aiunit.vision.ika> r2 = com.oplus.aiunit.vision.ika.class
            java.lang.AutoCloseable r0 = r0.a(r2)
            goto L_0x0022
        L_0x0021:
            r0 = r1
        L_0x0022:
            com.oplus.aiunit.vision.ika r0 = (com.oplus.aiunit.vision.ika) r0
            if (r0 == 0) goto L_0x0039
            com.oplus.aiunit.vision.l3j r2 = r0.D1()     // Catch: all -> 0x0032
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r1)
            if (r2 != 0) goto L_0x0030
            goto L_0x0039
        L_0x0030:
            r1 = r2
            goto L_0x0041
        L_0x0032:
            r1 = move-exception
            throw r1     // Catch: all -> 0x0034
        L_0x0034:
            r2 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r1)
            throw r2
        L_0x0039:
            com.oplus.aiunit.vision.ozi r0 = com.oplus.aiunit.vision.ozi.INSTANCE
            java.lang.String r2 = "RestrictButtonConfigUtils"
            r3 = 3
            com.oplus.aiunit.vision.kg8.x(r2, r3, r0)
        L_0x0041:
            if (r1 == 0) goto L_0x0045
            r0 = 1
            goto L_0x0046
        L_0x0045:
            r0 = 0
        L_0x0046:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rzi.c():boolean");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x001f */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: android.graphics.Bitmap */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final Bitmap d(String str) {
        boolean z;
        Bitmap bitmap;
        FileNotFoundException e;
        FileInputStream fileInputStream;
        Throwable th;
        Bitmap decodeStream;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    decodeStream = BitmapFactory.decodeStream(fileInputStream);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e2) {
                e = e2;
                kg8.o("RestrictButtonConfigUtils", "e" + e.getMessage(), null);
                bitmap = str;
                return bitmap;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
            str = null;
            kg8.o("RestrictButtonConfigUtils", "e" + e.getMessage(), null);
            bitmap = str;
            return bitmap;
        }
        try {
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, null);
            bitmap = decodeStream;
            return bitmap;
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    @JvmStatic
    public static final BitmapDrawable e(Context context, String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        return new BitmapDrawable(context.getResources(), d(str));
    }
}
