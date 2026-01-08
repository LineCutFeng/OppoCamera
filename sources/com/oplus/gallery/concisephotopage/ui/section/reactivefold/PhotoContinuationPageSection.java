package com.oplus.gallery.concisephotopage.ui.section.reactivefold;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rkf;
import com.oplus.aiunit.vision.ukf;
import com.oplus.aiunit.vision.vkf;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoContinuationPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoContinuationPageSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/concisephotopage/ui/section/reactivefold/PhotoContinuationPageSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoContinuationPageSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoContinuationPageSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/reactivefold/PhotoContinuationPageSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n1#2:157\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoContinuationPageSection extends AbstractPhotoSection {
    public final Handler d = new Handler(Looper.getMainLooper());
    public final PhotoContinuationPageManagementViewModel e = D().F();
    public final PhotoReactiveFoldViewModel f = D().W();

    /* compiled from: PhotoContinuationPageSection.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13901a;

        static {
            int[] iArr = new int[PhotoContinuationPageManagementViewModel.ContinuationInfoStyle.values().length];
            try {
                iArr[PhotoContinuationPageManagementViewModel.ContinuationInfoStyle.Cshot.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13901a = iArr;
        }
    }

    /* compiled from: PhotoContinuationPageSection.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onResume]";
        }
    }

    /* compiled from: PhotoContinuationPageSection.kt */
    /* loaded from: classes8.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13902a;

        public c(ukf ukf) {
            Intrinsics.checkNotNullParameter(ukf, "function");
            this.f13902a = ukf;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13902a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13902a;
        }

        public final int hashCode() {
            return this.f13902a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13902a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoContinuationPageSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void P() {
        boolean z;
        PhotoReactiveFoldViewModel.FoldStatus foldStatus;
        kg8.i("PhotoContinuationPageSection", b.INSTANCE, 2);
        PhotoReactiveFoldViewModel photoReactiveFoldViewModel = this.f;
        PhotoReactiveFoldViewModel.a value = photoReactiveFoldViewModel.e.getValue();
        boolean z2 = true;
        if (value == null || !value.a()) {
            z = false;
        } else {
            z = true;
        }
        PhotoReactiveFoldViewModel.b value2 = photoReactiveFoldViewModel.d.getValue();
        if (value2 != null) {
            foldStatus = value2.b;
        } else {
            foldStatus = null;
        }
        if (foldStatus == null || !foldStatus.isClosed()) {
            z2 = false;
        }
        if (z2 || !z) {
            PhotoContinuationPageManagementViewModel photoContinuationPageManagementViewModel = this.e;
            photoContinuationPageManagementViewModel.getClass();
            kg8.i("PhotoContinuationPageManagementViewModel", rkf.INSTANCE, 2);
            bd2.f(photoContinuationPageManagementViewModel.c, null);
        }
        kg8.i("PhotoContinuationPageSection", new vkf(z, z2), 2);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        this.e.d.observe(this, new c(new ukf(this)));
    }
}
