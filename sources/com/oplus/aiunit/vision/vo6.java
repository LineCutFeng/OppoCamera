package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;

/* compiled from: EditorPreviewView.java */
/* loaded from: classes11.dex */
public final class vo6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f11357a;
    public final /* synthetic */ EditorPreviewView b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public vo6(EditorPreviewView editorPreviewView, boolean z) {
        this.b = editorPreviewView;
        this.f11357a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.b.w;
        if (context instanceof zr6) {
            ((zr6) context).m(this.f11357a);
        }
    }
}
