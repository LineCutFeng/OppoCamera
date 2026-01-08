package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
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

/* compiled from: CameraConfigInitializer.kt */
/* loaded from: classes9.dex */
public final class qx2 {
    public static final a g = new a();
    public static volatile qx2 h;

    /* renamed from: a  reason: collision with root package name */
    public final Context f9201a;
    public final m7a b;
    public boolean c;
    public final CountDownLatch d = new CountDownLatch(1);
    public final String[] e = {"com.oplus.aps.jpeg.thumbnail.support"};
    public final String[] f = {"com.oplus.camera.capture.hdr.support", "com.oplus.camera.support.custom.hasselblad.watermark", "com.oplus.camera.support.custom.lonely.planet.watermark", "com.oplus.watermark.is.new.project.behavior", "com.oplus.feature.custom.makeup.watermark.support", "com.oplus.camera.support.custom.color.watermark", "com.oplus.camera.feature.capture_defer.support", "com.oplus.use.hasselblad.style.support", "com.oplus.camera.photo.preview.rotate.support", "com.oplus.feature.video.hlg10.support", "com.oplus.feature.video.dv.support", "com.oplus.feature.video.8k.support", "com.oplus.camera.hasselblad.super.definition.support"};

    /* compiled from: CameraConfigInitializer.kt */
    @SourceDebugExtension({"SMAP\nCameraConfigInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraConfigInitializer.kt\ncom/oplus/gallery/framework/abilities/config/initial/CameraConfigInitializer$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,365:1\n1#2:366\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {
        public final qx2 a(Context context, m7a m7a) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(m7a, "configAbility");
            qx2 qx2 = qx2.h;
            if (qx2 == null) {
                synchronized (this) {
                    qx2 = qx2.h;
                    if (qx2 == null) {
                        qx2 = new qx2(context, m7a);
                        qx2.h = qx2;
                    }
                }
            }
            return qx2;
        }
    }

