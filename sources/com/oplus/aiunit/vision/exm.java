package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelCoverSelectPluginSupportCheckStrategy.kt */
/* loaded from: classes9.dex */
public final class exm extends tp4 {

    /* compiled from: TravelCoverSelectPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckCondition. feature is support flash selection: " + this.$it;
        }
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        boolean d = bq4.d("feature_is_support_travel_cover_selection", true, false);
        kg8.c("TravelCoverSelectFeatureInterceptor", 3, new a(d));
        return d;
    }
}
