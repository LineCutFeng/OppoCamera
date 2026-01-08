package com.oplus.aiunit.vision;

import androidx.lifecycle.LiveData;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.support.appcompat.R$color;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumSetMenuManager.kt */
@SourceDebugExtension({"SMAP\nAlbumSetMenuManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetMenuManager.kt\ncom/oplus/gallery/albumsetpage/selection/albums/ui/AlbumSetMenuManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,341:1\n1#2:342\n*E\n"})
/* loaded from: classes8.dex */
public final class ti0 {
    public static final int h = R$id.base_view_arg_bundle_key;
    public static final Lazy<zwc> i = LazyKt.lazy(g.INSTANCE);
    public static final Lazy<zwc> j = LazyKt.lazy(f.INSTANCE);
    public static final Lazy<zwc> k = LazyKt.lazy(e.INSTANCE);
    public static final Lazy<zwc> l = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<zwc> m = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<zwc> n = LazyKt.lazy(c.INSTANCE);
    public static final Lazy<zwc> o = LazyKt.lazy(d.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final qmb f10359a;
    public fma b;
    public a92 f;
    public final Lazy c = LazyKt.lazy(l.INSTANCE);
    public final Lazy d = LazyKt.lazy(j.INSTANCE);
    public final Lazy e = LazyKt.lazy(new i(this));
    public final Lazy g = LazyKt.lazy(new k(this));

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<zwc> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final zwc invoke() {
            return new zwc(R$string.base_comfirm_delete, false, R$color.coui_color_error, 12);
        }
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<zwc> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final zwc invoke() {
            return new zwc(R$string.add_to_short_cut_album_set, false, com.oplus.gallery.basebiz.R$color.shortcut_album_menu_text_default_color, 12);
        }
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<zwc> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final zwc invoke() {
            return new zwc(R$string.base_put_in_side_pane, false, com.oplus.gallery.basebiz.R$color.shortcut_album_menu_text_default_color, 12);
        }
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<zwc> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final zwc invoke() {
            return new zwc(R$string.base_put_in_side_pane, false, R$color.coui_button_sub_text_disable, 12);
        }
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<zwc> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final zwc invoke() {
            return new zwc(R$string.shortcut_album_move_out_nemu, false, com.oplus.gallery.basebiz.R$color.shortcut_album_menu_text_default_color, 12);
        }
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<zwc> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final zwc invoke() {
            return new zwc(R$string.base_rename_photo, false, com.oplus.gallery.basebiz.R$color.shortcut_album_menu_text_default_color, 12);
        }
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<zwc> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final zwc invoke() {
            return new zwc(R$string.base_safe_encryption_nemu, false, com.oplus.gallery.basebiz.R$color.shortcut_album_menu_text_default_color, 12);
        }
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class h {
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<di0> {
        final /* synthetic */ ti0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(ti0 ti0) {
            super(0);
            this.this$0 = ti0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final di0 invoke() {
            return new di0(this.this$0.f10359a);
        }
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_album_safe_box", false, 6));
        }
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<LiveData<pwc>> {
        final /* synthetic */ ti0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(ti0 ti0) {
            super(0);
            this.this$0 = ti0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LiveData<pwc> invoke() {
            ti0 ti0 = this.this$0;
            int i = ti0.h;
            return (LiveData) ((di0) ti0.e.getValue()).f.getValue();
        }
    }

    /* compiled from: AlbumSetMenuManager.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<mxc<zwc>> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final mxc<zwc> invoke() {
            return new mxc<>();
        }
    }

    static {
        new h();
    }

    public ti0(qmb qmb) {
        Intrinsics.checkNotNullParameter(qmb, "lifecycleFields");
        this.f10359a = qmb;
    }

    public static zwc a(AlbumViewData albumViewData) {
        int i2;
        boolean a2 = yg0.a(albumViewData.getAlbumId());
        if (a2) {
            i2 = com.oplus.gallery.basebiz.R$color.shortcut_album_menu_text_selected_color;
        } else {
            i2 = com.oplus.gallery.basebiz.R$color.shortcut_album_menu_text_default_color;
        }
        return new zwc(R$string.base_album_hide_on_album_home_page, a2, i2, 8);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (r1.getBoolean(com.oplus.gallery.basebiz.uikit.AlbumViewData.SUPPORT_IS_ADDED) == true) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.zwc b(com.oplus.gallery.basebiz.uikit.AlbumViewData r1) {
        /*
            android.os.Bundle r1 = r1.getSupportedAbilities()
            if (r1 == 0) goto L_0x0010
            java.lang.String r0 = "keyIsAdded"
            boolean r1 = r1.getBoolean(r0)
            r0 = 1
            if (r1 != r0) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            if (r0 == 0) goto L_0x001c
            kotlin.Lazy<com.oplus.aiunit.vision.zwc> r1 = com.oplus.aiunit.vision.ti0.k
            java.lang.Object r1 = r1.getValue()
            com.oplus.aiunit.vision.zwc r1 = (com.oplus.aiunit.vision.zwc) r1
            goto L_0x0024
        L_0x001c:
            kotlin.Lazy<com.oplus.aiunit.vision.zwc> r1 = com.oplus.aiunit.vision.ti0.m
            java.lang.Object r1 = r1.getValue()
            com.oplus.aiunit.vision.zwc r1 = (com.oplus.aiunit.vision.zwc) r1
        L_0x0024:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ti0.b(com.oplus.gallery.basebiz.uikit.AlbumViewData):com.oplus.aiunit.vision.zwc");
    }

    public static zwc c(AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        if (!nmk.f7656a.b(albumViewData.getId())) {
            return n.getValue();
        }
        return o.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }
}
