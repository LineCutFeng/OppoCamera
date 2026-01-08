package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class xxf extends Lambda implements Function0<jkd> {
    final /* synthetic */ PhotoLnSSection this$0;

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadingHelper init failed, context is null.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xxf(PhotoLnSSection photoLnSSection) {
        super(0);
        this.this$0 = photoLnSSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final jkd invoke() {
        PhotoLnSSection photoLnSSection = this.this$0;
        int i = PhotoLnSSection.F;
        Context B = photoLnSSection.B();
        if (B != null) {
            return new jkd(B, null, 0, 6);
        }
        kg8.u("PhotoLnSSection", null, a.INSTANCE, 2);
        return null;
    }
}
