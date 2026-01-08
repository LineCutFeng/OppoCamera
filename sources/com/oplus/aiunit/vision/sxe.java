package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment;
import com.oplus.gallery.explorepage.person.PersonDetailHeaderView;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PersonDetailAlbumFragment.kt */
/* loaded from: classes8.dex */
public final class sxe extends Lambda implements Function1<AlbumViewData, Unit> {
    final /* synthetic */ PersonDetailHeaderView $this_apply;
    final /* synthetic */ PersonDetailAlbumFragment this$0;

    /* compiled from: PersonDetailAlbumFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment$initHeader$1$1$2$1$1", f = "PersonDetailAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ String $pathStr;
        int label;
        final /* synthetic */ PersonDetailAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonDetailAlbumFragment personDetailAlbumFragment, FragmentActivity fragmentActivity, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = personDetailAlbumFragment;
            this.$activity = fragmentActivity;
            this.$pathStr = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$activity, this.$pathStr, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.u1 = true;
                IScanDM i = e01.i();
                FragmentActivity fragmentActivity = this.$activity;
                long j = this.this$0.o1;
                String str = fue.b(this.$pathStr).b;
                Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
                i.W(fragmentActivity, j, Long.parseLong(str), 0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sxe(PersonDetailAlbumFragment personDetailAlbumFragment, PersonDetailHeaderView personDetailHeaderView) {
        super(1);
        this.this$0 = personDetailAlbumFragment;
        this.$this_apply = personDetailHeaderView;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$3$lambda$2(PersonDetailAlbumFragment personDetailAlbumFragment, FragmentActivity fragmentActivity, String str, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(personDetailAlbumFragment, "this$0");
        Intrinsics.checkNotNullParameter(fragmentActivity, "$activity");
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) == -1 && (string = bundle.getString("result_data")) != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(personDetailAlbumFragment), Dispatchers.getIO(), null, new a(personDetailAlbumFragment, fragmentActivity, string, null), 2, null);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
        invoke(albumViewData);
        return Unit.INSTANCE;
    }

    public final void invoke(AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(albumViewData, "newAlbumViewData");
        lsj<fue> a2 = uue.c.a(-1);
        fue b = fue.b(albumViewData.getId());
        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
        AtomicInteger atomicInteger = lsj.h;
        a2.l(b, true);
        PersonDetailAlbumFragment personDetailAlbumFragment = this.this$0;
        AlbumViewData albumViewData2 = personDetailAlbumFragment.a1;
        if (albumViewData2 == null) {
            int i = PersonDetailAlbumFragment.x1;
            kg8.G(3, personDetailAlbumFragment.e0, "initHeader: viewData is null.");
            return;
        }
        FragmentActivity activity = personDetailAlbumFragment.getActivity();
        if (activity != null) {
            PersonDetailAlbumFragment personDetailAlbumFragment2 = this.this$0;
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            String string = this.$this_apply.getResources().getString(R$string.main_for_profile_title);
            int i2 = a2.f6904a;
            String modelType = albumViewData2.getModelType();
            fue fue = v1l.e;
            Bundle createBundle = new SelectInputData(1, false, true, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, string, i2, 8, modelType, BundleKt.bundleOf(TuplesKt.to("path_str", fue.e(fue.b(albumViewData2.getId()).b).toString())), albumViewData2.getModelType(), BundleKt.bundleOf(TuplesKt.to("path_str", fue.e(fue.b(albumViewData2.getId()).b).toString()), TuplesKt.to("isSupportPreviewPhoto.key", Boolean.TRUE)), null, null, false, 0, 0, false, false, 133177338, null).createBundle();
            createBundle.putString("request_key", "personDetailSelectCover.requestKey");
            Unit unit = Unit.INSTANCE;
            PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
            if (panelDialog != null) {
                panelDialog.R1("personDetailSelectCover.requestKey", new FragmentResultListener(activity) { // from class: com.oplus.aiunit.vision.rxe
                    public final /* synthetic */ FragmentActivity b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.fragment.app.FragmentResultListener
                    public final void onFragmentResult(String str, Bundle bundle) {
                        sxe.a(PersonDetailAlbumFragment.this, this.b, str, bundle);
                    }
                });
            } else {
                panelDialog = null;
            }
            personDetailAlbumFragment2.t1 = panelDialog;
        }
    }
}