    /* compiled from: CameraConfigInitializer.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.config.initial.CameraConfigInitializer$checkInitialize$1", f = "CameraConfigInitializer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ qx2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qx2 qx2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = qx2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        /* JADX INFO: finally extract failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    long j = 0;
                    Long n7 = this.this$0.b.n7(0, "camera_config_expiry");
                    if (n7 != null) {
                        j = n7.longValue();
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis >= j) {
                        qx2 qx2 = this.this$0;
                        Map a2 = qx2.a(qx2, "odm/etc/camera/config/oplus_camera_aps_config", qx2.e);
                        qx2 qx22 = this.this$0;
                        Map a3 = qx2.a(qx22, "odm/etc/camera/config/oplus_camera_config", qx22.f);
                        this.this$0.b.w2("is_camera_jpeg_exif_thumbnail_supported", Intrinsics.areEqual(a2.get("com.oplus.aps.jpeg.thumbnail.support"), "1"));
                        this.this$0.b.w2("is_camera_proxdr_supported", Intrinsics.areEqual(a3.get("com.oplus.camera.capture.hdr.support"), "1"));
                        this.this$0.b.w2("is_hassel_watermark_supported", Intrinsics.areEqual(a3.get("com.oplus.camera.support.custom.hasselblad.watermark"), "1"));
                        this.this$0.b.w2("is_support_hassel_device", Intrinsics.areEqual(a3.get("com.oplus.use.hasselblad.style.support"), "1"));
                        this.this$0.b.w2("is_lonely_planet_watermark_supported", Intrinsics.areEqual(a3.get("com.oplus.camera.support.custom.lonely.planet.watermark"), "1"));
                        this.this$0.b.w2("is_camera_config_watermark_new", Intrinsics.areEqual(a3.get("com.oplus.watermark.is.new.project.behavior"), "1"));
                        this.this$0.b.w2("IS_STREET_WATERMARK_SUPPORTED", Intrinsics.areEqual(a3.get("com.oplus.feature.custom.makeup.watermark.support"), "1"));
                        this.this$0.b.w2("is_color_watermark_supported", Intrinsics.areEqual(a3.get("com.oplus.camera.support.custom.color.watermark"), "1"));
                        this.this$0.b.w2("is_quick_photo_public_supported", Intrinsics.areEqual(a3.get("com.oplus.camera.feature.capture_defer.support"), "1"));
                        m7a m7a = this.this$0.b;
                        if (!a3.keySet().contains("com.oplus.camera.photo.preview.rotate.support") || !Intrinsics.areEqual(a3.get("com.oplus.camera.photo.preview.rotate.support"), "0")) {
                            z = false;
                        } else {
                            z = true;
                        }
                        m7a.w2("is_camera_review_rotate_supported", z);
                        this.this$0.b.p6(currentTimeMillis + 259200000, "camera_config_expiry");
                        this.this$0.b.w2("is_camera_support_dolby", Intrinsics.areEqual(a3.get("com.oplus.feature.video.dv.support"), "1"));
                        this.this$0.b.w2("is_camera_support_hlg", Intrinsics.areEqual(a3.get("com.oplus.feature.video.hlg10.support"), "1"));
                        this.this$0.b.w2("is_camera_support_8k", Intrinsics.areEqual(a3.get("com.oplus.feature.video.8k.support"), "1"));
                        this.this$0.b.w2("is_camera_support_hasseblad_super_definition", Intrinsics.areEqual(a3.get("com.oplus.camera.hasselblad.super.definition.support"), "1"));
                    }
                    qx2 qx23 = this.this$0;
                    qx23.c = true;
                    qx23.d.countDown();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    qx2 qx24 = this.this$0;
                    qx24.c = true;
                    qx24.d.countDown();
                    throw th;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public qx2(Context context, m7a m7a) {
        this.f9201a = context;
        this.b = m7a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.Map a(com.oplus.aiunit.vision.qx2 r7, java.lang.String r8, java.lang.String[] r9) {
        /*
            r7.getClass()
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0015
            android.content.Context r7 = r7.f9201a     // Catch: all -> 0x0015
            java.lang.String r7 = com.oplus.aiunit.vision.ox2.a(r7, r8)     // Catch: all -> 0x0015
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0013
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x0013
            goto L_0x0022
        L_0x0013:
            r1 = move-exception
            goto L_0x0018
        L_0x0015:
            r7 = move-exception
            r1 = r7
            r7 = r0
        L_0x0018:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x0022:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            java.lang.String r2 = "readConfigFile error: "
            java.lang.String r3 = "CameraConfigInitializer"
            if (r1 == 0) goto L_0x0040
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r2)
            java.lang.String r1 = r1.getMessage()
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            com.oplus.aiunit.vision.kg8.K(r3, r1, r0)
        L_0x0040:
            if (r7 != 0) goto L_0x006b
            java.io.File r1 = new java.io.File     // Catch: all -> 0x0052
            r1.<init>(r8)     // Catch: all -> 0x0052
            java.lang.String r7 = kotlin.io.FilesKt.b(r1)     // Catch: all -> 0x0052
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0052
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)     // Catch: all -> 0x0052
            goto L_0x005d
        L_0x0052:
            r8 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
        L_0x005d:
            java.lang.Throwable r8 = kotlin.Result.m102exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x006b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            com.oplus.aiunit.vision.n4c.b(r8, r1, r3, r0)
        L_0x006b:
            if (r7 == 0) goto L_0x00f6
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            int r1 = r7.length()
            r2 = 0
            if (r1 <= 0) goto L_0x007b
            r1 = 1
            goto L_0x007c
        L_0x007b:
            r1 = r2
        L_0x007c:
            if (r1 == 0) goto L_0x00e3
            r1 = 50
            java.lang.String r1 = r7.substring(r2, r1)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.String r4 = "file_version"
            boolean r1 = kotlin.text.StringsKt.e(r1, r4)
            if (r1 == 0) goto L_0x00a7
            org.json.JSONArray r1 = new org.json.JSONArray
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>(r7)
            java.lang.String r7 = "file_data"
            org.json.JSONArray r7 = r4.getJSONArray(r7)
            java.lang.String r7 = r7.toString()
            r1.<init>(r7)
            goto L_0x00ac
        L_0x00a7:
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>(r7)
        L_0x00ac:
            int r7 = r1.length()
        L_0x00b0:
            if (r2 >= r7) goto L_0x00e3
            int r4 = r8.size()
            int r5 = r9.length
            if (r4 != r5) goto L_0x00ba
            goto L_0x00e3
        L_0x00ba:
            java.lang.Object r4 = r1.get(r2)
            java.lang.String r5 = "null cannot be cast to non-null type org.json.JSONObject"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            java.lang.String r5 = "VendorTag"
            java.lang.String r5 = r4.getString(r5)
            boolean r6 = kotlin.collections.ArraysKt.contains(r9, r5)
            if (r6 == 0) goto L_0x00e0
            java.lang.String r6 = "Value"
            java.lang.String r4 = r4.getString(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r8.put(r5, r4)
        L_0x00e0:
            int r2 = r2 + 1
            goto L_0x00b0
        L_0x00e3:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "readConfigFile configMap: "
            r7.<init>(r9)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.oplus.aiunit.vision.kg8.o(r3, r7, r0)
            r0 = r8
        L_0x00f6:
            if (r0 != 0) goto L_0x00fc
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L_0x00fc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qx2.a(com.oplus.aiunit.vision.qx2, java.lang.String, java.lang.String[]):java.util.Map");
    }

    public final synchronized void b() {
        if (!this.c) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(this, null), 2, null);
            this.d.await();
        }
    }
}
