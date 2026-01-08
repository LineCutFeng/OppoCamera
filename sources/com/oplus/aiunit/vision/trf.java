package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.PhotoEditorActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoEditorActivity.kt */
/* loaded from: classes10.dex */
public final class trf extends Lambda implements Function0<Boolean> {
    final /* synthetic */ PhotoEditorActivity this$0;

    /* compiled from: PhotoEditorActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ PhotoEditorActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, PhotoEditorActivity photoEditorActivity) {
            super(0);
            this.$it = z;
            this.this$0 = photoEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recoverSystemBrightness] shouldKeep=" + this.$it + ", isFromPhotoPage=" + this.this$0.F;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public trf(PhotoEditorActivity photoEditorActivity) {
        super(0);
        this.this$0 = photoEditorActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Boolean valueOf = Boolean.valueOf(Intrinsics.areEqual(this.this$0.H, "camera") && this.this$0.F);
        kg8.c("PhotoEditorActivity", 3, new a(valueOf.booleanValue(), this.this$0));
        return valueOf;
    }
}
