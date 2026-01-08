package com.oplus.aiunit.eraser.client;

import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.eraser.client.SegmentationClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SegmentationClient$SegAction$run$1 extends IAIMessenger.Stub {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SegmentationClient f1664a;
    public final /* synthetic */ SegmentationClient.SegAction b;

    public SegmentationClient$SegAction$run$1(SegmentationClient segmentationClient, SegmentationClient.SegAction segAction) {
        this.f1664a = segmentationClient;
        this.b = segAction;
    }

    @Override // com.oplus.aiunit.core.callback.IAIMessenger
    public int send(FramePackage framePackage) {
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        SegmentationClient segmentationClient = this.f1664a;
        SegmentationCallback callback = this.b.getCallback();
        Intrinsics.checkNotNull(callback);
        SegmentationClient.access$dispatch(segmentationClient, callback, framePackage);
        return ErrorCode.kErrorNone.value();
    }
}
