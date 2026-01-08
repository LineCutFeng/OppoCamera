package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ParametricSaveExtendDataTask.kt */
@SourceDebugExtension({"SMAP\nParametricSaveExtendDataTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParametricSaveExtendDataTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/parametric/ParametricSaveExtendDataTask\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,70:1\n29#2:71\n81#3:72\n*S KotlinDebug\n*F\n+ 1 ParametricSaveExtendDataTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/parametric/ParametricSaveExtendDataTask\n*L\n57#1:71\n57#1:72\n*E\n"})
/* loaded from: classes10.dex */
public final class yse extends jv1 {
    public final String b = "ParametricSaveExtendDataTask";

    /* compiled from: ParametricSaveExtendDataTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, writeParameter failed!";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yse(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v11 */
    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        Uri uri;
        Context context;
        String str;
        boolean z;
        GalleryApplication galleryApplication;
        Object obj;
        ParcelFileDescriptor openFileDescriptor;
        laj laj = this.f6060a;
        lse lse = (lse) laj.a("KEY_TARGET_PARAMETRIC_DATA", "ParametricSaveExtendDataTask");
        if (lse != null && (uri = (Uri) laj.a("KEY_TEMP_FILE_URI", "ParametricSaveExtendDataTask")) != null && (context = (Context) laj.a("KEY_CONTEXT", "ParametricSaveExtendDataTask")) != null && (str = (String) laj.a("KEY_PARAMETRIC_DATA", "ParametricSaveExtendDataTask")) != null) {
            Boolean bool = (Boolean) laj.a("KEY_HAS_CONTENT_EDIT", "ParametricSaveExtendDataTask");
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            String h = ydb.h(new pse(lse.b, lse.c, z, lse.e));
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
                obj = galleryApplication.a(bia.class);
            } else {
                obj = th;
            }
            bia bia = (bia) obj;
            if (bia != null) {
                try {
                    kse h6 = bia.h6(uri, OpenFileMode.MODE_READ_AND_WRITE);
                    Intrinsics.checkNotNull(h);
                    if (!h6.m(str, h)) {
                        kg8.u("ParametricSaveExtendDataTask", th, a.INSTANCE, 2);
                    }
                    h6.close();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } finally {
                        AutoCloseableKt.closeFinally(bia, th3);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
