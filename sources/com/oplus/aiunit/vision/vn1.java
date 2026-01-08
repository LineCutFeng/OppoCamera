package com.oplus.aiunit.vision;

import android.content.Intent;
import android.view.Display;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseClient;
import com.oplus.aiunit.aikit.base.callback.InnerCallback;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class vn1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11336a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vn1(AcAccountScheduler acAccountScheduler, String str, String str2, AcCallback acCallback, Function1 function1) {
        this.f11336a = 2;
        this.b = acAccountScheduler;
        this.e = str;
        this.c = str2;
        this.d = acCallback;
        this.f = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11336a;
        Object obj = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        switch (i) {
            case 0:
                BaseClient.c((BaseClient) obj5, obj, (InnerCallback) obj4, (String) obj3, (Ref.ObjectRef) obj2);
                return;
            case 1:
                View view = (View) obj5;
                cla cla = (cla) obj;
                Intent intent = (Intent) obj4;
                Display display = (Display) obj3;
                FragmentActivity fragmentActivity = (FragmentActivity) obj2;
                Intrinsics.checkNotNullParameter(view, "$rootView");
                Intrinsics.checkNotNullParameter(cla, "$this_switchActivityDisplayIfNeeded");
                Intrinsics.checkNotNullParameter(intent, "$intent");
                Intrinsics.checkNotNullParameter(display, "$display");
                Intrinsics.checkNotNullParameter(fragmentActivity, "$activity");
                view.postOnAnimation(new inj(0, cla, intent, display, fragmentActivity));
                return;
            default:
                AcAccountScheduler.executeAsync$lambda$0((AcAccountScheduler) obj5, (String) obj3, (String) obj, (AcCallback) obj4, (Function1) obj2);
                return;
        }
    }

    public /* synthetic */ vn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f11336a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
