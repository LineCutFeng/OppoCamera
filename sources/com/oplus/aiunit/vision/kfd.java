package com.oplus.aiunit.vision;

import android.view.MenuItem;
import android.view.View;
import com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetFragment;
import com.oplus.gallery.sharepage.widget.HorizontalScrollItemAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class kfd implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6287a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kfd(int i, Object obj, Object obj2) {
        this.f6287a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        lca lca;
        int i = this.f6287a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                MyAlbumSetFragment myAlbumSetFragment = (MyAlbumSetFragment) obj2;
                MenuItem menuItem = (MenuItem) obj;
                int i2 = MyAlbumSetFragment.P0;
                Intrinsics.checkNotNullParameter(myAlbumSetFragment, "this$0");
                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                if (!e8k.g()) {
                    myAlbumSetFragment.onOptionsItemSelected(menuItem);
                    return;
                }
                return;
            default:
                HorizontalScrollItemAdapter horizontalScrollItemAdapter = (HorizontalScrollItemAdapter) obj2;
                HorizontalScrollItemAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder = (HorizontalScrollItemAdapter.HorizontalScrollItemHolder) obj;
                int i3 = HorizontalScrollItemAdapter.HorizontalScrollItemHolder.i;
                Intrinsics.checkNotNullParameter(horizontalScrollItemAdapter, "this$0");
                Intrinsics.checkNotNullParameter(horizontalScrollItemHolder, "this$1");
                if (!e8k.g() && (lca = horizontalScrollItemAdapter.h) != null) {
                    lca.b(horizontalScrollItemHolder.getBindingAdapterPosition(), horizontalScrollItemHolder.itemView);
                    return;
                }
                return;
        }
    }
}
