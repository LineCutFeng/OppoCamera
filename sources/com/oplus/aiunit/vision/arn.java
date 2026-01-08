package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkExtendDataWriter.kt */
@SourceDebugExtension({"SMAP\nWatermarkExtendDataWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkExtendDataWriter.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkExtendDataWriter\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,61:1\n29#2:62\n81#3:63\n*S KotlinDebug\n*F\n+ 1 WatermarkExtendDataWriter.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkExtendDataWriter\n*L\n47#1:62\n47#1:63\n*E\n"})
/* loaded from: classes10.dex */
public final class arn implements aaa {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2049a;
    public final jsn b;
    public final Bitmap c;

    public arn(Context context, jsn jsn, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        this.f2049a = context;
        this.b = jsn;
        this.c = bitmap;
    }

    @Override // com.oplus.aiunit.vision.aaa
    public final int a() {
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            return bitmap.getAllocationByteCount();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.oplus.aiunit.vision.aaa
    public final boolean b(Uri uri) {
        GalleryApplication galleryApplication;
        Object obj;
        Boolean bool;
        Intrinsics.checkNotNullParameter(uri, "fileUri");
        Context applicationContext = this.f2049a.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(aqa.class);
        } else {
            obj = th;
        }
        aqa aqa = (aqa) obj;
        if (aqa != null) {
            try {
                orn x = aqa.x(uri, OpenFileMode.MODE_READ_AND_WRITE);
                if (x != null) {
                    Boolean valueOf = Boolean.valueOf(x.n(this.c, this.b));
                    CloseableKt.closeFinally(x, th);
                    bool = valueOf;
                } else {
                    bool = th;
                }
                if (bool != 0) {
                    return bool.booleanValue();
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(aqa, th2);
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.aaa
    public final long c() {
        return 131072;
    }

    @Override // com.oplus.aiunit.vision.aaa
    public final boolean prepare() {
        return true;
    }
}
