package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class lgg extends Lambda implements Function0<Observer<Boolean>> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lgg(PhotoOliveSection photoOliveSection) {
        super(0);
        this.this$0 = photoOliveSection;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(PhotoOliveSection photoOliveSection, boolean z) {
        Intrinsics.checkNotNullParameter(photoOliveSection, "this$0");
        if (photoOliveSection.D().M().o) {
            int g = e7j.g(photoOliveSection.D().H());
            PhotoOliveSection.d0(photoOliveSection, g + 1, false);
            PhotoOliveSection.d0(photoOliveSection, g - 1, false);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Observer<Boolean> invoke() {
        return new Observer() { // from class: com.oplus.aiunit.vision.kgg
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                lgg.invoke$lambda$0(PhotoOliveSection.this, ((Boolean) obj).booleanValue());
            }
        };
    }
}
