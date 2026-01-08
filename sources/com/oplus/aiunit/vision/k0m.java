package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ThemeTableHelper.java */
/* loaded from: classes11.dex */
public final class k0m extends nq1 {
    public k0m() {
        super(1);
        this.f7713a = gxi.a().f4832a.h();
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final void a() {
        try {
            ((wzl) ((aqk) this.f7713a)).i();
        } catch (Exception e) {
            k85.b("clearBuiltin e:", e, "ThemeTableHelper");
        }
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final int c(int i) {
        try {
            return ((wzl) ((aqk) this.f7713a)).e(i);
        } catch (Exception e) {
            mq1.b("deleteInvalidEntity e:", e, "ThemeTableHelper", null);
            return -1;
        }
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final int e() {
        ArrayList arrayList;
        try {
            arrayList = ((wzl) ((aqk) this.f7713a)).d();
        } catch (Exception e) {
            mq1.b("getAllBuiltin e:", e, "ThemeTableHelper", null);
            arrayList = null;
        }
        if (arrayList != null) {
            return arrayList.size();
        }
        kg8.o("ThemeTableHelper", "getAllBuiltinSize entityList is null!", null);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final int f() {
        List<ThemeItem> m = m();
        if (m != null) {
            return m.size();
        }
        kg8.o("ThemeTableHelper", "getAllResourceSize entityList is null!", null);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final int g(int i) {
        ThemeItem n = n(i);
        if (n == null) {
            return -1;
        }
        return n.getDownloadState();
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final List<ThemeItem> h(int i) {
        try {
            return ((wzl) ((aqk) this.f7713a)).g(i);
        } catch (Exception e) {
            mq1.b("getInvalidEntityList e:", e, "ThemeTableHelper", null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final List<ThemeItem> i() {
        try {
            return ((wzl) ((aqk) this.f7713a)).f();
        } catch (Exception e) {
            mq1.b("getNoIconEntityList e:", e, "ThemeTableHelper", null);
            return null;
        }
    }

    public final List<ThemeItem> m() {
        try {
            return ((wzl) ((aqk) this.f7713a)).b();
        } catch (Exception e) {
            mq1.b("getAll e:", e, "ThemeTableHelper", null);
            return null;
        }
    }

    public final ThemeItem n(int i) {
        try {
            return ((wzl) ((aqk) this.f7713a)).n(i);
        } catch (Exception e) {
            k85.b("getEntityByResourceId e:", e, "ThemeTableHelper");
            return null;
        }
    }
}
