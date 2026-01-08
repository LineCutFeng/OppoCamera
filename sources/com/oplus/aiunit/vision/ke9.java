package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class ke9 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $it;
    final /* synthetic */ long $st;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ke9(Bitmap bitmap, long j) {
        super(0);
        this.$it = bitmap;
        this.$st = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[createExitTransitionBitmap] result=");
        sb.append(this.$it);
        sb.append(", size=[");
        mqa.a(this.$it, sb, ", ");
        rpb.a(this.$it, sb, "], cost=");
        long j = this.$st;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, " ms.");
    }
}
