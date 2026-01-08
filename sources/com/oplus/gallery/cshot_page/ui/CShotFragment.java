package com.oplus.gallery.cshot_page.ui;

import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.zka;
import com.oplus.gallery.cshot_page.ui.section.CShotContainerSection;
import com.oplus.gallery.cshot_page.ui.section.CShotMenuSection;
import com.oplus.gallery.cshot_page.ui.section.cshotindicatorsection.CShotIndicatorSection;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.foundation.arch.sectionpage.SectionSetManager;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.isolatedlayer.PhotoIsolationFragment;
import java.util.Map;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotFragment.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cshot_page/ui/CShotFragment;", "Lcom/oplus/gallery/photo_page/ui/isolatedlayer/PhotoIsolationFragment;", "Lcom/oplus/aiunit/vision/cla;", "Lcom/oplus/gallery/cshot_page/viewmodel/CShotViewModel;", "<init>", "()V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@ExperimentalUnsignedTypes
@SourceDebugExtension({"SMAP\nCShotFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotFragment.kt\ncom/oplus/gallery/cshot_page/ui/CShotFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"})
/* loaded from: classes8.dex */
public final class CShotFragment extends PhotoIsolationFragment implements cla<CShotFragment, CShotViewModel> {
    public final Lifecycle i0;
    public final Lazy h0 = LazyKt.lazy(new c(this));
    public final Lazy j0 = LazyKt.lazy(new b(this));

