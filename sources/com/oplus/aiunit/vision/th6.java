package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorErrorTrackHelper.kt */
/* loaded from: classes10.dex */
public final class th6 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $code;
    final /* synthetic */ int $enterType;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ String $msg;
    final /* synthetic */ int $pageId;
    final /* synthetic */ int $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public th6(int i, qlc qlc, int i2, int i3, String str, int i4) {
        super(1);
        this.$pageId = i;
        this.$mediaItem = qlc;
        this.$type = i2;
        this.$code = i3;
        this.$msg = str;
        this.$enterType = i4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x007b, code lost:
        if (r3 == null) goto L_0x007d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.gallery.foundation.tracing.track.SingleTrack r8) {
        /*
        // Method dump skipped, instructions count: 345
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.th6.invoke(com.oplus.gallery.foundation.tracing.track.SingleTrack):void");
    }
}
