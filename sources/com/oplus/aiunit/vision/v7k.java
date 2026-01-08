package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.shortcuts.chooser.TargetInfo;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShareInnerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$onHandleDirectShare$2", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class v7k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ Bundle $choosertTargetIntentExtras;
    final /* synthetic */ String $packagesName;
    final /* synthetic */ int $position;
    final /* synthetic */ Set<fue> $selectedItems;
    final /* synthetic */ TargetInfo $targetInfo;
    final /* synthetic */ Intent $targetIntent;
    int label;
    final /* synthetic */ ShareInnerViewModel this$0;

    /* compiled from: ShareInnerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ BaseActivity $activity;
        final /* synthetic */ Bundle $choosertTargetIntentExtras;
        final /* synthetic */ String $packagesName;
        final /* synthetic */ int $position;
        final /* synthetic */ TargetInfo $targetInfo;
        final /* synthetic */ Intent $targetIntent;
        final /* synthetic */ ShareInnerViewModel this$0;

        /* compiled from: ShareInnerViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.v7k$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0508a extends Lambda implements Function1<Integer, Unit> {
            final /* synthetic */ BaseActivity $activity;
            final /* synthetic */ TargetInfo $targetInfo;
            final /* synthetic */ ShareInnerViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0508a(ShareInnerViewModel shareInnerViewModel, BaseActivity baseActivity, TargetInfo targetInfo) {
                super(1);
                this.this$0 = shareInnerViewModel;
                this.$activity = baseActivity;
                this.$targetInfo = targetInfo;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                this.this$0.b0(this.$activity, this.$targetInfo);
            }
        }

        /* compiled from: ShareInnerViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Bundle $choosertTargetIntentExtras;
            final /* synthetic */ Intent $targetIntent;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Intent intent, Bundle bundle) {
                super(0);
                this.$targetIntent = intent;
                this.$choosertTargetIntentExtras = bundle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onHandleDirectShare:isEraseAnyPrivacyInfo:" + this.$targetIntent + ", intentExtra " + this.$targetIntent.getExtras() + ", choosertTargetIntentExtras: " + this.$choosertTargetIntentExtras;
            }
        }

        /* compiled from: ShareInnerViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onHandleDirectShare:isConvertAnyFormat";
            }
        }

        /* compiled from: ShareInnerViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ TargetInfo $targetInfo;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(TargetInfo targetInfo) {
                super(0);
                this.$targetInfo = targetInfo;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onHandleDirectShare:other::" + this.$targetInfo.getTargetIntent();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ShareInnerViewModel shareInnerViewModel, int i, String str, BaseActivity baseActivity, TargetInfo targetInfo, Intent intent, Bundle bundle) {
            super(0);
            this.this$0 = shareInnerViewModel;
            this.$position = i;
            this.$packagesName = str;
            this.$activity = baseActivity;
            this.$targetInfo = targetInfo;
            this.$targetIntent = intent;
            this.$choosertTargetIntentExtras = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ShareInnerViewModel shareInnerViewModel = this.this$0;
            cpj cpj = shareInnerViewModel.S.o;
            if (cpj != null) {
                Intent intent = this.$targetIntent;
                int i = this.$position;
                String str = this.$packagesName;
                BaseActivity baseActivity = this.$activity;
                TargetInfo targetInfo = this.$targetInfo;
                Bundle bundle = this.$choosertTargetIntentExtras;
                if (cpj.i()) {
                    cpj.d = new C0508a(shareInnerViewModel, baseActivity, targetInfo);
                    kg8.c("ShareInnerViewModel", 3, new b(intent, bundle));
                    cpj.j(i, intent, str);
                    return;
                }
            }
            cpj cpj2 = this.this$0.S.o;
            if (cpj2 != null ? cpj2.h() : false) {
                kg8.c("ShareInnerViewModel", 3, c.INSTANCE);
                this.this$0.S.a(this.$position, this.$packagesName, true);
                return;
            }
            kg8.c("ShareInnerViewModel", 3, new d(this.$targetInfo));
            this.this$0.b0(this.$activity, this.$targetInfo);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v7k(Intent intent, Set<fue> set, ShareInnerViewModel shareInnerViewModel, int i, String str, BaseActivity baseActivity, TargetInfo targetInfo, Bundle bundle, Continuation<? super v7k> continuation) {
        super(2, continuation);
        this.$targetIntent = intent;
        this.$selectedItems = set;
        this.this$0 = shareInnerViewModel;
        this.$position = i;
        this.$packagesName = str;
        this.$activity = baseActivity;
        this.$targetInfo = targetInfo;
        this.$choosertTargetIntentExtras = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new v7k(this.$targetIntent, this.$selectedItems, this.this$0, this.$position, this.$packagesName, this.$activity, this.$targetInfo, this.$choosertTargetIntentExtras, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = this.$targetIntent;
            Set<fue> set = this.$selectedItems;
            String[] strArr = ShareUtils.f13714a;
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            if (set == null || set.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                ArrayList arrayList2 = new ArrayList();
                boolean z2 = false;
                boolean z3 = false;
                for (fue fue : set) {
                    int j = j45.j(fue);
                    if (z2 || j == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 || j == 3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (ShareUtils.m(fue)) {
                        qlc i = fwb.i(fue, true, false);
                        if (i != null) {
                            kg8.c("ShareUtils", 3, new o9k(fue, i));
                            arrayList.add(i.e());
                            intent.putExtra("editor_image_path", i.w());
                            intent.putExtra("editor_media_item_path", fue.toString());
                            intent.putExtra("editor_media_set_path", t1l.s0.c(i.r).toString());
                            intent.putExtra("rotation", i.K());
                        }
                        arrayList2.add(fue.toString());
                    }
                }
                int size = arrayList.size();
                if (size > 0) {
                    String str = "*/*";
                    if (!z2 || !z3) {
                        if (z2) {
                            str = VideoUtils.IMAGE_UNSPECIFIED;
                        } else if (z3) {
                            str = VideoUtils.VIDEO_UNSPECIFIED;
                        }
                    }
                    if (size > 1) {
                        intent.setAction("android.intent.action.SEND_MULTIPLE");
                        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    } else {
                        intent.setAction("android.intent.action.SEND");
                        intent.putExtra("android.intent.extra.STREAM", (Parcelable) arrayList.get(0));
                    }
                    intent.setType(str);
                }
                kg8.c("ShareUtils", 3, new p9k(size));
                intent.putExtra("extra_path_array", arrayList2);
                intent.addFlags(1);
                intent.addFlags(143130624);
            }
            fw4.b(y41.f12395a, new a(this.this$0, this.$position, this.$packagesName, this.$activity, this.$targetInfo, this.$targetIntent, this.$choosertTargetIntentExtras));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((v7k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
