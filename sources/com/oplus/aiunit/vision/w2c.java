package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.aiunit.vision.re8;
import java.util.ArrayList;

/* compiled from: MagicEraserJob.java */
/* loaded from: classes10.dex */
public final class w2c implements re8.a<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final yyl f11533a;
    public final u17 b;
    public Bitmap c;
    public final RectF d = new RectF();

    public w2c(yyl yyl, Bitmap bitmap, u17 u17) {
        this.f11533a = yyl;
        this.c = bitmap;
        this.b = u17;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        u17 u17;
        ArrayList arrayList;
        RectF rectF;
        if (this.f11533a == null || this.c == null || (u17 = this.b) == null || (arrayList = u17.d) == null || arrayList.isEmpty() || (rectF = u17.b) == null || rectF.isEmpty()) {
            return false;
        }
        this.d.set(rectF);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0209  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0220 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0293  */
    /* JADX WARNING: Unknown variable types count: 3 */
    @Override // com.oplus.aiunit.vision.re8.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.oplus.aiunit.vision.re8.c r22) {
        /*
        // Method dump skipped, instructions count: 733
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w2c.b(com.oplus.aiunit.vision.re8$c):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        if (!this.f11533a.h()) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("onRelease, time: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.d("MagicEraserJob", sb.toString());
        return false;
    }
}
