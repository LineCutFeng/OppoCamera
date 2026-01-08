package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GoogleLensFuncFactory.kt */
/* loaded from: classes8.dex */
public final class q79 extends pl {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f8840a;

    /* compiled from: GoogleLensFuncFactory.kt */
    /* loaded from: classes8.dex */
    public final class a extends rl {
        public final qlc e;
        public final String f = "GroupPhotoTask";
        public final List<FuncItem> g = CollectionsKt.listOf(new FuncItem.e(FuncItem.State.UNDETECTED));
        public final /* synthetic */ q79 h;

        public a(q79 q79, qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            this.h = q79;
            this.e = qlc;
        }

        @Override // com.oplus.aiunit.vision.s6f
        public final String a() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.rl
        public final List<FuncItem> e() {
            return this.g;
        }

        @Override // com.oplus.aiunit.vision.rl
        public final List<FuncItem> g() {
            return this.h.a(this.e);
        }
    }

    public q79(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.f8840a = photoViewModel;
    }

    @Override // com.oplus.aiunit.vision.pl
    public final List<FuncItem> a(qlc qlc) {
        FuncItem.State state;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        PhotoViewModel photoViewModel = this.f8840a;
        if (photoViewModel.P().i().a() && Intrinsics.areEqual(photoViewModel.P().i().c.getValue(), Boolean.TRUE)) {
            sp4.f10029a.getClass();
            if (sp4.a(qlc)) {
                state = FuncItem.State.SUPPORTED;
                return CollectionsKt.listOf(new FuncItem.e(state));
            }
        }
        state = FuncItem.State.UNSUPPORTED;
        return CollectionsKt.listOf(new FuncItem.e(state));
    }

    @Override // com.oplus.aiunit.vision.pl
    public final rl b(Bitmap bitmap, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new a(this, qlc);
    }

    @Override // com.oplus.aiunit.vision.pl
    public final void c() {
    }
}
