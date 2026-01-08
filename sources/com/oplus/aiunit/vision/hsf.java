package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFragment.kt */
/* loaded from: classes9.dex */
public final class hsf extends Lambda implements Function0<String> {
    final /* synthetic */ Lifecycle.Event $event;
    final /* synthetic */ boolean $hasFocus;
    final /* synthetic */ boolean $isResumed;
    final /* synthetic */ PhotoFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hsf(Lifecycle.Event event, boolean z, boolean z2, PhotoFragment photoFragment) {
        super(0);
        this.$event = event;
        this.$hasFocus = z;
        this.$isResumed = z2;
        this.this$0 = photoFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "registerLifecycleChange: " + this.$event + ", " + this.$hasFocus + ", " + this.$isResumed + ", " + this.this$0.getTag();
    }
}
