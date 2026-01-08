package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class c5d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MosaicSection f2651a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ Rect c;

    public /* synthetic */ c5d(MosaicSection mosaicSection, Rect rect, Rect rect2) {
        this.f2651a = mosaicSection;
        this.b = rect;
        this.c = rect2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
        MosaicSection mosaicSection = this.f2651a;
        Intrinsics.checkNotNullParameter(mosaicSection, "this$0");
        Rect rect = this.b;
        Intrinsics.checkNotNullParameter(rect, "$beginMargins");
        Rect rect2 = this.c;
        Intrinsics.checkNotNullParameter(rect2, "$endMargins");
        Intrinsics.checkNotNullParameter(valueAnimator, "anim");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        mosaicSection.getClass();
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        Rect rect3 = new Rect((int) ((((float) (rect2.left - i)) * floatValue) + ((float) i)), (int) ((((float) (rect2.top + (-i2))) * floatValue) + ((float) i2)), (int) ((((float) (rect2.right - i3)) * floatValue) + ((float) i3)), (int) ((((float) (rect2.bottom - i4)) * floatValue) + ((float) i4)));
        EditorLinearListView editorLinearListView = mosaicSection.Y;
        if (editorLinearListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lvMosaicStyles");
            editorLinearListView = null;
        }
        MosaicSection.Z0(editorLinearListView, rect3);
    }
}
