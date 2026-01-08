package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import com.oplus.aiunit.vision.gxc;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HEIFImageTransformOperation.kt */
/* loaded from: classes8.dex */
public final class mm9 extends gxc<Unit> {
    public WeakReference<Activity> i;
    public qlc j;
    public t5o k;
    public h6i l;
    public boolean m;
    public final ncc n = new ncc(this, 2);
    public final km9 o = new km9(this);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mm9(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
        this.m = true;
        l("result_cancel", null, new gxc.c(TrackHelper.KEY_CANCEL, null), false);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "transform_format";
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
            Object obj3 = map.get("img_item");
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
            gxc.m(this, "result_failed", null, wv4.a("HEIFImageTransformOperation", "onCheckAndPrepare :", r1, "failed_param_no_data", null), false, 10);
        }
        return Result.m106isSuccessimpl(obj);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        this.e.postDelayed(this.n, 500);
        t5o t5o = this.k;
        if (t5o != null) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            t5o.i(new cx9(context, this.j, this.o), null);
        }
        return Unit.INSTANCE;
    }
}
