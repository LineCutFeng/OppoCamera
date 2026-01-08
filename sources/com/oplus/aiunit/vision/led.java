package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MusicTableHelper.java */
/* loaded from: classes11.dex */
public final class led extends nq1 {
    public led() {
        super(1);
        this.f7713a = gxi.a().f4832a.e();
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final void a() {
        try {
            ((aed) ((aqk) this.f7713a)).i();
        } catch (Exception e) {
            k85.b("clearBuiltin e:", e, "MusicTableHelper");
        }
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final int c(int i) {
        try {
            return ((aed) ((aqk) this.f7713a)).e(i);
        } catch (Exception e) {
            mq1.b("deleteInvalidEntity e:", e, "MusicTableHelper", null);
            return -1;
        }
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final int e() {
        ArrayList arrayList;
        try {
            arrayList = ((aed) ((aqk) this.f7713a)).d();
        } catch (Exception e) {
            mq1.b("getAllBuiltin e:", e, "MusicTableHelper", null);
            arrayList = null;
        }
        if (arrayList != null) {
            return arrayList.size();
        }
        kg8.o("MusicTableHelper", "getAllBuiltinSize entityList is null!", null);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final int f() {
        ArrayList arrayList;
        try {
            arrayList = ((aed) ((aqk) this.f7713a)).b();
        } catch (Exception e) {
            mq1.b("getAll e:", e, "MusicTableHelper", null);
            arrayList = null;
        }
        if (arrayList != null) {
            return arrayList.size();
        }
        kg8.o("MusicTableHelper", "getAllResourceSize entityList is null!", null);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final int g(int i) {
        MusicItem m = m(i);
        if (m == null) {
            return -1;
        }
        return m.getDownloadState();
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final List<MusicItem> h(int i) {
        try {
            return ((aed) ((aqk) this.f7713a)).g(i);
        } catch (Exception e) {
            mq1.b("getInvalidEntityList e:", e, "MusicTableHelper", null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.nq1
    public final List<MusicItem> i() {
        try {
            return ((aed) ((aqk) this.f7713a)).f();
        } catch (Exception e) {
            mq1.b("getNoIconEntityList e:", e, "MusicTableHelper", null);
            return null;
        }
    }

    public final MusicItem m(int i) {
        try {
            return ((aed) ((aqk) this.f7713a)).q(i);
        } catch (Exception e) {
            k85.b("getEntityByResourceId e:", e, "MusicTableHelper");
            return null;
        }
    }
}
