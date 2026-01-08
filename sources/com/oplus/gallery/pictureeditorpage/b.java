package com.oplus.gallery.pictureeditorpage;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.oplus.aiunit.vision.g42;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.xr4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CropImageFragment.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ BitmapFactory.Options $options;
    final /* synthetic */ Rect $rect;
    final /* synthetic */ CropImageFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(CropImageFragment cropImageFragment, Rect rect, BitmapFactory.Options options) {
        super(0);
        this.this$0 = cropImageFragment;
        this.$rect = rect;
        this.$options = options;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        StringBuilder sb = new StringBuilder("drawInTiles: crash file = ");
        que que = que.b;
        qlc qlc = this.this$0.i0;
        xr4.c(que, qlc != null ? qlc.w() : null, sb, " , rect = ");
        sb.append(this.$rect);
        sb.append(" , options = ");
        sb.append(g42.a(this.$options));
        kg8.G(3, "CropImageFragment", sb.toString());
    }
}
