package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Size;
import com.oplus.aiunit.vision.ofi;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.aiunitdownload.RefuseNextAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* compiled from: EliminateEntranceHelper.kt */
/* loaded from: classes10.dex */
public final class v07 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11050a;
    public final Lazy b = LazyKt.lazy(t07.INSTANCE);
    public final Lazy c = LazyKt.lazy(new s07(this));
    public final Lazy d = LazyKt.lazy(new u07(this));

    /* compiled from: EliminateEntranceHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a implements rb7 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rb7 f11051a;
        public final /* synthetic */ v07 b;
        public final /* synthetic */ Size c;

        /* compiled from: EliminateEntranceHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.v07$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0504a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f11052a;

            static {
                int[] iArr = new int[RefuseNextAction.values().length];
                try {
                    iArr[RefuseNextAction.ACTION_USE_MAGIC_ELIMINATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f11052a = iArr;
            }
        }

        public a(rb7 rb7, v07 v07, Size size) {
            this.f11051a = rb7;
            this.b = v07;
            this.c = size;
        }

        @Override // com.oplus.aiunit.vision.rb7
        public final void a(RefuseNextAction refuseNextAction) {
            int i;
            if (refuseNextAction == null) {
                i = -1;
            } else {
                i = C0504a.f11052a[refuseNextAction.ordinal()];
            }
            rb7 rb7 = this.f11051a;
            if (i == 1) {
                v07 v07 = this.b;
                jld jld = (jld) v07.d.getValue();
                jld.getClass();
                Intrinsics.checkNotNullParameter(rb7, "listener");
                jld.d = rb7;
                ((jld) v07.d.getValue()).a(this.c);
                return;
            }
            rb7.a(refuseNextAction);
        }

        @Override // com.oplus.aiunit.vision.rb7
        public final void b() {
            this.f11051a.b();
        }

        @Override // com.oplus.aiunit.vision.rb7
        public final void c() {
            this.f11051a.c();
        }
    }

    public v07(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.f11050a = baseActivity;
    }

    public final void a(Size size, RectF rectF, rb7 rb7) {
        Intrinsics.checkNotNullParameter(size, "imageSize");
        Intrinsics.checkNotNullParameter(rectF, "displayRect");
        Intrinsics.checkNotNullParameter(rb7, "listener");
        if (((Boolean) this.b.getValue()).booleanValue()) {
            Lazy lazy = this.c;
            ((la) lazy.getValue()).e = new a(rb7, this, size);
            la laVar = (la) lazy.getValue();
            laVar.getClass();
            Intrinsics.checkNotNullParameter(size, "imageSize");
            Intrinsics.checkNotNullParameter(rectF, "displayRectF");
            if (ab.g.f) {
                kg8.i("AIEliminateEntranceHelper", ma.INSTANCE, 2);
                return;
            }
            ofi.a aVar = new ofi.a();
            Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
            wn0<Bundle> wn0 = new wn0<>(aVar);
            Context context = laVar.d;
            wn0.a(new bb(context));
            wn0.a(new t8n(context));
            wn0.a(new wwh(context, R$string.authorizing_eliminate_statement));
            wn0.a(new a17(context, size));
            wn0.a(new bid(laVar.d, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_no_network_tips_content, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_no_network_tips_title, null, 8));
            wn0.a(new y9(context, rectF));
            wn0.a(new fb(context));
            wn0.a(new qa(context));
            wn0.a(new ei(context));
            wn0.a(new za(context));
            wn0.a(new x9(context));
            wn0.a(new ji(context, rectF));
            laVar.c = wn0;
            wn0.c(laVar.f);
            laVar.b = false;
            na naVar = new na(wn0, laVar);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(naVar, "nextAction");
            Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new lh(System.currentTimeMillis(), naVar, new nh(context), null), 1, null);
            return;
        }
        Lazy lazy2 = this.d;
        jld jld = (jld) lazy2.getValue();
        jld.getClass();
        Intrinsics.checkNotNullParameter(rb7, "listener");
        jld.d = rb7;
        ((jld) lazy2.getValue()).a(size);
    }
}
