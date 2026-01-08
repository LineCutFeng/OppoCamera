package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.os.UserHandle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.os.OplusBuild;
import com.oplus.shortcuts.AppPredictorFactory;
import com.oplus.shortcuts.ShortcutLoader;
import com.oplus.shortcuts.chooser.DisplayResolveInfo;
import com.oplus.wrapper.app.prediction.AppPredictor;
import com.oplus.wrapper.content.pm.PackageManager;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: DirectShareViewModel.kt */
@SourceDebugExtension({"SMAP\nDirectShareViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DirectShareViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/DirectShareViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,239:1\n1#2:240\n1864#3,3:241\n*S KotlinDebug\n*F\n+ 1 DirectShareViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/DirectShareViewModel\n*L\n149#1:241,3\n*E\n"})
/* loaded from: classes10.dex */
public final class tj5 {

    /* renamed from: a  reason: collision with root package name */
    public final ShareInnerViewModel f10369a;
    public final Context d;
    public final Lazy b = LazyKt.lazy(c.INSTANCE);
    public final nwi c = new nwi();
    public final Lazy e = LazyKt.lazy(new b(this));
    public final Lazy f = LazyKt.lazy(a.INSTANCE);
    public final MutableLiveData<rj5> g = new MutableLiveData<>();

