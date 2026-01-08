package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.RequiresApi;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveOliveToInternalDirTask.kt */
/* loaded from: classes10.dex */
public final class fcj extends tcj {
    public final String c = "SaveOliveToInternalDirTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fcj(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.tcj
    @RequiresApi(34)
    public final Bitmap c() {
        laj laj = this.f6060a;
        m1e m1e = (m1e) laj.a("KEY_OLIVE_DATA", "SaveOliveToInternalDirTask");
        if (m1e == null) {
            return null;
        }
        if (!m1e.c) {
            return m1e.f7005a;
        }
        if (m1e.d) {
            return (Bitmap) laj.a("KEY_EFFECT_BITMAP", "SaveOliveToInternalDirTask");
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.tcj
    public final String d() {
        return ".jpg";
    }

    @Override // com.oplus.aiunit.vision.tcj
    @RequiresApi(34)
    public final void e(Bitmap bitmap) {
        Bitmap decodeFile;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String str = (String) b().a("KEY_FILE_PATH", "SaveOliveToInternalDirTask");
        if (str != null && (decodeFile = BitmapFactory.decodeFile(str, new BitmapFactory.Options())) != null) {
            bitmap.setGainmap(ihe.c(decodeFile.getGainmap()));
        }
    }

    @Override // com.oplus.aiunit.vision.tcj, com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.c;
    }
}
