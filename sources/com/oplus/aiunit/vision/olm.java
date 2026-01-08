package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.glm;
import com.oplus.nearx.track.internal.record.TrackBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;

/* compiled from: TrackApi.kt */
/* loaded from: classes11.dex */
public final class olm extends Lambda implements Function5<TrackBean, Integer, Boolean, Boolean, Integer, Unit> {
    final /* synthetic */ glm.e $callBack;
    final /* synthetic */ String $eventGroup;
    final /* synthetic */ String $eventId;
    final /* synthetic */ glm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public olm(glm glm, glm.e eVar, String str, String str2) {
        super(5);
        this.this$0 = glm;
        this.$eventGroup = str;
        this.$eventId = str2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(TrackBean trackBean, Integer num, Boolean bool, Boolean bool2, Integer num2) {
        invoke(trackBean, num.intValue(), bool.booleanValue(), bool2.booleanValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008d, code lost:
        if (r11.isConnected() != false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0104, code lost:
        if (r0.isConnected() != false) goto L_0x010d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0099  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.nearx.track.internal.record.TrackBean r18, int r19, boolean r20, boolean r21, int r22) {
        /*
        // Method dump skipped, instructions count: 301
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.olm.invoke(com.oplus.nearx.track.internal.record.TrackBean, int, boolean, boolean, int):void");
    }
}