    /* compiled from: DirectShareViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(lce.g());
        }
    }

    /* compiled from: DirectShareViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ tj5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(tj5 tj5) {
            super(0);
            this.this$0 = tj5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            this.this$0.getClass();
            return Boolean.valueOf(tj5.c());
        }
    }

    /* compiled from: DirectShareViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    public tj5(ShareInnerViewModel shareInnerViewModel) {
        Intrinsics.checkNotNullParameter(shareInnerViewModel, "mainModel");
        this.f10369a = shareInnerViewModel;
        this.d = shareInnerViewModel.getContext();
    }

    public static boolean c() {
        boolean z;
        boolean z2;
        int i = OplusBuild.VERSION.SDK_VERSION;
        int i2 = OplusBuild.VERSION.SDK_SUB_VERSION;
        boolean z3 = true;
        if (i >= 37) {
            z = true;
        } else {
            z = false;
        }
        if (i2 >= 21) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || !z2) {
            z3 = false;
        }
        StringBuilder sb = new StringBuilder("checkOsdkVersionSupport mainVersion ");
        sb.append(i);
        sb.append(", mainVersionMeet ");
        sb.append(z);
        sb.append(", subVersion ");
        sb.append(i2);
        sb.append(", subVersionMeet ");
        sb.append(z2);
        sb.append(", result ");
        al2.b(sb, z3, "DirectShareViewModel", 3);
        return z3;
    }

    public static ShortcutLoader d(Context context, AppPredictor appPredictor, UserHandle userHandle, IntentFilter intentFilter, sj5 sj5) {
        return new ShortcutLoader(context, appPredictor, userHandle, intentFilter, sj5);
    }

    public static final void f(UserHandle userHandle, tj5 tj5, Intent intent, ShortcutLoader.Result result) {
        rj5 rj5;
        Intrinsics.checkNotNullParameter(tj5, "this$0");
        if (result != null) {
            StringBuilder sb = new StringBuilder("getDirectShareData consumer result ");
            sb.append(result);
            sb.append(", size ");
            ij8.b(sb, result.appTargets.length, "DirectShareViewModel", 3);
            if (userHandle != null) {
                rj5 = new rj5(userHandle, result, intent);
            } else {
                rj5 = null;
            }
            if (rj5 != null) {
                tj5.g.postValue(rj5);
                return;
            }
            return;
        }
        kg8.b("DirectShareViewModel", 3, "getDirectShareData consumer result is null");
        tj5.g.postValue(new rj5(5));
    }

    public static DisplayResolveInfo[] g(kwi kwi) {
        List<ResolveInfo> b2 = kwi.b();
        DisplayResolveInfo[] displayResolveInfoArr = new DisplayResolveInfo[b2.size()];
        Intent c2 = kwi.c();
        if (c2 != null) {
            int i = 0;
            for (Object obj : b2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                displayResolveInfoArr[i] = DisplayResolveInfo.newDisplayResolveInfo(c2, (ResolveInfo) obj, (CharSequence) null, (CharSequence) null, c2);
                i = i2;
            }
        }
        return displayResolveInfoArr;
    }

    public static void h(tj5 tj5) {
        tj5.getClass();
        boolean b2 = csd.b(37);
        MutableLiveData<rj5> mutableLiveData = tj5.g;
        if (!b2 || ((Boolean) tj5.b.getValue()).booleanValue()) {
            mutableLiveData.postValue(new rj5(null, null, null));
        } else if (!((Boolean) tj5.e.getValue()).booleanValue()) {
            mutableLiveData.postValue(new rj5(null, null, null));
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tj5.f10369a), tfj.f(Dispatchers.INSTANCE), null, new uj5(tj5, false, null), 2, null);
        }
    }

    public final boolean b() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(new PackageManager(this.d.getPackageManager()).getAppPredictionServicePackageName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.l("DirectShareViewModel", 3, "checkAppPredictionServiceAvailable error " + r0.getMessage(), null);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        w8k.a("checkAppPredictionServiceAvailable result: ", str, "DirectShareViewModel", 3);
        if (str != null) {
            return true;
        }
        return false;
    }

    public final void e(kwi kwi) {
        UserHandle userHandle;
        IntentFilter intentFilter;
        Object obj;
        Object obj2;
        Context context = this.d;
        boolean booleanValue = ((Boolean) this.f.getValue()).booleanValue();
        MutableLiveData<rj5> mutableLiveData = this.g;
        if (!booleanValue) {
            kg8.b("DirectShareViewModel", 3, "getDirectShareData not primary user, return");
            mutableLiveData.postValue(new rj5(5));
        } else if (a9n.a() == null) {
            kg8.b("DirectShareViewModel", 3, "getDirectShareData myUserId null, return");
            mutableLiveData.postValue(new rj5(5));
        } else {
            Integer a2 = a9n.a();
            AppPredictor appPredictor = null;
            if (a2 != null) {
                userHandle = UserHandle.getUserHandleForUid(a2.intValue());
            } else {
                userHandle = null;
            }
            Intent c2 = kwi.c();
            if (c2 != null) {
                intentFilter = f6b.a(c2);
            } else {
                intentFilter = null;
            }
            if (intentFilter == null) {
                kg8.b("DirectShareViewModel", 3, "getDirectShareData intentFilter null, return");
                mutableLiveData.postValue(new rj5(5));
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                boolean b2 = b();
                kg8.b("DirectShareViewModel", 3, "getDirectShareData isAppPredictionServiceAvailable " + b2);
                obj = Result.m99constructorimpl(new AppPredictorFactory(context, Objects.toString(c2.getCharSequenceExtra("android.intent.extra.TITLE"), null), intentFilter, b2).create(userHandle));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r10 = Result.m102exceptionOrNullimpl(obj);
            if (r10 != null) {
                kg8.l("DirectShareViewModel", 3, "getDirectShareData getAppPredictor error " + r10.getMessage(), null);
            }
            if (!Result.m105isFailureimpl(obj)) {
                appPredictor = obj;
            }
            try {
                d(context, appPredictor, userHandle, intentFilter, new Consumer(userHandle, this, c2) { // from class: com.oplus.aiunit.vision.sj5

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ UserHandle f9952a;
                    public final /* synthetic */ tj5 b;
                    public final /* synthetic */ Intent c;

                    {
                        this.f9952a = r1;
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(Object obj3) {
                        tj5.f(this.f9952a, this.b, this.c, (ShortcutLoader.Result) obj3);
                    }
                }).queryShortcuts(g(kwi));
                kg8.b("DirectShareViewModel", 3, "shortcutLoader.queryShortcuts(resolvedTargets) execute");
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r13 = Result.m102exceptionOrNullimpl(obj2);
            if (r13 != null) {
                kg8.l("DirectShareViewModel", 3, "create and queryShortcuts failed", r13);
                mutableLiveData.postValue(new rj5(5));
            }
        }
    }
}
