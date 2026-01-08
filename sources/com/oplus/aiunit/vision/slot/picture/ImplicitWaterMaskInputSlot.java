package com.oplus.aiunit.vision.slot.picture;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.vision.result.picture.ImplicitWaterMaskItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImplicitWaterMaskInputSlot.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\u0006J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J.\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013R\u001a\u0010\u0005\u001a\u00020\u0006X.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/ImplicitWaterMaskInputSlot;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "colorSpace", "Landroid/graphics/ColorSpace;", "getColorSpace", "()Landroid/graphics/ColorSpace;", "setColorSpace", "(Landroid/graphics/ColorSpace;)V", "getInputColorSpace", "setTargetBitmap", "", "bitmap", "Landroid/graphics/Bitmap;", "setValue", "", "input_text", "", "x", "y", "width", "height", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ImplicitWaterMaskInputSlot extends FrameInputSlot {
    public static final Companion Companion = new Companion(null);
    public ColorSpace colorSpace;

    /* compiled from: ImplicitWaterMaskInputSlot.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/ImplicitWaterMaskInputSlot$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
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
