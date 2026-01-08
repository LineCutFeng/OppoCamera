package com.oplus.gallery.photo_page.ui.section;

import android.view.View;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.Observer;
import com.coui.appcompat.progressbar.COUICircularProgressBar;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.f5g;
import com.oplus.aiunit.vision.gcf;
import com.oplus.aiunit.vision.hcf;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mrf;
import com.oplus.aiunit.vision.ntf;
import com.oplus.aiunit.vision.ook;
import com.oplus.aiunit.vision.pok;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.uwc;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.lang.ref.WeakReference;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoCloudSyncSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/PhotoCloudSyncSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", com.baidu.mapauto.auth.net.a.b, "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoCloudSyncSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCloudSyncSection.kt\ncom/oplus/gallery/photo_page/ui/section/PhotoCloudSyncSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n*L\n1#1,313:1\n127#2:314\n*S KotlinDebug\n*F\n+ 1 PhotoCloudSyncSection.kt\ncom/oplus/gallery/photo_page/ui/section/PhotoCloudSyncSection\n*L\n56#1:314\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoCloudSyncSection extends AbstractPhotoSection {
    public COUICircularProgressBar d;
    public ntf.c e;
    public int g;
    public String h;
    public ntf.c j;
    public boolean f = true;
    public int i = 8;
    public final a k = new a(new WeakReference(this));

    /* compiled from: PhotoCloudSyncSection.kt */
    /* loaded from: classes9.dex */
    public static final class a implements NetworkMonitor.b {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<PhotoCloudSyncSection> f14316a;

        /* compiled from: PhotoCloudSyncSection.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.PhotoCloudSyncSection$NetworkListener$onNetworkChange$1", f = "PhotoCloudSyncSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.photo_page.ui.section.PhotoCloudSyncSection$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0836a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ NetworkMonitor.ConnectType $connectType;
            final /* synthetic */ boolean $isValidated;
            int label;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0836a(a aVar, NetworkMonitor.ConnectType connectType, boolean z, Continuation<? super C0836a> continuation) {
                super(2, continuation);
                this.this$0 = aVar;
                this.$connectType = connectType;
                this.$isValidated = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0836a(this.this$0, this.$connectType, this.$isValidated, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    PhotoCloudSyncSection photoCloudSyncSection = this.this$0.f14316a.get();
                    if (photoCloudSyncSection != null) {
                        NetworkMonitor.ConnectType connectType = this.$connectType;
                        boolean z = this.$isValidated;
                        qi8.d("PhotoCloudSyncSection.onNetworkChange");
                        photoCloudSyncSection.e0();
                        PhotoMenuControlViewModel L = photoCloudSyncSection.D().L();
                        L.getClass();
                        Intrinsics.checkNotNullParameter(connectType, "connectType");
                        kg8.c("PhotoMenuControlViewModel", 3, new f5g(connectType, z));
                        MutableStateFlow<uwc> mutableStateFlow = L.P;
                        mutableStateFlow.tryEmit(uwc.b(mutableStateFlow.getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, connectType, Boolean.valueOf(z), null, 0, 106495));
                        qi8.g();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0836a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a(WeakReference<PhotoCloudSyncSection> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "weakSection");
            this.f14316a = weakReference;
        }

        @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
        public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
            Intrinsics.checkNotNullParameter(connectType, "connectType");
            PhotoCloudSyncSection photoCloudSyncSection = this.f14316a.get();
            if (photoCloudSyncSection != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(photoCloudSyncSection.b), tfj.i(Dispatchers.INSTANCE), null, new C0836a(this, connectType, z, null), 2, null);
            }
        }
    }

    /* compiled from: PhotoCloudSyncSection.kt */
    /* loaded from: classes9.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14317a;

        public b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14317a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14317a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14317a;
        }

        public final int hashCode() {
            return this.f14317a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14317a.invoke(obj);
        }
    }

    /* compiled from: PhotoCloudSyncSection.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ mrf $photoDownloadState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(mrf mrf) {
            super(0);
            this.$photoDownloadState = mrf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateCurrentDownloadStatus] photoDownloadStatus=" + this.$photoDownloadState;
        }
    }

    /* compiled from: PhotoCloudSyncSection.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isUploading;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$isUploading = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateCurrentUploadingStatus] isUploading=" + this.$isUploading;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoCloudSyncSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void Q() {
        if (c0()) {
            D().D().d.H(true, "Photo");
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void R() {
        if (c0()) {
            D().D().d.H(false, "Photo");
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        new AsyncLayoutInflater(view.getContext()).inflate(R$layout.photo_cloud_sync_progress, null, new ook(this));
        new AsyncLayoutInflater(view.getContext()).inflate(R$layout.photo_cloud_sync_uploading, null, new pok(this));
        D().D().f.observe(this, new b(new gcf(this)));
        D().D().l.observe(this, new b(new hcf(this)));
        NetworkMonitor.a(this.k);
        NetworkMonitor.a(D().D().p);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        NetworkMonitor.f(this.k);
        NetworkMonitor.f(D().D().p);
    }

    public final void a0(ntf ntf) {
        PhotoFunctionalSection b0 = b0();
        if (b0 != null) {
            b0.d0(ntf);
        }
    }

    public final PhotoFunctionalSection b0() {
        return (PhotoFunctionalSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoFunctionalSection.class);
    }

    public final boolean c0() {
        String str;
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        if (value != null) {
            str = value.C;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "camera");
    }

    public final void d0(ntf ntf) {
        PhotoFunctionalSection b0 = b0();
        if (b0 != null) {
            b0.j0(ntf);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:95:0x014a  */
    @androidx.annotation.UiThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e0() {
        /*
        // Method dump skipped, instructions count: 339
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.PhotoCloudSyncSection.e0():void");
    }

    public final void f0() {
        Boolean value = D().D().l.getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        boolean booleanValue = value.booleanValue();
        kg8.c("PhotoCloudSyncSection", 3, new d(booleanValue));
        ntf.c cVar = this.j;
        if (cVar == null) {
            return;
        }
        if (booleanValue) {
            a0(cVar);
        } else {
            d0(cVar);
        }
    }
}
