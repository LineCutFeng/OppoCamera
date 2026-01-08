package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.olive_editor.OLiveEditor;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModifyCoverTask.kt */
/* loaded from: classes10.dex */
public final class q3d extends jv1 {
    public final String b = "ModifyCoverTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q3d(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        Uri uri;
        ContentValues contentValues;
        tt7 tt7;
        m1e m1e;
        pqd pqd;
        laj laj = this.f6060a;
        Context context = (Context) laj.a("KEY_CONTEXT", "ModifyCoverTask");
        if (context != null && (uri = (Uri) laj.a("KEY_RESULT_URI", "ModifyCoverTask")) != null && (contentValues = (ContentValues) laj.a("KEY_TARGET_CONTENT_VALUES", "ModifyCoverTask")) != null && (tt7 = (tt7) laj.a("KEY_SAVE_FILE", "ModifyCoverTask")) != null && (m1e = (m1e) laj.a("KEY_OLIVE_DATA", "ModifyCoverTask")) != null && (pqd = m1e.b) != null) {
            List list = (List) laj.a("KEY_OLIVE_EDITOR_EFFECTS", "ModifyCoverTask");
            Bitmap bitmap = pqd.f8614a;
            if (bitmap == null) {
                throw new SaveTaskException(3, "modify cover but bitmap null!");
            } else if (tt7.e()) {
                context.getContentResolver().update(uri, contentValues, null, null);
                String f = tt7.f();
                OLiveEditor create = OLiveEditor.create(context, f);
                if (create != null) {
                    int cover = create.setCover(bitmap, TimeUnit.MILLISECONDS.toMicros(pqd.b));
                    int i = wod.b;
                    Intrinsics.checkNotNull(f);
                    Intrinsics.checkNotNullParameter(f, "filePath");
                    npd b = new xod(new tv7(f)).b();
                    if (b != null) {
                        ay4.a(list, b, create);
                    }
                    laj.f6685a.put("KEY_EFFECT_BITMAP", bitmap);
                    kg8.b("ModifyCoverTask", 3, "run, setCoverResult = " + cover);
                    return;
                }
                throw new SaveTaskException(3, "modify cover but oliveEditor null!");
            } else {
                throw new SaveTaskException(3, "modify cover but file not exist!");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
