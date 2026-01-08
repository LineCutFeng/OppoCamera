package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTitleBinding;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditTitleAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditShortcutTitleViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nEditShortcutTitleViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditShortcutTitleViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/viewdata/EditShortcutTitleViewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,88:1\n262#2,2:89\n*S KotlinDebug\n*F\n+ 1 EditShortcutTitleViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/viewdata/EditShortcutTitleViewDataBinding\n*L\n73#1:89,2\n*E\n"})
/* loaded from: classes8.dex */
public final class u76 extends bob<AlbumViewData> {
    public static final /* synthetic */ int j = 0;
    public final Function0<Lifecycle> f;
    public final Function1<EditGroupType, Boolean> g;
    public final Function2<Integer, AlbumSetTitleBinding, Boolean> h;
    public AlbumSetTitleBinding i;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function0<? extends androidx.lifecycle.Lifecycle> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType, java.lang.Boolean> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTitleBinding, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u76(Context context, Function0<? extends Lifecycle> function0, Function1<? super EditGroupType, Boolean> function1, Function2<? super Integer, ? super AlbumSetTitleBinding, Boolean> function2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "lifecycleGetter");
        Intrinsics.checkNotNullParameter(function1, "isFoldGetter");
        Intrinsics.checkNotNullParameter(function2, "onFoldIconClick");
        this.f = function0;
        this.g = function1;
        this.h = function2;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new u76(context, this.f, this.g, this.h);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        String str;
        boolean z;
        int i2;
        ViewGroup viewGroup;
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        AlbumViewData albumViewData = (AlbumViewData) uln;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        int i3 = 8;
        if (!(albumViewData instanceof EditTitleAlbumViewData)) {
            AlbumSetTitleBinding albumSetTitleBinding = this.i;
            if (albumSetTitleBinding != null && (viewGroup = albumSetTitleBinding.f13315a) != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        AlbumSetTitleBinding albumSetTitleBinding2 = this.i;
        if (albumSetTitleBinding2 != null) {
            ViewGroup viewGroup2 = albumSetTitleBinding2.f13315a;
            if (viewGroup2 != null) {
                viewGroup2.setTag(albumViewData);
            }
            t76 t76 = new t76(this, albumViewData);
            Intrinsics.checkNotNullParameter(t76, "<set-?>");
            albumSetTitleBinding2.d = t76;
            ViewGroup viewGroup3 = albumSetTitleBinding2.f13315a;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            EditTitleAlbumViewData editTitleAlbumViewData = (EditTitleAlbumViewData) albumViewData;
            String title = editTitleAlbumViewData.getTitle();
            TextView textView = albumSetTitleBinding2.b;
            if (textView != null) {
                if (title == null) {
                    str = "";
                } else {
                    str = title;
                }
                textView.setText(str);
                if (title == null || title.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                textView.setVisibility(i2);
            }
            ImageView imageView = albumSetTitleBinding2.c;
            if (imageView != null) {
                if (editTitleAlbumViewData.getShowArrow()) {
                    i3 = 0;
                }
                imageView.setVisibility(i3);
            }
            albumSetTitleBinding2.b(this.g.invoke(x76.f(EditGroupType.Shortcut, albumViewData)).booleanValue());
            ImageView imageView2 = albumSetTitleBinding2.c;
            if (imageView2 != null) {
                imageView2.setOnClickListener(new View.OnClickListener(baseListViewHolder, albumSetTitleBinding2) { // from class: com.oplus.aiunit.vision.s76
                    public final /* synthetic */ BaseListViewHolder b;
                    public final /* synthetic */ AlbumSetTitleBinding c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        u76 u76 = u76.this;
                        Intrinsics.checkNotNullParameter(u76, "this$0");
                        BaseListViewHolder baseListViewHolder2 = this.b;
                        Intrinsics.checkNotNullParameter(baseListViewHolder2, "$itemViewHolder");
                        AlbumSetTitleBinding albumSetTitleBinding3 = this.c;
                        Intrinsics.checkNotNullParameter(albumSetTitleBinding3, "$this_apply");
                        if (!e8k.g()) {
                            u76.h.invoke(Integer.valueOf(baseListViewHolder2.getBindingAdapterPosition()), albumSetTitleBinding3);
                        }
                    }
                });
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(R$layout.album_set_edit_title, viewGroup, false);
        this.i = new AlbumSetTitleBinding(this.f.invoke(), inflate);
        Intrinsics.checkNotNull(inflate);
        return inflate;
    }
}
