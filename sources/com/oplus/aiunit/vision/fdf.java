package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCommonViewModel.kt */
/* loaded from: classes7.dex */
public final class fdf extends lyg {
    public final PhotoViewModel c;
    public final Function1<Integer, qlc> d;
    public final Lazy e = LazyKt.lazy(new vcf(this));
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public Uri g;

    /* compiled from: PhotoCommonViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $fromCamera;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$fromCamera = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStart fromCamera=" + this.$fromCamera;
        }
    }

    /* compiled from: PhotoCommonViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStop";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fdf(PhotoViewModel photoViewModel, d3g d3g) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        this.c = photoViewModel;
        this.d = d3g;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        v8a v8a = (v8a) this.e.getValue();
        if (v8a != null) {
            v8a.close();
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStart() {
        String str;
        PhotoInputArgumentsViewModel.c value = this.c.J().n.getValue();
        if (value != null) {
            str = value.C;
        } else {
            str = null;
        }
        boolean areEqual = Intrinsics.areEqual(str, "camera");
        if (areEqual) {
            jfj.a(2);
        }
        kg8.c("PhotoCommonViewModel", 3, new a(areEqual));
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStop() {
        String str;
        PhotoInputArgumentsViewModel.c value = this.c.J().n.getValue();
        if (value != null) {
            str = value.C;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "camera")) {
            jfj.a(4);
        }
        kg8.c("PhotoCommonViewModel", 3, b.INSTANCE);
    }
}
