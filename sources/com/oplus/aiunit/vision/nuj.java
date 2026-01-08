package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionSortPreviewFragment;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class nuj implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7783a;
    public final /* synthetic */ int b;
    public final /* synthetic */ BaseFragment c;

    public /* synthetic */ nuj(BaseFragment baseFragment, int i, int i2) {
        this.f7783a = i2;
        this.c = baseFragment;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7783a;
        int i2 = this.b;
        BaseFragment baseFragment = this.c;
        switch (i) {
            case 0:
                SelectionSortPreviewFragment selectionSortPreviewFragment = (SelectionSortPreviewFragment) baseFragment;
                int i3 = SelectionSortPreviewFragment.R;
                Intrinsics.checkNotNullParameter(selectionSortPreviewFragment, "this$0");
                Object value = selectionSortPreviewFragment.G.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((AlbumRecycleView) value).smoothScrollToPosition(i2 - 1);
                return;
            default:
                BaseAlbumFragment baseAlbumFragment = (BaseAlbumFragment) baseFragment;
                int i4 = BaseAlbumFragment.R1;
                Intrinsics.checkNotNullParameter(baseAlbumFragment, "this$0");
                js4 js4 = baseAlbumFragment.v1;
                js4.getClass();
                js4.b = RangesKt.coerceAtMost(i2, 28);
                js4.a();
                return;
        }
    }
}