    /* compiled from: CShotFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends n58 {
        public final /* synthetic */ CShotFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CShotFragment cShotFragment) {
            super(cShotFragment);
            this.b = cShotFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            CShotFragment cShotFragment = this.b;
            cShotFragment.y(0);
            cShotFragment.q(false);
            Insets d = qol.d(windowInsetsCompat, true);
            cShotFragment.I0(d.left, d.top, d.right, d.bottom);
        }
    }

    /* compiled from: CShotFragment.kt */
    @SourceDebugExtension({"SMAP\nCShotFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotFragment.kt\ncom/oplus/gallery/cshot_page/ui/CShotFragment$pageViewModel$2\n+ 2 ViewModelExt.kt\ncom/oplus/gallery/foundation/util/ext/ViewModelExtKt\n*L\n1#1,169:1\n38#2,15:170\n*S KotlinDebug\n*F\n+ 1 CShotFragment.kt\ncom/oplus/gallery/cshot_page/ui/CShotFragment$pageViewModel$2\n*L\n82#1:170,15\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<CShotViewModel> {
        final /* synthetic */ CShotFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CShotFragment cShotFragment) {
            super(0);
            this.this$0 = cShotFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CShotViewModel invoke() {
            ViewModelProvider viewModelProvider = new ViewModelProvider(this.this$0);
            Lifecycle lifecycle = this.this$0.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            ViewModel viewModel = viewModelProvider.get(CShotViewModel.class);
            if (!(viewModel instanceof LifecycleObserver)) {
                kg8.u("ViewModelExt", new IllegalStateException("[getWithLifecycle] viewModel(" + viewModel.getClass() + ") must implements LifecycleObserver"), null, 4);
            } else {
                lifecycle.addObserver((LifecycleObserver) viewModel);
            }
            return (CShotViewModel) viewModel;
        }
    }

    /* compiled from: CShotFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<SectionSetManager> {
        final /* synthetic */ CShotFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(CShotFragment cShotFragment) {
            super(0);
            this.this$0 = cShotFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SectionSetManager invoke() {
            return new SectionSetManager(this.this$0);
        }
    }

    public CShotFragment() {
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        this.i0 = lifecycle;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.cla
    public final CShotViewModel B0() {
        return (CShotViewModel) this.j0.getValue();
    }

    public final boolean B3() {
        if (k().d.f14056a.intValue() >= 360) {
            return true;
        }
        return false;
    }

    /* renamed from: C3 */
    public final SectionSetManager getSections() {
        return (SectionSetManager) this.h0.getValue();
    }

    @Override // com.oplus.aiunit.vision.cla
    public final <T> T U0(int i) {
        return (T) requireView().findViewById(i);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        getSections().d(view);
    }

    @Override // com.oplus.aiunit.vision.cla
    public final Map<Class<? extends zka>, zka> Z() {
        return MapsKt.mapOf(TuplesKt.to(CShotPagerSection.class, new CShotPagerSection(this)), TuplesKt.to(CShotContainerSection.class, new CShotContainerSection(this)), TuplesKt.to(CShotIndicatorSection.class, new CShotIndicatorSection(this)), TuplesKt.to(CShotMenuSection.class, new CShotMenuSection(this, this.d0)));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.cshot_fragment;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        getSections().b(bVar);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean a2() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.cla
    public final Lifecycle d() {
        return this.i0;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new a(this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x009c  */
    @Override // com.oplus.gallery.photo_page.ui.isolatedlayer.PhotoIsolationFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r9) {
        /*
            r8 = this;
            super.onCreate(r9)
            kotlin.Lazy r9 = r8.j0
            java.lang.Object r9 = r9.getValue()
            com.oplus.gallery.cshot_page.viewmodel.CShotViewModel r9 = (com.oplus.gallery.cshot_page.viewmodel.CShotViewModel) r9
            android.os.Bundle r0 = r8.getArguments()
            if (r0 != 0) goto L_0x0013
            android.os.Bundle r0 = android.os.Bundle.EMPTY
        L_0x0013:
            com.oplus.aiunit.vision.so2 r9 = r9.W()
            if (r0 != 0) goto L_0x001b
            android.os.Bundle r0 = com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.A
        L_0x001b:
            r9.getClass()
            java.lang.String r1 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.oplus.gallery.basebiz.constants.IntentConstant$CShotPageConstant$Feature r2 = com.oplus.gallery.basebiz.constants.IntentConstant$CShotPageConstant$Feature.CSHOT_RELEASE_DEFAULT
            int r2 = r2.ordinal()
            java.lang.String r3 = "cshot_jump_to_type"
            int r2 = r0.getInt(r3, r2)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r3 = r9.e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.postValue(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.oplus.aiunit.vision.so2$a r7 = new com.oplus.aiunit.vision.so2$a
            java.lang.String r1 = "media_model_type"
            java.lang.String r2 = ""
            java.lang.String r3 = r0.getString(r1, r2)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            java.lang.String r4 = "media-set-path"
            java.lang.String r6 = r0.getString(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            java.lang.String r1 = "cshot_selection_session_id"
            r2 = 0
            int r4 = r0.getInt(r1, r2)
            java.lang.String r1 = "index-hint"
            int r5 = r0.getInt(r1, r2)
            r1 = r7
            r2 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.so2$a> r1 = r9.d
            r1.postValue(r7)
            java.lang.String r1 = "cshot_cover_thumbnail"
            android.os.IBinder r0 = r0.getBinder(r1)
            r1 = 0
            if (r0 == 0) goto L_0x00ab
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0089
            com.oplus.gallery.foundation.util.multiprocess.ITransBitmap r0 = com.oplus.gallery.foundation.util.multiprocess.ITransBitmap.Stub.asInterface(r0)     // Catch: all -> 0x0089
            android.graphics.Bitmap r0 = r0.getBitmap()     // Catch: all -> 0x0089
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0087
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x0087
            goto L_0x0096
        L_0x0087:
            r2 = move-exception
            goto L_0x008c
        L_0x0089:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L_0x008c:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x0096:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r2)
            if (r3 == 0) goto L_0x00a7
            com.oplus.aiunit.vision.to2 r4 = new com.oplus.aiunit.vision.to2
            r4.<init>(r3)
            r3 = 2
            java.lang.String r5 = "CShotInputArgumentViewModel"
            com.oplus.aiunit.vision.kg8.u(r5, r1, r4, r3)
        L_0x00a7:
            kotlin.Result.m98boximpl(r2)
            r1 = r0
        L_0x00ab:
            androidx.lifecycle.MutableLiveData<android.graphics.Bitmap> r9 = r9.f
            r9.postValue(r1)
            com.oplus.gallery.foundation.arch.sectionpage.SectionSetManager r9 = r8.getSections()
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b r8 = r8.k()
            r9.b(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cshot_page.ui.CShotFragment.onCreate(android.os.Bundle):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        getSections().e();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        return !getSections().c();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void q3(boolean z) {
        getSections().f(z);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.cla
    public final CShotFragment w1() {
        return this;
    }
}
