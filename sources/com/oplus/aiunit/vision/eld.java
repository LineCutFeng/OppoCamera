package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NormalDeviceBaseDrawConfig.kt */
/* loaded from: classes9.dex */
public abstract class eld extends so1 {

    /* compiled from: NormalDeviceBaseDrawConfig.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3743a;

        static {
            int[] iArr = new int[WatermarkPosition.values().length];
            try {
                iArr[WatermarkPosition.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPosition.RIGHT_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPosition.LEFT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkPosition.RIGHT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatermarkPosition.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WatermarkPosition.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f3743a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eld(Context context, jsn jsn, float f, float f2, float f3, w5f w5f) {
        super(context, jsn, f, f2, f3, w5f);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        Intrinsics.checkNotNullParameter(w5f, "phoneInfo");
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float g() {
        nwn nwn = this.b.b;
        if (nwn != null) {
            switch (a.f3743a[nwn.f.ordinal()]) {
                case 1:
                case 3:
                    return f(R$dimen.graphiceditorability_logo_safe_area_margin);
                case 2:
                case 4:
                    return (this.A.width() - this.u) - f(R$dimen.graphiceditorability_logo_safe_area_margin);
                case 5:
                case 6:
                    return (this.A.width() - this.u) / ((float) 2);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            kg8.o("NormalDeviceBaseDrawConfig", "[getLogoMarginX] params is null.", null);
            return 0.0f;
        }
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float h() {
        float f;
        float f2;
        float f3;
        float f4;
        nwn nwn = this.b.b;
        if (nwn != null) {
            switch (a.f3743a[nwn.f.ordinal()]) {
                case 1:
                case 2:
                    if (this.z != 0) {
                        f2 = f(R$dimen.graphiceditorability_logo_safe_area_margin);
                        f = f(R$dimen.graphiceditorability_logo_top_offset);
                    } else {
                        f2 = f(R$dimen.graphiceditorability_logo_safe_area_margin);
                        f = f(R$dimen.graphiceditorability_logo_single_line_top_offset);
                    }
                    return f2 - f;
                case 3:
                case 4:
                    int i = this.z;
                    float f5 = this.e;
                    if (i != 0) {
                        f4 = (f5 - f(R$dimen.graphiceditorability_logo_safe_area_margin)) - this.v;
                        f3 = f(R$dimen.graphiceditorability_logo_center_offset);
                    } else {
                        f4 = (f5 - f(R$dimen.graphiceditorability_logo_safe_area_margin)) - this.v;
                        f3 = f(R$dimen.graphiceditorability_logo_bottom_offset);
                    }
                    return f3 + f4;
                case 5:
                case 6:
                    return f(R$dimen.graphiceditorability_logo_center_offset) + this.A.top;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            kg8.o("NormalDeviceBaseDrawConfig", "[getLogoMarginY] params is null.", null);
            return 0.0f;
        }
    }
}
