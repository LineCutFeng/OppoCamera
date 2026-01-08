package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeUtils.kt */
/* loaded from: classes10.dex */
public final class p6 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ int $shadowMargin;
    final /* synthetic */ int $viewHeight;
    final /* synthetic */ int $viewLeft;
    final /* synthetic */ int $viewTop;
    final /* synthetic */ int $viewWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p6(int i, int i2, int i3, int i4, int i5, Bitmap bitmap) {
        super(0);
        this.$viewLeft = i;
        this.$viewTop = i2;
        this.$viewWidth = i3;
        this.$shadowMargin = i4;
        this.$viewHeight = i5;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("cropBitmapFromView: viewLeft = ");
        sb.append(this.$viewLeft);
        sb.append(" , viewTop = ");
        sb.append(this.$viewTop);
        sb.append(" , viewWidth = ");
        sb.append(this.$viewWidth);
        sb.append(" , shadowMargin =");
        sb.append(this.$shadowMargin);
        sb.append(", viewHeight = ");
        sb.append(this.$viewHeight);
        sb.append(" , bitmap width = ");
        mqa.a(this.$bitmap, sb, " , height = ");
        sb.append(this.$bitmap.getHeight());
        return sb.toString();
    }
}
