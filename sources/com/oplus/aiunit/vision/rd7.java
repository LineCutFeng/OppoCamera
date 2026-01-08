package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExifInterfaceExt.kt */
/* loaded from: classes8.dex */
public final class rd7 extends Lambda implements Function0<String> {
    final /* synthetic */ String $userComment;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rd7(String str) {
        super(0);
        this.$userComment = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return if3.a("[parseTagFlags] Parse failed: ", this.$userComment, BaseDrawConfig.ELLIPSIS);
    }
}
