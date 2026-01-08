package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuShareActionRule.kt */
/* loaded from: classes8.dex */
public final class jeg extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ qlc $mediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jeg(qlc qlc) {
        super(1);
        this.$mediaItem = qlc;
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        intent.setDataAndType(this.$mediaItem.e(), VideoUtils.VIDEO_UNSPECIFIED);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }
}
