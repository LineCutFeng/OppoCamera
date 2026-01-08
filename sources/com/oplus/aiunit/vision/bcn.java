package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.os.Handler;
import com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity;

/* compiled from: VideoBaseActivity.java */
/* loaded from: classes11.dex */
public final class bcn implements txh {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoBaseActivity f2312a;

    public bcn(VideoBaseActivity videoBaseActivity) {
        this.f2312a = videoBaseActivity;
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void b() {
        kg8.d("VideoBaseActivity", "onPermittedAccessMedia: ");
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void c() {
        kg8.d("VideoBaseActivity", "onDialogShow: ");
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void d(DialogInterface dialogInterface) {
        int i = VideoBaseActivity.P;
        ((Handler) this.f2312a.k.getValue()).postDelayed(new j8d(2, this, dialogInterface), 100);
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void e() {
        VideoBaseActivity videoBaseActivity = this.f2312a;
        videoBaseActivity.F = false;
        VideoBaseActivity.i0(videoBaseActivity, true);
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void onCanceled() {
        VideoBaseActivity videoBaseActivity = this.f2312a;
        videoBaseActivity.F = false;
        VideoBaseActivity.i0(videoBaseActivity, false);
    }
}
