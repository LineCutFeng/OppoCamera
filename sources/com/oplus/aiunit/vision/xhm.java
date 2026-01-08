package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.TextView;
import com.coloros.gallery3d.R;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TintTextViewElement.kt */
/* loaded from: classes8.dex */
public final class xhm extends dk5 {
    public final TextView f;
    public final Lazy g;
    public final Lazy h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xhm(Context context, TextView textView, gnb gnb) {
        super(gnb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textView, "cancelButton");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        this.f = textView;
        this.g = LazyKt.lazy(new vhm(context, R.color.base_toolbar_title_color));
        this.h = LazyKt.lazy(new whm(context));
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final boolean c() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void d(float f) {
        this.f.setTextColor(((Number) this.g.getValue()).intValue());
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void e(float f) {
        this.f.setTextColor(((Number) this.h.getValue()).intValue());
    }
}
