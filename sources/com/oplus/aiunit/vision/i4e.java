package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class i4e implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Continuation<Boolean> f5343a;

    public i4e(SafeContinuation safeContinuation) {
        this.f5343a = safeContinuation;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        Result.Companion companion = Result.Companion;
        this.f5343a.resumeWith(Result.m99constructorimpl(Boolean.FALSE));
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Result.Companion companion = Result.Companion;
        this.f5343a.resumeWith(Result.m99constructorimpl(Boolean.TRUE));
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
    }
}
