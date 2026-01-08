package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseTrackHelper.kt */
/* loaded from: classes9.dex */
public final class o63 {

    /* compiled from: CardCaseTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ boolean $isFromSetting;
        final /* synthetic */ boolean $open;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2) {
            super(1);
            this.$open = z;
            this.$isFromSetting = z2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
            invoke(singleTrack);
            return Unit.INSTANCE;
        }

        public final void invoke(SingleTrack singleTrack) {
            Intrinsics.checkNotNullParameter(singleTrack, "it");
            StringBuilder sb = new StringBuilder();
            boolean z = this.$open;
            boolean z2 = this.$isFromSetting;
            sb.append(z ? "1" : "0");
            if (!z2) {
                sb.append("1");
            }
            Unit unit = Unit.INSTANCE;
            singleTrack.putProperty("cardcase", sb.toString());
            singleTrack.save();
        }
    }

    public static void a(String str, @WorkerThread Function1 function1) {
        ynm.c(kom.b, str, "2006002", null, false, function1, 12);
    }

    @JvmStatic
    public static final void b(boolean z, boolean z2) {
        ynm.c(kom.b, "2006003001", "2006003", null, false, new a(z, z2), 12);
    }
}
