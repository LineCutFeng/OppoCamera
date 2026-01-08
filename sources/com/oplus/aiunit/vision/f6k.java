package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import com.oplus.gallery.framework.abilities.ocloudsync.StatusType;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.ShareToCloudAlbumActivity;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ShareAlbumHelper.kt */
@SourceDebugExtension({"SMAP\nShareAlbumHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareAlbumHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/utils/ShareAlbumHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,348:1\n1855#2,2:349\n*S KotlinDebug\n*F\n+ 1 ShareAlbumHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/utils/ShareAlbumHelper\n*L\n165#1:349,2\n*E\n"})
/* loaded from: classes9.dex */
public final class f6k {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4012a;
    public static boolean b;
    public static final HashSet<Integer> c;
    public static boolean d;
    public static volatile boolean e;

    /* compiled from: ShareAlbumHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.utils.ShareAlbumHelper$checkStatus$1", f = "ShareAlbumHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String a2 = e01.g().a();
                if (a2 != null) {
                    hn3.f5143a.getClass();
                    hn3.a(a2);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ShareAlbumHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.utils.ShareAlbumHelper$updateEntranceShow$1", f = "ShareAlbumHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = f6k.f4012a;
                f6k.c(f6k.e);
                ys2 ys2 = ys2.f12691a;
                boolean z = f6k.e;
                ys2.getClass();
                fw4.g(Dispatchers.getIO(), new mt2(z), 1);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getPackageName());
        sb.append("_persist_pref");
        String sb2 = sb.toString();
        f4012a = sb2;
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        b = r8j.b(context2, sb2, "KEY_SHOW_TIP_ENABLEE", true);
        c = new HashSet<>();
        c(false);
        a();
    }

    public static void a() {
        if (au3.d().n()) {
            d = true;
            d(true);
        }
        if (au3.d().o(false)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(null), 2, null);
        }
        f();
    }

    public static boolean b(Activity activity) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (b && au3.d().o(true)) {
            au3 d2 = au3.d();
            d2.getClass();
            if (d2.e.a(StatusType.SHARED_ALBUM_OFFLINE) == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int taskId = activity.getTaskId();
                if (!c.contains(Integer.valueOf(taskId))) {
                    return true;
                }
                kg8.K("ShareAlbumHelper", "isTipShareAlbumOfflineShow activity:" + activity + ", taskId:" + taskId + " is showing", null);
                return false;
            }
        }
        return false;
    }

    public static void c(boolean z) {
        int i;
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        packageManager.setComponentEnabledSetting(new ComponentName(context2, ShareToCloudAlbumActivity.class), i, 1);
    }

    public static void d(boolean z) {
        if (b != z) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            r8j.h(context, f4012a, "KEY_SHOW_TIP_ENABLEE", z);
            b = z;
            au3.d().s();
        }
    }

    public static void e(Activity activity, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        kg8.e("ShareAlbumHelper", "showTipIfShareAlbumOffline", null);
        c.add(Integer.valueOf(activity.getTaskId()));
        er4.a aVar = new er4.a(activity);
        int i = R$string.cloudsync_tip_detail_share_album_disable;
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setMessage(i);
        cOUIAlertDialogBuilder.setPositiveButton(com.oplus.gallery.basebiz.R$string.common_ok, (DialogInterface.OnClickListener) new d6k(0));
        aVar.c = new DialogInterface.OnDismissListener(activity, onDismissListener) { // from class: com.oplus.aiunit.vision.e6k

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Activity f3567a;
            public final /* synthetic */ DialogInterface.OnDismissListener b;

            {
                this.f3567a = r1;
                this.b = r2;
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                Activity activity2 = this.f3567a;
                Intrinsics.checkNotNullParameter(activity2, "$activity");
                f6k.c.remove(Integer.valueOf(activity2.getTaskId()));
                DialogInterface.OnDismissListener onDismissListener2 = this.b;
                if (onDismissListener2 != null) {
                    onDismissListener2.onDismiss(dialogInterface);
                }
            }
        };
        aVar.i(R$string.cloudsync_tip_title_share_album_disable);
        aVar.e(false);
        aVar.a().k();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0032, code lost:
        if (com.oplus.aiunit.vision.f6k.b != false) goto L_0x0036;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void f() {
        /*
            com.oplus.aiunit.vision.au3 r0 = com.oplus.aiunit.vision.au3.d()
            r1 = 1
            boolean r0 = r0.o(r1)
            r2 = 0
            if (r0 == 0) goto L_0x0035
            boolean r3 = com.oplus.aiunit.vision.f6k.d
            if (r3 == 0) goto L_0x0035
            com.oplus.aiunit.vision.au3 r3 = com.oplus.aiunit.vision.au3.d()
            boolean r3 = r3.n()
            if (r3 != 0) goto L_0x0036
            com.oplus.aiunit.vision.au3 r3 = com.oplus.aiunit.vision.au3.d()
            r3.getClass()
            com.oplus.gallery.framework.abilities.ocloudsync.StatusType r4 = com.oplus.gallery.framework.abilities.ocloudsync.StatusType.SHARED_ALBUM_OFFLINE
            com.oplus.aiunit.vision.ut3 r3 = r3.e
            int r3 = r3.a(r4)
            if (r3 != r1) goto L_0x002d
            r3 = r1
            goto L_0x002e
        L_0x002d:
            r3 = r2
        L_0x002e:
            if (r3 == 0) goto L_0x0035
            boolean r3 = com.oplus.aiunit.vision.f6k.b
            if (r3 == 0) goto L_0x0035
            goto L_0x0036
        L_0x0035:
            r1 = r2
        L_0x0036:
            boolean r2 = com.oplus.aiunit.vision.f6k.e
            r3 = 0
            if (r1 == r2) goto L_0x004e
            com.oplus.aiunit.vision.f6k.e = r1
            com.oplus.aiunit.vision.y41 r4 = com.oplus.aiunit.vision.y41.f12395a
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()
            r6 = 0
            com.oplus.aiunit.vision.f6k$b r7 = new com.oplus.aiunit.vision.f6k$b
            r7.<init>(r3)
            r8 = 2
            r9 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
        L_0x004e:
            java.lang.String r2 = "refreshEntranceShowStatus, enable:"
            java.lang.String r4 = ", tipType:"
            java.lang.StringBuilder r0 = com.oplus.aiunit.vision.ddo.a(r2, r0, r4)
            boolean r2 = com.oplus.aiunit.vision.f6k.b
            r0.append(r2)
            java.lang.String r2 = ", show:"
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ShareAlbumHelper"
            com.oplus.aiunit.vision.kg8.e(r1, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f6k.f():void");
    }
}
