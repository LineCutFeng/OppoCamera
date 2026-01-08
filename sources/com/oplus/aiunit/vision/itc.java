package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.explorepage.R$id;
import com.oplus.gallery.explorepage.R$layout;
import com.oplus.gallery.framework.abilities.draganddrop.R$color;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.support.appcompat.R$attr;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MemoriesAlbumSetViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nMemoriesAlbumSetViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoriesAlbumSetViewDataBinding.kt\ncom/oplus/gallery/explorepage/memories/MemoriesAlbumSetViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n1#2:244\n*E\n"})
/* loaded from: classes8.dex */
public final class itc extends ch0<AlbumViewData> {
    public static final /* synthetic */ int q = 0;
    public final Function0<Boolean> g;
    public final Function0<Boolean> h;
    public COUICardView i;
    public ConstraintLayout j;
    public AppCompatImageView k;
    public TextView l;
    public TextView m;
    public umn<CheckBox> n;
    public final Lazy o;
    public final Lazy p;

    /* compiled from: MemoriesAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<TextView> {
        final /* synthetic */ Context $context;
        final /* synthetic */ itc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, itc itc) {
            super(0);
            this.$context = context;
            this.this$0 = itc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = new TextView(this.$context);
            itc itc = this.this$0;
            textView.setTextColor(-65536);
            textView.setTextSize(30.0f);
            int i = itc.q;
            View i2 = itc.i();
            ViewGroup viewGroup = i2 instanceof ViewGroup ? (ViewGroup) i2 : null;
            if (viewGroup != null) {
                viewGroup.addView(textView);
            }
            return textView;
        }
    }

    /* compiled from: MemoriesAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<PorterDuffColorFilter> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PorterDuffColorFilter invoke() {
            return new PorterDuffColorFilter(this.$context.getColor(R$color.common_drag_item_selected_mask), PorterDuff.Mode.SRC_ATOP);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public itc(Context context, ina ina, Function0<Boolean> function0, Function0<Boolean> function02) {
        super(context, ina);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(function02, "checkboxAnimEnableGet");
        this.g = function0;
        this.h = function02;
        this.o = LazyKt.lazy(new b(context));
        this.p = LazyKt.lazy(new a(context, this));
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new itc(context, this.f, this.g, this.h);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        Drawable drawable;
        Drawable drawable2;
        AppCompatImageView appCompatImageView;
        Drawable drawable3;
        boolean z;
        boolean z2;
        String str;
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        AlbumViewData albumViewData = (AlbumViewData) uln;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        if (bi8.g()) {
            kg8.c("MemoriesAlbumSetViewDataBinding", 3, new jtc(i));
        }
        View view = baseListViewHolder.f15517a;
        if (albumViewData != null) {
            view.setTag(albumViewData);
            String str2 = "";
            if (bi8.g()) {
                TextView textView = (TextView) this.p.getValue();
                String num = Integer.valueOf(albumViewData.getPosition()).toString();
                if (num == null) {
                    num = str2;
                }
                textView.setText(num);
            }
            TextView textView2 = this.l;
            boolean z3 = false;
            if (textView2 != null) {
                String title = albumViewData.getTitle();
                if (title == null || title.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    str = this.f4837a.getResources().getString(R$string.base_back_title_with_no_name);
                } else {
                    str = albumViewData.getTitle();
                }
                textView2.setText(str);
            }
            TextView textView3 = this.m;
            if (textView3 != null) {
                String subTitle = albumViewData.getSubTitle();
                if (subTitle != null) {
                    str2 = subTitle;
                }
                textView3.setText(str2);
            }
            umn<CheckBox> umn = this.n;
            if (umn != null) {
                if (!rmn.b(h()) || !rmn.a(h())) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    CheckBox a2 = umn.a();
                    a2.setVisibility(0);
                    a2.setPadding(0, 0, 0, 0);
                } else {
                    CheckBox checkBox = umn.b;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                }
                CheckBox checkBox2 = umn.b;
                if (checkBox2 != null) {
                    checkBox2.setButtonDrawable(R$drawable.base_shape_btn_check);
                }
            }
            m(a65.h(albumViewData), this.h.invoke().booleanValue());
            if (a65.h(albumViewData) && this.g.invoke().booleanValue()) {
                z3 = true;
            }
            if (z3) {
                AppCompatImageView appCompatImageView2 = this.k;
                if (appCompatImageView2 != null) {
                    appCompatImageView2.setColorFilter((ColorFilter) this.o.getValue());
                }
            } else {
                AppCompatImageView appCompatImageView3 = this.k;
                if (appCompatImageView3 != null) {
                    appCompatImageView3.clearColorFilter();
                }
                AppCompatImageView appCompatImageView4 = this.k;
                if (!(appCompatImageView4 == null || (drawable2 = appCompatImageView4.getDrawable()) == null || drawable2.getColorFilter() == null || (appCompatImageView = this.k) == null || (drawable3 = appCompatImageView.getDrawable()) == null)) {
                    drawable3.clearColorFilter();
                }
            }
            ax1 thumbnail = albumViewData.getThumbnail();
            Bitmap bitmap = null;
            if (thumbnail != null) {
                Intrinsics.checkNotNullParameter(thumbnail, "thumbnailTask");
                Intrinsics.checkNotNullParameter(albumViewData, "viewData");
                Intrinsics.checkNotNullParameter(view, "contentView");
                thumbnail.e = new ltc(albumViewData, new WeakReference(view), this, thumbnail);
                drawable = thumbnail.d();
            } else {
                drawable = null;
            }
            ax1 thumbnail2 = albumViewData.getThumbnail();
            if (thumbnail2 instanceof kdd) {
                bitmap = ((kdd) thumbnail2).r;
            } else if (thumbnail2 instanceof qvc) {
                bitmap = ((qvc) thumbnail2).o;
            } else {
                kg8.c("MemoriesAlbumSetViewDataBinding", 3, htc.INSTANCE);
            }
            v(drawable, bitmap);
        }
    }

    @Override // com.oplus.aiunit.vision.bob
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final View j(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.memories_album_set_item, viewGroup, false);
        this.i = (COUICardView) inflate.findViewById(R$id.memories_album_set_cardview);
        this.j = (ConstraintLayout) inflate.findViewById(R$id.memories_album_set_content_view);
        this.k = (AppCompatImageView) inflate.findViewById(R$id.image_full_cover);
        this.l = (TextView) inflate.findViewById(R$id.main_explorer_album_set_item_title_text);
        this.m = (TextView) inflate.findViewById(R$id.main_explorer_album_set_item_sub_title_text);
        View findViewById = inflate.findViewById(R$id.main_memories_album_set_item_checkbox);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.n = new umn<>((ViewStub) findViewById);
        t(null);
        bt7.a(null, inflate, new COUIPressFeedbackHelper(inflate, 0));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void m(boolean z, boolean z2) {
        CheckBox checkBox;
        umn<CheckBox> umn;
        CheckBox a2;
        umn<CheckBox> umn2 = this.n;
        if (umn2 != null) {
            checkBox = umn2.a();
        } else {
            checkBox = null;
        }
        if (checkBox != null) {
            checkBox.setChecked(z);
        }
        if (!z2 && (umn = this.n) != null && (a2 = umn.a()) != null) {
            a2.jumpDrawablesToCurrentState();
        }
    }

    @Override // com.oplus.aiunit.vision.ch0
    public final void t(Drawable drawable) {
        AppCompatImageView appCompatImageView = this.k;
        if (appCompatImageView != null && drawable != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
    }

    public final void v(Drawable drawable, Bitmap bitmap) {
        Unit unit;
        t(drawable);
        Context context = this.f4837a;
        if (bitmap != null) {
            ConstraintLayout constraintLayout = this.j;
            if (constraintLayout != null) {
                constraintLayout.setBackground(new BitmapDrawable(context.getResources(), bitmap));
            }
            TextView textView = this.l;
            if (textView != null) {
                textView.setTextColor(COUIContextUtil.getColor(context, com.oplus.gallery.basebiz.R$color.memories_album_set_title_text_color));
            }
            TextView textView2 = this.m;
            if (textView2 != null) {
                textView2.setTextColor(COUIContextUtil.getColor(context, com.oplus.gallery.basebiz.R$color.memories_album_set_subtitle_text_color));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        kg8.x("MemoriesAlbumSetViewDataBinding", 3, ktc.INSTANCE);
        COUICardView cOUICardView = this.i;
        if (cOUICardView != null) {
            cOUICardView.setCardBackgroundColor(COUIContextUtil.getAttrColor(context, R$attr.couiColorCardBackground));
        }
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setTextColor(COUIContextUtil.getColor(context, com.oplus.gallery.basebiz.R$color.memories_album_set_bg_blur_fail_title_text_color));
        }
        TextView textView4 = this.m;
        if (textView4 != null) {
            textView4.setTextColor(COUIContextUtil.getColor(context, com.oplus.gallery.basebiz.R$color.memories_album_set_bg_blur_fail_subtitle_text_color));
            Unit unit2 = Unit.INSTANCE;
        }
    }
}
