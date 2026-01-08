package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoLoadHelper.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoLoadHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoLoadHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoLoadHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,141:1\n29#2:142\n29#2:144\n29#2:146\n81#3:143\n81#3:145\n81#3:147\n*S KotlinDebug\n*F\n+ 1 GroupPhotoLoadHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoLoadHelper\n*L\n113#1:142\n124#1:144\n135#1:146\n113#1:143\n124#1:145\n135#1:147\n*E\n"})
/* loaded from: classes10.dex */
public final class jc9 {

    /* renamed from: a  reason: collision with root package name */
    public static final jc9 f5833a = new jc9();

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, android.util.Size] */
    public static boolean a(qlc qlc) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Boolean bool;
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
            autoCloseable = galleryApplication.a(aqa.class);
        } else {
            autoCloseable = th;
        }
        aqa aqa = (aqa) autoCloseable;
        if (aqa != null) {
            try {
                Uri e = qlc.e();
                Intrinsics.checkNotNullExpressionValue(e, "getContentUri(...)");
                orn x = aqa.x(e, OpenFileMode.MODE_READ);
                if (x != null) {
                    bool = Boolean.valueOf(x.f8(th).h());
                    CloseableKt.closeFinally(x, th);
                } else {
                    bool = th;
                }
                if (bool != null) {
                    return bool.booleanValue();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(aqa, th);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    public static boolean b(qlc qlc) {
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
            autoCloseable = galleryApplication.a(aqa.class);
        } else {
            autoCloseable = th;
        }
        aqa aqa = (aqa) autoCloseable;
        boolean z = false;
        if (aqa == null) {
            return false;
        }
        try {
            Boolean j5 = aqa.j5((long) qlc.F(), qlc.Q());
            if (j5 != null) {
                z = j5.booleanValue();
            }
            return z;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
