package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.provider.Settings;
import android.util.Size;
import android.view.Window;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.aca;
import com.oplus.aiunit.vision.ajg;
import com.oplus.aiunit.vision.akg;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.bkg;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bzg;
import com.oplus.aiunit.vision.ck4;
import com.oplus.aiunit.vision.ckg;
import com.oplus.aiunit.vision.dk4;
import com.oplus.aiunit.vision.dkg;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.ekg;
import com.oplus.aiunit.vision.fkg;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fvm;
import com.oplus.aiunit.vision.gkg;
import com.oplus.aiunit.vision.hkg;
import com.oplus.aiunit.vision.ikg;
import com.oplus.aiunit.vision.jkg;
import com.oplus.aiunit.vision.jlg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkg;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.ljg;
import com.oplus.aiunit.vision.lkg;
import com.oplus.aiunit.vision.llg;
import com.oplus.aiunit.vision.lyg;
import com.oplus.aiunit.vision.mjg;
import com.oplus.aiunit.vision.mlg;
import com.oplus.aiunit.vision.n4o;
import com.oplus.aiunit.vision.njg;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.ojg;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.pda;
import com.oplus.aiunit.vision.q8j;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.sjg;
import com.oplus.aiunit.vision.skg;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tjf;
import com.oplus.aiunit.vision.tkg;
import com.oplus.aiunit.vision.vjg;
import com.oplus.aiunit.vision.wjg;
import com.oplus.aiunit.vision.xx0;
import com.oplus.aiunit.vision.yn;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.foundation.util.lifecycle.SingleLiveEvent;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.q;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import com.oplus.gallery.photopager.d;
import java.lang.invoke.MethodHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PhotoPageManagementViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoPageManagementViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,3013:1\n1#2:3014\n2661#3,7:3015\n288#3,2:3025\n344#4,3:3022\n*S KotlinDebug\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel\n*L\n1442#1:3015,7\n2516#1:3025,2\n2179#1:3022,3\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoPageManagementViewModel extends lyg {
    public final MutableLiveData<Boolean> A;
    public final MutableLiveData<PageTransitionState> C;
    public final MutableStateFlow<PageTransitionState> D;
    public final MutableLiveData<Boolean> U;
    public final PhotoViewModel c;
    public final MutableStateFlow<Boolean> c0;
    public final MutableLiveData<Integer> e0;
    public final llg f;
    public final MutableLiveData<Boolean> f0;
    public final MutableLiveData<PhotoPageAnimationEvent> g0;
    public final Lazy h0;
    public final Lazy i0;
    public final Lazy j0;
    public float k;
    public final HashMap k0;
    public boolean l0;
    public boolean m0;
    public Integer n0;
    public boolean o0;
    public boolean p0;
    public final Lazy d = LazyKt.lazy(new e(this));
    public final Lazy e = LazyKt.lazy(new d(this));
    public final Lazy g = LazyKt.lazy(new h(this));
    public final MutableLiveData<JumpablePage> h = new MutableLiveData<>(JumpablePage.PHOTO_PAGE);
    public final MutableLiveData<Integer> i = new MutableLiveData<>(0);
    public int j = -1;
    public final Lazy l = LazyKt.lazy(new f(this));
    public final Lazy m = LazyKt.lazy(new k(this));
    public final MutableLiveData<Integer> n = new MutableLiveData<>();
    public final MutableLiveData<Size> o = new MutableLiveData<>();
    public final MutableLiveData<com.oplus.gallery.basebiz.transition.b> p = new MutableLiveData<>();
    public final MutableLiveData<com.oplus.gallery.basebiz.transition.b> q = new MutableLiveData<>();
    public final MutableLiveData<xx0<Color>> r = new MutableLiveData<>();
    public final MutableLiveData<xx0<Rect>> s = new MutableLiveData<>();
    public final MutableLiveData<PhotoPageTransitionManager.b> t = new MutableLiveData<>();
    public final MutableLiveData<Boolean> u = new MutableLiveData<>();
    public final MutableLiveData<Integer> v = new MutableLiveData<>(0);
    public final MutableStateFlow<Integer> w = StateFlowKt.MutableStateFlow(0);
    public final MutableLiveData<Boolean> x = new MutableLiveData<>();
    public final MutableLiveData<Boolean> y = new MutableLiveData<>();
    public final MutableLiveData<e> z = new MutableLiveData<>();
    public final MutableLiveData<Float> B = new MutableLiveData<>();
    public final MutableLiveData<Boolean> E = new MutableLiveData<>();
    public final AtomicBoolean F = new AtomicBoolean(false);
    public String G = "TRANSITION_NEW";
    public final MutableLiveData<d.c> H = new MutableLiveData<>();
    public final MutableLiveData<FirstFrameRenderingStatus> O = new MutableLiveData<>();
    public final MutableStateFlow<FirstFrameRenderingStatus> P = StateFlowKt.MutableStateFlow(FirstFrameRenderingStatus.NONE_READY);
    public final MutableLiveData<Boolean> Q = new MutableLiveData<>();
    public final Lazy R = LazyKt.lazy(c.INSTANCE);
    public final MutableLiveData<fvm> S = new MutableLiveData<>();
    public final MutableLiveData<a> T = new MutableLiveData<>(a.b.b);
    public final SingleLiveEvent<String> V = new SingleLiveEvent<>();
    public final SingleLiveEvent<Unit> W = new SingleLiveEvent<>();
    public final MutableLiveData<Boolean> X = new MutableLiveData<>(Boolean.TRUE);
    public final MutableLiveData<Long> Y = new MutableLiveData<>(0L);
    public final SingleLiveEvent<Boolean> Z = new SingleLiveEvent<>();
    public final MutableLiveData<Integer> a0 = new MutableLiveData<>(0);
    public final MutableLiveData<Integer> b0 = new MutableLiveData<>(Integer.valueOf(j(null)));
    public final SingleLiveEvent<Boolean> d0 = new SingleLiveEvent<>();

    /* compiled from: PhotoPageManagementViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$FirstFrameRenderingStatus;", "", "(Ljava/lang/String;I)V", "isAtLeastOneReady", "", "()Z", "isContentReady", "isError", "isThumbnailReady", "NONE_READY", "THUMBNAIL_READY", "CONTENT_READY", "ALL_READY", "ERROR", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class FirstFrameRenderingStatus extends Enum<FirstFrameRenderingStatus> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FirstFrameRenderingStatus[] $VALUES;
        public static final FirstFrameRenderingStatus NONE_READY = new FirstFrameRenderingStatus("NONE_READY", 0);
        public static final FirstFrameRenderingStatus THUMBNAIL_READY = new FirstFrameRenderingStatus("THUMBNAIL_READY", 1);
        public static final FirstFrameRenderingStatus CONTENT_READY = new FirstFrameRenderingStatus("CONTENT_READY", 2);
        public static final FirstFrameRenderingStatus ALL_READY = new FirstFrameRenderingStatus("ALL_READY", 3);
        public static final FirstFrameRenderingStatus ERROR = new FirstFrameRenderingStatus("ERROR", 4);

        private static final /* synthetic */ FirstFrameRenderingStatus[] $values() {
            return new FirstFrameRenderingStatus[]{NONE_READY, THUMBNAIL_READY, CONTENT_READY, ALL_READY, ERROR};
        }

        static {
            FirstFrameRenderingStatus[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private FirstFrameRenderingStatus(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<FirstFrameRenderingStatus> getEntries() {
            return $ENTRIES;
        }

        public static FirstFrameRenderingStatus valueOf(String str) {
            return (FirstFrameRenderingStatus) Enum.valueOf(FirstFrameRenderingStatus.class, str);
        }

        public static FirstFrameRenderingStatus[] values() {
            return (FirstFrameRenderingStatus[]) $VALUES.clone();
        }

        public final boolean isAtLeastOneReady() {
            if (isThumbnailReady() || isContentReady()) {
                return true;
            }
            return false;
        }

        public final boolean isContentReady() {
            if (this == CONTENT_READY || this == ALL_READY) {
                return true;
            }
            return false;
        }

        public final boolean isError() {
            if (this == ERROR) {
                return true;
            }
            return false;
        }

        public final boolean isThumbnailReady() {
            if (this == THUMBNAIL_READY || this == ALL_READY) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$JumpablePage;", "", "(Ljava/lang/String;I)V", "isCShotPage", "", "isEditorPage", "isInternalPage", "isInternalSharePage", "isMoveToPage", "isPhotoPage", "isSynthesisGifPage", "PHOTO_PAGE", "INTERNAL_PAGE", "EDITOR_PAGE", "MOVE_TO_PAGE", "CSHOT_PAGE", "INTERNAL_SHARE_PAGE", "SYNTHESIS_GIF_PAGE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class JumpablePage extends Enum<JumpablePage> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ JumpablePage[] $VALUES;
        public static final JumpablePage PHOTO_PAGE = new JumpablePage("PHOTO_PAGE", 0);
        public static final JumpablePage INTERNAL_PAGE = new JumpablePage("INTERNAL_PAGE", 1);
        public static final JumpablePage EDITOR_PAGE = new JumpablePage("EDITOR_PAGE", 2);
        public static final JumpablePage MOVE_TO_PAGE = new JumpablePage("MOVE_TO_PAGE", 3);
        public static final JumpablePage CSHOT_PAGE = new JumpablePage("CSHOT_PAGE", 4);
        public static final JumpablePage INTERNAL_SHARE_PAGE = new JumpablePage("INTERNAL_SHARE_PAGE", 5);
        public static final JumpablePage SYNTHESIS_GIF_PAGE = new JumpablePage("SYNTHESIS_GIF_PAGE", 6);

        private static final /* synthetic */ JumpablePage[] $values() {
            return new JumpablePage[]{PHOTO_PAGE, INTERNAL_PAGE, EDITOR_PAGE, MOVE_TO_PAGE, CSHOT_PAGE, INTERNAL_SHARE_PAGE, SYNTHESIS_GIF_PAGE};
        }

        static {
            JumpablePage[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private JumpablePage(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<JumpablePage> getEntries() {
            return $ENTRIES;
        }

        public static JumpablePage valueOf(String str) {
            return (JumpablePage) Enum.valueOf(JumpablePage.class, str);
        }

        public static JumpablePage[] values() {
            return (JumpablePage[]) $VALUES.clone();
        }

        public final boolean isCShotPage() {
            if (this == CSHOT_PAGE) {
                return true;
            }
            return false;
        }

        public final boolean isEditorPage() {
            if (this == EDITOR_PAGE) {
                return true;
            }
            return false;
        }

        public final boolean isInternalPage() {
            if (this == INTERNAL_PAGE) {
                return true;
            }
            return false;
        }

        public final boolean isInternalSharePage() {
            if (this == INTERNAL_SHARE_PAGE) {
                return true;
            }
            return false;
        }

        public final boolean isMoveToPage() {
            if (this == MOVE_TO_PAGE) {
                return true;
            }
            return false;
        }

        public final boolean isPhotoPage() {
            if (this == PHOTO_PAGE) {
                return true;
            }
            return false;
        }

        public final boolean isSynthesisGifPage() {
            if (this == SYNTHESIS_GIF_PAGE) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$PageTransitionState;", "", "(Ljava/lang/String;I)V", "isDoingTransition", "", "isExiting", "isPresented", "NEW", "ENTERING", "PRESENTED", "EXITING", "DESTROYED", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class PageTransitionState extends Enum<PageTransitionState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PageTransitionState[] $VALUES;
        public static final PageTransitionState NEW = new PageTransitionState("NEW", 0);
        public static final PageTransitionState ENTERING = new PageTransitionState("ENTERING", 1);
        public static final PageTransitionState PRESENTED = new PageTransitionState("PRESENTED", 2);
        public static final PageTransitionState EXITING = new PageTransitionState("EXITING", 3);
        public static final PageTransitionState DESTROYED = new PageTransitionState("DESTROYED", 4);

        private static final /* synthetic */ PageTransitionState[] $values() {
            return new PageTransitionState[]{NEW, ENTERING, PRESENTED, EXITING, DESTROYED};
        }

        static {
            PageTransitionState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PageTransitionState(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<PageTransitionState> getEntries() {
            return $ENTRIES;
        }

        public static PageTransitionState valueOf(String str) {
            return (PageTransitionState) Enum.valueOf(PageTransitionState.class, str);
        }

        public static PageTransitionState[] values() {
            return (PageTransitionState[]) $VALUES.clone();
        }

        public final boolean isDoingTransition() {
            if (this == ENTERING || this == EXITING) {
                return true;
            }
            return false;
        }

        public final boolean isExiting() {
            if (compareTo(EXITING) >= 0) {
                return true;
            }
            return false;
        }

        public final boolean isPresented() {
            if (this == PRESENTED) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$RefreshRateRequest;", "", "freshRate", "", "(Ljava/lang/String;II)V", "getFreshRate", "()I", "REQUEST_DEFAULT", "REQUEST_LOW", "REQUEST_HIGH", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class RefreshRateRequest extends Enum<RefreshRateRequest> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RefreshRateRequest[] $VALUES;
        private final int freshRate;
        public static final RefreshRateRequest REQUEST_DEFAULT = new RefreshRateRequest("REQUEST_DEFAULT", 0, 0);
        public static final RefreshRateRequest REQUEST_LOW = new RefreshRateRequest("REQUEST_LOW", 1, 60);
        public static final RefreshRateRequest REQUEST_HIGH = new RefreshRateRequest("REQUEST_HIGH", 2, 120);

        private static final /* synthetic */ RefreshRateRequest[] $values() {
            return new RefreshRateRequest[]{REQUEST_DEFAULT, REQUEST_LOW, REQUEST_HIGH};
        }

        static {
            RefreshRateRequest[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RefreshRateRequest(String str, int i, int i2) {
            super(str, i);
            this.freshRate = i2;
        }

        public static EnumEntries<RefreshRateRequest> getEntries() {
            return $ENTRIES;
        }

        public static RefreshRateRequest valueOf(String str) {
            return (RefreshRateRequest) Enum.valueOf(RefreshRateRequest.class, str);
        }

        public static RefreshRateRequest[] values() {
            return (RefreshRateRequest[]) $VALUES.clone();
        }

        public final int getFreshRate() {
            return this.freshRate;
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$a$a */
        /* loaded from: classes8.dex */
        public static final class C0895a extends a {

            /* renamed from: a */
            public static final C0895a f14630a = new C0895a();
        }

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f14631a = new b();
        }

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f14632a = new c();
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f14633a;

        static {
            int[] iArr = new int[PhotoPageTransitionManager.TransitionType.values().length];
            try {
                iArr[PhotoPageTransitionManager.TransitionType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPageTransitionManager.TransitionType.THUMBNAIL_TRANSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPageTransitionManager.TransitionType.PAGE_TRANSITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPageTransitionManager.TransitionType.AUTO_TRANSITION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14633a = iArr;
            int[] iArr2 = new int[PhotoItemViewData.ContentQuality.values().length];
            try {
                iArr2[PhotoItemViewData.ContentQuality.MEDIUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PhotoItemViewData.ContentQuality.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<ColorDrawable> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorDrawable invoke() {
            return new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoPageManagementViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$hardwareAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,3013:1\n29#2:3014\n81#3:3015\n*S KotlinDebug\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$hardwareAbility$2\n*L\n184#1:3014\n184#1:3015\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<pba> {
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[hardwareAbility]init hardwareAbility failed , hardwareAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoPageManagementViewModel photoPageManagementViewModel) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pba invoke() {
            Context applicationContext = this.this$0.c.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(pba.class);
            }
            pba pba = (pba) autoCloseable;
            if (pba == null) {
                kg8.x("PhotoPageManagementViewModel", 3, a.INSTANCE);
            }
            return pba;
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoPageManagementViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$ipcAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,3013:1\n29#2:3014\n81#3:3015\n*S KotlinDebug\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$ipcAbility$2\n*L\n173#1:3014\n173#1:3015\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<aca> {
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[ipcAbility]init ipcAbility failed , ipcAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoPageManagementViewModel photoPageManagementViewModel) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final aca invoke() {
            Context applicationContext = this.this$0.c.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(aca.class);
            }
            aca aca = (aca) autoCloseable;
            if (aca == null) {
                kg8.x("PhotoPageManagementViewModel", 3, a.INSTANCE);
            }
            return aca;
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<MutableLiveData<Boolean>> {
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PhotoPageManagementViewModel photoPageManagementViewModel) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MutableLiveData<Boolean> invoke() {
            Object systemService = this.this$0.c.getContext().getSystemService("keyguard");
            Boolean bool = null;
            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            if (keyguardManager != null) {
                bool = Boolean.valueOf(keyguardManager.isKeyguardLocked());
            }
            return new MutableLiveData<>(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_quick_photo_public", false, 6));
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoPageManagementViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$moduleAccessAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,3013:1\n29#2:3014\n81#3:3015\n*S KotlinDebug\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$moduleAccessAbility$2\n*L\n206#1:3014\n206#1:3015\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<pda> {
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[moduleAccessAbility] fromSelfSplit, moduleAccessAbility should be null";
            }
        }

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[moduleAccessAbility] init moduleAccessAbility failed , moduleAccessAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PhotoPageManagementViewModel photoPageManagementViewModel) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pda invoke() {
            InvokeFrom value = this.this$0.c.J().e.getValue();
            boolean z = true;
            AutoCloseable autoCloseable = null;
            if (!(value != null && value.d)) {
                PhotoInputArgumentsViewModel.c value2 = this.this$0.c.J().n.getValue();
                if (value2 == null || value2.K) {
                    z = false;
                }
                if (!z) {
                    Context applicationContext = this.this$0.c.getContext().getApplicationContext();
                    GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(pda.class);
                    }
                    pda pda = (pda) autoCloseable;
                    kg8.x("PhotoPageManagementViewModel", 3, b.INSTANCE);
                    return pda;
                }
            }
            kg8.x("PhotoPageManagementViewModel", 3, a.INSTANCE);
            return null;
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$notifyPrepareReturningFromGallery$1", f = "PhotoPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ PhotoPageManagementViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PhotoPageManagementViewModel photoPageManagementViewModel) {
                super(0);
                this.this$0 = photoPageManagementViewModel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                aca.a J0;
                aca t = this.this$0.t();
                if (t != null && (J0 = t.J0()) != null) {
                    J0.A7(this.this$0.c.getContext());
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(PhotoPageManagementViewModel photoPageManagementViewModel, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = photoPageManagementViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qi8.b("PhotoPageManagementViewModel.prepareReturningFromGallery", new a(this.this$0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$notifyTryingHideSeamlessTransition$1", f = "PhotoPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "notifyTryingHideSeamlessTransition";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(PhotoPageManagementViewModel photoPageManagementViewModel, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = photoPageManagementViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            aca.a J0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qi8.d("hideSeamlessTransition");
                if (this.this$0.F.compareAndSet(false, true)) {
                    kg8.c("PhotoPageManagementViewModel", 3, a.INSTANCE);
                    aca t = this.this$0.t();
                    if (!(t == null || (J0 = t.J0()) == null)) {
                        J0.T4(this.this$0.c.getContext());
                    }
                    PhotoPageManagementViewModel.I(this.this$0.E, Boxing.boxBoolean(true));
                }
                qi8.g();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<ajg> {
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(PhotoPageManagementViewModel photoPageManagementViewModel) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ajg invoke() {
            return new ajg(this.this$0.c);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<jlg> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final jlg invoke() {
            return new jlg();
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<bzg> {
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Set<? extends fue>> {
            final /* synthetic */ PhotoPageManagementViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PhotoPageManagementViewModel photoPageManagementViewModel) {
                super(0);
                this.this$0 = photoPageManagementViewModel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Set<? extends fue> invoke() {
                Set<? extends fue> of;
                kg8.b("PhotoPageManagementViewModel", 3, "[getSelectedItemPaths]");
                PhotoItemViewData f = e7j.f(this.this$0.c.H());
                return (f == null || (of = SetsKt.setOf(fue.b(f.c))) == null) ? SetsKt.emptySet() : of;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(PhotoPageManagementViewModel photoPageManagementViewModel) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final bzg invoke() {
            return new bzg(new a(this.this$0));
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$updateColorDirectAbility$1", f = "PhotoPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class n extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ boolean $enable;
        final /* synthetic */ String $from;
        int label;
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ boolean $enable;
            final /* synthetic */ String $from;
            final /* synthetic */ PhotoPageManagementViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Activity activity, boolean z, PhotoPageManagementViewModel photoPageManagementViewModel, String str) {
                super(0);
                this.$activity = activity;
                this.$enable = z;
                this.this$0 = photoPageManagementViewModel;
                this.$from = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<updateColorDirectAbility> activity=" + this.$activity + " enable=" + this.$enable + " isServiceDisabled=" + this.this$0.m0 + " from=" + this.$from;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z, PhotoPageManagementViewModel photoPageManagementViewModel, Activity activity, String str, Continuation<? super n> continuation) {
            super(2, continuation);
            this.$enable = z;
            this.this$0 = photoPageManagementViewModel;
            this.$activity = activity;
            this.$from = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.$enable, this.this$0, this.$activity, this.$from, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean bool;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.c("PhotoPageManagementViewModel", 3, new a(this.$activity, this.$enable, this.this$0, this.$from));
                if (!this.$enable) {
                    dk4.a(this.$activity);
                    this.this$0.m0 = true;
                } else if (this.this$0.m0) {
                    Activity activity = this.$activity;
                    Lazy lazy = dk4.f3311a;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (!((Boolean) dk4.f3311a.getValue()).booleanValue()) {
                        kg8.P("ColorDirectOperator", null, bk4.INSTANCE, 2);
                    } else {
                        try {
                            Result.Companion companion = Result.Companion;
                            bool = Result.m99constructorimpl(Boolean.valueOf(Settings.System.putString(activity.getContentResolver(), "close_direct_touch_class_name", null)));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r0 = Result.m102exceptionOrNullimpl(bool);
                        if (r0 != null) {
                            kg8.u("ColorDirectOperator", null, new ck4(r0), 2);
                        }
                        Boolean bool2 = Boolean.FALSE;
                        if (Result.m105isFailureimpl(bool)) {
                            bool = bool2;
                        }
                        ((Boolean) bool).booleanValue();
                    }
                    this.this$0.m0 = false;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPageManagementViewModel(PhotoViewModel photoViewModel) {
        super(photoViewModel);
        int i2;
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.c = photoViewModel;
        this.f = new llg(photoViewModel);
        Boolean bool = Boolean.FALSE;
        this.A = new MutableLiveData<>(bool);
        PageTransitionState pageTransitionState = PageTransitionState.NEW;
        this.C = new MutableLiveData<>(pageTransitionState);
        this.D = StateFlowKt.MutableStateFlow(pageTransitionState);
        this.U = new MutableLiveData<>(bool);
        this.c0 = StateFlowKt.MutableStateFlow(bool);
        if (ogj.k(photoViewModel.getContext())) {
            i2 = photoViewModel.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_bottom_fab_ml_screen_center_to_bottom);
        } else {
            i2 = photoViewModel.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_bottom_fab_center_to_bottom);
        }
        this.e0 = new MutableLiveData<>(Integer.valueOf(i2));
        this.f0 = new MutableLiveData<>(bool);
        this.g0 = new MutableLiveData<>();
        this.h0 = LazyKt.lazy(new m(this));
        this.i0 = LazyKt.lazy(l.INSTANCE);
        this.j0 = LazyKt.lazy(g.INSTANCE);
        this.k0 = new HashMap();
    }

    public static void I(MutableLiveData mutableLiveData, Object obj) {
        if (!Intrinsics.areEqual(mutableLiveData.getValue(), obj)) {
            bd2.f(mutableLiveData, obj);
        }
    }

    public static void K(PhotoPageManagementViewModel photoPageManagementViewModel, a aVar, String str) {
        photoPageManagementViewModel.getClass();
        Intrinsics.checkNotNullParameter(aVar, "pageOperationState");
        HashMap hashMap = photoPageManagementViewModel.k0;
        a aVar2 = a.h.b;
        if (!Intrinsics.areEqual(aVar, aVar2)) {
            hashMap.put(str, aVar);
        } else {
            hashMap.remove(str);
        }
        if (!hashMap.isEmpty()) {
            Iterator it = CollectionsKt.filterNotNull(hashMap.values()).iterator();
            if (it.hasNext()) {
                Object next = it.next();
                while (it.hasNext()) {
                    next = ((a) next).c((a) it.next());
                }
                aVar2 = (a) next;
            } else {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
        }
        MutableLiveData<a> mutableLiveData = photoPageManagementViewModel.T;
        if (Intrinsics.areEqual(mutableLiveData.getValue(), aVar2)) {
            kg8.c("PhotoPageManagementViewModel", 3, ckg.INSTANCE);
            return;
        }
        kg8.c("PhotoPageManagementViewModel", 3, new dkg(str, false, aVar, aVar2));
        bd2.f(mutableLiveData, aVar2);
    }

    public static boolean O(IBinder iBinder, int i2) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(iBinder, "inputToken");
        Lazy lazy = n4o.f7437a;
        Intrinsics.checkNotNullParameter(iBinder, "inputToken");
        MethodHandle methodHandle = (MethodHandle) n4o.b.getValue();
        boolean z = false;
        if (methodHandle == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            Boolean bool2 = null;
            q8j.f("WindowManagerWrapper", "[transferTouch] inputToken=" + iBinder, null);
            Object invokeWithArguments = methodHandle.invokeWithArguments(n4o.b(), iBinder, Integer.valueOf(i2));
            if (invokeWithArguments instanceof Boolean) {
                bool2 = (Boolean) invokeWithArguments;
            }
            if (bool2 != null) {
                z = bool2.booleanValue();
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(bool);
        if (r7 != null) {
            q8j.f("WindowManagerWrapper", "[transferTouch] error=" + r7, r7);
        }
        Boolean bool3 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool3;
        }
        return ((Boolean) bool).booleanValue();
    }

    public static final void h(PageTransitionState pageTransitionState, PhotoPageManagementViewModel photoPageManagementViewModel) {
        photoPageManagementViewModel.getClass();
        kg8.c("PhotoPageManagementViewModel", 3, new f(pageTransitionState, photoPageManagementViewModel));
        photoPageManagementViewModel.c.I().q = false;
        bd2.f(photoPageManagementViewModel.C, pageTransitionState);
        photoPageManagementViewModel.D.setValue(pageTransitionState);
    }

    public static final void i(PhotoPageManagementViewModel photoPageManagementViewModel, String str) {
        Drawable drawable;
        fvm fvm;
        PhotoViewModel photoViewModel = photoPageManagementViewModel.c;
        tjf.c value = photoViewModel.E().o.getValue();
        fvm fvm2 = null;
        if (value == null || (drawable = value.b) == null) {
            PhotoInputArgumentsViewModel.f value2 = photoViewModel.J().g.getValue();
            if (value2 != null) {
                drawable = value2.e;
            } else {
                drawable = null;
            }
        }
        PhotoItemViewData f2 = e7j.f(photoViewModel.H());
        MutableLiveData<fvm> mutableLiveData = photoPageManagementViewModel.S;
        if (f2 != null) {
            fvm = q.a(f2, drawable);
        } else {
            PhotoInputArgumentsViewModel.f value3 = photoViewModel.J().g.getValue();
            if (value3 != null) {
                fvm = new fvm(value3.b, value3.d, value3.e, value3.h);
            } else {
                fvm value4 = mutableLiveData.getValue();
                if (value4 != null) {
                    Size size = value4.f4302a;
                    Intrinsics.checkNotNullParameter(size, "size");
                    String str2 = value4.b;
                    Intrinsics.checkNotNullParameter(str2, "mimeType");
                    Bundle bundle = value4.d;
                    Intrinsics.checkNotNullParameter(bundle, "extra");
                    fvm2 = new fvm(size, str2, drawable, bundle);
                }
                if (fvm2 == null) {
                    kg8.c("PhotoPageManagementViewModel", 3, new tkg(str));
                    return;
                }
                fvm = fvm2;
            }
        }
        kg8.c("PhotoPageManagementViewModel", 3, new skg(str, fvm));
        I(mutableLiveData, fvm);
    }

    public static /* synthetic */ void n(PhotoPageManagementViewModel photoPageManagementViewModel, boolean z, String str, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        photoPageManagementViewModel.m(str, z, false);
    }

    public static String w(int i2) {
        if (i2 == 4) {
            return "ENTER_PHOTO_ANIMATION";
        }
        if (i2 == 5) {
            return "EXIT_PHOTO_ANIMATION";
        }
        switch (i2) {
            case 9:
                return "EXIT_PHOTO_FROM_CAMERA_SEAMLESS";
            case 10:
                return "ENTER_PHOTO_FROM_CAMERA_OTHER";
            case 11:
                return "EXIT_PHOTO_FROM_CAMERA_OTHER";
            case 12:
                return "ENTER_PHOTO_FROM_OTHER";
            default:
                return "";
        }
    }

    public final synchronized void A(int i2, d.c cVar, d.c cVar2) {
        if (y()) {
            if (i2 >= 0 && e7j.g(this.c.H()) == i2) {
                Integer num = this.n0;
                if (num != null) {
                    int intValue = num.intValue();
                    if (this.o0) {
                        PhotoItemViewData f2 = e7j.f(this.c.H());
                        if (f2 == null) {
                            kg8.c("PhotoPageManagementViewModel", 3, ojg.INSTANCE);
                        } else if (f2.d != intValue) {
                            kg8.c("PhotoPageManagementViewModel", 3, new ljg(intValue, f2));
                        } else if (f2.a() == PhotoItemViewData.ContentQuality.HIGH) {
                            if (!Intrinsics.areEqual(cVar2, d.c.C0974c.b) && !Intrinsics.areEqual(cVar, cVar2)) {
                                this.n0 = null;
                                kg8.c("PhotoPageManagementViewModel", 3, new mjg(i2, intValue));
                                Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.h(Dispatchers.INSTANCE), null, new njg(this, intValue, cVar2, System.currentTimeMillis(), null), 2, null);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void B(Window window, RefreshRateRequest refreshRateRequest) {
        com.oplus.gallery.framework.abilities.hardware.f v5;
        Intrinsics.checkNotNullParameter(refreshRateRequest, SearchProtocol.ARG_REQUEST);
        kg8.c("PhotoPageManagementViewModel", 3, new h(refreshRateRequest));
        if (window == null) {
            kg8.H("PhotoPageManagementViewModel", 3, i.INSTANCE);
            return;
        }
        pba pba = (pba) this.e.getValue();
        if (pba == null || (v5 = pba.v5()) == null) {
            kg8.H("PhotoPageManagementViewModel", 3, j.INSTANCE);
        } else {
            v5.r(window, refreshRateRequest.getFreshRate());
        }
    }

    public final void C(IScreen.ClearBrightnessMode clearBrightnessMode) {
        com.oplus.gallery.framework.abilities.hardware.f v5;
        Intrinsics.checkNotNullParameter(clearBrightnessMode, "clearMode");
        pba pba = (pba) this.e.getValue();
        if (pba != null && (v5 = pba.v5()) != null) {
            v5.d(clearBrightnessMode, z());
        }
    }

    public final void D(int i2, int i3) {
        boolean z;
        MutableLiveData<Size> mutableLiveData = this.o;
        Size value = mutableLiveData.getValue();
        boolean z2 = true;
        if (value == null || value.getWidth() != i2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Size value2 = mutableLiveData.getValue();
            if (value2 == null || value2.getHeight() != i3) {
                z2 = false;
            }
            if (z2) {
                return;
            }
        }
        bd2.f(mutableLiveData, new Size(i2, i3));
    }

    public final void E(klg klg) {
        klg klg2;
        llg llg = this.f;
        if (klg == null) {
            klg2 = llg.a();
        } else {
            llg.getClass();
            klg2 = klg;
        }
        kg8.c("PhotoPageThemeManager", 3, new mlg(klg2, klg, llg));
        llg.b.tryEmit(klg2);
    }

    public final void F() {
        if (r()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new i(this, null), 3, null);
        }
    }

    public final void G(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "slideEvent");
        boolean areEqual = Intrinsics.areEqual(aVar, a.C0895a.f14630a);
        MutableLiveData<Boolean> mutableLiveData = this.U;
        if (areEqual) {
            F();
            if (bq4.e("feature_is_camera_review_rotate_supported", false, 6)) {
                H();
            }
            bd2.f(mutableLiveData, Boolean.TRUE);
        } else if (Intrinsics.areEqual(aVar, a.b.f14631a)) {
            bd2.f(mutableLiveData, Boolean.FALSE);
        } else if (Intrinsics.areEqual(aVar, a.c.f14632a)) {
            bd2.f(mutableLiveData, Boolean.FALSE);
            F();
        }
    }

    public final void H() {
        if (!r()) {
            I(this.E, Boolean.TRUE);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new j(this, null), 3, null);
        }
    }

    public final void J(String str) {
        Bundle a2 = yn.a("transitionStatus", str);
        pda v = v();
        if (v != null) {
            Bundle unused = v.c3("PHOTO_PAGE_TRANSITION_STATE", a2, false);
        }
    }

    public final void L(int i2) {
        boolean z;
        String w = w(i2);
        if (w.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            boolean z2 = OplusJankWrapper.f13292a;
            OplusJankWrapper.a(this.c.getContext(), w, true, i2);
        }
    }

    public final void M(int i2) {
        boolean z;
        if (w(i2).length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            boolean z2 = OplusJankWrapper.f13292a;
            OplusJankWrapper.b(i2, this.c.getContext());
        }
    }

    public final void N(String str) {
        Intrinsics.checkNotNullParameter(str, "toast");
        bd2.f(this.V, str);
    }

    public final void P(Activity activity, boolean z, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, TypedValues.TransitionType.S_FROM);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.b(Dispatchers.INSTANCE), null, new n(z, this, activity, str, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        super.d();
        jlg jlg = (jlg) this.i0.getValue();
        com.oplus.gallery.foundation.ui.split.a aVar = jlg.b;
        if (aVar != null) {
            aVar.b();
        }
        jlg.b = null;
    }

    public final int j(PhotoReactiveFoldViewModel.FoldStatus foldStatus) {
        boolean z;
        PhotoViewModel photoViewModel = this.c;
        boolean z2 = false;
        if (ogj.k(photoViewModel.getContext())) {
            if (foldStatus == null || foldStatus.isOpened()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                z2 = true;
            }
        }
        if (z2) {
            return photoViewModel.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_thumbline_ml_screen_list_height);
        }
        if (ogj.h(photoViewModel.getContext())) {
            return photoViewModel.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_thumbline_list_height_landscape);
        }
        return photoViewModel.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_thumbline_list_height);
    }

    public final void m(String str, boolean z, boolean z2) {
        Object obj;
        I(this.A, Boolean.valueOf(z));
        MutableLiveData<e> mutableLiveData = this.z;
        if (z && z2) {
            e.b bVar = e.b.g;
            obj = new e.b(bVar.b, bVar.c, null, str, 4);
        } else if (z) {
            e.b bVar2 = e.b.f;
            obj = new e.b(bVar2.b, bVar2.c, null, str, 4);
        } else {
            obj = new e.c(e.c.d.b, str);
        }
        I(mutableLiveData, obj);
    }

    public final xx0<Color> o(boolean z) {
        xx0<Color> a2;
        boolean z2;
        com.oplus.gallery.basebiz.transition.b value = this.q.getValue();
        if (value == null || (a2 = value.a()) == null) {
            return null;
        }
        xx0<Color> a3 = xx0.a(a2, (Object[]) a2.c.clone());
        if (!z) {
            return a3;
        }
        Color[] colorArr = a3.c;
        if (colorArr.length == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(!z2)) {
            return a3;
        }
        Color[] colorArr2 = colorArr;
        Color color = (Color) ArraysKt.first(colorArr);
        float red = color.red();
        float green = color.green();
        float blue = color.blue();
        Float value2 = this.B.getValue();
        if (value2 == null) {
            value2 = Float.valueOf(1.0f);
        }
        Intrinsics.checkNotNull(value2);
        Color valueOf = Color.valueOf(red, green, blue, value2.floatValue());
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        colorArr2[0] = valueOf;
        return a3;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        pda v = v();
        if (v != null) {
            v.K0("PRE_PHOTO_PAGE_TRANSITION_STATE", true, true, new akg(this));
        }
        pda v2 = v();
        if (v2 != null) {
            pda.a.b(v2, "PHOTO_PAGE_COULD_INVALIDATE_MENU", true, false, new bkg(this), 4);
        }
        PhotoViewModel photoViewModel = this.c;
        photoViewModel.H().g.observeForever(new q.a(new ekg(this)));
        photoViewModel.J().n.observeForever(new q.a(new fkg(this)));
        photoViewModel.J().j.observeForever(new q.a(new gkg(this)));
        photoViewModel.J().g.observeForever(new q.a(new hkg(this)));
        photoViewModel.E().o.observeForever(new q.a(new ikg(this)));
        photoViewModel.W().d.observeForever(new q.a(new jkg(this)));
        this.n.observeForever(new q.a(new kkg(this)));
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new lkg(this, null), 2, null);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, tfj.h(Dispatchers.INSTANCE), null, new sjg(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        I(this.E, Boolean.FALSE);
        bd2.g(this.Y, 0L);
        synchronized (this) {
            kg8.c("PhotoPageManagementViewModel", 3, new vjg(this));
            this.n0 = null;
            if (y() && this.l0) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.h(Dispatchers.INSTANCE), null, new wjg(this, System.currentTimeMillis(), null), 2, null);
                this.l0 = false;
            }
        }
        pda v = v();
        if (v != null) {
            v.k2("PRE_PHOTO_PAGE_TRANSITION_STATE");
        }
        pda v2 = v();
        if (v2 != null) {
            v2.k2("PHOTO_PAGE_COULD_INVALIDATE_MENU");
        }
        aca t = t();
        if (t != null) {
            t.close();
        }
        pba pba = (pba) this.e.getValue();
        if (pba != null) {
            pba.close();
        }
        pda v3 = v();
        if (v3 != null) {
            v3.close();
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStart() {
        PhotoReactiveFoldViewModel.FoldStatus foldStatus;
        I(this.h, JumpablePage.PHOTO_PAGE);
        bd2.g(this.Y, Long.valueOf(System.currentTimeMillis()));
        PhotoReactiveFoldViewModel.b value = this.c.W().d.getValue();
        if (value != null) {
            foldStatus = value.b;
        } else {
            foldStatus = null;
        }
        bd2.g(this.b0, Integer.valueOf(j(foldStatus)));
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStop() {
        bd2.g(this.Y, 0L);
        this.o0 = false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00f5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.xx0<android.graphics.Rect> p(com.oplus.gallery.basebiz.transition.b.a r24, android.graphics.Rect r25, android.graphics.Rect r26) {
        /*
        // Method dump skipped, instructions count: 289
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel.p(com.oplus.gallery.basebiz.transition.b$a, android.graphics.Rect, android.graphics.Rect):com.oplus.aiunit.vision.xx0");
    }

    public final boolean q() {
        PhotoInputArgumentsViewModel.c value = this.c.J().n.getValue();
        if (value != null) {
            return value.l;
        }
        return false;
    }

    public final boolean r() {
        PhotoInputArgumentsViewModel.c value = this.c.J().n.getValue();
        if (value != null) {
            return value.j;
        }
        return false;
    }

    public final aca t() {
        return (aca) this.d.getValue();
    }

    public final int u(boolean z) {
        if (!this.c.J().o().getBoolean("from-external")) {
            if (z) {
                return 4;
            }
            return 5;
        } else if (!x() || !q()) {
            if (!x() || !r()) {
                if (x()) {
                    if (z) {
                        return 10;
                    }
                    return 11;
                } else if (z) {
                    return 12;
                } else {
                    return 13;
                }
            } else if (z) {
                return 8;
            } else {
                return 9;
            }
        } else if (z) {
            return 6;
        } else {
            return 7;
        }
    }

    public final pda v() {
        return (pda) this.g.getValue();
    }

    public final boolean x() {
        String str;
        PhotoInputArgumentsViewModel.c value = this.c.J().n.getValue();
        if (value != null) {
            str = value.C;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "camera");
    }

    public final boolean y() {
        return ((Boolean) this.j0.getValue()).booleanValue();
    }

    public final boolean z() {
        boolean z;
        PhotoInputArgumentsViewModel.c value = this.c.J().n.getValue();
        if (value != null) {
            z = value.t;
        } else {
            z = false;
        }
        if (!z || !x()) {
            return false;
        }
        return true;
    }
}
