package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.qqm;
import com.oplus.aiunit.vision.ypc;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HDRVideoTransformOperation.kt */
/* loaded from: classes8.dex */
public final class dm9 extends gxc<Unit> implements ypc.a {
    public WeakReference<Activity> i;
    public qlc j;
    public t5o k;
    public di5 l;
    public qqm m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dm9(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    public static void o(dm9 dm9, String str, gxc.c cVar, int i) {
        if ((i & 1) != 0) {
            str = "result_success";
        }
        if ((i & 4) != 0) {
            cVar = new gxc.c("success", null);
        }
        dm9.l(str, null, cVar, false);
        ypc.c().e(dm9);
        dm9.m = null;
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final void M0() {
        n();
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
            Object obj3 = map.get("video_item");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
            this.j = (qlc) obj3;
            Object obj4 = map.get("session");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.scheduler.session.WorkerSession");
            this.k = (t5o) obj4;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.o("HDRVideoTransformOperation", "onCheckAndPrepare :", r1);
            o(this, "result_failed", new gxc.c("failed_param_no_data", null), 10);
        }
        return Result.m106isSuccessimpl(obj);
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final boolean isActive() {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        WeakReference<Activity> weakReference = this.i;
        AppCompatActivity appCompatActivity = null;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityRef");
            weakReference = null;
        }
        Activity activity = weakReference.get();
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        }
        if (appCompatActivity == null || (lifecycle = appCompatActivity.getLifecycle()) == null || (currentState = lifecycle.getCurrentState()) == null) {
            return false;
        }
        return currentState.isAtLeast(Lifecycle.State.RESUMED);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.gxc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Unit j() {
        /*
            r8 = this;
            com.oplus.aiunit.vision.qlc r0 = r8.j
            boolean r0 = com.oplus.aiunit.vision.jkn.e(r0)
            com.oplus.aiunit.vision.qlc r1 = r8.j
            boolean r1 = com.oplus.aiunit.vision.jkn.d(r1)
            com.oplus.aiunit.vision.qlc r2 = r8.j
            boolean r2 = com.oplus.aiunit.vision.jkn.h(r2)
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L_0x002c
            if (r1 != 0) goto L_0x002c
            if (r2 != 0) goto L_0x002c
            com.oplus.aiunit.vision.qlc r5 = r8.j
            if (r5 == 0) goto L_0x0026
            boolean r5 = com.oplus.aiunit.vision.vlc.n(r5)
            if (r5 != r4) goto L_0x0026
            r5 = r4
            goto L_0x0027
        L_0x0026:
            r5 = r3
        L_0x0027:
            if (r5 == 0) goto L_0x002a
            goto L_0x002c
        L_0x002a:
            r5 = r3
            goto L_0x002d
        L_0x002c:
            r5 = r4
        L_0x002d:
            com.oplus.aiunit.vision.am9 r6 = new com.oplus.aiunit.vision.am9
            r6.<init>(r5, r0, r1, r2)
            java.lang.String r0 = "HDRVideoTransformOperation"
            r1 = 3
            com.oplus.aiunit.vision.kg8.c(r0, r1, r6)
            if (r5 == 0) goto L_0x00dc
            com.oplus.aiunit.vision.qlc r1 = r8.j     // Catch: Exception -> 0x00ce
            r2 = 0
            if (r1 == 0) goto L_0x0042
            com.oplus.aiunit.vision.fue r1 = r1.b     // Catch: Exception -> 0x00ce
            goto L_0x0043
        L_0x0042:
            r1 = r2
        L_0x0043:
            if (r1 != 0) goto L_0x0047
            goto L_0x00dc
        L_0x0047:
            java.lang.ref.WeakReference<android.app.Activity> r5 = r8.i     // Catch: Exception -> 0x00ce
            if (r5 != 0) goto L_0x0051
            java.lang.String r5 = "activityRef"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)     // Catch: Exception -> 0x00ce
            goto L_0x0052
        L_0x0051:
            r2 = r5
        L_0x0052:
            java.lang.Object r2 = r2.get()     // Catch: Exception -> 0x00ce
            android.app.Activity r2 = (android.app.Activity) r2     // Catch: Exception -> 0x00ce
            if (r2 != 0) goto L_0x005c
            goto L_0x00dc
        L_0x005c:
            com.oplus.aiunit.vision.t5o r5 = r8.k     // Catch: Exception -> 0x00ce
            if (r5 != 0) goto L_0x0062
            goto L_0x00dc
        L_0x0062:
            com.oplus.aiunit.vision.ypc r6 = com.oplus.aiunit.vision.ypc.c()     // Catch: Exception -> 0x00ce
            r6.d(r8)     // Catch: Exception -> 0x00ce
            com.oplus.aiunit.vision.qqm r6 = new com.oplus.aiunit.vision.qqm     // Catch: Exception -> 0x00ce
            com.oplus.gallery.framework.abilities.transform.TransformMode r7 = com.oplus.gallery.framework.abilities.transform.TransformMode.PUBLIC_DIR_MEDIA     // Catch: Exception -> 0x00ce
            r6.<init>(r2, r5, r7)     // Catch: Exception -> 0x00ce
            r8.m = r6     // Catch: Exception -> 0x00ce
            com.oplus.aiunit.vision.h6i$a r5 = new com.oplus.aiunit.vision.h6i$a     // Catch: Exception -> 0x00ce
            r5.<init>(r2, r4)     // Catch: Exception -> 0x00ce
            int r6 = com.oplus.gallery.basebiz.R$string.base_transforming_to_compatible_format     // Catch: Exception -> 0x00ce
            r5.i(r6)     // Catch: Exception -> 0x00ce
            r5.e(r3)     // Catch: Exception -> 0x00ce
            r6 = 17039360(0x1040000, float:2.424457E-38)
            java.lang.String r6 = r2.getString(r6)     // Catch: Exception -> 0x00ce
            com.oplus.aiunit.vision.nje r7 = new com.oplus.aiunit.vision.nje     // Catch: Exception -> 0x00ce
            r7.<init>(r8, r4)     // Catch: Exception -> 0x00ce
            r5.l(r6, r7)     // Catch: Exception -> 0x00ce
            com.oplus.aiunit.vision.di5 r6 = new com.oplus.aiunit.vision.di5     // Catch: Exception -> 0x00ce
            r6.<init>(r2, r5)     // Catch: Exception -> 0x00ce
            r8.l = r6     // Catch: Exception -> 0x00ce
            com.oplus.aiunit.vision.qlc r5 = r8.j     // Catch: Exception -> 0x00ce
            if (r5 == 0) goto L_0x009f
            boolean r5 = com.oplus.aiunit.vision.vlc.r(r5)     // Catch: Exception -> 0x00ce
            if (r5 != r4) goto L_0x009f
            r3 = r4
        L_0x009f:
            if (r3 == 0) goto L_0x00a4
            com.oplus.gallery.framework.abilities.transform.TransformType r3 = com.oplus.gallery.framework.abilities.transform.TransformType.OLIVE     // Catch: Exception -> 0x00ce
            goto L_0x00a6
        L_0x00a4:
            com.oplus.gallery.framework.abilities.transform.TransformType r3 = com.oplus.gallery.framework.abilities.transform.TransformType.HDR_VIDEO     // Catch: Exception -> 0x00ce
        L_0x00a6:
            com.oplus.aiunit.vision.qqm r4 = r8.m     // Catch: Exception -> 0x00ce
            if (r4 == 0) goto L_0x00dc
            com.oplus.aiunit.vision.fue[] r1 = new com.oplus.aiunit.vision.fue[]{r1}     // Catch: Exception -> 0x00ce
            java.util.List r1 = kotlin.collections.CollectionsKt.mutableListOf(r1)     // Catch: Exception -> 0x00ce
            com.oplus.aiunit.vision.cm9 r5 = new com.oplus.aiunit.vision.cm9     // Catch: Exception -> 0x00ce
            r5.<init>(r8, r2)     // Catch: Exception -> 0x00ce
            java.lang.String r2 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)     // Catch: Exception -> 0x00ce
            java.lang.String r2 = "paths"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)     // Catch: Exception -> 0x00ce
            com.oplus.aiunit.vision.lqm r2 = new com.oplus.aiunit.vision.lqm     // Catch: Exception -> 0x00ce
            r2.<init>(r3, r1, r5)     // Catch: Exception -> 0x00ce
            com.oplus.aiunit.vision.t5o r1 = r4.b     // Catch: Exception -> 0x00ce
            r1.h(r2)     // Catch: Exception -> 0x00ce
            goto L_0x00dc
        L_0x00ce:
            r1 = move-exception
            java.lang.String r2 = "submitConvertTask error"
            com.oplus.aiunit.vision.kg8.o(r0, r2, r1)
            com.oplus.aiunit.vision.ypc r0 = com.oplus.aiunit.vision.ypc.c()
            r0.e(r8)
        L_0x00dc:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dm9.j():java.lang.Object");
    }

    public final void n() {
        boolean z;
        TransformType transformType;
        uoa uoa;
        di5 di5 = this.l;
        if (di5 != null) {
            di5.b();
        }
        qlc qlc = this.j;
        if (qlc == null || !vlc.r(qlc)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            transformType = TransformType.OLIVE;
        } else {
            transformType = TransformType.HDR_VIDEO;
        }
        qqm qqm = this.m;
        if (qqm != null) {
            Intrinsics.checkNotNullParameter(transformType, "type");
            int i = qqm.c.f9117a[transformType.ordinal()];
            if (i == 1) {
                uoa uoa2 = qqm.g;
                if (uoa2 != null) {
                    uoa2.cancel();
                }
            } else if (i == 2) {
                uoa uoa3 = qqm.h;
                if (uoa3 != null) {
                    uoa3.cancel();
                }
            } else if (i == 3 && (uoa = qqm.i) != null) {
                uoa.cancel();
            }
        }
        o(this, "result_cancel", null, 14);
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
