package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v8l;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudNetApi.kt */
@SourceDebugExtension({"SMAP\nCloudNetApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudNetApi.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/http/CloudNetApi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,82:1\n1#2:83\n29#3:84\n81#4:85\n*S KotlinDebug\n*F\n+ 1 CloudNetApi.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/http/CloudNetApi\n*L\n65#1:84\n65#1:85\n*E\n"})
/* loaded from: classes9.dex */
public final class hn3 {

    /* renamed from: a  reason: collision with root package name */
    public static final hn3 f5143a = new hn3();

    /* compiled from: CloudNetApi.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $registerId;
        final /* synthetic */ String $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(0);
            this.$registerId = str;
            this.$this_run = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v9, types: [android.content.Context] */
        /* JADX WARN: Type inference failed for: r2v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r2v6, types: [com.oplus.gallery.framework.abilities.download.IDownloadAbility, java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
                r10 = this;
                kotlin.Lazy<com.oplus.aiunit.vision.v8l> r0 = com.oplus.aiunit.vision.v8l.i
                com.oplus.aiunit.vision.v8l r0 = com.oplus.aiunit.vision.v8l.b.a()
                java.lang.String r6 = r0.e
                int r0 = r6.length()
                if (r0 != 0) goto L_0x0010
                r0 = 1
                goto L_0x0011
            L_0x0010:
                r0 = 0
            L_0x0011:
                r7 = 0
                java.lang.String r8 = "CloudNetApi"
                if (r0 == 0) goto L_0x001d
                java.lang.String r10 = "sendRegisterIdToCloudKit: no duid"
                com.oplus.aiunit.vision.kg8.e(r8, r10, r7)
                return
            L_0x001d:
                com.oplus.aiunit.vision.hn3 r0 = com.oplus.aiunit.vision.hn3.f5143a
                java.lang.String r4 = r10.$registerId
                java.lang.String r10 = r10.$this_run
                r0.getClass()
                com.oplus.gallery.business_lib.api.IAppDM r0 = com.oplus.aiunit.vision.e01.b()
                com.oplus.aiunit.vision.ppj r0 = r0.a()
                if (r0 == 0) goto L_0x0033
                java.lang.String r0 = "https://cloudkit-api-cn.heytapmobi.com"
                goto L_0x0034
            L_0x0033:
                r0 = r7
            L_0x0034:
                if (r0 != 0) goto L_0x0038
                goto L_0x00c0
            L_0x0038:
                android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
                if (r0 == 0) goto L_0x003d
                goto L_0x0043
            L_0x003d:
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r0 = r7
            L_0x0043:
                com.oplus.aiunit.vision.qwj r9 = new com.oplus.aiunit.vision.qwj
                com.oplus.aiunit.vision.ghd r3 = new com.oplus.aiunit.vision.ghd
                r3.<init>()
                r1 = r9
                r2 = r0
                r5 = r10
                r1.<init>(r2, r3, r4, r5, r6)
                java.util.Map<java.lang.String, java.lang.String> r1 = r9.c
                java.lang.String r2 = r1.toString()
                java.lang.String r3 = com.oplus.aiunit.vision.tr3.f10479a
                java.lang.String r4 = "key_last_push_init_params"
                java.lang.String r5 = ""
                java.lang.String r3 = com.oplus.aiunit.vision.r8j.g(r0, r3, r4, r5)
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 == 0) goto L_0x006d
                java.lang.String r10 = "sendRegisterIdToCloudKit params no change, skip"
                com.oplus.aiunit.vision.kg8.e(r8, r10, r7)
                goto L_0x00c0
            L_0x006d:
                android.content.Context r2 = r0.getApplicationContext()
                boolean r3 = r2 instanceof com.oplus.gallery.framework.app.GalleryApplication
                if (r3 == 0) goto L_0x0078
                com.oplus.gallery.framework.app.GalleryApplication r2 = (com.oplus.gallery.framework.app.GalleryApplication) r2
                goto L_0x0079
            L_0x0078:
                r2 = r7
            L_0x0079:
                if (r2 == 0) goto L_0x0082
                java.lang.Class<com.oplus.gallery.framework.abilities.download.IDownloadAbility> r3 = com.oplus.gallery.framework.abilities.download.IDownloadAbility.class
                java.lang.AutoCloseable r2 = r2.a(r3)
                goto L_0x0083
            L_0x0082:
                r2 = r7
            L_0x0083:
                com.oplus.gallery.framework.abilities.download.IDownloadAbility r2 = (com.oplus.gallery.framework.abilities.download.IDownloadAbility) r2
                if (r2 == 0) goto L_0x00c0
                java.lang.String r3 = "os_version"
                com.oplus.aiunit.vision.nxh.d(r3)     // Catch: all -> 0x00b9
                java.lang.String r3 = "app_version"
                com.oplus.aiunit.vision.nxh.d(r3)     // Catch: all -> 0x00b9
                java.lang.String r3 = "model"
                com.oplus.aiunit.vision.nxh.d(r3)     // Catch: all -> 0x00b9
                java.lang.String r3 = "device_brand"
                com.oplus.aiunit.vision.nxh.d(r3)     // Catch: all -> 0x00b9
                java.lang.String r3 = "language_and_regional_settings"
                com.oplus.aiunit.vision.nxh.d(r3)     // Catch: all -> 0x00b9
                java.lang.String r3 = "duid"
                com.oplus.aiunit.vision.nxh.d(r3)     // Catch: all -> 0x00b9
                if (r10 == 0) goto L_0x00ad
                java.lang.String r3 = "token"
                com.oplus.aiunit.vision.nxh.c(r3, r10)     // Catch: all -> 0x00b9
            L_0x00ad:
                com.oplus.aiunit.vision.in3 r10 = new com.oplus.aiunit.vision.in3     // Catch: all -> 0x00b9
                r10.<init>(r1)     // Catch: all -> 0x00b9
                r2.Y(r0, r10, r9)     // Catch: all -> 0x00b9
                kotlin.jdk7.AutoCloseableKt.closeFinally(r2, r7)
                goto L_0x00c0
            L_0x00b9:
                r10 = move-exception
                throw r10     // Catch: all -> 0x00bb
            L_0x00bb:
                r0 = move-exception
                kotlin.jdk7.AutoCloseableKt.closeFinally(r2, r10)
                throw r0
            L_0x00c0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hn3.a.invoke():void");
        }
    }

    public static void a(String str) {
        boolean z;
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "registerId");
        if (vid.d()) {
            au3.d().getClass();
            if (au3.m()) {
                String a2 = AccountManager.f14172a.c().a();
                if (a2.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    a2 = null;
                }
                if (a2 != null) {
                    Lazy<v8l> lazy = v8l.i;
                    v8l a3 = v8l.b.a();
                    a aVar = new a(str, a2);
                    synchronized (a3) {
                        Intrinsics.checkNotNullParameter(aVar, "listener");
                        a3.b.add(aVar);
                        if (a3.c) {
                            synchronized (a3) {
                                CollectionsKt.removeAll((List) a3.b, (Function1) w8l.INSTANCE);
                            }
                        }
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.e("CloudNetApi", "sendRegisterIdToCloudKit: no account, skip", null);
                    return;
                }
                return;
            }
        }
        kg8.e("CloudNetApi", "sendRegisterIdToCloudKit: network not allowed, skip", null);
    }
}
