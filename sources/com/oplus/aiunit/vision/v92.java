package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.oplus.aisubsystem.sdk.common.tasks.impl.OnTimeoutPendingResult;
import com.oplus.aiunit.vision.oyl;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;
import com.oplus.gallery.business_lib.ui.dialog.PhotoPresentGuideDialogBuilder;
import com.platform.usercenter.account.ams.broadcast.AcIDAccountOperateReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class v92 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11147a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v92(Object obj, int i) {
        this.f11147a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v26, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11147a) {
            case 0:
                BottomAppBar.a((View) this.b);
                return;
            case 1:
                OnTimeoutPendingResult.a((OnTimeoutPendingResult) this.b);
                return;
            case 2:
                PersonPetAlbumSetFragment personPetAlbumSetFragment = (PersonPetAlbumSetFragment) this.b;
                int i = PersonPetAlbumSetFragment.Q0;
                Intrinsics.checkNotNullParameter(personPetAlbumSetFragment, "this$0");
                vye M4 = personPetAlbumSetFragment.M4();
                if (M4 != null) {
                    PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = M4.u;
                    if (personPetAlbumSetHeaderView != null) {
                        personPetAlbumSetHeaderView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                    }
                    personPetAlbumSetFragment.O3().A(M4);
                    personPetAlbumSetFragment.O3().notifyDataSetChanged();
                    return;
                }
                return;
            case 3:
                PhotoPresentGuideDialogBuilder photoPresentGuideDialogBuilder = (PhotoPresentGuideDialogBuilder) this.b;
                PhotoPresentType[] photoPresentTypeArr = PhotoPresentGuideDialogBuilder.j;
                Intrinsics.checkNotNullParameter(photoPresentGuideDialogBuilder, "this$0");
                photoPresentGuideDialogBuilder.a();
                return;
            case 4:
                oyl.a.a((r52) this.b);
                return;
            case 5:
                es9 es9 = (es9) this.b;
                int i2 = es9.m;
                Intrinsics.checkNotNullParameter(es9, "this$0");
                jna jna = es9.e;
                if (jna != null) {
                    jna.f();
                    return;
                }
                return;
            case 6:
                ValueAnimator valueAnimator = (ValueAnimator) this.b;
                Intrinsics.checkNotNullParameter(valueAnimator, "$this_startAnimation");
                valueAnimator.start();
                return;
            case 7:
                ((zg6) this.b).J0();
                return;
            case 8:
                vhl vhl = (vhl) this.b;
                Intrinsics.checkNotNullParameter(vhl, "this$0");
                vhl.b.c();
                return;
            case 9:
                fx2 fx2 = (fx2) this.b;
                Intrinsics.checkNotNullParameter(fx2, "this$0");
                synchronized (fx2) {
                    if (fx2.d == 0) {
                        fx2.d = 1;
                        Unit unit = Unit.INSTANCE;
                        Function1<? super T, Unit> function1 = fx2.b;
                        if (function1 != 0) {
                            function1.invoke(fx2.f4319a);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 10:
                AcIDAccountOperateReceiver.b((Context) this.b);
                return;
            default:
                ((leo) this.b).a();
                return;
        }
    }
}
