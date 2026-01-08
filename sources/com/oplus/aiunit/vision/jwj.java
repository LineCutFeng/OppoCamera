package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.SendMediaFragment;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SendMediaFragment.kt */
@SourceDebugExtension({"SMAP\nSendMediaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment$setUpFocusPosition$setFocus$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1154:1\n262#2,2:1155\n*S KotlinDebug\n*F\n+ 1 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment$setUpFocusPosition$setFocus$1\n*L\n694#1:1155,2\n*E\n"})
/* loaded from: classes10.dex */
public final class jwj extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ShareGalleryRecyclerView $this_setUpFocusPosition;
    final /* synthetic */ SendMediaFragment this$0;

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setUpFocusPosition] focusPosition=" + this.$index;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jwj(SendMediaFragment sendMediaFragment, ShareGalleryRecyclerView shareGalleryRecyclerView) {
        super(1);
        this.this$0 = sendMediaFragment;
        this.$this_setUpFocusPosition = shareGalleryRecyclerView;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(ShareGalleryRecyclerView shareGalleryRecyclerView, int i) {
        Intrinsics.checkNotNullParameter(shareGalleryRecyclerView, "$this_setUpFocusPosition");
        shareGalleryRecyclerView.e.b(i, false);
        shareGalleryRecyclerView.setVisibility(0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        SendMediaFragment sendMediaFragment = this.this$0;
        int i2 = SendMediaFragment.j0;
        sendMediaFragment.M2().setVisibleRange(i, i);
        ShareGalleryRecyclerView shareGalleryRecyclerView = this.$this_setUpFocusPosition;
        shareGalleryRecyclerView.post(new Runnable(i) { // from class: com.oplus.aiunit.vision.iwj
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                jwj.invoke$lambda$0(ShareGalleryRecyclerView.this, this.b);
            }
        });
        kg8.i("SendMediaFragment", new a(i), 2);
    }
}
