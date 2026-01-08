package com.oplus.gallery.foundation.fileaccess;

import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.tt7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryFileProvider.kt */
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ tt7 $file;
    final /* synthetic */ Intent $resolveIntent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Intent intent, tt7 tt7) {
        super(0);
        this.$context = context;
        this.$resolveIntent = intent;
        this.$file = tt7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getFileProviderUri] invalid arguments, content==null: ");
        boolean z = true;
        sb.append(this.$context == null);
        sb.append(", resolveIntent==null: ");
        sb.append(this.$resolveIntent == null);
        sb.append(", file==null: ");
        if (this.$file != null) {
            z = false;
        }
        sb.append(z);
        return sb.toString();
    }
}
