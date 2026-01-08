package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.ofi;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.aiunitdownload.RefuseNextAction;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class b7g extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $isCallFromXDRDialog;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ Drawable $preThumbnail;
    final /* synthetic */ x6g this$0;

    /* compiled from: PhotoMenuEditActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a implements rb7 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ x6g f2241a;
        public final /* synthetic */ qlc b;
        public final /* synthetic */ Function0<Unit> c;
        public final /* synthetic */ Drawable d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ ob9 f;

        /* compiled from: PhotoMenuEditActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.b7g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0104a extends Lambda implements Function0<String> {
            public static final C0104a INSTANCE = new C0104a();

            public C0104a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onEnter] success, go to editablePage!";
            }
        }

        /* compiled from: PhotoMenuEditActionRule.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onRefuse] refuse to install AI-GroupPhoto, return!";
            }
        }

        /* compiled from: PhotoMenuEditActionRule.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onRetryLoadSo] maybe install failed, just return!";
            }
        }

        public a(x6g x6g, qlc qlc, Function0<Unit> function0, Drawable drawable, boolean z, ob9 ob9) {
            this.f2241a = x6g;
            this.b = qlc;
            this.c = function0;
            this.d = drawable;
            this.e = z;
            this.f = ob9;
        }

        @Override // com.oplus.aiunit.vision.rb7
        public final void a(RefuseNextAction refuseNextAction) {
            kg8.c("PhotoMenuEditActionRule", 3, b.INSTANCE);
            this.c.invoke();
            ob9 ob9 = this.f;
            ob9.getClass();
            kg8.i("GroupPhotoEntranceHelper", mb9.INSTANCE, 2);
            ob9.e = null;
            mc9.g.e = null;
        }

        @Override // com.oplus.aiunit.vision.rb7
        public final void b() {
            kg8.c("PhotoMenuEditActionRule", 3, C0104a.INSTANCE);
            VideoEditSpecHelper videoEditSpecHelper = x6g.z;
            this.f2241a.y(this.b, this.c, this.d, this.e);
            ob9 ob9 = this.f;
            ob9.getClass();
            kg8.i("GroupPhotoEntranceHelper", mb9.INSTANCE, 2);
            ob9.e = null;
            mc9.g.e = null;
        }

        @Override // com.oplus.aiunit.vision.rb7
        public final void c() {
            kg8.c("PhotoMenuEditActionRule", 3, c.INSTANCE);
            this.c.invoke();
            ob9 ob9 = this.f;
            ob9.getClass();
            kg8.i("GroupPhotoEntranceHelper", mb9.INSTANCE, 2);
            ob9.e = null;
            mc9.g.e = null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b7g(x6g x6g, qlc qlc, Function0<Unit> function0, Drawable drawable, boolean z) {
        super(0);
        this.this$0 = x6g;
        this.$mediaItem = qlc;
        this.$onDone = function0;
        this.$preThumbnail = drawable;
        this.$isCallFromXDRDialog = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        FragmentActivity activity;
        BaseFragment baseFragment = this.this$0.k;
        PhotoFragment photoFragment = baseFragment instanceof PhotoFragment ? (PhotoFragment) baseFragment : null;
        if (photoFragment != null && (activity = photoFragment.getActivity()) != null) {
            x6g x6g = this.this$0;
            qlc qlc = this.$mediaItem;
            Function0<Unit> function0 = this.$onDone;
            Drawable drawable = this.$preThumbnail;
            boolean z = this.$isCallFromXDRDialog;
            ob9 ob9 = new ob9(activity);
            a aVar = new a(x6g, qlc, function0, drawable, z, ob9);
            Intrinsics.checkNotNullParameter(aVar, "listener");
            kg8.i("GroupPhotoEntranceHelper", nb9.INSTANCE, 2);
            ob9.e = aVar;
            mc9 mc9 = mc9.g;
            if (mc9.f) {
                kg8.P("GroupPhotoEntranceHelper", null, kb9.INSTANCE, 2);
                rb7 rb7 = ob9.e;
                if (rb7 != null) {
                    rb7.a(null);
                    return;
                }
                return;
            }
            mc9.e = new lb9(ob9);
            ofi.a aVar2 = new ofi.a();
            Intrinsics.checkNotNullParameter(aVar2, "alertChainBuilder");
            wn0<Bundle> wn0 = new wn0<>(aVar2);
            Context context = ob9.d;
            wn0.a(new xf9(context));
            wn0.a(new wwh(context, R$string.authorizing_ai_group_photo_statement));
            wn0.a(new bid(ob9.d, com.oplus.gallery.photo_page.R$string.photopage_group_photo_no_network_tips_content, com.oplus.gallery.photo_page.R$string.photopage_group_photo_no_network_tips_title, null, 8));
            wn0.a(new wc9(context));
            wn0.a(new eb9(context));
            wn0.a(new lc9(context));
            ob9.c = wn0;
            wn0.c(ob9.f);
            ob9.b = false;
            wn0.b(ob9.f10100a);
        }
    }
}
