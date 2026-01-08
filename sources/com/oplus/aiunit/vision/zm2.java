package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.SystemClock;
import android.view.Choreographer;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.apache.commons.io.FilenameUtils;

/* compiled from: CPUIdleDetector.kt */
/* loaded from: classes9.dex */
public final class zm2 {

    /* compiled from: CPUIdleDetector.kt */
    /* loaded from: classes9.dex */
    public static final class a implements Choreographer.FrameCallback {

        /* renamed from: a  reason: collision with root package name */
        public final int f13053a;
        public final long b;
        public final long c;
        public final Function0<Unit> d;
        public long f;
        public final long e = SystemClock.elapsedRealtime();
        public final ymi g = new ymi();

        /* compiled from: CPUIdleDetector.kt */
        /* renamed from: com.oplus.aiunit.vision.zm2$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0609a extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0609a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "doFrame. wait timeout. timeout=" + this.this$0.c;
            }
        }

        /* compiled from: CPUIdleDetector.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.IntRef $refreshRate;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref.IntRef intRef, a aVar) {
                super(0);
                this.$refreshRate = intRef;
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("doFrame. get stableRefreshRate(");
                sb.append(this.$refreshRate.element);
                sb.append(") successful! displayRefreshRate=");
                return kj1.a(sb, this.this$0.f13053a, FilenameUtils.EXTENSION_SEPARATOR);
            }
        }

        public a(int i, long j, long j2, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
            this.f13053a = i;
            this.b = j;
            this.c = j2;
            this.d = function0;
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x00ae  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x00b3  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x00ce  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00dd  */
        @Override // android.view.Choreographer.FrameCallback
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void doFrame(long r19) {
            /*
            // Method dump skipped, instructions count: 229
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zm2.a.doFrame(long):void");
        }
    }

    public static void a(Activity activity, long j, Function0 function0, int i) {
        long j2;
        long j3 = 0;
        if ((i & 2) != 0) {
            j2 = 0;
        } else {
            j2 = j;
        }
        if ((i & 4) != 0) {
            j3 = 1000;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
        Choreographer.getInstance().postFrameCallback(new a((int) activity.getWindowManager().getDefaultDisplay().getRefreshRate(), j2, j3, function0));
    }
}
