package com.oplus.gallery.sharepage.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.i6j;
import com.support.appcompat.R$attr;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RoundLinearLayout.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/RoundLinearLayout;", "Landroid/widget/LinearLayout;", "", "getRadius", "", "pos", "", "setCornerRadiusPos", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RoundLinearLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public final float f15502a;
    public final float[] b;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundLinearLayout(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final float getRadius() {
        int attrDimens;
        if (csd.b(37)) {
            attrDimens = COUIContextUtil.getAttrDimens(getContext(), R$attr.couiRoundCornerXL);
        } else if (csd.a() < 34 || csd.a() >= 37) {
            attrDimens = COUIContextUtil.getAttrDimens(getContext(), R$attr.couiRoundCornerXXL);
        } else {
            attrDimens = COUIContextUtil.getAttrDimens(getContext(), R$attr.couiRoundCornerL);
        }
        return (float) attrDimens;
    }

    public final void setCornerRadiusPos(int i) {
        float f = this.f15502a;
        float[] fArr = this.b;
        if (i == 1) {
            ArraysKt.fill(fArr, f, 0, 4);
            ArraysKt.fill(fArr, 0.0f, 4, 8);
        } else {
            ArraysKt___ArraysJvmKt.fill$default(fArr, f, 0, 0, 6, (Object) null);
        }
        setOutlineProvider(new i6j(this));
        setClipToOutline(true);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RoundLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new float[8];
        this.f15502a = getRadius();
    }
}
