package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorWallpaperTrimState.kt */
/* loaded from: classes11.dex */
public final class sw6 extends ee6<EditorWallpaperTrimUIController> {
    public final Context l;
    public final long m;
    public final long n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sw6(BaseActivity baseActivity, EditorControlView editorControlView, long j, long j2) {
        super("EditorWallpaperTrimState", baseActivity, editorControlView);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        this.l = baseActivity;
        this.m = j;
        this.n = j2;
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController' to match base method */
    @Override // com.oplus.aiunit.vision.ee6
    public final EditorWallpaperTrimUIController Q() {
        ch6 ch6 = this.f;
        Intrinsics.checkNotNullExpressionValue(ch6, "getEditorEngine(...)");
        EditorWallpaperTrimUIController editorWallpaperTrimUIController = new EditorWallpaperTrimUIController(this.l, ch6, this);
        editorWallpaperTrimUIController.Q = this.m;
        long j = this.n;
        editorWallpaperTrimUIController.R = j;
        editorWallpaperTrimUIController.O = (long) Math.min((double) j, (double) editorWallpaperTrimUIController.G);
        return editorWallpaperTrimUIController;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean e0() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean g0() {
        Context context = this.l;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
        BaseActivity baseActivity = (BaseActivity) context;
        baseActivity.setResult(0);
        baseActivity.finish();
        return false;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return true;
    }
}
