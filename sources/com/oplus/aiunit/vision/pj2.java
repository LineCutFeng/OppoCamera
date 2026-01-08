package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.coui.appcompat.card.COUICardButtonPreference;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import com.oplus.aisubsystem.sdk.common.tasks.impl.OnExceptionPendingResult;
import com.oplus.aiunit.vision.gsi;
import com.oplus.aiunit.vision.ni6;
import com.oplus.gallery.photoeditor.renderer.RendererAdapter;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class pj2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8524a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pj2(int i, Object obj, Object obj2) {
        this.f8524a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8524a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                COUICardButtonPreference.b((COUICardButtonPreference) obj2, (TextView) obj);
                return;
            case 1:
                OnExceptionPendingResult.a((Task) obj2, (OnExceptionPendingResult) obj);
                return;
            case 2:
                Function1 function1 = (Function1) obj2;
                RendererAdapter rendererAdapter = (RendererAdapter) obj;
                Set<seb> set = RendererAdapter.j;
                Intrinsics.checkNotNullParameter(function1, "$func");
                Intrinsics.checkNotNullParameter(rendererAdapter, "this$0");
                function1.invoke((sb5) rendererAdapter.c.getValue());
                gsi.b bVar = gsi.d;
                ((sb5) rendererAdapter.c.getValue()).e(null);
                return;
            default:
                re9 re9 = (re9) obj2;
                Intrinsics.checkNotNullParameter(re9, "$it");
                fw4.g(null, new ni6.e(re9, (Function1) obj), 3);
                return;
        }
    }
}
