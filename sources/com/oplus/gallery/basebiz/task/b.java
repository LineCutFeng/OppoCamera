package com.oplus.gallery.basebiz.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.co7;
import com.oplus.aiunit.vision.ggl;
import com.oplus.aiunit.vision.vlc;
import com.oplus.gallery.basebiz.task.IThumbTask;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetCoverThumbnailTask.kt */
@SourceDebugExtension({"SMAP\nPersonPetCoverThumbnailTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetCoverThumbnailTask.kt\ncom/oplus/gallery/basebiz/task/PersonPetCoverThumbnailTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
/* loaded from: classes8.dex */
public final class b extends ax1 {
    public final co7 l;
    public final String m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, co7 co7, StyleData styleData) {
        super(context, styleData);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(co7, "mediaItem");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        this.l = co7;
        this.m = "PersonPetCoverThumbnailTask{" + co7.b + '}';
    }

    @Override // com.oplus.gallery.basebiz.task.IThumbTask
    public final IThumbTask.TaskType b() {
        if (this.l.D() == 1) {
            return IThumbTask.TaskType.CLOUD;
        }
        if (this.j) {
            return IThumbTask.TaskType.LOCAL_RETRY;
        }
        return IThumbTask.TaskType.LOCAL;
    }

    @Override // com.oplus.aiunit.vision.ax1
    public final Drawable f(Bitmap bitmap) {
        if (bitmap != null) {
            return new ggl(this.b).a(bitmap, vlc.g(this.l), null);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.ax1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap g() {
        /*
            r9 = this;
            com.oplus.gallery.standard_lib.graphics.StyleData r0 = r9.b
            com.oplus.aiunit.vision.co7 r1 = r9.l
            com.oplus.aiunit.vision.pxa r0 = r9.e(r1, r0)
            if (r0 == 0) goto L_0x009f
            com.oplus.gallery.framework.abilities.resourcing.result.LoadStatus r2 = com.oplus.gallery.framework.abilities.resourcing.result.LoadStatus.LOW_RESOLUTION
            com.oplus.gallery.framework.abilities.resourcing.result.LoadStatus r3 = r0.b
            r4 = 1
            r5 = 0
            if (r3 != r2) goto L_0x0014
            r2 = r4
            goto L_0x0015
        L_0x0014:
            r2 = r5
        L_0x0015:
            r9.j = r2
            T r0 = r0.f8733a
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            if (r0 == 0) goto L_0x009f
            int r2 = r1.s0
            if (r2 <= 0) goto L_0x00a0
            int r2 = r1.t0
            if (r2 <= 0) goto L_0x00a0
            android.graphics.Rect r2 = r1.u0
            java.lang.String r3 = "getRegionInRefItem(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            int r3 = r1.s0
            int r1 = r1.t0
            if (r3 < r1) goto L_0x0033
            goto L_0x0034
        L_0x0033:
            r4 = r5
        L_0x0034:
            int r6 = java.lang.Integer.min(r3, r1)
            int r7 = r6 / 2
            if (r4 == 0) goto L_0x0054
            int r4 = r2.centerX()
            int r4 = r4 - r7
            int r2 = r2.centerX()
            int r2 = r2 + r7
            if (r4 >= 0) goto L_0x0049
            goto L_0x0060
        L_0x0049:
            if (r2 <= r3) goto L_0x0051
            int r2 = r3 - r6
            r8 = r5
            r5 = r2
            r2 = r8
            goto L_0x0068
        L_0x0051:
            r2 = r5
            r5 = r4
            goto L_0x0068
        L_0x0054:
            int r4 = r2.centerY()
            int r4 = r4 - r7
            int r2 = r2.centerY()
            int r2 = r2 + r7
            if (r4 >= 0) goto L_0x0062
        L_0x0060:
            r2 = r5
            goto L_0x0068
        L_0x0062:
            if (r2 <= r1) goto L_0x0067
            int r2 = r1 - r6
            goto L_0x0068
        L_0x0067:
            r2 = r4
        L_0x0068:
            int r4 = r0.getWidth()
            float r4 = (float) r4
            float r3 = (float) r3
            float r4 = r4 / r3
            int r3 = r0.getHeight()
            float r3 = (float) r3
            float r1 = (float) r1
            float r3 = r3 / r1
            float r1 = (float) r5
            float r4 = r4 * r1
            int r1 = (int) r4
            float r2 = (float) r2
            float r3 = r3 * r2
            int r2 = (int) r3
            int r3 = r0.getWidth()
            int r4 = r0.getHeight()
            int r3 = java.lang.Integer.min(r3, r4)
            android.content.Context r9 = r9.f2126a
            android.content.res.Resources r9 = r9.getResources()
            if (r9 != 0) goto L_0x0091
            goto L_0x00a0
        L_0x0091:
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r0, r1, r2, r3, r3)
            java.lang.String r1 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r1)
            r0.recycle()
            r0 = r9
            goto L_0x00a0
        L_0x009f:
            r0 = 0
        L_0x00a0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.task.b.g():android.graphics.Bitmap");
    }

    @Override // com.oplus.aiunit.vision.coa
    public final String getId() {
        return this.m;
    }
}
