package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.view.View;
import androidx.core.widget.ContentLoadingProgressBar;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.scrollview.COUIHorizontalScrollView;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.k97;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment;
import com.oplus.gallery.business_lib.supertext.a;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.PhotoIntelliFuncComponent;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class vs4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11393a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vs4(Object obj, int i) {
        this.f11393a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        COUIChip chipAt;
        int i;
        COUIHorizontalScrollView cOUIHorizontalScrollView;
        int i2 = this.f11393a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ContentLoadingProgressBar.a((ContentLoadingProgressBar) obj);
                return;
            case 1:
                CardCaseAlbumFragment cardCaseAlbumFragment = (CardCaseAlbumFragment) obj;
                int i3 = CardCaseAlbumFragment.h2;
                Intrinsics.checkNotNullParameter(cardCaseAlbumFragment, "this$0");
                COUIChipGroup cOUIChipGroup = cardCaseAlbumFragment.Y1;
                if (cOUIChipGroup != null && (chipAt = cOUIChipGroup.getChipAt(cardCaseAlbumFragment.i5().getPosition())) != null) {
                    int intValue = zln.d(chipAt).getFirst().intValue();
                    int width = chipAt.getWidth() + intValue;
                    int intValue2 = zln.d(cardCaseAlbumFragment.X1).getFirst().intValue();
                    COUIHorizontalScrollView cOUIHorizontalScrollView2 = cardCaseAlbumFragment.X1;
                    if (cOUIHorizontalScrollView2 != null) {
                        i = cOUIHorizontalScrollView2.getWidth();
                    } else {
                        i = 0;
                    }
                    int i4 = i + intValue2;
                    float dimension = chipAt.getResources().getDimension(R$dimen.albumsetpage_card_case_album_set_chip_spacing);
                    if (intValue < intValue2) {
                        COUIHorizontalScrollView cOUIHorizontalScrollView3 = cardCaseAlbumFragment.X1;
                        if (cOUIHorizontalScrollView3 != null) {
                            cOUIHorizontalScrollView3.smoothCOUIScrollBy((intValue - intValue2) - ((int) dimension), 0);
                            return;
                        }
                        return;
                    } else if (width > i4 && (cOUIHorizontalScrollView = cardCaseAlbumFragment.X1) != null) {
                        cOUIHorizontalScrollView.smoothCOUIScrollBy((width - i4) + ((int) dimension), 0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 2:
                Set<Integer> set = (Set) obj;
                String str = "album_id !=" + ((Number) pr4.l.getValue()).intValue() + " and flags & 16 = 16";
                try {
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 4;
                    aVar.b = 1;
                    aVar.g = str;
                    aVar.i = "album_id";
                    aVar.f = new String[]{"bucket_ids"};
                    aVar.m = new e93();
                    Cursor cursor = (Cursor) new ebi(aVar).a();
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    while (cursor != null && cursor.moveToNext()) {
                        List<Integer> c = dm0.c(m65.j(0, cursor));
                        if (c.size() > 0) {
                            List<Integer> r = zb0.q().r(c.get(0));
                            if (r.isEmpty()) {
                                hashSet.addAll(c);
                            } else {
                                hashSet.addAll(r);
                            }
                        }
                    }
                    for (Integer num : set) {
                        int intValue3 = num.intValue();
                        if (!hashSet.contains(Integer.valueOf(intValue3))) {
                            hashSet2.add(Integer.valueOf(intValue3));
                        }
                    }
                    if (!hashSet2.isEmpty()) {
                        zb0.q().p(hashSet2);
                    }
                    if (!hashSet.isEmpty()) {
                        zb0.q().o(hashSet);
                    }
                    if (cursor != null) {
                        cursor.close();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    kg8.l("InnerBucketHelper", 3, "updateOtherAlbumSet error:", e);
                    return;
                }
            case 3:
                PhotoIntelliFuncComponent photoIntelliFuncComponent = (PhotoIntelliFuncComponent) obj;
                Intrinsics.checkNotNullParameter(photoIntelliFuncComponent, "this$0");
                photoIntelliFuncComponent.a();
                return;
            case 4:
                k97 k97 = (k97) obj;
                if (k97.r == null) {
                    k97.v = false;
                    return;
                }
                pil a0 = k97.a0();
                if (a0 == null) {
                    kg8.o("EnhanceTextEffectSheet", "initialize imagePack is null! imagePack = null ", null);
                    return;
                }
                a aVar2 = k97.r;
                cjl cjl = a0.d;
                Bitmap a2 = aVar2.a(cjl.d, a0.d());
                if (a2 == null) {
                    k97.t = cjl.f2823a;
                } else {
                    k97.t = a2;
                }
                k97.s.post(new k97.a());
                return;
            case 5:
                upc upc = upc.this;
                Iterator it = upc.f2793a.iterator();
                while (it.hasNext()) {
                    ((rpa) it.next()).s0(upc.t);
                }
                return;
            default:
                Toolkit toolkit = (Toolkit) obj;
                Intrinsics.checkNotNullParameter(toolkit, "this$0");
                Toolkit.access$getToolkitListener$p(toolkit);
                if (Toolkit.access$getPaintView$p(toolkit) != null) {
                    View access$getUndo$p = Toolkit.access$getUndo$p(toolkit);
                    if (access$getUndo$p != null) {
                        PaintView access$getPaintView$p = Toolkit.access$getPaintView$p(toolkit);
                        Intrinsics.checkNotNull(access$getPaintView$p);
                        access$getUndo$p.setEnabled(access$getPaintView$p.getUndoStatus());
                    }
                    View access$getRedo$p = Toolkit.access$getRedo$p(toolkit);
                    if (access$getRedo$p != null) {
                        PaintView access$getPaintView$p2 = Toolkit.access$getPaintView$p(toolkit);
                        Intrinsics.checkNotNull(access$getPaintView$p2);
                        access$getRedo$p.setEnabled(access$getPaintView$p2.getRedoStatus());
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
