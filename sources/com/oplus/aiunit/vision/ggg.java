package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class ggg extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ggg(PhotoOliveSection photoOliveSection) {
        super(0);
        this.this$0 = photoOliveSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Resources resources;
        String string;
        Context B = this.this$0.B();
        return (B == null || (resources = B.getResources()) == null || (string = resources.getString(R$string.photopage_olive_photo_closed_Tips)) == null) ? "" : string;
    }
}
