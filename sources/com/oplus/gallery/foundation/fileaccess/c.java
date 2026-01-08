package com.oplus.gallery.foundation.fileaccess;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryFileProvider.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $toPackage;
    final /* synthetic */ Iterable<Uri> $uriList;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Iterable<? extends android.net.Uri> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, Iterable<? extends Uri> iterable, String str) {
        super(0);
        this.$context = context;
        this.$uriList = iterable;
        this.$toPackage = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[recycleUriPermission] invalid arguments, content==null: ");
        boolean z = true;
        sb.append(this.$context == null);
        sb.append(", uriList==null: ");
        sb.append(this.$uriList == null);
        sb.append(", toPackage==null: ");
        if (this.$toPackage != null) {
            z = false;
        }
        sb.append(z);
        return sb.toString();
    }
}
