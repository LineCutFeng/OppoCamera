package com.oplus.aiunit.vision;

import android.app.Activity;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SwipeBlockingUtil.kt */
/* loaded from: classes11.dex */
public final class nkl {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList f7635a = new ArrayList();

    @JvmStatic
    public static final synchronized void a(Activity activity) {
        synchronized (nkl.class) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Result.Companion companion = Result.Companion;
            activity.getWindow().getDecorView().setSystemGestureExclusionRects(CollectionsKt.emptyList());
            Throwable r3 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
            if (r3 != null) {
                kg8.K("SystemGestureExclusion", "clearSystemGestureExclusionRect, e:", r3);
            }
        }
    }
}
