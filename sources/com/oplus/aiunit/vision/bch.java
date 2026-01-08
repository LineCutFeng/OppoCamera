package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r1m;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackContract.kt */
/* loaded from: classes9.dex */
public final class bch extends Lambda implements Function0<Unit> {
    final /* synthetic */ jj5 $diffedFocusViewData;
    final /* synthetic */ ubh this$0;

    /* compiled from: PlaybackContract.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ubh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ubh ubh) {
            super(0);
            this.this$0 = ubh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[updatePlaybackProgress] viewHolder not found, position=");
            r1m.d m = this.this$0.m();
            sb.append(m != null ? Integer.valueOf(m.f9245a) : null);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bch(ubh ubh, jj5 jj5) {
        super(0);
        this.this$0 = ubh;
        this.$diffedFocusViewData = jj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ThumbLineAdapter.ThumbLineVideoVH k;
        r1m.d m;
        ubh ubh = this.this$0;
        if (ubh.k && (m = ubh.m()) != null) {
            ubh.n(m);
        }
        jj5 jj5 = this.$diffedFocusViewData;
        boolean z = true;
        if (jj5 != null && jj5.a()) {
            PhotoItemViewData photoItemViewData = this.$diffedFocusViewData.b;
            if (photoItemViewData == null || !photoItemViewData.n()) {
                z = false;
            }
            if (z) {
                r1m.d m2 = this.this$0.m();
                if (m2 == null || (k = this.this$0.k(m2.f9245a)) == null) {
                    kg8.P("PlaybackContract", null, new a(this.this$0), 2);
                    return;
                }
                int i = ThumbnailSeekBar.k0;
                k.f14512a.f(false);
            }
        }
    }
}
