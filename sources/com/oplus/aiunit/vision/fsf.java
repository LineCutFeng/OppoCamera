package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFragment.kt */
/* loaded from: classes9.dex */
public final class fsf extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fsf(PhotoFragment photoFragment) {
        super(0);
        this.this$0 = photoFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[preloadMenu] skip preload cause extras is null , act : ");
        sb.append(this.this$0.getActivity());
        sb.append(" , intent : ");
        FragmentActivity activity = this.this$0.getActivity();
        sb.append(activity != null ? activity.getIntent() : null);
        return sb.toString();
    }
}
