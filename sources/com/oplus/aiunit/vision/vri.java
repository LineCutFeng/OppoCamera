package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.net.Uri;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewParent;
import androidx.graphics.RenderQueue;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.ewk;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchRecommendFragment;
import com.oplus.tbl.exoplayer2.audio.AudioRendererEventListener;
import com.oplus.tbl.exoplayer2.decoder.DecoderCounters;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class vri implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11388a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vri(int i, Object obj, Object obj2) {
        this.f11388a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        SearchActivity.b bVar;
        SearchRecommendFragment searchRecommendFragment;
        View view = null;
        int i = this.f11388a;
        boolean z3 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                RenderQueue.b((RenderQueue) obj2, (Function0) obj);
                return;
            case 1:
                PersonPetAlbumSetFragment.l.a((PersonPetAlbumSetFragment) obj2, (FloatingTipsView) obj);
                return;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj2;
                ewk ewk = (ewk) obj;
                int i2 = ewk.k;
                Intrinsics.checkNotNullParameter(recyclerView, "$parent");
                Intrinsics.checkNotNullParameter(ewk, "this$0");
                float coerceAtLeast = (float) RangesKt.coerceAtLeast((recyclerView.getBottom() - recyclerView.getPaddingBottom()) - ewk.i().getBottom(), 0);
                kg8.c("SlotFooter", 3, new ewk.a(ewk, coerceAtLeast));
                ewk.i().setTranslationY(coerceAtLeast);
                return;
            case 3:
                SearchActivity searchActivity = (SearchActivity) obj2;
                Uri uri = (Uri) obj;
                int i3 = SearchActivity.c.c;
                String editTextString = searchActivity.P.getEditTextString();
                kg8.e("SearchActivity", "onChange, query = " + editTextString + ", uri = " + uri, null);
                if (amj.l.equals(uri) || amj.n.equals(uri) || amj.m.equals(uri)) {
                    z = true;
                } else {
                    z = false;
                }
                if (ot8.a().equals(uri) || qt8.a().equals(uri)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((z || z2) && (searchRecommendFragment = searchActivity.R) != null) {
                    searchRecommendFragment.G2();
                }
                if (editTextString != null && !editTextString.trim().isEmpty() && !jyl.b(editTextString)) {
                    z3 = true;
                }
                if (z3 && searchActivity.Y != 4 && searchActivity.S != null && (bVar = searchActivity.h0) != null) {
                    bVar.removeMessages(3);
                    searchActivity.h0.sendEmptyMessageDelayed(3, 100);
                    return;
                }
                return;
            case 4:
                View view2 = (View) obj2;
                Rect rect = (Rect) obj;
                Intrinsics.checkNotNullParameter(view2, "$view");
                Intrinsics.checkNotNullParameter(rect, "$rect");
                Rect rect2 = new Rect();
                view2.getHitRect(rect2);
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                ViewParent parent = view2.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                }
                if (view != null) {
                    view.setTouchDelegate(new TouchDelegate(rect2, view2));
                    return;
                }
                return;
            case 5:
                ((AudioRendererEventListener.EventDispatcher) obj2).lambda$disabled$6((DecoderCounters) obj);
                return;
            default:
                VideoRendererEventListener.EventDispatcher.j((VideoRendererEventListener.EventDispatcher) obj2, (String) obj);
                return;
        }
    }
}
