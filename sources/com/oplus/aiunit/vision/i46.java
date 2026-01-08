package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.albumsetpage.R$drawable;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditShortcutAlbumSetViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nEditShortcutAlbumSetViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditShortcutAlbumSetViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/viewdata/EditShortcutAlbumSetViewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,162:1\n262#2,2:163\n*S KotlinDebug\n*F\n+ 1 EditShortcutAlbumSetViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/viewdata/EditShortcutAlbumSetViewDataBinding\n*L\n100#1:163,2\n*E\n"})
/* loaded from: classes8.dex */
public final class i46 extends lm0 {
    public final boolean r;
    public final Function2<? super Integer, ? super AlbumViewData, Unit> s;
    public final Drawable t;
    public ImageView u;
    public final String v;

    /* compiled from: EditShortcutAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: EditShortcutAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i46(Context context, ina ina, boolean z, Function2<? super Integer, ? super AlbumViewData, Unit> function2) {
        super(context, false, ina, a.INSTANCE, b.INSTANCE, 0, 32);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function2, "onClick");
        this.r = z;
        this.s = function2;
        this.t = ina != null ? ggl.d(new ggl(new StyleData()), AppCompatResources.getDrawable(context, R$drawable.edit_shortcut_placeholder), null, 6) : null;
        String string = context.getString(R$string.base_back_title_with_no_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.v = string;
    }

    @Override // com.oplus.aiunit.vision.lm0
    public final Drawable A() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.lm0
    /* renamed from: B */
    public final void e(BaseListViewHolder<AlbumViewData> baseListViewHolder, int i, AlbumViewData albumViewData) {
        boolean z;
        boolean z2;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        super.e(baseListViewHolder, i, albumViewData);
        if (albumViewData != null) {
            View view = baseListViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            String title = albumViewData.getTitle();
            boolean z3 = false;
            if (title == null || title.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            String str = this.v;
            if (z) {
                title = str;
            }
            boolean h = x76.h(albumViewData);
            boolean z4 = this.r;
            if (!z4) {
                d36.a(view, h, title, true, albumViewData.getTotalCount());
            } else if (view != null) {
                view.setContentDescription(title);
            }
            view.setOnClickListener(new h46(0, this, baseListViewHolder, albumViewData));
            ImageView imageView = this.u;
            if (imageView != null) {
                Bundle supportedAbilities = albumViewData.getSupportedAbilities();
                if (supportedAbilities == null || !supportedAbilities.getBoolean(AlbumViewData.SUPPORT_CAN_MOVE_OUT)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                ImageView imageView2 = this.u;
                if (imageView2 != null) {
                    if (!x76.h(albumViewData)) {
                        i3 = com.oplus.gallery.basebiz.R$drawable.common_icon_edit_add;
                        imageView2.setContentDescription(null);
                    } else if (z4) {
                        i3 = com.oplus.gallery.basebiz.R$drawable.common_icon_edit_delete;
                        imageView2.setContentDescription(imageView2.getContext().getString(R$string.remove));
                    } else {
                        i3 = com.oplus.gallery.basebiz.R$drawable.common_icon_edit_added_successfully;
                        String title2 = albumViewData.getTitle();
                        if (title2 == null || title2.length() == 0) {
                            z3 = true;
                        }
                        if (!z3) {
                            str = title2;
                        }
                        d36.a(imageView2, true, str, true, albumViewData.getTotalCount());
                    }
                    imageView2.setImageResource(i3);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new i46(context, this.f, this.r, this.s);
    }

    @Override // com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.shortcut_album_set_edit_item, viewGroup, false);
        this.l = (SlotView) inflate.findViewById(R$id.base_album_set_item);
        this.m = (TextView) inflate.findViewById(R$id.albumset_title);
        this.u = (ImageView) inflate.findViewById(R$id.ivStatus);
        t(null);
        bt7.a(null, inflate, new COUIPressFeedbackHelper(this.l, 0));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.lm0
    public final bob v(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new i46(context, this.f, this.r, this.s);
    }

    @Override // com.oplus.aiunit.vision.lm0
    public final String x() {
        return this.v;
    }
}
