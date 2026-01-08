package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.jle;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.business_lib.ui.dialog.BaseGuideDialog;
import com.oplus.tbl.exoplayer2.offline.DownloadManager;
import com.oplus.tbl.exoplayer2.scheduler.RequirementsWatcher;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class i4b implements fel.a, BaseGuideDialog.a, xh5, haa, cv5, bkl, RequirementsWatcher.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f5342a;

    public /* synthetic */ i4b(Object obj) {
        this.f5342a = obj;
    }

    public final void a(Cursor cursor) {
        gbj gbj = (gbj) this.f5342a;
        gbj.getClass();
        gbj.k = cursor.getLong(0);
        gbj.o = cursor.getInt(1);
        gbj.p = cursor.getString(2);
        double d = cursor.getDouble(5);
        double[] dArr = gbj.q;
        dArr[0] = d;
        dArr[1] = cursor.getDouble(6);
        gbj.l = cursor.getString(4);
        gbj.m = cursor.getInt(8);
        gbj.t = cursor.getString(7);
        gbj.r = (long) cursor.getInt(3);
        gbj.u = Long.valueOf(cursor.getLong(9));
        StringBuilder sb = new StringBuilder("initArgument, mSaveTimeStamp=");
        sb.append(gbj.k);
        sb.append(" ,mSourceId=");
        sb.append(gbj.o);
        sb.append(" ,mSourcePath=");
        xr4.c(que.b, gbj.p, sb, " ,mMimeType=");
        sb.append(gbj.l);
        sb.append(" ,mSyncStatus=");
        sb.append(gbj.m);
        sb.append(" ,mIsFavor=");
        sb.append(gbj.t);
        sb.append(" ,mTagFlags=");
        sb.append(gbj.r);
        sb.append(" ,mCshotId=");
        sb.append(gbj.u);
        kg8.e("SaveFileTask", sb.toString(), null);
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) this.f5342a;
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        integratePermissionManager.n();
    }

    @Override // com.oplus.gallery.business_lib.ui.dialog.BaseGuideDialog.a
    public final void c() {
        urd.invoke$lambda$2((zrd) this.f5342a);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.i3.invoke$lambda$0((jle) this.f5342a);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return lda.b("cpc close: ", (String) this.f5342a);
    }

    @Override // com.oplus.tbl.exoplayer2.scheduler.RequirementsWatcher.Listener
    public final void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i) {
        ((DownloadManager) this.f5342a).onRequirementsStateChanged(requirementsWatcher, i);
    }
}
