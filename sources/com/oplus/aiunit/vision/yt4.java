package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Display;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ContextExt.kt */
@SourceDebugExtension({"SMAP\nContextExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextExt.kt\ncom/oplus/gallery/foundation/util/ext/ContextExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n1#2:165\n*E\n"})
/* loaded from: classes9.dex */
public final class yt4 {
    public static final boolean a(Activity activity) {
        boolean z;
        if (activity == null || activity.isFinishing()) {
            z = false;
        } else {
            z = true;
        }
        if (!z || activity.isDestroyed()) {
            return true;
        }
        return false;
    }

    public static final boolean b(Context context) {
        if (!(context instanceof Activity) || !a((Activity) context)) {
            return false;
        }
        return true;
    }

    public static final boolean c(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(context, "<this>");
        Display display = context.getDisplay();
        if (display != null) {
            i = display.getDisplayId();
        } else {
            i = 0;
        }
        if (i == 0) {
            return true;
        }
        return false;
    }

    public static final void d(Context context, Intent intent) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        try {
            Result.Companion companion = Result.Companion;
            context.startActivity(intent);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            n4c.b(r2, new StringBuilder("safeStartActivity, e = "), "ContextExt", null);
        }
    }

    public static final void e(BaseActivity baseActivity, Intent intent, Bundle bundle) {
        Object obj;
        Intrinsics.checkNotNullParameter(baseActivity, "<this>");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        try {
            Result.Companion companion = Result.Companion;
            baseActivity.startActivity(intent, bundle);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            n4c.b(r1, new StringBuilder("safeStartActivity, e = "), "ContextExt", null);
        }
    }
}
