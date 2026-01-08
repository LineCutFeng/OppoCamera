package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveExportFilterTask.kt */
@SourceDebugExtension({"SMAP\nOliveExportFilterTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveExportFilterTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/export/OliveExportFilterTask\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,54:1\n13309#2,2:55\n*S KotlinDebug\n*F\n+ 1 OliveExportFilterTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/export/OliveExportFilterTask\n*L\n37#1:55,2\n*E\n"})
/* loaded from: classes10.dex */
public final class vzd extends jv1 {
    public static final String[] c = {"is_favorite", "ext_tag_flags"};
    public final String b = "OliveExportFilterTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vzd(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        ContentValues contentValues;
        laj laj = this.f6060a;
        Object obj = laj.f6685a.get("KEY_TARGET_CONTENT_VALUES");
        if (obj instanceof ContentValues) {
            contentValues = (ContentValues) obj;
        } else {
            contentValues = null;
        }
        if (contentValues != null) {
            String[] strArr = c;
            for (int i = 0; i < 2; i++) {
                contentValues.remove(strArr[i]);
            }
            laj.f6685a.put("KEY_TARGET_CONTENT_VALUES", contentValues);
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
