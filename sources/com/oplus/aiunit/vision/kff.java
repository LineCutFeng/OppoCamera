package com.oplus.aiunit.vision;

import android.view.Display;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseReactiveFoldSection.kt */
/* loaded from: classes8.dex */
public final class kff extends Lambda implements Function0<String> {
    final /* synthetic */ Display $display;
    final /* synthetic */ PhotoReactiveFoldViewModel.b $foldStatusDiff;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kff(Display display, PhotoReactiveFoldViewModel.b bVar) {
        super(0);
        this.$display = display;
        this.$foldStatusDiff = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[chooseDisplayWhenFoldStatusChanged] choose display(name=");
        Display display = this.$display;
        Integer num = null;
        sb.append(display != null ? display.getName() : null);
        sb.append(", id=");
        Display display2 = this.$display;
        if (display2 != null) {
            num = Integer.valueOf(display2.getDisplayId());
        }
        sb.append(num);
        sb.append("), foldStatusDiff=");
        sb.append(this.$foldStatusDiff);
        return sb.toString();
    }
}
