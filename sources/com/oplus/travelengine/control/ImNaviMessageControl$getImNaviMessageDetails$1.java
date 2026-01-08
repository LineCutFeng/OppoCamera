package com.oplus.travelengine.control;

import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.fx2;
import com.oplus.aiunit.vision.tye;
import com.oplus.travelengine.IImNaviMessageListener;
import com.oplus.travelengine.common.entity.ImNaviMessageDetails;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImNaviMessageControl.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/oplus/travelengine/control/ImNaviMessageControl$getImNaviMessageDetails$1", "Lcom/oplus/travelengine/IImNaviMessageListener$Stub;", "", "code", "Lcom/oplus/travelengine/common/entity/ImNaviMessageDetails;", "details", "", "onImNaviMessage", "sdk_standardRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ImNaviMessageControl$getImNaviMessageDetails$1 extends IImNaviMessageListener.Stub {
    final /* synthetic */ fx2<fra> $reference;

    /* compiled from: ImNaviMessageControl.kt */
    /* loaded from: classes4.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $code;
        final /* synthetic */ ImNaviMessageDetails $details;
        final /* synthetic */ fx2<fra> $reference;

        /* compiled from: ImNaviMessageControl.kt */
        /* renamed from: com.oplus.travelengine.control.ImNaviMessageControl$getImNaviMessageDetails$1$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C1060a extends Lambda implements Function1<fra, Unit> {
            final /* synthetic */ int $code;
            final /* synthetic */ ImNaviMessageDetails $details;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1060a(int i, ImNaviMessageDetails imNaviMessageDetails) {
                super(1);
                this.$code = i;
                this.$details = imNaviMessageDetails;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(fra fra) {
                invoke(fra);
                return Unit.INSTANCE;
            }

            public final void invoke(fra fra) {
                if (fra != null) {
                    fra.a();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fx2<fra> fx2, int i, ImNaviMessageDetails imNaviMessageDetails) {
            super(0);
            this.$reference = fx2;
            this.$code = i;
            this.$details = imNaviMessageDetails;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$reference.a(new C1060a(this.$code, this.$details), false);
        }
    }

    public ImNaviMessageControl$getImNaviMessageDetails$1(fx2<fra> fx2) {
        this.$reference = fx2;
    }

    @Override // com.oplus.travelengine.IImNaviMessageListener
    public void onImNaviMessage(int i, ImNaviMessageDetails imNaviMessageDetails) {
        Intrinsics.checkNotNullParameter(imNaviMessageDetails, "details");
        a aVar = new a(this.$reference, i, imNaviMessageDetails);
        Intrinsics.checkNotNullParameter(aVar, "block");
        new Handler(Looper.getMainLooper()).post(new tye(1, aVar));
    }
}
