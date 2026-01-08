package com.oplus.gallery.business_lib.helper;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class h extends Lambda implements Function0<String> {
    final /* synthetic */ BottomMenuHelper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(BottomMenuHelper bottomMenuHelper) {
        super(0);
        this.this$0 = bottomMenuHelper;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("doMergePersonPetAlbumAction: Activity get is ");
        WeakReference<BaseActivity> weakReference = this.this$0.f13559a;
        sb.append(weakReference != null ? weakReference.get() : null);
        return sb.toString();
    }
}
