package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.room.Ignore;
import com.oplus.gallery.business_lib.template.editor.data.CornerTipType;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorMenuItemViewData.kt */
/* loaded from: classes8.dex */
public class sl6 extends tyl {
    @Ignore
    private String centerText;
    @Ignore
    private Drawable cornerDrawable;
    @Ignore
    private CornerTipType cornerTipType;
    @Ignore
    private boolean isButtonBoxIconShow;
    @Ignore
    private boolean isCornerTipsShow;
    @Ignore
    private boolean isDisableStyle;
    @Ignore
    private boolean isIconColorAnimEnable;
    @Ignore
    private boolean isIconTopTipsShow;
    @Ignore
    private boolean isTopTipsShow;
    @Ignore
    private float loadProgress;
    @Ignore
    private int nonDefaultStatusIconResId;
    @Ignore
    private float oldLoadProgress;
    @Ignore
    private ItemStatus status;
    @Ignore
    private int textColor;

    @JvmOverloads
    public sl6() {
        this(0, false, false, false, 0, null, 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777215, null);
    }

    public final String getCenterText() {
        return this.centerText;
    }

    public final Drawable getCornerDrawable() {
        return this.cornerDrawable;
    }

    public final CornerTipType getCornerTipType() {
        return this.cornerTipType;
    }

    public final float getLoadProgress() {
        return this.loadProgress;
    }

