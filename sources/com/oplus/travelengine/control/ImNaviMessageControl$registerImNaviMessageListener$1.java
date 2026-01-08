package com.oplus.travelengine.control;

import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.tye;
import com.oplus.travelengine.IImNaviMessageListener;
import com.oplus.travelengine.common.entity.ImNaviMessageDetails;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImNaviMessageControl.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/oplus/travelengine/control/ImNaviMessageControl$registerImNaviMessageListener$1", "Lcom/oplus/travelengine/IImNaviMessageListener$Stub;", "", "code", "Lcom/oplus/travelengine/common/entity/ImNaviMessageDetails;", "details", "", "onImNaviMessage", "sdk_standardRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ImNaviMessageControl$registerImNaviMessageListener$1 extends IImNaviMessageListener.Stub {
    final /* synthetic */ fra $listener;

    /* compiled from: ImNaviMessageControl.kt */
    /* loaded from: classes4.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $code;
        final /* synthetic */ ImNaviMessageDetails $details;
        final /* synthetic */ fra $listener;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fra fra, int i, ImNaviMessageDetails imNaviMessageDetails) {
            super(0);
            this.$listener = fra;
            this.$code = i;
            this.$details = imNaviMessageDetails;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$listener.a();
        }
    }

    public ImNaviMessageControl$registerImNaviMessageListener$1(fra fra) {
        this.$listener = fra;
    }

    @Override // com.oplus.travelengine.IImNaviMessageListener
    public void onImNaviMessage(int i, ImNaviMessageDetails imNaviMessageDetails) {
        Intrinsics.checkNotNullParameter(imNaviMessageDetails, "details");
        a aVar = new a(this.$listener, i, imNaviMessageDetails);
        Intrinsics.checkNotNullParameter(aVar, "block");
        new Handler(Looper.getMainLooper()).post(new tye(1, aVar));
    }
}
