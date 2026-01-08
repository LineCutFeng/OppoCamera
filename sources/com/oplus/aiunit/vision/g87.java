package com.oplus.aiunit.vision;

import android.net.Uri;
import android.util.ArrayMap;
import com.oplus.gallery.photoeditor.editingvvm.output.OriginFileProcessType;
import com.oplus.gallery.photoeditor.editingvvm.output.SaveType;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EncryptionTask.kt */
/* loaded from: classes10.dex */
public final class g87 implements tka {

    /* renamed from: a  reason: collision with root package name */
    public final laj f4462a;
    public final String b = "EncryptionTask";

    public g87(laj laj) {
        Intrinsics.checkNotNullParameter(laj, "saveData");
        this.f4462a = laj;
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        b65 b65;
        Uri uri;
        boolean z;
        laj laj = this.f4462a;
        Object obj = laj.f6685a.get("KEY_FILE_PATH");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        ArrayMap<String, Object> arrayMap = laj.f6685a;
        Object obj2 = arrayMap.get("KEY_DATA_SOURCE");
        if (obj2 instanceof b65) {
            b65 = (b65) obj2;
        } else {
            b65 = null;
        }
        if (b65 != null && (uri = b65.f2226a) != null && aaj.c(uri)) {
            Object obj3 = arrayMap.get("KEY_ORIGIN_FILE_PROCESS_TYPE");
            Object obj4 = arrayMap.get("KEY_SAVE_TYPE");
            kg8.e("EncryptionTask", "processType:" + obj3 + " saveType:" + obj4 + " oldUri:" + uri + " newFilePath:" + str, null);
            if (!aaj.a()) {
                kg8.e("EncryptionTask", "check safeBoxService failed", null);
                aaj.d();
                return;
            }
            if (obj4 == SaveType.RECOVERY) {
                String uri2 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
                Intrinsics.checkNotNullParameter(uri2, "srcFileUri");
                z = aaj.b().restoreEditPhoto(uri2);
                arrayMap.put("KEY_RESULT_URI", uri);
            } else {
                boolean z2 = false;
                int i = 0;
                if (str != null) {
                    if (obj3 == OriginFileProcessType.NONE) {
                        i = 1;
                    }
                    String uri3 = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(uri3, "toString(...)");
                    Intrinsics.checkNotNullParameter(uri3, "srcFileUri");
                    Intrinsics.checkNotNullParameter(str, "editPath");
                    z2 = aaj.b().b(i, uri3, str);
                    if (!z2) {
                        File file = new File(str);
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                }
                z = z2;
            }
            kg8.e("EncryptionTask", "encryption result:" + z, null);
            aaj.d();
            if (!z) {
                throw new SaveTaskException(3, "EncryptionTask failed");
            }
        }
    }
}
