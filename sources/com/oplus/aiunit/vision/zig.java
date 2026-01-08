package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageDebugger.kt */
/* loaded from: classes8.dex */
public final class zig extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoItemViewData $it;
    final /* synthetic */ int $slot;

    /* compiled from: PhotoPageDebugger.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $it;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, PhotoItemViewData photoItemViewData) {
            super(0);
            this.$slot = i;
            this.$it = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tracePictureCompletedIfNeeded] slot: " + this.$slot + ", mediaId: " + this.$it.d;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zig(int i, PhotoItemViewData photoItemViewData) {
        super(0);
        this.$slot = i;
        this.$it = photoItemViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.i("PhotoPageDebugger", new a(this.$slot, this.$it), 2);
    }
}
