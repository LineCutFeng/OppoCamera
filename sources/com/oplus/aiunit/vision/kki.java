package com.oplus.aiunit.vision;

import androidx.activity.result.ActivityResult;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleBinViewAction.kt */
/* loaded from: classes8.dex */
public final class kki extends Lambda implements Function0<String> {
    final /* synthetic */ ActivityResult $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kki(ActivityResult activityResult) {
        super(0);
        this.$result = activityResult;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "startRecyclerAlbum resultCode:" + this.$result.getResultCode();
    }
}
