package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.gallery.basebiz.uikit.animation.expandable.ViewHolderStateOperator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: ViewHolderStateOperator.kt */
@SourceDebugExtension({"SMAP\nViewHolderStateOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewHolderStateOperator.kt\ncom/oplus/gallery/basebiz/uikit/animation/expandable/ViewHolderStateOperator$createClipOutlineProvider$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,215:1\n260#2:216\n262#2,2:217\n*S KotlinDebug\n*F\n+ 1 ViewHolderStateOperator.kt\ncom/oplus/gallery/basebiz/uikit/animation/expandable/ViewHolderStateOperator$createClipOutlineProvider$1\n*L\n107#1:216\n108#1:217,2\n*E\n"})
/* loaded from: classes8.dex */
public final class imn extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f5557a;
    public final /* synthetic */ ViewHolderStateOperator b;
    public final /* synthetic */ int c;

    public imn(float f, ViewHolderStateOperator viewHolderStateOperator, int i) {
        this.f5557a = f;
        this.b = viewHolderStateOperator;
        this.c = i;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        float abs = Math.abs(view.getTranslationY() - this.f5557a);
        this.b.getClass();
        int roundToInt = MathKt.roundToInt(((float) (this.c - view.getTop())) - abs);
        boolean z3 = true;
        int i = 0;
        if (roundToInt > view.getHeight()) {
            outline.setRect(0, 0, 0, 0);
            z = false;
        } else {
            if (roundToInt < 0 || roundToInt > view.getHeight()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                outline.setRect(0, roundToInt, view.getWidth(), view.getHeight());
            } else {
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
            }
            z = true;
        }
        if (view.getVisibility() != 0) {
            z3 = false;
        }
        if (z3 != z) {
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }
}
