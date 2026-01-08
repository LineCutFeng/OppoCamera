package com.oplus.gallery.photo_page.viewmodel.olive;

import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.phg;
import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.business.renderer.olive.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveViewModel.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<C0894a> {
    final /* synthetic */ PhotoOliveViewModel this$0;

    /* compiled from: PhotoOliveViewModel.kt */
    /* renamed from: com.oplus.gallery.photo_page.viewmodel.olive.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0894a implements b.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoOliveViewModel f14628a;

        public C0894a(PhotoOliveViewModel photoOliveViewModel) {
            this.f14628a = photoOliveViewModel;
        }

        @Override // com.oplus.gallery.business.renderer.olive.b.e
        public final void a(OLiveState oLiveState, b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "operator");
            Intrinsics.checkNotNullParameter(oLiveState, "state");
            OLiveState oLiveState2 = OLiveState.VIDEO;
            PhotoOliveViewModel photoOliveViewModel = this.f14628a;
            if (oLiveState == oLiveState2) {
                bd2.g(photoOliveViewModel.p, OliveScrollPlayableState.PLAYED);
            }
            bd2.g(photoOliveViewModel.h, oLiveState);
        }

        @Override // com.oplus.gallery.business.renderer.olive.b.e
        public final void b(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "operator");
            PhotoOliveViewModel photoOliveViewModel = this.f14628a;
            photoOliveViewModel.getClass();
            kg8.i("PhotoOliveViewModel", phg.INSTANCE, 2);
            bd2.f(photoOliveViewModel.i, Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(PhotoOliveViewModel photoOliveViewModel) {
        super(0);
        this.this$0 = photoOliveViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final C0894a invoke() {
        return new C0894a(this.this$0);
    }
}