    public String getName() {
        if (getTextId() == 0) {
            return String.valueOf(getText());
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return context.getResources().getString(getTextId());
    }

    public final int getNonDefaultStatusIconResId() {
        return this.nonDefaultStatusIconResId;
    }

    public final float getOldLoadProgress() {
        return this.oldLoadProgress;
    }

    public final ItemStatus getStatus() {
        return this.status;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final boolean isButtonBoxIconShow() {
        return this.isButtonBoxIconShow;
    }

    public final boolean isCornerTipsShow() {
        return this.isCornerTipsShow;
    }

    public final boolean isDisableStyle() {
        return this.isDisableStyle;
    }

    public final boolean isIconColorAnimEnable() {
        return this.isIconColorAnimEnable;
    }

    public final boolean isIconTopTipsShow() {
        return this.isIconTopTipsShow;
    }

    public final boolean isTopTipsShow() {
        return this.isTopTipsShow;
    }

    public final void setButtonBoxIconShow(boolean z) {
        this.isButtonBoxIconShow = z;
    }

    public final void setCenterText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.centerText = str;
    }

    public final void setCornerDrawable(Drawable drawable) {
        this.cornerDrawable = drawable;
    }

    public final void setCornerTipType(CornerTipType cornerTipType) {
        Intrinsics.checkNotNullParameter(cornerTipType, "<set-?>");
        this.cornerTipType = cornerTipType;
    }

    public final void setCornerTipsShow(boolean z) {
        this.isCornerTipsShow = z;
    }

    public final void setDisableStyle(boolean z) {
        this.isDisableStyle = z;
    }

    public final void setIconColorAnimEnable(boolean z) {
        this.isIconColorAnimEnable = z;
    }

    public final void setIconTopTipsShow(boolean z) {
        this.isIconTopTipsShow = z;
    }

    public final void setLoadProgress(float f) {
        this.loadProgress = f;
    }

    public final void setNonDefaultStatusIconResId(int i) {
        this.nonDefaultStatusIconResId = i;
    }

    public final void setOldLoadProgress(float f) {
        this.oldLoadProgress = f;
    }

    public final void setStatus(ItemStatus itemStatus) {
        Intrinsics.checkNotNullParameter(itemStatus, "<set-?>");
        this.status = itemStatus;
    }

    public final void setTextColor(int i) {
        this.textColor = i;
    }

    public final void setTopTipsShow(boolean z) {
        this.isTopTipsShow = z;
    }

    @JvmOverloads
    public sl6(int i) {
        this(i, false, false, false, 0, null, 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777214, null);
    }

    @JvmOverloads
    public sl6(int i, boolean z) {
        this(i, z, false, false, 0, null, 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777212, null);
    }

    @JvmOverloads
    public sl6(int i, boolean z, boolean z2) {
        this(i, z, z2, false, 0, null, 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777208, null);
    }

    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3) {
        this(i, z, z2, z3, 0, null, 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777200, null);
    }

    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2) {
        this(i, z, z2, z3, i2, null, 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777184, null);
    }

    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence) {
        this(i, z, z2, z3, i2, charSequence, 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777152, null);
    }

    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3) {
        this(i, z, z2, z3, i2, charSequence, i3, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777088, null);
    }

    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16776960, null);
    }

    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16776704, null);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16776192, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16775168, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16773120, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16769024, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, z6, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16760832, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, z6, z7, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16744448, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, z6, z7, z8, false, 0.0f, null, 0, 0.0f, 0, null, null, 16711680, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, z6, z7, z8, z9, 0.0f, null, 0, 0.0f, 0, null, null, 16646144, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, z6, z7, z8, z9, f, null, 0, 0.0f, 0, null, null, 16515072, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f, ItemStatus itemStatus) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, z6, z7, z8, z9, f, itemStatus, 0, 0.0f, 0, null, null, 16252928, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
        Intrinsics.checkNotNullParameter(itemStatus, "status");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f, ItemStatus itemStatus, int i6) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, z6, z7, z8, z9, f, itemStatus, i6, 0.0f, 0, null, null, 15728640, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
        Intrinsics.checkNotNullParameter(itemStatus, "status");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f, ItemStatus itemStatus, int i6, float f2) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, z6, z7, z8, z9, f, itemStatus, i6, f2, 0, null, null, 14680064, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
        Intrinsics.checkNotNullParameter(itemStatus, "status");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f, ItemStatus itemStatus, int i6, float f2, int i7) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, z6, z7, z8, z9, f, itemStatus, i6, f2, i7, null, null, 12582912, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
        Intrinsics.checkNotNullParameter(itemStatus, "status");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f, ItemStatus itemStatus, int i6, float f2, int i7, CornerTipType cornerTipType) {
        this(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, str, i5, z4, z5, z6, z7, z8, z9, f, itemStatus, i6, f2, i7, cornerTipType, null, 8388608, null);
        Intrinsics.checkNotNullParameter(str, "centerText");
        Intrinsics.checkNotNullParameter(itemStatus, "status");
        Intrinsics.checkNotNullParameter(cornerTipType, "cornerTipType");
    }

    public /* synthetic */ sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f, ItemStatus itemStatus, int i6, float f2, int i7, CornerTipType cornerTipType, Drawable drawable, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? -1 : i, (i8 & 2) != 0 ? true : z, (i8 & 4) != 0 ? true : z2, (i8 & 8) != 0 ? false : z3, (i8 & 16) != 0 ? 0 : i2, (i8 & 32) != 0 ? null : charSequence, (i8 & 64) != 0 ? 0 : i3, (i8 & 128) == 0 ? i4 : -1, (i8 & 256) != 0 ? null : bitmap, (i8 & 512) != 0 ? "" : str, (i8 & 1024) != 0 ? 0 : i5, (i8 & 2048) != 0 ? false : z4, (i8 & 4096) != 0 ? false : z5, (i8 & 8192) != 0 ? false : z6, (i8 & 16384) != 0 ? false : z7, (i8 & 32768) != 0 ? false : z8, (i8 & 65536) != 0 ? true : z9, (i8 & 131072) != 0 ? 0.0f : f, (i8 & 262144) != 0 ? ItemStatus.DEFAULT : itemStatus, (i8 & 524288) != 0 ? 0 : i6, (i8 & 1048576) == 0 ? f2 : 0.0f, (i8 & 2097152) != 0 ? 0 : i7, (i8 & 4194304) != 0 ? CornerTipType.NONE : cornerTipType, (i8 & 8388608) != 0 ? null : drawable);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public sl6(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, String str, int i5, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f, ItemStatus itemStatus, int i6, float f2, int i7, CornerTipType cornerTipType, Drawable drawable) {
        super(i, z, z2, z3, i2, charSequence, i3, i4, bitmap, i7);
        Intrinsics.checkNotNullParameter(str, "centerText");
        Intrinsics.checkNotNullParameter(itemStatus, "status");
        Intrinsics.checkNotNullParameter(cornerTipType, "cornerTipType");
        this.centerText = str;
        this.textColor = i5;
        this.isTopTipsShow = z4;
        this.isCornerTipsShow = z5;
        this.isDisableStyle = z6;
        this.isIconTopTipsShow = z7;
        this.isButtonBoxIconShow = z8;
        this.isIconColorAnimEnable = z9;
        this.oldLoadProgress = f;
        this.status = itemStatus;
        this.nonDefaultStatusIconResId = i6;
        this.loadProgress = f2;
        this.cornerTipType = cornerTipType;
        this.cornerDrawable = drawable;
    }
}
