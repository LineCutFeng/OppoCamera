package com.oplus.aiunit.vision;

import android.content.Context;

/* compiled from: RestrictWatermarkMetadataRequest.kt */
/* loaded from: classes9.dex */
public final class x2j extends nm4 {
    public final /* synthetic */ y2j g;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x2j(Context context, y2j y2j) {
        super(context, "last_time_request_restrict", 14400000, false, null, 24);
        this.g = y2j;
    }

    @Override // com.oplus.aiunit.vision.nm4, com.oplus.aiunit.vision.lom
    public final boolean b() {
        if (!this.g.b) {
            return true;
        }
        return super.b();
    }
}
