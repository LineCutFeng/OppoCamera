package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoMosaicEngineImpl.kt */
/* loaded from: classes10.dex */
public final class zf1 extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $bestRect;
    final /* synthetic */ ArrayList<Rect> $rects;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zf1(Rect rect, ArrayList<Rect> arrayList) {
        super(0);
        this.$bestRect = rect;
        this.$rects = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("splitBestRectToSquares bestRect:");
        sb.append(this.$bestRect);
        sb.append(",h:");
        sb.append(this.$bestRect.height());
        sb.append(",w:");
        sb.append(this.$bestRect.width());
        sb.append(", count:");
        return z53.b(this.$rects, sb);
    }
}
