package com.oplus.aiunit.vision;

import android.content.Intent;
import com.itgsa.opensdk.wm.SplitScreenParams;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SplitScreenParamsWrapper.kt */
/* loaded from: classes9.dex */
public final class e4l {

    /* renamed from: a  reason: collision with root package name */
    public static final a f3541a = new a(new SplitScreenParams.Builder());

    /* compiled from: SplitScreenParamsWrapper.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final SplitScreenParams.Builder f3542a;

        public a(SplitScreenParams.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            this.f3542a = builder;
        }

        public final SplitScreenParams.Builder a() {
            return this.f3542a;
        }

        public final a b(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            SplitScreenParams.Builder launchIntent = this.f3542a.setLaunchIntent(intent);
            Intrinsics.checkNotNullExpressionValue(launchIntent, "setLaunchIntent(...)");
            return new a(launchIntent);
        }

        public final void c(int i) {
            SplitScreenParams.Builder launchPosition = this.f3542a.setLaunchPosition(i);
            Intrinsics.checkNotNullExpressionValue(launchPosition, "setLaunchPosition(...)");
            new a(launchPosition);
        }

        public final a d() {
            SplitScreenParams.Builder selfSplit = this.f3542a.setSelfSplit();
            Intrinsics.checkNotNullExpressionValue(selfSplit, "setSelfSplit(...)");
            return new a(selfSplit);
        }
    }
}
