package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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

/* compiled from: NetworkPermissionManager.kt */
@SourceDebugExtension({"SMAP\nNetworkPermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkPermissionManager.kt\ncom/oplus/gallery/basebiz/permission/NetworkPermissionManager\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,184:1\n32#2,2:185\n*S KotlinDebug\n*F\n+ 1 NetworkPermissionManager.kt\ncom/oplus/gallery/basebiz/permission/NetworkPermissionManager\n*L\n143#1:185,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vid {

    /* renamed from: a  reason: collision with root package name */
    public static final CopyOnWriteArrayList<tj8> f11277a = new CopyOnWriteArrayList<>();
    public static Boolean b;

    /* compiled from: NetworkPermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends dn9 {
        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
            vid.b = Boolean.valueOf(tcd.a("use_open_network", false));
            vid.a();
        }
    }

    /* compiled from: NetworkPermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class b implements NetworkMonitor.b {
        @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
        public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
            Intrinsics.checkNotNullParameter(connectType, "connectType");
            vid.a();
        }
    }

    /* compiled from: NetworkPermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z) {
            super(0);
            this.$this_apply = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isUseOpenNetwork, isUseOpenNetwork = " + this.$this_apply;
        }
    }

    /* compiled from: NetworkPermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isUseOpenNetwork;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$isUseOpenNetwork = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setIsUseOpenNetwork, isUseOpenNetwork = " + this.$isUseOpenNetwork;
        }
    }

    /* compiled from: NetworkPermissionManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.permission.NetworkPermissionManager$isUseOpenNetwork$4", f = "NetworkPermissionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isUseOpenNetwork;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$isUseOpenNetwork = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$isUseOpenNetwork, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                tcd.d(Boxing.boxBoolean(this.$isUseOpenNetwork), "use_open_network");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        a aVar = new a(new Handler(Looper.getMainLooper()));
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        tcd.c(context, "use_open_network", aVar);
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        tcd.c(context2, "authorize_request_server_update_and_download", aVar);
        NetworkMonitor.a(new b());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a() {
        int i;
        boolean z = NetworkMonitor.d;
        if (d()) {
            i = z | 2;
        } else {
            i = (z ? 1 : 0) & -3;
        }
        Iterator<tj8> it = f11277a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().a(i);
        }
    }

    public static boolean b(boolean z) {
        boolean z2;
        if (z) {
            NetworkMonitor.e();
        }
        boolean z3 = NetworkMonitor.d;
        if (d()) {
            z2 = z3 | true;
        } else {
            z2 = z3 & true;
        }
        if ((!z2 || !true) || (!z2 || !true)) {
            return false;
        }
        return true;
    }

    public static final boolean c() {
        return tcd.a("preference_allow_use_download_edit_zip_on_mobile", false);
    }

    public static final boolean d() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean a2 = tcd.a("use_open_network", false);
        b = Boolean.valueOf(a2);
        kg8.c("NetworkPermissionManager", 3, new c(a2));
        return a2;
    }

    public static void e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        h(true);
        ContentResolver contentResolver = context.getContentResolver();
        Handler handler = CTAHelper.f13463a;
        contentResolver.notifyChange(hh2.b(), null);
        hw8.d(context);
    }

    public static void f(Context context, dn9 dn9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dn9, "observer");
        tcd.c(context, "use_open_network", dn9);
    }

    public static final void g(boolean z) {
        tcd.d(Boolean.valueOf(z), "preference_allow_use_download_edit_zip_on_mobile");
    }

    public static final void h(boolean z) {
        kg8.c("NetworkPermissionManager", 3, new d(z));
        b = Boolean.valueOf(z);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new e(z, null), 2, null);
    }

    public static void i(Context context, dn9 dn9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dn9, "observer");
        String[] strArr = tcd.f10289a;
        et4.b(context, dn9);
    }
}
