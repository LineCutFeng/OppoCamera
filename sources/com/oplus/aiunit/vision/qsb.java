package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.sharepage.R$dimen;
import com.oplus.resolver.OplusGalleryLoadIconHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoadDirectShareIconHelperImpl.kt */
/* loaded from: classes10.dex */
public final class qsb {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9147a;
    public final OplusGalleryLoadIconHelper b;
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy d = LazyKt.lazy(new a(this));

    /* compiled from: LoadDirectShareIconHelperImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ qsb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qsb qsb) {
            super(0);
            this.this$0 = qsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Resources resources;
            Context context = this.this$0.f9147a;
            return Integer.valueOf((context == null || (resources = context.getResources()) == null) ? 0 : resources.getDimensionPixelSize(R$dimen.resolver_badge_size));
        }
    }

    /* compiled from: LoadDirectShareIconHelperImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ qsb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qsb qsb) {
            super(0);
            this.this$0 = qsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Resources resources;
            Context context = this.this$0.f9147a;
            return Integer.valueOf((context == null || (resources = context.getResources()) == null) ? 0 : resources.getDimensionPixelSize(R$dimen.resolver_badge_size));
        }
    }

    public qsb(Context context) {
        this.f9147a = context;
        this.b = OplusGalleryLoadIconHelper.getInstance(context);
    }
}
