package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyAlbum.kt */
/* loaded from: classes8.dex */
public final class qel extends shc {
    public static final Uri[] z = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/scan_study"), j45.c};
    public long y;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public qel(com.oplus.aiunit.vision.fue r2) {
        /*
            r1 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            if (r0 == 0) goto L_0x000b
            goto L_0x0011
        L_0x000b:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L_0x0011:
            r1.<init>(r0)
            r2.j(r1)
            r1.b = r2
            android.net.Uri[] r2 = com.oplus.aiunit.vision.qel.z
            r1.Z(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qel.<init>(com.oplus.aiunit.vision.fue):void");
    }

    @Override // com.oplus.aiunit.vision.shc
    public final Cursor A0(TimeNodeType timeNodeType) {
        Intrinsics.checkNotNullParameter(timeNodeType, "type");
        wel wel = wel.f11668a;
        String R = R();
        String H = H();
        Intrinsics.checkNotNullExpressionValue(H, "getOrder(...)");
        wel.getClass();
        Intrinsics.checkNotNullParameter(timeNodeType, "type");
        Intrinsics.checkNotNullParameter(R, "where");
        Intrinsics.checkNotNullParameter(H, "order");
        try {
            Result.Companion companion = Result.Companion;
            TimeNodeType.Companion.getClass();
            String a2 = TimeNodeType.a.a(timeNodeType);
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = wel.d(a2, R, H);
            return (Cursor) j35.b.d(new gfi(aVar));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.s("StudyDBTableHelper", 3, null, new mfl(c), 4);
            }
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        String string = this.c.getResources().getString(R$string.study);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        Object obj;
        wel wel = wel.f11668a;
        String R = R();
        String H = H();
        Intrinsics.checkNotNullExpressionValue(H, "getOrder(...)");
        wel.getClass();
        Intrinsics.checkNotNullParameter(R, "where");
        Intrinsics.checkNotNullParameter(H, "order");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = wel.b(i, i2, R, H, w51.f11559a);
            aVar.g = null;
            aVar.h = new w51();
            List list = (List) new gfi(aVar).a();
            if (list != null) {
                Intrinsics.checkNotNull(list);
                arrayList.addAll(list);
            } else {
                list = null;
            }
            obj = Result.m99constructorimpl(list);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.s("StudyDBTableHelper", 3, null, new bfl(r7), 4);
        }
        kg8.c("StudyDBTableHelper", 3, new cfl(arrayList, currentTimeMillis));
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        Object obj;
        wel wel = wel.f11668a;
        String R = R();
        String H = H();
        Intrinsics.checkNotNullExpressionValue(H, "getOrder(...)");
        wel.getClass();
        Intrinsics.checkNotNullParameter(R, "where");
        Intrinsics.checkNotNullParameter(H, "order");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            String[] h0 = qwb.h0();
            Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new wlc();
            aVar.f = wel.b(i, i2, R, H, h0);
            aVar.g = null;
            List list = (List) new gfi(aVar).a();
            if (list != null) {
                Intrinsics.checkNotNull(list);
                arrayList.addAll(list);
            } else {
                list = null;
            }
            obj = Result.m99constructorimpl(list);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.s("StudyDBTableHelper", 3, null, new jfl(r8), 4);
        }
        kg8.c("StudyDBTableHelper", 3, new kfl(arrayList, currentTimeMillis));
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "StudyAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String R() {
        String R = super.R();
        wel.f11668a.getClass();
        String b = m65.b(R, wel.b);
        Intrinsics.checkNotNullExpressionValue(b, "appendSqlWhere(...)");
        return b;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void m(wmc wmc) {
        super.m(wmc);
        if (wmc instanceof qel) {
            ((qel) wmc).D0(this.h);
        }
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        long j = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        qlc f = cjj.f(j, copyOnWriteArrayList.isEmpty());
        if (f != null) {
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.add(f);
        }
        return new ArrayList(copyOnWriteArrayList);
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int[] z0() {
        wel wel = wel.f11668a;
        String R = super.R();
        wel.getClass();
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new iw4();
            if (R == null) {
                R = "";
            }
            aVar.f = " SELECT local_media.media_type,count(1) FROM scan_study INNER JOIN local_media ON local_media._data = scan_study._data WHERE " + m65.b(R, wel.b) + " GROUP BY local_media.media_type";
            aVar.g = null;
            return (int[]) new gfi(aVar).a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c == null) {
                return null;
            }
            kg8.s("StudyDBTableHelper", 3, null, new lfl(c), 4);
            return null;
        }
    }
}
