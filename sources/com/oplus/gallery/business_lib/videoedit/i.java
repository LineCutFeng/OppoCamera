package com.oplus.gallery.business_lib.videoedit;

import com.meicam.sdk.NvsAVFileInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoEditSpecEngine.kt */
/* loaded from: classes8.dex */
public final class i extends Lambda implements Function0<String> {
    final /* synthetic */ NvsAVFileInfo $this_toNvsFileInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(NvsAVFileInfo nvsAVFileInfo) {
        super(0);
        this.$this_toNvsFileInfo = nvsAVFileInfo;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[toNvsFileInfo] videoStreamCount is invalid: " + this.$this_toNvsFileInfo.getVideoStreamCount();
    }
}
