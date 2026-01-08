package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class rgg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $pressed;
        final /* synthetic */ PhotoOliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Boolean bool, PhotoOliveSection photoOliveSection) {
            super(0);
            this.$pressed = bool;
            this.this$0 = photoOliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<subscribeFromViewModel> lnSLongPressedAfterShown pressed=" + this.$pressed + " isFingerLeft=" + this.this$0.m;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rgg(PhotoOliveSection photoOliveSection) {
        super(1);
        this.this$0 = photoOliveSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        kg8.i("PhotoOliveSection", new a(bool, this.this$0), 2);
        if (bool.booleanValue()) {
            PhotoOliveSection photoOliveSection = this.this$0;
            if (!photoOliveSection.m) {
                PhotoOliveSection.b0(photoOliveSection, true);
            }
        }
    }
}
