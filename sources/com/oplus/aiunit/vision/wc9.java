package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.toolkits.callback.SettingsCallback;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoPrivacyInterceptor.kt */
/* loaded from: classes8.dex */
public final class wc9 extends um1<Bundle> {
    public final Context e;

    public wc9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        boolean isPrivacyAvailable = AISettings.isPrivacyAvailable(this.e);
        StringBuilder a2 = ddo.a("<shouldIntercept> isPrivacyAvailable=", isPrivacyAvailable, " shouldIntercept=");
        boolean z = !isPrivacyAvailable;
        k3c.a(a2, z, "GroupPhotoPrivacyInterceptor", null);
        return z;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        return new a(this);
    }

    /* compiled from: GroupPhotoPrivacyInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class a implements y2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wc9 f11645a;

        /* compiled from: GroupPhotoPrivacyInterceptor.kt */
        /* renamed from: com.oplus.aiunit.vision.wc9$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0531a implements SettingsCallback {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ wc9 f11646a;
            public final /* synthetic */ a b;

            /* compiled from: GroupPhotoPrivacyInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.wc9$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0532a extends Lambda implements Function0<Unit> {
                final /* synthetic */ wc9 this$0;
                final /* synthetic */ a this$1;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0532a(wc9 wc9, a aVar) {
                    super(0);
                    this.this$0 = wc9;
                    this.this$1 = aVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    z2a z2a = this.this$0.b;
                    if (z2a != null) {
                        this.this$1.getClass();
                        z2a.a(-1);
                    }
                }
            }

            /* compiled from: GroupPhotoPrivacyInterceptor.kt */
            @SourceDebugExtension({"SMAP\nGroupPhotoPrivacyInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoPrivacyInterceptor.kt\ncom/oplus/gallery/business/aiunitdownload/groupphoto/GroupPhotoPrivacyInterceptor$createAlert$1$show$1$onSwitch$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,92:1\n29#2:93\n81#3:94\n17#4,6:95\n*S KotlinDebug\n*F\n+ 1 GroupPhotoPrivacyInterceptor.kt\ncom/oplus/gallery/business/aiunitdownload/groupphoto/GroupPhotoPrivacyInterceptor$createAlert$1$show$1$onSwitch$1\n*L\n65#1:93\n65#1:94\n68#1:95,6\n*E\n"})
            /* renamed from: com.oplus.aiunit.vision.wc9$a$a$b */
            /* loaded from: classes8.dex */
            public static final class b extends Lambda implements Function0<Unit> {
                final /* synthetic */ int $status;
                final /* synthetic */ wc9 this$0;
                final /* synthetic */ a this$1;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(int i, wc9 wc9, a aVar) {
                    super(0);
                    this.$status = i;
                    this.this$0 = wc9;
                    this.this$1 = aVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX DEBUG: Type inference failed for r0v11. Raw type applied. Possible types: com.oplus.aiunit.vision.a3a$a<D>, com.oplus.aiunit.vision.a3a$a */
                /* JADX WARN: Type inference failed for: r0v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
                /* JADX WARN: Type inference failed for: r0v14 */
                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    if (this.$status == 1) {
                        Context applicationContext = this.this$0.e.getApplicationContext();
                        Throwable th = null;
                        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                        yla yla = (yla) (galleryApplication != 0 ? galleryApplication.a(yla.class) : th);
                        if (yla != null) {
                            try {
                                yla.b8(this.this$0.e);
                                Unit unit = Unit.INSTANCE;
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } finally {
                                    AutoCloseableKt.closeFinally(yla, th2);
                                }
                            }
                        }
                        wc9 wc9 = this.this$0;
                        System.currentTimeMillis();
                        mh.c(wc9.e);
                        System.currentTimeMillis();
                        wc9 wc92 = this.this$0;
                        a3a.a aVar = wc92.f10877a;
                        if (aVar != null) {
                            aVar.a(wc92.b, wc92.d);
                            return;
                        }
                        return;
                    }
                    z2a z2a = this.this$0.b;
                    if (z2a != null) {
                        this.this$1.getClass();
                        z2a.a(-1);
                    }
                }
            }

            public C0531a(wc9 wc9, a aVar) {
                this.f11646a = wc9;
                this.b = aVar;
            }

            @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
            public final void onError(int i) {
                kg8.o("GroupPhotoPrivacyInterceptor", "[onError] code:" + i, null);
                fw4.b(y41.f12395a, new C0532a(this.f11646a, this.b));
            }

            @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
            public final void onSwitch(int i) {
                kg8.A("GroupPhotoPrivacyInterceptor", "[onSwitch] status:" + i);
                fw4.b(y41.f12395a, new b(i, this.f11646a, this.b));
            }

            @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
            public final void onUI(int i) {
                kg8.A("GroupPhotoPrivacyInterceptor", "[onUI] status:" + i);
            }
        }

        public a(wc9 wc9) {
            this.f11645a = wc9;
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void show() {
            kg8.e("GroupPhotoPrivacyInterceptor", "<createAlert> start checkUpdate AI-SDK!", null);
            wc9 wc9 = this.f11645a;
            AISettings.checkUpdate$default(wc9.e, true, new C0531a(wc9, this), null, 8, null);
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final int type() {
            return -1;
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void dismiss() {
        }
    }
}
