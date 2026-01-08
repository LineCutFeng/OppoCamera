package com.oplus.aiunit.vision;

import android.app.Activity;
import android.graphics.RectF;
import android.os.DeadObjectException;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.xsg;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.pictureeditorpage.app.text.DoodleTextView;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.tbl.exoplayer2.offline.ProgressiveDownloader;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheWriter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class y3b implements n2l.a, haa, EditableDrawable.a, xsg.b, DoodleTextView.b, by2, bkl, CacheWriter.ProgressListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f12386a;

    public /* synthetic */ y3b(Object obj) {
        this.f12386a = obj;
    }

    @Override // com.oplus.aiunit.vision.by2
    public final void a() {
        int i = ShareInnerViewModel.h0;
        kg8.H("ShareInnerViewModel", 3, new ShareInnerViewModel.f((Activity) this.f12386a));
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) this.f12386a;
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        integratePermissionManager.l();
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.i5.invoke$lambda$0((jle) this.f12386a);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable.a
    public final RectF f() {
        com.oplus.gallery.photoeditor.editingvvm.text.DoodleTextView doodleTextView = (com.oplus.gallery.photoeditor.editingvvm.text.DoodleTextView) this.f12386a;
        boolean z = com.oplus.gallery.photoeditor.editingvvm.text.DoodleTextView.z;
        Intrinsics.checkNotNullParameter(doodleTextView, "this$0");
        return doodleTextView.getFinalDrawingBound();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return "insert exception:" + ((DeadObjectException) this.f12386a);
    }

    @Override // com.oplus.tbl.exoplayer2.upstream.cache.CacheWriter.ProgressListener
    public final void onProgress(long j, long j2, long j3) {
        ProgressiveDownloader.a((ProgressiveDownloader) this.f12386a, j, j2, j3);
    }
}
