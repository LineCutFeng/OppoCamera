package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.gl.texure.AnimationGradientTexture;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiIDPhotoPreviewManager.kt */
/* loaded from: classes10.dex */
public final class g50 {

    /* renamed from: a  reason: collision with root package name */
    public AnimationGradientTexture f4420a;
    public v40 b;
    public y40 c;

    /* compiled from: AiIDPhotoPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ y40 $imagePack;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(y40 y40) {
            super(0);
            this.$imagePack = y40;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "renderSizeAndBackground: imagePack = " + this.$imagePack;
        }
    }

    public static void c(g50 g50, PhotoEditorView photoEditorView) {
        g50.getClass();
        Intrinsics.checkNotNullParameter(photoEditorView, "photoView");
        kg8.c("AiIDPhotoPreviewManager", 3, new h50(g50));
        y40 y40 = g50.c;
        if (y40 != null) {
            v40 v40 = g50.b;
            if (v40 != null) {
                v40.e(y40, false);
            }
            photoEditorView.V(g50.f4420a);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x01f9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.vision.lc6 r22, com.oplus.aiunit.vision.vy4 r23) {
        /*
        // Method dump skipped, instructions count: 521
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g50.a(com.oplus.aiunit.vision.lc6, com.oplus.aiunit.vision.vy4):void");
    }

    public final void b(PhotoEditorView photoEditorView, y40 y40, boolean z) {
        Intrinsics.checkNotNullParameter(photoEditorView, "photoView");
        kg8.c("AiIDPhotoPreviewManager", 3, new a(y40));
        if (this.f4420a == null) {
            AnimationGradientTexture animationGradientTexture = new AnimationGradientTexture();
            this.f4420a = animationGradientTexture;
            this.b = new v40(photoEditorView, animationGradientTexture);
        }
        this.c = y40;
        v40 v40 = this.b;
        if (v40 != null) {
            v40.e(y40, z);
        }
        photoEditorView.V(this.f4420a);
    }
}
