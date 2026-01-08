package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.gallery.foundation.ui.split.a;
import com.oplus.gallery.opensdk.wm.ActivityMultiWindowAllowanceObserverWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class cvj implements LifecycleEventObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f3010a;

    public /* synthetic */ cvj(a aVar) {
        this.f3010a = aVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        boolean z;
        a aVar = this.f3010a;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        if (event.compareTo(Lifecycle.Event.ON_START) < 0 || event.compareTo(Lifecycle.Event.ON_STOP) >= 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (!aVar.c) {
                try {
                    Result.Companion companion = Result.Companion;
                    synchronized (aVar) {
                        if (aVar.a(aVar.f14014a)) {
                            aVar.c = true;
                            long currentTimeMillis = System.currentTimeMillis();
                            tdd tdd = (tdd) aVar.f.getValue();
                            if (tdd != null) {
                                tdd.c(aVar.f14014a, (ActivityMultiWindowAllowanceObserverWrapper) aVar.e.getValue());
                            }
                            kg8.i("SelfSplitter", new evj(currentTimeMillis), 2);
                        }
                    }
                    Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m99constructorimpl(ResultKt.createFailure(th));
                }
            }
        } else if (aVar.c) {
            aVar.f();
        }
    }
}
