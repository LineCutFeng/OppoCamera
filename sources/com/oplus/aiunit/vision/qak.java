package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class qak extends Lambda implements Function1<i7k, Unit> {
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qak(ShareViewBinding shareViewBinding) {
        super(1);
        this.this$0 = shareViewBinding;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(i7k i7k) {
        invoke(i7k);
        return Unit.INSTANCE;
    }

    public final void invoke(i7k i7k) {
        Drawable drawable;
        kg8.b("ShareViewBinding", 3, "initShareUIEventObserve");
        ShareGalleryAdapter shareGalleryAdapter = this.this$0.m;
        if (shareGalleryAdapter != null) {
            if (!(i7k == null || (drawable = i7k.e) == null)) {
                kg8.b("ShareGalleryAdapter", 3, "setDrawable: set placeHolderDrawable");
                shareGalleryAdapter.h = drawable;
            }
            shareGalleryAdapter.k = i7k;
        }
        ShareGalleryAdapter shareGalleryAdapter2 = this.this$0.m;
        if (shareGalleryAdapter2 != null) {
            shareGalleryAdapter2.B();
        }
    }
}
