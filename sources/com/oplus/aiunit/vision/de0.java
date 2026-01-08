package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: AlbumCoverBinding.kt */
@SourceDebugExtension({"SMAP\nAlbumCoverBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumCoverBinding.kt\ncom/oplus/gallery/business_lib/ui/fragment/AlbumCoverBinding\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,195:1\n1855#2,2:196\n*S KotlinDebug\n*F\n+ 1 AlbumCoverBinding.kt\ncom/oplus/gallery/business_lib/ui/fragment/AlbumCoverBinding\n*L\n105#1:196,2\n*E\n"})
/* loaded from: classes8.dex */
public final class de0 {

    /* renamed from: a  reason: collision with root package name */
    public final BaseAlbumFragment f3223a;
    public final COUIToolbar b;
    public final AlbumViewModel c;
    public final Function0<AlbumViewData> d;
    public COUIPopupListWindow f;
    public final Lazy e = LazyKt.lazy(new be0(this));
    public final Lazy g = LazyKt.lazy(new ce0(this));

    /* compiled from: AlbumCoverBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f3224a;

        public a(ae0 ae0) {
            Intrinsics.checkNotNullParameter(ae0, "function");
            this.f3224a = ae0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f3224a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f3224a;
        }

        public final int hashCode() {
            return this.f3224a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f3224a.invoke(obj);
        }
    }

    /* compiled from: AlbumCoverBinding.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.AlbumCoverBinding$selectCover$1", f = "AlbumCoverBinding.kt", i = {}, l = {150, VibrateUtils.TYPE_STEPABLE_REGULATE}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ lsj<fue> $session;
        final /* synthetic */ AlbumViewData $tmpAlbumViewData;
        int label;
        final /* synthetic */ de0 this$0;

        /* compiled from: AlbumCoverBinding.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.AlbumCoverBinding$selectCover$1$1", f = "AlbumCoverBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ lsj<fue> $session;
            final /* synthetic */ AlbumViewData $tmpAlbumViewData;
            int label;
            final /* synthetic */ de0 this$0;

            /* compiled from: AlbumCoverBinding.kt */
            /* renamed from: com.oplus.aiunit.vision.de0$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0149a extends Lambda implements Function2<String, Bundle, Unit> {
                final /* synthetic */ de0 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0149a(de0 de0) {
                    super(2);
                    this.this$0 = de0;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Bundle bundle) {
                    invoke(str, bundle);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str, Bundle bundle) {
                    String string;
                    Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) == -1 && (string = bundle.getString("result_data")) != null) {
                        AlbumViewModel albumViewModel = this.this$0.c;
                        albumViewModel.getClass();
                        Intrinsics.checkNotNullParameter(string, "coverItemPath");
                        Job unused = BuildersKt__Builders_commonKt.launch$default(albumViewModel, Dispatchers.getIO(), null, new cn0(string, albumViewModel, null), 2, null);
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(de0 de0, lsj<fue> lsj, AlbumViewData albumViewData, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = de0;
                this.$session = lsj;
                this.$tmpAlbumViewData = albumViewData;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$session, this.$tmpAlbumViewData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    FragmentActivity requireActivity = this.this$0.f3223a.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                    FragmentManager supportFragmentManager = requireActivity.getSupportFragmentManager();
                    Bundle createBundle = new SelectInputData(1, false, true, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, de0.a(this.this$0).getString(R$string.base_album_modify_cover_title), this.$session.f6904a, null, this.$tmpAlbumViewData.getModelType(), BundleKt.bundleOf(TuplesKt.to("path_str", this.$tmpAlbumViewData.getId())), this.$tmpAlbumViewData.getModelType(), BundleKt.bundleOf(TuplesKt.to("path_str", this.$tmpAlbumViewData.getId()), TuplesKt.to("isSupportPreviewPhoto.key", Boxing.boxBoolean(true))), null, null, false, 0, 0, false, false, 133210106, null).createBundle();
                    createBundle.putString("request_key", "albumSelectCover.requestKey");
                    PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
                    if (panelDialog != null) {
                        FragmentKt.setFragmentResultListener(panelDialog, "albumSelectCover.requestKey", new C0149a(this.this$0));
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(de0 de0, lsj<fue> lsj, AlbumViewData albumViewData, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = de0;
            this.$session = lsj;
            this.$tmpAlbumViewData = albumViewData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$session, this.$tmpAlbumViewData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AlbumViewModel albumViewModel = this.this$0.c;
                this.label = 1;
                obj = albumViewModel.H();
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fue fue = (fue) obj;
            if (fue == null) {
                return Unit.INSTANCE;
            }
            lsj<fue> lsj = this.$session;
            AtomicInteger atomicInteger = lsj.h;
            lsj.l(fue, true);
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, this.$session, this.$tmpAlbumViewData, null);
            this.label = 2;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public de0(BaseAlbumFragment baseAlbumFragment, COUIToolbar cOUIToolbar, AlbumViewModel albumViewModel, dm1 dm1) {
        Intrinsics.checkNotNullParameter(baseAlbumFragment, "fragment");
        Intrinsics.checkNotNullParameter(cOUIToolbar, "toolbar");
        Intrinsics.checkNotNullParameter(albumViewModel, "albumViewModel");
        Intrinsics.checkNotNullParameter(dm1, "onGetAlbumViewData");
        this.f3223a = baseAlbumFragment;
        this.b = cOUIToolbar;
        this.c = albumViewModel;
        this.d = dm1;
        ((LiveData) albumViewModel.q.getValue()).observe(baseAlbumFragment, new a(new ae0(this)));
    }

    public static final Context a(de0 de0) {
        Object value = de0.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    public final void b() {
        AlbumViewData invoke = this.d.invoke();
        if (invoke == null) {
            kg8.b("AlbumCoverBinding", 5, "selectCover: viewData is null.");
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f3223a), Dispatchers.getIO(), null, new b(this, uue.c.a(-1), invoke, null), 2, null);
    }
}
