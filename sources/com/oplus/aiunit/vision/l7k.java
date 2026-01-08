package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.collection.ArraySetKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ShareHelper.kt */
@SourceDebugExtension({"SMAP\nShareHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareHelper.kt\ncom/oplus/gallery/business_lib/helper/ShareHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,472:1\n1#2:473\n*E\n"})
/* loaded from: classes8.dex */
public final class l7k {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f6653a = LazyKt.lazy(b.INSTANCE);

    /* compiled from: ShareHelper.kt */
    @SourceDebugExtension({"SMAP\nShareHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareHelper.kt\ncom/oplus/gallery/business_lib/helper/ShareHelper$PathsToUrisConvert\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,472:1\n1603#2,9:473\n1855#2:482\n1856#2:484\n1612#2:485\n1#3:483\n*S KotlinDebug\n*F\n+ 1 ShareHelper.kt\ncom/oplus/gallery/business_lib/helper/ShareHelper$PathsToUrisConvert\n*L\n456#1:473,9\n456#1:482\n456#1:484\n456#1:485\n456#1:483\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements s7a<Collection<? extends fue>, Pair<? extends Collection<? extends Uri>, ? extends String>> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f6654a = new a();

        /* renamed from: a */
        public final Pair<Collection<Uri>, String> convert(Collection<fue> collection) {
            ArrayList arrayList;
            String str = "*/*";
            String str2 = null;
            if (collection != null) {
                arrayList = new ArrayList();
                String str3 = null;
                for (fue fue : collection) {
                    Lazy lazy = l7k.f6653a;
                    Uri b = l7k.b(fue);
                    if (b != null) {
                        String a2 = l7k.a(fue);
                        if (str3 == null) {
                            str3 = a2;
                        } else if (!Intrinsics.areEqual(str3, a2)) {
                            str3 = str;
                        }
                    } else {
                        b = null;
                    }
                    if (b != null) {
                        arrayList.add(b);
                    }
                }
                str2 = str3;
            } else {
                arrayList = null;
            }
            if (str2 != null) {
                str = str2;
            }
            return TuplesKt.to(arrayList, str);
        }
    }

    /* compiled from: ShareHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.e("is_product_light", false, 6) ? 500 : 1000);
        }
    }

    /* compiled from: ShareHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.ShareHelper$showShareDialog$2", f = "ShareHelper.kt", i = {0, 1}, l = {175, 182}, m = "invokeSuspend", n = {Constants.MessagerConstants.INTENT_KEY, Constants.MessagerConstants.INTENT_KEY}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nShareHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareHelper.kt\ncom/oplus/gallery/business_lib/helper/ShareHelper$showShareDialog$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,472:1\n1#2:473\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseActivity $activity;
        final /* synthetic */ Set<fue> $paths;
        final /* synthetic */ Function1<Integer, Unit> $updateShowCallback;
        Object L$0;
        int label;

        /* compiled from: ShareHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.ShareHelper$showShareDialog$2$convert$1", f = "ShareHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Uri, ? extends String>>, Object> {
            final /* synthetic */ Set<fue> $paths;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Set<fue> set, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$paths = set;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$paths, continuation);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Uri, ? extends String>> continuation) {
                return invoke(coroutineScope, (Continuation<? super Pair<? extends Uri, String>>) continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Uri uri;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    fue fue = (fue) CollectionsKt.first(this.$paths);
                    if (fue != null) {
                        Lazy lazy = l7k.f6653a;
                        uri = l7k.b(fue);
                    } else {
                        uri = null;
                    }
                    return TuplesKt.to(uri, l7k.a(fue));
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Uri, String>> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: ShareHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.ShareHelper$showShareDialog$2$convert$2", f = "ShareHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Collection<? extends Uri>, ? extends String>>, Object> {
            final /* synthetic */ Set<fue> $paths;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Set<fue> set, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$paths = set;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$paths, continuation);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Collection<? extends Uri>, ? extends String>> continuation) {
                return invoke(coroutineScope, (Continuation<? super Pair<? extends Collection<? extends Uri>, String>>) continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return a.f6654a.convert(this.$paths);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Collection<? extends Uri>, String>> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Set<fue> set, BaseActivity baseActivity, Function1<? super Integer, Unit> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$paths = set;
            this.$activity = baseActivity;
            this.$updateShowCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$paths, this.$activity, this.$updateShowCallback, continuation);
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(10:2|(1:(1:(6:6|24|(1:26)|27|(1:31)|32)(2:7|8))(2:9|16))(2:10|(2:12|(1:14)(2:15|16))(2:18|(2:20|(1:22)(6:23|24|(0)|27|(2:29|31)|32))(8:33|34|43|35|38|(1:40)|41|42)))|17|34|43|35|38|(0)|41|42) */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ec, code lost:
            r10 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ed, code lost:
            com.oplus.aiunit.vision.kg8.o("ShareHelper", "showSysShareDialog, handleMsg oShare:", r10);
            com.oplus.aiunit.vision.kim.g(com.oplus.gallery.basebiz.R$string.base_oshare_state_transit_failed);
         */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x00a6  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x00fc  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
            // Method dump skipped, instructions count: 262
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l7k.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ShareHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ lsj<fue> $selectionData;
        final /* synthetic */ Function1<Integer, Unit> $updateShowCallback;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(lsj<fue> lsj, Function1<? super Integer, Unit> function1) {
            super(1);
            this.$selectionData = lsj;
            this.$updateShowCallback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            uue uue = uue.c;
            int i2 = this.$selectionData.f6904a;
            synchronized (uue) {
                lsj lsj = (lsj) uue.b.remove(Integer.valueOf(i2));
                if (lsj != null) {
                    lsj.a();
                }
            }
            Function1<Integer, Unit> function1 = this.$updateShowCallback;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }
    }

    public static final String a(fue fue) {
        if (z1n.i(fue)) {
            return VideoUtils.IMAGE_UNSPECIFIED;
        }
        if (z1n.j(fue)) {
            return VideoUtils.VIDEO_UNSPECIFIED;
        }
        return "*/*";
    }

    public static Uri b(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "<this>");
        if (z1n.i(fue)) {
            return wnc.k(1, fue.b, "external_primary");
        }
        if (z1n.j(fue)) {
            return wnc.k(3, fue.b, "external_primary");
        }
        return null;
    }

    public static int c() {
        return ((Number) f6653a.getValue()).intValue();
    }

    public static boolean d(int i, int i2) {
        kg8.e("ShareHelper", cfi.a("selectedCountOverLimit. count=", i, ", limit=", i2), null);
        if (i > i2) {
            return true;
        }
        return false;
    }

    public static boolean e(Bundle bundle, lsj lsj, int i) {
        int i2;
        int i3;
        if ((i & 1) != 0) {
            bundle = null;
        }
        if ((i & 4) != 0) {
            lsj = null;
        }
        if ((i & 8) != 0) {
            i2 = c();
        } else {
            i2 = 0;
        }
        if (lsj == null) {
            if (bundle != null) {
                lsj = uue.c.b(bundle.getInt("key_selection_data_id"));
            } else {
                lsj = null;
            }
        }
        if (lsj != null) {
            AtomicInteger atomicInteger = lsj.h;
            i3 = lsj.f(false);
        } else {
            i3 = 0;
        }
        if (!d(i3, i2)) {
            return false;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new q7k(null), 2, null);
        return true;
    }

    @JvmStatic
    public static final void f(BaseActivity baseActivity, Bundle bundle, fue fue, int i, fue fue2, Function1<? super Integer, Unit> function1, TrackCallerEntry trackCallerEntry) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(fue, "focusPath");
        Intrinsics.checkNotNullParameter(fue2, "selectionPath");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        lsj<fue> a2 = uue.c.a(-1);
        AtomicInteger atomicInteger = lsj.h;
        a2.l(fue2, true);
        bundle.putInt("key_selection_data_id", a2.f6904a);
        g(baseActivity, bundle, fue, i, ArraySetKt.arraySetOf(fue), new d(a2, function1), trackCallerEntry);
    }

    @JvmStatic
    public static final void g(BaseActivity baseActivity, Bundle bundle, fue fue, int i, Set<fue> set, Function1<? super Integer, Unit> function1, TrackCallerEntry trackCallerEntry) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(set, "paths");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        if (!bq4.e("feature_is_support_user_custom_gallery_share", false, 6)) {
            kim.g(R$string.base_feature_is_disabled_tip);
            return;
        }
        if (!((Boolean) ps7.k0.getValue()).booleanValue()) {
            b6k b6k = new b6k();
            Intrinsics.checkNotNullParameter(baseActivity, "activity");
            b6k.d = new WeakReference<>(baseActivity);
            if (fue != null) {
                bundle.putString("key-media-path", fue.toString());
                if (i != -1) {
                    bundle.putInt("key-focus", i);
                }
            }
            Unit unit = Unit.INSTANCE;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            b6k.e = bundle;
            Intent intent = new Intent();
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            b6k.f = intent;
            b6k.g = function1;
            b6k.f8198a = trackCallerEntry;
            jxc.f(18, b6k.a(), null, 12);
        } else if (!e(bundle, null, 14)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseActivity), null, null, new c(set, baseActivity, function1, null), 3, null);
        } else if (function1 != null) {
            function1.invoke(2);
            return;
        } else {
            return;
        }
        e01.c().b(CollectionsKt.toMutableList((Collection) set));
    }
}
