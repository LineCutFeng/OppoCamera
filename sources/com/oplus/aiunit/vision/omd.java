package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.util.ArrayMap;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.output.OriginFileProcessType;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NotifyTask.kt */
@SourceDebugExtension({"SMAP\nNotifyTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotifyTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/NotifyTask\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,45:1\n29#2:46\n81#3:47\n*S KotlinDebug\n*F\n+ 1 NotifyTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/NotifyTask\n*L\n40#1:46\n40#1:47\n*E\n"})
/* loaded from: classes10.dex */
public final class omd extends jv1 {
    public final String b = "NotifyTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public omd(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        Uri uri;
        b65 b65;
        Uri uri2;
        GalleryApplication galleryApplication;
        laj laj = this.f6060a;
        Object obj = laj.f6685a.get("KEY_RESULT_URI");
        AutoCloseable autoCloseable = null;
        if (obj instanceof Uri) {
            uri = (Uri) obj;
        } else {
            uri = null;
        }
        ArrayMap<String, Object> arrayMap = laj.f6685a;
        Object obj2 = arrayMap.get("KEY_DATA_SOURCE");
        if (obj2 instanceof b65) {
            b65 = (b65) obj2;
        } else {
            b65 = null;
        }
        if (b65 != null) {
            uri2 = b65.f2226a;
        } else {
            uri2 = null;
        }
        Object obj3 = arrayMap.get("KEY_ORIGIN_FILE_PROCESS_TYPE");
        if (uri2 != null && uri != null && obj3 != OriginFileProcessType.NONE) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(iea.class);
            }
            iea iea = (iea) autoCloseable;
            if (iea != null) {
                iea.g7(MapsKt.hashMapOf(new Pair(Long.valueOf(oc7.i(uri2)), Long.valueOf(oc7.i(uri)))));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
