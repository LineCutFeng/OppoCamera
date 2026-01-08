package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.Display;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.tbl.exoplayer2.source.MediaLoadData;
import com.oplus.tbl.exoplayer2.source.MediaSource;
import com.oplus.tbl.exoplayer2.source.MediaSourceEventListener;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler$executeAsyncImpl$innerCallback$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class inj implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5566a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ inj(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f5566a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Unit unit;
        ComponentName componentName;
        int i = this.f5566a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i) {
            case 0:
                cla cla = (cla) obj4;
                Intent intent = (Intent) obj3;
                Display display = (Display) obj2;
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                Intrinsics.checkNotNullParameter(cla, "$this_switchActivityDisplayIfNeeded");
                Intrinsics.checkNotNullParameter(intent, "$intent");
                Intrinsics.checkNotNullParameter(display, "$display");
                Intrinsics.checkNotNullParameter(fragmentActivity, "$activity");
                ActivityOptions makeBasic = ActivityOptions.makeBasic();
                makeBasic.setLaunchDisplayId(display.getDisplayId());
                Bundle bundle = makeBasic.toBundle();
                PhotoInputArgumentsViewModel.c value = ((PhotoViewModel) cla.B0()).J().n.getValue();
                if (value == null || (componentName = value.n) == null) {
                    unit = null;
                } else {
                    Intent intent2 = new Intent();
                    intent2.setComponent(componentName);
                    intent2.setFlags(65536);
                    intent2.addFlags(270532608);
                    fragmentActivity.startActivity(intent2, bundle);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kg8.i("SectionExt", knj.INSTANCE, 2);
                }
                ((PhotoViewModel) cla.B0()).I().q = true;
                intent.removeExtra("com.oplus.camera.inputtoken");
                intent.removeExtra("isActivityTransparent");
                intent.setFlags(65536);
                intent.addFlags(603979776);
                PhotoInputArgumentsViewModel.n(((PhotoViewModel) cla.B0()).J(), intent, null, 2);
                fragmentActivity.startActivity(new Intent(intent), bundle);
                return;
            case 1:
                MediaSourceEventListener.EventDispatcher.d((MediaSourceEventListener.EventDispatcher) obj4, (MediaSourceEventListener) obj3, (MediaSource.MediaPeriodId) obj2, (MediaLoadData) obj);
                return;
            default:
                AcAccountScheduler.executeAsyncImpl$lambda$1((AcAccountScheduler) obj4, (String) obj3, (Function1) obj2, (AcAccountScheduler$executeAsyncImpl$innerCallback$1) obj);
                return;
        }
    }
}
