package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumViewDataBinding.kt\ncom/oplus/gallery/sharedalbumpage/ui/binding/SharedAlbumViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
/* loaded from: classes10.dex */
public final class yhk extends bob<whk> {
    public static final /* synthetic */ int n = 0;
    public final Fragment f;
    public final jlb g;
    public final Function0<dj0> h;
    public SlotView i;
    public AppCompatTextView j;
    public AppCompatTextView k;
    public AppCompatTextView l;
    public final StyleData m;

    public /* synthetic */ yhk(Context context, BaseSharedAlbumTabListFragment baseSharedAlbumTabListFragment) {
        this(context, baseSharedAlbumTabListFragment, new jlb(), null);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new yhk(context, this.f, this.g, this.h);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00ef, code lost:
        if (r0 == 103) goto L_0x00f1;
     */
    @Override // com.oplus.aiunit.vision.gy1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder r9, int r10, com.oplus.aiunit.vision.uln r11) {
        /*
        // Method dump skipped, instructions count: 331
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yhk.e(com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder, int, com.oplus.aiunit.vision.uln):void");
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(R$layout.share_card_albumset_item, (ViewGroup) null, false);
        this.i = (SlotView) inflate.findViewById(R$id.iv_card_albumset_cover);
        this.j = (AppCompatTextView) inflate.findViewById(R$id.tv_card_albumset_sub_title);
        this.k = (AppCompatTextView) inflate.findViewById(R$id.tv_card_albumset_title);
        this.l = (AppCompatTextView) inflate.findViewById(R$id.tv_card_albumset_resource);
        bt7.a(null, inflate, new COUIPressFeedbackHelper(this.i, 0));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function0<? extends com.oplus.aiunit.vision.dj0> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yhk(Context context, Fragment fragment, jlb jlb, Function0<? extends dj0> function0) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
        this.f = fragment;
        this.g = jlb;
        this.h = function0;
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(context.getResources().getDimension(R$dimen.label_album_set_item_cover_corners_radius)));
        styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(context.getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
        styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(context.getColor(R$color.common_round_drawable_frame_stroke_color)));
        styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, R$attr.gColorPressBackground)));
        this.m = styleData;
    }
}
