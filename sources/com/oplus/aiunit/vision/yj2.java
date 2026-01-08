package com.oplus.aiunit.vision;

import com.coui.appcompat.chip.COUICheckableGroup;
import com.coui.appcompat.chip.COUIChipGroup;
import com.oplus.aiunit.vision.jle;
import java.util.Set;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class yj2 implements COUICheckableGroup.OnCheckedStateChangeListener, haa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f12572a;

    public /* synthetic */ yj2(Object obj) {
        this.f12572a = obj;
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.z5.invoke$lambda$0((jle) this.f12572a);
    }

    @Override // com.coui.appcompat.chip.COUICheckableGroup.OnCheckedStateChangeListener
    public final void onCheckedStateChanged(Set set) {
        ((COUIChipGroup) this.f12572a).lambda$new$0(set);
    }
}
