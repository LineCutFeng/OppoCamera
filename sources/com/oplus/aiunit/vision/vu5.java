package com.oplus.aiunit.vision;

import android.view.DragEvent;
import android.view.SurfaceControl;
import android.view.View;
import androidx.core.app.NotificationCompat;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DragEventProxy.kt */
/* loaded from: classes9.dex */
public final class vu5 implements View.OnDragListener {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Unit> f11421a;
    public final Function0<Unit> b;
    public final Function1<Boolean, Unit> c;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public vu5(Function0<Unit> function0, Function0<Unit> function02, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function0, "onStarted");
        Intrinsics.checkNotNullParameter(function02, "onDrop");
        Intrinsics.checkNotNullParameter(function1, "onEnded");
        this.f11421a = function0;
        this.b = function02;
        this.c = function1;
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(dragEvent, NotificationCompat.CATEGORY_EVENT);
        int action = dragEvent.getAction();
        if (action != 1) {
            if (action == 3) {
                this.b.invoke();
            } else if (action == 4) {
                this.c.invoke(Boolean.valueOf(dragEvent.getResult()));
                try {
                    Result.Companion companion = Result.Companion;
                    SurfaceControl a2 = xu5.a(dragEvent);
                    if (a2 != null) {
                        a2.release();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    obj = Result.m99constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m102exceptionOrNullimpl(obj) != null) {
                    kg8.o("DragEventProxy", "<onDrag> drag finish, but release surface fail!", null);
                }
            }
            return false;
        }
        this.f11421a.invoke();
        return true;
    }
}
