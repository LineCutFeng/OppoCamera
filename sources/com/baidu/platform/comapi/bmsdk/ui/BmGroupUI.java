package com.baidu.platform.comapi.bmsdk.ui;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class BmGroupUI extends BmBaseUI {
    private ArrayList<BmBaseUI> g = new ArrayList<>();

    private BmGroupUI() {
        super(32, 0);
    }

    private static native boolean nativeAddView(long j, long j2, int i);

    private static native boolean nativeRemoveAllViews(long j);

    @Override // com.baidu.platform.comapi.bmsdk.ui.BmBaseUI
    public BmBaseUI a(long j) {
        if (this.nativeInstance == j) {
            return this;
        }
        Iterator<BmBaseUI> it = this.g.iterator();
        while (it.hasNext()) {
            BmBaseUI a2 = it.next().a(j);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    public BmGroupUI(int i, long j) {
        super(i, j);
    }

    public boolean a(BmBaseUI bmBaseUI) {
        return a(bmBaseUI, -1);
    }

    public boolean a(BmBaseUI bmBaseUI, int i) {
        if (bmBaseUI == null) {
            return false;
        }
        if (i < 0 || i >= this.g.size()) {
            this.g.add(bmBaseUI);
        } else {
            this.g.add(i, bmBaseUI);
        }
        return nativeAddView(getNativeInstance(), bmBaseUI.getNativeInstance(), i);
    }
}
