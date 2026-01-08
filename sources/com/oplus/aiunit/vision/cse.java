package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ParameterExtendDataWriter.kt */
@SourceDebugExtension({"SMAP\nParameterExtendDataWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParameterExtendDataWriter.kt\ncom/oplus/gallery/pictureeditorpage/app/parameter/ParameterExtendDataWriter\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,80:1\n29#2:81\n81#3:82\n*S KotlinDebug\n*F\n+ 1 ParameterExtendDataWriter.kt\ncom/oplus/gallery/pictureeditorpage/app/parameter/ParameterExtendDataWriter\n*L\n73#1:81\n73#1:82\n*E\n"})
/* loaded from: classes10.dex */
public final class cse implements aaa {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2971a;

    public cse(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2971a = context;
    }

    @Override // com.oplus.aiunit.vision.aaa
    public final int a() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.oplus.aiunit.vision.aaa
    public final boolean b(Uri uri) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(uri, "fileUri");
        Context applicationContext = this.f2971a.getApplicationContext();
        Throwable th = null;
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
        if (bia == null) {
            return false;
        }
        try {
            return bia.h6(uri, OpenFileMode.MODE_READ_AND_WRITE).m("\n            [\n                {\n                    \"cmd\": \"transform\",\n                    \"operatingQueue\": [\n                        {\n                            \"cmd\": \"transform\",\n                            \"arguments\": {\n                                \"mirror\": true,\n                                \"ratio\": \"4:3\",\n                                \"version\": 0\n                            }\n                        }\n                    ],\n                    \"isParametric\": \"true\"\n                },\n                {\n                    \"cmd\": \"adjust\",\n                    \"operatingQueue\": [\n                        {\n                            \"cmd\": \"adjust\",\n                            \"arguments\": {\n                                \"autoEnchance\": 10,\n                                \"exposure\": 20,\n                                \"contrast\": 30,\n                                \"temperature\": 40,\n                                \"highlights\": 50,\n                                \"vibrance\": 60,\n                                \"gamma\": 70,\n                                \"shadows\": 80,\n                                \"tint\": 90,\n                                \"sharpen\": 90,\n                                \"clarity\": 90,\n                                \"vignetteAmount\": 90,\n                                \"version\": 0\n                            }\n                        }\n                    ],\n                    \"isParametric\": \"true\"\n                }\n            ]\n        ", "");
        } catch (Throwable th2) {
            try {
                throw th2;
            } finally {
                AutoCloseableKt.closeFinally(bia, th2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.aaa
    public final long c() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.aaa
    public final boolean prepare() {
        return true;
    }
}
