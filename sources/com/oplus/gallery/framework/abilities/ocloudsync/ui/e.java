package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.preference.COUIRecommendedPreference;
import com.oplus.aiunit.vision.bt3;
import com.oplus.aiunit.vision.do1;
import com.oplus.aiunit.vision.ou3;
import com.oplus.aiunit.vision.rq3;
import com.oplus.gallery.business_lib.cloudsync.FaqInfo;
import com.oplus.gallery.business_lib.cloudsync.FaqItem;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CloudSettingsActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$refreshBottomFaq$1", f = "CloudSettingsActivity.kt", i = {}, l = {630}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

    /* compiled from: CloudSettingsActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$refreshBottomFaq$1$1", f = "CloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCloudSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSettingsActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity$CloudSettingFragment$refreshBottomFaq$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,775:1\n1855#2,2:776\n1#3:778\n*S KotlinDebug\n*F\n+ 1 CloudSettingsActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSettingsActivity$CloudSettingFragment$refreshBottomFaq$1$1\n*L\n636#1:776,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FaqInfo $faqInfo;
        int label;
        final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

        /* compiled from: CloudSettingsActivity.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.ui.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0824a extends Lambda implements Function0<Unit> {
            final /* synthetic */ FaqItem $item;
            final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0824a(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, FaqItem faqItem) {
                super(0);
                this.this$0 = cloudSettingFragment;
                this.$item = faqItem;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                CloudSettingsActivity.CloudSettingFragment cloudSettingFragment = this.this$0;
                FaqItem faqItem = this.$item;
                int i = CloudSettingsActivity.CloudSettingFragment.w;
                FragmentActivity activity = cloudSettingFragment.getActivity();
                if (activity != null) {
                    bt3.b(activity, new b(cloudSettingFragment, faqItem), 6);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FaqInfo faqInfo, CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$faqInfo = faqInfo;
            this.this$0 = cloudSettingFragment;
        }

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3$lambda$2(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, FaqItem faqItem, View view) {
            FragmentActivity activity = cloudSettingFragment.getActivity();
            if (activity != null) {
                bt3.c(activity, new C0824a(cloudSettingFragment, faqItem));
            }
            String title = faqItem.getTitle();
            if (title != null) {
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                Intrinsics.checkNotNullParameter(title, "title");
                SimpleDateFormat simpleDateFormat2 = CloudSyncTrackHelper.f14198a;
                do1.b("2006014027", new ou3(title));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$faqInfo, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$faqInfo == null) {
                    COUIRecommendedPreference cOUIRecommendedPreference = this.this$0.s;
                    if (cOUIRecommendedPreference != null) {
                        cOUIRecommendedPreference.setVisible(false);
                    }
                    return Unit.INSTANCE;
                }
                ArrayList arrayList = new ArrayList();
                List<FaqItem> list = this.$faqInfo.getList();
                if (list != null) {
                    CloudSettingsActivity.CloudSettingFragment cloudSettingFragment = this.this$0;
                    for (FaqItem faqItem : list) {
                        arrayList.add(new COUIRecommendedPreference.RecommendedEntity(faqItem.getTitle(), new rq3(cloudSettingFragment, faqItem)));
                    }
                }
                COUIRecommendedPreference cOUIRecommendedPreference2 = this.this$0.s;
                if (cOUIRecommendedPreference2 != null) {
                    FaqInfo faqInfo = this.$faqInfo;
                    cOUIRecommendedPreference2.setVisible(true);
                    cOUIRecommendedPreference2.setTitle(faqInfo.getTitle());
                    cOUIRecommendedPreference2.setData(arrayList);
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
    public e(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, Continuation<? super e> continuation) {
        super(2, continuation);
        this.this$0 = cloudSettingFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x00c0 A[Catch: all -> 0x011b, TryCatch #0 {, blocks: (B:10:0x001e, B:13:0x0024, B:14:0x002a, B:16:0x003c, B:18:0x0044, B:21:0x0049, B:22:0x004f, B:26:0x0062, B:28:0x007b, B:31:0x0080, B:33:0x0084, B:39:0x0090, B:41:0x0096, B:42:0x009a, B:44:0x009e, B:50:0x00a8, B:51:0x00b4, B:53:0x00b8, B:54:0x00bc, B:56:0x00c0, B:60:0x00c9, B:62:0x00d2, B:63:0x00d6, B:65:0x00dc, B:68:0x00ea), top: B:79:0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00c9 A[Catch: all -> 0x011b, TRY_LEAVE, TryCatch #0 {, blocks: (B:10:0x001e, B:13:0x0024, B:14:0x002a, B:16:0x003c, B:18:0x0044, B:21:0x0049, B:22:0x004f, B:26:0x0062, B:28:0x007b, B:31:0x0080, B:33:0x0084, B:39:0x0090, B:41:0x0096, B:42:0x009a, B:44:0x009e, B:50:0x00a8, B:51:0x00b4, B:53:0x00b8, B:54:0x00bc, B:56:0x00c0, B:60:0x00c9, B:62:0x00d2, B:63:0x00d6, B:65:0x00dc, B:68:0x00ea), top: B:79:0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00d2 A[Catch: all -> 0x011b, TRY_ENTER, TryCatch #0 {, blocks: (B:10:0x001e, B:13:0x0024, B:14:0x002a, B:16:0x003c, B:18:0x0044, B:21:0x0049, B:22:0x004f, B:26:0x0062, B:28:0x007b, B:31:0x0080, B:33:0x0084, B:39:0x0090, B:41:0x0096, B:42:0x009a, B:44:0x009e, B:50:0x00a8, B:51:0x00b4, B:53:0x00b8, B:54:0x00bc, B:56:0x00c0, B:60:0x00c9, B:62:0x00d2, B:63:0x00d6, B:65:0x00dc, B:68:0x00ea), top: B:79:0x001e }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
        // Method dump skipped, instructions count: 286
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.ui.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
