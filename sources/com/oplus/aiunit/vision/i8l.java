package com.oplus.aiunit.vision;

import com.coui.appcompat.statusbar.COUIStatusBarResponseUtil;
import java.util.Iterator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class i8l implements COUIStatusBarResponseUtil.StatusBarClickListener {
    @Override // com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    public final void onStatusBarClicked() {
        Iterator it = m8l.f7084a.iterator();
        while (it.hasNext()) {
            ((COUIStatusBarResponseUtil.StatusBarClickListener) it.next()).onStatusBarClicked();
        }
    }
}
