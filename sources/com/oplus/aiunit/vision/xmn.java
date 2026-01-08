package com.oplus.aiunit.vision;

import android.view.View;
import androidx.constraintlayout.motion.widget.ViewTransition;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.kqh;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class xmn implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12192a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ xmn(Object obj, Serializable serializable, int i) {
        this.f12192a = i;
        this.b = obj;
        this.c = serializable;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        double d;
        boolean z2;
        boolean z3;
        boolean z4;
        qlc qlc;
        int i = this.f12192a;
        Serializable serializable = this.c;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ViewTransition) obj).lambda$applyTransition$0((View[]) serializable);
                return;
            default:
                kqh kqh = (kqh) obj;
                Ref.ObjectRef objectRef = (Ref.ObjectRef) serializable;
                Intrinsics.checkNotNullParameter(kqh, "this$0");
                Intrinsics.checkNotNullParameter(objectRef, "$task");
                rch rch = null;
                if (!kqh.h.compareAndSet(objectRef.element, null)) {
                    kg8.i("PresentationPlaybackViewModel", kqh.b.INSTANCE, 2);
                    return;
                }
                iqh iqh = kqh.m;
                if (!iqh.b.h()) {
                    gqh gqh = iqh.b;
                    int g = gqh.g();
                    AVController.d c = gqh.c();
                    boolean z5 = c.e;
                    long j = c.c;
                    long j2 = c.d;
                    boolean z6 = c.g;
                    boolean z7 = c.f;
                    int i2 = c.m;
                    if (i2 == 6 || i2 == 7) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i3 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
                    if (i3 <= 0) {
                        d = 0.0d;
                    } else if (j2 >= j) {
                        d = 1.0d;
                    } else {
                        d = ((double) j2) / ((double) j);
                    }
                    AVController.LoadingState loadingState = c.j;
                    if (loadingState == AVController.LoadingState.INIT || loadingState == AVController.LoadingState.LOADING) {
                        z3 = z;
                    } else {
                        if (i3 <= 0 || loadingState == AVController.LoadingState.FAILED) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        Integer value = kqh.c.z.f13742a.getValue();
                        if (value != null) {
                            qlc = kqh.d.invoke(value);
                            z3 = z;
                        } else {
                            z3 = z;
                            qlc = null;
                        }
                        boolean b = xlc.b(1024, qlc);
                        boolean b2 = xlc.b(8192, qlc);
                        if (b || b2 || z4) {
                            z2 = false;
                            rch = new rch(g, z6, z5, z7, j, d, z2, z3);
                        }
                    }
                    z2 = true;
                    rch = new rch(g, z6, z5, z7, j, d, z2, z3);
                }
                MutableLiveData<rch> mutableLiveData = kqh.f;
                if (!Intrinsics.areEqual(mutableLiveData.getValue(), rch)) {
                    mutableLiveData.postValue(rch);
                    return;
                }
                return;
        }
    }
}
