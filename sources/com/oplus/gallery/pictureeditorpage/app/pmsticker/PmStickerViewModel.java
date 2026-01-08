package com.oplus.gallery.pictureeditorpage.app.pmsticker;

import android.app.Application;
import android.content.Context;
import android.provider.Settings;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.xeh;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerMissionChecker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PmStickerViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/pmsticker/PmStickerViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PmStickerViewModel extends BaseViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineDispatcher f15311a = Dispatchers.getIO();
    public final Lazy b = LazyKt.lazy(new b(this));
    public final Lazy c = LazyKt.lazy(a.INSTANCE);
    public boolean d;
    public boolean e;

    /* compiled from: PmStickerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.picture3d_pm_sticker_menu_item_size));
        }
    }

    /* compiled from: PmStickerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<MutableLiveData<List<? extends heh>>> {
        final /* synthetic */ PmStickerViewModel this$0;

        /* compiled from: PmStickerViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.pmsticker.PmStickerViewModel$stickers$2$1$1", f = "PmStickerViewModel.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MutableLiveData<List<heh>> $it;
            Object L$0;
            int label;
            final /* synthetic */ PmStickerViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MutableLiveData<List<heh>> mutableLiveData, PmStickerViewModel pmStickerViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$it = mutableLiveData;
                this.this$0 = pmStickerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$it, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MutableLiveData<List<heh>> mutableLiveData;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableLiveData<List<heh>> mutableLiveData2 = this.$it;
                    PmStickerViewModel pmStickerViewModel = this.this$0;
                    this.L$0 = mutableLiveData2;
                    this.label = 1;
                    Object C = PmStickerViewModel.C(pmStickerViewModel, this);
                    if (C == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableLiveData = mutableLiveData2;
                    obj = C;
                } else if (i == 1) {
                    mutableLiveData = (MutableLiveData) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableLiveData.setValue(obj);
                this.this$0.getClass();
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PmStickerViewModel pmStickerViewModel) {
            super(0);
            this.this$0 = pmStickerViewModel;
        }

        /* Return type fixed from 'androidx.lifecycle.MutableLiveData<java.util.List<com.oplus.aiunit.vision.heh>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final MutableLiveData<List<? extends heh>> invoke() {
            MutableLiveData<List<? extends heh>> mutableLiveData = new MutableLiveData<>();
            PmStickerViewModel pmStickerViewModel = this.this$0;
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(pmStickerViewModel), null, null, new a(mutableLiveData, pmStickerViewModel, null), 3, null);
            return mutableLiveData;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PmStickerViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public static final Object C(PmStickerViewModel pmStickerViewModel, Continuation continuation) {
        boolean z;
        pmStickerViewModel.getClass();
        PmStickerMissionChecker.a aVar = PmStickerMissionChecker.f14969a;
        PmStickerMissionChecker.Mission mission = PmStickerMissionChecker.Mission.GAME;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        boolean z2 = false;
        if (Settings.Global.getInt(context.getContentResolver(), mission.getSettingName(), 0) != 0) {
            z = true;
        } else {
            z = false;
        }
        pmStickerViewModel.d = z;
        PmStickerMissionChecker.Mission mission2 = PmStickerMissionChecker.Mission.CHARGE;
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        if (Settings.Global.getInt(context2.getContentResolver(), mission2.getSettingName(), 0) != 0) {
            z2 = true;
        }
        pmStickerViewModel.e = z2;
        return BuildersKt.withContext(pmStickerViewModel.f15311a, new xeh(pmStickerViewModel, null), continuation);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "PmStickerViewModel";
    }
}
