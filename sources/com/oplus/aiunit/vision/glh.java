package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import com.oplus.aiunit.vision.pda;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PrePhotoPageTransitionAdapter.kt */
@SourceDebugExtension({"SMAP\nPrePhotoPageTransitionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrePhotoPageTransitionAdapter.kt\ncom/oplus/gallery/business_lib/transition/PrePhotoPageTransitionAdapter\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,446:1\n344#2,3:447\n*S KotlinDebug\n*F\n+ 1 PrePhotoPageTransitionAdapter.kt\ncom/oplus/gallery/business_lib/transition/PrePhotoPageTransitionAdapter\n*L\n377#1:447,3\n*E\n"})
/* loaded from: classes8.dex */
public final class glh extends at1 {
    public final Lazy k = LazyKt.lazy(b.INSTANCE);
    public boolean l;

    /* compiled from: PrePhotoPageTransitionAdapter.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4632a;

        static {
            int[] iArr = new int[PhotoPageTransitionManager.TransitionType.values().length];
            try {
                iArr[PhotoPageTransitionManager.TransitionType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPageTransitionManager.TransitionType.THUMBNAIL_TRANSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPageTransitionManager.TransitionType.PAGE_TRANSITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPageTransitionManager.TransitionType.AUTO_TRANSITION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4632a = iArr;
        }
    }

    /* compiled from: PrePhotoPageTransitionAdapter.kt */
    @SourceDebugExtension({"SMAP\nPrePhotoPageTransitionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrePhotoPageTransitionAdapter.kt\ncom/oplus/gallery/business_lib/transition/PrePhotoPageTransitionAdapter$moduleAccessAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,446:1\n29#2:447\n81#3:448\n*S KotlinDebug\n*F\n+ 1 PrePhotoPageTransitionAdapter.kt\ncom/oplus/gallery/business_lib/transition/PrePhotoPageTransitionAdapter$moduleAccessAbility$2\n*L\n54#1:447\n54#1:448\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<pda> {
        public static final b INSTANCE = new b();

        /* compiled from: PrePhotoPageTransitionAdapter.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[moduleAccessAbility] init failed.";
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final pda invoke() {
            Context context = zt4.f13129a;
            AutoCloseable autoCloseable = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Context applicationContext = context.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(pda.class);
            }
            pda pda = (pda) autoCloseable;
            if (pda == null) {
                kg8.H("PrePhotoPageTransitionAdapter", 3, a.INSTANCE);
            }
            return pda;
        }
    }

    /* compiled from: PrePhotoPageTransitionAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<Bundle, Bundle> {
        final /* synthetic */ glh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(glh glh) {
            super(1);
            this.this$0 = glh;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:5:0x000b, code lost:
            if (r2.getBoolean("isFirstFrameReady") == true) goto L_0x000f;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final android.os.Bundle invoke(android.os.Bundle r2) {
            /*
                r1 = this;
                com.oplus.aiunit.vision.glh r1 = r1.this$0
                if (r2 == 0) goto L_0x000e
                java.lang.String r0 = "isFirstFrameReady"
                boolean r2 = r2.getBoolean(r0)
                r0 = 1
                if (r2 != r0) goto L_0x000e
                goto L_0x000f
            L_0x000e:
                r0 = 0
            L_0x000f:
                boolean r2 = r1.g
                if (r0 != r2) goto L_0x0014
                goto L_0x001d
            L_0x0014:
                r1.g = r0
                com.oplus.aiunit.vision.paa r1 = r1.f2067a
                if (r1 == 0) goto L_0x001d
                r1.a(r0)
            L_0x001d:
                r1 = 0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.glh.c.invoke(android.os.Bundle):android.os.Bundle");
        }
    }

    /* compiled from: PrePhotoPageTransitionAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Bundle, Bundle> {
        final /* synthetic */ glh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(glh glh) {
            super(1);
            this.this$0 = glh;
        }

        public final Bundle invoke(Bundle bundle) {
            mia mia;
            mia mia2;
            mia mia3;
            String string = bundle != null ? bundle.getString("transitionStatus") : null;
            if (string != null) {
                int hashCode = string.hashCode();
                if (hashCode != -1044507761) {
                    if (hashCode != -142275926) {
                        if (hashCode == 795429114 && string.equals("TRANSITION_EXITING") && (mia3 = this.this$0.j) != null) {
                            mia3.e();
                        }
                    } else if (string.equals("TRANSITION_DO_EXIT_WHEN_ENTER") && (mia2 = this.this$0.j) != null) {
                        mia2.c();
                    }
                } else if (string.equals("TRANSITION_DESTROYED") && (mia = this.this$0.j) != null) {
                    mia.d();
                }
            }
            return null;
        }
    }

    public final xx0<Color> E(boolean z) {
        boolean z2;
        xx0<Color> a2 = C().h.a();
        xx0<Color> a3 = xx0.a(a2, (Object[]) a2.c.clone());
        if (z) {
            Color[] colorArr = a3.c;
            if (colorArr.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                Color[] colorArr2 = colorArr;
                Color color = (Color) ArraysKt.first(colorArr);
                Color valueOf = Color.valueOf(color.red(), color.green(), color.blue(), 0.0f);
                Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                colorArr2[0] = valueOf;
            }
        }
        return a3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x008f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.xx0<android.graphics.Rect> F(com.oplus.gallery.basebiz.transition.b.a r23, android.graphics.Rect r24, android.graphics.Rect r25) {
        /*
            r22 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            com.oplus.aiunit.vision.tum r3 = r22.C()
            com.oplus.gallery.basebiz.transition.b r3 = r3.h
            com.oplus.aiunit.vision.xx0 r3 = r3.b()
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L_0x0016
            r6 = r4
            goto L_0x0017
        L_0x0016:
            r6 = r5
        L_0x0017:
            if (r6 != 0) goto L_0x001d
            if (r1 != 0) goto L_0x001d
            if (r2 == 0) goto L_0x0029
        L_0x001d:
            T[] r7 = r3.c
            int r7 = r7.length
            if (r7 != 0) goto L_0x0024
            r7 = r4
            goto L_0x0025
        L_0x0024:
            r7 = r5
        L_0x0025:
            if (r7 == 0) goto L_0x0029
            r7 = r4
            goto L_0x002a
        L_0x0029:
            r7 = r5
        L_0x002a:
            long r11 = r3.b
            T[] r8 = r3.c
            if (r7 == 0) goto L_0x0042
            r7 = 2
            android.graphics.Rect[] r7 = new android.graphics.Rect[r7]
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>()
            r7[r5] = r9
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>()
            r7[r4] = r9
            goto L_0x0048
        L_0x0042:
            java.lang.Object r7 = r8.clone()
            android.graphics.Rect[] r7 = (android.graphics.Rect[]) r7
        L_0x0048:
            r13 = r7
            float r7 = r3.h
            float r15 = r3.i
            int r14 = r3.j
            if (r1 == 0) goto L_0x005a
            java.lang.Object r9 = kotlin.collections.ArraysKt.first(r13)
            android.graphics.Rect r9 = (android.graphics.Rect) r9
            r9.set(r1)
        L_0x005a:
            if (r6 == 0) goto L_0x008f
            if (r0 == 0) goto L_0x009a
            android.graphics.RectF r1 = r0.c
            if (r1 == 0) goto L_0x009a
            android.graphics.RectF r2 = com.oplus.gallery.basebiz.transition.b.a.C0641a.a()
            if (r1 != r2) goto L_0x006b
            r0 = 0
            goto L_0x009c
        L_0x006b:
            int r0 = r0.b
            if (r0 != 0) goto L_0x0088
            int r0 = r8.length
            if (r0 != 0) goto L_0x0073
            goto L_0x0074
        L_0x0073:
            r4 = r5
        L_0x0074:
            if (r4 == 0) goto L_0x009a
            java.lang.Object r0 = kotlin.collections.ArraysKt.last(r13)
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r1.roundOut(r2)
            r0.set(r2)
            goto L_0x009a
        L_0x0088:
            java.lang.String r0 = "mPageSize"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            throw r0
        L_0x008f:
            if (r2 == 0) goto L_0x009a
            java.lang.Object r0 = kotlin.collections.ArraysKt.last(r13)
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            r0.set(r2)
        L_0x009a:
            long r0 = r3.f12306a
        L_0x009c:
            r9 = r0
            com.oplus.aiunit.vision.xx0 r0 = new com.oplus.aiunit.vision.xx0
            java.lang.Integer r1 = r3.d
            android.view.animation.Interpolator r2 = r3.e
            r16 = 0
            r17 = 0
            r21 = 96
            r8 = r0
            r3 = r14
            r14 = r1
            r1 = r15
            r15 = r2
            r18 = r7
            r19 = r1
            r20 = r3
            r8.<init>(r9, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.glh.F(com.oplus.gallery.basebiz.transition.b$a, android.graphics.Rect, android.graphics.Rect):com.oplus.aiunit.vision.xx0");
    }

    public final pda G() {
        return (pda) this.k.getValue();
    }

    public final void H(String str, boolean z) {
        Bundle a2 = yn.a("transitionStatus", str);
        pda G = G();
        if (G != null) {
            G.c3("PRE_PHOTO_PAGE_TRANSITION_STATE", a2, z);
        }
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void j() {
        this.l = false;
        mia mia = this.j;
        if (mia != null) {
            mia.a();
        }
        H("TRANSITION_ENTERING", true);
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void l() {
        mia mia = this.j;
        if (mia != null) {
            mia.e();
        }
        H("TRANSITION_EXITING", false);
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void m(boolean z) {
        mia mia = this.j;
        if (mia != null) {
            mia.d();
        }
        H("TRANSITION_DESTROYED", false);
        pda G = G();
        if (G != null) {
            G.K7("PRE_PHOTO_PAGE_TRANSITION_STATE");
        }
        pda G2 = G();
        if (G2 != null) {
            G2.K7("PHOTO_PAGE_COULD_INVALIDATE_MENU");
        }
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final void release() {
        pda G = G();
        if (G != null) {
            G.k2("FIRST_FRAME_RENDERING_STATE");
        }
        pda G2 = G();
        if (G2 != null) {
            G2.k2("PHOTO_PAGE_TRANSITION_STATE");
        }
        pda G3 = G();
        if (G3 != null) {
            G3.close();
        }
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void s(PhotoPageTransitionManager.TransitionType transitionType, PhotoPageTransitionManager.ExitTransitionFromType exitTransitionFromType, Rect rect, Rect rect2) {
        Intrinsics.checkNotNullParameter(transitionType, "suggestingTransitionType");
        Intrinsics.checkNotNullParameter(exitTransitionFromType, "exitTransitionFromType");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new nlh(this, transitionType, rect, rect2, exitTransitionFromType, null), 2, null);
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void t() {
        mia mia = this.j;
        if (mia != null) {
            mia.b();
        }
        H("TRANSITION_PRESENTED", true);
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void u(float f) {
        if (!this.l) {
            this.l = true;
            Bundle bundle = new Bundle();
            bundle.putBoolean("couldInvalidateMenu", true);
            pda G = G();
            if (G != null) {
                G.c3("PHOTO_PAGE_COULD_INVALIDATE_MENU", bundle, true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final void z() {
        if (this.g) {
            this.g = false;
            paa paa = this.f2067a;
            if (paa != null) {
                paa.a(false);
            }
        }
        pda G = G();
        if (G != null) {
            pda.a.b(G, "FIRST_FRAME_RENDERING_STATE", false, true, new c(this), 2);
        }
        pda G2 = G();
        if (G2 != null) {
            pda.a.b(G2, "PHOTO_PAGE_TRANSITION_STATE", false, true, new d(this), 2);
        }
    }
}
