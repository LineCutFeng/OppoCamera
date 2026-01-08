package com.oplus.gallery.standard_lib.ui.prompt;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActionTopTipView.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/prompt/ActionTopTipView;", "Lcom/oplus/gallery/standard_lib/ui/prompt/AdditionTopTipView;", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public abstract class ActionTopTipView extends AdditionTopTipView {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActionTopTipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0, 0, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (getAlpha() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActionTopTipView(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2, int i3) {
        super(context, attributeSet, i, i2, i3);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
