package com.oplus.gallery.photo_page.viewmodel.liftandshift;

import com.oplus.aiunit.vision.tkb;
import com.oplus.aiunit.vision.vca;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function0<a> {
    final /* synthetic */ b this$0;

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a implements vca {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ b f14617a;

        public a(b bVar) {
            this.f14617a = bVar;
        }

        @Override // com.oplus.aiunit.vision.vca
        public final void a(tkb tkb) {
            Intrinsics.checkNotNullParameter(tkb, "launchParams");
            this.f14617a.n.postValue(tkb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a invoke() {
        return new a(this.this$0);
    }
}
