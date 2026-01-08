package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.manager.AppModule;
import com.oplus.aiunit.vision.t5h;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class f31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3944a;

    public /* synthetic */ f31(int i) {
        this.f3944a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3944a) {
            case 0:
                pi8.f = AppModule.c.INSTANCE;
                return;
            default:
                if (bq4.e("feature_is_support_senior_picked", false, 6)) {
                    t5h value = t5h.b.getValue();
                    value.getClass();
                    kg8.b("PickedDayTypesettingSelector", 3, "load.");
                    value.a(t5h.b.THREE_GRID);
                    value.a(t5h.b.FOUR_GRID);
                    value.a(t5h.b.SIX_GRID);
                    return;
                }
                return;
        }
    }
}
