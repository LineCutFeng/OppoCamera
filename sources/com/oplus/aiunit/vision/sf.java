package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.constant.AIEditGalleryError;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairType;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairTrackHelper.kt */
/* loaded from: classes10.dex */
public final class sf {

    /* compiled from: AIRepairTrackHelper.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9882a;

        static {
            int[] iArr = new int[AIRepairType.values().length];
            try {
                iArr[AIRepairType.DEBLURING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AIRepairType.DEREFLECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AIRepairType.DEGLARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AIRepairType.DEFOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f9882a = iArr;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0038, code lost:
        if (r4 != 4) goto L_0x0040;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.oplus.aiunit.vision.uf r3, android.graphics.Bitmap r4, com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairType r5, java.lang.Integer r6) {
        /*
            java.lang.String r0 = "info"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "inputBitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = -1
            if (r6 == 0) goto L_0x0012
            int r1 = r6.intValue()
            goto L_0x0013
        L_0x0012:
            r1 = r0
        L_0x0013:
            r3.f10779a = r1
            int r1 = r4.getWidth()
            int r4 = r4.getHeight()
            int r4 = r4 * r1
            long r1 = (long) r4
            r3.b = r1
            if (r5 != 0) goto L_0x0025
            r4 = r0
            goto L_0x002d
        L_0x0025:
            int[] r4 = com.oplus.aiunit.vision.sf.a.f9882a
            int r5 = r5.ordinal()
            r4 = r4[r5]
        L_0x002d:
            r5 = 0
            r1 = 1
            if (r4 == r1) goto L_0x003f
            r2 = 2
            if (r4 == r2) goto L_0x003d
            r2 = 3
            if (r4 == r2) goto L_0x003b
            r2 = 4
            if (r4 == r2) goto L_0x003b
            goto L_0x0040
        L_0x003b:
            r0 = r2
            goto L_0x0040
        L_0x003d:
            r0 = r1
            goto L_0x0040
        L_0x003f:
            r0 = r5
        L_0x0040:
            r3.e = r0
            r3.f = r5
            if (r6 == 0) goto L_0x0079
            int r4 = r6.intValue()
            int r6 = com.oplus.gallery.photoeditor.R$id.strategy_ai_deblur
            if (r4 != r6) goto L_0x004f
            goto L_0x0077
        L_0x004f:
            int r6 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_deblur
            if (r4 != r6) goto L_0x0054
            goto L_0x0076
        L_0x0054:
            int r6 = com.oplus.gallery.photoeditor.R$id.strategy_ai_dereflection
            if (r4 != r6) goto L_0x0059
            goto L_0x0077
        L_0x0059:
            int r6 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_dereflection
            if (r4 != r6) goto L_0x005e
            goto L_0x0076
        L_0x005e:
            int r6 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_lighting
            if (r4 != r6) goto L_0x0063
            goto L_0x0076
        L_0x0063:
            int r6 = com.oplus.gallery.photoeditor.R$id.strategy_ai_deglare
            if (r4 != r6) goto L_0x0068
            goto L_0x0077
        L_0x0068:
            int r6 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_deglare
            if (r4 != r6) goto L_0x006d
            goto L_0x0076
        L_0x006d:
            int r6 = com.oplus.gallery.photoeditor.R$id.strategy_ai_defog
            if (r4 != r6) goto L_0x0072
            goto L_0x0077
        L_0x0072:
            int r6 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_defog
            if (r4 != r6) goto L_0x0077
        L_0x0076:
            r5 = r1
        L_0x0077:
            r3.f = r5
        L_0x0079:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sf.a(com.oplus.aiunit.vision.uf, android.graphics.Bitmap, com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairType, java.lang.Integer):void");
    }

    @JvmStatic
    public static final void b(qlc qlc, uf ufVar, mf mfVar) {
        String str;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        if (mfVar != null) {
            i2 = mfVar.f7155a;
            int i3 = mfVar.b;
            if (i3 > 0) {
                i = EditExceptionType.CLOUD_EXCEPTION.ordinal();
            } else if (i2 > 0) {
                i = EditExceptionType.AIUNIT_EXCEPTION.ordinal();
            } else {
                return;
            }
            if (i3 > 0) {
                i2 = i3;
            } else if (i2 <= 0) {
                return;
            }
            str = mfVar.c;
            if (str == null) {
                str = "";
            }
        } else {
            i = EditExceptionType.AIUNIT_EXCEPTION.ordinal();
            i2 = -1;
            str = "AIUNIT_EXCEPTION";
        }
        if (ufVar != null) {
            sh6.a(i, i2, str, ufVar.f10779a, qlc);
        }
    }

    @JvmStatic
    public static final void c(qlc qlc, uf ufVar, AIEditGalleryError aIEditGalleryError) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(aIEditGalleryError, "error");
        if (ufVar != null) {
            sh6.a(EditExceptionType.PHOTO_EXCEPTION.ordinal(), aIEditGalleryError.getCode(), aIEditGalleryError.getMsg(), ufVar.f10779a, qlc);
        }
    }

    @JvmStatic
    public static final void d(uf ufVar, boolean z) {
        Intrinsics.checkNotNullParameter(ufVar, "info");
        if (ufVar.g >= 1) {
            ynm.c(kom.b, "2006025040", "2006025", null, false, new tf(ufVar, z), 12);
        }
    }
}
