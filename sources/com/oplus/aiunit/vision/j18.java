package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterVM.kt */
/* loaded from: classes10.dex */
public final class j18 extends Lambda implements Function0<String> {
    final /* synthetic */ Rect[] $faceList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j18(Rect[] rectArr) {
        super(0);
        this.$faceList = rectArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String str;
        StringBuilder sb = new StringBuilder("[detectFace] faceList:");
        Rect[] rectArr = this.$faceList;
        if (rectArr != null) {
            str = Arrays.toString(rectArr);
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        sb.append(str);
        return sb.toString();
    }
}
