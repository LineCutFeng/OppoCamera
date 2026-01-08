package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.sharepage.R$dimen;
import com.oplus.resolver.OplusGalleryLoadIconHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoadPackageIconHelperImpl.kt */
/* loaded from: classes10.dex */
public final class wsb {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11836a;
    public final OplusGalleryLoadIconHelper b;
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: LoadPackageIconHelperImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ wsb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wsb wsb) {
            super(0);
            this.this$0 = wsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Resources resources;
            Resources resources2;
            int i = 0;
            if (csd.b(37)) {
                Context context = this.this$0.f11836a;
                if (!(context == null || (resources2 = context.getResources()) == null)) {
                    i = resources2.getDimensionPixelSize(R$dimen.app_resolver_icon_new_height);
                }
            } else {
                Context context2 = this.this$0.f11836a;
                if (!(context2 == null || (resources = context2.getResources()) == null)) {
                    i = resources.getDimensionPixelSize(R$dimen.app_resolver_icon_old_height);
                }
            }
            return Integer.valueOf(i);
        }
    }

    public wsb(Context context) {
        this.f11836a = context;
        this.b = OplusGalleryLoadIconHelper.getInstance(context);
    }
}
