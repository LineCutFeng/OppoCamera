package com.oplus.gallery.albumsetpage.albumset.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.VisibleForTesting;
import com.baidu.mapauto.auth.net.a;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.thc;
import com.oplus.aiunit.vision.vhc;
import com.oplus.aiunit.vision.whc;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: MediaAlbumSetView.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R \u0010\r\u001a\u00020\u00068\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR?\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/albumsetpage/albumset/view/MediaAlbumSetView;", "Landroid/widget/LinearLayout;", "", "enable", "", "setViewEnable", "Landroid/view/ViewGroup;", a.b, "Landroid/view/ViewGroup;", "getMediaTypeAlbumsContainer", "()Landroid/view/ViewGroup;", "getMediaTypeAlbumsContainer$annotations", "()V", "mediaTypeAlbumsContainer", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/thc;", "Lkotlin/ParameterName;", "name", TrackHelper.KEY_ENTRY, "h", "Lkotlin/jvm/functions/Function1;", "getOnClickCallback", "()Lkotlin/jvm/functions/Function1;", "setOnClickCallback", "(Lkotlin/jvm/functions/Function1;)V", "onClickCallback", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMediaAlbumSetView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaAlbumSetView.kt\ncom/oplus/gallery/albumsetpage/albumset/view/MediaAlbumSetView\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,264:1\n55#2,4:265\n55#2,4:269\n62#2,4:276\n1#3:273\n1855#4,2:274\n*S KotlinDebug\n*F\n+ 1 MediaAlbumSetView.kt\ncom/oplus/gallery/albumsetpage/albumset/view/MediaAlbumSetView\n*L\n167#1:265,4\n170#1:269,4\n252#1:276,4\n220#1:274,2\n*E\n"})
/* loaded from: classes8.dex */
public final class MediaAlbumSetView extends LinearLayout {
    public static final /* synthetic */ int i = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f13310a;
    public final View b;
    public final LinearLayout c;
    public final ViewGroup d;
    public MediaAlbumItemView e;
    public MediaAlbumItemView f;
    public MediaAlbumItemView g;
    public Function1<? super thc, Unit> h;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MediaAlbumSetView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final MediaAlbumItemView a(thc thc) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MediaAlbumItemView mediaAlbumItemView = new MediaAlbumItemView(context, null, 0, 14, 0);
        mediaAlbumItemView.setOnClickListener(new vhc(0, this, thc));
        mediaAlbumItemView.a(thc);
        return mediaAlbumItemView;
    }

    public final void b() {
        ViewGroup viewGroup = this.d;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            MediaAlbumItemView mediaAlbumItemView = null;
            if (i2 != viewGroup.getChildCount() - 1) {
                View childAt2 = viewGroup.getChildAt(i2);
                if (childAt2 instanceof MediaAlbumItemView) {
                    mediaAlbumItemView = (MediaAlbumItemView) childAt2;
                }
                if (mediaAlbumItemView != null) {
                    mediaAlbumItemView.setItemDividerVisibility(true);
                }
            } else {
                View childAt3 = viewGroup.getChildAt(i2);
                if (childAt3 instanceof MediaAlbumItemView) {
                    mediaAlbumItemView = (MediaAlbumItemView) childAt3;
                }
                if (mediaAlbumItemView != null) {
                    mediaAlbumItemView.setItemDividerVisibility(false);
                }
            }
            COUICardListHelper.setItemCardBackground(childAt, COUICardListHelper.getPositionInGroup(viewGroup.getChildCount(), i2));
        }
    }

    public final void c(List<thc> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "entryList");
        Intrinsics.checkNotNullParameter(list, "entryList");
        boolean isEmpty = list.isEmpty();
        ViewGroup viewGroup = this.f13310a;
        View view = this.b;
        if (isEmpty) {
            view.setVisibility(8);
            viewGroup.setVisibility(8);
        } else {
            view.setVisibility(0);
            viewGroup.setVisibility(0);
        }
        int size = list.size();
        int i2 = 0;
        while (true) {
            MediaAlbumItemView mediaAlbumItemView = null;
            if (i2 >= size) {
                break;
            }
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof MediaAlbumItemView) {
                mediaAlbumItemView = (MediaAlbumItemView) childAt;
            }
            if (mediaAlbumItemView == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                mediaAlbumItemView = new MediaAlbumItemView(context, null, 0, 14, 0);
                viewGroup.addView(mediaAlbumItemView);
            }
            thc thc = list.get(i2);
            int size2 = list.size();
            mediaAlbumItemView.setOnClickListener(new whc(0, this, thc));
            mediaAlbumItemView.a(thc);
            if (i2 != size2 - 1) {
                z = true;
            } else {
                z = false;
            }
            mediaAlbumItemView.setItemDividerVisibility(z);
            COUICardListHelper.setItemCardBackground(mediaAlbumItemView, COUICardListHelper.getPositionInGroup(size2, i2));
            i2++;
        }
        kg8.e("MediaTypeAlbumSetView", "updateAlbumSet entryList.size=" + list.size() + " mediaTypeAlbumsContainer.childCount=" + viewGroup.getChildCount(), null);
        Iterator<Integer> it = RangesKt.downTo(viewGroup.getChildCount() + -1, list.size()).iterator();
        while (it.hasNext()) {
            viewGroup.removeViewAt(((IntIterator) it).nextInt());
        }
    }

    public final void d() {
        int i2;
        if (this.b.getVisibility() == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ogj.j(context)) {
                i2 = (getContext().getResources().getDimensionPixelSize(R$dimen.main_all_album_fragment_album_padding_start_and_end) + getContext().getResources().getDimensionPixelSize(R$dimen.main_all_album_fragment_recycler_view_horizontal_padding)) - (getContext().getResources().getDimensionPixelSize(R$dimen.common_media_item_margin_horizontal) * 2);
            } else {
                i2 = 0;
            }
            zln.r(this.b, i2, 0, 0, 0, 14);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.aiunit.vision.thc r6) {
        /*
            r5 = this;
            com.oplus.aiunit.vision.ybf r0 = com.oplus.aiunit.vision.ybf.f12484a
            android.content.Context r1 = r5.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0.getClass()
            boolean r0 = com.oplus.aiunit.vision.ybf.c(r1)
            java.lang.String r1 = "MediaTypeAlbumSetView"
            r2 = 0
            if (r0 != 0) goto L_0x001e
            java.lang.String r5 = "updatePhotoCleanEntry, not support photoClean"
            com.oplus.aiunit.vision.kg8.e(r1, r5, r2)
            return
        L_0x001e:
            android.view.ViewGroup r0 = r5.d
            if (r6 == 0) goto L_0x0057
            com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView r3 = r5.g
            if (r3 == 0) goto L_0x002c
            r3.a(r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            goto L_0x0058
        L_0x002c:
            com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView r6 = r5.a(r6)
            r5.g = r6
            java.lang.String r6 = "updatePhotoCleanEntry addView photoClean"
            com.oplus.aiunit.vision.kg8.e(r1, r6, r2)
            com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView r6 = r5.f
            r3 = 1
            if (r6 == 0) goto L_0x0048
            com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView r6 = r5.g
            int r4 = r0.getChildCount()
            int r4 = r4 - r3
            r0.addView(r6, r4)
            goto L_0x004d
        L_0x0048:
            com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView r6 = r5.g
            r0.addView(r6)
        L_0x004d:
            com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView r6 = r5.g
            if (r6 == 0) goto L_0x0057
            r6.setItemDividerVisibility(r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            goto L_0x0058
        L_0x0057:
            r6 = r2
        L_0x0058:
            if (r6 != 0) goto L_0x0082
            com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView r6 = r5.g
            if (r6 == 0) goto L_0x0067
            java.lang.String r3 = "updatePhotoCleanEntry removeView PhotoClean"
            com.oplus.aiunit.vision.kg8.e(r1, r3, r2)
            r0.removeView(r6)
        L_0x0067:
            java.lang.String r6 = "updatePhotoCleanEntry PhotoClean set null"
            com.oplus.aiunit.vision.kg8.e(r1, r6, r2)
            r5.g = r2
            int r6 = r0.getChildCount()
            if (r6 != 0) goto L_0x0082
            java.lang.String r6 = "updatePhotoCleanEntry mediaTypeDataContainer GONE"
            com.oplus.aiunit.vision.kg8.e(r1, r6, r2)
            android.widget.LinearLayout r6 = r5.c
            r0 = 8
            r6.setVisibility(r0)
        L_0x0082:
            r5.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumSetView.e(com.oplus.aiunit.vision.thc):void");
    }

    public final void f(thc thc) {
        Unit unit;
        Unit unit2;
        kg8.e("MediaTypeAlbumSetView", "updateRecycleEntry entry : " + thc, null);
        LinearLayout linearLayout = this.c;
        ViewGroup viewGroup = this.d;
        if (thc == null) {
            unit = null;
        } else if (thc.f != 0 || thc.c != -1) {
            linearLayout.setVisibility(0);
            MediaAlbumItemView mediaAlbumItemView = this.f;
            if (mediaAlbumItemView != null) {
                mediaAlbumItemView.a(thc);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                this.f = a(thc);
                kg8.e("MediaTypeAlbumSetView", "updateRecycleEntry addView Recycle", null);
                viewGroup.addView(this.f);
            }
            unit = Unit.INSTANCE;
        } else {
            return;
        }
        if (unit == null) {
            MediaAlbumItemView mediaAlbumItemView2 = this.f;
            if (mediaAlbumItemView2 != null) {
                kg8.e("MediaTypeAlbumSetView", "updateRecycleEntry removeView Recycle", null);
                viewGroup.removeView(mediaAlbumItemView2);
            }
            kg8.e("MediaTypeAlbumSetView", "updateRecycleEntry recentlyDeletedAlbum set null", null);
            this.f = null;
            if (viewGroup.getChildCount() == 0) {
                kg8.e("MediaTypeAlbumSetView", "updateRecycleEntry mediaTypeDataContainer GONE", null);
                linearLayout.setVisibility(8);
            }
        }
        b();
    }

    public final void g(thc thc) {
        Unit unit;
        Intrinsics.checkNotNullParameter(thc, TrackHelper.KEY_ENTRY);
        boolean e = bq4.e("feature_is_support_safe_box_album", false, 6);
        boolean d = bq4.d("show_safe_box_album", true, true);
        LinearLayout linearLayout = this.c;
        ViewGroup viewGroup = this.d;
        if (!e || !d) {
            MediaAlbumItemView mediaAlbumItemView = this.e;
            if (mediaAlbumItemView != null) {
                kg8.e("MediaTypeAlbumSetView", "updateSafeBoxEntry removeView SafeBox", null);
                viewGroup.removeView(mediaAlbumItemView);
            }
            kg8.e("MediaTypeAlbumSetView", "updateSafeBoxEntry safeBoxAlbum set null", null);
            this.e = null;
            if (viewGroup.getChildCount() == 0) {
                kg8.e("MediaTypeAlbumSetView", "updateSafeBoxEntry mediaTypeDataContainer GONE", null);
                linearLayout.setVisibility(8);
            }
        } else {
            linearLayout.setVisibility(0);
            MediaAlbumItemView mediaAlbumItemView2 = this.e;
            if (mediaAlbumItemView2 != null) {
                mediaAlbumItemView2.a(thc);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.e = a(thc);
                kg8.e("MediaTypeAlbumSetView", "updateSafeBoxEntry addView SafeBox", null);
                viewGroup.addView(this.e, 0);
            }
            MediaAlbumItemView mediaAlbumItemView3 = this.e;
            if (mediaAlbumItemView3 != null) {
                mediaAlbumItemView3.setItemDividerVisibility(true);
            }
        }
        b();
    }

    public final ViewGroup getMediaTypeAlbumsContainer() {
        return this.f13310a;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.thc, kotlin.Unit>, kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.thc, kotlin.Unit> */
    public final Function1<thc, Unit> getOnClickCallback() {
        return this.h;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    public final void setOnClickCallback(Function1<? super thc, Unit> function1) {
        this.h = function1;
    }

    public final void setViewEnable(boolean z) {
        ViewGroup viewGroup = this.f13310a;
        viewGroup.setEnabled(z);
        ViewGroup viewGroup2 = this.d;
        viewGroup2.setEnabled(z);
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            viewGroup.getChildAt(i2).setEnabled(z);
        }
        int childCount2 = viewGroup2.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            viewGroup2.getChildAt(i3).setEnabled(z);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MediaAlbumSetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MediaAlbumSetView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MediaAlbumSetView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            int r3 = com.oplus.gallery.basebiz.R$layout.main_media_album_set_layout
            r4 = 1
            r2.inflate(r3, r1, r4)
            r1.setOrientation(r4)
            int r2 = com.oplus.gallery.basebiz.R$id.media_type_title
            android.view.View r2 = r1.findViewById(r2)
            java.lang.String r3 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r1.b = r2
            r1.d()
            int r4 = com.oplus.gallery.basebiz.R$id.media_type_data_container
            android.view.View r4 = r1.findViewById(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r1.c = r4
            int r4 = com.oplus.gallery.basebiz.R$id.media_type_album_container
            android.view.View r4 = r1.findViewById(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            r1.f13310a = r4
            int r5 = com.oplus.gallery.basebiz.R$id.media_album_set_bottom_container
            android.view.View r5 = r1.findViewById(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r1.d = r5
            r1 = 8
            r2.setVisibility(r1)
            r4.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumSetView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    @VisibleForTesting
    public static /* synthetic */ void getMediaTypeAlbumsContainer$annotations() {
    }
}
