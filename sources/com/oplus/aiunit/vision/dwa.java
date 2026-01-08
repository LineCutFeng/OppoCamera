package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceTracker.kt */
/* loaded from: classes10.dex */
public final class dwa {

    /* compiled from: ImageQualityEnhanceTracker.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[trackExitImageQualityEnhanceEvent] exec.";
        }
    }

    /* compiled from: ImageQualityEnhanceTracker.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ cwa $info;
        final /* synthetic */ boolean $isSaveAction;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cwa cwa, boolean z) {
            super(1);
            this.$info = cwa;
            this.$isSaveAction = z;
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
            singleTrack.putProperty("img_wh", Long.valueOf(this.$info.b));
            singleTrack.putProperty("time", Long.valueOf(this.$info.c));
            singleTrack.putProperty("is_save", Boolean.valueOf(this.$isSaveAction));
            singleTrack.putProperty("etype", Integer.valueOf(this.$info.d));
            singleTrack.putProperty("type", 2);
            singleTrack.save();
        }
    }

    @JvmStatic
    public static final void a(qlc qlc, cwa cwa, iva iva) {
        String str;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        if (iva != null) {
            i2 = iva.b;
            int i3 = iva.c;
            if (i3 > 0) {
                i = EditExceptionType.CLOUD_EXCEPTION.ordinal();
            } else if (i2 > 0) {
                i = EditExceptionType.AIUNIT_EXCEPTION.ordinal();
            } else {
                return;
            }
            if (i3 > 0) {
                i2 = i3;
            } else if (i2 <= 0) {
                return;
            }
            str = iva.d;
            if (str == null) {
                str = "";
            }
        } else {
            i = EditExceptionType.AIUNIT_EXCEPTION.ordinal();
            i2 = -1;
            str = "AIUNIT_EXCEPTION";
        }
        if (cwa != null) {
            sh6.a(i, i2, str, cwa.f3019a, qlc);
        }
    }

    @JvmStatic
    public static final void b(cwa cwa, boolean z) {
        kg8.c("ImageQualityEnhanceTracker", 3, a.INSTANCE);
        if (cwa != null && cwa.e >= 1) {
            ynm.c(kom.b, "2006025040", "2006025", null, false, new b(cwa, z), 12);
        }
    }
}
