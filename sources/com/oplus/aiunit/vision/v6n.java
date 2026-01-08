package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.wp4;
import java.util.Locale;

/* compiled from: UploadTextureTask.java */
/* loaded from: classes10.dex */
public final class v6n implements re8.a<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final yyl f11115a;

    public v6n(yyl yyl) {
        this.f11115a = null;
        this.f11115a = yyl;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        if (this.f11115a != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final Object b(re8.c cVar) {
        if (cVar.b) {
            kg8.e("UploadTextureTask", "onRun, cancelled!", null);
            return null;
        }
        pe8 pe8 = cVar.d;
        if (pe8 == null) {
            kg8.K("UploadTextureTask", "onRun, canvas is null!", null);
            return null;
        }
        int a2 = wp4.d.a();
        int f = this.f11115a.f();
        int d = this.f11115a.d();
        if (a2 > 0 && f > a2 && d > a2) {
            float f2 = (float) a2;
            float j = oya.j((float) f, (float) d, f2, f2, 2);
            int f3 = (int) (((float) this.f11115a.f()) * j);
            int d2 = (int) (((float) this.f11115a.d()) * j);
            Locale locale = Locale.ENGLISH;
            kg8.K("UploadTextureTask", String.format(locale, "[onRun] bitmap is too large for canvas to upload, resize from (%d, %d) to (%d, %d)", Integer.valueOf(f), Integer.valueOf(d), Integer.valueOf(f3), Integer.valueOf(d2)), null);
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.f11115a.d, f3, d2, true);
            if (createScaledBitmap != null) {
                this.f11115a.l(createScaledBitmap);
            } else {
                kg8.o("UploadTextureTask", String.format(locale, "[onRun] resize bitmap from (%d, %d) to (%d, %d) failed, current free memory is %dkB", Integer.valueOf(f), Integer.valueOf(d), Integer.valueOf(f3), Integer.valueOf(d2), Long.valueOf(Runtime.getRuntime().freeMemory() / 1024)), null);
            }
        }
        if (!this.f11115a.g()) {
            this.f11115a.n(pe8);
        }
        return this.f11115a;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }
}
