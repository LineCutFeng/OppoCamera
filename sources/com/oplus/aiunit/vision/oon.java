package com.oplus.aiunit.vision;

import android.app.Application;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkCameraAutoTestUtil.kt */
@SourceDebugExtension({"SMAP\nWatermarkCameraAutoTestUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkCameraAutoTestUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraAutoTestUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n13309#2,2:343\n13309#2,2:346\n1#3:345\n29#4:348\n29#4:350\n81#5:349\n81#5:351\n1855#6,2:352\n1855#6,2:354\n*S KotlinDebug\n*F\n+ 1 WatermarkCameraAutoTestUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraAutoTestUtil\n*L\n85#1:343,2\n151#1:346,2\n185#1:348\n229#1:350\n185#1:349\n229#1:351\n243#1:352,2\n252#1:354,2\n*E\n"})
/* loaded from: classes10.dex */
public final class oon {

    /* renamed from: a  reason: collision with root package name */
    public final Application f8145a;

    public oon(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f8145a = application;
    }

    public static final void a(oon oon, String str, String str2, String str3) {
        Object obj;
        oon.getClass();
        Path path = Paths.get(str, str2);
        try {
            Result.Companion companion = Result.Companion;
            if (!Files.exists(path, new LinkOption[0])) {
                Files.createFile(path, new FileAttribute[0]);
                kg8.e("WatermarkCameraAutoTestUtil", "File created successfully: " + path, null);
            }
            if (str3 != null) {
                FilesKt__FileReadWriteKt.appendText$default(new File(path.toString()), str3.concat(" \n"), null, 2, null);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.s("WatermarkCameraAutoTestUtil", 3, null, new hon(r4), 4);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0044, code lost:
        if (r6 != false) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(java.lang.String r6) {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            boolean r6 = r0.exists()
            if (r6 == 0) goto L_0x004c
            boolean r6 = r0.isDirectory()
            if (r6 == 0) goto L_0x004c
            java.io.File[] r6 = r0.listFiles()
            r1 = 0
            if (r6 == 0) goto L_0x0037
            int r2 = r6.length
            r3 = r1
        L_0x001a:
            if (r3 >= r2) goto L_0x0037
            r4 = r6[r3]
            boolean r5 = r4.isDirectory()
            if (r5 == 0) goto L_0x0031
            java.lang.String r4 = r4.getAbsolutePath()
            java.lang.String r5 = "getAbsolutePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            b(r4)
            goto L_0x0034
        L_0x0031:
            r4.delete()
        L_0x0034:
            int r3 = r3 + 1
            goto L_0x001a
        L_0x0037:
            java.io.File[] r6 = r0.listFiles()
            r2 = 1
            if (r6 == 0) goto L_0x0046
            int r6 = r6.length
            if (r6 != 0) goto L_0x0043
            r6 = r2
            goto L_0x0044
        L_0x0043:
            r6 = r1
        L_0x0044:
            if (r6 == 0) goto L_0x0047
        L_0x0046:
            r1 = r2
        L_0x0047:
            if (r1 == 0) goto L_0x004c
            r0.delete()
        L_0x004c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oon.b(java.lang.String):void");
    }

    public static void c(File file) {
        File[] listFiles;
        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    Intrinsics.checkNotNull(file2);
                    c(file2);
                }
                file2.delete();
            }
        }
    }
}
