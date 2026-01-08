package com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.bg0;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.bok;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.kg0;
import com.oplus.aiunit.vision.uln;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.b;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumGroupSortViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nAlbumGroupSortViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumGroupSortViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/albumgroupsort/AlbumGroupSortViewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,134:1\n262#2,2:135\n*S KotlinDebug\n*F\n+ 1 AlbumGroupSortViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/albumgroupsort/AlbumGroupSortViewDataBinding\n*L\n95#1:135,2\n*E\n"})
/* loaded from: classes8.dex */
public final class b extends bob<kg0> {
    public static final /* synthetic */ int o = 0;
    public final a f;
    public AppCompatImageView g;
    public TextView h;
    public COUICheckBox i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    /* compiled from: AlbumGroupSortViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(kg0 kg0, BaseListViewHolder baseListViewHolder);
    }

    /* compiled from: AlbumGroupSortViewDataBinding.kt */
    /* renamed from: com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.b$b  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0622b extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0622b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$context.getResources().getString(R$string.album_group_commonly_used);
        }
    }

    /* compiled from: AlbumGroupSortViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$context.getResources().getString(R$string.main_title_mediatype);
        }
    }

    /* compiled from: AlbumGroupSortViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$context.getResources().getString(R$string.album_group_more_project);
        }
    }

    /* compiled from: AlbumGroupSortViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$context.getResources().getString(R$string.model_title_more_album);
        }
    }

    /* compiled from: AlbumGroupSortViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$context.getResources().getString(R$string.main_title_picked);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = aVar;
        this.j = LazyKt.lazy(new C0622b(context));
        this.k = LazyKt.lazy(new e(context));
        this.l = LazyKt.lazy(new f(context));
        this.m = LazyKt.lazy(new d(context));
        this.n = LazyKt.lazy(new c(context));
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new b(context, this.f);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        Integer num;
        String str;
        boolean z;
        int i2;
        bg0 bg0;
        bg0 bg02;
        bg0 bg03;
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        kg0 kg0 = (kg0) uln;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        if (kg0 == null || (bg03 = kg0.f6292a) == null) {
            num = null;
        } else {
            num = Integer.valueOf(bg03.f2347a);
        }
        int i3 = 2;
        boolean z2 = true;
        if (num != null && num.intValue() == 0) {
            str = (String) this.j.getValue();
        } else if (num != null && num.intValue() == 1) {
            str = (String) this.k.getValue();
        } else if (num != null && num.intValue() == 2) {
            str = (String) this.l.getValue();
        } else if (num != null && num.intValue() == 4) {
            str = (String) this.m.getValue();
        } else if (num != null && num.intValue() == 3) {
            str = (String) this.n.getValue();
        } else {
            str = "";
        }
        Intrinsics.checkNotNull(str);
        baseListViewHolder.f15517a.setContentDescription(str);
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(str);
        }
        AppCompatImageView appCompatImageView = this.g;
        if (appCompatImageView != null) {
            appCompatImageView.setOnTouchListener(new View.OnTouchListener(this, baseListViewHolder) { // from class: com.oplus.aiunit.vision.lg0
                public final /* synthetic */ b b;
                public final /* synthetic */ BaseListViewHolder c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    b.a aVar;
                    b bVar = this.b;
                    Intrinsics.checkNotNullParameter(bVar, "this$0");
                    BaseListViewHolder baseListViewHolder2 = this.c;
                    Intrinsics.checkNotNullParameter(baseListViewHolder2, "$itemViewHolder");
                    if (motionEvent.getAction() == 0) {
                        kg0 kg02 = kg0.this;
                        if (kg02 == null || (aVar = bVar.f) == null) {
                            return true;
                        }
                        baseListViewHolder2.getItemViewType();
                        aVar.a(kg02, baseListViewHolder2);
                        return true;
                    }
                    kg8.b("AlbumGroupSortViewDataBinding", 3, "onTouch " + motionEvent.getAction());
                    return true;
                }
            });
        }
        COUICheckBox cOUICheckBox = this.i;
        if (cOUICheckBox != null) {
            if (kg0 == null || (bg02 = kg0.f6292a) == null || bg02.f2347a != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            cOUICheckBox.setVisibility(i2);
            if (kg0 == null || (bg0 = kg0.f6292a) == null || bg0.d != 1) {
                z2 = false;
            }
            if (!z2) {
                i3 = 0;
            }
            cOUICheckBox.setState(i3);
            cOUICheckBox.setOnStateChangeListener(new bok(kg0));
        }
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(R$layout.album_group_sort_recycle_item, viewGroup, false);
        this.g = (AppCompatImageView) inflate.findViewById(R$id.sort_icon_view);
        this.h = (TextView) inflate.findViewById(R$id.title_text);
        this.i = (COUICheckBox) inflate.findViewById(R$id.album_type_sort_check_box);
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }
}
