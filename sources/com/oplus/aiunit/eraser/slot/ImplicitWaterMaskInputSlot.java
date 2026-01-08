package com.oplus.aiunit.eraser.slot;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.eraser.data.ImplicitWaterMaskItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImplicitWaterMaskInputSlot extends FrameInputSlot {
    public static final Companion Companion = new Companion(null);
    public ColorSpace colorSpace;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImplicitWaterMaskInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final ColorSpace getColorSpace() {
        ColorSpace colorSpace = this.colorSpace;
        if (colorSpace != null) {
            return colorSpace;
        }
        Intrinsics.throwUninitializedPropertyAccessException("colorSpace");
        return null;
    }

    public final ColorSpace getInputColorSpace() {
        return getColorSpace();
    }

    public final void setColorSpace(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "<set-?>");
        this.colorSpace = colorSpace;
    }

    @Override // com.oplus.aiunit.core.base.FrameInputSlot
    public int setTargetBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNull(bitmap);
        ColorSpace colorSpace = bitmap.getColorSpace();
        Intrinsics.checkNotNull(colorSpace);
        setColorSpace(colorSpace);
        return super.setTargetBitmap(bitmap);
    }

    public final void setValue(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "input_text");
        Intrinsics.checkNotNullParameter(str2, "x");
        Intrinsics.checkNotNullParameter(str3, "y");
        Intrinsics.checkNotNullParameter(str4, "width");
        Intrinsics.checkNotNullParameter(str5, "height");
        setJsonSource(new ImplicitWaterMaskItem(str, str2, str3, str4, str5).toString());
    }
}
