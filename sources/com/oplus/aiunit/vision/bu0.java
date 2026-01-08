package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import java.util.Set;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class bu0 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2520a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bu0(Object obj, int i) {
        this.f2520a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f2520a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return !((Set) obj2).contains(Integer.valueOf(((xt0) obj).f12256a));
            default:
                ee6 ee6 = (ee6) obj2;
                IBaseClip iBaseClip = (IBaseClip) obj;
                ee6.getClass();
                long inPoint = iBaseClip.getInPoint();
                ch6 ch6 = ee6.f;
                if (inPoint > ch6.B() || iBaseClip.getOutPoint() < ch6.B()) {
                    return false;
                }
                return true;
        }
    }
}
