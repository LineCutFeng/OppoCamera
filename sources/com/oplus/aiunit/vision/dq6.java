package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneVM;
import com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoCustomTrimTouchView;
import com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class dq6 implements GalleryVideoTrimTouchView.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorRingtoneUIController f3377a;

    public dq6(EditorRingtoneUIController editorRingtoneUIController) {
        this.f3377a = editorRingtoneUIController;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView.b
    public final void a(float f) {
        long j;
        EditorRingtoneUIController editorRingtoneUIController = this.f3377a;
        editorRingtoneUIController.D = f;
        editorRingtoneUIController.o0().f15787a.a0(0, editorRingtoneUIController.n0() * 1000);
        long min = editorRingtoneUIController.F + ((long) ((f * ((float) Math.min(editorRingtoneUIController.v * 1000, editorRingtoneUIController.E))) / ((float) 1000)));
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = editorRingtoneUIController.x;
        if (galleryVideoCustomTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            galleryVideoCustomTrimTouchView = null;
        }
        Context context = editorRingtoneUIController.c;
        if (Math.abs(min - editorRingtoneUIController.r0()) <= 10) {
            j = qdn.c(min);
        } else {
            j = min;
        }
        galleryVideoCustomTrimTouchView.h(qdn.a(j, context));
        editorRingtoneUIController.t0(min - editorRingtoneUIController.q0());
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView.b
    public final void b(float f) {
        EditorRingtoneUIController editorRingtoneUIController = this.f3377a;
        editorRingtoneUIController.D = f;
        EditorRingtoneVM o0 = editorRingtoneUIController.o0();
        o0.f15787a.a0(0, editorRingtoneUIController.p0());
        EditorRingtoneUIController.l0(editorRingtoneUIController, false);
        editorRingtoneUIController.t0(editorRingtoneUIController.r0() - editorRingtoneUIController.q0());
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView.b
    public final void c(float f) {
        EditorRingtoneUIController editorRingtoneUIController = this.f3377a;
        editorRingtoneUIController.D = f;
        EditorRingtoneVM o0 = editorRingtoneUIController.o0();
        o0.f15787a.a0(0, editorRingtoneUIController.p0());
        EditorRingtoneUIController.l0(editorRingtoneUIController, true);
        editorRingtoneUIController.t0(0);
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView.b
    public final void d() {
        this.f3377a.o0().j = false;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView.b
    public final void e() {
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView.b
    public final void f() {
    }
}
