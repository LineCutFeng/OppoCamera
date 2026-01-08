package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ResolveInfoViewModel.kt */
/* loaded from: classes10.dex */
public final class swi {

    /* renamed from: a  reason: collision with root package name */
    public final ShareInnerViewModel f10119a;
    public final Context e;
    public final MutableLiveData<kwi> b = new MutableLiveData<>();
    public final nwi c = new nwi();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final HashMap<String, String> f = new HashMap<>(8);
    public final a g = new a(this, new Handler(Looper.getMainLooper()));

    /* compiled from: ResolveInfoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends dn9 {
        public final /* synthetic */ swi b;

        /* compiled from: ResolveInfoViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.swi$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0466a extends Lambda implements Function0<String> {
            public static final C0466a INSTANCE = new C0466a();

            public C0466a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onChange: galleryPinContentObserver";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(swi swi, Handler handler) {
            super(handler);
            this.b = swi;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            kg8.c("ResolveInfoViewModel", 3, C0466a.INSTANCE);
            this.b.d.setValue(Boolean.TRUE);
        }
    }

    /* compiled from: ResolveInfoViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ResolveInfoViewModel$updateResolveInfo$1", f = "ResolveInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $forceReloadMediaObject;
        int label;
        final /* synthetic */ swi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(swi swi, boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = swi;
            this.$forceReloadMediaObject = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$forceReloadMediaObject, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Intent intent;
            List list;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Intent j = ShareUtils.j(this.this$0.f10119a.getSelectedItems(), this.$forceReloadMediaObject);
                swi swi = this.this$0;
                ArrayList e = swi.c.e(swi.e, j);
                ShareInnerViewModel shareInnerViewModel = this.this$0.f10119a;
                if (j != null) {
                    j.putExtra("share_enter_from", "oplus_gallery_android");
                    intent = j;
                } else {
                    intent = null;
                }
                shareInnerViewModel.O = intent;
                swi swi2 = this.this$0;
                HashMap<String, String> hashMap = swi2.f;
                if (hashMap.isEmpty()) {
                    int min = Math.min(e.size(), 8);
                    for (int i = 0; i < min; i++) {
                        ActivityInfo activityInfo = ((ResolveInfo) e.get(i)).activityInfo;
                        CharSequence loadLabel = activityInfo.loadLabel(swi2.e.getPackageManager());
                        Intrinsics.checkNotNullExpressionValue(loadLabel, "loadLabel(...)");
                        hashMap.put(activityInfo.applicationInfo.packageName + activityInfo.name, loadLabel.toString());
                    }
                }
                this.this$0.c.getClass();
                if (pi.b()) {
                    List<? extends ResolveInfo> list2 = pi.d;
                    if (list2 == null) {
                        list2 = CollectionsKt.emptyList();
                    }
                    list = CollectionsKt.toList(list2);
                } else {
                    list = CollectionsKt.emptyList();
                }
                swi swi3 = this.this$0;
                swi3.b.postValue(new kwi(j, e, list, swi3.f));
                this.this$0.c.getClass();
                if (pi.b() && j != null) {
                    pi.g(j);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public swi(ShareInnerViewModel shareInnerViewModel) {
        Intrinsics.checkNotNullParameter(shareInnerViewModel, "mainModel");
        this.f10119a = shareInnerViewModel;
        this.e = shareInnerViewModel.getContext();
    }

    public final void a(boolean z) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.f10119a), tfj.f(Dispatchers.INSTANCE), null, new b(this, z, null), 2, null);
    }
}
