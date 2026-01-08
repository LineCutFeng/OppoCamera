package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickedAlbumSetViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nPickedAlbumSetViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedAlbumSetViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/picked/PickedAlbumSetViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
/* loaded from: classes8.dex */
public final class q3h {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8799a;
    public final l3h b;
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: PickedAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<LayoutInflater> {
        final /* synthetic */ q3h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(q3h q3h) {
            super(0);
            this.this$0 = q3h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LayoutInflater invoke() {
            return LayoutInflater.from(this.this$0.f8799a);
        }
    }

    public q3h(Context context, l3h l3h) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(l3h, "itemClickCallback");
        this.f8799a = context;
        this.b = l3h;
    }
}
