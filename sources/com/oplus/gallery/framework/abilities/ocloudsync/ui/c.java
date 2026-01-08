package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.oplus.aiunit.vision.do1;
import com.oplus.aiunit.vision.do3;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xu3;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
import java.text.SimpleDateFormat;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudSettingsActivity.kt */
@SourceDebugExtension({"SMAP\nCloudSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSettingsActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity$CloudSettingFragment$initPreferences$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,775:1\n1#2:776\n*E\n"})
/* loaded from: classes9.dex */
public final class c implements COUISwitch.OnLoadingStateChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudSettingsActivity.CloudSettingFragment f14227a;

    /* compiled from: CloudSettingsActivity.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

        /* compiled from: CloudSettingsActivity.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$initPreferences$1$1$onStartLoading$3$1$1", f = "CloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0823a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0823a(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, Continuation<? super C0823a> continuation) {
                super(2, continuation);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0823a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    CloudSettingsActivity.CloudSettingFragment cloudSettingFragment = this.this$0;
                    COUISwitchLoadingPreference cOUISwitchLoadingPreference = cloudSettingFragment.j;
                    if (cOUISwitchLoadingPreference != null) {
                        cOUISwitchLoadingPreference.stopLoading();
                    }
                    cloudSettingFragment.V1(false);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0823a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment) {
            super(0);
            this.this$0 = cloudSettingFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new C0823a(this.this$0, null), 2, null);
        }
    }

    /* compiled from: CloudSettingsActivity.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

        /* compiled from: CloudSettingsActivity.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$initPreferences$1$1$onStartLoading$3$2$1", f = "CloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = cloudSettingFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.this$0.j;
                    if (cOUISwitchLoadingPreference != null) {
                        cOUISwitchLoadingPreference.stopLoading();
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
        public b(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment) {
            super(0);
            this.this$0 = cloudSettingFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(this.this$0, null), 2, null);
        }
    }

    public c(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment) {
        this.f14227a = cloudSettingFragment;
    }

    @Override // com.coui.appcompat.couiswitch.COUISwitch.OnLoadingStateChangedListener
    public final void onStartLoading() {
        View view;
        CloudSettingsActivity.CloudSettingFragment cloudSettingFragment = this.f14227a;
        COUISwitchLoadingPreference cOUISwitchLoadingPreference = cloudSettingFragment.j;
        COUISwitch cOUISwitch = null;
        View view2 = null;
        if (cOUISwitchLoadingPreference != null) {
            view = cOUISwitchLoadingPreference.getSwitch();
        } else {
            view = null;
        }
        if (view instanceof COUISwitch) {
            COUISwitchLoadingPreference cOUISwitchLoadingPreference2 = cloudSettingFragment.j;
            if (cOUISwitchLoadingPreference2 != null) {
                view2 = cOUISwitchLoadingPreference2.getSwitch();
            }
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.coui.appcompat.couiswitch.COUISwitch");
            cOUISwitch = (COUISwitch) view2;
        }
        if (cOUISwitch == null) {
            kg8.b("CloudSettingFragment", 3, "setOnLoadingStateChangedListener switch is null");
            return;
        }
        boolean z = !cOUISwitch.isChecked();
        if (!e01.j().c()) {
            boolean isChecked = cOUISwitch.isChecked();
            COUISwitchLoadingPreference cOUISwitchLoadingPreference3 = cloudSettingFragment.j;
            if (cOUISwitchLoadingPreference3 != null) {
                cOUISwitchLoadingPreference3.stopLoading();
            }
            cloudSettingFragment.V1(isChecked);
            FragmentActivity activity = cloudSettingFragment.getActivity();
            if (activity != null) {
                do3.k(activity, z, CloudSyncOpenEntrance.SETTING, false, null, 56);
            }
            SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
            Intrinsics.checkNotNullParameter("cloud_sync", MapController.ITEM_LAYER_TAG);
            do1.b("2006014027", new xu3("cloud_sync", z));
        } else if (!z) {
            boolean isChecked2 = cOUISwitch.isChecked();
            COUISwitchLoadingPreference cOUISwitchLoadingPreference4 = cloudSettingFragment.j;
            if (cOUISwitchLoadingPreference4 != null) {
                cOUISwitchLoadingPreference4.stopLoading();
            }
            cloudSettingFragment.V1(isChecked2);
            FragmentActivity activity2 = cloudSettingFragment.getActivity();
            if (activity2 != null) {
                e01.c().q0(CloudSyncChannelType.GOOGLE_CHANNEL).e0(activity2);
            }
        } else if (e01.c().q0(CloudSyncChannelType.GOOGLE_CHANNEL).b1()) {
            boolean isChecked3 = cOUISwitch.isChecked();
            COUISwitchLoadingPreference cOUISwitchLoadingPreference5 = cloudSettingFragment.j;
            if (cOUISwitchLoadingPreference5 != null) {
                cOUISwitchLoadingPreference5.stopLoading();
            }
            cloudSettingFragment.V1(isChecked3);
            FragmentActivity activity3 = cloudSettingFragment.getActivity();
            if (activity3 != null) {
                cloudSettingFragment.g = true;
                e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).e0(activity3);
            }
        } else {
            cloudSettingFragment.V1(cOUISwitch.isChecked());
            FragmentActivity activity4 = cloudSettingFragment.getActivity();
            if (activity4 != null) {
                do3.j(activity4, true, CloudSyncOpenEntrance.SETTING, true, new a(cloudSettingFragment), new b(cloudSettingFragment));
            }
        }
    }

    @Override // com.coui.appcompat.couiswitch.COUISwitch.OnLoadingStateChangedListener
    public final void onStopLoading() {
        kg8.b("CloudSettingFragment", 3, "initPreferences onStopLoading");
    }
}
