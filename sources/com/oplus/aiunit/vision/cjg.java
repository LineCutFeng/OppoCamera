package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.lig;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPageLensManager.kt */
@SourceDebugExtension({"SMAP\nPhotoPageLensManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageLensManager.kt\ncom/oplus/gallery/photo_page/viewmodel/outputmanager/PhotoPageLensManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
/* loaded from: classes8.dex */
public final class cjg {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f2817a;
    public final Function0<sca> b;
    public final a d;
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final bjg e = new bjg(this, 0);

    /* compiled from: PhotoPageLensManager.kt */
    /* loaded from: classes8.dex */
    public static final class a implements rca {

        /* renamed from: a  reason: collision with root package name */
        public final Function1<Boolean, Unit> f2818a;
        public final WeakReference<PhotoViewModel> b;

        /* compiled from: PhotoPageLensManager.kt */
        /* renamed from: com.oplus.aiunit.vision.cjg$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0135a extends Lambda implements Function0<String> {
            public static final C0135a INSTANCE = new C0135a();

            public C0135a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onGetLensUri] focusViewData is null!";
            }
        }

        /* compiled from: PhotoPageLensManager.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onGetLensUri] get null from vmWeakRef, cant get uri. check what happen.";
            }
        }

        public a(PhotoViewModel photoViewModel, djg djg) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            Intrinsics.checkNotNullParameter(djg, "onLensEnableStateChanged");
            this.f2818a = djg;
            this.b = new WeakReference<>(photoViewModel);
        }

        @Override // com.oplus.aiunit.vision.rca
        public final Uri a() {
            PhotoViewModel photoViewModel = this.b.get();
            if (photoViewModel == null) {
                kg8.H("PhotoPageLensDataAdapter", 3, b.INSTANCE);
                return null;
            }
            PhotoItemViewData f = e7j.f(photoViewModel.H());
            if (f == null) {
                kg8.H("PhotoPageLensDataAdapter", 3, C0135a.INSTANCE);
                return null;
            }
            photoViewModel.H().getClass();
            qlc u = j.u(f);
            if (u != null) {
                return u.e();
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.rca
        public final void b(boolean z) {
            this.f2818a.invoke(Boolean.valueOf(z));
        }

        public final boolean c() {
            return bq4.e("feature_is_support_google_lens", false, 4);
        }
    }

    public cjg(PhotoViewModel photoViewModel, lig.a aVar) {
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(aVar, "onGetLensChannel");
        this.f2817a = photoViewModel;
        this.b = aVar;
        this.d = new a(photoViewModel, new djg(this));
    }

    public final boolean a() {
        PhotoInputArgumentsViewModel.c value = this.f2817a.J().n.getValue();
        if (value == null || !value.g) {
            return false;
        }
        return true;
    }
}
