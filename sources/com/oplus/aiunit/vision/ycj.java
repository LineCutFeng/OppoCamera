package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SaveWaterMarkTask.kt */
@SourceDebugExtension({"SMAP\nSaveWaterMarkTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveWaterMarkTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/SaveWaterMarkTask\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,68:1\n29#2:69\n81#3:70\n*S KotlinDebug\n*F\n+ 1 SaveWaterMarkTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/SaveWaterMarkTask\n*L\n56#1:69\n56#1:70\n*E\n"})
/* loaded from: classes10.dex */
public final class ycj extends jv1 {
    public final String b;
    public final String c = "SaveWatermarkTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ycj(laj laj, String str) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        Intrinsics.checkNotNullParameter(str, "saveFileUriKey");
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        Context context;
        boolean z;
        GalleryApplication galleryApplication;
        Object obj;
        ParcelFileDescriptor openFileDescriptor;
        laj laj = this.f6060a;
        Uri uri = (Uri) laj.a(this.b, "SaveWatermarkTask");
        if (uri != null && (context = (Context) laj.a("KEY_CONTEXT", "SaveWatermarkTask")) != null) {
            jsn jsn = (jsn) laj.a("KEY_WATER_MARK_INFO", "SaveWatermarkTask");
            Boolean bool = (Boolean) laj.a("KEY_NEED_REMOVE_WATER_MARK_INFO", "SaveWatermarkTask");
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            Bitmap bitmap = (Bitmap) laj.a("key_capture_Bitmap", "SaveWatermarkTask");
            if (jsn != null || z) {
                ContentResolver contentResolver = context.getContentResolver();
                Throwable th = null;
                if (!(contentResolver == null || (openFileDescriptor = contentResolver.openFileDescriptor(uri, "r")) == null)) {
                    try {
                        Os.lseek(openFileDescriptor.getFileDescriptor(), 0, OsConstants.SEEK_SET);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } finally {
                            CloseableKt.closeFinally(openFileDescriptor, th2);
                        }
                    }
                }
                Context applicationContext = context.getApplicationContext();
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
                        if (x == null) {
                            kg8.o("SaveWatermarkTask", "[run] newWatermarkFileOperator is null", th);
                            Unit unit = Unit.INSTANCE;
                        } else if (jsn != null) {
                            x.n(bitmap, jsn);
                        } else {
                            x.F8();
                            Unit unit2 = Unit.INSTANCE;
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } finally {
                            AutoCloseableKt.closeFinally(aqa, th3);
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.c;
    }
}
