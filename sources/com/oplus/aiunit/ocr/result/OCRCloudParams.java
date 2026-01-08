package com.oplus.aiunit.ocr.result;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q2o;
import com.oplus.aiunit.vision.u61;
import com.oplus.dmp.sdk.BusinessConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OCRCloudParams.kt */
/* loaded from: classes7.dex */
public final class OCRCloudParams {
    private final Bitmap file;
    private final int no_rotation;
    private final String phone_model;
    private final int require_single_text_cords;
    private final int require_text_alignment;
    private final String source_language;
    private final int text_candidates;

    public OCRCloudParams(Bitmap bitmap, String str, String str2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(bitmap, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(str, "phone_model");
        Intrinsics.checkNotNullParameter(str2, "source_language");
        this.file = bitmap;
        this.phone_model = str;
        this.source_language = str2;
        this.require_single_text_cords = i;
        this.require_text_alignment = i2;
        this.text_candidates = i3;
        this.no_rotation = i4;
    }

    public static /* synthetic */ OCRCloudParams copy$default(OCRCloudParams oCRCloudParams, Bitmap bitmap, String str, String str2, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            bitmap = oCRCloudParams.file;
        }
        if ((i5 & 2) != 0) {
            str = oCRCloudParams.phone_model;
        }
        if ((i5 & 4) != 0) {
            str2 = oCRCloudParams.source_language;
        }
        if ((i5 & 8) != 0) {
            i = oCRCloudParams.require_single_text_cords;
        }
        if ((i5 & 16) != 0) {
            i2 = oCRCloudParams.require_text_alignment;
        }
        if ((i5 & 32) != 0) {
            i3 = oCRCloudParams.text_candidates;
        }
        if ((i5 & 64) != 0) {
            i4 = oCRCloudParams.no_rotation;
        }
        return oCRCloudParams.copy(bitmap, str, str2, i, i2, i3, i4);
    }

    public final Bitmap component1() {
        return this.file;
    }

    public final String component2() {
        return this.phone_model;
    }

    public final String component3() {
        return this.source_language;
    }

    public final int component4() {
        return this.require_single_text_cords;
    }

    public final int component5() {
        return this.require_text_alignment;
    }

    public final int component6() {
        return this.text_candidates;
    }

    public final int component7() {
        return this.no_rotation;
    }

    public final OCRCloudParams copy(Bitmap bitmap, String str, String str2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(bitmap, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(str, "phone_model");
        Intrinsics.checkNotNullParameter(str2, "source_language");
        return new OCRCloudParams(bitmap, str, str2, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OCRCloudParams)) {
            return false;
        }
        OCRCloudParams oCRCloudParams = (OCRCloudParams) obj;
        if (Intrinsics.areEqual(this.file, oCRCloudParams.file) && Intrinsics.areEqual(this.phone_model, oCRCloudParams.phone_model) && Intrinsics.areEqual(this.source_language, oCRCloudParams.source_language) && this.require_single_text_cords == oCRCloudParams.require_single_text_cords && this.require_text_alignment == oCRCloudParams.require_text_alignment && this.text_candidates == oCRCloudParams.text_candidates && this.no_rotation == oCRCloudParams.no_rotation) {
            return true;
        }
        return false;
    }

    public final Bitmap getFile() {
        return this.file;
    }

    public final int getNo_rotation() {
        return this.no_rotation;
    }

    public final String getPhone_model() {
        return this.phone_model;
    }

    public final int getRequire_single_text_cords() {
        return this.require_single_text_cords;
    }

    public final int getRequire_text_alignment() {
        return this.require_text_alignment;
    }

    public final String getSource_language() {
        return this.source_language;
    }

    public final int getText_candidates() {
        return this.text_candidates;
    }

    public int hashCode() {
        return Integer.hashCode(this.no_rotation) + l65.a(this.text_candidates, l65.a(this.require_text_alignment, l65.a(this.require_single_text_cords, nl.b(this.source_language, nl.b(this.phone_model, this.file.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        Bitmap bitmap = this.file;
        String str = this.phone_model;
        String str2 = this.source_language;
        int i = this.require_single_text_cords;
        int i2 = this.require_text_alignment;
        int i3 = this.text_candidates;
        int i4 = this.no_rotation;
        StringBuilder sb = new StringBuilder("OCRCloudParams(file=");
        sb.append(bitmap);
        sb.append(", phone_model=");
        sb.append(str);
        sb.append(", source_language=");
        q2o.a(sb, str2, ", require_single_text_cords=", i, ", require_text_alignment=");
        u61.b(sb, i2, ", text_candidates=", i3, ", no_rotation=");
        return cic.a(sb, i4, ")");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ OCRCloudParams(android.graphics.Bitmap r8, java.lang.String r9, java.lang.String r10, int r11, int r12, int r13, int r14, int r15, kotlin.jvm.internal.DefaultConstructorMarker r16) {
        /*
            r7 = this;
            r0 = r15 & 2
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r1 = "MODEL"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            goto L_0x000d
        L_0x000c:
            r0 = r9
        L_0x000d:
            r1 = r15 & 4
            if (r1 == 0) goto L_0x0014
            java.lang.String r1 = "zh"
            goto L_0x0015
        L_0x0014:
            r1 = r10
        L_0x0015:
            r2 = r15 & 8
            if (r2 == 0) goto L_0x001b
            r2 = 1
            goto L_0x001c
        L_0x001b:
            r2 = r11
        L_0x001c:
            r3 = r15 & 16
            r4 = 0
            if (r3 == 0) goto L_0x0023
            r3 = r4
            goto L_0x0024
        L_0x0023:
            r3 = r12
        L_0x0024:
            r5 = r15 & 32
            if (r5 == 0) goto L_0x002a
            r5 = r4
            goto L_0x002b
        L_0x002a:
            r5 = r13
        L_0x002b:
            r6 = r15 & 64
            if (r6 == 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r4 = r14
        L_0x0031:
            r9 = r7
            r10 = r8
            r11 = r0
            r12 = r1
            r13 = r2
            r14 = r3
            r15 = r5
            r16 = r4
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.ocr.result.OCRCloudParams.<init>(android.graphics.Bitmap, java.lang.String, java.lang.String, int, int, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
