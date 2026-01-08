package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.vnb;
import com.oplus.gallery.basebiz.R$array;
import com.oplus.gallery.basebiz.R$string;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: AlbumPasswordSettingsUtil.kt */
@SourceDebugExtension({"SMAP\nAlbumPasswordSettingsUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumPasswordSettingsUtil.kt\ncom/oplus/gallery/basebiz/util/AlbumPasswordSettingsUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,336:1\n1#2:337\n*E\n"})
/* loaded from: classes8.dex */
public final class kh0 {
    public static volatile Boolean b;
    public static volatile long c;
    public static volatile Job e;

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f6308a = Uri.parse("content://oplus.provider.settings.PrivacyStateProvider");
    public static final Object d = new Object();

    /* compiled from: AlbumPasswordSettingsUtil.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasPassword;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$hasPassword = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dealWithSetEncryptOrDecrypt hasPwd =" + this.$hasPassword;
        }
    }

    /* compiled from: AlbumPasswordSettingsUtil.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hasSettingsPassword: using cache";
        }
    }

    /* compiled from: AlbumPasswordSettingsUtil.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hasSettingsPassword: query job is active";
        }
    }

    /* compiled from: AlbumPasswordSettingsUtil.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hasSettingsPassword: launch query";
        }
    }

    /* compiled from: AlbumPasswordSettingsUtil.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.util.AlbumPasswordSettingsUtil$hasSettingsPassword$2$3", f = "AlbumPasswordSettingsUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* compiled from: AlbumPasswordSettingsUtil.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$this_apply = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "hasSettingsPassword: query result = " + this.$this_apply;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$context, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:30:0x0070  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r10.label
                if (r0 != 0) goto L_0x00c4
                kotlin.ResultKt.throwOnFailure(r11)
                android.net.Uri r11 = com.oplus.aiunit.vision.kh0.f6308a
                android.content.Context r10 = r10.$context
                long r0 = java.lang.System.currentTimeMillis()
                r11 = 0
                r2 = 0
                kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x005e
                if (r10 == 0) goto L_0x0058
                android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: all -> 0x005e
                android.net.Uri r10 = com.oplus.aiunit.vision.kh0.f6308a     // Catch: all -> 0x005e
                java.lang.String r3 = "state_result"
                android.net.Uri r5 = android.net.Uri.withAppendedPath(r10, r3)     // Catch: all -> 0x005e
                if (r4 == 0) goto L_0x0030
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                android.database.Cursor r10 = r4.query(r5, r6, r7, r8, r9)     // Catch: all -> 0x005e
                goto L_0x0031
            L_0x0030:
                r10 = r11
            L_0x0031:
                if (r10 == 0) goto L_0x0058
                java.io.Closeable r10 = (java.io.Closeable) r10     // Catch: all -> 0x005e
                r3 = r10
                android.database.Cursor r3 = (android.database.Cursor) r3     // Catch: all -> 0x0051
                boolean r4 = r3.moveToNext()     // Catch: all -> 0x0051
                if (r4 == 0) goto L_0x003f
                goto L_0x0040
            L_0x003f:
                r3 = r11
            L_0x0040:
                if (r3 == 0) goto L_0x004c
                int r3 = r3.getInt(r2)     // Catch: all -> 0x0051
                if (r3 <= 0) goto L_0x0049
                r2 = 1
            L_0x0049:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0051
                goto L_0x004d
            L_0x004c:
                r3 = r11
            L_0x004d:
                kotlin.io.CloseableKt.closeFinally(r10, r11)     // Catch: all -> 0x005e
                goto L_0x0059
            L_0x0051:
                r3 = move-exception
                throw r3     // Catch: all -> 0x0053
            L_0x0053:
                r4 = move-exception
                kotlin.io.CloseableKt.closeFinally(r10, r3)     // Catch: all -> 0x005e
                throw r4     // Catch: all -> 0x005e
            L_0x0058:
                r3 = r11
            L_0x0059:
                java.lang.Object r10 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x005e
                goto L_0x0069
            L_0x005e:
                r10 = move-exception
                kotlin.Result$Companion r3 = kotlin.Result.Companion
                java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
                java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)
            L_0x0069:
                java.lang.Throwable r10 = kotlin.Result.m102exceptionOrNullimpl(r10)
                r3 = 3
                if (r10 == 0) goto L_0x007b
                java.lang.String r4 = "AlbumPasswordSettingsUtil"
                com.oplus.aiunit.vision.rh0 r5 = new com.oplus.aiunit.vision.rh0
                r5.<init>(r10)
                r10 = 4
                com.oplus.aiunit.vision.kg8.s(r4, r3, r11, r5, r10)
            L_0x007b:
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                java.lang.String r4 = "queryHasSettingsPassword: cost = "
                r10.<init>(r4)
                long r4 = java.lang.System.currentTimeMillis()
                long r4 = r4 - r0
                r10.append(r4)
                java.lang.String r0 = "ms"
                r10.append(r0)
                java.lang.String r10 = r10.toString()
                java.lang.String r0 = "AlbumPasswordSettingsUtil"
                com.oplus.aiunit.vision.kg8.b(r0, r3, r10)
                java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                boolean r0 = r10.booleanValue()
                java.lang.String r1 = "AlbumPasswordSettingsUtil"
                com.oplus.aiunit.vision.kh0$e$a r2 = new com.oplus.aiunit.vision.kh0$e$a
                r2.<init>(r0)
                com.oplus.aiunit.vision.kg8.c(r1, r3, r2)
                com.oplus.aiunit.vision.kh0.b = r10
                android.net.Uri r10 = com.oplus.aiunit.vision.kh0.f6308a
                long r0 = android.os.SystemClock.elapsedRealtime()
                com.oplus.aiunit.vision.kh0.c = r0
                java.lang.Object r10 = com.oplus.aiunit.vision.kh0.d
                monitor-enter(r10)
                com.oplus.aiunit.vision.kh0.e = r11     // Catch: all -> 0x00c1
                r10.notifyAll()     // Catch: all -> 0x00c1
                monitor-exit(r10)
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            L_0x00c1:
                r11 = move-exception
                monitor-exit(r10)
                throw r11
            L_0x00c4:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kh0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlbumPasswordSettingsUtil.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hasSettingsPassword: wait interrupted";
        }
    }

    /* compiled from: AlbumPasswordSettingsUtil.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j) {
            super(0);
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lh0.a(System.currentTimeMillis(), this.$time, new StringBuilder("hasSettingsPassword: cost = "), "ms");
        }
    }

    /* compiled from: AlbumPasswordSettingsUtil.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "makeDecryptIntent";
        }
    }

    /* compiled from: AlbumPasswordSettingsUtil.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasSettingsPassword;
        final /* synthetic */ boolean $isVerifySwitchOpen;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z, boolean z2) {
            super(0);
            this.$hasSettingsPassword = z;
            this.$isVerifySwitchOpen = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "needVerifyPrivacyPassword, hasSettingsPassword = " + this.$hasSettingsPassword + ", isVerifySwitchOpen = " + this.$isVerifySwitchOpen;
        }
    }

    @JvmStatic
    public static final void a(Context context, boolean z) {
        Object obj;
        kg8.c("AlbumPasswordSettingsUtil", 3, new a(z));
        if (!z) {
            ih0 ih0 = new ih0(context, 0);
            if (context != null) {
                vnb.a aVar = new vnb.a(context);
                aVar.f8573a.setItems(R$array.filter_password_type, (DialogInterface.OnClickListener) ih0);
                aVar.l(R$string.common_cancel, null);
                aVar.i(R$string.oplus_choose_password_type_title_new);
                aVar.e(false);
                aVar.h(new jh0());
                ((vnb) aVar.a()).k();
            }
        } else if (context != null) {
            kg8.c("AlbumPasswordSettingsUtil", 3, nh0.INSTANCE);
            Intent intent = new Intent("oplus.intent.action.settings.PRIVACY_PWD_SETTINGS");
            intent.setPackage("com.android.settings");
            intent.putExtra("extra_event_code", 20);
            try {
                Result.Companion companion = Result.Companion;
                context.startActivity(intent);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.q("AlbumPasswordSettingsUtil", r3, oh0.INSTANCE);
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(11:34|13|(2:15|(8:17|19|(1:21)(1:22)|23|36|24|26|27))|18|19|(0)(0)|23|36|24|26|27) */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006b, code lost:
        com.oplus.aiunit.vision.kg8.s("AlbumPasswordSettingsUtil", 3, null, com.oplus.aiunit.vision.kh0.f.INSTANCE, 4);
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0040 A[Catch: all -> 0x0089, TryCatch #0 {, blocks: (B:13:0x0030, B:15:0x0034, B:21:0x0040, B:22:0x0048, B:24:0x0067, B:25:0x006b, B:26:0x0073), top: B:34:0x0030, inners: #1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0048 A[Catch: all -> 0x0089, TRY_LEAVE, TryCatch #0 {, blocks: (B:13:0x0030, B:15:0x0034, B:21:0x0040, B:22:0x0048, B:24:0x0067, B:25:0x006b, B:26:0x0073), top: B:34:0x0030, inners: #1 }] */
    @kotlin.jvm.JvmStatic
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean b(android.content.Context r14) {
        /*
            java.lang.String r0 = "feature_is_support_recycle_album_passwd"
            r1 = 0
            r2 = 6
            boolean r0 = com.oplus.aiunit.vision.bq4.e(r0, r1, r2)
            if (r0 != 0) goto L_0x000b
            return r1
        L_0x000b:
            java.lang.Boolean r0 = com.oplus.aiunit.vision.kh0.b
            r2 = 3
            if (r0 == 0) goto L_0x0029
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r5 = com.oplus.aiunit.vision.kh0.c
            long r3 = r3 - r5
            r5 = 5000(0x1388, double:2.4703E-320)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x0029
            java.lang.String r14 = "AlbumPasswordSettingsUtil"
            com.oplus.aiunit.vision.kh0$b r1 = com.oplus.aiunit.vision.kh0.b.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r14, r2, r1)
            boolean r14 = r0.booleanValue()
            return r14
        L_0x0029:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Object r0 = com.oplus.aiunit.vision.kh0.d
            monitor-enter(r0)
            kotlinx.coroutines.Job r5 = com.oplus.aiunit.vision.kh0.e     // Catch: all -> 0x0089
            if (r5 == 0) goto L_0x003c
            boolean r5 = r5.isActive()     // Catch: all -> 0x0089
            r6 = 1
            if (r5 != r6) goto L_0x003c
            goto L_0x003d
        L_0x003c:
            r6 = r1
        L_0x003d:
            r5 = 0
            if (r6 == 0) goto L_0x0048
            java.lang.String r14 = "AlbumPasswordSettingsUtil"
            com.oplus.aiunit.vision.kh0$c r6 = com.oplus.aiunit.vision.kh0.c.INSTANCE     // Catch: all -> 0x0089
            com.oplus.aiunit.vision.kg8.c(r14, r2, r6)     // Catch: all -> 0x0089
            goto L_0x0065
        L_0x0048:
            java.lang.String r6 = "AlbumPasswordSettingsUtil"
            com.oplus.aiunit.vision.kh0$d r7 = com.oplus.aiunit.vision.kh0.d.INSTANCE     // Catch: all -> 0x0089
            com.oplus.aiunit.vision.kg8.c(r6, r2, r7)     // Catch: all -> 0x0089
            com.oplus.aiunit.vision.y41 r8 = com.oplus.aiunit.vision.y41.f12395a     // Catch: all -> 0x0089
            kotlinx.coroutines.Dispatchers r6 = kotlinx.coroutines.Dispatchers.INSTANCE     // Catch: all -> 0x0089
            kotlinx.coroutines.CoroutineDispatcher r9 = com.oplus.aiunit.vision.tfj.b(r6)     // Catch: all -> 0x0089
            r10 = 0
            com.oplus.aiunit.vision.kh0$e r11 = new com.oplus.aiunit.vision.kh0$e     // Catch: all -> 0x0089
            r11.<init>(r14, r5)     // Catch: all -> 0x0089
            r12 = 2
            r13 = 0
            kotlinx.coroutines.Job r14 = kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)     // Catch: all -> 0x0089
            com.oplus.aiunit.vision.kh0.e = r14     // Catch: all -> 0x0089
        L_0x0065:
            r6 = 500(0x1f4, double:2.47E-321)
            r0.wait(r6)     // Catch: InterruptedException -> 0x006b, all -> 0x0089
            goto L_0x0073
        L_0x006b:
            java.lang.String r14 = "AlbumPasswordSettingsUtil"
            com.oplus.aiunit.vision.kh0$f r6 = com.oplus.aiunit.vision.kh0.f.INSTANCE     // Catch: all -> 0x0089
            r7 = 4
            com.oplus.aiunit.vision.kg8.s(r14, r2, r5, r6, r7)     // Catch: all -> 0x0089
        L_0x0073:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0089
            monitor-exit(r0)
            java.lang.String r14 = "AlbumPasswordSettingsUtil"
            com.oplus.aiunit.vision.kh0$g r0 = new com.oplus.aiunit.vision.kh0$g
            r0.<init>(r3)
            com.oplus.aiunit.vision.kg8.c(r14, r2, r0)
            java.lang.Boolean r14 = com.oplus.aiunit.vision.kh0.b
            if (r14 == 0) goto L_0x0088
            boolean r1 = r14.booleanValue()
        L_0x0088:
            return r1
        L_0x0089:
            r14 = move-exception
            monitor-exit(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kh0.b(android.content.Context):boolean");
    }

    @JvmStatic
    public static final Intent c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.c("AlbumPasswordSettingsUtil", 3, h.INSTANCE);
        Intent intent = new Intent("oplus.intent.action.settings.PRIVACY_PWD_CONFIRM");
        intent.putExtra("confirm_password_type", 3);
        intent.putExtra("calling_app_pkg", context.getPackageName());
        intent.setPackage("com.android.settings");
        return intent;
    }

    @JvmStatic
    @WorkerThread
    public static final boolean d(Context context) {
        boolean z;
        ContentResolver contentResolver;
        boolean b2 = b(context);
        if (context == null || (contentResolver = context.getContentResolver()) == null) {
            kg8.H("AlbumPasswordSettingsUtil", 3, mh0.INSTANCE);
        } else if (Settings.Secure.getInt(contentResolver, "photos_recently_deleted_privacy_verify", 0) == 1) {
            z = true;
            kg8.c("AlbumPasswordSettingsUtil", 3, new i(b2, z));
            if (b2 || !z) {
                return false;
            }
            return true;
        }
        z = false;
        kg8.c("AlbumPasswordSettingsUtil", 3, new i(b2, z));
        if (b2) {
        }
        return false;
    }
}
