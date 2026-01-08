package com.oplus.aiunit.vision;

import android.app.Activity;
import android.net.Uri;
import com.oplus.aiunit.vision.gxc;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OpenInSystemPlayerOperation.kt */
/* loaded from: classes8.dex */
public final class gde extends gxc<Unit> {
    public WeakReference<Activity> i;
    public long j;
    public Uri k;

    /* compiled from: OpenInSystemPlayerOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $error;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$error = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare error : " + this.$error;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gde(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Map<String, Object> map = this.b;
            Object obj2 = map.get("activity");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.ref.WeakReference<android.app.Activity>");
            this.i = (WeakReference) obj2;
            Object obj3 = map.get("current_play_time");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Long");
            this.j = ((Long) obj3).longValue();
            Object obj4 = map.get("video_uri");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type android.net.Uri");
            this.k = (Uri) obj4;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.s("OpenInSystemPlayerOperation", 3, null, new a(r1), 4);
            gxc.m(this, "result_failed", null, new gxc.c("failed_param_no_data", null), false, 10);
        }
        return Result.m106isSuccessimpl(obj);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Can't wrap try/catch for region: R(8:9|(2:14|(2:26|27)(1:18))(1:13)|19|37|20|23|(1:25)|27) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x009b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x009c, code lost:
        r1 = kotlin.Result.Companion;
        r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    @Override // com.oplus.aiunit.vision.gxc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Unit j() {
        /*
        // Method dump skipped, instructions count: 283
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gde.j():java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
